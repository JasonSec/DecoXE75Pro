package com.tplink.nbu.bean.billing;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class DeviceSubscriptionResult {
    private List<DeviceSubscriptionBean> subscriptionList;

    public static class DeviceSubscriptionBean {
        private boolean autoRenewing;
        private long expirationDateMs;
        private long remainTime;
        private int state;
        @SerializedName("productGroup")
        private String subscriptionGroup;
        private String subscriptionId;

        public long getExpirationDateMs() {
            return this.expirationDateMs;
        }

        public long getRemainTime() {
            return this.remainTime;
        }

        public int getState() {
            return this.state;
        }

        public String getSubscriptionGroup() {
            return this.subscriptionGroup;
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

        public void setState(int i10) {
            this.state = i10;
        }

        public void setSubscriptionGroup(String str) {
            this.subscriptionGroup = str;
        }

        public void setSubscriptionId(String str) {
            this.subscriptionId = str;
        }
    }

    public List<DeviceSubscriptionBean> getSubscriptionList() {
        return this.subscriptionList;
    }

    public void setSubscriptionList(List<DeviceSubscriptionBean> list) {
        this.subscriptionList = list;
    }
}
