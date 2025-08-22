package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.tplink.lib.networktoolsbox.common.router.RouterActivityPath;
import com.tplink.lib.networktoolsbox.ui.permission.view.WifiLocationPermissionActivity;
import java.util.Map;

public class ARouter$$Group$$permission implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put(RouterActivityPath.Permission.PAGER_LOCATION_PERMISSION, RouteMeta.build(RouteType.ACTIVITY, WifiLocationPermissionActivity.class, "/permission/permission", "permission", (Map<String, Integer>) null, -1, Integer.MIN_VALUE));
    }
}
