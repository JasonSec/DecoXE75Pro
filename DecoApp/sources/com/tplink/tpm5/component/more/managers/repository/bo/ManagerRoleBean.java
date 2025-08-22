package com.tplink.tpm5.component.more.managers.repository.bo;

public class ManagerRoleBean implements Cloneable {
    private boolean enable;
    private EnumManagerRole role;

    public ManagerRoleBean() {
        this.role = EnumManagerRole.UNKNOWN;
    }

    public ManagerRoleBean(EnumManagerRole enumManagerRole, boolean z10) {
        EnumManagerRole enumManagerRole2 = EnumManagerRole.UNKNOWN;
        this.role = enumManagerRole;
        this.enable = z10;
    }

    public ManagerRoleBean clone() {
        try {
            return (ManagerRoleBean) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public EnumManagerRole getRole() {
        return this.role;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setRole(EnumManagerRole enumManagerRole) {
        this.role = enumManagerRole;
    }
}
