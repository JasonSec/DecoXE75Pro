package com.tplink.tpm5.component.more.sms.repository;

import com.tplink.tpm5.component.more.sms.repository.bo.SmsListResult;
import com.tplink.tpm5.component.more.sms.repository.bo.params.SmsListParams;
import ol.o;

public final /* synthetic */ class u implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ w f65013a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SmsListParams f65014b;

    public /* synthetic */ u(w wVar, SmsListParams smsListParams) {
        this.f65013a = wVar;
        this.f65014b = smsListParams;
    }

    public final Object apply(Object obj) {
        return this.f65013a.e0(this.f65014b, (SmsListResult) obj);
    }
}
