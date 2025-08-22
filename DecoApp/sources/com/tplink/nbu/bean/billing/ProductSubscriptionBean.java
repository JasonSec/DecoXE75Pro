package com.tplink.nbu.bean.billing;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class ProductSubscriptionBean {
    @SerializedName("productGroup")
    private String subscriptionGroup;
    private List<SubscriptionBean> subscriptionList;

    public static class SubscriptionBean {
        private long autoRenewDateMs;
        private List<SubscriptionDeviceBean> boundDeviceList;
        private long expirationDateMs;
        private String productId;
        private String subscriptionId;

        public long getAutoRenewDateMs() {
            return this.autoRenewDateMs;
        }

        public List<SubscriptionDeviceBean> getBoundDeviceList() {
            return this.boundDeviceList;
        }

        public long getExpirationDateMs() {
            return this.expirationDateMs;
        }

        public String getProductId() {
            return this.productId;
        }

        public String getSubscriptionId() {
            return this.subscriptionId;
        }

        public void setAutoRenewDateMs(long j10) {
            this.autoRenewDateMs = j10;
        }

        public void setBoundDeviceList(List<SubscriptionDeviceBean> list) {
            this.boundDeviceList = list;
        }

        public void setExpirationDateMs(long j10) {
            this.expirationDateMs = j10;
        }

        public void setProductId(String str) {
            this.productId = str;
        }

        public void setSubscriptionId(String str) {
            this.subscriptionId = str;
        }
    }

    public static class SubscriptionDeviceBean {
        private String alias;
        private String deviceId;
        private String deviceMac;
        private int status;

        public String getAlias() {
            return this.alias;
        }

        public String getDeviceId() {
            return this.deviceId;
        }

        public String getDeviceMac() {
            return this.deviceMac;
        }

        public int getStatus() {
            return this.status;
        }

        public boolean isActivateSuccess() {
            int i10 = this.status;
            return i10 == 0 || i10 == 100 || i10 == 200;
        }

        public void setAlias(String str) {
            this.alias = str;
        }

        public void setDeviceId(String str) {
            this.deviceId = str;
        }

        public void setDeviceMac(String str) {
            this.deviceMac = str;
        }

        public void setStatus(int i10) {
            this.status = i10;
        }
    }

    public String getSubscriptionGroup() {
        return this.subscriptionGroup;
    }

    public List<SubscriptionBean> getSubscriptionList() {
        return this.subscriptionList;
    }

    public void setSubscriptionGroup(String str) {
        this.subscriptionGroup = str;
    }

    public void setSubscriptionList(List<SubscriptionBean> list) {
        this.subscriptionList = list;
    }
}
