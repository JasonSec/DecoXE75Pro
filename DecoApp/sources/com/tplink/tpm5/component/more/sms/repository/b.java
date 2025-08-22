package com.tplink.tpm5.component.more.sms.repository;

import com.tplink.tpm5.component.more.sms.repository.bo.params.SmsV2DeleteParams;
import ol.o;

public final /* synthetic */ class b implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ w f64983a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SmsV2DeleteParams f64984b;

    public /* synthetic */ b(w wVar, SmsV2DeleteParams smsV2DeleteParams) {
        this.f64983a = wVar;
        this.f64984b = smsV2DeleteParams;
    }

    public final Object apply(Object obj) {
        return this.f64983a.n0(this.f64984b, (Boolean) obj);
    }
}
