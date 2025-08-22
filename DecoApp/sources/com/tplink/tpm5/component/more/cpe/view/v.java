package com.tplink.tpm5.component.more.cpe.view;

import android.view.View;

public final /* synthetic */ class v implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CellLockActivity f62182a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f62183b;

    public /* synthetic */ v(CellLockActivity cellLockActivity, String str) {
        this.f62182a = cellLockActivity;
        this.f62183b = str;
    }

    public final void onFocusChange(View view, boolean z10) {
        this.f62182a.M3(this.f62183b, view, z10);
    }
}
