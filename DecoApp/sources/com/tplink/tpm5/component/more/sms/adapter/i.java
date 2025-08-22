package com.tplink.tpm5.component.more.sms.adapter;

import android.view.View;
import com.tplink.design.list.e;
import com.tplink.tpm5.component.more.sms.repository.bo.SmsV2NumBean;

public final /* synthetic */ class i implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f64968a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ e f64969b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SmsV2NumBean f64970c;

    public /* synthetic */ i(k kVar, e eVar, SmsV2NumBean smsV2NumBean) {
        this.f64968a = kVar;
        this.f64969b = eVar;
        this.f64970c = smsV2NumBean;
    }

    public final void onClick(View view) {
        this.f64968a.r(this.f64969b, this.f64970c, view);
    }
}
