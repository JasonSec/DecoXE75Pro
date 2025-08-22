package com.tplink.nbu.bean.billing;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

public class ServiceBean {
    private boolean autoRenewing;
    private long expiredDateMs;
    private boolean ownSupportedDevices;
    private long remainTime;
    private String serviceId;
    private int state;
    private List<ServiceDeviceBean> supportedDevices;

    public static class ServiceDeviceBean {
        private String deviceId;
        private int state;

        public String getDeviceId() {
            return this.deviceId;
        }

        public int getState() {
            return this.state;
        }

        public void setDeviceId(String str) {
            this.deviceId = str;
        }

        public void setState(int i10) {
            this.state = i10;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ServiceState {
        public static final int AVAILABLE = 1;
        public static final int EXPIRED = 2;
        public static final int NO_PURCHASE_RECORD = 0;
    }

    public long getExpiredDateMs() {
        return this.expiredDateMs;
    }

    public long getRealRemainTime() {
        if (this.state != 1) {
            return 0;
        }
        if (this.autoRenewing) {
            return Long.MAX_VALUE;
        }
        long j10 = this.remainTime;
        if (j10 < 0) {
            return 0;
        }
        return j10;
    }

    public long getRemainTime() {
        return this.remainTime;
    }

    public String getServiceId() {
        return this.serviceId;
    }

    public int getState() {
        return this.state;
    }

    public List<ServiceDeviceBean> getSupportedDevices() {
        return this.supportedDevices;
    }

    public boolean isAutoRenewing() {
        return this.autoRenewing;
    }

    public boolean isOwnSupportedDevices() {
        return this.ownSupportedDevices;
    }

    public void setAutoRenewing(boolean z10) {
        this.autoRenewing = z10;
    }

    public void setExpiredDateMs(long j10) {
        this.expiredDateMs = j10;
    }

    public void setOwnSupportedDevices(boolean z10) {
        this.ownSupportedDevices = z10;
    }

    public void setRemainTime(long j10) {
        this.remainTime = j10;
    }

    public void setServiceId(String str) {
        this.serviceId = str;
    }

    public void setState(int i10) {
        this.state = i10;
    }

    public void setSupportedDevices(List<ServiceDeviceBean> list) {
        this.supportedDevices = list;
    }
}
