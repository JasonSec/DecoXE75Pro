package com.tplink.tpm5.component.more.location.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class f implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SaveLocationFragment f63740a;

    public /* synthetic */ f(SaveLocationFragment saveLocationFragment) {
        this.f63740a = saveLocationFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f63740a.z3(textView, i10, keyEvent);
    }
}
