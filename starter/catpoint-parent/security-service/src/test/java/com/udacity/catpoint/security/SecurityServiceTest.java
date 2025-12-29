package com.udacity.catpoint.security;

import com.udacity.catpoint.image.ImageService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.awt.image.BufferedImage;
import java.util.Collections;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SecurityServiceTest {

    private SecurityService securityService;

    @Mock
    private SecurityRepository repository;

    @Mock
    private ImageService imageService;

    @BeforeEach
    void setup() {
        securityService = new SecurityService(repository);
        securityService.setImageService(imageService);
    }

    @Test
    void armedSensorActivated_setsPendingAlarm() {
        when(repository.getArmingStatus()).thenReturn(ArmingStatus.ARMED_AWAY);

        Sensor sensor = new Sensor("Door", SensorType.DOOR);
        securityService.changeSensorActivationStatus(sensor, true);

        verify(repository).setAlarmStatus(AlarmStatus.PENDING_ALARM);
    }

    @Test
    void pendingAlarm_secondActivation_setsAlarm() {
        when(repository.getAlarmStatus()).thenReturn(AlarmStatus.PENDING_ALARM);

        Sensor sensor = new Sensor("Window", SensorType.WINDOW);
        securityService.changeSensorActivationStatus(sensor, true);

        verify(repository).setAlarmStatus(AlarmStatus.ALARM);
    }

    @Test
    void pendingAlarm_allInactive_setsNoAlarm() {
        when(repository.getAlarmStatus()).thenReturn(AlarmStatus.PENDING_ALARM);
        when(repository.getSensors()).thenReturn(Collections.emptySet());

        Sensor sensor = new Sensor("Motion", SensorType.MOTION);
        securityService.changeSensorActivationStatus(sensor, false);

        verify(repository).setAlarmStatus(AlarmStatus.NO_ALARM);
    }

    @Test
    void alarmActive_sensorChange_doesNothing() {
        when(repository.getAlarmStatus()).thenReturn(AlarmStatus.ALARM);

        Sensor sensor = new Sensor("Door", SensorType.DOOR);
        securityService.changeSensorActivationStatus(sensor, true);

        verify(repository, never()).setAlarmStatus(any());
    }

    @Test
    void armedHome_catDetected_setsAlarm() {
        when(repository.getArmingStatus()).thenReturn(ArmingStatus.ARMED_HOME);
        // We still mock the behavior of our service
        when(imageService.imageContainsCat(any())).thenReturn(true);

        // FIX: Use a real BufferedImage instance instead of a mock
        BufferedImage realImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        securityService.processImage(realImage);

        verify(repository).setAlarmStatus(AlarmStatus.ALARM);
    }

    @Test
    void disarmingSystem_setsNoAlarm() {
        securityService.setArmingStatus(ArmingStatus.DISARMED);

        verify(repository).setAlarmStatus(AlarmStatus.NO_ALARM);
    }

    @Test
    void armingSystem_resetsSensors() {
        Sensor sensor = new Sensor("Test", SensorType.DOOR);
        when(repository.getSensors()).thenReturn(Collections.singleton(sensor));

        securityService.setArmingStatus(ArmingStatus.ARMED_AWAY);

        verify(repository).updateSensor(sensor);
    }
}