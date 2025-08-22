package com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params;

import com.google.gson.annotations.SerializedName;

public class VoiceMailUnreadListParams {
    @SerializedName("max_unread_count")
    private int maxUnreadCount;

    public VoiceMailUnreadListParams() {
    }

    public VoiceMailUnreadListParams(int i10) {
        this.maxUnreadCount = i10;
    }

    public int getMaxUnreadCount() {
        return this.maxUnreadCount;
    }

    public void setMaxUnreadCount(int i10) {
        this.maxUnreadCount = i10;
    }
}
