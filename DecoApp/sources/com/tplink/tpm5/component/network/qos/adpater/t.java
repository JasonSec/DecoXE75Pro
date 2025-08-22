package com.tplink.tpm5.component.network.qos.adpater;

import android.content.Context;
import com.tplink.design.list.c;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import gm.a;

public final /* synthetic */ class t implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f74337a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ c f74338b;

    public /* synthetic */ t(Context context, c cVar) {
        this.f74337a = context;
        this.f74338b = cVar;
    }

    public final Object invoke() {
        return g.s(this.f74337a.getString(R.string.common_add), this.f74338b.T().getTitle().getText().toString());
    }
}
