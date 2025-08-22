package com.tplink.tpm5.component.account.detail.view;

import android.content.DialogInterface;

public final /* synthetic */ class a implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AccountActivity f58383a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String[] f58384b;

    public /* synthetic */ a(AccountActivity accountActivity, String[] strArr) {
        this.f58383a = accountActivity;
        this.f58384b = strArr;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f58383a.b3(this.f58384b, dialogInterface, i10);
    }
}
