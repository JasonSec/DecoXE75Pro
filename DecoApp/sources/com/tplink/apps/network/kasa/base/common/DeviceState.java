package com.tplink.apps.network.kasa.base.common;

import android.text.TextUtils;
import android.util.Log;
import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.google.gson.g;
import com.google.gson.h;
import com.google.gson.i;
import com.google.gson.k;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.Map;

public class DeviceState implements Serializable {
    private String activeMode;
    private Integer batteryLevel;
    private Integer connectionUnavailableCount = 0;
    private Map<String, Integer> controlStatusFlags;
    private String deviceServerUrl;
    private String deviceState;
    private Long deviceTimeDifference;
    private String feature;
    private Boolean ignoreConnectionUnavailableTracking = Boolean.FALSE;
    private Boolean isUpdating;
    private Long lastConnectionUnavailableTime = 0L;
    private Integer lastUpdateTimestamp;
    private Double latitude;
    private Double longitude;
    private NextAction nextAction;
    private Long systemTime;
    private String typeUri = getClass().getName();

    public static final class DeviceStateDeserializer implements h<DeviceState> {
        private static final Gson gson = new Gson();

        public DeviceState deserialize(i iVar, Type type, g gVar) throws JsonParseException {
            Class<?> cls;
            k t10 = iVar.t();
            String G = t10.Z("typeUri").G();
            Class cls2 = DeviceState.class;
            if (!TextUtils.isEmpty(G)) {
                try {
                    cls = Class.forName(G);
                } catch (ClassNotFoundException e10) {
                    Log.e(e10.getMessage(), e10.toString());
                    cls = null;
                }
                if (cls != null) {
                    cls2 = cls;
                }
            }
            return (DeviceState) gson.i(t10, cls2);
        }
    }

    public DeviceState clone() {
        DeviceState deviceState2 = getNew();
        deviceState2.merge(this);
        return deviceState2;
    }

    public String getActiveMode() {
        return this.activeMode;
    }

    public Integer getBatteryLevel() {
        return this.batteryLevel;
    }

    public Integer getConnectionUnavailableCount() {
        return this.connectionUnavailableCount;
    }

    public Map<String, Integer> getControlStatusFlags() {
        return this.controlStatusFlags;
    }

    public String getDeviceServerUrl() {
        return this.deviceServerUrl;
    }

    public String getDeviceState() {
        return this.deviceState;
    }

    public Long getDeviceTimeDifference() {
        return this.deviceTimeDifference;
    }

    public String getFeature() {
        return this.feature;
    }

    public Long getLastConnectionUnavailableTime() {
        return this.lastConnectionUnavailableTime;
    }

    public Integer getLastUpdateTimestamp() {
        return this.lastUpdateTimestamp;
    }

    public Double getLatitude() {
        return this.latitude;
    }

    public Double getLongitude() {
        return this.longitude;
    }

    public DeviceState getNew() {
        return new DeviceState();
    }

    public NextAction getNextAction() {
        return this.nextAction;
    }

    public Long getSystemTime() {
        return this.systemTime;
    }

    public String getTypeUri() {
        return this.typeUri;
    }

    public Boolean getUpdating() {
        return this.isUpdating;
    }

    public Boolean isIgnoreConnectionUnavailableTracking() {
        return this.ignoreConnectionUnavailableTracking;
    }

    public void merge(DeviceState deviceState2) {
        if (deviceState2.getUpdating() != null) {
            setUpdating(deviceState2.getUpdating());
        }
        if (deviceState2.getDeviceState() != null) {
            setDeviceState(deviceState2.getDeviceState());
        }
        if (deviceState2.getActiveMode() != null) {
            setActiveMode(deviceState2.getActiveMode());
        }
        if (deviceState2.getFeature() != null) {
            setFeature(deviceState2.getFeature());
        }
        if (deviceState2.getLatitude() != null) {
            setLatitude(deviceState2.getLatitude());
        }
        if (deviceState2.getLongitude() != null) {
            setLongitude(deviceState2.getLongitude());
        }
        if (deviceState2.getNextAction() != null) {
            setNextAction(deviceState2.getNextAction());
        }
        if (deviceState2.getDeviceTimeDifference() != null) {
            setDeviceTimeDifference(deviceState2.getDeviceTimeDifference());
        }
        if (deviceState2.getDeviceServerUrl() != null) {
            setDeviceServerUrl(deviceState2.getDeviceServerUrl());
        }
        if (deviceState2.getConnectionUnavailableCount() != null) {
            setConnectionUnavailableCount(deviceState2.getConnectionUnavailableCount());
        }
        if (deviceState2.getLastConnectionUnavailableTime() != null) {
            setLastConnectionUnavailableTime(deviceState2.getLastConnectionUnavailableTime());
        }
        if (deviceState2.isIgnoreConnectionUnavailableTracking() != null) {
            setIgnoreConnectionUnavailableTracking(deviceState2.isIgnoreConnectionUnavailableTracking());
        }
        if (deviceState2.getBatteryLevel() != null) {
            setBatteryLevel(deviceState2.getBatteryLevel());
        }
        if (deviceState2.getLastUpdateTimestamp() != null) {
            setLastUpdateTimestamp(deviceState2.getLastUpdateTimestamp());
        }
        if (deviceState2.getControlStatusFlags() != null) {
            setControlStatusFlags(deviceState2.getControlStatusFlags());
        }
    }

    public void setActiveMode(String str) {
        this.activeMode = str;
    }

    public void setBatteryLevel(Integer num) {
        this.batteryLevel = num;
    }

    public void setConnectionUnavailableCount(Integer num) {
        this.connectionUnavailableCount = num;
    }

    public void setControlStatusFlags(Map<String, Integer> map) {
        this.controlStatusFlags = map;
    }

    public void setDeviceServerUrl(String str) {
        this.deviceServerUrl = str;
    }

    public void setDeviceState(String str) {
        this.deviceState = str;
    }

    public void setDeviceTimeDifference(Long l10) {
        this.deviceTimeDifference = l10;
    }

    public void setFeature(String str) {
        this.feature = str;
    }

    public void setIgnoreConnectionUnavailableTracking(Boolean bool) {
        this.ignoreConnectionUnavailableTracking = bool;
    }

    public void setLastConnectionUnavailableTime(Long l10) {
        this.lastConnectionUnavailableTime = l10;
    }

    public void setLastUpdateTimestamp(Integer num) {
        if (num.intValue() > this.lastUpdateTimestamp.intValue()) {
            this.lastUpdateTimestamp = num;
        }
    }

    public void setLatitude(Double d10) {
        this.latitude = d10;
    }

    public void setLongitude(Double d10) {
        this.longitude = d10;
    }

    public void setNextAction(NextAction nextAction2) {
        this.nextAction = nextAction2;
    }

    public void setSystemTime(Long l10) {
        this.systemTime = l10;
    }

    public void setTypeUri(String str) {
        this.typeUri = str;
    }

    public void setUpdating(Boolean bool) {
        this.isUpdating = bool;
    }
}
