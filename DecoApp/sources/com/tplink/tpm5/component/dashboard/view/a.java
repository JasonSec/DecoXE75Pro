package com.tplink.tpm5.component.dashboard.view;

import android.view.View;
import androidx.appcompat.app.c;

public final /* synthetic */ class a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DashboardFragment f60777a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f60778b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ c f60779c;

    public /* synthetic */ a(DashboardFragment dashboardFragment, String str, c cVar) {
        this.f60777a = dashboardFragment;
        this.f60778b = str;
        this.f60779c = cVar;
    }

    public final void onClick(View view) {
        this.f60777a.J2(this.f60778b, this.f60779c, view);
    }
}
