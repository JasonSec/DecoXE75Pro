package com.tplink.apps.feature.security.norton.viewmodel;

import android.content.Context;
import com.tplink.apps.data.security.norton.model.j;

public final /* synthetic */ class v implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j f40015a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PortCheckerViewModel f40016b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Context f40017c;

    public /* synthetic */ v(j jVar, PortCheckerViewModel portCheckerViewModel, Context context) {
        this.f40015a = jVar;
        this.f40016b = portCheckerViewModel;
        this.f40017c = context;
    }

    public final void run() {
        PortCheckerViewModel.v0(this.f40015a, this.f40016b, this.f40017c);
    }
}
