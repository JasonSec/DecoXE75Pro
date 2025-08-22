package com.tplink.tpm5.component.quicksetup.adapter;

import android.view.View;
import com.tplink.tpm5.component.quicksetup.adapter.MeshAvsDeviceReListAdapter;

public final /* synthetic */ class o implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshAvsDeviceReListAdapter f76410a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MeshAvsDeviceReListAdapter.b f76411b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f76412c;

    public /* synthetic */ o(MeshAvsDeviceReListAdapter meshAvsDeviceReListAdapter, MeshAvsDeviceReListAdapter.b bVar, String str) {
        this.f76410a = meshAvsDeviceReListAdapter;
        this.f76411b = bVar;
        this.f76412c = str;
    }

    public final void onClick(View view) {
        this.f76410a.h(this.f76411b, this.f76412c, view);
    }
}
