package com.tplink.tpm5.component.network.device.view;

import android.view.View;
import android.widget.AdapterView;
import java.util.List;

public final /* synthetic */ class s implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DeviceDetailActivity f73682a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f73683b;

    public /* synthetic */ s(DeviceDetailActivity deviceDetailActivity, List list) {
        this.f73682a = deviceDetailActivity;
        this.f73683b = list;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        this.f73682a.b4(this.f73683b, adapterView, view, i10, j10);
    }
}
