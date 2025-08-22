package com.tplink.tpm5.component.account.login.view;

import android.view.View;
import com.tplink.design.bottomsheet.TPModalBottomSheet;

public final /* synthetic */ class d2 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LoginActivity f58607a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f58608b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TPModalBottomSheet f58609c;

    public /* synthetic */ d2(LoginActivity loginActivity, String str, TPModalBottomSheet tPModalBottomSheet) {
        this.f58607a = loginActivity;
        this.f58608b = str;
        this.f58609c = tPModalBottomSheet;
    }

    public final void onClick(View view) {
        this.f58607a.O3(this.f58608b, this.f58609c, view);
    }
}
