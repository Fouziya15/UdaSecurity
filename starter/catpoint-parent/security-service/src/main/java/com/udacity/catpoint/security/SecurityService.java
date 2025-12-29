package com.udacity.catpoint.security;

import com.udacity.catpoint.image.ImageService;

import java.awt.image.BufferedImage;

public class SecurityService {

    private final SecurityRepository securityRepository;
    private ImageService imageService;

    public SecurityService(SecurityRepository securityRepository) {
        this.securityRepository = securityRepository;
    }

    public void setImageService(ImageService imageService) {
        this.imageService = imageService;
    }

    // =====================
    // ARMING STATUS
    // =====================
    public void setArmingStatus(ArmingStatus armingStatus) {
        securityRepository.setArmingStatus(armingStatus);

        if (armingStatus == ArmingStatus.DISARMED) {
            securityRepository.setAlarmStatus(AlarmStatus.NO_ALARM);
            return;
        }

        // Reset all sensors when arming
        for (Sensor sensor : securityRepository.getSensors()) {
            sensor.setActive(false);
            securityRepository.updateSensor(sensor);
        }
    }

    // =====================
    // IMAGE PROCESSING
    // =====================
    public void processImage(BufferedImage image) {
        if (imageService == null) return;

        boolean catDetected = imageService.imageContainsCat(image);

        if (catDetected &&
                securityRepository.getArmingStatus() == ArmingStatus.ARMED_HOME) {
            securityRepository.setAlarmStatus(AlarmStatus.ALARM);
        }
    }

    // =====================
    // SENSOR LOGIC
    // =====================
    public void changeSensorActivationStatus(Sensor sensor, boolean active) {

        AlarmStatus currentAlarm = securityRepository.getAlarmStatus();

        if (currentAlarm == AlarmStatus.ALARM) {
            return;
        }

        sensor.setActive(active);
        securityRepository.updateSensor(sensor);

        if (securityRepository.getArmingStatus() == ArmingStatus.DISARMED) {
            return;
        }

        if (active) {
            if (currentAlarm == AlarmStatus.PENDING_ALARM) {
                securityRepository.setAlarmStatus(AlarmStatus.ALARM);
            } else {
                securityRepository.setAlarmStatus(AlarmStatus.PENDING_ALARM);
            }
            return;
        }

        boolean anyActive = securityRepository.getSensors()
                .stream()
                .anyMatch(Sensor::getActive);

        if (!anyActive) {
            securityRepository.setAlarmStatus(AlarmStatus.NO_ALARM);
        }
    }
}
