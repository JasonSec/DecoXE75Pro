package com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoIPMultiWanProfileBean;
import java.util.ArrayList;
import java.util.List;

public class VoIPMultiWanProfilesListResult {
    @SerializedName("profile_count_max")
    private int profileCountMax;
    @SerializedName("profile_list")
    private List<VoIPMultiWanProfileBean> profileList = new ArrayList();

    public int getProfileCountMax() {
        return this.profileCountMax;
    }

    public List<VoIPMultiWanProfileBean> getProfileList() {
        return this.profileList;
    }

    public void setProfileCountMax(int i10) {
        this.profileCountMax = i10;
    }

    public void setProfileList(List<VoIPMultiWanProfileBean> list) {
        this.profileList = list;
    }
}
