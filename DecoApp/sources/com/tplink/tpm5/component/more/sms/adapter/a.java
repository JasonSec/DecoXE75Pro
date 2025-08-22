package com.tplink.tpm5.component.more.sms.adapter;

import android.view.View;
import com.tplink.design.list.e;
import com.tplink.tpm5.component.more.sms.repository.bo.SmsBean;

public final /* synthetic */ class a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f64936a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ e f64937b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SmsBean f64938c;

    public /* synthetic */ a(e eVar, e eVar2, SmsBean smsBean) {
        this.f64936a = eVar;
        this.f64937b = eVar2;
        this.f64938c = smsBean;
    }

    public final void onClick(View view) {
        this.f64936a.r(this.f64937b, this.f64938c, view);
    }
}
