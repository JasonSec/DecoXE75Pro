package com.tplink.tpm5.component.dashboard.viewmodel;

import android.app.Application;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.g;
import com.bumptech.glide.request.target.p;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.feature.subscription.view.BillingPage;
import com.tplink.apps.network.cloud.basic.repo.account.TcMFAIntegratedRepository;
import com.tplink.apps.network.cloud.basic.repo.app.TcAppUpdateIntegratedRepository;
import com.tplink.apps.network.cloud.c;
import com.tplink.apps.network.cloud.nbu.model.backup.ConfigBackupBean;
import com.tplink.apps.network.cloud.nbu.repo.afc.NbuAfcIntegratedRepository;
import com.tplink.apps.network.cloud.nbu.repo.afc.b;
import com.tplink.apps.network.cloud.nbu.repo.subscription.NbuBillingIntegratedRepository;
import com.tplink.apps.network.cloud.nbu.repo.subscription.n;
import com.tplink.apps.network.manager.context.NetworkManageMode;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.cloud.bean.update.result.AppVersionResult;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.cloud.define.CloudException;
import com.tplink.libtpnetwork.cloud.basic.repository.TCAccountRepository;
import com.tplink.libtpnetwork.cloud.basic.repository.TCDeviceRepository;
import com.tplink.libtpnetwork.cloud.nbu.repository.NbuConfigurationBackupRepository;
import com.tplink.libtpnetwork.cloud.nbu.repository.NbuHomeCareCloudRepository;
import com.tplink.libtpnetwork.cloud.nbu.repository.NbuProviderRepository;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.ProviderExtraBean;
import com.tplink.libtpnetwork.utils.j;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.nbu.bean.billing.BillingResult;
import com.tplink.nbu.bean.billing.ProductGroupInfoBean;
import com.tplink.nbu.bean.billing.ServiceBean;
import com.tplink.nbu.bean.billing.ServiceInfoResult;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.ConnectResultType;
import com.tplink.tpm5.component.analysis.bean.ConnectionType;
import com.tplink.tpm5.component.analysis.bean.DeviceInfoBean;
import com.tplink.tpm5.component.analysis.bean.DeviceOfflineAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.NetworkReconnectAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.ReconnectType;
import com.tplink.tpm5.component.antivirus.norton.repository.NbuNortonCloudRepository;
import com.tplink.tpm5.component.dashboard.bean.AppLinkPage;
import com.tplink.tpm5.component.dashboard.bean.IACLinkPage;
import com.tplink.tpm5.component.dashboard.view.DashboardFragment;
import com.tplink.tpm5.component.dashboard.view.ForcedOfflineFragment;
import com.tplink.tpm5.component.dashboard.view.NetworkNoneFragment;
import com.tplink.tpm5.component.more.vpn.repository.MeshVPNClientRepository;
import com.tplink.tpm5.component.network.scaffold.view.NetworkScaffoldFragment;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpresourceupdate.TPResourceUpdate;
import gk.e8;
import io.reactivex.e0;
import io.reactivex.z;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import yf.d;
import yf.e;

public class d1 extends com.tplink.tpm5.component.core.a {
    private static final String M = "DashboardViewModel";
    public static final String P = DashboardFragment.class.getName();
    private static final String Q = NetworkNoneFragment.class.getName();
    private static final String S = ForcedOfflineFragment.class.getName();
    private static final String W = "";
    private final f0<String> A = new f0<>();
    private final f0<Integer> B = new f0<>();
    private final f0<Boolean> C = new f0<>();
    private final SingleLiveEvent<Integer> D = new SingleLiveEvent<>();
    private final f0<Integer> E = new f0<>();
    protected f0<String> F = new f0<>();
    protected f0<String> G = new f0<>();
    private final d0<ProductGroupInfoBean> H;
    private final d0<String> I;
    private final d0<String> J;
    private final f0<Pair<Long, Integer>> K;
    private final f0<Boolean> L;

    /* renamed from: c  reason: collision with root package name */
    private boolean f60954c = true;

    /* renamed from: d  reason: collision with root package name */
    private String f60955d = null;

    /* renamed from: e  reason: collision with root package name */
    private boolean f60956e = false;

    /* renamed from: f  reason: collision with root package name */
    private boolean f60957f = false;

    /* renamed from: g  reason: collision with root package name */
    private long f60958g = -1;

    /* renamed from: h  reason: collision with root package name */
    private ConnectResultType f60959h = null;

    /* renamed from: i  reason: collision with root package name */
    private final TCAccountRepository f60960i;

    /* renamed from: j  reason: collision with root package name */
    private final TCDeviceRepository f60961j;

    /* renamed from: k  reason: collision with root package name */
    private final TcMFAIntegratedRepository f60962k;

    /* renamed from: l  reason: collision with root package name */
    private final TcAppUpdateIntegratedRepository f60963l;

    /* renamed from: m  reason: collision with root package name */
    private final n f60964m;

    /* renamed from: n  reason: collision with root package name */
    private final NbuNortonCloudRepository f60965n;

    /* renamed from: o  reason: collision with root package name */
    private final NbuConfigurationBackupRepository f60966o;

    /* renamed from: p  reason: collision with root package name */
    private final b f60967p;

    /* renamed from: q  reason: collision with root package name */
    private final MeshNetworkManager f60968q;

    /* renamed from: r  reason: collision with root package name */
    private final yf.b f60969r;

    /* renamed from: s  reason: collision with root package name */
    private final d f60970s;

    /* renamed from: t  reason: collision with root package name */
    private com.tplink.apps.network.manager.context.a f60971t = null;

    /* renamed from: u  reason: collision with root package name */
    private MeshVPNClientRepository f60972u = null;

    /* renamed from: v  reason: collision with root package name */
    private io.reactivex.disposables.b f60973v = null;

    /* renamed from: w  reason: collision with root package name */
    private final io.reactivex.disposables.a f60974w = new io.reactivex.disposables.a();

    /* renamed from: x  reason: collision with root package name */
    private final io.reactivex.disposables.a f60975x = new io.reactivex.disposables.a();

    /* renamed from: y  reason: collision with root package name */
    private final d0<xf.a> f60976y = new d0<>();

    /* renamed from: z  reason: collision with root package name */
    private final d0<GenericNetwork> f60977z = new d0<>();

    private static class a implements g<Drawable> {

        /* renamed from: e  reason: collision with root package name */
        private static final Map<Fragment, a> f60978e = new ArrayMap();

        /* renamed from: a  reason: collision with root package name */
        private e8 f60979a;

        /* renamed from: b  reason: collision with root package name */
        private int f60980b;

        /* renamed from: c  reason: collision with root package name */
        private String f60981c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f60982d;

        private a() {
        }

        public static void a() {
            f60978e.clear();
        }

        public static a d(Fragment fragment, e8 e8Var, int i10, String str) {
            Map<Fragment, a> map = f60978e;
            a aVar = map.get(fragment);
            if (aVar == null) {
                aVar = new a();
                map.put(fragment, aVar);
            }
            aVar.j(e8Var);
            aVar.i(i10);
            aVar.h(str);
            return aVar;
        }

        public static void g(Fragment fragment) {
            f60978e.remove(fragment);
        }

        public boolean b(@Nullable GlideException glideException, Object obj, p<Drawable> pVar, boolean z10) {
            this.f60982d = this.f60981c == null;
            if (this.f60980b != -1) {
                this.f60979a.f81574e.setVisibility(0);
            }
            return false;
        }

        public boolean e() {
            return this.f60982d;
        }

        /* renamed from: f */
        public boolean c(Drawable drawable, Object obj, p<Drawable> pVar, DataSource dataSource, boolean z10) {
            this.f60979a.f81574e.setVisibility(0);
            this.f60982d = true;
            return false;
        }

        public void h(String str) {
            if (xd.b.a(this.f60981c, str)) {
                this.f60982d = false;
            }
            this.f60981c = str;
        }

        public void i(int i10) {
            this.f60980b = i10;
        }

        public void j(e8 e8Var) {
            if (this.f60979a != e8Var) {
                this.f60982d = false;
            }
            this.f60979a = e8Var;
        }
    }

    public d1(@NotNull @NonNull Application application, m0 m0Var, mb.d dVar) {
        super(application, m0Var, dVar);
        d0<ProductGroupInfoBean> d0Var = new d0<>();
        this.H = d0Var;
        d0<String> d0Var2 = new d0<>();
        this.I = d0Var2;
        d0<String> d0Var3 = new d0<>();
        this.J = d0Var3;
        this.K = new f0<>();
        this.L = new f0<>();
        com.tplink.cloud.core.repository.b c10 = c.c(dVar);
        TCAccountRepository tCAccountRepository = (TCAccountRepository) c10.a(TCAccountRepository.class);
        this.f60960i = tCAccountRepository;
        this.f60961j = (TCDeviceRepository) c10.a(TCDeviceRepository.class);
        this.f60962k = (TcMFAIntegratedRepository) c10.a(TcMFAIntegratedRepository.class);
        this.f60963l = (TcAppUpdateIntegratedRepository) c10.a(TcAppUpdateIntegratedRepository.class);
        n nVar = (n) c10.a(NbuBillingIntegratedRepository.class);
        this.f60964m = nVar;
        MeshNetworkManager meshNetworkManager = (MeshNetworkManager) c10.a(MeshNetworkManager.class);
        this.f60968q = meshNetworkManager;
        this.f60965n = (NbuNortonCloudRepository) c10.a(NbuNortonCloudRepository.class);
        this.f60967p = (b) c10.a(NbuAfcIntegratedRepository.class);
        this.f60966o = (NbuConfigurationBackupRepository) c10.a(NbuConfigurationBackupRepository.class);
        this.f60969r = yf.b.m();
        this.f60970s = d.l();
        S();
        v2(meshNetworkManager.U2());
        d0Var.r(nVar.e(), new x0(this));
        d0Var2.r(tCAccountRepository.L(), new y0(this));
        d0Var3.r(tCAccountRepository.L(), new z0(this));
        TPResourceUpdate.J().e();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A1(Boolean bool) throws Exception {
        Boolean bool2 = Boolean.TRUE;
        if (bool2.equals(bool)) {
            this.f60969r.n(new yf.a(e.f68382i, bool2), e.f68399q0);
        }
    }

    /* access modifiers changed from: private */
    public void A2() {
        ConnectResultType connectResultType;
        long j10 = this.f60958g;
        if (j10 != -1 && (connectResultType = this.f60959h) != null && this.f60971t != null) {
            NetworkReconnectAnalysisBean networkReconnectAnalysisBean = new NetworkReconnectAnalysisBean(ReconnectType.MANUAL_RECONNECT, (ConnectionType) null, j10, connectResultType);
            networkReconnectAnalysisBean.setConnectionType(this.f60971t.G() ? ConnectionType.PASSTHROUGH : ConnectionType.SSH2);
            sk.c.k().v(a.b.f59312s, a.C0470a.V0, rd.b.a().z(networkReconnectAnalysisBean));
            this.f60958g = -1;
            this.f60959h = null;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List B1() throws Exception {
        return Arrays.asList(new z[]{O(), U(), N(), this.f60964m.u1(), this.f60967p.m1(), P()});
    }

    /* access modifiers changed from: private */
    public void B2(List<ConfigBackupBean> list) {
        td.a.c("checkCloudBackupConfigInfo: uploadList -> " + list.size());
        z.fromIterable(list).doOnNext(new l0(this)).subscribe();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List C1() throws Exception {
        return Arrays.asList(new z[]{N(), this.f60967p.m1()});
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D1(AppVersionResult appVersionResult) throws Exception {
        int i10;
        yf.a aVar;
        yf.b bVar;
        int appUpdateType = appVersionResult.getAppUpdateType();
        if (appUpdateType == 2) {
            this.f60963l.K2(true);
            this.f60970s.n(new yf.a(e.F0, Integer.valueOf(appVersionResult.getVersionCode())), 0);
        } else if (appUpdateType == 3 || appUpdateType == 4) {
            if (appVersionResult.getAppUpdateType() >= 4) {
                bVar = this.f60969r;
                aVar = new yf.a(e.f68384j, appVersionResult);
                i10 = 1200;
            } else {
                bVar = this.f60969r;
                aVar = new yf.a(e.f68392n, appVersionResult);
                i10 = 600;
            }
            bVar.n(aVar, i10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ io.reactivex.g E1(List list) throws Exception {
        if (r1()) {
            sk.c.k().v("CategoryButtonClicks", a.C0470a.f59137i0, a.c.C2);
            return this.f60968q.b4(list);
        }
        sk.c.k().v("CategoryButtonClicks", a.C0470a.f59137i0, a.c.D2);
        return this.f60968q.H2(list);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F1(io.reactivex.disposables.b bVar) throws Exception {
        this.D.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G1() throws Exception {
        this.D.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H1(Throwable th2) throws Exception {
        this.D.n(-1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I1(com.tplink.apps.network.manager.context.a aVar, boolean z10, io.reactivex.disposables.b bVar) throws Exception {
        v2(aVar);
        this.B.q(z10 ? Integer.MIN_VALUE : null);
        this.F.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J1() throws Exception {
        this.f60956e = false;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0071  */
    /* JADX WARNING: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void K(com.tplink.apps.network.manager.context.NetworkConnectionResult r5) {
        /*
            r4 = this;
            com.tplink.apps.network.manager.context.NetworkConnectionResult r0 = com.tplink.apps.network.manager.context.NetworkConnectionResult.CONNECTED
            if (r5 == r0) goto L_0x001d
            com.tplink.apps.network.manager.context.NetworkConnectionResult r0 = com.tplink.apps.network.manager.context.NetworkConnectionResult.INTERNET_UNAVAILABLE
            if (r5 == r0) goto L_0x001d
            com.tplink.apps.network.manager.context.NetworkConnectionResult r0 = com.tplink.apps.network.manager.context.NetworkConnectionResult.UNREACHABLE
            if (r5 != r0) goto L_0x000d
            goto L_0x001d
        L_0x000d:
            com.tplink.apps.network.manager.context.NetworkConnectionResult r0 = com.tplink.apps.network.manager.context.NetworkConnectionResult.RESET
            if (r5 != r0) goto L_0x0014
            java.lang.String r0 = ""
            goto L_0x001f
        L_0x0014:
            com.tplink.apps.network.manager.context.NetworkConnectionResult r0 = com.tplink.apps.network.manager.context.NetworkConnectionResult.FORCED_OFFLINE
            if (r5 != r0) goto L_0x001b
            java.lang.String r0 = S
            goto L_0x001f
        L_0x001b:
            r0 = 0
            goto L_0x0027
        L_0x001d:
            java.lang.String r0 = P
        L_0x001f:
            java.lang.String r1 = r4.s0()
            xf.a r0 = r4.M(r0, r1)
        L_0x0027:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r4.f60955d
            r1.append(r2)
            java.lang.String r2 = " "
            r1.append(r2)
            boolean r3 = r4.f60954c
            r1.append(r3)
            r1.append(r2)
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            java.lang.String r1 = "DashboardViewModel"
            td.a.B(r1, r5)
            boolean r5 = r4.f60954c
            if (r5 == 0) goto L_0x005f
            if (r0 == 0) goto L_0x005f
            java.lang.String r5 = r0.b()
            boolean r5 = xd.b.i(r5)
            if (r5 != 0) goto L_0x005f
            androidx.lifecycle.d0<xf.a> r5 = r4.f60976y
            r5.q(r0)
        L_0x005f:
            if (r0 == 0) goto L_0x007e
            boolean r5 = r0.c()
            if (r5 == 0) goto L_0x007e
            java.lang.String r5 = P
            java.lang.String r0 = r4.f60955d
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x007e
            io.reactivex.disposables.a r5 = r4.f60974w
            io.reactivex.z r0 = r4.N()
            io.reactivex.disposables.b r0 = r0.subscribe()
            r5.b(r0)
        L_0x007e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.dashboard.viewmodel.d1.K(com.tplink.apps.network.manager.context.NetworkConnectionResult):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K1() throws Exception {
        this.B.q(0);
    }

    private CharSequence L0(Fragment fragment, GenericNetwork genericNetwork, boolean z10) {
        return (!(fragment instanceof NetworkScaffoldFragment) || !ld.b.s0(genericNetwork.p()) || (!l1(genericNetwork) && !z10)) ? genericNetwork.L() : com.tplink.tpm5.util.spannable.d.H().y(fragment.getContext(), genericNetwork.L(), R.drawable.svg_save_mode_24, false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L1(boolean z10, Throwable th2) throws Exception {
        f0<Integer> f0Var;
        Integer valueOf = Integer.valueOf(M0(th2));
        if (!z10 || j.h(valueOf.intValue()) || valueOf.intValue() == 0 || valueOf.intValue() == 5) {
            f0Var = this.B;
        } else {
            f0Var = this.B;
            valueOf = Integer.MAX_VALUE;
        }
        f0Var.q(valueOf);
    }

    private xf.a M(@NonNull String str, String str2) {
        xf.a f10;
        if ("".equals(str) && ((f10 = this.f60976y.f()) == null || (f10.a() != null && xd.b.a(f10.a().getString(M), str2)))) {
            str = P;
        }
        boolean z10 = !str.equals(this.f60955d) || (this.f60956e && str.equals(P));
        this.f60955d = str;
        Bundle bundle = new Bundle();
        bundle.putString(M, str2);
        return new xf.a(this.f60955d, z10, bundle);
    }

    private int M0(Throwable th2) {
        if (th2 instanceof CloudException) {
            return ((CloudException) th2).getErrCode();
        }
        return -1;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Pair M1(Long l10, Boolean bool) throws Exception {
        Pair pair = new Pair(l10, Integer.valueOf(Boolean.TRUE.equals(bool) ^ true ? 1 : 0));
        this.K.n(pair);
        return pair;
    }

    private z<?> N() {
        return z.mergeDelayError(this.f60964m.f(), (z<BillingResult<ServiceInfoResult>>) z.fromCallable(new u(this)).flatMap(new v(this)));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N1(Boolean bool) throws Exception {
        this.f60957f = bool.booleanValue();
        this.L.n(bool);
    }

    private z<Boolean> O() {
        return this.f60960i.d0().doOnNext(new c0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P1(Boolean bool) throws Exception {
        ik.b.a(bool.booleanValue());
        R();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 Q1(ConfigBackupBean configBackupBean, String str, List list) throws Exception {
        ConfigBackupBean g10 = rg.a.g(configBackupBean, list);
        return z.just(new Pair(Boolean.valueOf(rg.a.e(g10, str)), Boolean.valueOf(g10 != null && g10.getConfigFileStatus() == 2)));
    }

    private void R() {
        boolean z10;
        com.tplink.apps.network.manager.context.a aVar = this.f60971t;
        if (aVar != null && aVar.u().Q() != null) {
            if (!this.f60968q.j3()) {
                com.tplink.apps.network.manager.context.a aVar2 = this.f60971t;
                if (!(aVar2 instanceof com.tplink.libtpnetwork.mesh.context.c) || !((com.tplink.libtpnetwork.mesh.context.c) aVar2).i8()) {
                    z10 = false;
                    com.tplink.tpm5.base.lifecycle.e.o(z10, true);
                }
            }
            z10 = true;
            com.tplink.tpm5.base.lifecycle.e.o(z10, true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R1(ConfigBackupBean configBackupBean, String str, Pair pair) throws Exception {
        this.f60966o.u(configBackupBean.copy(), str, ((Boolean) pair.first).booleanValue(), ((Boolean) pair.second).booleanValue(), true);
    }

    private void S() {
        this.f60974w.b(z.fromCallable(new o0(this)).flatMap(new e0()).subscribeOn(io.reactivex.schedulers.b.d()).subscribe());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String S1(Fragment fragment, GenericNetwork genericNetwork) {
        return com.tplink.design.util.accessibility.g.s(fragment.getString(R.string.parent_control_time_control_and, fragment.getString(R.string.app_name), l0(genericNetwork)));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T1(k kVar) {
        this.H.n(Y0(kVar));
    }

    private z<AppVersionResult> U() {
        return this.f60963l.D2(com.tplink.tpm5.base.e.s().l(), "Android", com.tplink.tpm5.base.e.s().o()).doOnNext(new n0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U1(TCAccountBean tCAccountBean) {
        c0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V1(boolean z10, io.reactivex.disposables.b bVar) throws Exception {
        this.f60969r.c();
        this.f60970s.c();
        this.f60958g = System.currentTimeMillis();
        this.B.q(null);
        if (z10) {
            this.C.q(null);
        }
        this.F.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W1() throws Exception {
        this.f60956e = false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X1(GenericNetwork genericNetwork) {
        Z0();
        this.f60977z.q(genericNetwork);
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x0080 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0081  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.tplink.nbu.bean.billing.ProductGroupInfoBean Y0(com.tplink.apps.extensions.resource.k<java.util.Map<java.lang.String, com.tplink.nbu.bean.billing.ProductGroupInfoBean>> r7) {
        /*
            r6 = this;
            com.tplink.libtpnetwork.mesh.global.MeshNetworkManager r0 = r6.f60968q
            boolean r0 = r0.i3()
            r1 = 0
            if (r7 != 0) goto L_0x000b
            r7 = r1
            goto L_0x0011
        L_0x000b:
            java.lang.Object r7 = r7.c()
            java.util.Map r7 = (java.util.Map) r7
        L_0x0011:
            if (r7 == 0) goto L_0x00c8
            com.tplink.apps.network.manager.context.a r2 = r6.f60971t
            boolean r3 = r2 instanceof com.tplink.libtpnetwork.mesh.context.c
            if (r3 == 0) goto L_0x0023
            com.tplink.libtpnetwork.mesh.context.c r2 = (com.tplink.libtpnetwork.mesh.context.c) r2
            boolean r2 = r2.m7()
            if (r2 == 0) goto L_0x0023
            goto L_0x00c8
        L_0x0023:
            com.tplink.apps.network.manager.context.a r2 = r6.f60971t
            boolean r3 = r2 instanceof com.tplink.libtpnetwork.mesh.context.c
            if (r3 == 0) goto L_0x003b
            com.tplink.libtpnetwork.mesh.context.c r2 = (com.tplink.libtpnetwork.mesh.context.c) r2
            boolean r2 = r2.h4()
            if (r2 == 0) goto L_0x003b
            sk.c r1 = sk.c.k()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
        L_0x0037:
            r1.r(r2)
            goto L_0x0057
        L_0x003b:
            com.tplink.apps.network.manager.context.a r2 = r6.f60971t
            boolean r3 = r2 instanceof com.tplink.libtpnetwork.mesh.context.c
            if (r3 == 0) goto L_0x0050
            com.tplink.libtpnetwork.mesh.context.c r2 = (com.tplink.libtpnetwork.mesh.context.c) r2
            boolean r2 = r2.Y3()
            if (r2 == 0) goto L_0x0050
            sk.c r1 = sk.c.k()
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            goto L_0x0037
        L_0x0050:
            sk.c r2 = sk.c.k()
            r2.r(r1)
        L_0x0057:
            java.lang.String r1 = "HOMECARE_PRO"
            java.lang.Object r1 = r7.get(r1)
            com.tplink.nbu.bean.billing.ProductGroupInfoBean r1 = (com.tplink.nbu.bean.billing.ProductGroupInfoBean) r1
            java.lang.String r2 = "HOMESHIELD_SECURITY"
            java.lang.Object r2 = r7.get(r2)
            com.tplink.nbu.bean.billing.ProductGroupInfoBean r2 = (com.tplink.nbu.bean.billing.ProductGroupInfoBean) r2
            java.lang.String r3 = "HOMESHIELD_PARENTAL_CONTROL"
            java.lang.Object r3 = r7.get(r3)
            com.tplink.nbu.bean.billing.ProductGroupInfoBean r3 = (com.tplink.nbu.bean.billing.ProductGroupInfoBean) r3
            java.lang.String r4 = "HOMECARE_ADVANCED_PARENTAL_CONTROLS"
            java.lang.Object r7 = r7.get(r4)
            com.tplink.nbu.bean.billing.ProductGroupInfoBean r7 = (com.tplink.nbu.bean.billing.ProductGroupInfoBean) r7
            r4 = 1
            if (r1 == 0) goto L_0x0081
            int r5 = r1.getState()
            if (r5 != r4) goto L_0x0081
            return r1
        L_0x0081:
            if (r2 == 0) goto L_0x008a
            int r1 = r2.getState()
            if (r1 != r4) goto L_0x008a
            return r2
        L_0x008a:
            if (r3 == 0) goto L_0x0093
            int r1 = r3.getState()
            if (r1 != r4) goto L_0x0093
            return r3
        L_0x0093:
            if (r0 == 0) goto L_0x009e
            if (r7 == 0) goto L_0x009e
            int r1 = r7.getState()
            if (r1 != r4) goto L_0x009e
            return r7
        L_0x009e:
            if (r0 == 0) goto L_0x00a7
            boolean r1 = r6.t1()
            if (r1 == 0) goto L_0x00a7
            return r7
        L_0x00a7:
            if (r2 == 0) goto L_0x00b0
            int r1 = r2.getState()
            if (r1 != 0) goto L_0x00b0
            return r2
        L_0x00b0:
            if (r3 == 0) goto L_0x00b9
            int r1 = r3.getState()
            if (r1 != 0) goto L_0x00b9
            return r3
        L_0x00b9:
            if (r0 == 0) goto L_0x00c4
            if (r7 == 0) goto L_0x00c4
            int r0 = r7.getState()
            if (r0 != 0) goto L_0x00c4
            return r7
        L_0x00c4:
            if (r2 == 0) goto L_0x00c7
            return r2
        L_0x00c7:
            return r3
        L_0x00c8:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.dashboard.viewmodel.d1.Y0(com.tplink.apps.extensions.resource.k):com.tplink.nbu.bean.billing.ProductGroupInfoBean");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y1(String str, io.reactivex.disposables.b bVar) throws Exception {
        v2(this.f60968q.a3(str));
        this.A.q(P);
    }

    private void Z(@NonNull com.tplink.apps.network.manager.context.a aVar, boolean z10) {
        this.f60968q.P2(aVar).R(new b1(this, aVar, z10)).L(new c1(this)).r0(io.reactivex.android.schedulers.a.c()).L0(new s(this), new t(this, z10));
    }

    private void Z0() {
        String c42 = this.f60968q.c4();
        io.reactivex.disposables.b bVar = this.f60973v;
        if (bVar != null && !bVar.isDisposed()) {
            this.f60973v.dispose();
            this.f60973v = null;
        }
        this.f60973v = z.just(Boolean.valueOf(xd.b.a(c42, "rise"))).delay(200, TimeUnit.MILLISECONDS).observeOn(io.reactivex.android.schedulers.a.c()).subscribe(new q0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z1() throws Exception {
        this.A.n(null);
    }

    /* access modifiers changed from: private */
    public void a1(com.tplink.libtpnetwork.mesh.context.c cVar) {
        this.f60958g = System.currentTimeMillis() - this.f60958g;
        v2(cVar);
        this.f60959h = ConnectResultType.SUCCESS;
        this.C.q(Boolean.TRUE);
        this.B.q(0);
        this.f60956e = false;
    }

    /* access modifiers changed from: private */
    public void b1(Throwable th2) {
        this.f60958g = System.currentTimeMillis() - this.f60958g;
        int M0 = M0(th2);
        if (M0 == 5) {
            this.f60959h = ConnectResultType.SUCCESS;
            v2((com.tplink.apps.network.manager.context.a) null);
        } else {
            this.f60959h = ConnectResultType.FAIL;
        }
        this.C.q(Boolean.FALSE);
        this.B.q(Integer.valueOf(M0));
        this.f60956e = false;
    }

    private void c0() {
        TCAccountRepository tCAccountRepository = this.f60960i;
        z<String> V0 = tCAccountRepository.V0((TCAccountBean) null, new File(getApplication().getCacheDir().getAbsolutePath() + "/image_cache/"));
        d0<String> d0Var = this.I;
        Objects.requireNonNull(d0Var);
        V0.doOnNext(new w0(d0Var)).subscribe();
    }

    /* access modifiers changed from: private */
    public void c1(ConfigBackupBean configBackupBean) {
        String configFile = configBackupBean.getConfigFile();
        configBackupBean.setGenerateFromDevice(rg.a.f(configFile));
        this.f60966o.V().flatMap(new i0(configBackupBean, configFile)).doOnNext(new j0(this, configBackupBean, configFile)).subscribe();
    }

    private void d1() {
        this.f60976y.q(M(P, s0()));
    }

    private void e1() {
        td.a.c("network switch");
        com.tplink.tpm5.component.analysis.p.t().M();
    }

    private void e2(String str, String str2, boolean z10) {
        com.tplink.apps.network.manager.context.a aVar;
        if (str == null && (aVar = this.f60971t) != null) {
            str = aVar.C();
        }
        this.f60968q.M3(getApplication(), str, str2).doOnSubscribe(new r0(this, z10)).doFinally(new s0(this)).doOnDispose(new t0(this)).observeOn(io.reactivex.android.schedulers.a.c()).subscribe(new u0(this), new v0(this));
    }

    private boolean l1(GenericNetwork genericNetwork) {
        com.tplink.apps.network.manager.context.a aVar = this.f60971t;
        return (aVar instanceof com.tplink.libtpnetwork.mesh.context.c) && ((com.tplink.libtpnetwork.mesh.context.c) aVar).B3() && ld.b.h0(genericNetwork);
    }

    private String s0() {
        com.tplink.apps.network.manager.context.a aVar = this.f60971t;
        if (aVar == null) {
            return null;
        }
        return aVar.z();
    }

    @NonNull
    private List<String> v0() {
        return this.f60961j.u4(this.f60971t.u().i());
    }

    private void v2(com.tplink.apps.network.manager.context.a aVar) {
        boolean z10 = aVar != null && !aVar.equals(this.f60971t);
        if (this.f60971t != null) {
            this.f60969r.c();
            this.f60970s.c();
            this.f60977z.s(this.f60971t.w());
            this.f60976y.s(this.f60971t.v());
            if (z10) {
                e1();
            }
        }
        this.f60971t = aVar;
        if (aVar == null) {
            ik.b.a(false);
            this.f60977z.q(null);
            this.f60976y.q(M(Q, (String) null));
            return;
        }
        if (aVar instanceof com.tplink.libtpnetwork.mesh.context.c) {
            this.f60972u = (MeshVPNClientRepository) t.a((com.tplink.libtpnetwork.mesh.context.c) aVar, MeshVPNClientRepository.class);
        }
        this.f60977z.r(this.f60971t.w(), new f0(this));
        if (z10) {
            d1();
            com.tplink.apps.network.manager.context.a aVar2 = this.f60971t;
            if ((aVar2 instanceof com.tplink.libtpnetwork.mesh.context.c) && ((com.tplink.libtpnetwork.mesh.context.c) aVar2).Y3()) {
                ((NbuHomeCareCloudRepository) c.c(this.f60971t.g()).a(NbuHomeCareCloudRepository.class)).x1(this.f60971t.B()).subscribe();
            }
            com.tplink.apps.network.manager.context.a aVar3 = this.f60971t;
            if (aVar3 != null && !aVar3.P()) {
                this.f60964m.B1(this.f60971t.B()).subscribe();
            }
        }
        this.f60976y.r(aVar.v(), new g0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String y1() throws Exception {
        com.tplink.apps.network.manager.context.a aVar = this.f60971t;
        return (aVar == null || aVar.P()) ? "" : this.f60971t.B();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 z1(String str) throws Exception {
        return xd.b.i(str) ? z.empty() : this.f60964m.B1(str);
    }

    /* access modifiers changed from: private */
    public void z2(TCAccountBean tCAccountBean) {
        if (tCAccountBean != null) {
            TPResourceUpdate.J().a(tCAccountBean.getAccountId());
            TPResourceUpdate.J().b(tCAccountBean.getCountryCode());
        }
    }

    public void A0() {
        z.mergeDelayError(this.f60960i.Z4(), (z<Boolean>) this.f60960i.d5().zipWith(this.f60968q.W2(), new k0(this))).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    public LiveData<Boolean> B0() {
        return this.f60960i.c5();
    }

    public LiveData<Integer> C0() {
        return this.E;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0036 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0037 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int D0(java.lang.String r4) {
        /*
            r3 = this;
            int r0 = r4.hashCode()
            r1 = -1459095668(0xffffffffa907f78c, float:-3.0190734E-14)
            r2 = 0
            if (r0 == r1) goto L_0x0029
            r1 = 97791401(0x5d42da9, float:1.9953157E-35)
            if (r0 == r1) goto L_0x001f
            r1 = 1289802644(0x4ce0d394, float:1.17873824E8)
            if (r0 == r1) goto L_0x0015
            goto L_0x0033
        L_0x0015:
            java.lang.String r0 = "deco_pageid_homeshield_security"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L_0x0033
            r4 = 1
            goto L_0x0034
        L_0x001f:
            java.lang.String r0 = "deco_pageid_homeshield_center"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L_0x0033
            r4 = 2
            goto L_0x0034
        L_0x0029:
            java.lang.String r0 = "deco_pageid_homeshield_parental_controls"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L_0x0033
            r4 = r2
            goto L_0x0034
        L_0x0033:
            r4 = -1
        L_0x0034:
            if (r4 == 0) goto L_0x0037
            return r2
        L_0x0037:
            r4 = 4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.dashboard.viewmodel.d1.D0(java.lang.String):int");
    }

    public void E0() {
        this.f60965n.s2().subscribe(new h0(this));
    }

    public LiveData<Boolean> F0() {
        return this.L;
    }

    public LiveData<Boolean> G0() {
        return this.f60968q.X2();
    }

    public LiveData<String> H0() {
        return this.F;
    }

    public String I0(String str) {
        if (q1()) {
            return a.c.M3;
        }
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1459095668:
                if (str.equals(IACLinkPage.HOMESHIELD_PARENTAL_CONTROLS)) {
                    c10 = 0;
                    break;
                }
                break;
            case 97791401:
                if (str.equals(IACLinkPage.HOMESHIELD_CENTER)) {
                    c10 = 1;
                    break;
                }
                break;
            case 1289802644:
                if (str.equals(IACLinkPage.HOMESHIELD_SECURITY)) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return "parentalControl";
            case 1:
                return a.c.L3;
            case 2:
                return "security";
            default:
                return null;
        }
    }

    public LiveData<Integer> J0() {
        return this.D;
    }

    public List<GenericNetwork> K0() {
        ArrayList<GenericNetwork> arrayList = new ArrayList<>(this.f60968q.b3());
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (it2.next() == null) {
                it2.remove();
            }
        }
        Boolean f10 = this.f60968q.X2().f();
        if (f10 == null || !f10.booleanValue()) {
            Collections.sort(arrayList, new m0());
        }
        ArrayList arrayList2 = new ArrayList();
        com.tplink.apps.network.manager.context.a U2 = this.f60968q.U2();
        GenericNetwork u10 = U2 == null ? null : U2.u();
        for (GenericNetwork genericNetwork : arrayList) {
            if (genericNetwork != null && !genericNetwork.W(u10)) {
                arrayList2.add(genericNetwork);
            }
        }
        if (u10 != null) {
            arrayList2.add(0, u10);
        }
        return arrayList2;
    }

    public boolean L() {
        ArrayList arrayList = new ArrayList(this.f60968q.b3());
        td.a.B("DashboardViewModel-afterDeleteNetwork", rd.b.a().z(arrayList));
        if (arrayList.isEmpty()) {
            v2((com.tplink.apps.network.manager.context.a) null);
            return true;
        } else if (arrayList.size() != 1) {
            return false;
        } else {
            GenericNetwork genericNetwork = (GenericNetwork) arrayList.get(0);
            if (genericNetwork != null) {
                x2(genericNetwork);
            } else {
                v2((com.tplink.apps.network.manager.context.a) null);
            }
            return true;
        }
    }

    public LiveData<Integer> N0() {
        return this.B;
    }

    public LiveData<Boolean> O0() {
        return this.C;
    }

    public z<List<ConfigBackupBean>> P() {
        return this.f60966o.V4().doOnNext(new a1(this));
    }

    public LiveData<String> P0() {
        return this.A;
    }

    public void Q(String str, String str2) {
        com.tplink.apps.network.manager.context.a aVar;
        com.tplink.apps.network.manager.context.a aVar2 = this.f60971t;
        if (aVar2 != null && !aVar2.equals(this.f60968q.U2())) {
            this.f60956e = true;
            v2(this.f60968q.U2());
            this.F.q(null);
            this.f60956e = false;
        }
        if (str != null && (aVar = this.f60971t) != null && str.equals(aVar.B())) {
            this.F.q(str2);
        } else if (str == null) {
            this.f60964m.f().subscribe();
        }
    }

    public int Q0() {
        return this.f60960i.e5();
    }

    public ProductGroupInfoBean R0() {
        return this.f60964m.K0();
    }

    public LiveData<yf.a<?>> S0() {
        return this.f60969r.l();
    }

    public void T() {
        this.f60975x.b(z.fromCallable(new d0(this)).flatMap(new e0()).subscribeOn(io.reactivex.schedulers.b.d()).subscribe());
    }

    public LiveData<String> T0() {
        return this.G;
    }

    public String U0(String str) {
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1459095668:
                if (str.equals(IACLinkPage.HOMESHIELD_PARENTAL_CONTROLS)) {
                    c10 = 0;
                    break;
                }
                break;
            case 97791401:
                if (str.equals(IACLinkPage.HOMESHIELD_CENTER)) {
                    c10 = 1;
                    break;
                }
                break;
            case 1289802644:
                if (str.equals(IACLinkPage.HOMESHIELD_SECURITY)) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return q1() ? BillingPage.NO_TRANSFER_PKG_MGR : BillingPage.NO_TRANSFER_FAMILY_CARE;
            case 1:
                return BillingPage.NO_TRANSFER_PKG_MGR;
            case 2:
                return q1() ? BillingPage.NO_TRANSFER_PKG_MGR : BillingPage.NO_TRANSFER_NETWORK_PROTECTION;
            default:
                return null;
        }
    }

    public void V(Fragment fragment) {
        a.g(fragment);
    }

    public LiveData<Boolean> V0() {
        return r0.b(this.f60964m.e(), new p0());
    }

    public void W(Integer num) {
        this.E.q(num);
    }

    public LiveData<String> W0() {
        return this.J;
    }

    public void X() {
        if (!this.f60968q.isCloudAvailable()) {
            this.D.q(-99);
        } else if (this.f60971t == null) {
            this.D.q(-1);
        } else {
            z.just(v0()).flatMapCompletable(new w(this)).N0(io.reactivex.schedulers.b.d()).R(new x(this)).L0(new y(this), new z(this));
            sk.c.k().v(a.b.f59283h, a.C0470a.K, x0().toString());
        }
    }

    public void X0(Boolean bool) {
        if (bool == null) {
            yf.b.m().k(new yf.a(e.A, null), 0);
            return;
        }
        Boolean bool2 = Boolean.TRUE;
        if (bool2.equals(bool)) {
            yf.b.m().n(new yf.a(e.A, bool2), e.W);
        }
    }

    public void Y() {
        this.f60960i.e0(true).N0(io.reactivex.schedulers.b.d()).J0();
    }

    public void a0(String str, boolean z10, boolean z11) {
        this.f60956e = true;
        com.tplink.apps.network.manager.context.a R2 = this.f60968q.R2(str);
        if (R2 != null) {
            Z(R2, false);
        } else {
            f2(str, z10);
        }
        if (z11) {
            T();
        }
    }

    public void a2(Fragment fragment, e8 e8Var, GenericNetwork genericNetwork) {
        b2(fragment, e8Var, genericNetwork, false);
    }

    public void b0() {
        Z(this.f60971t, true);
    }

    public void b2(Fragment fragment, e8 e8Var, GenericNetwork genericNetwork, boolean z10) {
        if (ExtensionsKt.N(fragment.getContext())) {
            e8Var.f81573d.setColorFilter(new ColorMatrixColorFilter(new float[]{-1.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, -1.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, -1.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f}));
        } else {
            e8Var.f81573d.clearColorFilter();
        }
        int n02 = n0(genericNetwork);
        String m02 = m0(genericNetwork);
        CharSequence L0 = L0(fragment, genericNetwork, z10);
        if (n02 == -1 && m02 == null) {
            e8Var.f81572c.setTitleEnabled(true);
            if (L0 != null && !L0.toString().isEmpty()) {
                e8Var.f81576g.setTitle(L0);
            }
            e8Var.f81572c.setTitle(L0);
            e8Var.f81574e.setVisibility(4);
            e8Var.f81575f.setVisibility(8);
        } else {
            e8Var.f81572c.setTitle("");
            e8Var.f81576g.setTitle("");
            e8Var.f81572c.setTitleEnabled(false);
            e8Var.f81575f.setText(L0);
            e8Var.f81575f.setVisibility(0);
            a d10 = a.d(fragment, e8Var, n02, m02);
            if (!d10.e()) {
                ((com.bumptech.glide.k) ((com.bumptech.glide.k) ((com.bumptech.glide.k) com.bumptech.glide.c.G(fragment).r(m02).z(n02)).B0(n02)).j()).x1(d10).u1(e8Var.f81573d);
            }
        }
        com.tplink.design.util.accessibility.g.g(e8Var.f81574e).t().r(new r(this, fragment, genericNetwork));
    }

    public void c2() {
        this.f60962k.z3(Boolean.FALSE);
    }

    public LiveData<String> d0() {
        return this.I;
    }

    public void d2() {
        com.tplink.apps.network.manager.context.a aVar = this.f60971t;
        if (aVar == null) {
            e2((String) null, (String) null, false);
        } else {
            Z(aVar, false);
        }
    }

    public LiveData<TCAccountBean> e0() {
        return this.f60960i.L();
    }

    public LiveData<Boolean> f0() {
        return this.f60962k.Q1();
    }

    public boolean f1() {
        com.tplink.apps.network.manager.context.a aVar = this.f60971t;
        return (aVar instanceof com.tplink.libtpnetwork.mesh.context.c) && ((com.tplink.libtpnetwork.mesh.context.c) aVar).M1();
    }

    public void f2(String str, boolean z10) {
        this.f60956e = true;
        e2(xd.a.r(str), (String) null, z10);
    }

    public LiveData<ProductGroupInfoBean> g0() {
        return this.H;
    }

    public boolean g1() {
        return this.f60957f;
    }

    public void g2(String str, String str2) {
        com.tplink.apps.network.manager.context.a aVar;
        com.tplink.apps.network.manager.context.a aVar2 = this.f60971t;
        if (aVar2 != null && !aVar2.equals(this.f60968q.U2())) {
            this.f60956e = true;
            v2(this.f60968q.U2());
            this.G.q(null);
            this.f60956e = false;
        }
        if (str != null && (aVar = this.f60971t) != null && str.equals(aVar.B())) {
            this.G.q(str2);
        }
    }

    public int h0(String str) {
        return AppLinkPage.HOMESHIELD_PARENTAL_CONTROLS.equals(str) ? 4 : 0;
    }

    public boolean h1() {
        com.tplink.apps.network.manager.context.a aVar = this.f60971t;
        return (aVar instanceof com.tplink.libtpnetwork.mesh.context.c) && ((com.tplink.libtpnetwork.mesh.context.c) aVar).R3();
    }

    public void h2(boolean z10) {
        this.f60960i.s5(z10);
    }

    public String i0(String str) {
        return q1() ? a.c.M3 : AppLinkPage.HOMESHIELD_SECURITY.equals(str) ? "security" : AppLinkPage.HOMESHIELD_PARENTAL_CONTROLS.equals(str) ? "parentalControl" : a.c.L3;
    }

    public boolean i1() {
        return this.f60960i.m5();
    }

    public void i2(boolean z10) {
        j2(z10, true);
    }

    public String j0(String str) {
        return q1() ? BillingPage.NO_TRANSFER_PKG_MGR : AppLinkPage.HOMESHIELD_SECURITY.equals(str) ? BillingPage.NO_TRANSFER_NETWORK_PROTECTION : AppLinkPage.HOMESHIELD_PARENTAL_CONTROLS.equals(str) ? BillingPage.NO_TRANSFER_FAMILY_CARE : BillingPage.NO_TRANSFER_PKG_MGR;
    }

    public boolean j1() {
        return this.f60964m.C0();
    }

    public void j2(boolean z10, boolean z11) {
        String str;
        if (z10 && !this.f60954c && (str = this.f60955d) != null && z11) {
            this.f60976y.q(new xf.a(str));
        }
        this.f60954c = z10;
    }

    public LiveData<Boolean> k0() {
        return this.f60968q.S2();
    }

    public boolean k1() {
        com.tplink.apps.network.manager.context.a aVar = this.f60971t;
        return (aVar instanceof com.tplink.libtpnetwork.mesh.context.c) && ((com.tplink.libtpnetwork.mesh.context.c) aVar).Y3();
    }

    public void k2() {
        this.f60965n.t2();
    }

    public String l0(GenericNetwork genericNetwork) {
        ProviderExtraBean p10 = ld.b.p(genericNetwork);
        return p10 != null ? ("rise".equals(p10.getProvider()) || "zain".equals(p10.getProvider())) ? p10.getProvider() : "" : "";
    }

    public void l2(boolean z10) {
        this.f60960i.u5(z10);
    }

    public String m0(GenericNetwork genericNetwork) {
        ProviderExtraBean p10 = ld.b.p(genericNetwork);
        String J2 = genericNetwork.J();
        if (p10 == null || !"other".equals(p10.getProvider())) {
            return null;
        }
        NbuProviderRepository nbuProviderRepository = (NbuProviderRepository) c.a(this.f60392b, NbuProviderRepository.class);
        if (J2 == null) {
            J2 = "";
        }
        return nbuProviderRepository.w1(J2);
    }

    public boolean m1() {
        com.tplink.apps.network.manager.context.a aVar = this.f60971t;
        return aVar != null && (aVar.N() || this.f60971t.O());
    }

    public void m2() {
        this.f60960i.v5();
    }

    public int n0(GenericNetwork genericNetwork) {
        ProviderExtraBean p10 = ld.b.p(genericNetwork);
        if (p10 == null) {
            return -1;
        }
        if ("rise".equals(p10.getProvider())) {
            return R.mipmap.ic_co_rise;
        }
        if ("zain".equals(p10.getProvider())) {
            return R.mipmap.ic_co_zain;
        }
        return -1;
    }

    public boolean n1() {
        return this.f60968q.d2();
    }

    public void n2(long j10) {
        this.f60960i.w5(j10);
    }

    public LiveData<Boolean> o0() {
        return this.f60966o.Y4();
    }

    public boolean o1() {
        com.tplink.apps.network.manager.context.a aVar = this.f60971t;
        return (aVar instanceof com.tplink.libtpnetwork.mesh.context.c) && ((com.tplink.libtpnetwork.mesh.context.c) aVar).h6();
    }

    public void o2(int i10) {
        this.f60960i.x5(i10);
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        this.f60974w.e();
        this.f60975x.e();
        a.a();
    }

    public String p0() {
        return this.f60392b.d().getCountryCode();
    }

    public boolean p1() {
        return this.f60964m.A1();
    }

    public void p2(int i10) {
        this.f60963l.J2(i10);
    }

    public GenericNetwork q0() {
        com.tplink.apps.network.manager.context.a aVar = this.f60971t;
        if (aVar == null) {
            return null;
        }
        return aVar.u();
    }

    public boolean q1() {
        com.tplink.apps.network.manager.context.a aVar = this.f60971t;
        return (aVar instanceof com.tplink.libtpnetwork.mesh.context.c) && ((com.tplink.libtpnetwork.mesh.context.c) aVar).A6();
    }

    public void q2(AppVersionResult appVersionResult) {
        if (appVersionResult != null && appVersionResult.getAppUpdateType() < 4) {
            this.f60963l.J2(appVersionResult.getVersionCode());
        }
    }

    public LiveData<GenericNetwork> r0() {
        return this.f60977z;
    }

    public boolean r1() {
        com.tplink.apps.network.manager.context.a aVar = this.f60971t;
        return aVar == null || aVar.P();
    }

    public boolean r2(ProductGroupInfoBean productGroupInfoBean) {
        if (u1() || productGroupInfoBean == null || productGroupInfoBean.getState() != 1 || productGroupInfoBean.getSupportedDevices() == null || productGroupInfoBean.getSupportedDevices().isEmpty()) {
            return false;
        }
        for (ServiceBean.ServiceDeviceBean state : productGroupInfoBean.getSupportedDevices()) {
            if (state.getState() == 1) {
                return false;
            }
        }
        return true;
    }

    public boolean s1() {
        com.tplink.apps.network.manager.context.a aVar = this.f60971t;
        return aVar != null && (((com.tplink.libtpnetwork.mesh.context.c) aVar).q1() || ((com.tplink.libtpnetwork.mesh.context.c) this.f60971t).p1() || t1());
    }

    public void s2(AppVersionResult appVersionResult) {
        this.f60969r.g();
        if (appVersionResult != null) {
            this.f60963l.J2(appVersionResult.getVersionCode());
        }
        this.f60970s.n(new yf.a(e.F0, appVersionResult != null ? Integer.valueOf(appVersionResult.getVersionCode()) : null), 0);
    }

    public NetworkManageMode t0() {
        com.tplink.apps.network.manager.context.a aVar = this.f60971t;
        if (aVar == null) {
            return null;
        }
        return aVar.A();
    }

    public boolean t1() {
        com.tplink.apps.network.manager.context.a aVar = this.f60971t;
        return aVar != null && (((com.tplink.libtpnetwork.mesh.context.c) aVar).e4() || ((com.tplink.libtpnetwork.mesh.context.c) this.f60971t).d4());
    }

    public void t2() {
        this.f60969r.g();
    }

    public LiveData<xf.a> u0() {
        return this.f60976y;
    }

    public boolean u1() {
        com.tplink.apps.network.manager.context.a aVar = this.f60971t;
        return (aVar instanceof com.tplink.libtpnetwork.mesh.context.c) && ((com.tplink.libtpnetwork.mesh.context.c) aVar).m7();
    }

    public void u2() {
        this.f60969r.g();
    }

    public boolean v1() {
        com.tplink.apps.network.manager.context.a aVar = this.f60971t;
        return (aVar instanceof com.tplink.libtpnetwork.mesh.context.c) && OnboardingDeviceModel.fromModelOrDefault(aVar.r()).isSwitchGatewaySupport();
    }

    public String w0() {
        com.tplink.apps.network.manager.context.a aVar = this.f60971t;
        return (aVar == null || aVar.j() == null) ? "" : this.f60971t.j().getDeviceModel();
    }

    public boolean w1() {
        return this.f60968q.s3();
    }

    public void w2(String str) {
        this.f60968q.Z3().L(new a0(this)).N0(io.reactivex.schedulers.b.d()).R(new b0(this, str)).J0();
    }

    public DeviceOfflineAnalysisBean x0() {
        ArrayList arrayList;
        com.tplink.apps.network.manager.context.a aVar = this.f60971t;
        DeviceInfoBean deviceInfoBean = null;
        if (aVar != null) {
            List<GenericDevice> i10 = aVar.i();
            arrayList = new ArrayList();
            DeviceInfoBean deviceInfoBean2 = null;
            for (GenericDevice next : i10) {
                if (!TextUtils.isEmpty(next.getDeviceModel()) && !TextUtils.isEmpty(next.getFirmwareVersion())) {
                    if (next.isMasterDevice()) {
                        deviceInfoBean2 = new DeviceInfoBean(next.getDeviceModel(), (String) null, next.getFirmwareVersion());
                    } else {
                        arrayList.add(new DeviceInfoBean(next.getDeviceModel(), (String) null, next.getFirmwareVersion()));
                    }
                }
            }
            deviceInfoBean = deviceInfoBean2;
        } else {
            arrayList = null;
        }
        return new DeviceOfflineAnalysisBean(deviceInfoBean, arrayList, p0());
    }

    public boolean x1() {
        com.tplink.apps.network.manager.context.a aVar = this.f60971t;
        if (!(aVar instanceof com.tplink.libtpnetwork.mesh.context.c) || !((com.tplink.libtpnetwork.mesh.context.c) aVar).O8()) {
            return false;
        }
        MeshVPNClientRepository meshVPNClientRepository = this.f60972u;
        if (meshVPNClientRepository == null || !meshVPNClientRepository.d0(getApplication())) {
            return ((com.tplink.libtpnetwork.mesh.context.c) this.f60971t).L8() || ((com.tplink.libtpnetwork.mesh.context.c) this.f60971t).f9();
        }
        return false;
    }

    public void x2(GenericNetwork genericNetwork) {
        w2(this.f60968q.W3(genericNetwork));
    }

    public LiveData<Pair<Long, Integer>> y0() {
        return this.K;
    }

    public void y2() {
        this.f60962k.A3((Boolean) null, Boolean.TRUE, (Boolean) null);
    }

    public LiveData<Boolean> z0() {
        return this.f60960i.Y4();
    }
}
