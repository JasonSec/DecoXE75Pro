package com.tplink.apps.feature.nat.dmz.view;

import android.content.DialogInterface;

public final /* synthetic */ class o implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SelectClientIpAddressSheet f32528a;

    public /* synthetic */ o(SelectClientIpAddressSheet selectClientIpAddressSheet) {
        this.f32528a = selectClientIpAddressSheet;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        SelectClientIpAddressSheet.Y3(this.f32528a, dialogInterface, i10);
    }
}
