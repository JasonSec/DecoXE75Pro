package com.tplink.tpm5.component.antivirus.tm.view;

import android.view.View;
import android.widget.AdapterView;
import wf.a;

public final /* synthetic */ class i implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SecurityDetailActivity f60002a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a f60003b;

    public /* synthetic */ i(SecurityDetailActivity securityDetailActivity, a aVar) {
        this.f60002a = securityDetailActivity;
        this.f60003b = aVar;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        this.f60002a.I2(this.f60003b, adapterView, view, i10, j10);
    }
}
