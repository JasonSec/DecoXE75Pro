package com.tplink.apps.feature.subscription.bean;

import androidx.annotation.Keep;

@Keep
public class SubscriptionMessageBean {
    private boolean supportVPN;

    public boolean isSupportVPN() {
        return this.supportVPN;
    }

    public void setSupportVPN(boolean z10) {
        this.supportVPN = z10;
    }
}
