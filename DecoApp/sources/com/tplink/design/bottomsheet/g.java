package com.tplink.design.bottomsheet;

import android.content.DialogInterface;
import android.view.KeyEvent;

public final /* synthetic */ class g implements DialogInterface.OnKeyListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPModalBottomSheet f46102a;

    public /* synthetic */ g(TPModalBottomSheet tPModalBottomSheet) {
        this.f46102a = tPModalBottomSheet;
    }

    public final boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        return TPModalBottomSheet.M1(this.f46102a, dialogInterface, i10, keyEvent);
    }
}
