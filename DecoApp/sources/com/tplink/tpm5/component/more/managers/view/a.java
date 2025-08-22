package com.tplink.tpm5.component.more.managers.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class a implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ManagerAddFragment f63870a;

    public /* synthetic */ a(ManagerAddFragment managerAddFragment) {
        this.f63870a = managerAddFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return ManagerAddFragment.C3(this.f63870a, textView, i10, keyEvent);
    }
}
