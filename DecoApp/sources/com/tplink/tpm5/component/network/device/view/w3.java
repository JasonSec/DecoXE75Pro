package com.tplink.tpm5.component.network.device.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class w3 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DeviceOwnershipTransferFragment f73715a;

    public /* synthetic */ w3(DeviceOwnershipTransferFragment deviceOwnershipTransferFragment) {
        this.f73715a = deviceOwnershipTransferFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f73715a.d3(textView, i10, keyEvent);
    }
}
