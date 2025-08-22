package com.tplink.tpm5.component.more.wan.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.wan.repository.bo.MultiWanProfileBean;
import java.util.List;

public class MultiWanInfoResult {
    @SerializedName("support_ipv4_dial_type")
    private List<String> supportIPv4DialType;
    @SerializedName("support_ipv6_dial_type")
    private List<String> supportIPv6DialType;
    @SerializedName("wan_info")
    private MultiWanProfileBean wanInfo;

    public List<String> getSupportIPv4DialType() {
        return this.supportIPv4DialType;
    }

    public List<String> getSupportIPv6DialType() {
        return this.supportIPv6DialType;
    }

    public MultiWanProfileBean getWanInfo() {
        return this.wanInfo;
    }

    public void setSupportIPv4DialType(List<String> list) {
        this.supportIPv4DialType = list;
    }

    public void setSupportIPv6DialType(List<String> list) {
        this.supportIPv6DialType = list;
    }

    public void setWanInfo(MultiWanProfileBean multiWanProfileBean) {
        this.wanInfo = multiWanProfileBean;
    }
}
