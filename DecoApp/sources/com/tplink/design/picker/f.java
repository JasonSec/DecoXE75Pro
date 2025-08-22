package com.tplink.design.picker;

import android.content.DialogInterface;

public final /* synthetic */ class f implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPTimePickerLimit f46541a;

    public /* synthetic */ f(TPTimePickerLimit tPTimePickerLimit) {
        this.f46541a = tPTimePickerLimit;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        TPTimePickerLimit.x(this.f46541a, dialogInterface, i10);
    }
}
