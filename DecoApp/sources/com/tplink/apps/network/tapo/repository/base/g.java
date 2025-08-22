package com.tplink.apps.network.tapo.repository.base;

import androidx.annotation.NonNull;
import com.tplink.apps.network.tapo.TPIoTDeviceContext;

public class g {
    private g() {
    }

    @NonNull
    public static e a(@NonNull TPIoTDeviceContext tPIoTDeviceContext) {
        return tPIoTDeviceContext instanceof f ? ((f) tPIoTDeviceContext).a() : a.d(tPIoTDeviceContext).a();
    }
}
