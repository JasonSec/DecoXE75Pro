package com.tplink.tpm5.component.more.workingmode.view;

import android.content.DialogInterface;

public final /* synthetic */ class g0 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WorkingModeActivity f72003a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f72004b;

    public /* synthetic */ g0(WorkingModeActivity workingModeActivity, String str) {
        this.f72003a = workingModeActivity;
        this.f72004b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f72003a.x2(this.f72004b, dialogInterface, i10);
    }
}
