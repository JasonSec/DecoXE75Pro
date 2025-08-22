package com.tplink.apps.feature.smart.onboarding.viewmodel;

import android.content.Context;
import ol.g;

public final /* synthetic */ class u2 implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IoTDeviceWifiScanViewModel f42210a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f42211b;

    public /* synthetic */ u2(IoTDeviceWifiScanViewModel ioTDeviceWifiScanViewModel, Context context) {
        this.f42210a = ioTDeviceWifiScanViewModel;
        this.f42211b = context;
    }

    public final void accept(Object obj) {
        this.f42210a.w(this.f42211b, (Long) obj);
    }
}
