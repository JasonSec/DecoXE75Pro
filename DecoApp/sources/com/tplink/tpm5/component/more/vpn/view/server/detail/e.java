package com.tplink.tpm5.component.more.vpn.view.server.detail;

import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class e implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f70012a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AccountItemFragment f70013b;

    public /* synthetic */ e(EditText editText, AccountItemFragment accountItemFragment) {
        this.f70012a = editText;
        this.f70013b = accountItemFragment;
    }

    public final void onFocusChange(View view, boolean z10) {
        AccountItemFragment.s4(this.f70012a, this.f70013b, view, z10);
    }
}
