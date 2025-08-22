package com.tplink.apps.feature.smart.onboarding.adapter;

import android.view.View;
import com.tplink.apps.data.iot.onboarding.model.DeviceIotTssBean;

public final /* synthetic */ class a0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b0 f40809a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DeviceIotTssBean f40810b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f40811c;

    public /* synthetic */ a0(b0 b0Var, DeviceIotTssBean deviceIotTssBean, int i10) {
        this.f40809a = b0Var;
        this.f40810b = deviceIotTssBean;
        this.f40811c = i10;
    }

    public final void onClick(View view) {
        this.f40809a.g(this.f40810b, this.f40811c, view);
    }
}
