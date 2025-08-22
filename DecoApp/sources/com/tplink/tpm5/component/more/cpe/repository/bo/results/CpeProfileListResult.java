package com.tplink.tpm5.component.more.cpe.repository.bo.results;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeProfileBean;
import java.util.ArrayList;
import java.util.List;

public class CpeProfileListResult {
    @SerializedName("default_pdp_type")
    private String defaultPdpType;
    @SerializedName("isp_profile_max_count")
    private int ispProfileMaxCount = 8;
    @SerializedName("profiles")
    private List<CpeProfileBean> profileList = new ArrayList();
    @SerializedName("user_profile_max_count")
    private int userProfileMaxCount = 8;
    @SerializedName("isp_profile_ver")
    private String version;

    public String getDefaultPdpType() {
        return this.defaultPdpType;
    }

    public int getIspProfileMaxCount() {
        return this.ispProfileMaxCount;
    }

    public List<CpeProfileBean> getProfileList() {
        return this.profileList;
    }

    public int getUserProfileMaxCount() {
        return this.userProfileMaxCount;
    }

    public String getVersion() {
        return this.version;
    }

    public void setDefaultPdpType(String str) {
        this.defaultPdpType = str;
    }

    public void setIspProfileMaxCount(int i10) {
        this.ispProfileMaxCount = i10;
    }

    public void setProfileList(List<CpeProfileBean> list) {
        this.profileList = list;
    }

    public void setUserProfileMaxCount(int i10) {
        this.userProfileMaxCount = i10;
    }

    public void setVersion(String str) {
        this.version = str;
    }
}
