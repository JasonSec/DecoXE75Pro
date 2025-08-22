package com.tplink.tpm5.component.network.message.adapter;

import android.view.View;
import com.tplink.tpm5.component.network.message.adapter.v;

public final /* synthetic */ class q implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v f74105a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ v.c f74106b;

    public /* synthetic */ q(v vVar, v.c cVar) {
        this.f74105a = vVar;
        this.f74106b = cVar;
    }

    public final void onClick(View view) {
        this.f74105a.w(this.f74106b, view);
    }
}
