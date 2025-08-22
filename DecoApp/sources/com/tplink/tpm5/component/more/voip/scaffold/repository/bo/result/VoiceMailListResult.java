package com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoiceMailBean;
import java.util.List;

public class VoiceMailListResult {
    @SerializedName("all_return")
    private boolean allReturn;
    private int amount;
    @SerializedName("voice_mail_list")
    private List<VoiceMailBean> voiceMailList;

    public int getAmount() {
        return this.amount;
    }

    public List<VoiceMailBean> getVoiceMailList() {
        return this.voiceMailList;
    }

    public boolean isAllReturn() {
        return this.allReturn;
    }

    public void setAllReturn(boolean z10) {
        this.allReturn = z10;
    }

    public void setAmount(int i10) {
        this.amount = i10;
    }

    public void setVoiceMailList(List<VoiceMailBean> list) {
        this.voiceMailList = list;
    }
}
