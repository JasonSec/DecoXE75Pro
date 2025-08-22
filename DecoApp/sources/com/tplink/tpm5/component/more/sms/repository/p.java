package com.tplink.tpm5.component.more.sms.repository;

import com.tplink.tpm5.component.more.sms.repository.bo.params.SmsV2LoadParams;
import com.tplink.tpm5.component.more.sms.repository.bo.result.SmsV2NewestResult;
import ol.o;

public final /* synthetic */ class p implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ w f65004a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SmsV2LoadParams f65005b;

    public /* synthetic */ p(w wVar, SmsV2LoadParams smsV2LoadParams) {
        this.f65004a = wVar;
        this.f65005b = smsV2LoadParams;
    }

    public final Object apply(Object obj) {
        return this.f65004a.g0(this.f65005b, (SmsV2NewestResult) obj);
    }
}
