package com.tplink.tpm5.component.more.workingmode.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumComponent;
import com.tplink.tpm5.component.more.datasetting.viewmodel.e;
import com.tplink.tpm5.component.more.workingmode.repository.bo.BackupBean;
import com.tplink.tpm5.component.more.workingmode.repository.bo.WorkingModeBean;
import com.tplink.tpm5.component.more.workingmode.repository.j;
import java.util.HashSet;
import java.util.Set;

public class a extends e {

    /* renamed from: i  reason: collision with root package name */
    private final j f72040i = ((j) t.a(this.f60585c, j.class));

    /* renamed from: j  reason: collision with root package name */
    private boolean f72041j = false;

    public a(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        w();
    }

    private void w() {
        k f10 = this.f72040i.u().f();
        WorkingModeBean workingModeBean = f10 != null ? (WorkingModeBean) f10.c() : null;
        Set hashSet = new HashSet();
        if (!(workingModeBean == null || workingModeBean.getBackupList() == null || workingModeBean.getBackupList().isEmpty())) {
            for (BackupBean next : workingModeBean.getBackupList()) {
                if (next.getMode() == workingModeBean.getMode()) {
                    hashSet = next.getBackupComponentSet();
                }
            }
        }
        this.f72041j = hashSet.contains(EnumComponent.SMS);
    }

    public boolean p() {
        return this.f72041j;
    }
}
