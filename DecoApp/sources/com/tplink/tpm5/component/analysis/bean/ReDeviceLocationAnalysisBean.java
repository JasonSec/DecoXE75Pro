package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class ReDeviceLocationAnalysisBean {
    @SerializedName("discover_device_list")
    private List<String> discoverDeviceList;
    @SerializedName("fap_device")
    private LocationAnalysisBean fapDeviceLocationBean;
    @SerializedName("re_device")
    private List<LocationAnalysisBean> reDeviceLocationBeans;

    public ReDeviceLocationAnalysisBean(LocationAnalysisBean locationAnalysisBean, List<LocationAnalysisBean> list, List<String> list2) {
        this.fapDeviceLocationBean = locationAnalysisBean;
        this.reDeviceLocationBeans = list;
        this.discoverDeviceList = list2;
    }

    public List<String> getDiscoverDeviceList() {
        return this.discoverDeviceList;
    }

    public LocationAnalysisBean getFapDeviceLocationBean() {
        return this.fapDeviceLocationBean;
    }

    public List<LocationAnalysisBean> getReDeviceLocationBeans() {
        return this.reDeviceLocationBeans;
    }

    public void setDiscoverDeviceList(List<String> list) {
        this.discoverDeviceList = list;
    }

    public void setFapDeviceLocationBean(LocationAnalysisBean locationAnalysisBean) {
        this.fapDeviceLocationBean = locationAnalysisBean;
    }

    public void setReDeviceLocationBeans(List<LocationAnalysisBean> list) {
        this.reDeviceLocationBeans = list;
    }
}
