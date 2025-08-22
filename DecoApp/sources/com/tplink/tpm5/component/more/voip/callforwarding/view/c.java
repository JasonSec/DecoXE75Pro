package com.tplink.tpm5.component.more.voip.callforwarding.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class c implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CallForwardToFragment f68651a;

    public /* synthetic */ c(CallForwardToFragment callForwardToFragment) {
        this.f68651a = callForwardToFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f68651a.K3(textView, i10, keyEvent);
    }
}
