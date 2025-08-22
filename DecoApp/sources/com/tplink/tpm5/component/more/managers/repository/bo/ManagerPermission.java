package com.tplink.tpm5.component.more.managers.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

public class ManagerPermission implements Cloneable {
    @SerializedName("manager_role_list")
    private List<ManagerRoleBean> managerRoleList = new ArrayList();
    @SerializedName("permission_profile")
    private List<ManagerPermissionProfileBean> permissionProfileList = new ArrayList();

    public ManagerPermission clone() {
        try {
            return (ManagerPermission) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public List<ManagerRoleBean> getManagerRoleList() {
        return this.managerRoleList;
    }

    public List<ManagerPermissionProfileBean> getPermissionProfileList() {
        return this.permissionProfileList;
    }

    public void setManagerRoleList(List<ManagerRoleBean> list) {
        this.managerRoleList = list;
    }

    public void setPermissionProfileList(List<ManagerPermissionProfileBean> list) {
        this.permissionProfileList = list;
    }
}
