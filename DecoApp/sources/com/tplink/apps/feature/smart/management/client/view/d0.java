package com.tplink.apps.feature.smart.management.client.view;

import android.content.DialogInterface;

public final /* synthetic */ class d0 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SmartClientDetailActivity f40275a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f40276b;

    public /* synthetic */ d0(SmartClientDetailActivity smartClientDetailActivity, boolean z10) {
        this.f40275a = smartClientDetailActivity;
        this.f40276b = z10;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f40275a.J3(this.f40276b, dialogInterface, i10);
    }
}
