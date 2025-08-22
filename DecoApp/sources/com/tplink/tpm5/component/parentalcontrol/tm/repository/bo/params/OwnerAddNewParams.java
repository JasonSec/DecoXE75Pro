package com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import java.util.ArrayList;
import java.util.List;

public class OwnerAddNewParams {
    @SerializedName("owner_list")
    private List<OwnerBean> ownerBeanList;

    public OwnerAddNewParams() {
        this.ownerBeanList = new ArrayList();
    }

    public OwnerAddNewParams(List<OwnerBean> list) {
        new ArrayList();
        this.ownerBeanList = list;
    }

    public List<OwnerBean> getOwnerBeanList() {
        return this.ownerBeanList;
    }

    public void setOwnerBeanList(List<OwnerBean> list) {
        this.ownerBeanList = list;
    }
}
