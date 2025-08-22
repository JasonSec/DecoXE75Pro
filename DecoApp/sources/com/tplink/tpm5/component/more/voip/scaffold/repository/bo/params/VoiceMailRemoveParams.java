package com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class VoiceMailRemoveParams {
    @SerializedName("voice_mail_list")
    private List<String> voiceMailList;

    public VoiceMailRemoveParams() {
    }

    public VoiceMailRemoveParams(List<String> list) {
        this.voiceMailList = list;
    }

    public List<String> getVoiceMailList() {
        return this.voiceMailList;
    }

    public void setVoiceMailList(List<String> list) {
        this.voiceMailList = list;
    }
}
