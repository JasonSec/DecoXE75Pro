package com.tplink.tpm5.component.more.sms.repository;

import com.tplink.tpm5.component.more.sms.repository.bo.params.SmsDeleteParams;
import ol.o;

public final /* synthetic */ class q implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ w f65006a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SmsDeleteParams f65007b;

    public /* synthetic */ q(w wVar, SmsDeleteParams smsDeleteParams) {
        this.f65006a = wVar;
        this.f65007b = smsDeleteParams;
    }

    public final Object apply(Object obj) {
        return this.f65006a.m0(this.f65007b, (Boolean) obj);
    }
}
