package com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoiceMailBean;
import java.util.List;

public class VoiceMailUnreadListResult {
    @SerializedName("unread_count")
    private int unreadCount;
    @SerializedName("voice_mail_list")
    private List<VoiceMailBean> voiceMailList;

    public int getUnreadCount() {
        return this.unreadCount;
    }

    public List<VoiceMailBean> getVoiceMailList() {
        return this.voiceMailList;
    }

    public void setUnreadCount(int i10) {
        this.unreadCount = i10;
    }

    public void setUnreadCountDecrease() {
        int i10 = this.unreadCount;
        if (i10 > 0) {
            this.unreadCount = i10 - 1;
        }
    }

    public void setVoiceMailList(List<VoiceMailBean> list) {
        this.voiceMailList = list;
    }
}
