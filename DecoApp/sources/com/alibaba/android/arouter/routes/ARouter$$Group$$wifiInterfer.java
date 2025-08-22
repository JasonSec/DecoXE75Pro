package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.tplink.lib.networktoolsbox.common.router.RouterActivityPath;
import com.tplink.lib.networktoolsbox.ui.wifi_interfer.view.WifiInterferActivity;
import java.util.Map;

public class ARouter$$Group$$wifiInterfer implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put(RouterActivityPath.WifiInterfer.PAGER_MAIN, RouteMeta.build(RouteType.ACTIVITY, WifiInterferActivity.class, "/wifiinterfer/main", "wifiinterfer", (Map<String, Integer>) null, -1, Integer.MIN_VALUE));
    }
}
