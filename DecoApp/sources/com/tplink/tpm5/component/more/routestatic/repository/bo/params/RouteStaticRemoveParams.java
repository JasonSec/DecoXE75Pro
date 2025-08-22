package com.tplink.tpm5.component.more.routestatic.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class RouteStaticRemoveParams {
    @SerializedName("route_static_id_list")
    private List<String> routeStaticIdList;

    public List<String> getRouteStaticIdList() {
        return this.routeStaticIdList;
    }

    public void setRouteStaticIdList(List<String> list) {
        this.routeStaticIdList = list;
    }
}
