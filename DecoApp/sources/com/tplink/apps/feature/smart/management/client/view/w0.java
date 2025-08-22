package com.tplink.apps.feature.smart.management.client.view;

import android.content.DialogInterface;

public final /* synthetic */ class w0 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SmartClientDetailActivity f40352a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f40353b;

    public /* synthetic */ w0(SmartClientDetailActivity smartClientDetailActivity, boolean z10) {
        this.f40352a = smartClientDetailActivity;
        this.f40353b = z10;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f40352a.L3(this.f40353b, dialogInterface, i10);
    }
}
