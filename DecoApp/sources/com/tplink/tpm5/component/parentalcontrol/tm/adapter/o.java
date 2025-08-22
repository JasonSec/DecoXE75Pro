package com.tplink.tpm5.component.parentalcontrol.tm.adapter;

import android.view.View;
import com.tplink.design.list.TPTwoLineItemView;

public final /* synthetic */ class o implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ q f75725a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPTwoLineItemView f75726b;

    public /* synthetic */ o(q qVar, TPTwoLineItemView tPTwoLineItemView) {
        this.f75725a = qVar;
        this.f75726b = tPTwoLineItemView;
    }

    public final void onClick(View view) {
        this.f75725a.r(this.f75726b, view);
    }
}
