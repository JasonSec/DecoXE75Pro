package com.tplink.tpm5.component.more.routestatic.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.routestatic.repository.bo.RouteStaticBean;
import java.util.List;

public class RouteSystemListResult {
    @SerializedName("route_system_list")
    private List<RouteStaticBean> routeSystemList;

    public List<RouteStaticBean> getRouteSystemList() {
        return this.routeSystemList;
    }

    public void setRouteSystemList(List<RouteStaticBean> list) {
        this.routeSystemList = list;
    }
}
