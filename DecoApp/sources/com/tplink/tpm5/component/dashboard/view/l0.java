package com.tplink.tpm5.component.dashboard.view;

import android.view.View;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.tpm5.component.dashboard.view.DashboardFragment;

public final /* synthetic */ class l0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DashboardFragment.b f60841a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f60842b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ GenericNetwork f60843c;

    public /* synthetic */ l0(DashboardFragment.b bVar, boolean z10, GenericNetwork genericNetwork) {
        this.f60841a = bVar;
        this.f60842b = z10;
        this.f60843c = genericNetwork;
    }

    public final void onClick(View view) {
        this.f60841a.e(this.f60842b, this.f60843c, view);
    }
}
