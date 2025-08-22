package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.tplink.lib.networktoolsbox.common.router.RouterActivityPath;
import com.tplink.lib.networktoolsbox.ui.vpn.view.VPNActivity;
import ec.a;
import java.util.Map;

public class ARouter$$Group$$vpn implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put(RouterActivityPath.VPN.PAGER_MAIN, RouteMeta.build(RouteType.ACTIVITY, VPNActivity.class, "/vpn/main", a.c.D, (Map<String, Integer>) null, -1, Integer.MIN_VALUE));
    }
}
