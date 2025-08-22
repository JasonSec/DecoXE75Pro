package com.tplink.tpm5.component.more.sms.viewmodel;

import com.tplink.tpm5.component.more.sms.repository.bo.SmsIdBean;
import ol.o;

public final /* synthetic */ class a implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ q f65120a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SmsIdBean f65121b;

    public /* synthetic */ a(q qVar, SmsIdBean smsIdBean) {
        this.f65120a = qVar;
        this.f65121b = smsIdBean;
    }

    public final Object apply(Object obj) {
        return this.f65120a.K(this.f65121b, (Long) obj);
    }
}
