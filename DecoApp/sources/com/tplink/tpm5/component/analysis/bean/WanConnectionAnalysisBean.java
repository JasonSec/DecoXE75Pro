package com.tplink.tpm5.component.analysis.bean;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import rd.b;

public class WanConnectionAnalysisBean {
    @SerializedName("wan")
    private WanConnectionInfoAnalysisBean wanConnectionInfoAnalysisBean;

    public static class WanConnectionInfoAnalysisBean {
        @SerializedName("ipv4")
        private IpInfoAnalysisBean ipv4InfoAnalysisBean;
        @SerializedName("ipv6")
        private IpInfoAnalysisBean ipv6InfoAnalysisBean;

        public IpInfoAnalysisBean getIpv4InfoAnalysisBean() {
            return this.ipv4InfoAnalysisBean;
        }

        public IpInfoAnalysisBean getIpv6InfoAnalysisBean() {
            return this.ipv6InfoAnalysisBean;
        }

        public void setIpv4InfoAnalysisBean(IpInfoAnalysisBean ipInfoAnalysisBean) {
            this.ipv4InfoAnalysisBean = ipInfoAnalysisBean;
        }

        public void setIpv6InfoAnalysisBean(IpInfoAnalysisBean ipInfoAnalysisBean) {
            this.ipv6InfoAnalysisBean = ipInfoAnalysisBean;
        }
    }

    public WanConnectionInfoAnalysisBean getWanConnectionInfoAnalysisBean() {
        return this.wanConnectionInfoAnalysisBean;
    }

    public void setWanConnectionInfoAnalysisBean(WanConnectionInfoAnalysisBean wanConnectionInfoAnalysisBean2) {
        this.wanConnectionInfoAnalysisBean = wanConnectionInfoAnalysisBean2;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
