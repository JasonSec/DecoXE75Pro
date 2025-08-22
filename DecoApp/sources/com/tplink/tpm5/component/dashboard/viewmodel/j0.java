package com.tplink.tpm5.component.dashboard.viewmodel;

import android.util.Pair;
import com.tplink.apps.network.cloud.nbu.model.backup.ConfigBackupBean;
import ol.g;

public final /* synthetic */ class j0 implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d1 f60998a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ConfigBackupBean f60999b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f61000c;

    public /* synthetic */ j0(d1 d1Var, ConfigBackupBean configBackupBean, String str) {
        this.f60998a = d1Var;
        this.f60999b = configBackupBean;
        this.f61000c = str;
    }

    public final void accept(Object obj) {
        this.f60998a.R1(this.f60999b, this.f61000c, (Pair) obj);
    }
}
