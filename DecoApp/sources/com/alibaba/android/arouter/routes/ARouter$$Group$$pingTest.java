package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.tplink.lib.networktoolsbox.common.router.RouterActivityPath;
import com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel;
import com.tplink.lib.networktoolsbox.ui.pingTest.view.PingTestActivity;
import com.tplink.lib.networktoolsbox.ui.pingTest.view.PingTestSituationActivity;
import java.util.Map;

public class ARouter$$Group$$pingTest implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.ACTIVITY;
        map.put(RouterActivityPath.PingTest.PAGER_MAIN, RouteMeta.build(routeType, PingTestActivity.class, "/pingtest/main", MonitorViewModel.GA_PING_TEST, (Map<String, Integer>) null, -1, Integer.MIN_VALUE));
        map.put(RouterActivityPath.PingTest.PAGER_SITUATION, RouteMeta.build(routeType, PingTestSituationActivity.class, "/pingtest/situation", MonitorViewModel.GA_PING_TEST, (Map<String, Integer>) null, -1, Integer.MIN_VALUE));
    }
}
