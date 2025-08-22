package com.tplink.tpm5.component.network.qos.adpater;

import android.content.Context;
import com.tplink.design.list.c;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import gm.a;

public final /* synthetic */ class s implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f74335a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ c f74336b;

    public /* synthetic */ s(Context context, c cVar) {
        this.f74335a = context;
        this.f74336b = cVar;
    }

    public final Object invoke() {
        return g.s(this.f74335a.getString(R.string.common_remove), this.f74336b.T().getTitle().getText().toString());
    }
}
