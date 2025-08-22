package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import com.tplink.lib.networktoolsbox.common.router.RouterActivityPath;
import com.tplink.lib.networktoolsbox.ui.camera_detection.view.CameraDetectionActivity;
import com.tplink.lib.networktoolsbox.ui.camera_detection.view.CameraManualDetectActivity;
import java.util.Map;

public class ARouter$$Group$$camera implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.ACTIVITY;
        map.put(RouterActivityPath.CameraDevice.PAGER_MAIN, RouteMeta.build(routeType, CameraDetectionActivity.class, "/camera/main", ModuleType.MODULE_TYPE.CAMERA, (Map<String, Integer>) null, -1, Integer.MIN_VALUE));
        map.put(RouterActivityPath.CameraDevice.PAGER_SECOND, RouteMeta.build(routeType, CameraManualDetectActivity.class, "/camera/second", ModuleType.MODULE_TYPE.CAMERA, (Map<String, Integer>) null, -1, Integer.MIN_VALUE));
    }
}
