package com.tplink.design.button;

import android.view.View;

public final /* synthetic */ class d implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPCountdownButton f46179a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View.OnClickListener f46180b;

    public /* synthetic */ d(TPCountdownButton tPCountdownButton, View.OnClickListener onClickListener) {
        this.f46179a = tPCountdownButton;
        this.f46180b = onClickListener;
    }

    public final void onClick(View view) {
        TPCountdownButton.U(this.f46179a, this.f46180b, view);
    }
}
