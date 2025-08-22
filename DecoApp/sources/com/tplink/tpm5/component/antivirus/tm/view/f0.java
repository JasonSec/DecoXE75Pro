package com.tplink.tpm5.component.antivirus.tm.view;

import android.view.View;
import android.widget.AdapterView;

public final /* synthetic */ class f0 implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SecurityWhitelistActivity f59996a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f59997b;

    public /* synthetic */ f0(SecurityWhitelistActivity securityWhitelistActivity, View view) {
        this.f59996a = securityWhitelistActivity;
        this.f59997b = view;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        this.f59996a.z2(this.f59997b, adapterView, view, i10, j10);
    }
}
