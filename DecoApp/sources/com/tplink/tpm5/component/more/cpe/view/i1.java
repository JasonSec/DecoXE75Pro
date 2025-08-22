package com.tplink.tpm5.component.more.cpe.view;

import android.content.DialogInterface;

public final /* synthetic */ class i1 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ InternetSettingActivity f62131a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int[] f62132b;

    public /* synthetic */ i1(InternetSettingActivity internetSettingActivity, int[] iArr) {
        this.f62131a = internetSettingActivity;
        this.f62132b = iArr;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f62131a.j3(this.f62132b, dialogInterface, i10);
    }
}
