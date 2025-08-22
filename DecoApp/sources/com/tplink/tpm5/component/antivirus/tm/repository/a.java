package com.tplink.tpm5.component.antivirus.tm.repository;

import com.tplink.tpm5.component.antivirus.tm.repository.bo.params.SecurityInfoSetParams;
import java.util.concurrent.Callable;

public final /* synthetic */ class a implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ w f59913a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f59914b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SecurityInfoSetParams f59915c;

    public /* synthetic */ a(w wVar, long j10, SecurityInfoSetParams securityInfoSetParams) {
        this.f59913a = wVar;
        this.f59914b = j10;
        this.f59915c = securityInfoSetParams;
    }

    public final Object call() {
        return this.f59913a.i0(this.f59914b, this.f59915c);
    }
}
