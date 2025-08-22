package com.tplink.tpm5.component.more.easymesh.repository.bo;

public class EasyMeshInfoBean {
    private boolean enable;

    public EasyMeshInfoBean() {
    }

    public EasyMeshInfoBean(boolean z10) {
        this.enable = z10;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }
}
