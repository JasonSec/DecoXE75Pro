package com.tplink.tpm5.component.more.workingmode.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumComponent;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.NegotiationComponentBean;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.fixedwanport.repository.bo.FixedWanPortBean;
import com.tplink.tpm5.component.more.fixedwanport.repository.d;
import com.tplink.tpm5.component.more.workingmode.bean.BackupSettingItemBean;
import com.tplink.tpm5.component.more.workingmode.repository.bo.BackupBean;
import com.tplink.tpm5.component.more.workingmode.repository.bo.DslBackupBean;
import com.tplink.tpm5.component.more.workingmode.repository.bo.WorkingModeBean;
import com.tplink.tpm5.component.more.workingmode.repository.j;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import ol.g;
import org.jetbrains.annotations.NotNull;
import ta.a;

public class s extends h {

    /* renamed from: p  reason: collision with root package name */
    private static final int f72084p = 5;

    /* renamed from: q  reason: collision with root package name */
    private static final int f72085q = 5;

    /* renamed from: e  reason: collision with root package name */
    private final j f72086e;

    /* renamed from: f  reason: collision with root package name */
    private final d f72087f;

    /* renamed from: g  reason: collision with root package name */
    private final f0<Boolean> f72088g = new f0<>();

    /* renamed from: h  reason: collision with root package name */
    private final f0<DslBackupBean> f72089h = new f0<>();

    /* renamed from: i  reason: collision with root package name */
    private final f0<Boolean> f72090i = new f0<>();

    /* renamed from: j  reason: collision with root package name */
    private final f0<Boolean> f72091j = new f0<>();

    /* renamed from: k  reason: collision with root package name */
    private final d0<List<BackupSettingItemBean>> f72092k;

    /* renamed from: l  reason: collision with root package name */
    private final Map<BackupSettingItemBean.SettingFeature, BackupSettingItemBean> f72093l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f72094m;

    /* renamed from: n  reason: collision with root package name */
    private b f72095n;

    /* renamed from: o  reason: collision with root package name */
    private final g0<FixedWanPortBean> f72096o;

    public s(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        d0<List<BackupSettingItemBean>> d0Var = new d0<>();
        this.f72092k = d0Var;
        this.f72093l = new HashMap();
        this.f72094m = false;
        this.f72095n = null;
        this.f72096o = new j(this);
        j jVar = (j) t.a(this.f60585c, j.class);
        this.f72086e = jVar;
        this.f72087f = (d) t.a(this.f60585c, d.class);
        d0Var.r(jVar.u(), new k(this));
    }

    private String G(int i10, int i11) {
        if (i10 < 0 || i10 >= i11) {
            return null;
        }
        return getApplication().getString(R.string.iptv_port_select_title, new Object[]{Integer.valueOf(i10 + 1)});
    }

    /* access modifiers changed from: private */
    public BackupBean J(k<WorkingModeBean> kVar) {
        WorkingModeBean c10 = kVar != null ? kVar.c() : null;
        if (!(c10 == null || c10.getBackupList() == null)) {
            for (BackupBean next : c10.getBackupList()) {
                if (next.getMode() == this.f60585c.F0() && this.f60585c.B6() && next.getType() != null) {
                    if (!BackupBean.BackupType.DSL_LTE.equals(next.getType()) || M(next)) {
                        return next;
                    }
                }
            }
        }
        return null;
    }

    private boolean M(BackupBean backupBean) {
        if (backupBean.getBackupComponentList() == null) {
            return false;
        }
        for (NegotiationComponentBean componentId : backupBean.getBackupComponentList()) {
            if (componentId.getComponentId().equals(EnumComponent.DSL_LTE_BACKUP)) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q() throws Exception {
        this.f72091j.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R(Throwable th2) throws Exception {
        this.f72091j.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean S(GenericNetwork genericNetwork) {
        return Boolean.valueOf(!this.f60585c.G());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T(k kVar) {
        r();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U(FixedWanPortBean fixedWanPortBean) {
        if (x().contains(EnumComponent.FIXED_WAN_PORT)) {
            q(fixedWanPortBean);
            this.f72092k.n(new ArrayList(this.f72093l.values()));
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 X(int i10, Throwable th2) throws Exception {
        return a.f(th2) ? z.error(th2) : z.just(Boolean.TRUE).delay((long) i10, TimeUnit.SECONDS);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y(b bVar) throws Exception {
        i0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z(DslBackupBean dslBackupBean) throws Exception {
        this.f72089h.n(dslBackupBean);
        this.f72090i.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a0(Throwable th2) throws Exception {
        this.f72090i.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b0(BackupBean backupBean) throws Exception {
        this.f72088g.n(Boolean.TRUE);
        j0(backupBean, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c0(BackupBean backupBean, Throwable th2) throws Exception {
        if (!TMPException.isCancelException(th2)) {
            this.f72088g.n(Boolean.FALSE);
            j0(backupBean, false);
        }
    }

    private void d0() {
        i0();
        this.f60585c.G();
        z<DslBackupBean> subscribeOn = this.f72086e.o().retryWhen(new o(5)).repeatWhen(new p(5)).subscribeOn(io.reactivex.schedulers.b.d());
        f0<DslBackupBean> f0Var = this.f72089h;
        Objects.requireNonNull(f0Var);
        this.f72095n = subscribeOn.subscribe((g<? super DslBackupBean>) new q(f0Var));
    }

    private void j0(BackupBean backupBean, boolean z10) {
        if ("lte".equals(backupBean.getType()) || BackupBean.BackupType.MOBILE_5G.equals(backupBean.getType())) {
            p.t().S1(backupBean.getType(), backupBean.isEnable(), z10);
        }
    }

    private void q(FixedWanPortBean fixedWanPortBean) {
        Map<BackupSettingItemBean.SettingFeature, BackupSettingItemBean> map = this.f72093l;
        BackupSettingItemBean.SettingFeature settingFeature = BackupSettingItemBean.SettingFeature.FIXED_WAN_PORT;
        map.put(settingFeature, new BackupSettingItemBean(BackupSettingItemBean.SettingCategory.WAN_PORT, settingFeature, y(fixedWanPortBean)));
    }

    private void r() {
        Set<EnumComponent> x10 = x();
        this.f72093l.clear();
        EnumComponent enumComponent = EnumComponent.FIXED_WAN_PORT;
        this.f72094m = x10.contains(enumComponent);
        if (x10.contains(EnumComponent.OFFLINE_DETECTION)) {
            Map<BackupSettingItemBean.SettingFeature, BackupSettingItemBean> map = this.f72093l;
            BackupSettingItemBean.SettingFeature settingFeature = BackupSettingItemBean.SettingFeature.OFFLINE_DETECTION;
            map.put(settingFeature, new BackupSettingItemBean(BackupSettingItemBean.SettingCategory.BACKUP, settingFeature));
        }
        if (x10.contains(EnumComponent.MOBILE_CPE)) {
            Map<BackupSettingItemBean.SettingFeature, BackupSettingItemBean> map2 = this.f72093l;
            BackupSettingItemBean.SettingFeature settingFeature2 = BackupSettingItemBean.SettingFeature.INTERNET;
            map2.put(settingFeature2, new BackupSettingItemBean(BackupSettingItemBean.SettingCategory.CONTROL, settingFeature2));
        }
        if (x10.contains(EnumComponent.CELLULAR_DATA)) {
            Map<BackupSettingItemBean.SettingFeature, BackupSettingItemBean> map3 = this.f72093l;
            BackupSettingItemBean.SettingFeature settingFeature3 = BackupSettingItemBean.SettingFeature.DATA_SETTING;
            map3.put(settingFeature3, new BackupSettingItemBean(BackupSettingItemBean.SettingCategory.CONTROL, settingFeature3));
        }
        if (x10.contains(EnumComponent.SMS)) {
            Map<BackupSettingItemBean.SettingFeature, BackupSettingItemBean> map4 = this.f72093l;
            BackupSettingItemBean.SettingFeature settingFeature4 = BackupSettingItemBean.SettingFeature.SMS;
            map4.put(settingFeature4, new BackupSettingItemBean(BackupSettingItemBean.SettingCategory.CONTROL, settingFeature4));
        }
        if (x10.contains(EnumComponent.PIN)) {
            Map<BackupSettingItemBean.SettingFeature, BackupSettingItemBean> map5 = this.f72093l;
            BackupSettingItemBean.SettingFeature settingFeature5 = BackupSettingItemBean.SettingFeature.PIN_MANAGEMENT;
            map5.put(settingFeature5, new BackupSettingItemBean(BackupSettingItemBean.SettingCategory.CONTROL, settingFeature5));
        }
        if (x10.contains(EnumComponent.EXT_ANTENNA)) {
            Map<BackupSettingItemBean.SettingFeature, BackupSettingItemBean> map6 = this.f72093l;
            BackupSettingItemBean.SettingFeature settingFeature6 = BackupSettingItemBean.SettingFeature.EXTERNAL_ANTENNAS;
            map6.put(settingFeature6, new BackupSettingItemBean(BackupSettingItemBean.SettingCategory.CONTROL, settingFeature6));
        }
        if (x10.contains(enumComponent)) {
            q(this.f72087f.i().f());
            this.f72092k.r(this.f72087f.i(), this.f72096o);
        }
        this.f72092k.n(new ArrayList(this.f72093l.values()));
    }

    private Set<EnumComponent> x() {
        BackupBean s10 = s();
        return s10 == null ? new HashSet(0) : s10.getBackupComponentSet();
    }

    private String y(FixedWanPortBean fixedWanPortBean) {
        String str;
        if (fixedWanPortBean != null) {
            str = G(fixedWanPortBean.getFixedWanPortValue(), fixedWanPortBean.getPortList() == null ? 2 : fixedWanPortBean.getPortList().size());
        } else {
            str = null;
        }
        return str == null ? getApplication().getString(R.string.fixed_wan_port_set_tips) : str;
    }

    public LiveData<FixedWanPortBean> A() {
        return this.f72087f.i();
    }

    public LiveData<Boolean> B() {
        return this.f72091j;
    }

    public boolean C() {
        return this.f72094m;
    }

    public String D() {
        FixedWanPortBean f10 = A().f();
        if (f10 == null || f10.getLinkedPortValue() < 0) {
            return null;
        }
        return G(f10.getLinkedPortValue(), f10.getPortList() == null ? 2 : f10.getPortList().size());
    }

    public LiveData<Boolean> E() {
        return r0.b(this.f60585c.w(), new c(this));
    }

    public EnumOperationMode F() {
        return this.f60585c.F0();
    }

    public LiveData<Boolean> H() {
        return this.f72088g;
    }

    public void I() {
        this.f72086e.t().subscribe();
    }

    public boolean K() {
        boolean z10 = false;
        if (!this.f72086e.z()) {
            return false;
        }
        if (this.f60585c.d5()) {
            z10 = ((com.tplink.tpm5.component.more.internetbackup.repository.k) t.a(this.f60585c, com.tplink.tpm5.component.more.internetbackup.repository.k.class)).v();
        }
        return (z10 || !this.f60585c.M4()) ? z10 : ((com.tplink.tpm5.component.more.hybridmesh.repository.g) t.a(this.f60585c, com.tplink.tpm5.component.more.hybridmesh.repository.g.class)).b0();
    }

    public boolean L() {
        return this.f60585c.l3();
    }

    public boolean N() {
        c cVar = this.f60585c;
        if (cVar == null || cVar.j() == null) {
            return false;
        }
        return this.f60585c.b5();
    }

    public boolean O() {
        return this.f60585c.o0();
    }

    public boolean P() {
        return this.f60585c.P();
    }

    public void e0() {
        BackupBean s10 = s();
        if (s10 != null && s10.getBackupComponentSet().contains(EnumComponent.FIXED_WAN_PORT)) {
            this.f72087f.h().J0();
        }
    }

    public void f0(DslBackupBean dslBackupBean) {
        this.f72086e.L(dslBackupBean).R(new r(this)).L(new d(this)).L0(new e(this, dslBackupBean), new f(this));
    }

    public void g0(BackupBean backupBean) {
        this.f72086e.M(backupBean).L0(new l(this, backupBean), new m(this, backupBean));
    }

    public void h0() {
        d0();
    }

    public void i0() {
        b bVar = this.f72095n;
        if (bVar != null) {
            bVar.dispose();
            this.f72095n = null;
        }
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        i0();
    }

    public BackupBean s() {
        return J(this.f72086e.u().f());
    }

    public LiveData<BackupBean> t() {
        return r0.b(this.f72086e.u(), new n(this));
    }

    public LiveData<List<BackupSettingItemBean>> u() {
        return this.f72092k;
    }

    public LiveData<DslBackupBean> v() {
        return this.f72089h;
    }

    public LiveData<Boolean> w() {
        return this.f72090i;
    }

    public void z() {
        this.f72087f.h().L0(new g(this), new h(this));
    }
}
