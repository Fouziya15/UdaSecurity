package com.udacity.catpoint.security;

import java.util.Set;

public interface SecurityRepository {

    void addSensor(Sensor sensor);

    void updateSensor(Sensor sensor);

    Set<Sensor> getSensors();

    AlarmStatus getAlarmStatus();

    void setAlarmStatus(AlarmStatus alarmStatus);

    ArmingStatus getArmingStatus();

    void setArmingStatus(ArmingStatus armingStatus);
}
