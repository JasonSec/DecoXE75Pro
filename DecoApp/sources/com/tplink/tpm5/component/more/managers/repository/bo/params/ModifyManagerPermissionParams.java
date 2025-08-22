package com.tplink.tpm5.component.more.managers.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.managers.repository.bo.ManagerRoleBean;
import java.util.List;

public class ModifyManagerPermissionParams {
    @SerializedName("manager_role_list")
    private List<ManagerRoleBean> managerRoleList;

    public ModifyManagerPermissionParams() {
    }

    public ModifyManagerPermissionParams(List<ManagerRoleBean> list) {
        this.managerRoleList = list;
    }

    public List<ManagerRoleBean> getManagerRoleList() {
        return this.managerRoleList;
    }

    public void setManagerRoleList(List<ManagerRoleBean> list) {
        this.managerRoleList = list;
    }
}
