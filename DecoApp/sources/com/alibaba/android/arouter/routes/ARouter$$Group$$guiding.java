package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.tplink.lib.networktoolsbox.ui.guiding.view.GuideActivity;
import java.util.Map;

public class ARouter$$Group$$guiding implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/guiding/Main", RouteMeta.build(RouteType.ACTIVITY, GuideActivity.class, "/guiding/main", "guiding", (Map<String, Integer>) null, -1, Integer.MIN_VALUE));
    }
}
