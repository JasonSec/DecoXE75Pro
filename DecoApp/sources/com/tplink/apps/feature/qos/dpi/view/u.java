package com.tplink.apps.feature.qos.dpi.view;

import android.view.View;
import com.tplink.apps.feature.qos.dpi.adapter.ClientSelectAdapter;

public final /* synthetic */ class u implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DpiQosClientInitFragment f38663a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ClientSelectAdapter f38664b;

    public /* synthetic */ u(DpiQosClientInitFragment dpiQosClientInitFragment, ClientSelectAdapter clientSelectAdapter) {
        this.f38663a = dpiQosClientInitFragment;
        this.f38664b = clientSelectAdapter;
    }

    public final void onClick(View view) {
        DpiQosClientInitFragment.O1(this.f38663a, this.f38664b, view);
    }
}
