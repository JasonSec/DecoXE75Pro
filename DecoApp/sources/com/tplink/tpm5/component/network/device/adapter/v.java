package com.tplink.tpm5.component.network.device.adapter;

import android.view.View;
import com.tplink.apps.network.manager.model.GenericDevice;

public final /* synthetic */ class v implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ w f73273a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ GenericDevice f73274b;

    public /* synthetic */ v(w wVar, GenericDevice genericDevice) {
        this.f73273a = wVar;
        this.f73274b = genericDevice;
    }

    public final void onClick(View view) {
        this.f73273a.i(this.f73274b, view);
    }
}
