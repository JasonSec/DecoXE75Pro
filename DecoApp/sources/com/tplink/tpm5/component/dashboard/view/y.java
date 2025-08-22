package com.tplink.tpm5.component.dashboard.view;

import android.content.DialogInterface;
import java.util.Map;

public final /* synthetic */ class y implements DialogInterface.OnDismissListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DashboardFragment f60927a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Map f60928b;

    public /* synthetic */ y(DashboardFragment dashboardFragment, Map map) {
        this.f60927a = dashboardFragment;
        this.f60928b = map;
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        this.f60927a.w2(this.f60928b, dialogInterface);
    }
}
