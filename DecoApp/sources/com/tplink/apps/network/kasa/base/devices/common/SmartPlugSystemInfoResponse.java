package com.tplink.apps.network.kasa.base.devices.common;

import com.tplink.apps.network.kasa.base.common.DeviceContext;
import com.tplink.apps.network.kasa.base.common.NextAction;
import com.tplink.apps.network.kasa.bean.DeviceContextImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class SmartPlugSystemInfoResponse extends GetSystemInfoResponse {
    private String activeMode;
    private Map<String, SmartPlugSystemInfoResponse> childSystemInfoResponses;
    private String feature;
    private NextAction nextAction;
    private Integer numChildren;
    private Integer overheatState;
    private Integer relayState;
    private String terminalId;

    private List<DeviceContext> getChildDeviceContexts(DeviceContext deviceContext) {
        List<SmartPlugSystemInfoResponse> childSystemInfoResponses2 = getChildSystemInfoResponses();
        if (childSystemInfoResponses2 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (SmartPlugSystemInfoResponse smartPlugDeviceContext : childSystemInfoResponses2) {
            DeviceContextImpl deviceContextImpl = (DeviceContextImpl) smartPlugDeviceContext.getSmartPlugDeviceContext();
            deviceContextImpl.setParentDeviceContext(deviceContext);
            arrayList.add(deviceContextImpl);
        }
        return arrayList;
    }

    private Map<String, Integer> getChildSlotsInfo(List<DeviceContext> list) {
        HashMap hashMap = new HashMap();
        if (list != null) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                hashMap.put(list.get(i10).getDeviceId(), Integer.valueOf(i10));
            }
        }
        return hashMap;
    }

    private DeviceContext getClassADeviceContext() {
        DeviceContextImpl deviceContextImpl = (DeviceContextImpl) super.getDeviceContext();
        List<DeviceContext> childDeviceContexts = getChildDeviceContexts(deviceContextImpl);
        deviceContextImpl.setChildDevices(childDeviceContexts);
        ClassADeviceState classADeviceState = new ClassADeviceState();
        deviceContextImpl.setDeviceState(classADeviceState);
        classADeviceState.setLatitude(getLatitude());
        classADeviceState.setLongitude(getLongitude());
        classADeviceState.setUpdating(getUpdating());
        classADeviceState.setNumChildren(getNumChildren());
        classADeviceState.setChildSlotsInfo(getChildSlotsInfo(childDeviceContexts));
        return deviceContextImpl;
    }

    private DeviceContext getSmartPlugDeviceContext() {
        DeviceContextImpl deviceContextImpl = (DeviceContextImpl) super.getDeviceContext();
        deviceContextImpl.setTerminalId(getTerminalId());
        SmartPlugDeviceState smartPlugDeviceState = new SmartPlugDeviceState();
        deviceContextImpl.setDeviceState(smartPlugDeviceState);
        smartPlugDeviceState.setOnTime(getOnTime());
        smartPlugDeviceState.setRelayState(getRelayState());
        smartPlugDeviceState.setActiveMode(getActiveMode());
        smartPlugDeviceState.setFeature(getFeature());
        smartPlugDeviceState.setLatitude(getLatitude());
        smartPlugDeviceState.setLongitude(getLongitude());
        smartPlugDeviceState.setUpdating(getUpdating());
        smartPlugDeviceState.setOverheatState(getOverheatState());
        return deviceContextImpl;
    }

    public String getActiveMode() {
        return this.activeMode;
    }

    public List<SmartPlugSystemInfoResponse> getChildSystemInfoResponses() {
        Map<String, SmartPlugSystemInfoResponse> map = this.childSystemInfoResponses;
        if (map == null) {
            return null;
        }
        return new ArrayList(map.values());
    }

    public SmartPlugSystemInfoResponse getChildSystemInfoResponsesById(String str) {
        Map<String, SmartPlugSystemInfoResponse> map = this.childSystemInfoResponses;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    public DeviceContext getDeviceContext() {
        return (getChildSystemInfoResponses() == null || getChildSystemInfoResponses().isEmpty()) ? getSmartPlugDeviceContext() : getClassADeviceContext();
    }

    public String getFeature() {
        return this.feature;
    }

    public NextAction getNextAction() {
        return this.nextAction;
    }

    public Integer getNumChildren() {
        return this.numChildren;
    }

    public Integer getOverheatState() {
        return this.overheatState;
    }

    public Integer getRelayState() {
        return this.relayState;
    }

    public String getTerminalId() {
        return this.terminalId;
    }

    public void setActiveMode(String str) {
        this.activeMode = str;
    }

    public void setChildSystemInfoResponses(List<SmartPlugSystemInfoResponse> list) {
        if (list == null) {
            this.childSystemInfoResponses = null;
            return;
        }
        this.childSystemInfoResponses = new LinkedHashMap();
        for (SmartPlugSystemInfoResponse next : list) {
            this.childSystemInfoResponses.put(next.getDeviceId(), next);
        }
    }

    public void setFeature(String str) {
        this.feature = str;
    }

    public void setNextAction(NextAction nextAction2) {
        this.nextAction = nextAction2;
    }

    public void setNumChildren(Integer num) {
        this.numChildren = num;
    }

    public void setOverheatState(Integer num) {
        this.overheatState = num;
    }

    public void setRelayState(Integer num) {
        this.relayState = num;
    }

    public void setTerminalId(String str) {
        this.terminalId = str;
    }
}
