package com.tplink.tpm5.component.more.managers.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.managers.repository.bo.ManagerConfigBean;
import java.util.List;

public class ModifyManagerPermissionV2Params {
    @SerializedName("manager_config_list")
    private List<ManagerConfigBean> managerConfigList;

    public ModifyManagerPermissionV2Params() {
    }

    public ModifyManagerPermissionV2Params(List<ManagerConfigBean> list) {
        this.managerConfigList = list;
    }

    public List<ManagerConfigBean> getManagerConfigList() {
        return this.managerConfigList;
    }

    public void setManagerConfigList(List<ManagerConfigBean> list) {
        this.managerConfigList = list;
    }
}
