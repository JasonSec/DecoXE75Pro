package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.tplink.lib.networktoolsbox.common.router.RouterActivityPath;
import com.tplink.lib.networktoolsbox.ui.port_checker.view.PortCheckerActivity;
import java.util.Map;

public class ARouter$$Group$$portChecker implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put(RouterActivityPath.PortChecker.PAGER_MAIN, RouteMeta.build(RouteType.ACTIVITY, PortCheckerActivity.class, "/portchecker/main", "portchecker", (Map<String, Integer>) null, -1, Integer.MIN_VALUE));
    }
}
