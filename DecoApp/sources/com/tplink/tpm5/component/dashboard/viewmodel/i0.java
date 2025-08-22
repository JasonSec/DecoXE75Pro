package com.tplink.tpm5.component.dashboard.viewmodel;

import com.tplink.apps.network.cloud.nbu.model.backup.ConfigBackupBean;
import java.util.List;
import ol.o;

public final /* synthetic */ class i0 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ConfigBackupBean f60995a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f60996b;

    public /* synthetic */ i0(ConfigBackupBean configBackupBean, String str) {
        this.f60995a = configBackupBean;
        this.f60996b = str;
    }

    public final Object apply(Object obj) {
        return d1.Q1(this.f60995a, this.f60996b, (List) obj);
    }
}
