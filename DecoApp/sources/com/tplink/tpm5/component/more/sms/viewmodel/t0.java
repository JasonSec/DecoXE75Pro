package com.tplink.tpm5.component.more.sms.viewmodel;

import androidx.paging.l;
import com.tplink.tpm5.component.more.sms.repository.bo.result.SmsV2NumMsgResult;
import ol.g;

public final /* synthetic */ class t0 implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l.e f65200a;

    public /* synthetic */ t0(l.e eVar) {
        this.f65200a = eVar;
    }

    public final void accept(Object obj) {
        this.f65200a.a(((SmsV2NumMsgResult) obj).getMessageList());
    }
}
