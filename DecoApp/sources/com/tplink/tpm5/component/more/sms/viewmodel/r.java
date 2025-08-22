package com.tplink.tpm5.component.more.sms.viewmodel;

import androidx.paging.l;
import com.tplink.tpm5.component.more.sms.repository.bo.SmsBoxBean;
import com.tplink.tpm5.component.more.sms.repository.bo.SmsListResult;
import com.tplink.tpm5.component.more.sms.repository.bo.params.SmsListParams;
import ol.g;

public final /* synthetic */ class r implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ y f65179a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ l.b f65180b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SmsListParams f65181c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f65182d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ l.e f65183e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ SmsBoxBean f65184f;

    public /* synthetic */ r(y yVar, l.b bVar, SmsListParams smsListParams, int i10, l.e eVar, SmsBoxBean smsBoxBean) {
        this.f65179a = yVar;
        this.f65180b = bVar;
        this.f65181c = smsListParams;
        this.f65182d = i10;
        this.f65183e = eVar;
        this.f65184f = smsBoxBean;
    }

    public final void accept(Object obj) {
        this.f65179a.v(this.f65180b, this.f65181c, this.f65182d, this.f65183e, this.f65184f, (SmsListResult) obj);
    }
}
