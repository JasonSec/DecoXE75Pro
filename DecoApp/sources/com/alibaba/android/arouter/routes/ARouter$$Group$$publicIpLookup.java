package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.tplink.lib.networktoolsbox.common.router.RouterActivityPath;
import com.tplink.lib.networktoolsbox.ui.ipLookUp.view.PublicIpLookUpActivity;
import java.util.Map;

public class ARouter$$Group$$publicIpLookup implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put(RouterActivityPath.PublicIpLookUp.PAGER_MAIN, RouteMeta.build(RouteType.ACTIVITY, PublicIpLookUpActivity.class, "/publiciplookup/main", "publiciplookup", (Map<String, Integer>) null, -1, Integer.MIN_VALUE));
    }
}
