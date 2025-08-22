package com.tplink.tpm5.component.more.wps.repository.bo;

import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType;
import ld.b;

public class WPSInfoBean implements Comparable<WPSInfoBean> {
    public static final int LAST_ERROR_SUCCESS = 0;
    public static final int STATUS_DISABLE = 5;
    public static final int STATUS_IDLE = 0;
    public static final int STATUS_SCAN = 1;
    public static final int STATUS_STOP = 3;
    public static final int STATUS_SUCCESS = 2;
    public static final int STATUS_UNAVAILABLE = 4;
    private GenericDevice mMeshDevice;
    private int maxScanningTime = 120;
    private int status = 0;
    private WPSBean wpsBean;

    public WPSInfoBean() {
    }

    public WPSInfoBean(GenericDevice genericDevice) {
        this.mMeshDevice = genericDevice;
    }

    public WPSInfoBean cloneBean() {
        WPSInfoBean wPSInfoBean = new WPSInfoBean();
        WPSBean wPSBean = new WPSBean();
        wPSBean.setDeviceId(this.wpsBean.getDeviceId());
        wPSBean.setWpsState(this.wpsBean.getWpsState());
        wPSBean.setRemaingTime(this.wpsBean.getRemaingTime());
        wPSBean.setClientAccessed(this.wpsBean.isClientAccessed());
        wPSBean.setLastErrorCode(this.wpsBean.getLastErrorCode());
        wPSInfoBean.setStatus(this.status);
        wPSInfoBean.setWpsBean(wPSBean);
        wPSInfoBean.setMaxScanningTime(this.maxScanningTime);
        wPSInfoBean.setMeshDevice(this.mMeshDevice);
        return wPSInfoBean;
    }

    public int compareTo(WPSInfoBean wPSInfoBean) {
        if (wPSInfoBean == null || isGatewayDevice()) {
            return -1;
        }
        if (wPSInfoBean.isGatewayDevice() || getMeshDevice() == null || getMeshDevice().getDeviceNickname() == null) {
            return 1;
        }
        if (wPSInfoBean.getMeshDevice() == null || wPSInfoBean.getMeshDevice().getDeviceNickname() == null) {
            return -1;
        }
        return getMeshDevice().getDeviceNickname().compareToIgnoreCase(wPSInfoBean.getMeshDevice().getDeviceNickname());
    }

    public String getDeviceColor() {
        GenericDevice genericDevice = this.mMeshDevice;
        if (genericDevice == null) {
            return null;
        }
        return b.d(genericDevice);
    }

    public String getDeviceId() {
        GenericDevice genericDevice = this.mMeshDevice;
        return genericDevice == null ? "" : genericDevice.getDeviceId();
    }

    public String getDeviceModel() {
        GenericDevice genericDevice = this.mMeshDevice;
        if (genericDevice == null) {
            return null;
        }
        return genericDevice.getDeviceModel();
    }

    public String getDisplayName() {
        GenericDevice genericDevice = this.mMeshDevice;
        return genericDevice == null ? "" : genericDevice.getDeviceNickname();
    }

    public EnumDeviceInternetErrorType getInternetErrorType() {
        GenericDevice genericDevice = this.mMeshDevice;
        return genericDevice == null ? EnumDeviceInternetErrorType.INTERNET_UNKNOWN : b.t(genericDevice);
    }

    public int getMaxScanningTime() {
        return this.maxScanningTime;
    }

    public GenericDevice getMeshDevice() {
        return this.mMeshDevice;
    }

    public int getRemaingTime() {
        WPSBean wPSBean = this.wpsBean;
        if (wPSBean == null) {
            return 0;
        }
        return wPSBean.getRemaingTime();
    }

    public int getStatus() {
        return this.status;
    }

    public int getWPSErrorCode() {
        WPSBean wPSBean = this.wpsBean;
        if (wPSBean == null) {
            return -1;
        }
        return wPSBean.getLastErrorCode();
    }

    public EnumWPSStatus getWPSStatus() {
        WPSBean wPSBean = this.wpsBean;
        if (wPSBean == null) {
            return null;
        }
        return wPSBean.getWpsState();
    }

    public WPSBean getWpsBean() {
        return this.wpsBean;
    }

    public boolean isClientAccessed() {
        WPSBean wPSBean = this.wpsBean;
        return wPSBean != null && wPSBean.isClientAccessed();
    }

    public boolean isGatewayDevice() {
        GenericDevice genericDevice = this.mMeshDevice;
        return genericDevice != null && genericDevice.isMasterDevice();
    }

    public boolean isGroupConnected() {
        return b.q0(this.mMeshDevice);
    }

    public boolean isInetAvailable() {
        GenericDevice genericDevice = this.mMeshDevice;
        return genericDevice != null && b.s0(genericDevice);
    }

    public boolean isInetBackupOnline() {
        GenericDevice genericDevice = this.mMeshDevice;
        return genericDevice != null && b.t0(genericDevice);
    }

    public boolean isWanIPErrorWithISP() {
        GenericDevice genericDevice = this.mMeshDevice;
        return genericDevice != null && b.F0(genericDevice);
    }

    public void resetStatus() {
        this.status = 0;
    }

    public void setMaxScanningTime(int i10) {
        this.maxScanningTime = i10;
    }

    public void setMeshDevice(GenericDevice genericDevice) {
        this.mMeshDevice = genericDevice;
    }

    public void setStatus(int i10) {
        this.status = i10;
    }

    public void setWpsBean(WPSBean wPSBean) {
        this.wpsBean = wPSBean;
    }
}
