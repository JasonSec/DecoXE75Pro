package com.tplink.tpm5.component.more.vpn.view.client.thirdparty.login;

import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class z implements View.OnKeyListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f69800a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EditText f69801b;

    public /* synthetic */ z(EditText editText, EditText editText2) {
        this.f69800a = editText;
        this.f69801b = editText2;
    }

    public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
        return SurfSharkMfaFragment.i4(this.f69800a, this.f69801b, view, i10, keyEvent);
    }
}
