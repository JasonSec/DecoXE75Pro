package com.tplink.tpm5.component.quicksetup.repository.bo;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeProfileBean;
import java.io.Serializable;
import java.util.List;

public class InternetCpeBean implements Serializable {
    @SerializedName("active_profile_id")
    private Integer activeProfileId;
    @SerializedName("auto_detect_profile_id")
    private Integer autoDetectProfileId;
    @SerializedName("data_roaming")
    private Boolean dataRoaming;
    @SerializedName("default_pdp_type")
    private String defaultPdpType;
    @SerializedName("dial_status")
    private String dialStatus;
    @SerializedName("hide_isp_profile_update")
    private Boolean hideIspProfileUpdate;
    @SerializedName("inet_status")
    private String inetStatus;
    private List<CpeProfileBean> profiles;
    @SerializedName("roaming_status")
    private Boolean roamingStatus;
    @SerializedName("sim_status")
    private String simStatus;
    @SerializedName("wan_ready")
    private Boolean wanReady;

    public Integer getActiveProfileId() {
        return this.activeProfileId;
    }

    public Integer getAutoDetectProfileId() {
        return this.autoDetectProfileId;
    }

    public Boolean getDataRoaming() {
        return this.dataRoaming;
    }

    public String getDefaultPdpType() {
        return this.defaultPdpType;
    }

    public String getDialStatus() {
        return this.dialStatus;
    }

    public Boolean getHideIspProfileUpdate() {
        return this.hideIspProfileUpdate;
    }

    public String getInetStatus() {
        return this.inetStatus;
    }

    public List<CpeProfileBean> getProfiles() {
        return this.profiles;
    }

    public Boolean getRoamingStatus() {
        return this.roamingStatus;
    }

    public String getSimStatus() {
        return this.simStatus;
    }

    public Boolean getWanReady() {
        return this.wanReady;
    }

    public boolean isHideIspProfileUpdate() {
        Boolean bool = this.hideIspProfileUpdate;
        return bool != null && bool.booleanValue();
    }

    public void setActiveProfileId(Integer num) {
        this.activeProfileId = num;
    }

    public void setAutoDetectProfileId(Integer num) {
        this.autoDetectProfileId = num;
    }

    public void setDataRoaming(Boolean bool) {
        this.dataRoaming = bool;
    }

    public void setDefaultPdpType(String str) {
        this.defaultPdpType = str;
    }

    public void setDialStatus(String str) {
        this.dialStatus = str;
    }

    public void setHideIspProfileUpdate(Boolean bool) {
        this.hideIspProfileUpdate = bool;
    }

    public void setInetStatus(String str) {
        this.inetStatus = str;
    }

    public void setProfiles(List<CpeProfileBean> list) {
        this.profiles = list;
    }

    public void setRoamingStatus(Boolean bool) {
        this.roamingStatus = bool;
    }

    public void setSimStatus(String str) {
        this.simStatus = str;
    }

    public void setWanReady(Boolean bool) {
        this.wanReady = bool;
    }
}
