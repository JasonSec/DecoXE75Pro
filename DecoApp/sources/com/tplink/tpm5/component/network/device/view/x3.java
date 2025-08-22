package com.tplink.tpm5.component.network.device.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class x3 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DeviceOwnershipTransferFragment f73721a;

    public /* synthetic */ x3(DeviceOwnershipTransferFragment deviceOwnershipTransferFragment) {
        this.f73721a = deviceOwnershipTransferFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f73721a.e3(textView, i10, keyEvent);
    }
}
