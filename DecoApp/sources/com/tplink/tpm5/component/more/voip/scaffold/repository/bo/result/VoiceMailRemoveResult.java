package com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class VoiceMailRemoveResult {
    @SerializedName("voice_mail_list")
    private List<VoiceMailRemoveBean> voiceMailList;

    public static class VoiceMailRemoveBean {
        @SerializedName("error_code")
        private int errorCode;

        /* renamed from: id  reason: collision with root package name */
        private String f68787id;

        public int getErrorCode() {
            return this.errorCode;
        }

        public String getId() {
            return this.f68787id;
        }

        public void setErrorCode(int i10) {
            this.errorCode = i10;
        }

        public void setId(String str) {
            this.f68787id = str;
        }
    }

    public List<VoiceMailRemoveBean> getVoiceMailList() {
        return this.voiceMailList;
    }

    public void setVoiceMailList(List<VoiceMailRemoveBean> list) {
        this.voiceMailList = list;
    }
}
