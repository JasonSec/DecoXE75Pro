package com.tplink.apps.network.tapo.repository.base;

import androidx.annotation.NonNull;
import com.tplink.apps.network.tapo.TPIoTDeviceContext;
import com.tplink.apps.network.tapo.repository.base.c;

public class d {
    private d() {
    }

    public static <T extends b> T a(@NonNull TPIoTDeviceContext tPIoTDeviceContext, @NonNull Class<T> cls) {
        return c(tPIoTDeviceContext).a(tPIoTDeviceContext, cls);
    }

    public static void b(TPIoTDeviceContext tPIoTDeviceContext) {
        if (tPIoTDeviceContext instanceof f) {
            ((f) tPIoTDeviceContext).a().a();
        }
        a.c(tPIoTDeviceContext);
    }

    public static c c(@NonNull TPIoTDeviceContext tPIoTDeviceContext) {
        return new c(new c.b(), g.a(tPIoTDeviceContext));
    }
}
