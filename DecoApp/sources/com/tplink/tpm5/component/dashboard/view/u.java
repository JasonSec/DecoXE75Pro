package com.tplink.tpm5.component.dashboard.view;

public final /* synthetic */ class u implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DashboardFragment f60905a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f60906b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f60907c;

    public /* synthetic */ u(DashboardFragment dashboardFragment, String str, int i10) {
        this.f60905a = dashboardFragment;
        this.f60906b = str;
        this.f60907c = i10;
    }

    public final void run() {
        this.f60905a.y2(this.f60906b, this.f60907c);
    }
}
