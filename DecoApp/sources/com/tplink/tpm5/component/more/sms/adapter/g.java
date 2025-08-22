package com.tplink.tpm5.component.more.sms.adapter;

import android.view.View;
import com.tplink.tpm5.component.more.sms.adapter.h;
import com.tplink.tpm5.component.more.sms.repository.bo.SmsV2Bean;

public final /* synthetic */ class g implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f64957a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SmsV2Bean f64958b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ h.d f64959c;

    public /* synthetic */ g(h hVar, SmsV2Bean smsV2Bean, h.d dVar) {
        this.f64957a = hVar;
        this.f64958b = smsV2Bean;
        this.f64959c = dVar;
    }

    public final void onClick(View view) {
        this.f64957a.s(this.f64958b, this.f64959c, view);
    }
}
