package com.tplink.tpm5.component.more.cpe.view;

import android.view.View;

public final /* synthetic */ class c0 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CellLockActivity f62106a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f62107b;

    public /* synthetic */ c0(CellLockActivity cellLockActivity, String str) {
        this.f62106a = cellLockActivity;
        this.f62107b = str;
    }

    public final void onFocusChange(View view, boolean z10) {
        this.f62106a.K3(this.f62107b, view, z10);
    }
}
