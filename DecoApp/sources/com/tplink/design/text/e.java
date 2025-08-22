package com.tplink.design.text;

import android.view.View;

public final /* synthetic */ class e implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPInnerErrorTextField f46852a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View.OnFocusChangeListener f46853b;

    public /* synthetic */ e(TPInnerErrorTextField tPInnerErrorTextField, View.OnFocusChangeListener onFocusChangeListener) {
        this.f46852a = tPInnerErrorTextField;
        this.f46853b = onFocusChangeListener;
    }

    public final void onFocusChange(View view, boolean z10) {
        TPInnerErrorTextField.U(this.f46852a, this.f46853b, view, z10);
    }
}
