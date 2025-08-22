package com.tplink.tpm5.component.more.cpe.view;

import android.content.DialogInterface;

public final /* synthetic */ class h1 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int[] f62127a;

    public /* synthetic */ h1(int[] iArr) {
        this.f62127a = iArr;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        InternetSettingActivity.i3(this.f62127a, dialogInterface, i10);
    }
}
