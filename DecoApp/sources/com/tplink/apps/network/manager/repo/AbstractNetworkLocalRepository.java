package com.tplink.apps.network.manager.repo;

import android.content.Context;
import android.net.Network;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.util.ArrayMap;
import com.tplink.apps.extensions.resource.ResourceStatus;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.apps.network.manager.model.f;
import com.tplink.apps.network.tdp.TDPNetworkService;
import com.tplink.apps.network.tdp.bean.TDPGenericDevice;
import com.tplink.libtputility.platform.PlatformUtils;
import gm.l;
import io.reactivex.e0;
import io.reactivex.schedulers.b;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.z;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.t0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b7\u00108J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J2\u0010\u000e\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\b\u0010\f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\tH\u0002J,\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00100\b0\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0002J4\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00150\u00140\u00122\u0018\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00100\b0\u0012H\u0002J`\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\t2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00150\u00142\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00150\u00142\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00150\u0014H\u0002JD\u0010\u001e\u001a\u00020\u00022\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00150\u00142\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00150\u00142\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00150\u0014H\u0002J2\u0010\u001f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00150\u00140\u00120\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0016J,\u0010 \u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00150\u00140\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0016J0\u0010%\u001a\b\u0012\u0004\u0012\u00020\n0\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\t2\b\u0010\"\u001a\u0004\u0018\u00010\t2\u0006\u0010$\u001a\u00020#H\u0016J\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00020\n0\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u001a\u0010'\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b0\u000fH\u0016J\b\u0010(\u001a\u00020\u0002H\u0016J\u000e\u0010*\u001a\b\u0012\u0004\u0012\u00020\t0)H$R\u001a\u0010/\u001a\u00020+8\u0004X\u0004¢\u0006\f\n\u0004\b'\u0010,\u001a\u0004\b-\u0010.R&\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00148\u0004X\u0004¢\u0006\f\n\u0004\b(\u00100\u001a\u0004\b1\u00102R:\u00106\u001a(\u0012$\u0012\"\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n 4*\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b0\b038\u0002X\u0004¢\u0006\u0006\n\u0004\b \u00105¨\u00069"}, d2 = {"Lcom/tplink/apps/network/manager/repo/AbstractNetworkLocalRepository;", "Lcom/tplink/apps/network/manager/repo/l1;", "Lkotlin/d1;", "Y", "Landroid/content/Context;", "context", "", "X", "", "", "Lcom/tplink/apps/network/tdp/bean/TDPGenericDevice;", "tdpDeviceMap", "accountKey", "targetDeviceKey", "C", "Lio/reactivex/z;", "Lcom/tplink/apps/network/manager/model/GenericDevice;", "J", "Lcom/tplink/apps/extensions/resource/k;", "mapResource", "", "Lcom/tplink/apps/network/manager/model/GenericNetwork;", "Q", "genericDevice", "masterDeviceIdMD5", "groupIdMD5", "localNetworkMap", "onlyGroupIdNetworkMap", "onlyMasterDeviceIdNetworkMap", "I", "Z", "f", "c", "wifiSsid", "deviceIdMd5", "", "count", "d", "e", "a", "b", "", "U", "Lcom/tplink/apps/network/tdp/TDPNetworkService;", "Lcom/tplink/apps/network/tdp/TDPNetworkService;", "W", "()Lcom/tplink/apps/network/tdp/TDPNetworkService;", "tdpNetworkService", "Ljava/util/Map;", "V", "()Ljava/util/Map;", "Lio/reactivex/subjects/PublishSubject;", "kotlin.jvm.PlatformType", "Lio/reactivex/subjects/PublishSubject;", "ispDeviceSubject", "<init>", "()V", "manager_release"}, k = 1, mv = {1, 7, 1})
public abstract class AbstractNetworkLocalRepository implements l1 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final TDPNetworkService f44445a = TDPNetworkService.f44820a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, TDPGenericDevice> f44446b = new HashMap();
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final PublishSubject<Map<String, TDPGenericDevice>> f44447c;

    public AbstractNetworkLocalRepository() {
        PublishSubject<Map<String, TDPGenericDevice>> l10 = PublishSubject.l();
        f0.o(l10, "create<Map<String, TDPGenericDevice>>()");
        this.f44447c = l10;
    }

    private final boolean C(Map<String, ? extends TDPGenericDevice> map, String str, String str2) {
        for (TDPGenericDevice tDPGenericDevice : map.values()) {
            if (!tDPGenericDevice.isFactoryDefault() && tDPGenericDevice.isMaster() && tDPGenericDevice.isCloudAccountMatched(str)) {
                if (str2 == null || u.K1(str2, tDPGenericDevice.getDeviceId(), true)) {
                    return true;
                }
            }
        }
        return false;
    }

    static /* synthetic */ boolean D(AbstractNetworkLocalRepository abstractNetworkLocalRepository, Map map, String str, String str2, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 4) != 0) {
                str2 = null;
            }
            return abstractNetworkLocalRepository.C(map, str, str2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: containAccountMasterDevice");
    }

    /* access modifiers changed from: private */
    public static final Boolean E(AbstractNetworkLocalRepository abstractNetworkLocalRepository, Context context) {
        f0.p(abstractNetworkLocalRepository, "this$0");
        f0.p(context, "$context");
        return Boolean.valueOf(abstractNetworkLocalRepository.X(context));
    }

    /* access modifiers changed from: private */
    public static final e0 F(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final boolean G(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    /* access modifiers changed from: private */
    public static final void H(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void I(GenericDevice genericDevice, String str, String str2, Map<String, GenericNetwork> map, Map<String, GenericNetwork> map2, Map<String, GenericNetwork> map3) {
        GenericNetwork genericNetwork;
        boolean z10 = false;
        if (str == null || str.length() == 0) {
            if (str2 == null || str2.length() == 0) {
                genericNetwork = new GenericNetwork((GenericDevice) null, (f) null, 3, (u) null);
                map.put(genericDevice.getDeviceIdMd5(), genericNetwork);
                genericNetwork.e(genericDevice);
            }
        }
        if (str == null || str.length() == 0) {
            z10 = true;
        }
        if (z10) {
            genericNetwork = map2.get(str2);
            if (genericNetwork == null) {
                genericNetwork = new GenericNetwork((GenericDevice) null, (f) null, 3, (u) null);
                f0.m(str2);
                map2.put(str2, genericNetwork);
            }
        } else {
            GenericNetwork genericNetwork2 = map3.get(str);
            if (genericNetwork2 == null) {
                genericNetwork2 = new GenericNetwork((GenericDevice) null, (f) null, 3, (u) null);
                map3.put(str, genericNetwork2);
            }
            genericNetwork = genericNetwork2;
        }
        genericNetwork.e(genericDevice);
    }

    /* access modifiers changed from: private */
    public final z<Map<String, GenericDevice>> J(Context context, String str) {
        z<Map<String, GenericDevice>> map = TDPNetworkService.v0(this.f44445a, context, U(), 0, 0, 0, (String) null, (Network) null, 124, (Object) null).startWith(z.fromCallable(new i0(this))).takeUntil(new t0(new AbstractNetworkLocalRepository$getLocalMeshDevice$2(this, str))).doOnSubscribe(new u0(new AbstractNetworkLocalRepository$getLocalMeshDevice$3(this, str))).doOnNext(new v0(new AbstractNetworkLocalRepository$getLocalMeshDevice$4(this))).doOnComplete(new w0(this)).map(new x0(new AbstractNetworkLocalRepository$getLocalMeshDevice$6(str)));
        f0.o(map, "private fun getLocalMesh…ceMap\n            }\n    }");
        return map;
    }

    /* access modifiers changed from: private */
    public static final Map K(AbstractNetworkLocalRepository abstractNetworkLocalRepository) {
        f0.p(abstractNetworkLocalRepository, "this$0");
        Map<String, TDPGenericDevice> X = abstractNetworkLocalRepository.f44445a.X();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry next : X.entrySet()) {
            if (CollectionsKt___CollectionsKt.R1(abstractNetworkLocalRepository.U(), ((TDPGenericDevice) next.getValue()).getDeviceType())) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        Iterable values = linkedHashMap.values();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(u.u(t0.j(v.Z(values, 10)), 16));
        for (Object next2 : values) {
            linkedHashMap2.put(((TDPGenericDevice) next2).getDeviceId(), next2);
        }
        return linkedHashMap2;
    }

    /* access modifiers changed from: private */
    public static final boolean L(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    /* access modifiers changed from: private */
    public static final void M(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void N(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void O(AbstractNetworkLocalRepository abstractNetworkLocalRepository) {
        f0.p(abstractNetworkLocalRepository, "this$0");
        abstractNetworkLocalRepository.Y();
    }

    /* access modifiers changed from: private */
    public static final Map P(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (Map) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final k<Map<String, GenericNetwork>> Q(k<Map<String, GenericDevice>> kVar) {
        GenericNetwork genericNetwork;
        String str;
        Map<String, GenericDevice> c10 = kVar.c();
        f0.m(c10);
        HashMap hashMap = new HashMap();
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = new ArrayMap();
        for (Map.Entry value : c10.entrySet()) {
            GenericDevice genericDevice = (GenericDevice) value.getValue();
            String masterDeviceIdMD5 = genericDevice.getMasterDeviceIdMD5();
            String groupIdMD5 = genericDevice.getGroupIdMD5();
            GenericNetwork genericNetwork2 = (GenericNetwork) hashMap.get(masterDeviceIdMD5 + groupIdMD5);
            if (genericDevice.isMasterDevice()) {
                genericNetwork = new GenericNetwork(genericDevice, (f) null, 2, (u) null);
                genericNetwork.e(genericDevice);
                str = genericDevice.getDeviceIdMd5() + groupIdMD5;
            } else if (genericNetwork2 != null) {
                genericNetwork2.e(genericDevice);
            } else {
                boolean z10 = false;
                if (!(masterDeviceIdMD5 == null || masterDeviceIdMD5.length() == 0)) {
                    if (groupIdMD5 == null || groupIdMD5.length() == 0) {
                        z10 = true;
                    }
                    if (!z10) {
                        genericNetwork = new GenericNetwork((GenericDevice) null, (f) null, 3, (u) null);
                        genericNetwork.e(genericDevice);
                        str = masterDeviceIdMD5 + groupIdMD5;
                    }
                }
                I(genericDevice, masterDeviceIdMD5, groupIdMD5, hashMap, arrayMap, arrayMap2);
            }
            hashMap.put(str, genericNetwork);
        }
        Z(hashMap, arrayMap, arrayMap2);
        return kVar.e() == ResourceStatus.SUCCESS ? k.f29754e.g(hashMap) : k.f29754e.e(hashMap);
    }

    /* access modifiers changed from: private */
    public static final Boolean R(AbstractNetworkLocalRepository abstractNetworkLocalRepository, Context context) {
        f0.p(abstractNetworkLocalRepository, "this$0");
        f0.p(context, "$context");
        return Boolean.valueOf(abstractNetworkLocalRepository.X(context));
    }

    /* access modifiers changed from: private */
    public static final e0 S(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final k T(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (k) lVar.invoke(obj);
    }

    private final boolean X(Context context) {
        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
        if (wifiManager == null || !wifiManager.isWifiEnabled()) {
            return PlatformUtils.x(context) && PlatformUtils.v(context);
        }
        WifiInfo connectionInfo = wifiManager.getConnectionInfo();
        if (connectionInfo == null || connectionInfo.getNetworkId() == -1) {
            return PlatformUtils.x(context) && PlatformUtils.v(context);
        }
        return true;
    }

    private final void Y() {
        PublishSubject<Map<String, TDPGenericDevice>> publishSubject = this.f44447c;
        Map<String, TDPGenericDevice> map = this.f44446b;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry next : map.entrySet()) {
            if (((TDPGenericDevice) next.getValue()).isFactoryDefault() && ((TDPGenericDevice) next.getValue()).getExtraIsp() != null) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        publishSubject.onNext(linkedHashMap);
    }

    private final void Z(Map<String, GenericNetwork> map, Map<String, GenericNetwork> map2, Map<String, GenericNetwork> map3) {
        for (GenericNetwork next : map.values()) {
            GenericNetwork genericNetwork = (GenericNetwork) t0.k(map2).remove(next.H());
            if (genericNetwork != null) {
                next.d(genericNetwork.j());
            }
            if (next.p() != null) {
                GenericNetwork genericNetwork2 = (GenericNetwork) t0.k(map3).remove(next.w());
                if (genericNetwork2 != null) {
                    next.d(genericNetwork2.j());
                }
            }
        }
        for (GenericNetwork next2 : map2.values()) {
            List<GenericDevice> M = next2.M();
            if (!M.isEmpty()) {
                String deviceIdMd5 = M.get(0).getDeviceIdMd5();
                map.put(deviceIdMd5, next2);
                GenericNetwork remove = map3.remove(deviceIdMd5);
                if (remove != null) {
                    next2.d(remove.j());
                }
            }
        }
        for (GenericNetwork next3 : map3.values()) {
            List<GenericDevice> M2 = next3.M();
            if (!M2.isEmpty()) {
                map.put(M2.get(0).getDeviceIdMd5(), next3);
            }
        }
        map2.clear();
        map3.clear();
    }

    /* access modifiers changed from: private */
    public static final Boolean a0(AbstractNetworkLocalRepository abstractNetworkLocalRepository, Context context) {
        f0.p(abstractNetworkLocalRepository, "this$0");
        f0.p(context, "$context");
        return Boolean.valueOf(abstractNetworkLocalRepository.X(context));
    }

    /* access modifiers changed from: private */
    public static final e0 b0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final k c0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (k) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final Map d0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (Map) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final boolean e0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    /* access modifiers changed from: private */
    public static final void f0(AbstractNetworkLocalRepository abstractNetworkLocalRepository) {
        f0.p(abstractNetworkLocalRepository, "this$0");
        abstractNetworkLocalRepository.Y();
    }

    /* access modifiers changed from: private */
    public static final void g0(AbstractNetworkLocalRepository abstractNetworkLocalRepository, Context context) {
        f0.p(abstractNetworkLocalRepository, "this$0");
        f0.p(context, "$context");
        TDPNetworkService.A1(abstractNetworkLocalRepository.f44445a, context, (Network) null, abstractNetworkLocalRepository.U(), 0, 8, (Object) null);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract List<String> U();

    /* access modifiers changed from: protected */
    @NotNull
    public final Map<String, TDPGenericDevice> V() {
        return this.f44446b;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final TDPNetworkService W() {
        return this.f44445a;
    }

    @NotNull
    public z<Map<String, TDPGenericDevice>> a() {
        z<Map<String, TDPGenericDevice>> take = this.f44447c.take(1);
        f0.o(take, "ispDeviceSubject.take(1)");
        return take;
    }

    public void b() {
        this.f44446b.clear();
    }

    @NotNull
    public z<Map<String, GenericNetwork>> c(@NotNull Context context, @Nullable String str) {
        f0.p(context, "context");
        z<Map<String, GenericNetwork>> subscribeOn = z.fromCallable(new a1(this, context)).flatMap(new b1(new AbstractNetworkLocalRepository$refreshLocalNetworks$2(this, context, str))).map(new j0(new AbstractNetworkLocalRepository$refreshLocalNetworks$3(str))).map(new k0(new AbstractNetworkLocalRepository$refreshLocalNetworks$4(this))).filter(new l0(AbstractNetworkLocalRepository$refreshLocalNetworks$5.f44449a)).doOnComplete(new m0(this)).doFinally(new n0(this, context)).subscribeOn(b.d());
        f0.o(subscribeOn, "override fun refreshLoca…On(Schedulers.io())\n    }");
        return subscribeOn;
    }

    @NotNull
    public z<TDPGenericDevice> d(@NotNull Context context, @NotNull String str, @Nullable String str2, int i10) {
        f0.p(context, "context");
        f0.p(str, "wifiSsid");
        this.f44445a.N1();
        z<TDPGenericDevice> subscribeOn = TDPNetworkService.H0(this.f44445a, context, str, U(), i10, (Network) null, 16, (Object) null).filter(new y0(new AbstractNetworkLocalRepository$discoverLocalDevice$1(str2))).take(1).doOnNext(new z0(new AbstractNetworkLocalRepository$discoverLocalDevice$2(this))).subscribeOn(b.d());
        f0.o(subscribeOn, "override fun discoverLoc…On(Schedulers.io())\n    }");
        return subscribeOn;
    }

    @NotNull
    public z<TDPGenericDevice> e(@NotNull Context context) {
        f0.p(context, "context");
        z<TDPGenericDevice> flatMap = z.fromCallable(new r0(this, context)).flatMap(new s0(new AbstractNetworkLocalRepository$discoverIspLocalDevice$2(this, context)));
        f0.o(flatMap, "override fun discoverIsp…pty()\n            }\n    }");
        return flatMap;
    }

    @NotNull
    public z<k<Map<String, GenericNetwork>>> f(@NotNull Context context, @Nullable String str) {
        f0.p(context, "context");
        z<k<Map<String, GenericNetwork>>> subscribeOn = z.fromCallable(new o0(this, context)).flatMap(new p0(new AbstractNetworkLocalRepository$getLocalNetworks$2(this, context, str))).map(new q0(new AbstractNetworkLocalRepository$getLocalNetworks$3(this))).subscribeOn(b.d());
        f0.o(subscribeOn, "override fun getLocalNet…On(Schedulers.io())\n    }");
        return subscribeOn;
    }
}
