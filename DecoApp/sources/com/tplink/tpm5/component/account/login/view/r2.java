package com.tplink.tpm5.component.account.login.view;

import android.view.MotionEvent;
import android.view.View;

public final /* synthetic */ class r2 implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LoginActivity f58688a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f58689b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f58690c;

    public /* synthetic */ r2(LoginActivity loginActivity, Runnable runnable, int i10) {
        this.f58688a = loginActivity;
        this.f58689b = runnable;
        this.f58690c = i10;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f58688a.M3(this.f58689b, this.f58690c, view, motionEvent);
    }
}
