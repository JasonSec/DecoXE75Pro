package com.tplink.design.picker;

import android.content.DialogInterface;

public final /* synthetic */ class g implements DialogInterface.OnDismissListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPTimePickerLimit f46542a;

    public /* synthetic */ g(TPTimePickerLimit tPTimePickerLimit) {
        this.f46542a = tPTimePickerLimit;
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        TPTimePickerLimit.y(this.f46542a, dialogInterface);
    }
}
