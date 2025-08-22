package com.tplink.tpm5.component.network.device.view;

import android.view.View;
import androidx.appcompat.app.c;

public final /* synthetic */ class k2 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DeviceListActivity f73616a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ c f73617b;

    public /* synthetic */ k2(DeviceListActivity deviceListActivity, c cVar) {
        this.f73616a = deviceListActivity;
        this.f73617b = cVar;
    }

    public final void onClick(View view) {
        this.f73616a.Y3(this.f73617b, view);
    }
}
