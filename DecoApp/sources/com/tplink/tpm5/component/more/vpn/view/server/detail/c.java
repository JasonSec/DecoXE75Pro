package com.tplink.tpm5.component.more.vpn.view.server.detail;

import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class c implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f70008a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AccountItemFragment f70009b;

    public /* synthetic */ c(EditText editText, AccountItemFragment accountItemFragment) {
        this.f70008a = editText;
        this.f70009b = accountItemFragment;
    }

    public final void onFocusChange(View view, boolean z10) {
        AccountItemFragment.q4(this.f70008a, this.f70009b, view, z10);
    }
}
