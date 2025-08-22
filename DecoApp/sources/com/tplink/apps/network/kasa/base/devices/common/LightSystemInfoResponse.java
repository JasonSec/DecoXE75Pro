package com.tplink.apps.network.kasa.base.devices.common;

import com.tplink.apps.network.kasa.base.common.DeviceContext;
import com.tplink.apps.network.kasa.bean.DeviceContextImpl;
import java.util.List;

public class LightSystemInfoResponse extends GetSystemInfoResponse {
    private String activeMode;
    private String deviceState;
    private LightState dftOnState;
    private Integer isColor;
    private Integer isDimmable;
    private Integer isSupportFadeOnOff;
    private Integer isSupportLightEffect;
    private Integer isSupportRePower;
    private Integer isVariableColorTemp;
    private Integer length;
    private LightState lightState;
    private List<LightState> preferredStates;
    private Integer relayState;
    private String terminalId;

    public String getActiveMode() {
        return this.activeMode;
    }

    public DeviceContext getDeviceContext() {
        DeviceContextImpl deviceContextImpl = (DeviceContextImpl) super.getDeviceContext();
        deviceContextImpl.setTerminalId(getTerminalId());
        LightDeviceState lightDeviceState = new LightDeviceState();
        deviceContextImpl.setDeviceState(lightDeviceState);
        lightDeviceState.setUpdating(getUpdating());
        lightDeviceState.setActiveMode(getActiveMode());
        lightDeviceState.setLongitude(getLongitude());
        lightDeviceState.setLatitude(getLatitude());
        lightDeviceState.setIsDimmable(getIsDimmable());
        lightDeviceState.setIsColor(getIsColor());
        lightDeviceState.setIsVariableColorTemp(getIsVariableColorTemp());
        lightDeviceState.setLightState(getLightState());
        lightDeviceState.setPreferredState(getPreferredStates());
        lightDeviceState.setDeviceState(getDeviceState());
        lightDeviceState.setLength(getLength());
        lightDeviceState.setIsSupportLightEffect(getIsSupportLightEffect());
        return deviceContextImpl;
    }

    public String getDeviceState() {
        return this.deviceState;
    }

    public LightState getDftOnState() {
        return this.dftOnState;
    }

    public Integer getIsColor() {
        return this.isColor;
    }

    public Integer getIsDimmable() {
        return this.isDimmable;
    }

    public Integer getIsSupportFadeOnOff() {
        return this.isSupportFadeOnOff;
    }

    public Integer getIsSupportLightEffect() {
        return this.isSupportLightEffect;
    }

    public Integer getIsSupportRePower() {
        return this.isSupportRePower;
    }

    public Integer getIsVariableColorTemp() {
        return this.isVariableColorTemp;
    }

    public Integer getLength() {
        return this.length;
    }

    public LightState getLightState() {
        return this.lightState;
    }

    public List<LightState> getPreferredStates() {
        return this.preferredStates;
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

    public void setDeviceState(String str) {
        this.deviceState = str;
    }

    public void setDftOnState(LightState lightState2) {
        this.dftOnState = lightState2;
    }

    public void setIsColor(Integer num) {
        this.isColor = num;
    }

    public void setIsDimmable(Integer num) {
        this.isDimmable = num;
    }

    public void setIsSupportFadeOnOff(Integer num) {
        this.isSupportFadeOnOff = num;
    }

    public void setIsSupportLightEffect(Integer num) {
        this.isSupportLightEffect = num;
    }

    public void setIsSupportRePower(Integer num) {
        this.isSupportRePower = num;
    }

    public void setIsVariableColorTemp(Integer num) {
        this.isVariableColorTemp = num;
    }

    public void setLength(Integer num) {
        this.length = num;
    }

    public void setLightState(LightState lightState2) {
        this.lightState = lightState2;
    }

    public void setPreferredStates(List<LightState> list) {
        this.preferredStates = list;
    }

    public void setRelayState(Integer num) {
        this.relayState = num;
    }

    public void setTerminalId(String str) {
        this.terminalId = str;
    }
}
