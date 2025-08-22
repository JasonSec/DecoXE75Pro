package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.tplink.lib.networktoolsbox.common.router.RouterActivityPath;
import com.tplink.lib.networktoolsbox.ui.settings.view.AboutActivity;
import com.tplink.lib.networktoolsbox.ui.settings.view.CommonWebActivity;
import com.tplink.lib.networktoolsbox.ui.settings.view.FeedbackActivity;
import com.tplink.lib.networktoolsbox.ui.settings.view.LicenseDetailActivity;
import com.tplink.lib.networktoolsbox.ui.settings.view.LicenseListActivity;
import java.util.Map;

public class ARouter$$Group$$about implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.ACTIVITY;
        map.put(RouterActivityPath.About.PAGER_COMMON_WEB, RouteMeta.build(routeType, CommonWebActivity.class, "/about/commonweb", "about", (Map<String, Integer>) null, -1, Integer.MIN_VALUE));
        map.put(RouterActivityPath.About.PAGER_FEEDBACK, RouteMeta.build(routeType, FeedbackActivity.class, "/about/feedback", "about", (Map<String, Integer>) null, -1, Integer.MIN_VALUE));
        map.put(RouterActivityPath.About.PAGER_LICENSE_DETAIL, RouteMeta.build(routeType, LicenseDetailActivity.class, "/about/license_detail", "about", (Map<String, Integer>) null, -1, Integer.MIN_VALUE));
        map.put(RouterActivityPath.About.PAGER_LICENSE_LIST, RouteMeta.build(routeType, LicenseListActivity.class, "/about/license_list", "about", (Map<String, Integer>) null, -1, Integer.MIN_VALUE));
        map.put(RouterActivityPath.About.PAGER_MAIN, RouteMeta.build(routeType, AboutActivity.class, "/about/main", "about", (Map<String, Integer>) null, -1, Integer.MIN_VALUE));
    }
}
