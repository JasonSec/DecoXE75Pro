package com.tplink.tpm5.component.more.voip.telephonebook.view;

import android.content.DialogInterface;
import android.view.KeyEvent;

public final /* synthetic */ class d implements DialogInterface.OnKeyListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ContactFragment f68941a;

    public /* synthetic */ d(ContactFragment contactFragment) {
        this.f68941a = contactFragment;
    }

    public final boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        return this.f68941a.b4(dialogInterface, i10, keyEvent);
    }
}
