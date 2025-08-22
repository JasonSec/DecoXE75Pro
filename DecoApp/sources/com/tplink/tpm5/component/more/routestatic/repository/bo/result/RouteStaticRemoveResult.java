package com.tplink.tpm5.component.more.routestatic.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.routestatic.repository.bo.RouteStaticRemoveBean;
import java.util.List;

public class RouteStaticRemoveResult {
    @SerializedName("route_static_list")
    private List<RouteStaticRemoveBean> routeStaticIdList;

    public List<RouteStaticRemoveBean> getRouteStaticIdList() {
        return this.routeStaticIdList;
    }

    public void setRouteStaticIdList(List<RouteStaticRemoveBean> list) {
        this.routeStaticIdList = list;
    }
}
