package com.tplink.tpm5.component.more.workingmode.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumComponent;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.NegotiationComponentBean;
import com.tplink.libtpnetwork.mesh.repository.s1;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.bridgeport.repository.c;
import com.tplink.tpm5.component.more.cpe.repository.q;
import com.tplink.tpm5.component.more.datasetting.repository.b;
import com.tplink.tpm5.component.more.wan.repository.s;
import com.tplink.tpm5.component.more.workingmode.bean.WorkingModeItem;
import com.tplink.tpm5.component.more.workingmode.repository.bo.BackupBean;
import com.tplink.tpm5.component.more.workingmode.repository.bo.WorkingModeBean;
import com.tplink.tpm5.component.more.workingmode.repository.bo.result.WorkingModeResult;
import com.tplink.tpm5.component.more.workingmode.repository.j;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

public class e0 extends h {

    /* renamed from: e  reason: collision with root package name */
    private final j f72058e = ((j) t.a(this.f60585c, j.class));

    /* renamed from: f  reason: collision with root package name */
    private final s1 f72059f = ((s1) t.a(this.f60585c, s1.class));

    /* renamed from: g  reason: collision with root package name */
    private final s f72060g = ((s) t.a(this.f60585c, s.class));

    /* renamed from: h  reason: collision with root package name */
    private final q f72061h = ((q) t.a(this.f60585c, q.class));

    /* renamed from: i  reason: collision with root package name */
    private final b f72062i = ((b) t.a(this.f60585c, b.class));

    /* renamed from: j  reason: collision with root package name */
    private final c f72063j = ((c) t.a(this.f60585c, c.class));

    /* renamed from: k  reason: collision with root package name */
    private final Map<EnumOperationMode, String> f72064k;

    /* renamed from: l  reason: collision with root package name */
    private final Map<EnumOperationMode, CharSequence> f72065l;

    /* renamed from: m  reason: collision with root package name */
    private final f0<WorkingModeResult> f72066m = new f0<>();

    /* renamed from: n  reason: collision with root package name */
    private LiveData<k<List<WorkingModeItem>>> f72067n = null;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f72068a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.tplink.apps.extensions.resource.ResourceStatus[] r0 = com.tplink.apps.extensions.resource.ResourceStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f72068a = r0
                com.tplink.apps.extensions.resource.ResourceStatus r1 = com.tplink.apps.extensions.resource.ResourceStatus.LOADING     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f72068a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.extensions.resource.ResourceStatus r1 = com.tplink.apps.extensions.resource.ResourceStatus.ERROR     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f72068a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.extensions.resource.ResourceStatus r1 = com.tplink.apps.extensions.resource.ResourceStatus.SUCCESS     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.workingmode.viewmodel.e0.a.<clinit>():void");
        }
    }

    public e0(@NotNull @NonNull Application application, m0 m0Var, com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(application, m0Var, cVar);
        Class<EnumOperationMode> cls = EnumOperationMode.class;
        this.f72064k = new EnumMap(cls);
        this.f72065l = new EnumMap(cls);
        l();
    }

    /* access modifiers changed from: private */
    public k<List<WorkingModeItem>> g(k<WorkingModeBean> kVar) {
        boolean i10;
        List<WorkingModeItem> h10 = h(kVar != null ? kVar.c() : null);
        if (kVar == null) {
            i10 = false;
        } else {
            int i11 = a.f72068a[kVar.e().ordinal()];
            if (i11 != 1) {
                return i11 != 2 ? k.m(h10) : k.a(h10, kVar.d());
            }
            i10 = kVar.i();
        }
        return k.l(h10, i10);
    }

    /* JADX WARNING: Removed duplicated region for block: B:41:0x0138  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x013e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.util.List<com.tplink.tpm5.component.more.workingmode.bean.WorkingModeItem> h(com.tplink.tpm5.component.more.workingmode.repository.bo.WorkingModeBean r12) {
        /*
            r11 = this;
            if (r12 != 0) goto L_0x0018
            com.tplink.tpm5.component.more.workingmode.repository.bo.WorkingModeBean r12 = new com.tplink.tpm5.component.more.workingmode.repository.bo.WorkingModeBean
            r12.<init>()
            com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r0 = com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode.MODE_ROUTER
            r12.setMode(r0)
            java.util.ArrayList r1 = new java.util.ArrayList
            java.util.List r0 = java.util.Collections.singletonList(r0)
            r1.<init>(r0)
            r12.setModeList(r1)
        L_0x0018:
            com.tplink.tpm5.component.more.workingmode.repository.j r0 = r11.f72058e
            com.tplink.apps.network.tmp.v r0 = r0.getNetworkContext()
            com.tplink.libtpnetwork.mesh.context.c r0 = (com.tplink.libtpnetwork.mesh.context.c) r0
            com.tplink.apps.network.manager.model.GenericDevice r0 = r0.j()
            if (r0 == 0) goto L_0x002b
            java.lang.String r0 = r0.getDeviceModel()
            goto L_0x002c
        L_0x002b:
            r0 = 0
        L_0x002c:
            com.tplink.libtpnetwork.mesh.context.c r1 = r11.f60585c
            boolean r1 = r1.B6()
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            if (r1 == 0) goto L_0x0059
            java.util.List r3 = r12.getBackupList()
            java.util.Iterator r3 = r3.iterator()
        L_0x0041:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0059
            java.lang.Object r4 = r3.next()
            com.tplink.tpm5.component.more.workingmode.repository.bo.BackupBean r4 = (com.tplink.tpm5.component.more.workingmode.repository.bo.BackupBean) r4
            com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r5 = r4.getMode()
            java.lang.String r5 = r5.getName()
            r2.put(r5, r4)
            goto L_0x0041
        L_0x0059:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r4 = r12.getMode()
            com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r5 = r12.getRecommendMode()
            java.util.List r6 = r12.getModeList()
            java.util.Iterator r6 = r6.iterator()
        L_0x006e:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x0143
            java.lang.Object r7 = r6.next()
            com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r7 = (com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode) r7
            java.util.Map<com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode, java.lang.String> r8 = r11.f72064k
            java.lang.Object r8 = r8.get(r7)
            if (r8 != 0) goto L_0x0083
            goto L_0x006e
        L_0x0083:
            com.tplink.tpm5.component.more.workingmode.bean.WorkingModeItem r8 = new com.tplink.tpm5.component.more.workingmode.bean.WorkingModeItem
            r8.<init>()
            java.lang.String r9 = r7.getName()
            r8.p(r9)
            boolean r9 = r11.m()
            if (r9 == 0) goto L_0x00e5
            com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r9 = com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode.MODE_MOBILE_BRIDGE
            boolean r9 = r9.equals(r7)
            if (r9 == 0) goto L_0x00e5
            java.util.List r9 = r12.getModeList()
            com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r10 = com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode.MODE_MOBILE_5G
            boolean r9 = r9.contains(r10)
            if (r9 == 0) goto L_0x00c3
            android.app.Application r9 = r11.getApplication()
            r10 = 2131961297(0x7f1325d1, float:1.9559287E38)
            java.lang.String r9 = r9.getString(r10)
            r8.u(r9)
            android.app.Application r9 = r11.getApplication()
            r10 = 2131961298(0x7f1325d2, float:1.9559289E38)
        L_0x00be:
            java.lang.String r9 = r9.getString(r10)
            goto L_0x00f8
        L_0x00c3:
            java.util.List r9 = r12.getModeList()
            com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r10 = com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode.MODE_LTE
            boolean r9 = r9.contains(r10)
            if (r9 == 0) goto L_0x00e5
            android.app.Application r9 = r11.getApplication()
            r10 = 2131961293(0x7f1325cd, float:1.9559279E38)
            java.lang.String r9 = r9.getString(r10)
            r8.u(r9)
            android.app.Application r9 = r11.getApplication()
            r10 = 2131961294(0x7f1325ce, float:1.955928E38)
            goto L_0x00be
        L_0x00e5:
            java.util.Map<com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode, java.lang.String> r9 = r11.f72064k
            java.lang.Object r9 = r9.get(r7)
            java.lang.String r9 = (java.lang.String) r9
            r8.u(r9)
            java.util.Map<com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode, java.lang.CharSequence> r9 = r11.f72065l
            java.lang.Object r9 = r9.get(r7)
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
        L_0x00f8:
            r8.t(r9)
            boolean r9 = r4.equals(r7)
            r8.v(r9)
            int r9 = com.tplink.tpm5.component.network.device.view.x4.h(r0, r7)
            r8.s(r9)
            java.lang.String r7 = r7.getName()
            java.lang.Object r7 = r2.get(r7)
            com.tplink.tpm5.component.more.workingmode.repository.bo.BackupBean r7 = (com.tplink.tpm5.component.more.workingmode.repository.bo.BackupBean) r7
            if (r1 == 0) goto L_0x0132
            if (r7 == 0) goto L_0x0132
            java.lang.String r9 = r7.getType()
            if (r9 == 0) goto L_0x0132
            java.lang.String r9 = "dsl_lte"
            java.lang.String r10 = r7.getType()
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x012f
            boolean r9 = r11.n(r7)
            if (r9 == 0) goto L_0x0132
        L_0x012f:
            r8.n(r7)
        L_0x0132:
            boolean r7 = r11.p(r5, r8)
            if (r7 == 0) goto L_0x013e
            r7 = 0
            r3.add(r7, r8)
            goto L_0x006e
        L_0x013e:
            r3.add(r8)
            goto L_0x006e
        L_0x0143:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.workingmode.viewmodel.e0.h(com.tplink.tpm5.component.more.workingmode.repository.bo.WorkingModeBean):java.util.List");
    }

    private void l() {
        Map<EnumOperationMode, String> map = this.f72064k;
        EnumOperationMode enumOperationMode = EnumOperationMode.MODE_MOBILE_5G;
        map.put(enumOperationMode, getApplication().getString(R.string.working_mode_5g));
        this.f72065l.put(enumOperationMode, getApplication().getString(R.string.working_mode_5g_tip));
        Map<EnumOperationMode, String> map2 = this.f72064k;
        EnumOperationMode enumOperationMode2 = EnumOperationMode.MODE_LTE;
        map2.put(enumOperationMode2, getApplication().getString(R.string.working_mode_lte));
        this.f72065l.put(enumOperationMode2, getApplication().getString(R.string.working_mode_lte_tip));
        Map<EnumOperationMode, String> map3 = this.f72064k;
        EnumOperationMode enumOperationMode3 = EnumOperationMode.MODE_DSL_MODEM;
        map3.put(enumOperationMode3, getApplication().getString(R.string.working_mode_dsl));
        this.f72065l.put(enumOperationMode3, getApplication().getString(R.string.working_mode_dsl_tip));
        Map<EnumOperationMode, String> map4 = this.f72064k;
        EnumOperationMode enumOperationMode4 = EnumOperationMode.MODE_ROUTER;
        map4.put(enumOperationMode4, getApplication().getString(R.string.working_mode_wifi_router));
        this.f72065l.put(enumOperationMode4, getApplication().getString(R.string.working_mode_wifi_router_tip));
        Map<EnumOperationMode, String> map5 = this.f72064k;
        EnumOperationMode enumOperationMode5 = EnumOperationMode.MODE_AP;
        map5.put(enumOperationMode5, getApplication().getString(R.string.working_mode_ap));
        this.f72065l.put(enumOperationMode5, getApplication().getString(R.string.working_mode_ap_wifi_router_tip));
        Map<EnumOperationMode, String> map6 = this.f72064k;
        EnumOperationMode enumOperationMode6 = EnumOperationMode.MODE_MOBILE_BRIDGE;
        map6.put(enumOperationMode6, getApplication().getString(R.string.advanced_bridge_ipv6));
        this.f72065l.put(enumOperationMode6, getApplication().getString(R.string.working_mode_mobile_bridge_tip));
    }

    private boolean n(BackupBean backupBean) {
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

    private boolean p(EnumOperationMode enumOperationMode, WorkingModeItem workingModeItem) {
        return enumOperationMode == null ? EnumOperationMode.MODE_MOBILE_5G.getName().equals(workingModeItem.d()) || EnumOperationMode.MODE_LTE.getName().equals(workingModeItem.d()) || EnumOperationMode.MODE_DSL_MODEM.getName().equals(workingModeItem.d()) : enumOperationMode.getName().equals(workingModeItem.d());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r(io.reactivex.disposables.b bVar) throws Exception {
        this.f72066m.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(String str, EnumOperationMode enumOperationMode, WorkingModeResult workingModeResult) throws Exception {
        this.f72066m.n(workingModeResult);
        if (workingModeResult.getRebootTime() == 0) {
            u(str);
        }
        w(enumOperationMode, EnumOperationMode.fromString(str), true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(EnumOperationMode enumOperationMode, String str, Throwable th2) throws Exception {
        f0<WorkingModeResult> f0Var;
        WorkingModeResult workingModeResult;
        if (!(th2 instanceof TMPException) || ((TMPException) th2).getErrCode() != -3301) {
            f0Var = this.f72066m;
            workingModeResult = new WorkingModeResult(-1);
        } else {
            f0Var = this.f72066m;
            workingModeResult = new WorkingModeResult(0);
        }
        f0Var.n(workingModeResult);
        w(enumOperationMode, EnumOperationMode.fromString(str), false);
    }

    private void u(String str) {
        Object obj;
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f72059f.Y0());
        if (EnumOperationMode.MODE_LTE == EnumOperationMode.fromString(str) || EnumOperationMode.MODE_MOBILE_5G == EnumOperationMode.fromString(str)) {
            arrayList.add(this.f72061h.F());
            obj = this.f72062i.f();
        } else {
            arrayList.addAll(this.f72060g.U());
            obj = ((com.tplink.tpm5.component.more.vlan.repository.k) t.a(this.f60585c, com.tplink.tpm5.component.more.vlan.repository.k.class)).A();
        }
        arrayList.add(obj);
        z.mergeDelayError(arrayList).subscribe();
    }

    private void w(EnumOperationMode enumOperationMode, EnumOperationMode enumOperationMode2, boolean z10) {
        p.t().h3(enumOperationMode, enumOperationMode2, z10);
    }

    public void i() {
        this.f72058e.t().subscribe();
        if (m()) {
            this.f72063j.h().subscribe();
        }
    }

    public LiveData<k<List<WorkingModeItem>>> j() {
        if (this.f72067n == null) {
            this.f72067n = r0.b(this.f72058e.u(), new d0(this));
        }
        return this.f72067n;
    }

    public LiveData<WorkingModeResult> k() {
        return this.f72066m;
    }

    public boolean m() {
        return this.f60585c.J1();
    }

    public boolean o() {
        return this.f60585c.C6() || !q();
    }

    public boolean q() {
        return this.f60585c.P();
    }

    public void v(String str) {
        EnumOperationMode F0 = this.f60585c.F0();
        this.f72058e.P(EnumOperationMode.fromString(str)).doOnSubscribe(new a0(this)).subscribe(new b0(this, str, F0), new c0(this, F0, str));
    }
}
