package com.tplink.tpm5.component.more.wireless.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class WirelessRadioBean implements Serializable {
    private String channel;
    private boolean enable;
    @SerializedName("htmode")
    private String htMode;
    @SerializedName("hwmode")
    private String hwMode;
    private transient long timestamp = System.currentTimeMillis();

    public String getChannel() {
        return this.channel;
    }

    public String getHtMode() {
        return this.htMode;
    }

    public String getHwMode() {
        return this.hwMode;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setChannel(String str) {
        this.channel = str;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setHtMode(String str) {
        this.htMode = str;
    }

    public void setHwMode(String str) {
        this.hwMode = str;
    }

    public void setTimestamp(long j10) {
        this.timestamp = j10;
    }
}
