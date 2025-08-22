package com.tplink.tpm5.component.more.voip.telephonydevice.view;

import android.content.DialogInterface;
import android.view.KeyEvent;

public final /* synthetic */ class g0 implements DialogInterface.OnKeyListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TelephonyDeviceFragment f69107a;

    public /* synthetic */ g0(TelephonyDeviceFragment telephonyDeviceFragment) {
        this.f69107a = telephonyDeviceFragment;
    }

    public final boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        return this.f69107a.f4(dialogInterface, i10, keyEvent);
    }
}
