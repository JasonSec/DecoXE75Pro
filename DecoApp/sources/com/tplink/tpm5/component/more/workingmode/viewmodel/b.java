package com.tplink.tpm5.component.more.workingmode.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumComponent;
import com.tplink.tpm5.component.more.cpe.viewmodel.p0;
import com.tplink.tpm5.component.more.workingmode.repository.bo.BackupBean;
import com.tplink.tpm5.component.more.workingmode.repository.bo.WorkingModeBean;
import com.tplink.tpm5.component.more.workingmode.repository.j;
import java.util.HashSet;
import java.util.Set;

public class b extends p0 {

    /* renamed from: j  reason: collision with root package name */
    private final j f72043j = ((j) t.a(this.f60585c, j.class));

    /* renamed from: k  reason: collision with root package name */
    private boolean f72044k = false;

    /* renamed from: l  reason: collision with root package name */
    private boolean f72045l = false;

    /* renamed from: m  reason: collision with root package name */
    private boolean f72046m = false;

    public b(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        f0();
    }

    private void f0() {
        k f10 = this.f72043j.u().f();
        WorkingModeBean workingModeBean = f10 != null ? (WorkingModeBean) f10.c() : null;
        Set hashSet = new HashSet();
        if (!(workingModeBean == null || workingModeBean.getBackupList() == null || workingModeBean.getBackupList().isEmpty())) {
            for (BackupBean next : workingModeBean.getBackupList()) {
                if (next.getMode() == workingModeBean.getMode()) {
                    hashSet = next.getBackupComponentSet();
                }
            }
        }
        this.f72044k = hashSet.contains(EnumComponent.BAND_SEARCH);
        this.f72045l = hashSet.contains(EnumComponent.NETWORK_SEARCH);
        this.f72046m = hashSet.contains(EnumComponent.RADIO_FREQUENCY);
    }

    public boolean D() {
        return this.f72045l;
    }

    public boolean E() {
        return this.f72046m;
    }

    public boolean y() {
        return this.f72044k;
    }
}
