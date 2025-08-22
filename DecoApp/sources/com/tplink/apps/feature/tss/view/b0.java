package com.tplink.apps.feature.tss.view;

import android.view.View;
import java.util.List;

public final /* synthetic */ class b0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TssFoundMeshDeviceFragment f43498a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f43499b;

    public /* synthetic */ b0(TssFoundMeshDeviceFragment tssFoundMeshDeviceFragment, List list) {
        this.f43498a = tssFoundMeshDeviceFragment;
        this.f43499b = list;
    }

    public final void onClick(View view) {
        TssFoundMeshDeviceFragment.l4(this.f43498a, this.f43499b, view);
    }
}
