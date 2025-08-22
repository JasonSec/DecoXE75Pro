package com.tplink.tpm5.component.dashboard.view;

import android.content.DialogInterface;
import java.util.Map;

public final /* synthetic */ class x implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DashboardFragment f60923a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Map f60924b;

    public /* synthetic */ x(DashboardFragment dashboardFragment, Map map) {
        this.f60923a = dashboardFragment;
        this.f60924b = map;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f60923a.v2(this.f60924b, dialogInterface, i10);
    }
}
