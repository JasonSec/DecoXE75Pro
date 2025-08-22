package com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class VoiceMailModifyParams {
    @SerializedName("voice_mail_list")
    private List<VoiceMailModifyBean> voiceMailList;

    public static class VoiceMailModifyBean {

        /* renamed from: id  reason: collision with root package name */
        private String f68782id;
        private String status;

        public VoiceMailModifyBean() {
        }

        public VoiceMailModifyBean(String str) {
            this.f68782id = str;
        }

        public VoiceMailModifyBean(String str, String str2) {
            this.f68782id = str;
            this.status = str2;
        }

        public String getId() {
            return this.f68782id;
        }

        public String getStatus() {
            return this.status;
        }

        public void setId(String str) {
            this.f68782id = str;
        }

        public void setStatus(String str) {
            this.status = str;
        }
    }

    public VoiceMailModifyParams() {
    }

    public VoiceMailModifyParams(List<VoiceMailModifyBean> list) {
        this.voiceMailList = list;
    }

    public List<VoiceMailModifyBean> getVoiceMailList() {
        return this.voiceMailList;
    }

    public void setVoiceMailList(List<VoiceMailModifyBean> list) {
        this.voiceMailList = list;
    }
}
