package com.tplink.tpm5.component.more.vpn.view.client.thirdparty.login;

import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.TextView;

public final /* synthetic */ class i0 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SurfSharkMfaFragment f69782a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EditText f69783b;

    public /* synthetic */ i0(SurfSharkMfaFragment surfSharkMfaFragment, EditText editText) {
        this.f69782a = surfSharkMfaFragment;
        this.f69783b = editText;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return SurfSharkMfaFragment.j4(this.f69782a, this.f69783b, textView, i10, keyEvent);
    }
}
