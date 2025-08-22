package com.tplink.apps.feature.subscription.bean.analysis;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import rd.b;

@Keep
public class SubscriptionApplyingBean {
    private String result;
    private long time;
    private String userId;

    public SubscriptionApplyingBean() {
    }

    public SubscriptionApplyingBean(long j10, String str, boolean z10) {
        this.time = j10;
        this.userId = str;
        this.result = z10 ? "success" : "failure";
    }

    public String getResult() {
        return this.result;
    }

    public long getTime() {
        return this.time;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setResult(String str) {
        this.result = str;
    }

    public void setTime(long j10) {
        this.time = j10;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
