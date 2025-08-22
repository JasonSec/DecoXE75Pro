package com.tplink.tpm5.component.more.voip.telephonebook.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class b implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ContactFragment f68939a;

    public /* synthetic */ b(ContactFragment contactFragment) {
        this.f68939a = contactFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f68939a.i4(textView, i10, keyEvent);
    }
}
