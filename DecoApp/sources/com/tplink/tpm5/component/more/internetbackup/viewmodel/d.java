package com.tplink.tpm5.component.more.internetbackup.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.InternetBackupAnalysisBean;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.hybridmesh.repository.bo.HybridMeshInfoBean;
import com.tplink.tpm5.component.more.hybridmesh.repository.g;
import com.tplink.tpm5.component.more.internetbackup.repository.bo.InternetBackupBean;
import com.tplink.tpm5.component.more.internetbackup.repository.k;
import com.tplink.tpm5.component.more.workingmode.repository.bo.BackupBean;
import com.tplink.tpm5.component.more.workingmode.repository.bo.WorkingModeBean;
import com.tplink.tpm5.component.more.workingmode.repository.j;
import io.reactivex.z;
import java.util.ArrayList;

public class d extends h {

    /* renamed from: e  reason: collision with root package name */
    private final k f63346e = ((k) t.a(this.f60585c, k.class));

    /* renamed from: f  reason: collision with root package name */
    private final j f63347f = ((j) t.a(this.f60585c, j.class));

    /* renamed from: g  reason: collision with root package name */
    private final g f63348g = ((g) t.a(this.f60585c, g.class));

    public d(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Boolean m(com.tplink.apps.extensions.resource.k kVar) {
        if (!(kVar == null || kVar.c() == null || ((WorkingModeBean) kVar.c()).getBackupList() == null)) {
            for (BackupBean next : ((WorkingModeBean) kVar.c()).getBackupList()) {
                if (((WorkingModeBean) kVar.c()).getMode() == next.getMode()) {
                    return Boolean.valueOf(next.isEnable() && ("lte".equals(next.getType()) || BackupBean.BackupType.MOBILE_5G.equals(next.getType())));
                }
            }
        }
        return Boolean.FALSE;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Boolean n(HybridMeshInfoBean hybridMeshInfoBean) {
        if (hybridMeshInfoBean == null) {
            return null;
        }
        return hybridMeshInfoBean.getEnable();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Boolean o(com.tplink.apps.extensions.resource.k kVar) {
        return (kVar == null || kVar.c() == null) ? Boolean.FALSE : ((InternetBackupBean) kVar.c()).isEnable();
    }

    public LiveData<Boolean> f() {
        return r0.b(this.f63347f.u(), new b());
    }

    public String g() {
        return this.f63347f.n();
    }

    public LiveData<Boolean> h() {
        return r0.b(this.f63348g.Z(), new c());
    }

    public LiveData<Boolean> i() {
        return r0.b(this.f63346e.r(), new a());
    }

    public boolean j() {
        return this.f63347f.y();
    }

    public boolean k() {
        return this.f60585c.M4();
    }

    public boolean l() {
        return this.f60585c.d5();
    }

    public void p() {
        ArrayList arrayList = new ArrayList();
        if (j()) {
            arrayList.add(this.f63347f.t());
        }
        if (k()) {
            arrayList.add(this.f63348g.X());
        }
        if (l()) {
            arrayList.add(this.f63346e.s());
        }
        z.mergeDelayError(arrayList, 1).subscribe();
    }

    public void q(String str) {
        InternetBackupAnalysisBean internetBackupAnalysisBean = new InternetBackupAnalysisBean(j(), k(), l());
        internetBackupAnalysisBean.setEnabledBackup(str);
        sk.c.k().v(a.b.f59270c1, a.C0470a.D5, internetBackupAnalysisBean.toString());
    }
}
