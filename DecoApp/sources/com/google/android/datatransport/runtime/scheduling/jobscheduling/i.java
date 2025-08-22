package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.r;

public final /* synthetic */ class i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r f21281a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ r f21282b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f21283c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Runnable f21284d;

    public /* synthetic */ i(r rVar, r rVar2, int i10, Runnable runnable) {
        this.f21281a = rVar;
        this.f21282b = rVar2;
        this.f21283c = i10;
        this.f21284d = runnable;
    }

    public final void run() {
        this.f21281a.t(this.f21282b, this.f21283c, this.f21284d);
    }
}
