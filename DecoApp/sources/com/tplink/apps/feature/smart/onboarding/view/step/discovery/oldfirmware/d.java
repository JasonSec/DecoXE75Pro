package com.tplink.apps.feature.smart.onboarding.view.step.discovery.oldfirmware;

import android.view.View;
import java.util.List;

public final /* synthetic */ class d implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IoTDeviceFoundListFragment f41247a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f41248b;

    public /* synthetic */ d(IoTDeviceFoundListFragment ioTDeviceFoundListFragment, List list) {
        this.f41247a = ioTDeviceFoundListFragment;
        this.f41248b = list;
    }

    public final void onClick(View view) {
        this.f41247a.M1(this.f41248b, view);
    }
}
