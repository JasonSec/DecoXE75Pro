package com.tplink.tpm5.component.more.sms.adapter;

import android.view.View;
import com.tplink.tpm5.component.more.sms.repository.bo.SmsV2Bean;

public final /* synthetic */ class f implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f64955a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SmsV2Bean f64956b;

    public /* synthetic */ f(h hVar, SmsV2Bean smsV2Bean) {
        this.f64955a = hVar;
        this.f64956b = smsV2Bean;
    }

    public final void onClick(View view) {
        this.f64955a.t(this.f64956b, view);
    }
}
