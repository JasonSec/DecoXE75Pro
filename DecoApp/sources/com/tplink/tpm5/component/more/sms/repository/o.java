package com.tplink.tpm5.component.more.sms.repository;

import com.tplink.tpm5.component.more.sms.repository.bo.params.SmsV2LoadParams;
import com.tplink.tpm5.component.more.sms.repository.bo.result.SmsV2NumMsgResult;

public final /* synthetic */ class o implements ol.o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ w f65002a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SmsV2LoadParams f65003b;

    public /* synthetic */ o(w wVar, SmsV2LoadParams smsV2LoadParams) {
        this.f65002a = wVar;
        this.f65003b = smsV2LoadParams;
    }

    public final Object apply(Object obj) {
        return this.f65002a.h0(this.f65003b, (SmsV2NumMsgResult) obj);
    }
}
