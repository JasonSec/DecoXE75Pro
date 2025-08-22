package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.alibaba.android.arouter.facade.template.IRouteRoot;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import ec.a;
import java.util.Map;

public class ARouter$$Root$$libNetworkToolsBox implements IRouteRoot {
    public void loadInto(Map<String, Class<? extends IRouteGroup>> map) {
        map.put("about", ARouter$$Group$$about.class);
        map.put(ModuleType.MODULE_TYPE.CAMERA, ARouter$$Group$$camera.class);
        map.put("guiding", ARouter$$Group$$guiding.class);
        map.put("landing", ARouter$$Group$$landing.class);
        map.put("macLookup", ARouter$$Group$$macLookup.class);
        map.put("permission", ARouter$$Group$$permission.class);
        map.put("pingTest", ARouter$$Group$$pingTest.class);
        map.put("portChecker", ARouter$$Group$$portChecker.class);
        map.put("publicIpLookup", ARouter$$Group$$publicIpLookup.class);
        map.put("speedTest", ARouter$$Group$$speedTest.class);
        map.put(ModuleType.MODULE_TYPE.TERMINAL, ARouter$$Group$$terminal.class);
        map.put(a.c.D, ARouter$$Group$$vpn.class);
        map.put("wifi", ARouter$$Group$$wifi.class);
        map.put("wifiInterfer", ARouter$$Group$$wifiInterfer.class);
    }
}
