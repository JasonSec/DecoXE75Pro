package com.tplink.tpm5.component.account.login.view;

import android.view.View;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import gk.qr;

public final /* synthetic */ class q implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AccountPasswordSetActivity f58677a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPModalBottomSheet f58678b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ qr f58679c;

    public /* synthetic */ q(AccountPasswordSetActivity accountPasswordSetActivity, TPModalBottomSheet tPModalBottomSheet, qr qrVar) {
        this.f58677a = accountPasswordSetActivity;
        this.f58678b = tPModalBottomSheet;
        this.f58679c = qrVar;
    }

    public final void onClick(View view) {
        this.f58677a.W2(this.f58678b, this.f58679c, view);
    }
}
