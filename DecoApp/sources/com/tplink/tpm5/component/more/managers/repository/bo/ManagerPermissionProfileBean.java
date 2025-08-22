package com.tplink.tpm5.component.more.managers.repository.bo;

import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumComponent;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.NegotiationComponentBean;
import java.util.List;

public class ManagerPermissionProfileBean implements Cloneable {
    @SerializedName("forbidden_component_list")
    private List<EnumComponent> forbiddenComponentList;
    @SerializedName("lock_component_list")
    private List<NegotiationComponentBean> lockComponentList;
    @SerializedName("role")
    private EnumManagerRole role;

    public ManagerPermissionProfileBean clone() {
        try {
            return (ManagerPermissionProfileBean) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public List<EnumComponent> getForbiddenComponentList() {
        return this.forbiddenComponentList;
    }

    public List<NegotiationComponentBean> getLockComponentList() {
        return this.lockComponentList;
    }

    public EnumManagerRole getRole() {
        return this.role;
    }

    public void setForbiddenComponentList(List<EnumComponent> list) {
        this.forbiddenComponentList = list;
    }

    public void setLockComponentList(List<NegotiationComponentBean> list) {
        this.lockComponentList = list;
    }

    public void setRole(EnumManagerRole enumManagerRole) {
        this.role = enumManagerRole;
    }
}
