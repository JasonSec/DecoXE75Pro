package com.tplink.tpm5.component.more.vlan.repository.bo;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import com.tplink.tpm5.component.more.iptv.repository.bo.EnumIPTVType;
import java.io.Serializable;
import java.util.List;

public class VlanBean implements Serializable, Cloneable {
    private Boolean enable;
    @SerializedName("enable_dhcp_option")
    private Boolean enableDhcpOption;
    @SerializedName("iptv_tag_802_1q")
    private Boolean enableIptvQTag;
    @SerializedName("tag_802_1q")
    private Boolean enableQTag;

    /* renamed from: id  reason: collision with root package name */
    private Integer f65794id;
    @SerializedName("iptv_enable")
    private Boolean iptvEnable;
    @SerializedName("iptv_isp_name")
    @JsonAdapter(Base64TypeAdapter.class)
    private String iptvIspName;
    @SerializedName("iptv_mode")
    private EnumIPTVType iptvMode;
    @SerializedName("iptv_port")
    private IPTVPortBean iptvPort;
    @SerializedName("iptv_id")
    private Integer iptvVlanId;
    @SerializedName("iptv_priority")
    private Integer iptvVlanPriority;
    @SerializedName("iptv_wan")
    private IPTVWanBean iptvWan;
    @SerializedName("isp_name")
    @JsonAdapter(Base64TypeAdapter.class)
    private String ispName;
    private Integer priority;
    @SerializedName("support_dial_types")
    private List<String> supportDialTypes;
    @SerializedName("support_iptv_802_1q")
    private Boolean supportIptvQTag;
    @SerializedName("support_tag_802_1q")
    private Boolean supportQTag;
    @SerializedName("trained_xdsl_mode")
    private String trainedXdslMode;
    private String type;
    @SerializedName("vendor_ids")
    private List<String> vendorIds;

    public VlanBean() {
    }

    public VlanBean(Integer num, Integer num2, Boolean bool, Boolean bool2, String str, Boolean bool3, List<String> list) {
        this.iptvVlanId = num;
        this.iptvVlanPriority = num2;
        this.enableIptvQTag = bool;
        this.supportIptvQTag = bool2;
        this.type = str;
        this.enableDhcpOption = bool3;
        this.vendorIds = list;
    }

    public VlanBean clone() {
        try {
            return (VlanBean) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public Boolean getEnableDhcpOption() {
        return this.enableDhcpOption;
    }

    public Boolean getEnableIptvQTag() {
        return this.enableIptvQTag;
    }

    public Boolean getEnableQTag() {
        return this.enableQTag;
    }

    public Integer getId() {
        return this.f65794id;
    }

    public Boolean getIptvEnable() {
        return this.iptvEnable;
    }

    public String getIptvIspName() {
        return this.iptvIspName;
    }

    public EnumIPTVType getIptvMode() {
        return this.iptvMode;
    }

    public IPTVPortBean getIptvPort() {
        return this.iptvPort;
    }

    public Integer getIptvVlanId() {
        return this.iptvVlanId;
    }

    public Integer getIptvVlanPriority() {
        return this.iptvVlanPriority;
    }

    public IPTVWanBean getIptvWan() {
        return this.iptvWan;
    }

    public String getIspName() {
        return this.ispName;
    }

    public Integer getPriority() {
        return this.priority;
    }

    public List<String> getSupportDialTypes() {
        return this.supportDialTypes;
    }

    public Boolean getSupportIptvQTag() {
        return this.supportIptvQTag;
    }

    public Boolean getSupportQTag() {
        return this.supportQTag;
    }

    public String getTrainedXdslMode() {
        return this.trainedXdslMode;
    }

    public String getType() {
        return this.type;
    }

    public List<String> getVendorIds() {
        return this.vendorIds;
    }

    public int getVlanId() {
        Integer num = this.f65794id;
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public void setEnableDhcpOption(Boolean bool) {
        this.enableDhcpOption = bool;
    }

    public void setEnableIptvQTag(Boolean bool) {
        this.enableIptvQTag = bool;
    }

    public void setEnableQTag(Boolean bool) {
        this.enableQTag = bool;
    }

    public void setId(Integer num) {
        this.f65794id = num;
    }

    public void setIptvEnable(Boolean bool) {
        this.iptvEnable = bool;
    }

    public void setIptvIspName(String str) {
        this.iptvIspName = str;
    }

    public void setIptvMode(EnumIPTVType enumIPTVType) {
        this.iptvMode = enumIPTVType;
    }

    public void setIptvPort(IPTVPortBean iPTVPortBean) {
        this.iptvPort = iPTVPortBean;
    }

    public void setIptvVlanId(Integer num) {
        this.iptvVlanId = num;
    }

    public void setIptvVlanPriority(Integer num) {
        this.iptvVlanPriority = num;
    }

    public void setIptvWan(IPTVWanBean iPTVWanBean) {
        this.iptvWan = iPTVWanBean;
    }

    public void setIspName(String str) {
        this.ispName = str;
    }

    public void setPriority(Integer num) {
        this.priority = num;
    }

    public void setSupportDialTypes(List<String> list) {
        this.supportDialTypes = list;
    }

    public void setSupportIptvQTag(Boolean bool) {
        this.supportIptvQTag = bool;
    }

    public void setSupportQTag(Boolean bool) {
        this.supportQTag = bool;
    }

    public void setTrainedXdslMode(String str) {
        this.trainedXdslMode = str;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setVendorIds(List<String> list) {
        this.vendorIds = list;
    }

    public void sortPorts() {
        IPTVPortBean iPTVPortBean = this.iptvPort;
        if (iPTVPortBean != null) {
            iPTVPortBean.sortPorts();
        }
    }
}
