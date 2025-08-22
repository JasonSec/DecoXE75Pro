package com.tplink.tpm5.component.more.wan.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.wan.repository.bo.MultiWanProfileBean;
import java.util.ArrayList;
import java.util.List;

public class MultiWanProfilesListResult {
    @SerializedName("profile_count_max")
    private int profileCountMax;
    @SerializedName("profile_list")
    private List<MultiWanProfileBean> profileList = new ArrayList();

    public int getProfileCountMax() {
        return this.profileCountMax;
    }

    public List<MultiWanProfileBean> getProfileList() {
        return this.profileList;
    }

    public void setProfileCountMax(int i10) {
        this.profileCountMax = i10;
    }

    public void setProfileList(List<MultiWanProfileBean> list) {
        this.profileList = list;
    }
}
