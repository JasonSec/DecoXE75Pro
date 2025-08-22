package com.tplink.tpm5.component.more.cpe.view;

import android.content.DialogInterface;

public final /* synthetic */ class l2 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ UserCpeProfileFragment f62145a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int[] f62146b;

    public /* synthetic */ l2(UserCpeProfileFragment userCpeProfileFragment, int[] iArr) {
        this.f62145a = userCpeProfileFragment;
        this.f62146b = iArr;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f62145a.w3(this.f62146b, dialogInterface, i10);
    }
}
