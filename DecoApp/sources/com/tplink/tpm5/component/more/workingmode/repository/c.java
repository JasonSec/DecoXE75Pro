package com.tplink.tpm5.component.more.workingmode.repository;

import com.tplink.tpm5.component.more.workingmode.repository.bo.BackupBean;
import ol.o;

public final /* synthetic */ class c implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j f71955a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BackupBean f71956b;

    public /* synthetic */ c(j jVar, BackupBean backupBean) {
        this.f71955a = jVar;
        this.f71956b = backupBean;
    }

    public final Object apply(Object obj) {
        return this.f71955a.D(this.f71956b, (Boolean) obj);
    }
}
