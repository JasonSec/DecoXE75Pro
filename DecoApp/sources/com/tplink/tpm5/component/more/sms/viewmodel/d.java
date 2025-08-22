package com.tplink.tpm5.component.more.sms.viewmodel;

import com.tplink.tpm5.component.more.sms.repository.bo.params.SmsSendParams;
import ol.o;

public final /* synthetic */ class d implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ q f65131a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SmsSendParams f65132b;

    public /* synthetic */ d(q qVar, SmsSendParams smsSendParams) {
        this.f65131a = qVar;
        this.f65132b = smsSendParams;
    }

    public final Object apply(Object obj) {
        return this.f65131a.x(this.f65132b, (Boolean) obj);
    }
}
