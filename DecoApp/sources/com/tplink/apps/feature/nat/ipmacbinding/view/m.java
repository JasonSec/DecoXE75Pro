package com.tplink.apps.feature.nat.ipmacbinding.view;

import android.content.DialogInterface;

public final /* synthetic */ class m implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BindingDetailFragment f32654a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f32655b;

    public /* synthetic */ m(BindingDetailFragment bindingDetailFragment, String str) {
        this.f32654a = bindingDetailFragment;
        this.f32655b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        BindingDetailFragment.M1(this.f32654a, this.f32655b, dialogInterface, i10);
    }
}
