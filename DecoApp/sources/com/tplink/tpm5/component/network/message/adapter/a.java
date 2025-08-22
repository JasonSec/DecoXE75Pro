package com.tplink.tpm5.component.network.message.adapter;

import android.view.View;
import com.tplink.tpm5.component.network.message.adapter.k;

public final /* synthetic */ class a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f74051a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ k.e f74052b;

    public /* synthetic */ a(k kVar, k.e eVar) {
        this.f74051a = kVar;
        this.f74052b = eVar;
    }

    public final void onClick(View view) {
        this.f74051a.s(this.f74052b, view);
    }
}
