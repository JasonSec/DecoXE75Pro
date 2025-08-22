package com.tplink.nbu.bean.billing;

import com.google.gson.annotations.SerializedName;
import com.tplink.nbu.bean.billing.ServiceBean;
import java.util.List;

public class ProductGroupInfoBean {
    private boolean hasSupportedDevices;
    private int state;
    @SerializedName("productGroup")
    private String subscriptionGroup;
    private List<SubscriptionBean> subscriptionList;
    private List<ServiceBean.ServiceDeviceBean> supportedDevices;

    public static class SubscriptionBean {
        private boolean autoRenewing;
        private long expirationDateMs;
        private long remainTime;
        private String subscriptionId;

        public long getExpirationDateMs() {
            return this.expirationDateMs;
        }

        public long getRemainTime() {
            return this.remainTime;
        }

        public String getSubscriptionId() {
            return this.subscriptionId;
        }

        public boolean isAutoRenewing() {
            return this.autoRenewing;
        }

        public void setAutoRenewing(boolean z10) {
            this.autoRenewing = z10;
        }

        public void setExpirationDateMs(long j10) {
            this.expirationDateMs = j10;
        }

        public void setRemainTime(long j10) {
            this.remainTime = j10;
        }

        public void setSubscriptionId(String str) {
            this.subscriptionId = str;
        }
    }

    public int getState() {
        return this.state;
    }

    public String getSubscriptionGroup() {
        return this.subscriptionGroup;
    }

    public List<SubscriptionBean> getSubscriptionList() {
        return this.subscriptionList;
    }

    public List<ServiceBean.ServiceDeviceBean> getSupportedDevices() {
        return this.supportedDevices;
    }

    public boolean isHasSupportedDevices() {
        return this.hasSupportedDevices;
    }

    public void setHasSupportedDevices(boolean z10) {
        this.hasSupportedDevices = z10;
    }

    public void setState(int i10) {
        this.state = i10;
    }

    public void setSubscriptionGroup(String str) {
        this.subscriptionGroup = str;
    }

    public void setSubscriptionList(List<SubscriptionBean> list) {
        this.subscriptionList = list;
    }

    public void setSupportedDevices(List<ServiceBean.ServiceDeviceBean> list) {
        this.supportedDevices = list;
    }
}
