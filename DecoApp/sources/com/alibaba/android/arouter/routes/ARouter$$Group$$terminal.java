package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import com.tplink.lib.networktoolsbox.common.router.RouterActivityPath;
import com.tplink.lib.networktoolsbox.ui.terminal.view.TerminalSearchActivity;
import java.util.Map;

public class ARouter$$Group$$terminal implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put(RouterActivityPath.Device.PAGER_MAIN, RouteMeta.build(RouteType.ACTIVITY, TerminalSearchActivity.class, "/terminal/main", ModuleType.MODULE_TYPE.TERMINAL, (Map<String, Integer>) null, -1, Integer.MIN_VALUE));
    }
}
