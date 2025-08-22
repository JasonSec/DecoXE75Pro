package com.tplink.libtpinappmessaging.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class u implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPFunctionRateCardView f55899a;

    public /* synthetic */ u(TPFunctionRateCardView tPFunctionRateCardView) {
        this.f55899a = tPFunctionRateCardView;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f55899a.i0(textView, i10, keyEvent);
    }
}
