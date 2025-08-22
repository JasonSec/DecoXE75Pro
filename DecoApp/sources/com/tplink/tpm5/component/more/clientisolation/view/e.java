package com.tplink.tpm5.component.more.clientisolation.view;

import android.view.View;
import android.widget.AdapterView;
import kg.a;

public final /* synthetic */ class e implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClientIsolationActivity f61878a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a f61879b;

    public /* synthetic */ e(ClientIsolationActivity clientIsolationActivity, a aVar) {
        this.f61878a = clientIsolationActivity;
        this.f61879b = aVar;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        this.f61878a.J2(this.f61879b, adapterView, view, i10, j10);
    }
}
