package com.tplink.tpm5.component.more.cpe.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class j2 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ UserCpeProfileFragment f62136a;

    public /* synthetic */ j2(UserCpeProfileFragment userCpeProfileFragment) {
        this.f62136a = userCpeProfileFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f62136a.r3(textView, i10, keyEvent);
    }
}
