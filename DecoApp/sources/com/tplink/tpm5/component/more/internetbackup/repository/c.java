package com.tplink.tpm5.component.more.internetbackup.repository;

import com.tplink.tpm5.component.more.internetbackup.repository.bo.InternetBackupBean;
import ol.o;

public final /* synthetic */ class c implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f63202a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ InternetBackupBean f63203b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ InternetBackupBean f63204c;

    public /* synthetic */ c(k kVar, InternetBackupBean internetBackupBean, InternetBackupBean internetBackupBean2) {
        this.f63202a = kVar;
        this.f63203b = internetBackupBean;
        this.f63204c = internetBackupBean2;
    }

    public final Object apply(Object obj) {
        return this.f63202a.E(this.f63203b, this.f63204c, (Throwable) obj);
    }
}
