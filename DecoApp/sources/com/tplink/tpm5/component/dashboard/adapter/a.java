package com.tplink.tpm5.component.dashboard.adapter;

import android.view.View;
import android.widget.TextView;
import com.tplink.tpm5.util.spannable.d;

public final /* synthetic */ class a implements d.s {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b f60680a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TextView f60681b;

    public /* synthetic */ a(b bVar, TextView textView) {
        this.f60680a = bVar;
        this.f60681b = textView;
    }

    public final void onClick(View view) {
        this.f60680a.g(this.f60681b, view);
    }
}
