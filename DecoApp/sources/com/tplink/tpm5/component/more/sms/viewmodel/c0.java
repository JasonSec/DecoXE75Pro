package com.tplink.tpm5.component.more.sms.viewmodel;

import com.tplink.tpm5.component.more.sms.repository.bo.params.SmsV2LoadParams;
import com.tplink.tpm5.component.more.sms.repository.bo.result.SmsV2NumMsgResult;
import ol.g;

public final /* synthetic */ class c0 implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SmsV2LoadParams f65128a;

    public /* synthetic */ c0(SmsV2LoadParams smsV2LoadParams) {
        this.f65128a = smsV2LoadParams;
    }

    public final void accept(Object obj) {
        s0.J(this.f65128a, (SmsV2NumMsgResult) obj);
    }
}
