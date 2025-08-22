package com.tplink.tpm5.component.more.internetbackup.repository;

import com.tplink.tpm5.component.more.internetbackup.repository.bo.InternetBackupBean;
import ol.g;

public final /* synthetic */ class h implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f63212a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ InternetBackupBean f63213b;

    public /* synthetic */ h(k kVar, InternetBackupBean internetBackupBean) {
        this.f63212a = kVar;
        this.f63213b = internetBackupBean;
    }

    public final void accept(Object obj) {
        this.f63212a.B(this.f63213b, (Throwable) obj);
    }
}
