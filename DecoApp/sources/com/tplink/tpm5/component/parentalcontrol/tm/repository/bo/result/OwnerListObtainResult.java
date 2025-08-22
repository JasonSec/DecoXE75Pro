package com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import java.util.ArrayList;
import java.util.List;

public class OwnerListObtainResult {
    @SerializedName("block_website_max_count")
    private Integer blockWebsiteMaxCount;
    @SerializedName("is_ipv6_client_support")
    private boolean ipv6ClientSupport;
    @SerializedName("owner_list")
    private List<OwnerBean> ownerBeanList = new ArrayList();

    public Integer getBlockWebsiteMaxCount() {
        return this.blockWebsiteMaxCount;
    }

    public List<OwnerBean> getOwnerBeanList() {
        return this.ownerBeanList;
    }

    public boolean isIpv6ClientSupport() {
        return this.ipv6ClientSupport;
    }

    public void setBlockWebsiteMaxCount(Integer num) {
        this.blockWebsiteMaxCount = num;
    }

    public void setIpv6ClientSupport(boolean z10) {
        this.ipv6ClientSupport = z10;
    }

    public void setOwnerBeanList(List<OwnerBean> list) {
        this.ownerBeanList = list;
    }
}
