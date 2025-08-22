package com.tplink.apps.feature.subscription.bean;

import androidx.annotation.Keep;

@Keep
public class BrowserInfoBean {
    private String url;

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
