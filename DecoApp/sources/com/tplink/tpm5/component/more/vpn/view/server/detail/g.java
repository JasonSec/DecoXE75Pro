package com.tplink.tpm5.component.more.vpn.view.server.detail;

import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class g implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f70018a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AccountItemFragment f70019b;

    public /* synthetic */ g(EditText editText, AccountItemFragment accountItemFragment) {
        this.f70018a = editText;
        this.f70019b = accountItemFragment;
    }

    public final void onFocusChange(View view, boolean z10) {
        AccountItemFragment.m4(this.f70018a, this.f70019b, view, z10);
    }
}
