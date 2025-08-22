package com.tplink.tpm5.component.more.workingmode.viewmodel;

import com.tplink.tpm5.component.more.workingmode.repository.bo.BackupBean;
import ol.g;

public final /* synthetic */ class m implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s f72077a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BackupBean f72078b;

    public /* synthetic */ m(s sVar, BackupBean backupBean) {
        this.f72077a = sVar;
        this.f72078b = backupBean;
    }

    public final void accept(Object obj) {
        this.f72077a.c0(this.f72078b, (Throwable) obj);
    }
}
