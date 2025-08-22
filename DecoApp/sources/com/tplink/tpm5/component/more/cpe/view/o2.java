package com.tplink.tpm5.component.more.cpe.view;

import android.content.DialogInterface;

public final /* synthetic */ class o2 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ UserCpeProfileFragment f62157a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int[] f62158b;

    public /* synthetic */ o2(UserCpeProfileFragment userCpeProfileFragment, int[] iArr) {
        this.f62157a = userCpeProfileFragment;
        this.f62158b = iArr;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f62157a.u3(this.f62158b, dialogInterface, i10);
    }
}
