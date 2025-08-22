package com.tplink.tpm5.component.parentalcontrol.tm.view.base;

import android.content.DialogInterface;

public final /* synthetic */ class b implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ParentControlTMBaseFragment f75923a;

    public /* synthetic */ b(ParentControlTMBaseFragment parentControlTMBaseFragment) {
        this.f75923a = parentControlTMBaseFragment;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f75923a.y1(dialogInterface, i10);
    }
}
