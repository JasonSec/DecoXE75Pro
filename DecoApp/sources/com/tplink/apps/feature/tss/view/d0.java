package com.tplink.apps.feature.tss.view;

import android.view.View;
import java.util.List;

public final /* synthetic */ class d0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TssFoundMeshDeviceFragment f43502a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f43503b;

    public /* synthetic */ d0(TssFoundMeshDeviceFragment tssFoundMeshDeviceFragment, List list) {
        this.f43502a = tssFoundMeshDeviceFragment;
        this.f43503b = list;
    }

    public final void onClick(View view) {
        TssFoundMeshDeviceFragment.c4(this.f43502a, this.f43503b, view);
    }
}
