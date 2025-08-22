package com.tplink.tpm5.component.network.message.adapter;

import android.view.View;
import com.tplink.tpm5.component.network.message.adapter.k;

public final /* synthetic */ class d implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f74065a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ k.e f74066b;

    public /* synthetic */ d(k kVar, k.e eVar) {
        this.f74065a = kVar;
        this.f74066b = eVar;
    }

    public final void onClick(View view) {
        this.f74065a.v(this.f74066b, view);
    }
}
