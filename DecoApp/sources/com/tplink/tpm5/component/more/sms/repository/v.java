package com.tplink.tpm5.component.more.sms.repository;

import com.tplink.tpm5.component.more.sms.repository.bo.params.SmsV2MarkParams;
import ol.o;

public final /* synthetic */ class v implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ w f65015a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SmsV2MarkParams f65016b;

    public /* synthetic */ v(w wVar, SmsV2MarkParams smsV2MarkParams) {
        this.f65015a = wVar;
        this.f65016b = smsV2MarkParams;
    }

    public final Object apply(Object obj) {
        return this.f65015a.k0(this.f65016b, (Boolean) obj);
    }
}
