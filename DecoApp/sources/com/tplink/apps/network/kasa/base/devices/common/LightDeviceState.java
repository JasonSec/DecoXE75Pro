package com.tplink.apps.network.kasa.base.devices.common;

import com.tplink.apps.network.kasa.base.common.DeviceState;
import com.tplink.apps.network.kasa.util.g;
import java.util.List;

public class LightDeviceState extends DeviceState {
    private LightState defaultLightStateApp;
    private LightState defaultLightStatePower;
    private Integer isColor;
    private Integer isDimmable;
    private Integer isSupportLightEffect;
    private Integer isVariableColorTemp;
    private Integer length;
    private LightState lightState;
    private List<LightState> preferredState;

    public DeviceState clone() {
        LightDeviceState lightDeviceState = (LightDeviceState) super.clone();
        lightDeviceState.setIsDimmable(getIsDimmable());
        lightDeviceState.setIsColor(getIsColor());
        lightDeviceState.setIsVariableColorTemp(getIsVariableColorTemp());
        lightDeviceState.setLightState(getLightState());
        lightDeviceState.setPreferredState(getPreferredState());
        lightDeviceState.setDefaultLightStateApp(getDefaultLightStateApp());
        lightDeviceState.setDefaultLightStatePower(getDefaultLightStatePower());
        lightDeviceState.setLength(getLength());
        lightDeviceState.setIsSupportLightEffect(getIsSupportLightEffect());
        return lightDeviceState;
    }

    public LightState getDefaultLightStateApp() {
        return this.defaultLightStateApp;
    }

    public LightState getDefaultLightStatePower() {
        return this.defaultLightStatePower;
    }

    public Integer getIsColor() {
        return this.isColor;
    }

    public Integer getIsDimmable() {
        return this.isDimmable;
    }

    public Integer getIsSupportLightEffect() {
        return this.isSupportLightEffect;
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

    public DeviceState getNew() {
        return new LightDeviceState();
    }

    public List<LightState> getPreferredState() {
        return this.preferredState;
    }

    public boolean isPoweredOn() {
        LightState lightState2 = getLightState();
        return lightState2 != null && g.D(lightState2.getRelayState(), 0) == 1;
    }

    public void merge(DeviceState deviceState) {
        super.merge(deviceState);
        if (deviceState instanceof LightDeviceState) {
            LightDeviceState lightDeviceState = (LightDeviceState) deviceState;
            setIsDimmable(lightDeviceState.isDimmable);
            setIsColor(lightDeviceState.isColor);
            setIsVariableColorTemp(lightDeviceState.isVariableColorTemp);
            if (lightDeviceState.getLightState() != null) {
                LightState lightState2 = getLightState();
                if (lightState2 != null) {
                    lightState2.merge(lightDeviceState.getLightState());
                } else {
                    setLightState(lightDeviceState.getLightState());
                }
            }
            if (lightDeviceState.getPreferredState() != null) {
                setPreferredState(lightDeviceState.getPreferredState());
            }
            if (lightDeviceState.getDefaultLightStateApp() != null) {
                setDefaultLightStateApp(lightDeviceState.getDefaultLightStateApp());
            }
            if (lightDeviceState.getDefaultLightStatePower() != null) {
                setDefaultLightStatePower(lightDeviceState.getDefaultLightStatePower());
            }
            if (lightDeviceState.getLength() != null) {
                setLength(lightDeviceState.getLength());
            }
            if (lightDeviceState.getIsSupportLightEffect() != null) {
                setIsSupportLightEffect(lightDeviceState.getIsSupportLightEffect());
            }
        }
    }

    public void setDefaultLightStateApp(LightState lightState2) {
        this.defaultLightStateApp = lightState2;
    }

    public void setDefaultLightStatePower(LightState lightState2) {
        this.defaultLightStatePower = lightState2;
    }

    public void setIsColor(Integer num) {
        this.isColor = num;
    }

    public void setIsDimmable(Integer num) {
        this.isDimmable = num;
    }

    public void setIsSupportLightEffect(Integer num) {
        this.isSupportLightEffect = num;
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

    public void setPreferredState(List<LightState> list) {
        this.preferredState = list;
    }
}
