package com.tplink.apps.feature.nat.ipmacbinding.view;

import android.content.DialogInterface;

public final /* synthetic */ class p implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IpMacBindingFragment f32656a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f32657b;

    public /* synthetic */ p(IpMacBindingFragment ipMacBindingFragment, String str) {
        this.f32656a = ipMacBindingFragment;
        this.f32657b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        IpMacBindingFragment.O1(this.f32656a, this.f32657b, dialogInterface, i10);
    }
}
