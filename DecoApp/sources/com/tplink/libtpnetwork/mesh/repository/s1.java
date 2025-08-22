package com.tplink.libtpnetwork.mesh.repository;

import android.content.Context;
import android.net.Network;
import androidx.annotation.NonNull;
import androidx.lifecycle.CoroutineLiveDataKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.context.NetworkConnectionResult;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.apps.network.manager.model.TmpGenericDevice;
import com.tplink.apps.network.tdp.bean.TDPMeshDevice;
import com.tplink.apps.network.tmp.AppClient;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.cloud.define.CloudException;
import com.tplink.libtpnetwork.cloud.basic.device.TCMeshDeviceBean;
import com.tplink.libtpnetwork.cloud.basic.repository.TCDeviceRepository;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumUserRole;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.params.AccountModifyParams;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.params.NegotiationParams;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.params.SyncParams;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.result.NegotiationResult;
import com.tplink.libtpnetwork.persistence.datastore.n;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tmp.business.v2.AppBusinessV2LayerException;
import com.tplink.tmp.exception.TPGeneralNetworkException;
import com.tplink.tmp.transport.ble.e;
import com.tplink.tmp.transport.tls.m;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g;
import io.reactivex.q;
import io.reactivex.w;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.bouncycastle.util.Strings;
import ta.a;

public final class s1 extends d {

    /* renamed from: i  reason: collision with root package name */
    public static final String f56712i = "00008881-0000-1000-8000-00805f9b34fb";

    /* renamed from: j  reason: collision with root package name */
    private static final String f56713j = "00008882-0000-1000-8000-00805f9b34fb";

    /* renamed from: k  reason: collision with root package name */
    private static final String f56714k = "00008883-0000-1000-8000-00805f9b34fb";

    /* renamed from: l  reason: collision with root package name */
    private static final int f56715l = 517;

    /* renamed from: m  reason: collision with root package name */
    private static final int f56716m = 5000;

    /* renamed from: n  reason: collision with root package name */
    private static final int f56717n = 8000;

    /* renamed from: o  reason: collision with root package name */
    private static final String f56718o = "NetworkModel";

    /* renamed from: p  reason: collision with root package name */
    private static final String f56719p = "NegotiationComponent";

    /* renamed from: q  reason: collision with root package name */
    private static final String f56720q = "192.168.68.1";

    /* renamed from: r  reason: collision with root package name */
    private static final String f56721r = "default_userpw";

    /* renamed from: s  reason: collision with root package name */
    private static final int f56722s = 30001;

    /* renamed from: t  reason: collision with root package name */
    private static final HashMap<String, Boolean> f56723t = new HashMap<>();

    /* renamed from: a  reason: collision with root package name */
    private final MeshNetworkManager f56724a;

    /* renamed from: b  reason: collision with root package name */
    private final TCDeviceRepository f56725b;

    /* renamed from: c  reason: collision with root package name */
    private final c0 f56726c;

    /* renamed from: d  reason: collision with root package name */
    private final SingleLiveEvent<TDPMeshDevice> f56727d = new SingleLiveEvent<>();

    /* renamed from: e  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f56728e = new SingleLiveEvent<>();

    /* renamed from: f  reason: collision with root package name */
    private final f0<k<NegotiationResult>> f56729f = new f0<>();

    /* renamed from: g  reason: collision with root package name */
    private long f56730g = 0;

    /* renamed from: h  reason: collision with root package name */
    private b f56731h = null;

    protected s1(c cVar) {
        super(cVar);
        com.tplink.cloud.core.repository.b c10 = com.tplink.apps.network.cloud.c.c(cVar.g());
        this.f56724a = (MeshNetworkManager) c10.a(MeshNetworkManager.class);
        this.f56725b = (TCDeviceRepository) c10.a(TCDeviceRepository.class);
        this.f56726c = (c0) t.c(cVar).a(cVar, c0.class);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A0(Throwable th2) throws Exception {
        c cVar;
        NetworkConnectionResult networkConnectionResult;
        boolean z10 = th2 instanceof TMPException;
        if (!((z10 || (th2 instanceof TimeoutException) || (th2 instanceof TPGeneralNetworkException)) && this.appClient.Q())) {
            if (z10 || (th2 instanceof TimeoutException) || h0()) {
                cVar = (c) this.networkContext;
                networkConnectionResult = NetworkConnectionResult.UNREACHABLE;
            } else {
                cVar = (c) this.networkContext;
                networkConnectionResult = NetworkConnectionResult.INTERNET_UNAVAILABLE;
            }
            cVar.j0(networkConnectionResult);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C0(List list, boolean z10, boolean z11, Throwable th2) throws Exception {
        if (a.f(th2)) {
            B0(list, z10, z11);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D0() throws Exception {
        this.f56724a.Q3(((c) this.networkContext).u());
        Z0();
        this.f56725b.t0(((c) this.networkContext).u().v()).ignoreElements().N0(io.reactivex.schedulers.b.d()).J0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List E0() throws Exception {
        return ((c) this.networkContext).u().v();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F0() throws Exception {
        this.f56726c.G0().J0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g G0(List list) throws Exception {
        return ((c) this.networkContext).P2() ? b1() : p1(list).M(new d0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String[] H0(String str) throws Exception {
        String[] split = str.isEmpty() ? new String[]{"", "0"} : str.split("&&");
        n nVar = this.mNetworkDataStoreDAO;
        nVar.Q0(g0() + "&&" + split[1]);
        return split;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean I0(String[] strArr) throws Exception {
        long parseLong = Long.parseLong(strArr[1]);
        return parseLong <= 0 ? Boolean.TRUE : (System.currentTimeMillis() - parseLong) / 3600000 >= 24 ? strArr[0].isEmpty() ? Boolean.TRUE : Boolean.valueOf(!g0().equals(strArr[0])) : Boolean.FALSE;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ AccountModifyParams J0() throws Exception {
        String str;
        String str2;
        TCAccountBean d10 = ((c) this.networkContext).g().d();
        String cloudUserName = d10.getCloudUserName();
        String password = d10.getPassword();
        if (((c) this.networkContext).S0(2)) {
            str2 = ((c) this.networkContext).w0();
            str = ((c) this.networkContext).x0();
        } else {
            String e10 = xd.a.e(cloudUserName);
            str = xd.a.e(password);
            str2 = e10;
        }
        return new AccountModifyParams(str2, str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 K0(Boolean bool) throws Exception {
        return Boolean.TRUE.equals(bool) ? this.mNetworkDataStoreDAO.I() : z.just("");
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String L0(String str) throws Exception {
        String matchTMPLocale = d.matchTMPLocale(Locale.getDefault());
        return Objects.equals(matchTMPLocale, str) ? "" : matchTMPLocale;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g M0(String str) throws Exception {
        if (xd.b.i(str)) {
            return io.reactivex.a.w();
        }
        this.mNetworkDataStoreDAO.a1(str);
        return m1(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N0() throws Exception {
        this.f56724a.Q3(((c) this.networkContext).u());
        Z0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g O0(Throwable th2) throws Exception {
        if (!(th2 instanceof TPGeneralNetworkException) || !(th2.getCause() instanceof CloudException) || ((CloudException) th2.getCause()).getErrCode() != -20580) {
            return io.reactivex.a.T(th2);
        }
        this.f56724a.Q3(((c) this.networkContext).u());
        Z0();
        return io.reactivex.a.w();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P0() throws Exception {
        this.f56724a.Q3(((c) this.networkContext).u());
        Z0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q0(b bVar) throws Exception {
        ((c) this.networkContext).F(Boolean.TRUE);
    }

    private com.tplink.tmp.transport.ble.g R(String str) {
        return new com.tplink.tmp.transport.ble.g(str, f56712i, "00008882-0000-1000-8000-00805f9b34fb", "00008883-0000-1000-8000-00805f9b34fb", f56715l);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R0(boolean z10, String str) throws Exception {
        if (z10) {
            this.f56724a.Q3(((c) this.networkContext).f44351b);
            Z0();
            return;
        }
        s1(str);
    }

    private m S(String str) {
        String b10 = xe.a.b(str.replace(":", ""));
        String g12 = g1("test@tp-link.net");
        m mVar = new m(f56720q, f56722s, str, (String) null, (Network) null);
        mVar.L(g12, "test@tp-link.net", b10, "default_userpw", id.a.f67024u);
        mVar.D(f56712i, "00008882-0000-1000-8000-00805f9b34fb", "00008883-0000-1000-8000-00805f9b34fb", f56715l);
        return mVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S0(boolean z10, b bVar) throws Exception {
        ((c) this.networkContext).F(Boolean.valueOf(z10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ AccountModifyParams T0() throws Exception {
        return new AccountModifyParams(((c) this.networkContext).w0(), (String) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ w U0(AccountModifyParams accountModifyParams) throws Exception {
        return postRequestForSet(r.f56312i0, accountModifyParams, Boolean.class);
    }

    /* access modifiers changed from: private */
    public io.reactivex.a V0(AccountModifyParams accountModifyParams) {
        return postRequestForSet(r.f56300h0, accountModifyParams, Boolean.class).t0();
    }

    private void W() {
        b bVar = this.f56731h;
        if (bVar != null && !bVar.isDisposed()) {
            this.f56731h.dispose();
            this.f56731h = null;
        }
    }

    private z<NegotiationResult> Z() {
        return z.fromCallable(new h0(this)).flatMap(new i0(this));
    }

    private void Z0() {
        this.f56725b.B4(((c) this.networkContext).f44351b.i());
    }

    private z<NegotiationResult> d0() {
        NegotiationParams negotiationParams = new NegotiationParams(((c) this.networkContext).P() ? EnumUserRole.ROLE_OWNER : EnumUserRole.ROLE_USER);
        if (((c) this.networkContext).g().d() != null) {
            negotiationParams.setUsername(ma.d.d(((c) this.networkContext).g().d().getCloudUserName()));
        }
        return postRequestForGet(r.f56263e, negotiationParams, NegotiationResult.class, new r0(this), (ol.g<Throwable>) null, f56719p, this.f56729f).N1();
    }

    private String g0() {
        List<GenericDevice> N = ((c) this.networkContext).u().N();
        StringBuilder sb2 = new StringBuilder();
        for (GenericDevice deviceMac : N) {
            sb2.append(deviceMac.getDeviceMac());
        }
        return xd.a.r(sb2.toString());
    }

    private String g1(String str) {
        if (str == null) {
            return "";
        }
        org.bouncycastle.crypto.digests.e0 e0Var = new org.bouncycastle.crypto.digests.e0();
        byte[] bArr = new byte[e0Var.e()];
        byte[] i10 = Strings.i(str);
        e0Var.update(i10, 0, i10.length);
        e0Var.doFinal(bArr, 0);
        return xd.a.x(bArr);
    }

    private boolean h0() {
        return this.f56725b.isCloudAvailable();
    }

    /* access modifiers changed from: private */
    public boolean l0() {
        return System.currentTimeMillis() - this.f56730g > CoroutineLiveDataKt.f11872a;
    }

    private io.reactivex.a l1() {
        return (!((c) this.networkContext).Q() || !((c) this.networkContext).N5() || (!((c) this.networkContext).G() && this.appClient.T())) ? io.reactivex.a.w() : t1();
    }

    private io.reactivex.a m1(String str) {
        return postRequestForSet(r.f56424s0, new SyncParams(str), Boolean.class).t0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n0(boolean z10, b bVar) throws Exception {
        ((c) this.networkContext).F(Boolean.valueOf(z10));
    }

    private io.reactivex.a n1() {
        c cVar = (c) this.networkContext;
        Objects.requireNonNull(cVar);
        return z.fromCallable(new h1(cVar)).flatMap(new i1(this)).map(new j1()).flatMapCompletable(new l1(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o0() throws Exception {
        this.f56724a.Q3(((c) this.networkContext).u());
        Z0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p0(boolean z10, String str) throws Exception {
        com.tplink.tmp.transport.a aVar;
        AppClient appClient;
        String str2;
        if (z10) {
            appClient = this.appClient;
            str2 = "TLS";
            aVar = S(str);
        } else {
            appClient = this.appClient;
            str2 = e.f58000n;
            aVar = R(str);
        }
        appClient.G0(str2, aVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q0(b bVar) throws Exception {
        this.appClient.A0();
    }

    /* access modifiers changed from: private */
    /* renamed from: r1 */
    public void B0(List<String> list, boolean z10, boolean z11) {
        if (z10 || z11) {
            this.f56724a.Q3(((c) this.networkContext).u());
            Z0();
            return;
        }
        for (String s12 : list) {
            s1(s12);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s0() throws Exception {
        ArrayList arrayList = new ArrayList();
        arrayList.add(k1().d1());
        arrayList.add(n1().d1());
        arrayList.add(l1().d1());
        this.f56731h = z.timer(8000, TimeUnit.MILLISECONDS, io.reactivex.schedulers.b.d()).flatMap(new m1(arrayList)).subscribe();
    }

    private void s1(String str) {
        ((c) this.networkContext).a0(str);
        this.f56725b.A4(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t0() throws Exception {
        if (!((c) this.networkContext).I()) {
            z<R> map = this.f56726c.F().map(new r1());
            c cVar = (c) this.networkContext;
            Objects.requireNonNull(cVar);
            map.doOnNext(new e0(cVar)).doOnComplete(new f0(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
        }
    }

    private io.reactivex.a t1() {
        return z.fromCallable(new b1(this)).flatMapMaybe(new c1(this)).ignoreElements();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean u0(Throwable th2) throws Exception {
        return (th2 instanceof TMPException) || ((th2 instanceof AppBusinessV2LayerException) && ((AppBusinessV2LayerException) th2).getErrCode() == -3222);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 v0(Boolean bool) throws Exception {
        k f10 = this.f56729f.f();
        return (Boolean.TRUE.equals(bool) || f10 == null || f10.c() == null) ? d0() : z.just((NegotiationResult) f10.c());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ NegotiationResult w0(NegotiationResult negotiationResult) throws Exception {
        this.f56730g = System.currentTimeMillis();
        ((c) this.networkContext).I9(negotiationResult);
        return negotiationResult;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ List x0(List list, NegotiationResult negotiationResult) throws Exception {
        return list;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0055  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ java.util.List y0(java.lang.Throwable r4) throws java.lang.Exception {
        /*
            r3 = this;
            boolean r0 = r4 instanceof io.reactivex.exceptions.CompositeException
            if (r0 == 0) goto L_0x006b
            java.lang.Throwable r0 = r4.getCause()
            if (r0 == 0) goto L_0x0044
            java.lang.Throwable r0 = r4.getCause()
            java.lang.Throwable r0 = r0.getCause()
            if (r0 == 0) goto L_0x0044
            java.lang.Throwable r0 = r4.getCause()
            java.lang.Throwable r0 = r0.getCause()
            boolean r0 = r0 instanceof com.tplink.apps.network.tmp.exception.TMPException
            if (r0 != 0) goto L_0x0039
            java.lang.Throwable r0 = r4.getCause()
            java.lang.Throwable r0 = r0.getCause()
            boolean r0 = r0 instanceof com.tplink.tmp.transport.TransportLayerException
            if (r0 != 0) goto L_0x0039
            java.lang.Throwable r0 = r4.getCause()
            java.lang.Throwable r0 = r0.getCause()
            boolean r0 = r0 instanceof java.net.UnknownHostException
            if (r0 != 0) goto L_0x0039
            goto L_0x0044
        L_0x0039:
            java.lang.Throwable r4 = r4.getCause()
            java.lang.Throwable r4 = r4.getCause()
            java.lang.RuntimeException r4 = (java.lang.RuntimeException) r4
            throw r4
        L_0x0044:
            r0 = r4
            io.reactivex.exceptions.CompositeException r0 = (io.reactivex.exceptions.CompositeException) r0
            java.util.List r0 = r0.getExceptions()
            java.util.Iterator r0 = r0.iterator()
        L_0x004f:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x006b
            java.lang.Object r1 = r0.next()
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            boolean r2 = r1 instanceof com.tplink.apps.network.tmp.exception.TMPException
            if (r2 != 0) goto L_0x0068
            boolean r2 = r1 instanceof com.tplink.tmp.transport.TransportLayerException
            if (r2 != 0) goto L_0x0068
            boolean r1 = r1 instanceof java.net.UnknownHostException
            if (r1 != 0) goto L_0x0068
            goto L_0x004f
        L_0x0068:
            java.lang.RuntimeException r4 = (java.lang.RuntimeException) r4
            throw r4
        L_0x006b:
            boolean r0 = r4 instanceof java.util.concurrent.TimeoutException
            if (r0 != 0) goto L_0x00a6
            boolean r0 = r4 instanceof java.lang.InterruptedException
            if (r0 != 0) goto L_0x00a3
            boolean r0 = r4 instanceof com.tplink.apps.network.tmp.exception.TMPException
            if (r0 != 0) goto L_0x00a0
            boolean r0 = r4 instanceof com.tplink.tmp.transport.TransportLayerException
            if (r0 != 0) goto L_0x00a0
            boolean r0 = r4 instanceof com.tplink.tmp.business.v2.AppBusinessV2LayerException
            if (r0 == 0) goto L_0x008b
            com.tplink.tmp.business.v2.AppBusinessV2LayerException r4 = (com.tplink.tmp.business.v2.AppBusinessV2LayerException) r4
            int r0 = r4.getErrCode()
            r1 = -3222(0xfffffffffffff36a, float:NaN)
            if (r0 != r1) goto L_0x008a
            goto L_0x008b
        L_0x008a:
            throw r4
        L_0x008b:
            com.tplink.libtpnetwork.mesh.repository.c0 r4 = r3.f56726c
            java.util.List r4 = r4.a0()
            if (r4 == 0) goto L_0x009a
            com.tplink.libtpnetwork.mesh.repository.c0 r4 = r3.f56726c
            java.util.List r4 = r4.a0()
            goto L_0x009f
        L_0x009a:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
        L_0x009f:
            return r4
        L_0x00a0:
            java.lang.RuntimeException r4 = (java.lang.RuntimeException) r4
            throw r4
        L_0x00a3:
            java.lang.InterruptedException r4 = (java.lang.InterruptedException) r4
            throw r4
        L_0x00a6:
            java.util.concurrent.TimeoutException r4 = (java.util.concurrent.TimeoutException) r4
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.repository.s1.y0(java.lang.Throwable):java.util.List");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z0() throws Exception {
        c cVar;
        NetworkConnectionResult networkConnectionResult;
        if (isTMPAvailable()) {
            cVar = (c) this.networkContext;
            networkConnectionResult = NetworkConnectionResult.CONNECTED;
        } else if (h0()) {
            cVar = (c) this.networkContext;
            networkConnectionResult = NetworkConnectionResult.UNREACHABLE;
        } else {
            cVar = (c) this.networkContext;
            networkConnectionResult = NetworkConnectionResult.INTERNET_UNAVAILABLE;
        }
        cVar.j0(networkConnectionResult);
    }

    public io.reactivex.a O(List<String> list) {
        return this.f56725b.o(list).M(new z0(this));
    }

    public io.reactivex.a P(List<String> list, boolean z10) {
        return O(list).R(new g0(this, z10));
    }

    public io.reactivex.a Q(String str, boolean z10) {
        return io.reactivex.a.V(new s0(this, z10, str)).R(new t0(this));
    }

    public Boolean T() {
        if (this.appClient.S() || !((c) this.networkContext).o0()) {
            return null;
        }
        return Boolean.valueOf(this.appClient.V());
    }

    public boolean U(String str) {
        for (GenericNetwork K : this.f56724a.b3()) {
            if (Objects.equals(K.K(), str)) {
                return false;
            }
        }
        return true;
    }

    public void V() {
        this.f56727d.n(null);
    }

    public io.reactivex.a W0(Context context) {
        return this.f56724a.O3(context).M(new y0(this)).O(new a1(this));
    }

    public void X() {
        this.appClient.I();
        this.appClient.B0((AppClient.a) null);
        this.appClient.D0((AppClient.c) null);
        com.tplink.apps.network.tmp.z.a(this.networkContext);
    }

    @NonNull
    public z<List<TmpGenericDevice>> X0() {
        return z.zip(this.f56726c.G(), Z(), new u0()).onErrorReturn(new v0(this)).map(new r1());
    }

    public io.reactivex.a Y() {
        return d0().ignoreElements().M(new w0(this)).t0(new x0());
    }

    public z<NegotiationResult> Y0() {
        return d0();
    }

    public TCMeshDeviceBean a0() {
        return ((c) this.networkContext).t0(this.f56725b.x4());
    }

    public io.reactivex.a a1(List<String> list, boolean z10, boolean z11) {
        return this.f56726c.H0(list, z10, z11).M(new n1(this, list, z10, z11)).O(new o1(this, list, z10, z11));
    }

    public String b0() {
        if (!((c) this.networkContext).Y8()) {
            return null;
        }
        String str = ((c) this.networkContext).B() + ((c) this.networkContext).B0();
        if (!this.mNetworkDataStoreDAO.h0(str)) {
            return null;
        }
        this.mNetworkDataStoreDAO.T0(str);
        return str;
    }

    public io.reactivex.a b1() {
        return this.f56726c.I0().M(new j0(this));
    }

    public LiveData<TDPMeshDevice> c0() {
        return this.f56727d;
    }

    public io.reactivex.a c1() {
        return z.fromCallable(new p1(this)).flatMapCompletable(new q1(this)).N0(io.reactivex.schedulers.b.d());
    }

    public void d1(boolean z10) {
        this.mNetworkDataStoreDAO.H0(((c) this.networkContext).z(), z10);
    }

    public LiveData<k<NegotiationResult>> e0() {
        return this.f56729f;
    }

    public void e1(boolean z10) {
        f56723t.put(((c) this.networkContext).z(), Boolean.valueOf(z10));
    }

    public LiveData<Boolean> f0() {
        return this.f56728e;
    }

    public void f1() {
        this.mNetworkDataStoreDAO.c1();
    }

    /* access modifiers changed from: protected */
    public String getModuleTag() {
        return f56718o;
    }

    public z<Boolean> h1() {
        return this.mNetworkDataStoreDAO.z().map(new p0(this)).map(new q0(this));
    }

    public z<Boolean> i0() {
        return this.mNetworkDataStoreDAO.e0(((c) this.networkContext).z());
    }

    public z<Boolean> i1() {
        return this.mNetworkDataStoreDAO.L();
    }

    public boolean j0() {
        Boolean bool = f56723t.get(((c) this.networkContext).z());
        return bool == null || bool.booleanValue();
    }

    public z<TDPMeshDevice> j1() {
        z<TDPMeshDevice> Y3 = this.f56724a.Y3();
        SingleLiveEvent<TDPMeshDevice> singleLiveEvent = this.f56727d;
        Objects.requireNonNull(singleLiveEvent);
        return Y3.doOnNext(new k1(singleLiveEvent));
    }

    public boolean k0() {
        boolean z10 = ((c) this.networkContext).Y3() && (((c) this.networkContext).v1() || ((c) this.networkContext).h1() || ((c) this.networkContext).q1() || ((c) this.networkContext).j1() || ((c) this.networkContext).i4()) && this.mAppDataStoreDAO.p0();
        if (z10) {
            this.mAppDataStoreDAO.n1(false);
        }
        return z10;
    }

    @NonNull
    public io.reactivex.a k1() {
        if (!((c) this.networkContext).P()) {
            return io.reactivex.a.w();
        }
        ArrayList arrayList = new ArrayList(2);
        if (((c) this.networkContext).R0()) {
            arrayList.add(z.fromCallable(new d1(this)).flatMapCompletable(new e1(this)));
        }
        return io.reactivex.a.m0(arrayList);
    }

    public boolean m0() {
        return ((c) this.networkContext).B9(this.f56725b.x4());
    }

    public io.reactivex.a o1(String str) {
        return this.f56726c.R0(str).M(new m0(this)).u0(new n0(this));
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        V();
        W();
    }

    public io.reactivex.a p1(List<String> list) {
        return this.f56725b.t0(list).ignoreElements().M(new f1(this)).R(new g1(this));
    }

    /* access modifiers changed from: protected */
    public void preloadCacheData() {
        super.preloadCacheData();
        q<ResultType> loadFromDatabase = loadFromDatabase(f56719p, NegotiationResult.class);
        c cVar = (c) this.networkContext;
        Objects.requireNonNull(cVar);
        loadFromDatabase.V(new o0(cVar)).S0().t0().J0();
    }

    public io.reactivex.a q1(String str, String str2, boolean z10) {
        return this.f56725b.U(str, str2).M(new k0(this, z10, str2)).R(new l0(this, z10));
    }

    public void u1() {
        n nVar = this.mNetworkDataStoreDAO;
        nVar.Q0(g0() + "&&" + System.currentTimeMillis());
    }
}
