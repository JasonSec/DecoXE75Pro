package com.tplink.tpm5.component.more.wireless.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class f7 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WirelessGuestBandwidthFragment f71334a;

    public /* synthetic */ f7(WirelessGuestBandwidthFragment wirelessGuestBandwidthFragment) {
        this.f71334a = wirelessGuestBandwidthFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f71334a.L3(textView, i10, keyEvent);
    }
}
