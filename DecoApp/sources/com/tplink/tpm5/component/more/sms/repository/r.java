package com.tplink.tpm5.component.more.sms.repository;

import com.tplink.tpm5.component.more.sms.repository.bo.SmsIdBean;
import com.tplink.tpm5.component.more.sms.repository.bo.SmsSendResult;
import ol.o;

public final /* synthetic */ class r implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ w f65008a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SmsIdBean f65009b;

    public /* synthetic */ r(w wVar, SmsIdBean smsIdBean) {
        this.f65008a = wVar;
        this.f65009b = smsIdBean;
    }

    public final Object apply(Object obj) {
        return this.f65008a.i0(this.f65009b, (SmsSendResult) obj);
    }
}
