package com.tplink.tpm5.component.more.voip.scaffold.repository.bo;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import java.util.List;

public class TelephonyDeviceBean {
    @SerializedName("dect_id")
    private String dectId;
    @SerializedName("incoming_number")
    private List<String> incomingNumber;
    @SerializedName("mic_gain")
    private Integer micGain;
    @JsonAdapter(Base64TypeAdapter.class)
    private String name;
    @SerializedName("outgoing_number")
    private String outgoingNumber;
    @SerializedName("phone_id")
    private String phoneId;
    @SerializedName("speaker_gain")
    private Integer speakerGain;
    @SerializedName("vad_support")
    private Boolean vadSupport;

    public TelephonyDeviceBean() {
    }

    public TelephonyDeviceBean(String str, String str2, String str3, String str4, List<String> list, boolean z10, int i10, int i11) {
        if (str != null) {
            this.phoneId = str;
        }
        if (str2 != null) {
            this.dectId = str2;
        }
        this.name = str3;
        this.outgoingNumber = str4;
        this.incomingNumber = list;
        this.vadSupport = Boolean.valueOf(z10);
        this.speakerGain = Integer.valueOf(i10);
        this.micGain = Integer.valueOf(i11);
    }

    public String getDectId() {
        return this.dectId;
    }

    public List<String> getIncomingNumber() {
        return this.incomingNumber;
    }

    public Integer getMicGain() {
        return this.micGain;
    }

    public String getName() {
        return this.name;
    }

    public String getOutgoingNumber() {
        return this.outgoingNumber;
    }

    public String getPhoneId() {
        return this.phoneId;
    }

    public Integer getSpeakerGain() {
        return this.speakerGain;
    }

    public Boolean getVadSupport() {
        return this.vadSupport;
    }

    public void merge(TelephonyDeviceBean telephonyDeviceBean) {
        if (telephonyDeviceBean != null) {
            String str = telephonyDeviceBean.phoneId;
            if (str != null) {
                this.phoneId = str;
            }
            String str2 = telephonyDeviceBean.dectId;
            if (str2 != null) {
                this.dectId = str2;
            }
            String str3 = telephonyDeviceBean.name;
            if (str3 != null) {
                this.name = str3;
            }
            List<String> list = telephonyDeviceBean.incomingNumber;
            if (list != null) {
                this.incomingNumber = list;
            }
            String str4 = telephonyDeviceBean.outgoingNumber;
            if (str4 != null) {
                this.outgoingNumber = str4;
            }
            Boolean bool = telephonyDeviceBean.vadSupport;
            if (bool != null) {
                this.vadSupport = bool;
            }
            Integer num = telephonyDeviceBean.speakerGain;
            if (num != null) {
                this.speakerGain = num;
            }
            Integer num2 = telephonyDeviceBean.micGain;
            if (num2 != null) {
                this.micGain = num2;
            }
        }
    }

    public void setDectId(String str) {
        this.dectId = str;
    }

    public void setIncomingNumber(List<String> list) {
        this.incomingNumber = list;
    }

    public void setMicGain(Integer num) {
        this.micGain = num;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOutgoingNumber(String str) {
        this.outgoingNumber = str;
    }

    public void setPhoneId(String str) {
        this.phoneId = str;
    }

    public void setSpeakerGain(Integer num) {
        this.speakerGain = num;
    }

    public void setVadSupport(Boolean bool) {
        this.vadSupport = bool;
    }
}
