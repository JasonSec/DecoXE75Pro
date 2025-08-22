package com.tplink.tpm5.component.more.vlan.repository.bo.results;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.vlan.repository.bo.IPTVMultiWanProfileBean;
import java.util.ArrayList;
import java.util.List;

public class IPTVMultiWanProfilesListResult {
    @SerializedName("profile_list")
    private List<IPTVMultiWanProfileBean> profileList = new ArrayList();

    public List<IPTVMultiWanProfileBean> getProfileList() {
        return this.profileList;
    }

    public void setProfileList(List<IPTVMultiWanProfileBean> list) {
        this.profileList = list;
    }
}
