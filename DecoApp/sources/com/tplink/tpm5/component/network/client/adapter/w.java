package com.tplink.tpm5.component.network.client.adapter;

import android.view.View;
import com.tplink.tpm5.component.network.client.bean.ClientFingTypeCategoryBean;

public final /* synthetic */ class w implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c0 f72387a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ClientFingTypeCategoryBean f72388b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f72389c;

    public /* synthetic */ w(c0 c0Var, ClientFingTypeCategoryBean clientFingTypeCategoryBean, int i10) {
        this.f72387a = c0Var;
        this.f72388b = clientFingTypeCategoryBean;
        this.f72389c = i10;
    }

    public final void onClick(View view) {
        this.f72387a.m(this.f72388b, this.f72389c, view);
    }
}
