package com.tplink.tpm5.component.more.vpn.view.server.detail;

import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class f implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f70014a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AccountItemFragment f70015b;

    public /* synthetic */ f(EditText editText, AccountItemFragment accountItemFragment) {
        this.f70014a = editText;
        this.f70015b = accountItemFragment;
    }

    public final void onFocusChange(View view, boolean z10) {
        AccountItemFragment.l4(this.f70014a, this.f70015b, view, z10);
    }
}
