package com.tplink.tpm5.component.more.wireless.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class m4 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ GuestNetworkTurnOnFragment f71461a;

    public /* synthetic */ m4(GuestNetworkTurnOnFragment guestNetworkTurnOnFragment) {
        this.f71461a = guestNetworkTurnOnFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f71461a.X2(textView, i10, keyEvent);
    }
}
