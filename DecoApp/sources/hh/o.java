package hh;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumComponent;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.NegotiationComponentBean;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.fixedwanport.repository.bo.FixedWanPortBean;
import com.tplink.tpm5.component.more.fixedwanport.repository.bo.WanPortType;
import com.tplink.tpm5.component.more.fixedwanport.repository.d;
import com.tplink.tpm5.component.more.workingmode.repository.bo.BackupBean;
import com.tplink.tpm5.component.more.workingmode.repository.bo.WorkingModeBean;
import com.tplink.tpm5.component.more.workingmode.repository.j;
import com.tplink.tpm5.component.network.device.view.x4;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import io.reactivex.disposables.b;

public class o extends h {

    /* renamed from: e  reason: collision with root package name */
    private final d f66218e = ((d) t.a(this.f60585c, d.class));

    /* renamed from: f  reason: collision with root package name */
    private final j f66219f = ((j) t.a(this.f60585c, j.class));

    /* renamed from: g  reason: collision with root package name */
    private final f0<Boolean> f66220g = new f0<>();

    public o(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    private boolean B(BackupBean backupBean) {
        if (backupBean.getBackupComponentList() == null) {
            return false;
        }
        for (NegotiationComponentBean componentId : backupBean.getBackupComponentList()) {
            if (componentId.getComponentId().equals(EnumComponent.FIXED_WAN_PORT)) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean H(GenericNetwork genericNetwork) {
        return Boolean.valueOf(!this.f60585c.G());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I(b bVar) throws Exception {
        this.f66220g.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J() throws Exception {
        this.f66220g.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K(Throwable th2) throws Exception {
        this.f66220g.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L(b bVar) throws Exception {
        this.f66220g.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M() throws Exception {
        this.f66220g.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N(Throwable th2) throws Exception {
        this.f66220g.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O(b bVar) throws Exception {
        this.f66220g.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P() throws Exception {
        this.f66220g.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q(Throwable th2) throws Exception {
        this.f66220g.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R(b bVar) throws Exception {
        this.f66220g.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S(BackupBean backupBean) throws Exception {
        this.f66220g.n(Boolean.TRUE);
        b0(backupBean, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T(BackupBean backupBean, Throwable th2) throws Exception {
        this.f66220g.n(Boolean.FALSE);
        b0(backupBean, false);
    }

    /* access modifiers changed from: private */
    public void a0() {
        if (this.f60585c.M3()) {
            p.t().q1(this.f60585c.z(), v(), s());
        }
    }

    private void b0(BackupBean backupBean, boolean z10) {
        if ("lte".equals(backupBean.getType()) || BackupBean.BackupType.MOBILE_5G.equals(backupBean.getType())) {
            p.t().S1(backupBean.getType(), backupBean.isEnable(), z10);
        }
    }

    private BackupBean q() {
        k f10 = this.f66219f.u().f();
        WorkingModeBean workingModeBean = f10 != null ? (WorkingModeBean) f10.c() : null;
        if (workingModeBean == null) {
            return null;
        }
        for (BackupBean next : workingModeBean.getBackupList()) {
            if (workingModeBean.getMode() == next.getMode() && (BackupBean.BackupType.MOBILE_5G.equals(next.getType()) || "lte".equals(next.getType()))) {
                return next;
            }
        }
        return null;
    }

    private String s() {
        return this.f60585c.r();
    }

    private boolean v() {
        FixedWanPortBean f10 = this.f66218e.i().f();
        return f10 != null && WanPortType.FIXED.equals(f10.getWanPortType()) && f10.getFixedWanPort() != null && f10.getFixedWanPort().intValue() >= 0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000d, code lost:
        r0 = q();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean A() {
        /*
            r3 = this;
            com.tplink.libtpnetwork.mesh.context.c r0 = r3.f60585c
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            boolean r0 = r0.B6()
            if (r0 != 0) goto L_0x000d
            return r1
        L_0x000d:
            com.tplink.tpm5.component.more.workingmode.repository.bo.BackupBean r0 = r3.q()
            if (r0 != 0) goto L_0x0014
            return r1
        L_0x0014:
            boolean r2 = r3.B(r0)
            if (r2 == 0) goto L_0x0021
            boolean r0 = r0.isEnable()
            if (r0 == 0) goto L_0x0021
            r1 = 1
        L_0x0021:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: hh.o.A():boolean");
    }

    public boolean C() {
        return this.f60585c.L3();
    }

    public boolean D() {
        OnboardingDeviceModel fromModel = OnboardingDeviceModel.fromModel(s());
        if (fromModel == null) {
            return false;
        }
        return fromModel.isHorizontalPorts();
    }

    public boolean E() {
        return this.f60585c.o0();
    }

    public boolean F() {
        return !this.f60585c.G();
    }

    public boolean G() {
        return this.f60585c.P();
    }

    public void U(int i10) {
        this.f66218e.m(i10).R(new l(this)).L0(new m(this), new n(this));
        p.t().g0(s());
    }

    public void V(String str) {
        this.f66218e.n(new FixedWanPortBean(str)).R(new f(this)).L0(new g(this), new h(this));
    }

    public void W(String str, int i10) {
        this.f66218e.n(new FixedWanPortBean(str, i10)).R(new i(this)).L0(new j(this), new k(this));
    }

    public void X(int i10) {
        BackupBean q10 = q();
        if (q10 == null) {
            this.f66220g.n(Boolean.FALSE);
            return;
        }
        BackupBean backupBean = new BackupBean(q10.getMode(), q10.getType(), true);
        backupBean.setFixedWanPort(Integer.valueOf(i10));
        this.f66219f.M(backupBean).l(this.f66218e.h()).R(new c(this)).L0(new d(this, backupBean), new e(this, backupBean));
    }

    public void Y() {
        FixedWanPortBean f10 = u().f();
        X(f10 == null ? -1 : f10.getLinkedPortValue());
    }

    public void Z() {
        p.t().p1(s());
    }

    public String r() {
        BackupBean q10 = q();
        if (q10 == null) {
            return null;
        }
        return q10.getType();
    }

    public void t() {
        this.f66218e.h().M(new b(this)).J0();
    }

    public LiveData<FixedWanPortBean> u() {
        return this.f66218e.i();
    }

    public int w(int i10) {
        return OnboardingDeviceModel.fromModel(s()) == null ? x(i10) : x4.c(s());
    }

    public int x(int i10) {
        return i10 != 3 ? i10 != 4 ? R.drawable.svg_port_up_and_down : R.drawable.svg_port_vertical_four : R.drawable.svg_port_vertical_three;
    }

    public LiveData<Boolean> y() {
        return r0.b(this.f60585c.w(), new a(this));
    }

    public LiveData<Boolean> z() {
        return this.f66220g;
    }
}
