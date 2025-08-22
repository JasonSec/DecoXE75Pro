package com.tplink.tpm5.component.network.message.adapter;

import android.view.View;
import com.tplink.tpm5.component.network.message.adapter.k;

public final /* synthetic */ class c implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f74057a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ k.e f74058b;

    public /* synthetic */ c(k kVar, k.e eVar) {
        this.f74057a = kVar;
        this.f74058b = eVar;
    }

    public final void onClick(View view) {
        this.f74057a.u(this.f74058b, view);
    }
}
