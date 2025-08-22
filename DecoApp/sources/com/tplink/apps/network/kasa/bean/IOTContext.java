package com.tplink.apps.network.kasa.bean;

import com.tplink.apps.network.kasa.base.common.DeviceContext;

public interface IOTContext {
    UserContext getAdminContext();

    DeviceContext getDeviceContext();

    UserContext getUserContext();
}
