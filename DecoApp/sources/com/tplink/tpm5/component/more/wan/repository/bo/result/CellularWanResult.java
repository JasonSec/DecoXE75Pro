package com.tplink.tpm5.component.more.wan.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.wan.repository.bo.IPv6InfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4WanBean;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class CellularWanResult implements Serializable {
    private static final long serialVersionUID = -7613210557960339018L;
    @SerializedName("ipv4_info")
    private WanIPv4Result ipv4Info;
    @SerializedName("ipv6_info")
    private WanIPv6Result ipv6Info;
    @SerializedName("wan_status")
    private String wanStatus;

    @Retention(RetentionPolicy.SOURCE)
    public @interface CellularWanStatus {
        public static final String DISABLED = "disabled";
        public static final String ENABLED = "enabled";
        public static final String OFFLINE = "offline";
        public static final String STAND_BY = "stand_by";
    }

    public IPv4WanBean getIPv4WanBean() {
        WanIPv4Result wanIPv4Result = this.ipv4Info;
        if (wanIPv4Result == null) {
            return null;
        }
        return wanIPv4Result.getIPv4WanBean();
    }

    public IPv6InfoBean getIPv6InfoBean() {
        if (this.ipv6Info == null) {
            return null;
        }
        IPv6InfoBean iPv6InfoBean = new IPv6InfoBean();
        iPv6InfoBean.setEnable(this.ipv6Info.isEnableIPv6());
        iPv6InfoBean.setIPv6WanBean(this.ipv6Info.getIPv6WanBean());
        iPv6InfoBean.setIPv6LanBean(this.ipv6Info.getIPv6LanBean());
        return iPv6InfoBean;
    }

    public WanIPv4Result getIpv4Info() {
        return this.ipv4Info;
    }

    public WanIPv6Result getIpv6Info() {
        return this.ipv6Info;
    }

    public String getWanStatus() {
        return this.wanStatus;
    }

    public void setIpv4Info(WanIPv4Result wanIPv4Result) {
        this.ipv4Info = wanIPv4Result;
    }

    public void setIpv6Info(WanIPv6Result wanIPv6Result) {
        this.ipv6Info = wanIPv6Result;
    }

    public void setWanStatus(String str) {
        this.wanStatus = str;
    }
}
