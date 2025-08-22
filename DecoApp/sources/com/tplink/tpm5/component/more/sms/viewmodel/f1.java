package com.tplink.tpm5.component.more.sms.viewmodel;

import com.tplink.tpm5.component.more.sms.repository.bo.params.SmsV2LoadParams;
import com.tplink.tpm5.component.more.sms.repository.bo.result.SmsV2NewestResult;
import ol.g;

public final /* synthetic */ class f1 implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SmsV2LoadParams f65140a;

    public /* synthetic */ f1(SmsV2LoadParams smsV2LoadParams) {
        this.f65140a = smsV2LoadParams;
    }

    public final void accept(Object obj) {
        k1.E(this.f65140a, (SmsV2NewestResult) obj);
    }
}
