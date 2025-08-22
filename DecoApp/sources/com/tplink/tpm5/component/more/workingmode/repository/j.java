package com.tplink.tpm5.component.more.workingmode.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.libtpnetwork.mesh.repository.s1;
import com.tplink.tpm5.component.more.workingmode.repository.bo.BackupBean;
import com.tplink.tpm5.component.more.workingmode.repository.bo.DslBackupBean;
import com.tplink.tpm5.component.more.workingmode.repository.bo.OfflineDetectionBean;
import com.tplink.tpm5.component.more.workingmode.repository.bo.WorkingModeBean;
import com.tplink.tpm5.component.more.workingmode.repository.bo.params.WorkingModeParams;
import com.tplink.tpm5.component.more.workingmode.repository.bo.result.WorkingModeResult;
import io.reactivex.a;
import io.reactivex.g;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import ol.o;

public class j extends d {

    /* renamed from: e  reason: collision with root package name */
    private static final String f71965e = "WorkingModeModel";

    /* renamed from: f  reason: collision with root package name */
    private static final String f71966f = "mWorkingModeInfo";

    /* renamed from: g  reason: collision with root package name */
    private static final String f71967g = "mOfflineDetectionInfo";

    /* renamed from: a  reason: collision with root package name */
    private WorkingModeBean f71968a;

    /* renamed from: b  reason: collision with root package name */
    private OfflineDetectionBean f71969b;

    /* renamed from: c  reason: collision with root package name */
    private final f0<k<WorkingModeBean>> f71970c = new f0<>();

    /* renamed from: d  reason: collision with root package name */
    private final f0<k<OfflineDetectionBean>> f71971d = new f0<>();

    protected j(c cVar) {
        super(cVar);
        WorkingModeBean workingModeBean = new WorkingModeBean();
        this.f71968a = workingModeBean;
        EnumOperationMode enumOperationMode = EnumOperationMode.MODE_ROUTER;
        workingModeBean.setMode(enumOperationMode);
        ArrayList arrayList = new ArrayList();
        arrayList.add(enumOperationMode);
        arrayList.add(EnumOperationMode.MODE_AP);
        this.f71968a.setModeList(arrayList);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ OfflineDetectionBean B(OfflineDetectionBean offlineDetectionBean) throws Exception {
        this.f71969b = offlineDetectionBean;
        return offlineDetectionBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WorkingModeBean C(WorkingModeBean workingModeBean) throws Exception {
        this.f71968a = workingModeBean;
        return workingModeBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WorkingModeBean D(BackupBean backupBean, Boolean bool) throws Exception {
        R(backupBean);
        return this.f71968a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ OfflineDetectionBean E(OfflineDetectionBean offlineDetectionBean, Boolean bool) throws Exception {
        Q(offlineDetectionBean);
        return this.f71969b;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g F(Boolean bool) throws Exception {
        return ((s1) t.a((c) this.networkContext, s1.class)).Y0().ignoreElements();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g G(Boolean bool) throws Exception {
        return bool.booleanValue() ? postRequestForSet(r.f56432s8, null, Boolean.class).e0(new i(this)) : a.w();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WorkingModeBean H(EnumOperationMode enumOperationMode) throws Exception {
        this.f71968a.setMode(enumOperationMode);
        ((c) this.networkContext).F(Boolean.TRUE);
        return this.f71968a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WorkingModeBean I(WorkingModeResult workingModeResult) throws Exception {
        if (workingModeResult.getRebootTime() == 0) {
            ((c) this.networkContext).F(Boolean.FALSE);
        } else {
            this.appClient.y0();
        }
        return this.f71968a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WorkingModeBean J(EnumOperationMode enumOperationMode, Throwable th2) throws Exception {
        K(th2, enumOperationMode);
        return this.f71968a;
    }

    private void K(Throwable th2, EnumOperationMode enumOperationMode) {
        if (!(th2 instanceof TMPException) || ((TMPException) th2).getErrCode() != -3301) {
            this.f71968a.setMode(enumOperationMode);
        } else {
            ((c) this.networkContext).F(Boolean.FALSE);
        }
    }

    private void Q(OfflineDetectionBean offlineDetectionBean) {
        if (offlineDetectionBean != null) {
            if (offlineDetectionBean.getDetectMode() != null) {
                this.f71969b.setDetectMode(offlineDetectionBean.getDetectMode());
            }
            if (offlineDetectionBean.getDns() != null) {
                this.f71969b.setDns(offlineDetectionBean.getDns());
            }
            if (offlineDetectionBean.getPing() != null) {
                if (offlineDetectionBean.getPing().getIpv4() != null) {
                    this.f71969b.getPing().setIpv4(offlineDetectionBean.getPing().getIpv4());
                }
                if (offlineDetectionBean.getPing().getIpv6() != null) {
                    this.f71969b.getPing().setIpv6(offlineDetectionBean.getPing().getIpv6());
                }
            }
        }
    }

    private void R(BackupBean backupBean) {
        for (BackupBean next : this.f71968a.getBackupList()) {
            if (next.getMode().equals(backupBean.getMode()) && next.getType().equals(backupBean.getType())) {
                next.setEnable(backupBean.isEnable());
                return;
            }
        }
    }

    public boolean A() {
        if (!((c) this.networkContext).B6()) {
            return false;
        }
        return BackupBean.BackupType.MOBILE_5G.equals(n());
    }

    public a L(DslBackupBean dslBackupBean) {
        return postRequestForSet(r.f56473w5, dslBackupBean, Boolean.class).t0();
    }

    public a M(BackupBean backupBean) {
        return postRequestForSet(r.f56403q1, backupBean, Boolean.class, WorkingModeBean.class, Boolean.TRUE, (Callable) null, new c(this, backupBean), (o) null, f71966f, this.f71970c).t0();
    }

    public a N(OfflineDetectionBean offlineDetectionBean) {
        return postRequestForSet(s(), offlineDetectionBean, Boolean.class, OfflineDetectionBean.class, Boolean.TRUE, (Callable) null, new a(this, offlineDetectionBean), (o) null, f71966f, this.f71971d).t0();
    }

    public a O() {
        return z.just(Boolean.valueOf(((c) this.networkContext).E6())).flatMapCompletable(new e(this));
    }

    public z<WorkingModeResult> P(EnumOperationMode enumOperationMode) {
        return postRequestForSet(r.f56392p1, new WorkingModeParams(enumOperationMode), WorkingModeResult.class, WorkingModeBean.class, null, new f(this, enumOperationMode), new g(this), new h(this, this.f71968a.getMode()), f71966f, this.f71970c).N1();
    }

    /* access modifiers changed from: protected */
    public String getModuleTag() {
        return f71965e;
    }

    public String n() {
        if (!(this.f71970c.f() == null || this.f71970c.f().c() == null || ((WorkingModeBean) this.f71970c.f().c()).getBackupList() == null)) {
            for (BackupBean next : ((WorkingModeBean) this.f71970c.f().c()).getBackupList()) {
                if (((WorkingModeBean) this.f71970c.f().c()).getMode() == next.getMode()) {
                    return next.getType();
                }
            }
        }
        return null;
    }

    public z<DslBackupBean> o() {
        return postRequestForGet(r.f56462v5, null, DslBackupBean.class).N1();
    }

    public LiveData<k<OfflineDetectionBean>> p() {
        return this.f71971d;
    }

    public z<OfflineDetectionBean> q() {
        return postRequestForGet(r(), null, OfflineDetectionBean.class, new b(this), (ol.g<Throwable>) null, f71967g, this.f71971d).N1();
    }

    /* access modifiers changed from: protected */
    public short r() {
        return r.f56414r1;
    }

    /* access modifiers changed from: protected */
    public short s() {
        return r.f56425s1;
    }

    public z<WorkingModeBean> t() {
        return postRequestForGet(r.f56381o1, null, WorkingModeBean.class, new d(this), (ol.g<Throwable>) null, f71966f, this.f71970c).N1();
    }

    public LiveData<k<WorkingModeBean>> u() {
        return this.f71970c;
    }

    public boolean v() {
        return ((c) this.networkContext).d5() || ((c) this.networkContext).M4() || y();
    }

    public boolean w(String str) {
        k f10 = this.f71970c.f();
        WorkingModeBean workingModeBean = f10 != null ? (WorkingModeBean) f10.c() : null;
        if (workingModeBean == null) {
            return false;
        }
        for (BackupBean next : workingModeBean.getBackupList()) {
            if (workingModeBean.getMode() == next.getMode() && str.equals(next.getType())) {
                return z();
            }
        }
        return false;
    }

    public boolean x() {
        if (!(this.f71970c.f() == null || this.f71970c.f().c() == null || ((WorkingModeBean) this.f71970c.f().c()).getBackupList() == null)) {
            for (BackupBean next : ((WorkingModeBean) this.f71970c.f().c()).getBackupList()) {
                if (((WorkingModeBean) this.f71970c.f().c()).getMode() == next.getMode()) {
                    return next.isEnable();
                }
            }
        }
        return false;
    }

    public boolean y() {
        if (!((c) this.networkContext).B6()) {
            return false;
        }
        String n10 = n();
        return "lte".equals(n10) || BackupBean.BackupType.MOBILE_5G.equals(n10);
    }

    public boolean z() {
        int d52 = ((c) this.networkContext).d5();
        if (((c) this.networkContext).M4()) {
            d52++;
        }
        if (d52 == 0) {
            return false;
        }
        if (d52 > 1) {
            return true;
        }
        return y();
    }
}
