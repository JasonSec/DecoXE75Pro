package com.tplink.tpm5.component.smart.tss.repository;

import com.tplink.apps.data.iot.onboarding.model.DeviceIotTssBean;
import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.apps.data.tss.model.TssNetworkBean;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.device.params.DeviceTSSV2ProvisioneeNotifyParams;
import com.tplink.cloud.bean.device.result.DeviceTSSV2NotifyListResult;
import com.tplink.cloud.repository.e;
import com.tplink.cloud.repository.f;
import com.tplink.libtpnetwork.cloud.basic.repository.AbstractStoreCloudRepository;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository;
import com.tplink.tpm5.component.smart.tss.di.TssModule;
import com.tplink.tpm5.component.smart.tss.utils.TPResUpdateUtils;
import gm.l;
import io.reactivex.disposables.a;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import mb.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yf.b;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010=\u001a\u00020<¢\u0006\u0004\b>\u0010?J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\n\u001a\u00020\u0006H\u0002J\b\u0010\f\u001a\u00020\u000bH\u0002J\"\u0010\u0012\u001a\u00020\u00062\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\rH\u0002J\b\u0010\u0013\u001a\u00020\u000eH\u0002J\b\u0010\u0014\u001a\u00020\u000bH\u0002J\u0010\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000eH\u0002J\u0006\u0010\u0018\u001a\u00020\u0017J \u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0\u001c2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019J$\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u00192\u0006\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u000bJ\u0018\u0010%\u001a\u0004\u0018\u00010#2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u000eJ\u0006\u0010&\u001a\u00020\u0006J\u0006\u0010'\u001a\u00020\u0006J$\u0010+\u001a\u00020\u00062\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u00192\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fJ\u000e\u0010,\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u000eR$\u00101\u001a\u0012\u0012\u0004\u0012\u00020\u000e0-j\b\u0012\u0004\u0012\u00020\u000e`.8\u0002X\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00105\u001a\u0002028\u0002X\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00107\u001a\u0002028\u0002X\u0004¢\u0006\u0006\n\u0004\b6\u00104R\u0014\u0010;\u001a\u0002088\u0002X\u0004¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006@"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/repository/TssAccountRepository;", "Lcom/tplink/libtpnetwork/cloud/basic/repository/AbstractStoreCloudRepository;", "Lcom/tplink/libtpnetwork/mesh/context/c;", "meshNetworkContext", "Lcom/tplink/apps/data/tss/repository/f;", "K2", "Lkotlin/d1;", "N2", "P2", "E2", "G2", "", "T2", "", "", "", "Lcom/tplink/apps/data/tss/model/TssDeviceBean;", "categoryMap", "Z2", "I2", "V2", "brandType", "W2", "Lcom/tplink/apps/data/tss/repository/c;", "J2", "", "Lcom/tplink/cloud/bean/device/params/DeviceTSSV2ProvisioneeNotifyParams;", "params", "Lio/reactivex/z;", "Lcom/tplink/cloud/bean/common/CloudResult;", "Lcom/tplink/cloud/bean/device/result/DeviceTSSV2NotifyListResult;", "X2", "mac", "systemMode", "gateway", "Lcom/tplink/apps/data/tss/model/TssNetworkBean;", "M2", "L2", "C2", "a3", "Lcom/tplink/apps/data/iot/onboarding/model/DeviceIotTssBean;", "currentResult", "iotDevices", "D2", "Y2", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "e", "Ljava/util/HashSet;", "tssTriggerSet", "Lio/reactivex/disposables/a;", "f", "Lio/reactivex/disposables/a;", "tssCloudCompositeDisposable", "g", "tssLocalCompositeDisposable", "Lcom/tplink/tpm5/component/smart/tss/repository/b;", "h", "Lcom/tplink/tpm5/component/smart/tss/repository/b;", "tssCloudRepository", "Lmb/d;", "accountContext", "<init>", "(Lmb/d;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TssAccountRepository extends AbstractStoreCloudRepository {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final HashSet<String> f79395e = new HashSet<>();
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final a f79396f = new a();
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final a f79397g = new a();
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final b f79398h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TssAccountRepository(@NotNull d dVar) {
        super(dVar);
        f0.p(dVar, "accountContext");
        b m10 = b.m();
        f0.o(m10, "getInstance()");
        e a10 = f.a(dVar, MeshNetworkManager.class);
        f0.o(a10, "create(accountContext, M…tworkManager::class.java)");
        Object m11 = dVar.h().m(lb.f.class);
        f0.o(m11, "accountContext.cloudClie…(DeviceV2Api::class.java)");
        this.f79398h = new b(m10, (MeshNetworkManager) a10, dVar, (lb.f) m11);
    }

    private final void E2(c cVar) {
        if (!W2("Deco")) {
            this.f79397g.e();
            this.f79397g.b(((MeshTssRepository) t.a(cVar, MeshTssRepository.class)).f().doOnNext(new g(new TssAccountRepository$getDecoTssV1Result$1(cVar))).subscribeOn(io.reactivex.schedulers.b.d()).subscribe());
        }
    }

    /* access modifiers changed from: private */
    public static final void F2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void G2() {
        if (!W2("Tapo")) {
            this.f79396f.e();
            this.f79396f.b(this.f79398h.n().doOnNext(new i(new TssAccountRepository$getIotTssV1Result$1(this))).subscribeOn(io.reactivex.schedulers.b.d()).subscribe());
        }
    }

    /* access modifiers changed from: private */
    public static final void H2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final String I2() {
        MeshNetworkManager meshNetworkManager = (MeshNetworkManager) f.a(this.mAccountContext, MeshNetworkManager.class);
        if (!meshNetworkManager.b3().isEmpty() && meshNetworkManager.T2() != null) {
            return meshNetworkManager.T2().C();
        }
        String cloudUserName = this.mAccountContext.d().getCloudUserName();
        f0.o(cloudUserName, "{\n            mAccountCo…t.cloudUserName\n        }");
        return cloudUserName;
    }

    /* access modifiers changed from: private */
    public final com.tplink.apps.data.tss.repository.f K2(c cVar) {
        return TssModule.f79380a.b(cVar);
    }

    private final void N2() {
        if (!V2()) {
            this.f79396f.e();
            this.f79396f.b(this.f79398h.n().doOnNext(new m(new TssAccountRepository$getTssV2CloudData$1(this))).subscribeOn(io.reactivex.schedulers.b.d()).subscribe());
        }
    }

    /* access modifiers changed from: private */
    public static final void O2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void P2(c cVar) {
        if (!V2()) {
            this.f79397g.e();
            this.f79397g.b(this.f79398h.n().flatMap(new j(new TssAccountRepository$getTssV2CloudOrLocalData$1(this, cVar))).onErrorResumeNext(new k(new TssAccountRepository$getTssV2CloudOrLocalData$2(this, cVar))).doOnNext(new l(new TssAccountRepository$getTssV2CloudOrLocalData$3(this))).subscribeOn(io.reactivex.schedulers.b.d()).subscribe());
        }
    }

    /* access modifiers changed from: private */
    public static final e0 Q2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 R2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void S2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final boolean T2() {
        MeshNetworkManager meshNetworkManager = (MeshNetworkManager) f.a(this.mAccountContext, MeshNetworkManager.class);
        if (meshNetworkManager.b3().isEmpty() || meshNetworkManager.T2() == null) {
            return true;
        }
        c T2 = meshNetworkManager.T2();
        MeshWirelessRepository meshWirelessRepository = (MeshWirelessRepository) t.a(T2, MeshWirelessRepository.class);
        Boolean v02 = meshWirelessRepository.v0();
        if (v02 != null) {
            return v02.booleanValue();
        }
        meshWirelessRepository.n0().doOnComplete(new h(meshWirelessRepository, T2, this)).subscribe();
        return false;
    }

    /* access modifiers changed from: private */
    public static final void U2(MeshWirelessRepository meshWirelessRepository, c cVar, TssAccountRepository tssAccountRepository) {
        f0.p(tssAccountRepository, "this$0");
        if (!f0.g(meshWirelessRepository.v0(), Boolean.TRUE)) {
            return;
        }
        if (cVar.I5()) {
            f0.o(cVar, "networkContext");
            tssAccountRepository.P2(cVar);
            return;
        }
        tssAccountRepository.G2();
    }

    private final boolean V2() {
        return W2("Deco") && W2("Tapo") && W2("Archer") && W2("Aginet");
    }

    private final boolean W2(String str) {
        HashSet<String> hashSet = this.f79395e;
        return hashSet.contains(I2() + str);
    }

    /* access modifiers changed from: private */
    public final void Z2(Map<String, ? extends List<TssDeviceBean>> map) {
        List list = (List) map.get("Deco");
        boolean z10 = false;
        if (!W2("Deco")) {
            Collection collection = list;
            if (!(collection == null || collection.isEmpty())) {
                td.a.c("## showTssDeviceNotification BrandType.DECO");
                b.m().n(new yf.a(yf.e.E, list), yf.e.f68375e0);
            }
        }
        List list2 = (List) map.get("Tapo");
        if (!W2("Tapo")) {
            Collection collection2 = list2;
            if (!(collection2 == null || collection2.isEmpty()) && T2()) {
                td.a.c("## showTssDeviceNotification BrandType.TAPO");
                TPResUpdateUtils.a(list2);
                b.m().n(new yf.a(yf.e.F, list2), yf.e.f68377f0);
            }
        }
        List list3 = (List) map.get("Archer");
        if (!W2("Archer")) {
            Collection collection3 = list3;
            if (!(collection3 == null || collection3.isEmpty())) {
                td.a.c("## showTssDeviceNotification BrandType.ARCHER");
                TPResUpdateUtils.a(list3);
                b.m().n(new yf.a(yf.e.G, list3), yf.e.f68379g0);
            }
        }
        List list4 = (List) map.get("Aginet");
        if (!W2("Aginet")) {
            Collection collection4 = list4;
            if (collection4 == null || collection4.isEmpty()) {
                z10 = true;
            }
            if (!z10) {
                td.a.c("## showTssDeviceNotification BrandType.AGINET");
                TPResUpdateUtils.a(list4);
                b.m().n(new yf.a(yf.e.H, list3), yf.e.f68381h0);
            }
        }
    }

    public final void C2() {
        this.f79396f.e();
        this.f79397g.e();
    }

    public final void D2(@NotNull List<DeviceIotTssBean> list, @Nullable List<TssDeviceBean> list2) {
        f0.p(list, "currentResult");
        Collection collection = list2;
        if (!(collection == null || collection.isEmpty())) {
            for (TssDeviceBean next : list2) {
                String str = "IoT";
                List<TssNetworkBean> C = this.f79398h.C(next.getDeviceMac(), str, false);
                if (C.isEmpty()) {
                    str = "tssV1";
                    C = this.f79398h.C(next.getDeviceMac(), str, false);
                }
                if (!C.isEmpty()) {
                    list.add(new DeviceIotTssBean(next, C.get(0).getSsid(), str));
                }
            }
        }
    }

    @NotNull
    public final com.tplink.apps.data.tss.repository.c J2() {
        return this.f79398h;
    }

    @Nullable
    public final TssNetworkBean L2(@NotNull c cVar, @NotNull String str) {
        f0.p(cVar, "meshNetworkContext");
        f0.p(str, "mac");
        return K2(cVar).s(str);
    }

    @NotNull
    public final List<TssNetworkBean> M2(@NotNull String str, @NotNull String str2, boolean z10) {
        f0.p(str, "mac");
        f0.p(str2, "systemMode");
        return this.f79398h.C(str, str2, z10);
    }

    @NotNull
    public final z<CloudResult<DeviceTSSV2NotifyListResult>> X2(@NotNull List<DeviceTSSV2ProvisioneeNotifyParams> list) {
        f0.p(list, "params");
        return this.f79398h.a(list);
    }

    public final void Y2(@NotNull String str) {
        f0.p(str, "brandType");
        HashSet<String> hashSet = this.f79395e;
        hashSet.add(I2() + str);
    }

    public final void a3() {
        MeshNetworkManager meshNetworkManager = (MeshNetworkManager) f.a(this.mAccountContext, MeshNetworkManager.class);
        if (meshNetworkManager.T2() == null || meshNetworkManager.b3().isEmpty()) {
            N2();
            return;
        }
        c T2 = meshNetworkManager.T2();
        if (T2.I2() || T2.I5()) {
            f0.o(T2, "meshNetworkContext");
            P2(T2);
            return;
        }
        if (T2.H2()) {
            f0.o(T2, "meshNetworkContext");
            E2(T2);
        }
        if (T2.H5()) {
            G2();
        }
    }
}
