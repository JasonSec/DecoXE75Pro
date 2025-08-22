package com.tplink.tpm5.component.dashboard.view;

import android.content.DialogInterface;
import java.util.Map;

public final /* synthetic */ class v implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DashboardFragment f60912a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Map f60913b;

    public /* synthetic */ v(DashboardFragment dashboardFragment, Map map) {
        this.f60912a = dashboardFragment;
        this.f60913b = map;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f60912a.u2(this.f60913b, dialogInterface, i10);
    }
}
