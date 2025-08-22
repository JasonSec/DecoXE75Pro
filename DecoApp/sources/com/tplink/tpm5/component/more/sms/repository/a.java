package com.tplink.tpm5.component.more.sms.repository;

import com.tplink.tpm5.component.more.sms.repository.bo.SmsIdBean;
import com.tplink.tpm5.component.more.sms.repository.bo.params.SmsSendParams;
import ol.o;

public final /* synthetic */ class a implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ w f64981a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SmsSendParams f64982b;

    public /* synthetic */ a(w wVar, SmsSendParams smsSendParams) {
        this.f64981a = wVar;
        this.f64982b = smsSendParams;
    }

    public final Object apply(Object obj) {
        return this.f64981a.q0(this.f64982b, (SmsIdBean) obj);
    }
}
