package com.tplink.apps.feature.security.norton.view;

import android.view.View;
import android.widget.AdapterView;

public final /* synthetic */ class k implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MacAddressLookupActivity f39860a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f39861b;

    public /* synthetic */ k(MacAddressLookupActivity macAddressLookupActivity, String str) {
        this.f39860a = macAddressLookupActivity;
        this.f39861b = str;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        MacAddressLookupActivity.Y2(this.f39860a, this.f39861b, adapterView, view, i10, j10);
    }
}
