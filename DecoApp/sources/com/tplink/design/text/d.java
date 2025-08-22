package com.tplink.design.text;

import android.view.View;

public final /* synthetic */ class d implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPInnerErrorTextField f46851a;

    public /* synthetic */ d(TPInnerErrorTextField tPInnerErrorTextField) {
        this.f46851a = tPInnerErrorTextField;
    }

    public final void onFocusChange(View view, boolean z10) {
        TPInnerErrorTextField.b0(this.f46851a, view, z10);
    }
}
