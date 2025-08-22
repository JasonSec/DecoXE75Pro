package com.tplink.tpm5.component.more.sms.adapter;

import android.view.View;
import com.tplink.tpm5.component.more.sms.repository.bo.SmsBean;

public final /* synthetic */ class b implements View.OnLongClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f64939a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SmsBean f64940b;

    public /* synthetic */ b(e eVar, SmsBean smsBean) {
        this.f64939a = eVar;
        this.f64940b = smsBean;
    }

    public final boolean onLongClick(View view) {
        return this.f64939a.s(this.f64940b, view);
    }
}
