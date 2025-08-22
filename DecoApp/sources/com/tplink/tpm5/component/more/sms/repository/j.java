package com.tplink.tpm5.component.more.sms.repository;

import com.tplink.tpm5.component.more.sms.repository.bo.params.SmsMarkParams;
import ol.o;

public final /* synthetic */ class j implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ w f64996a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SmsMarkParams f64997b;

    public /* synthetic */ j(w wVar, SmsMarkParams smsMarkParams) {
        this.f64996a = wVar;
        this.f64997b = smsMarkParams;
    }

    public final Object apply(Object obj) {
        return this.f64996a.j0(this.f64997b, (Boolean) obj);
    }
}
