package com.tplink.tpm5.component.more.vpn.view.server.detail;

import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class b implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f70005a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AccountItemFragment f70006b;

    public /* synthetic */ b(EditText editText, AccountItemFragment accountItemFragment) {
        this.f70005a = editText;
        this.f70006b = accountItemFragment;
    }

    public final void onFocusChange(View view, boolean z10) {
        AccountItemFragment.p4(this.f70005a, this.f70006b, view, z10);
    }
}
