package com.tplink.apps.network.kasa.base.devices.common;

import com.tplink.apps.network.kasa.base.common.DeviceState;
import java.util.ArrayList;
import java.util.List;

public class SmartDimmerDeviceState extends SmartPlugDeviceState {
    private Integer brightness;
    private Integer ledStatus;
    private List<LightState> preferredStates;
    private Integer transitionPeriod;

    private List<LightState> clonePreferredState(List<LightState> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (LightState next : list) {
                if (next != null) {
                    LightState lightState = new LightState();
                    lightState.merge(next);
                    lightState.setIndex(next.getIndex());
                    arrayList.add(lightState);
                }
            }
        }
        return arrayList;
    }

    public DeviceState clone() {
        SmartDimmerDeviceState smartDimmerDeviceState = (SmartDimmerDeviceState) super.clone();
        smartDimmerDeviceState.setBrightness(getBrightness());
        smartDimmerDeviceState.setLedStatus(getLedStatus());
        smartDimmerDeviceState.setTransitionPeriod(getTransitionPeriod());
        smartDimmerDeviceState.setPreferredStates(clonePreferredState(getPreferredStates()));
        return smartDimmerDeviceState;
    }

    public Integer getBrightness() {
        return this.brightness;
    }

    public Integer getLedStatus() {
        return this.ledStatus;
    }

    public DeviceState getNew() {
        return new SmartDimmerDeviceState();
    }

    public List<LightState> getPreferredStates() {
        return this.preferredStates;
    }

    public Integer getTransitionPeriod() {
        return this.transitionPeriod;
    }

    public void merge(DeviceState deviceState) {
        super.merge(deviceState);
        if (deviceState instanceof SmartDimmerDeviceState) {
            SmartDimmerDeviceState smartDimmerDeviceState = (SmartDimmerDeviceState) deviceState;
            if (smartDimmerDeviceState.getBrightness() != null) {
                setBrightness(smartDimmerDeviceState.getBrightness());
            }
            if (smartDimmerDeviceState.getLedStatus() != null) {
                setLedStatus(smartDimmerDeviceState.getLedStatus());
            }
            if (smartDimmerDeviceState.getTransitionPeriod() != null) {
                setTransitionPeriod(smartDimmerDeviceState.getTransitionPeriod());
            }
            if (smartDimmerDeviceState.getPreferredStates() != null) {
                setPreferredStates(smartDimmerDeviceState.getPreferredStates());
            }
        }
    }

    public void setBrightness(Integer num) {
        this.brightness = num;
    }

    public void setLedStatus(Integer num) {
        this.ledStatus = num;
    }

    public void setPreferredStates(List<LightState> list) {
        this.preferredStates = list;
    }

    public void setTransitionPeriod(Integer num) {
        this.transitionPeriod = num;
    }
}
