package com.tplink.tpm5.component.network.device.adapter;

import android.view.View;
import com.tplink.tpm5.component.network.device.bean.DeviceInfoItem;
import com.tplink.tpm5.util.spannable.d;

public final /* synthetic */ class d0 implements d.s {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f0 f73189a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DeviceInfoItem f73190b;

    public /* synthetic */ d0(f0 f0Var, DeviceInfoItem deviceInfoItem) {
        this.f73189a = f0Var;
        this.f73190b = deviceInfoItem;
    }

    public final void onClick(View view) {
        this.f73189a.p(this.f73190b, view);
    }
}
