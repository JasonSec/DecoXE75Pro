package com.tplink.tpm5.component.quicksetup.repository.bo;

import com.google.gson.annotations.SerializedName;

public class QsTssVlanBean {

    /* renamed from: id  reason: collision with root package name */
    private Integer f76494id;
    @SerializedName("ipphone")
    private QsTssIpTvBean ipPhone;
    private QsTssIpTvBean iptv;
    @SerializedName("mciptv")
    private QsTssIpTvBean mcIptv;
    private Integer priority;
    private Boolean tag;

    public Integer getId() {
        return this.f76494id;
    }

    public QsTssIpTvBean getIpPhone() {
        return this.ipPhone;
    }

    public QsTssIpTvBean getIptv() {
        return this.iptv;
    }

    public QsTssIpTvBean getMcIptv() {
        return this.mcIptv;
    }

    public Integer getPriority() {
        return this.priority;
    }

    public Boolean getTag() {
        return this.tag;
    }

    public void setId(Integer num) {
        this.f76494id = num;
    }

    public void setIpPhone(QsTssIpTvBean qsTssIpTvBean) {
        this.ipPhone = qsTssIpTvBean;
    }

    public void setIptv(QsTssIpTvBean qsTssIpTvBean) {
        this.iptv = qsTssIpTvBean;
    }

    public void setMcIptv(QsTssIpTvBean qsTssIpTvBean) {
        this.mcIptv = qsTssIpTvBean;
    }

    public void setPriority(Integer num) {
        this.priority = num;
    }

    public void setTag(Boolean bool) {
        this.tag = bool;
    }
}
