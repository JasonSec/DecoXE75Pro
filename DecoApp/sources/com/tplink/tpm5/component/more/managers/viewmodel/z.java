package com.tplink.tpm5.component.more.managers.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.cloud.define.CloudException;
import com.tplink.libtpnetwork.cloud.basic.device.TCDeviceOwnerInfoBean;
import com.tplink.libtpnetwork.cloud.basic.device.TCDeviceUserInfoBean;
import com.tplink.libtpnetwork.cloud.basic.device.TCMeshDeviceBean;
import com.tplink.libtpnetwork.cloud.basic.repository.TCAccountRepository;
import com.tplink.libtpnetwork.cloud.basic.repository.TCDeviceRepository;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumUserRole;
import com.tplink.libtpnetwork.mesh.repository.s1;
import com.tplink.tpm5.component.analysis.bean.SaveResultType;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.managers.bean.ManagerListItem;
import com.tplink.tpm5.component.more.managers.repository.bo.EnumManagerRole;
import com.tplink.tpm5.component.more.managers.repository.bo.ManagerConfigBean;
import com.tplink.tpm5.component.more.managers.repository.bo.ManagerPermission;
import com.tplink.tpm5.component.more.managers.repository.bo.ManagerPermissionType;
import com.tplink.tpm5.component.more.managers.repository.bo.ManagerPermissionV2Bean;
import com.tplink.tpm5.component.more.managers.repository.bo.ManagerRoleBean;
import com.tplink.tpm5.component.more.managers.repository.l;
import io.reactivex.disposables.b;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mb.d;
import org.jetbrains.annotations.NotNull;

public class z extends h {

    /* renamed from: z  reason: collision with root package name */
    private static final Comparator<ph.a> f63942z = new u();

    /* renamed from: e  reason: collision with root package name */
    private final TCAccountRepository f63943e;

    /* renamed from: f  reason: collision with root package name */
    private final TCDeviceRepository f63944f;

    /* renamed from: g  reason: collision with root package name */
    private final s1 f63945g;

    /* renamed from: h  reason: collision with root package name */
    private final l f63946h;

    /* renamed from: i  reason: collision with root package name */
    private final List<TCDeviceUserInfoBean> f63947i = new ArrayList();

    /* renamed from: j  reason: collision with root package name */
    private final d0<List<ManagerListItem>> f63948j;

    /* renamed from: k  reason: collision with root package name */
    private final f0<Integer> f63949k;

    /* renamed from: l  reason: collision with root package name */
    private final f0<Integer> f63950l;

    /* renamed from: m  reason: collision with root package name */
    private final f0<Integer> f63951m;

    /* renamed from: n  reason: collision with root package name */
    private final f0<ManagerListItem> f63952n;

    /* renamed from: o  reason: collision with root package name */
    private final Map<EnumManagerRole, Boolean> f63953o;

    /* renamed from: p  reason: collision with root package name */
    private final d0<List<ph.a>> f63954p;

    /* renamed from: q  reason: collision with root package name */
    private final f0<Boolean> f63955q;

    /* renamed from: r  reason: collision with root package name */
    private final EnumUserRole f63956r;

    /* renamed from: s  reason: collision with root package name */
    private final String f63957s;

    /* renamed from: t  reason: collision with root package name */
    private TCDeviceOwnerInfoBean f63958t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f63959u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f63960v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f63961w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f63962x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f63963y;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f63964a;

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|12) */
        /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.tpm5.component.more.managers.repository.bo.EnumManagerRole[] r0 = com.tplink.tpm5.component.more.managers.repository.bo.EnumManagerRole.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f63964a = r0
                com.tplink.tpm5.component.more.managers.repository.bo.EnumManagerRole r1 = com.tplink.tpm5.component.more.managers.repository.bo.EnumManagerRole.NETWORK_MANAGER     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f63964a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.more.managers.repository.bo.EnumManagerRole r1 = com.tplink.tpm5.component.more.managers.repository.bo.EnumManagerRole.CLIENT_MANAGER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f63964a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.component.more.managers.repository.bo.EnumManagerRole r1 = com.tplink.tpm5.component.more.managers.repository.bo.EnumManagerRole.IOT_MANAGER     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f63964a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.tpm5.component.more.managers.repository.bo.EnumManagerRole r1 = com.tplink.tpm5.component.more.managers.repository.bo.EnumManagerRole.HOMECARE_MANAGER     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f63964a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.tpm5.component.more.managers.repository.bo.EnumManagerRole r1 = com.tplink.tpm5.component.more.managers.repository.bo.EnumManagerRole.PARENTAL_CONTROLS_MANAGER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.managers.viewmodel.z.a.<clinit>():void");
        }
    }

    public z(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        d0<List<ManagerListItem>> d0Var = new d0<>();
        this.f63948j = d0Var;
        this.f63949k = new f0<>();
        this.f63950l = new f0<>();
        this.f63951m = new f0<>();
        this.f63952n = new f0<>();
        this.f63953o = new HashMap();
        d0<List<ph.a>> d0Var2 = new d0<>();
        this.f63954p = d0Var2;
        this.f63955q = new f0<>();
        this.f63958t = null;
        this.f63959u = false;
        this.f63960v = false;
        this.f63961w = false;
        this.f63962x = false;
        this.f63963y = false;
        d g10 = this.f60585c.g();
        TCAccountRepository tCAccountRepository = (TCAccountRepository) com.tplink.apps.network.cloud.c.a(g10, TCAccountRepository.class);
        this.f63943e = tCAccountRepository;
        TCDeviceRepository tCDeviceRepository = (TCDeviceRepository) com.tplink.apps.network.cloud.c.a(g10, TCDeviceRepository.class);
        this.f63944f = tCDeviceRepository;
        this.f63945g = (s1) t.a(this.f60585c, s1.class);
        l lVar = (l) t.a(this.f60585c, l.class);
        this.f63946h = lVar;
        GenericNetwork u10 = this.f60585c.u();
        this.f63956r = u10.V() ? EnumUserRole.ROLE_OWNER : EnumUserRole.ROLE_USER;
        String u11 = u10.u() == null ? "" : u10.u();
        this.f63957s = u11;
        d0Var.r(tCDeviceRepository.v4(u11), new f(this));
        d0Var.r(tCDeviceRepository.w4(u11), new g(this));
        d0Var.r(tCAccountRepository.L(), new h(this));
        if (!this.f60585c.d6()) {
            d0Var2.q(Z());
            d0Var2.r(lVar.s(), new i(this));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A0(b bVar) throws Exception {
        this.f63955q.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B0() throws Exception {
        this.f63955q.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C0(Throwable th2) throws Exception {
        this.f63955q.n(Boolean.FALSE);
    }

    @NonNull
    private ManagerConfigBean D(String str) {
        ManagerPermissionV2Bean managerPermissionV2Bean;
        ManagerConfigBean managerConfigBean = new ManagerConfigBean();
        managerConfigBean.setDeviceSettings(ManagerPermissionType.EDIT);
        managerConfigBean.setHomeshieldFeatures(ManagerPermissionType.HIDE);
        if (!(S() == null || S().f() == null || (managerPermissionV2Bean = (ManagerPermissionV2Bean) S().f().c()) == null || managerPermissionV2Bean.getDefaultConfig() == null)) {
            managerConfigBean = managerPermissionV2Bean.getDefaultConfig().clone();
        }
        managerConfigBean.setUsername(ma.d.d(str));
        return managerConfigBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D0(TCDeviceOwnerInfoBean tCDeviceOwnerInfoBean) {
        this.f63958t = tCDeviceOwnerInfoBean;
        if (this.f63956r == EnumUserRole.ROLE_USER) {
            this.f63948j.q(E(tCDeviceOwnerInfoBean));
        }
    }

    @NonNull
    private List<ManagerListItem> E(TCDeviceOwnerInfoBean tCDeviceOwnerInfoBean) {
        ArrayList arrayList = new ArrayList();
        if (tCDeviceOwnerInfoBean != null && !xd.b.i(tCDeviceOwnerInfoBean.getCloudUserName())) {
            ManagerListItem managerListItem = new ManagerListItem();
            managerListItem.setName((tCDeviceOwnerInfoBean.getNickname() == null || tCDeviceOwnerInfoBean.getNickname().isEmpty()) ? xd.b.f(tCDeviceOwnerInfoBean.getCloudUserName()) : tCDeviceOwnerInfoBean.getNickname());
            managerListItem.setDetail(tCDeviceOwnerInfoBean.getCloudUserName());
            managerListItem.setOwner(true);
            managerListItem.setAvatarUrl(tCDeviceOwnerInfoBean.getAvatarUrl());
            arrayList.add(managerListItem);
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E0(List list) {
        if (list != null) {
            this.f63947i.clear();
            this.f63947i.addAll(list);
        }
        if (this.f63956r == EnumUserRole.ROLE_OWNER) {
            List<ManagerListItem> F = F(list);
            this.f63948j.q(F);
            if (!d0()) {
                N0(F.size());
            }
        }
    }

    @NonNull
    private List<ManagerListItem> F(List<TCDeviceUserInfoBean> list) {
        ArrayList arrayList = new ArrayList();
        if (list == null) {
            return arrayList;
        }
        for (TCDeviceUserInfoBean next : list) {
            if (EnumUserRole.ROLE_USER == next.getRole()) {
                ManagerListItem managerListItem = new ManagerListItem();
                managerListItem.setName((next.getNickname() == null || next.getNickname().isEmpty()) ? xd.b.f(next.getCloudUserName()) : next.getNickname());
                managerListItem.setDetail(next.getCloudUserName());
                managerListItem.setAvatarUrl(next.getAvatarUrl());
                managerListItem.setOwner(false);
                arrayList.add(managerListItem);
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F0(k kVar) {
        this.f63954p.n(a0(kVar));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int G0(ph.a aVar, ph.a aVar2) {
        EnumManagerRole a10 = aVar.a();
        EnumManagerRole a11 = aVar2.a();
        if (a10 == null && a11 == null) {
            return 0;
        }
        if (a10 == null) {
            return -1;
        }
        if (a11 == null) {
            return 1;
        }
        return a10.getValue() - a11.getValue();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H0(TCAccountBean tCAccountBean, String str) throws Exception {
        ManagerListItem managerListItem = new ManagerListItem();
        managerListItem.setOwner(this.f63956r == EnumUserRole.ROLE_OWNER);
        managerListItem.setName(tCAccountBean.getDisplayUserName());
        managerListItem.setDetail(TextUtils.isEmpty(tCAccountBean.getEmail()) ? tCAccountBean.getCloudUserName() : tCAccountBean.getEmail());
        if (xd.b.i(str)) {
            str = null;
        }
        managerListItem.setAvatarUrl(str);
        this.f63952n.n(managerListItem);
    }

    private void K0(String str) {
        this.f63946h.J(Collections.singletonList(ma.d.d(str)));
    }

    /* access modifiers changed from: private */
    public void L0(ManagerPermission managerPermission) {
        if (managerPermission == null) {
            this.f63959u = false;
            this.f63962x = false;
            this.f63960v = false;
            this.f63961w = false;
            this.f63963y = false;
            return;
        }
        for (ManagerRoleBean next : managerPermission.getManagerRoleList()) {
            int i10 = a.f63964a[next.getRole().ordinal()];
            if (i10 == 1) {
                this.f63959u = next.isEnable();
            } else if (i10 == 2) {
                this.f63962x = next.isEnable();
            } else if (i10 == 3) {
                this.f63960v = next.isEnable();
            } else if (i10 == 4) {
                this.f63961w = next.isEnable();
            } else if (i10 == 5) {
                this.f63963y = next.isEnable();
            }
        }
    }

    @NonNull
    private ManagerConfigBean M(ManagerPermissionV2Bean managerPermissionV2Bean, String str) {
        ManagerConfigBean defaultConfig;
        if (managerPermissionV2Bean == null) {
            defaultConfig = null;
        } else {
            List<ManagerConfigBean> managerConfigList = managerPermissionV2Bean.getManagerConfigList();
            if (managerConfigList != null && !managerConfigList.isEmpty()) {
                for (ManagerConfigBean next : managerConfigList) {
                    if (ma.d.d(str).equals(next.getUsername())) {
                        return X(next, str);
                    }
                }
            }
            defaultConfig = managerPermissionV2Bean.getDefaultConfig();
        }
        return X(defaultConfig, str);
    }

    /* access modifiers changed from: private */
    public void M0(TCAccountBean tCAccountBean) {
        if (tCAccountBean != null) {
            TCAccountRepository tCAccountRepository = this.f63943e;
            tCAccountRepository.V0(tCAccountBean, new File(getApplication().getCacheDir().getAbsolutePath() + "/image_cache/")).doOnNext(new v(this, tCAccountBean)).subscribe();
        }
    }

    @NonNull
    private List<String> T() {
        List<String> i10 = this.f60585c.u().i();
        ArrayList arrayList = new ArrayList();
        for (TCMeshDeviceBean deviceId : this.f63944f.x4()) {
            arrayList.add(deviceId.getDeviceId());
        }
        i10.retainAll(arrayList);
        return i10;
    }

    @NonNull
    private List<String> U() {
        List<String> i10 = this.f60585c.u().i();
        ArrayList arrayList = new ArrayList();
        for (TCMeshDeviceBean deviceId : this.f63944f.x4()) {
            arrayList.add(deviceId.getDeviceId());
        }
        if (i10.contains(this.f63957s)) {
            arrayList.retainAll(i10);
        }
        return arrayList;
    }

    @NonNull
    private ManagerConfigBean X(ManagerConfigBean managerConfigBean, String str) {
        ManagerConfigBean managerConfigBean2 = new ManagerConfigBean();
        managerConfigBean2.setDeviceSettings(ManagerPermissionType.EDIT);
        managerConfigBean2.setHomeshieldFeatures(ManagerPermissionType.HIDE);
        if (managerConfigBean != null) {
            if (managerConfigBean.getDeviceSettings() != null) {
                managerConfigBean2.setDeviceSettings(managerConfigBean.getDeviceSettings());
            }
            if (managerConfigBean.getHomeshieldFeatures() != null) {
                managerConfigBean2.setHomeshieldFeatures(managerConfigBean.getHomeshieldFeatures());
            }
        }
        managerConfigBean2.setUsername(ma.d.d(str));
        return managerConfigBean2;
    }

    @NonNull
    private List<ph.a> Z() {
        ArrayList<ph.a> arrayList = new ArrayList<>();
        arrayList.add(new ph.a(EnumManagerRole.NETWORK_MANAGER, false));
        arrayList.add(new ph.a(EnumManagerRole.CLIENT_MANAGER, false));
        Collections.sort(arrayList, f63942z);
        this.f63953o.clear();
        for (ph.a aVar : arrayList) {
            this.f63953o.put(aVar.a(), Boolean.valueOf(aVar.b()));
        }
        return arrayList;
    }

    @NonNull
    private List<ph.a> a0(k<ManagerPermission> kVar) {
        ArrayList<ph.a> arrayList = new ArrayList<>();
        if (!(kVar == null || kVar.c() == null)) {
            for (ManagerRoleBean next : kVar.c().getManagerRoleList()) {
                arrayList.add(new ph.a(next.getRole(), next.isEnable()));
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new ph.a(EnumManagerRole.NETWORK_MANAGER, false));
            arrayList.add(new ph.a(EnumManagerRole.CLIENT_MANAGER, false));
        }
        Collections.sort(arrayList, f63942z);
        this.f63953o.clear();
        for (ph.a aVar : arrayList) {
            this.f63953o.put(aVar.a(), Boolean.valueOf(aVar.b()));
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l0(Throwable th2) throws Exception {
        if (th2 instanceof CloudException) {
            this.f63950l.n(Integer.valueOf(((CloudException) th2).getErrCode()));
        } else {
            this.f63950l.n(-1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m0(b bVar) throws Exception {
        this.f63950l.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n0() throws Exception {
        if (this.f63943e.d1()) {
            this.f63950l.n(0);
            if (this.f60585c.d6() && this.f63943e.i1().getAccountId() != null) {
                K0(this.f63943e.i1().getAccountId());
                return;
            }
            return;
        }
        this.f63950l.n(-20651);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o0(b bVar) throws Exception {
        this.f63951m.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p0() throws Exception {
        this.f63944f.I(this.f63957s).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q0(String str) throws Exception {
        p.t().L1(true);
        this.f63951m.n(0);
        if (this.f60585c.d6()) {
            this.f63946h.I(D(str));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r0(Throwable th2) throws Exception {
        p.t().L1(false);
        if (th2 instanceof CloudException) {
            this.f63951m.n(Integer.valueOf(((CloudException) th2).getErrCode()));
        } else {
            this.f63951m.n(-1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s0(b bVar) throws Exception {
        this.f63949k.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t0() throws Exception {
        this.f63944f.I(this.f63957s).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u0(String str) throws Exception {
        p.t().v2(true);
        this.f63949k.n(0);
        if (this.f60585c.d6()) {
            K0(str);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v0(Throwable th2) throws Exception {
        p.t().v2(false);
        d0<List<ManagerListItem>> d0Var = this.f63948j;
        d0Var.n(d0Var.f());
        if (th2 instanceof CloudException) {
            this.f63949k.n(Integer.valueOf(((CloudException) th2).getErrCode()));
        } else {
            this.f63949k.n(-1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ManagerConfigBean w0(String str, k kVar) {
        return M((ManagerPermissionV2Bean) kVar.c(), str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x0(b bVar) throws Exception {
        this.f63955q.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y0(List list) throws Exception {
        p.t().W2(list, true);
        this.f63955q.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z0(List list, Throwable th2) throws Exception {
        p.t().W2(list, false);
        this.f63955q.n(Boolean.FALSE);
    }

    public void B() {
        this.f63945g.O(T()).N0(io.reactivex.schedulers.b.d()).R(new b(this)).L0(new c(this), new d(this));
    }

    public void C(String str) {
        this.f63944f.b0(U(), str).N0(io.reactivex.schedulers.b.d()).R(new n(this)).M(new o(this)).L0(new p(this, str), new q(this));
    }

    public void G(String str) {
        this.f63944f.o0(T(), str).N0(io.reactivex.schedulers.b.d()).R(new a(this)).M(new l(this)).L0(new r(this, str), new s(this));
    }

    public void H() {
        if (this.f63958t == null) {
            this.f63944f.X1(this.f63957s).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
        }
    }

    public LiveData<Integer> I() {
        return this.f63950l;
    }

    public void I0(@NonNull List<ph.a> list) {
        ArrayList arrayList = new ArrayList();
        for (ph.a next : list) {
            arrayList.add(new ManagerRoleBean(next.a(), next.b()));
        }
        this.f63946h.H(arrayList).R(new j(this)).L0(new k(this, arrayList), new m(this, arrayList));
    }

    public LiveData<Integer> J() {
        return this.f63951m;
    }

    public void J0(ManagerConfigBean managerConfigBean) {
        this.f63946h.I(managerConfigBean).R(new w(this)).L0(new x(this), new y(this));
    }

    public LiveData<Integer> K() {
        return this.f63949k;
    }

    public void L() {
        if (this.f63947i.isEmpty() && EnumUserRole.ROLE_OWNER == this.f63956r) {
            this.f63944f.I(this.f63957s).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
        }
    }

    public LiveData<ManagerConfigBean> N(String str) {
        return r0.b(this.f63946h.u(), new e(this, str));
    }

    public void N0(int i10) {
        if (this.f63946h.r() != null && this.f63946h.r().getManagerRoleList() != null) {
            p.t().X2(this.f60585c, i10, this.f63946h.r().getManagerRoleList(), SaveResultType.SUCCESS);
        }
    }

    public LiveData<List<ph.a>> O() {
        return this.f63954p;
    }

    public void P() {
        (this.f60585c.d6() ? this.f63946h.v() : this.f63946h.t().doOnNext(new t(this))).subscribe();
    }

    public LiveData<k<ManagerPermission>> Q() {
        return this.f63946h.s();
    }

    public LiveData<Boolean> R() {
        return this.f63955q;
    }

    public LiveData<k<ManagerPermissionV2Bean>> S() {
        return this.f63946h.u();
    }

    public LiveData<ManagerListItem> V() {
        return this.f63952n;
    }

    public LiveData<List<ManagerListItem>> W() {
        return this.f63948j;
    }

    public boolean Y(@NonNull List<ph.a> list) {
        for (ph.a next : list) {
            Boolean bool = this.f63953o.get(next.a());
            if (bool != null && bool.booleanValue() != next.b()) {
                return true;
            }
        }
        return false;
    }

    public boolean b0() {
        return this.f63946h.r() == null;
    }

    public boolean c0() {
        return this.f60585c.P() && d0();
    }

    public boolean d0() {
        return this.f60585c.d6();
    }

    public boolean e0() {
        return !this.f60585c.Q0() && !this.f60585c.E7();
    }

    public boolean f0() {
        return this.f63962x;
    }

    public boolean g0() {
        return this.f63961w;
    }

    public boolean h0() {
        return this.f63960v;
    }

    public boolean i0() {
        return this.f60585c.b6();
    }

    public boolean j0() {
        return this.f63959u;
    }

    public boolean k0() {
        return this.f63963y;
    }
}
