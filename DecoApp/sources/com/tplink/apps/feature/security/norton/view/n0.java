package com.tplink.apps.feature.security.norton.view;

import android.view.View;
import android.widget.AdapterView;

public final /* synthetic */ class n0 implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PortCheckerFragment f39869a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f39870b;

    public /* synthetic */ n0(PortCheckerFragment portCheckerFragment, String str) {
        this.f39869a = portCheckerFragment;
        this.f39870b = str;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        PortCheckerFragment.K1(this.f39869a, this.f39870b, adapterView, view, i10, j10);
    }
}
