package com.tplink.tpm5.component.network.message.repository.bo.content;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class WebsiteSpendBeanV2 implements Serializable {
    @SerializedName("spend_online")
    private int spendOnlineTime;
    private String website;

    public int getSpendOnlineTime() {
        return this.spendOnlineTime;
    }

    public String getWebsite() {
        return this.website;
    }

    public void setSpendOnlineTime(int i10) {
        this.spendOnlineTime = i10;
    }

    public void setWebsite(String str) {
        this.website = str;
    }
}
