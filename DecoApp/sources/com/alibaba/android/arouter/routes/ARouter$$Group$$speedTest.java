package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.tplink.lib.networktoolsbox.common.router.RouterActivityPath;
import com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel;
import com.tplink.lib.networktoolsbox.ui.speedTest.view.SpeedTestActivity;
import java.util.Map;

public class ARouter$$Group$$speedTest implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put(RouterActivityPath.SpeedTest.PAGER_MAIN, RouteMeta.build(RouteType.ACTIVITY, SpeedTestActivity.class, "/speedtest/main", MonitorViewModel.GA_SPEED_TEST, (Map<String, Integer>) null, -1, Integer.MIN_VALUE));
    }
}
