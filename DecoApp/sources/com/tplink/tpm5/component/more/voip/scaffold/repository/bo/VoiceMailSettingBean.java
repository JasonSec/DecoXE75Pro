package com.tplink.tpm5.component.more.voip.scaffold.repository.bo;

import androidx.annotation.Nullable;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import java.io.Serializable;
import java.util.List;

public class VoiceMailSettingBean {
    @SerializedName("default_greeting")
    private String defaultGreeting;
    private int duration;
    private boolean enable;
    @SerializedName("greeting_list")
    private List<Greeting> greetingList;
    @SerializedName("no_answer_time")
    private int noAnswerTime;
    @SerializedName("remote_access")
    private RemoteAccess remoteAccess;

    public static class Greeting implements Serializable {
        @SerializedName("greeting_id")
        private String greetingId;
        private String md5;
        @JsonAdapter(Base64TypeAdapter.class)
        private String name;

        public String getGreetingId() {
            return this.greetingId;
        }

        public String getMd5() {
            return this.md5;
        }

        public String getName() {
            return this.name;
        }

        public void setGreetingId(String str) {
            this.greetingId = str;
        }

        public void setMd5(String str) {
            this.md5 = str;
        }

        public void setName(String str) {
            this.name = str;
        }
    }

    public static class RemoteAccess implements Serializable {
        private boolean enable;
        private String pin;

        public RemoteAccess() {
        }

        public RemoteAccess(boolean z10, String str) {
            this.enable = z10;
            this.pin = str;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            RemoteAccess remoteAccess = (RemoteAccess) obj;
            if (this.enable != remoteAccess.isEnable()) {
                return false;
            }
            return this.pin.equals(remoteAccess.getPin());
        }

        public String getPin() {
            return this.pin;
        }

        public int hashCode() {
            String str = this.pin;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }

        public boolean isEnable() {
            return this.enable;
        }

        public void setEnable(boolean z10) {
            this.enable = z10;
        }

        public void setPin(String str) {
            this.pin = str;
        }
    }

    public String getDefaultGreeting() {
        return this.defaultGreeting;
    }

    public int getDuration() {
        return this.duration;
    }

    public List<Greeting> getGreetingList() {
        return this.greetingList;
    }

    public int getNoAnswerTime() {
        return this.noAnswerTime;
    }

    public RemoteAccess getRemoteAccess() {
        return this.remoteAccess;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setDefaultGreeting(String str) {
        this.defaultGreeting = str;
    }

    public void setDuration(int i10) {
        this.duration = i10;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setGreetingList(List<Greeting> list) {
        this.greetingList = list;
    }

    public void setNoAnswerTime(int i10) {
        this.noAnswerTime = i10;
    }

    public void setRemoteAccess(RemoteAccess remoteAccess2) {
        this.remoteAccess = remoteAccess2;
    }
}
