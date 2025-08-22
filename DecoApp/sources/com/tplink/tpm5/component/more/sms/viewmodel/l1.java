package com.tplink.tpm5.component.more.sms.viewmodel;

import androidx.paging.l;
import com.tplink.tpm5.component.more.sms.repository.bo.result.SmsV2NewestResult;
import ol.g;

public final /* synthetic */ class l1 implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l.e f65163a;

    public /* synthetic */ l1(l.e eVar) {
        this.f65163a = eVar;
    }

    public final void accept(Object obj) {
        this.f65163a.a(((SmsV2NewestResult) obj).getNumberInfoList());
    }
}
