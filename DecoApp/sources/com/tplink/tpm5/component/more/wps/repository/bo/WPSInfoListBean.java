package com.tplink.tpm5.component.more.wps.repository.bo;

import java.util.List;

public class WPSInfoListBean {
    private boolean enable;
    private List<WPSInfoBean> wpsInfoBeans;

    public WPSInfoListBean() {
    }

    public WPSInfoListBean(boolean z10, List<WPSInfoBean> list) {
        this.enable = z10;
        this.wpsInfoBeans = list;
    }

    public List<WPSInfoBean> getWpsInfoBeans() {
        return this.wpsInfoBeans;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setWpsInfoBeans(List<WPSInfoBean> list) {
        this.wpsInfoBeans = list;
    }
}
