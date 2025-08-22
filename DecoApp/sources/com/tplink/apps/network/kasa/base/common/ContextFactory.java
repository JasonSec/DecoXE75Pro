package com.tplink.apps.network.kasa.base.common;

import com.tplink.apps.network.kasa.bean.DeviceContextImpl;
import com.tplink.apps.network.kasa.bean.IOTContext;
import com.tplink.apps.network.kasa.bean.IOTContextImpl;
import com.tplink.apps.network.kasa.bean.UserContext;
import com.tplink.apps.network.kasa.bean.UserContextImpl;
import com.tplink.apps.network.kasa.bean.UserDevice;

public class ContextFactory {
    private ContextFactory() {
    }

    public static IOTContext cloneIOTContext(IOTContext iOTContext, boolean z10) {
        return newIOTContext(iOTContext.getUserContext(), ((DeviceContextImpl) iOTContext.getDeviceContext().clone()).setIsLocal(Boolean.valueOf(z10)));
    }

    public static IOTContext newIOTContext(UserContext userContext, DeviceContext deviceContext) {
        return new IOTContextImpl(userContext, deviceContext);
    }

    public static UserContext newUserContext(String str, String str2, UserDevice userDevice) {
        return new UserContextImpl(str, str2, userDevice);
    }
}
