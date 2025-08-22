package com.tplink.libtpnetwork.mesh.global;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.cloud.c;
import com.tplink.apps.network.manager.GenericNetworkManager;
import com.tplink.apps.network.manager.exception.NetworkConnectException;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.apps.network.manager.repo.k1;
import com.tplink.apps.network.manager.repo.r1;
import com.tplink.apps.network.manager.repo.s1;
import com.tplink.apps.network.tdp.bean.TDPGenericDevice;
import com.tplink.apps.network.tdp.bean.TDPMeshDevice;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.libtpnetwork.cloud.CloudDataStore;
import com.tplink.libtpnetwork.cloud.basic.repository.AbstractStoreCloudRepository;
import com.tplink.libtpnetwork.cloud.basic.repository.TCAccountRepository;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.tpm5.component.analysis.a;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import mb.d;
import ol.g;
import td.a;

public final class MeshNetworkManager extends AbstractStoreCloudRepository implements s1, GenericNetworkManager.b {

    /* renamed from: g  reason: collision with root package name */
    private static final String f56186g = "MeshNetworkManager";

    /* renamed from: h  reason: collision with root package name */
    private static final long f56187h = 3;

    /* renamed from: e  reason: collision with root package name */
    private final GenericNetworkManager f56188e;

    /* renamed from: f  reason: collision with root package name */
    private long f56189f;

    public MeshNetworkManager(d dVar) {
        super(dVar);
        GenericNetworkManager genericNetworkManager = new GenericNetworkManager(dVar, new CloudDataStore(dVar), e0.f56207d, new TopoNetworkCloudRepository(dVar), new r1(), this);
        this.f56188e = genericNetworkManager;
        genericNetworkManager.h6(this);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ List A3(Map map) throws Exception {
        if (!map.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (TDPGenericDevice tDPGenericDevice : map.values()) {
                if (tDPGenericDevice instanceof TDPMeshDevice) {
                    arrayList.add((TDPMeshDevice) tDPGenericDevice);
                }
            }
            if (!arrayList.isEmpty()) {
                a.c("startIspDeviceScan from tdp cache");
                return arrayList;
            }
            throw new TimeoutException();
        }
        throw new TimeoutException();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ List C3(TDPMeshDevice tDPMeshDevice) throws Exception {
        ArrayList arrayList = new ArrayList();
        arrayList.add(tDPMeshDevice);
        return arrayList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 D3(Throwable th2) throws Exception {
        if (th2 instanceof TimeoutException) {
            a.c("startIspDeviceScan from tdp scan");
            return R3(this.f55999a.p().get()).doOnError(new f()).map(new g());
        }
        a.c("startIspDeviceScan error!!!");
        return z.empty();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 E3(List list) throws Exception {
        String C = U2() == null ? "" : U2().C();
        TCAccountRepository tCAccountRepository = (TCAccountRepository) c.a(this.mAccountContext, TCAccountRepository.class);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            TDPMeshDevice tDPMeshDevice = (TDPMeshDevice) it2.next();
            if (tCAccountRepository.n5(tDPMeshDevice.getDeviceIdMd5()) && !C.equals(tDPMeshDevice.getDeviceIdMd5())) {
                a.c("startIspDeviceScan done!!!");
                return z.just(tDPMeshDevice);
            }
        }
        a.c("startIspDeviceScan empty!!!");
        return z.empty();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F3(String str, b bVar) throws Exception {
        TCAccountBean d10 = this.mAccountContext.d();
        d10.setPassword(str);
        this.mAccountContext.k(d10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G3(String str, String str2) throws Exception {
        if (!xd.b.a(str2, str)) {
            this.f55999a.R0(str);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H3(String str) throws Exception {
        this.f55999a.o().subscribeOn(io.reactivex.schedulers.b.d()).doOnNext(new c(this, str)).subscribe();
    }

    private void I2(k<Integer> kVar) {
        Throwable d10 = kVar.d();
        if (d10 != null) {
            a.h(f56186g, d10, "", new Object[0]);
        }
        if (kVar.h()) {
            this.f56189f = System.currentTimeMillis();
            return;
        }
        long currentTimeMillis = System.currentTimeMillis() - this.f56189f;
        boolean isCloudAvailable = isCloudAvailable();
        com.google.gson.k kVar2 = new com.google.gson.k();
        kVar2.S("cloud_reachable", Boolean.valueOf(isCloudAvailable));
        kVar2.V("login_time", Long.valueOf(currentTimeMillis));
        kVar2.W("login_result", ta.a.e(d10));
        if (U2() != null) {
            String D = U2().D();
            String z10 = U2().z();
            kVar2.W("userId", D);
            kVar2.W("networkId", z10);
        }
        sk.c.k().v(a.b.f59265b, a.C0470a.f59171n, rd.b.a().y(kVar2));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void t3(g gVar, b bVar) throws Exception {
        if (gVar != null) {
            gVar.accept(bVar);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean u3(Boolean bool) throws Exception {
        return !bool.booleanValue();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean v3(Boolean bool) throws Exception {
        this.f56000b.P();
        return Boolean.TRUE;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ k x3(k kVar) throws Exception {
        return kVar.c() instanceof com.tplink.libtpnetwork.mesh.context.c ? k.m((com.tplink.libtpnetwork.mesh.context.c) kVar.c()) : k.a(null, kVar.d());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y3() throws Exception {
        t.b(T2());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ com.tplink.libtpnetwork.mesh.context.c z3(com.tplink.apps.network.manager.context.a aVar) throws Exception {
        if (aVar instanceof com.tplink.libtpnetwork.mesh.context.c) {
            return (com.tplink.libtpnetwork.mesh.context.c) aVar;
        }
        throw new NetworkConnectException();
    }

    public io.reactivex.a H2(List<String> list) {
        com.tplink.libtpnetwork.mesh.context.c T2 = T2();
        return T2 == null ? io.reactivex.a.w() : ((com.tplink.libtpnetwork.mesh.repository.s1) t.a(T2, com.tplink.libtpnetwork.mesh.repository.s1.class)).P(list, true);
    }

    public io.reactivex.a I3(com.tplink.libtpnetwork.mesh.context.c cVar) {
        return this.f56188e.l(cVar).c();
    }

    public io.reactivex.a J2(com.tplink.libtpnetwork.mesh.context.c cVar, g<b> gVar) {
        return P2(cVar).R(new l(gVar)).N0(io.reactivex.android.schedulers.a.c());
    }

    public z<k<com.tplink.libtpnetwork.mesh.context.c>> J3(Application application, String str, String str2, int i10) {
        return this.f56188e.n5(application, str, str2, i10).map(new m());
    }

    public z<Boolean> K2() {
        return this.f56000b.v().filter(new d()).map(new e(this)).subscribeOn(io.reactivex.schedulers.b.d());
    }

    public io.reactivex.a K3(Context context, TCAccountBean tCAccountBean, ba.a aVar, boolean z10) {
        return this.f56188e.q5(context, new com.tplink.apps.network.manager.model.a(tCAccountBean, (String) null, z10, aVar, new a()));
    }

    public void L0(@NonNull k<Integer> kVar) {
        I2(kVar);
    }

    public void L2() {
        this.f56188e.l4();
    }

    public io.reactivex.a L3() {
        return io.reactivex.a.V(new i(this)).l(this.f56188e.v5());
    }

    public void M2() {
        this.f56188e.m4();
    }

    public z<com.tplink.libtpnetwork.mesh.context.c> M3(Context context, String str, String str2) {
        return this.f56188e.L5(context, new com.tplink.apps.network.manager.model.a((TCAccountBean) null, (String) null, d2(), (ba.a) null, new a()), str, str2).map(new h());
    }

    public io.reactivex.a N2(Context context, String str) {
        return this.f56188e.B4(context, str);
    }

    public io.reactivex.a N3(Context context) {
        return this.f56188e.P5(context);
    }

    @NonNull
    public com.tplink.apps.network.manager.context.a O0(@NonNull d dVar, @NonNull GenericNetwork genericNetwork) {
        return new com.tplink.libtpnetwork.mesh.context.c(dVar, genericNetwork);
    }

    public void O2(boolean z10, boolean z11) {
        this.f55999a.f(z10);
        this.f55999a.X0(z11);
    }

    public io.reactivex.a O3(Context context) {
        return this.f56188e.Y5(context, new com.tplink.apps.network.manager.model.a(Q2(), (String) null, d2(), (ba.a) null, new a()));
    }

    public io.reactivex.a P2(com.tplink.apps.network.manager.context.a aVar) {
        return this.f56188e.I4(aVar);
    }

    public void P3(String str) {
        this.f56188e.c6(str);
    }

    public TCAccountBean Q2() {
        return this.mAccountContext.d();
    }

    public void Q3(GenericNetwork genericNetwork) {
        this.f56188e.d6(genericNetwork);
    }

    public com.tplink.apps.network.manager.context.a R2(String str) {
        return this.f56188e.V4(str);
    }

    public z<TDPMeshDevice> R3(Context context) {
        Class<TDPMeshDevice> cls = TDPMeshDevice.class;
        return this.f56188e.g6(context).filter(new j(cls)).cast(cls);
    }

    public LiveData<Boolean> S2() {
        return this.f56188e.W4();
    }

    public void S3() {
        this.f55999a.Q0();
    }

    public com.tplink.libtpnetwork.mesh.context.c T2() {
        com.tplink.apps.network.manager.context.a X4 = this.f56188e.X4();
        if (X4 instanceof com.tplink.libtpnetwork.mesh.context.c) {
            return (com.tplink.libtpnetwork.mesh.context.c) X4;
        }
        return null;
    }

    public void T3() {
        this.f55999a.e1();
    }

    public com.tplink.apps.network.manager.context.a U2() {
        return this.f56188e.X4();
    }

    public void U3() {
        this.f55999a.f1();
    }

    public boolean V2() {
        return this.f55999a.u();
    }

    public void V3() {
        this.f55999a.g1();
    }

    public z<Boolean> W2() {
        return this.f55999a.v();
    }

    public String W3(GenericNetwork genericNetwork) {
        return this.f56188e.i6(genericNetwork);
    }

    public LiveData<Boolean> X2() {
        return this.f56188e.U4();
    }

    public void X3(int i10) {
        this.f55999a.F1(i10);
    }

    public z<Map<String, TDPGenericDevice>> Y2() {
        return this.f56188e.Y4();
    }

    public z<TDPMeshDevice> Y3() {
        return Y2().timeout(3, TimeUnit.SECONDS).map(new n()).onErrorResumeNext(new o(this)).flatMap(new p(this)).subscribeOn(io.reactivex.schedulers.b.d());
    }

    public com.tplink.libtpnetwork.mesh.context.c Z2(String str) {
        com.tplink.apps.network.manager.context.a e52 = this.f56188e.e5(str);
        if (e52 instanceof com.tplink.libtpnetwork.mesh.context.c) {
            return (com.tplink.libtpnetwork.mesh.context.c) e52;
        }
        return null;
    }

    public io.reactivex.a Z3() {
        return this.f56188e.k6();
    }

    public com.tplink.apps.network.manager.context.a a3(String str) {
        return this.f56188e.e5(str);
    }

    public io.reactivex.a a4(String str) {
        com.tplink.apps.network.manager.context.a U2 = U2();
        return U2 instanceof com.tplink.libtpnetwork.mesh.context.c ? ((com.tplink.libtpnetwork.mesh.repository.s1) t.a((com.tplink.libtpnetwork.mesh.context.c) U2, com.tplink.libtpnetwork.mesh.repository.s1.class)).k1().R(new k(this, str)) : io.reactivex.a.w();
    }

    public List<GenericNetwork> b3() {
        return this.f56188e.g5();
    }

    public io.reactivex.a b4(List<String> list) {
        com.tplink.libtpnetwork.mesh.context.c T2 = T2();
        return T2 == null ? io.reactivex.a.w() : ((com.tplink.libtpnetwork.mesh.repository.s1) t.a(T2, com.tplink.libtpnetwork.mesh.repository.s1.class)).p1(list);
    }

    public z<String> c3() {
        return this.f55999a.M();
    }

    /* JADX WARNING: Removed duplicated region for block: B:7:0x001f  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0030  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String c4() {
        /*
            r3 = this;
            com.tplink.apps.network.manager.GenericNetworkManager r0 = r3.f56188e
            com.tplink.apps.network.manager.context.a r0 = r0.X4()
            boolean r1 = r0 instanceof com.tplink.libtpnetwork.mesh.context.c
            r2 = 0
            if (r1 == 0) goto L_0x001c
            com.tplink.libtpnetwork.mesh.context.c r0 = (com.tplink.libtpnetwork.mesh.context.c) r0
            com.tplink.libtpnetwork.mesh.repository.bo.negotiation.ProviderExtraBean r1 = r0.y0()
            if (r1 == 0) goto L_0x001c
            com.tplink.libtpnetwork.mesh.repository.bo.negotiation.ProviderExtraBean r0 = r0.y0()
            java.lang.String r0 = r0.getProvider()
            goto L_0x001d
        L_0x001c:
            r0 = r2
        L_0x001d:
            if (r0 == 0) goto L_0x0030
            io.reactivex.z r1 = io.reactivex.z.just(r0)
            com.tplink.libtpnetwork.mesh.global.b r2 = new com.tplink.libtpnetwork.mesh.global.b
            r2.<init>(r3)
            io.reactivex.z r1 = r1.doOnNext(r2)
            r1.subscribe()
            goto L_0x0035
        L_0x0030:
            com.tplink.libtpnetwork.persistence.datastore.AppDataStoreDAO r1 = r3.f55999a
            r1.R0(r2)
        L_0x0035:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.global.MeshNetworkManager.c4():java.lang.String");
    }

    public boolean d2() {
        return this.f56188e.d2();
    }

    public String d3(String str) {
        GenericDevice genericDevice;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        for (GenericNetwork next : b3()) {
            if (next == null) {
                genericDevice = null;
                continue;
            } else {
                genericDevice = next.g(str);
                continue;
            }
            if (genericDevice != null) {
                return xd.a.r(genericDevice.getGroupId() + str);
            }
        }
        return "";
    }

    public z<Integer> e3() {
        return this.f55999a.T();
    }

    public boolean f3() {
        return this.f56188e.k5();
    }

    public boolean g3() {
        return this.f55999a.a0();
    }

    public boolean h3() {
        for (com.tplink.apps.network.manager.context.a next : this.f56188e.f5()) {
            if (next instanceof com.tplink.libtpnetwork.mesh.context.c) {
                com.tplink.libtpnetwork.mesh.context.c cVar = (com.tplink.libtpnetwork.mesh.context.c) next;
                if (cVar.M1() && cVar.h6()) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean i3() {
        for (com.tplink.apps.network.manager.context.a next : this.f56188e.f5()) {
            if (next instanceof com.tplink.libtpnetwork.mesh.context.c) {
                com.tplink.libtpnetwork.mesh.context.c cVar = (com.tplink.libtpnetwork.mesh.context.c) next;
                if (cVar.e4() || cVar.d4()) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean j3() {
        for (com.tplink.apps.network.manager.context.a next : this.f56188e.f5()) {
            if ((next instanceof com.tplink.libtpnetwork.mesh.context.c) && ((com.tplink.libtpnetwork.mesh.context.c) next).m7()) {
                return true;
            }
        }
        return false;
    }

    public boolean k3() {
        boolean b02 = this.f55999a.b0();
        if (b02) {
            this.f55999a.W0();
        }
        return b02;
    }

    @NonNull
    public k1 l(@NonNull com.tplink.apps.network.manager.context.a aVar) {
        if (aVar instanceof com.tplink.libtpnetwork.mesh.context.c) {
            return new TopoNetworkActivityRepository((com.tplink.libtpnetwork.mesh.context.c) aVar, this.f56188e);
        }
        throw new UnsupportedOperationException("NetworkClientContext UnsupportedOperationException");
    }

    public boolean l3() {
        return this.f55999a.h0();
    }

    public Boolean m3() {
        return this.f55999a.j0();
    }

    public z<Boolean> n3() {
        return this.f55999a.k0();
    }

    public Boolean o3() {
        return this.f55999a.l0();
    }

    public boolean p3() {
        int J = this.f55999a.J();
        return J == 0 || 1 == J;
    }

    public z<Boolean> q3() {
        return this.f55999a.o().flatMap(new q());
    }

    public boolean r3() {
        return this.f56188e.l5();
    }

    public boolean s3() {
        return this.f56188e.m5();
    }
}
