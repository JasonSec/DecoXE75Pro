package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.tplink.lib.networktoolsbox.ui.monitor.view.MonitorActivity;
import java.util.Map;

public class ARouter$$Group$$landing implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/landing/Main", RouteMeta.build(RouteType.ACTIVITY, MonitorActivity.class, "/landing/main", "landing", (Map<String, Integer>) null, -1, Integer.MIN_VALUE));
    }
}
