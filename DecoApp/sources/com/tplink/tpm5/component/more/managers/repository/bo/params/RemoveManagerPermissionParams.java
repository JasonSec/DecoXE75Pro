package com.tplink.tpm5.component.more.managers.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class RemoveManagerPermissionParams {
    @SerializedName("manager_list")
    private List<String> managerList;

    public RemoveManagerPermissionParams(List<String> list) {
        this.managerList = list;
    }

    public List<String> getManagerList() {
        return this.managerList;
    }

    public void setManagerList(List<String> list) {
        this.managerList = list;
    }
}
