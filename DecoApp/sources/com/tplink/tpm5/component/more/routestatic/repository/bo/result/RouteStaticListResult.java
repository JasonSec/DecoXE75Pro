package com.tplink.tpm5.component.more.routestatic.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.routestatic.repository.bo.RouteStaticBean;
import java.util.List;

public class RouteStaticListResult {
    @SerializedName("interface")
    private List<String> interfaceTypeList;
    @SerializedName("max_count")
    private int maxCount;
    @SerializedName("route_static_list")
    private List<RouteStaticBean> routeStaticList;

    public List<String> getInterfaceTypeList() {
        return this.interfaceTypeList;
    }

    public int getMaxCount() {
        return this.maxCount;
    }

    public List<RouteStaticBean> getRouteStaticList() {
        return this.routeStaticList;
    }

    public void setInterfaceTypeList(List<String> list) {
        this.interfaceTypeList = list;
    }

    public void setMaxCount(int i10) {
        this.maxCount = i10;
    }

    public void setRouteStaticList(List<RouteStaticBean> list) {
        this.routeStaticList = list;
    }
}
