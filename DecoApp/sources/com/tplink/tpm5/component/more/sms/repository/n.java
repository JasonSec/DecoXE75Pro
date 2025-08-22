package com.tplink.tpm5.component.more.sms.repository;

import com.tplink.tpm5.component.more.sms.repository.bo.SmsIdBean;
import com.tplink.tpm5.component.more.sms.repository.bo.params.SmsSendParams;
import ol.g;

public final /* synthetic */ class n implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ w f65000a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SmsSendParams f65001b;

    public /* synthetic */ n(w wVar, SmsSendParams smsSendParams) {
        this.f65000a = wVar;
        this.f65001b = smsSendParams;
    }

    public final void accept(Object obj) {
        this.f65000a.s0(this.f65001b, (SmsIdBean) obj);
    }
}
