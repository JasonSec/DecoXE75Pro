package com.tplink.tpm5.component.parentalcontrol.tm.view;

import android.content.DialogInterface;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;

public final /* synthetic */ class q0 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ParentalControlTMScaffoldFragment f76123a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OwnerBean f76124b;

    public /* synthetic */ q0(ParentalControlTMScaffoldFragment parentalControlTMScaffoldFragment, OwnerBean ownerBean) {
        this.f76123a = parentalControlTMScaffoldFragment;
        this.f76124b = ownerBean;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f76123a.E1(this.f76124b, dialogInterface, i10);
    }
}
