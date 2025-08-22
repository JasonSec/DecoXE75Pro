package com.tplink.apps.feature.tss.view;

import android.view.View;
import java.util.List;

public final /* synthetic */ class a0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TssFoundMeshDeviceFragment f43495a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f43496b;

    public /* synthetic */ a0(TssFoundMeshDeviceFragment tssFoundMeshDeviceFragment, List list) {
        this.f43495a = tssFoundMeshDeviceFragment;
        this.f43496b = list;
    }

    public final void onClick(View view) {
        TssFoundMeshDeviceFragment.k4(this.f43495a, this.f43496b, view);
    }
}
