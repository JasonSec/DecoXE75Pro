package com.tplink.apps.network.kasa.base.devices.common;

import com.tplink.apps.network.kasa.base.common.DeviceState;
import java.util.Map;

public class ClassADeviceState extends DeviceState {
    private Map<String, Integer> childSlotsInfo;
    private Integer numChildren;

    public DeviceState clone() {
        ClassADeviceState classADeviceState = (ClassADeviceState) super.clone();
        classADeviceState.setNumChildren(getNumChildren());
        classADeviceState.setChildSlotsInfo(getChildSlotsInfo());
        return classADeviceState;
    }

    public Map<String, Integer> getChildSlotsInfo() {
        return this.childSlotsInfo;
    }

    public DeviceState getNew() {
        return new ClassADeviceState();
    }

    public Integer getNumChildren() {
        return this.numChildren;
    }

    public void merge(DeviceState deviceState) {
        super.merge(deviceState);
        if (deviceState instanceof ClassADeviceState) {
            ClassADeviceState classADeviceState = (ClassADeviceState) deviceState;
            if (classADeviceState.getNumChildren() != null) {
                setNumChildren(classADeviceState.getNumChildren());
            }
            if (classADeviceState.getChildSlotsInfo() != null) {
                setChildSlotsInfo(classADeviceState.getChildSlotsInfo());
            }
        }
    }

    public void setChildSlotsInfo(Map<String, Integer> map) {
        this.childSlotsInfo = map;
    }

    public void setNumChildren(Integer num) {
        this.numChildren = num;
    }
}
