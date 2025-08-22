package com.tplink.tpm5.component.more.internetbackup.repository;

import com.tplink.tpm5.component.more.internetbackup.repository.bo.InternetBackupBean;
import java.util.concurrent.Callable;

public final /* synthetic */ class a implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f63198a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ InternetBackupBean f63199b;

    public /* synthetic */ a(k kVar, InternetBackupBean internetBackupBean) {
        this.f63198a = kVar;
        this.f63199b = internetBackupBean;
    }

    public final Object call() {
        return this.f63198a.C(this.f63199b);
    }
}
