package com.tplink.tpm5.component.dashboard.view;

import android.view.View;
import com.tplink.apps.network.manager.model.GenericNetwork;
import java.util.List;
import ub.b;

public final /* synthetic */ class r implements b.C0423b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DashboardFragment f60876a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f60877b;

    public /* synthetic */ r(DashboardFragment dashboardFragment, List list) {
        this.f60876a = dashboardFragment;
        this.f60877b = list;
    }

    public final void a(View view, Object obj) {
        this.f60876a.A2(this.f60877b, view, (GenericNetwork) obj);
    }
}
