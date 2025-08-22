package com.tplink.tpm5.component.more.sms.viewmodel;

import com.tplink.tpm5.component.more.sms.repository.bo.params.SmsSendParams;
import ol.o;

public final /* synthetic */ class n implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ q f65166a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SmsSendParams f65167b;

    public /* synthetic */ n(q qVar, SmsSendParams smsSendParams) {
        this.f65166a = qVar;
        this.f65167b = smsSendParams;
    }

    public final Object apply(Object obj) {
        return this.f65166a.B(this.f65167b, (Boolean) obj);
    }
}
