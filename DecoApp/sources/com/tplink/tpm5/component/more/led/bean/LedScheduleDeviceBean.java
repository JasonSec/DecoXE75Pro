package com.tplink.tpm5.component.more.led.bean;

import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.tpm5.component.more.led.repository.bo.LEDBean;
import java.io.Serializable;
import ld.b;

public class LedScheduleDeviceBean implements Serializable {
    private static final long serialVersionUID = 7873679970939563191L;
    private String deviceId;
    private String gatewayDeviceName;
    private boolean isNotSupportTip;
    private boolean isSupportSchedule;
    private LEDBean.LEDSchedule ledSchedule;
    private String mac;
    private GenericDevice meshDevice;

    public LedScheduleDeviceBean() {
    }

    public LedScheduleDeviceBean(LEDBean.LEDSchedule lEDSchedule, GenericDevice genericDevice, boolean z10) {
        this.deviceId = genericDevice.getDeviceId();
        this.mac = genericDevice.getDeviceMac();
        this.meshDevice = genericDevice;
        this.ledSchedule = lEDSchedule == null ? null : lEDSchedule.copy();
        this.isSupportSchedule = z10;
    }

    public String getDeviceColor() {
        GenericDevice genericDevice = this.meshDevice;
        if (genericDevice == null) {
            return null;
        }
        return b.d(genericDevice);
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getDeviceModelWithCloudData() {
        GenericDevice genericDevice = this.meshDevice;
        if (genericDevice == null) {
            return null;
        }
        return genericDevice.getDeviceModel();
    }

    public String getDisplayNickname() {
        GenericDevice genericDevice = this.meshDevice;
        if (genericDevice == null) {
            return null;
        }
        return genericDevice.getDeviceNickname();
    }

    public String getGatewayDeviceName() {
        return this.gatewayDeviceName;
    }

    public LEDBean.LEDSchedule getLedSchedule() {
        return this.ledSchedule;
    }

    public String getMac() {
        return this.mac;
    }

    public GenericDevice getMeshDevice() {
        return this.meshDevice;
    }

    public boolean isGatewayDevice() {
        GenericDevice genericDevice = this.meshDevice;
        if (genericDevice == null) {
            return false;
        }
        return genericDevice.isMasterDevice();
    }

    public boolean isNotSupportTip() {
        return this.isNotSupportTip;
    }

    public boolean isSupportSchedule() {
        return this.isSupportSchedule;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setGatewayDeviceName(String str) {
        this.gatewayDeviceName = str;
    }

    public void setLedSchedule(LEDBean.LEDSchedule lEDSchedule) {
        this.ledSchedule = lEDSchedule;
    }

    public void setMac(String str) {
        this.mac = str;
    }

    public void setMeshDevice(GenericDevice genericDevice) {
        this.meshDevice = genericDevice;
    }

    public void setNotSupportTip(boolean z10) {
        this.isNotSupportTip = z10;
    }

    public void setSupportSchedule(boolean z10) {
        this.isSupportSchedule = z10;
    }
}
