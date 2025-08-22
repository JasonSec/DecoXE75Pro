package com.tplink.libtpinappmessaging.view;

import android.view.View;
import com.tplink.libtpinappmessaging.view.TPFunctionRateCardView;

public final /* synthetic */ class w implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPFunctionRateCardView.b f55903a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f55904b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f55905c;

    public /* synthetic */ w(TPFunctionRateCardView.b bVar, String str, int i10) {
        this.f55903a = bVar;
        this.f55904b = str;
        this.f55905c = i10;
    }

    public final void onClick(View view) {
        this.f55903a.g(this.f55904b, this.f55905c, view);
    }
}
