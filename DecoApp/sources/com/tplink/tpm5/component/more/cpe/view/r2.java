package com.tplink.tpm5.component.more.cpe.view;

import android.content.DialogInterface;

public final /* synthetic */ class r2 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ UserCpeProfileFragment f62169a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int[] f62170b;

    public /* synthetic */ r2(UserCpeProfileFragment userCpeProfileFragment, int[] iArr) {
        this.f62169a = userCpeProfileFragment;
        this.f62170b = iArr;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f62169a.A3(this.f62170b, dialogInterface, i10);
    }
}
