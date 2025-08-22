package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity;
import java.util.Map;

public class ARouter$$Group$$wifi implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/wifi/Main", RouteMeta.build(RouteType.ACTIVITY, WirelessExamineActivity.class, "/wifi/main", "wifi", (Map<String, Integer>) null, -1, Integer.MIN_VALUE));
    }
}
