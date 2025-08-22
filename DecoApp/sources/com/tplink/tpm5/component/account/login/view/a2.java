package com.tplink.tpm5.component.account.login.view;

import android.view.View;
import com.tplink.design.bottomsheet.TPModalBottomSheet;

public final /* synthetic */ class a2 implements TPModalBottomSheet.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LoginActivity f58592a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f58593b;

    public /* synthetic */ a2(LoginActivity loginActivity, String str) {
        this.f58592a = loginActivity;
        this.f58593b = str;
    }

    public final void a(TPModalBottomSheet tPModalBottomSheet, View view) {
        this.f58592a.P3(this.f58593b, tPModalBottomSheet, view);
    }
}
