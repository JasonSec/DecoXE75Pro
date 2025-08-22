package com.tplink.tpm5.component.more.sms.viewmodel;

import com.tplink.tpm5.component.more.sms.repository.bo.SmsSendResult;
import ol.g;

public final /* synthetic */ class j implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ q f65148a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int[] f65149b;

    public /* synthetic */ j(q qVar, int[] iArr) {
        this.f65148a = qVar;
        this.f65149b = iArr;
    }

    public final void accept(Object obj) {
        this.f65148a.I(this.f65149b, (SmsSendResult) obj);
    }
}
