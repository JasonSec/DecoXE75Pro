package com.tplink.tpm5.component.more.internetbackup.repository;

import com.tplink.tpm5.component.more.internetbackup.repository.bo.InternetBackupBean;
import ol.g;

public final /* synthetic */ class f implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f63208a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ InternetBackupBean f63209b;

    public /* synthetic */ f(k kVar, InternetBackupBean internetBackupBean) {
        this.f63208a = kVar;
        this.f63209b = internetBackupBean;
    }

    public final void accept(Object obj) {
        this.f63208a.z(this.f63209b, (Throwable) obj);
    }
}
