package com.tplink.apps.feature.security.norton.view;

import android.view.View;
import android.widget.AdapterView;

public final /* synthetic */ class p1 implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PublicIpLookUpActivity f39877a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f39878b;

    public /* synthetic */ p1(PublicIpLookUpActivity publicIpLookUpActivity, String str) {
        this.f39877a = publicIpLookUpActivity;
        this.f39878b = str;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        PublicIpLookUpActivity.f3(this.f39877a, this.f39878b, adapterView, view, i10, j10);
    }
}
