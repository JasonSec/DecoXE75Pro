package com.tplink.tpm5.component.network.device.adapter;

import android.view.View;
import android.widget.TextView;
import com.tplink.tpm5.util.spannable.d;

public final /* synthetic */ class x implements d.s {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a0 f73280a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TextView f73281b;

    public /* synthetic */ x(a0 a0Var, TextView textView) {
        this.f73280a = a0Var;
        this.f73281b = textView;
    }

    public final void onClick(View view) {
        this.f73280a.k(this.f73281b, view);
    }
}
