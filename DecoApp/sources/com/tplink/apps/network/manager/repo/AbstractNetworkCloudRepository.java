package com.tplink.apps.network.manager.repo;

import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice;
import com.tplink.apps.network.cloud.basic.repo.account.n0;
import com.tplink.apps.network.cloud.basic.repo.app.TcProtocolIntegratedRepository;
import com.tplink.apps.network.cloud.basic.repo.device.h0;
import com.tplink.apps.network.cloud.nbu.repo.isp.o;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.apps.network.manager.model.TmpGenericDevice;
import com.tplink.apps.network.manager.model.f;
import com.tplink.apps.network.tdp.bean.TDPGenericDevice;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.cloud.define.CloudException;
import gm.l;
import io.reactivex.e0;
import io.reactivex.g;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import mb.d;
import ob.a;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010,\u001a\u00020\u001a\u0012\u0006\u00100\u001a\u00020-\u0012\u0006\u00103\u001a\u000201\u0012\u0006\u00106\u001a\u000204\u0012\u0006\u00109\u001a\u000207¢\u0006\u0004\bD\u0010EJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J(\u0010\u000f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f0\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J \u0010\u0012\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00110\u00100\u000b0\nH\u0002J*\u0010\u0013\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f0\u000b0\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J \u0010\u0017\u001a\u00020\u00162\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0014H\u0002J\"\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0014H\u0002J\u0006\u0010\u001b\u001a\u00020\u001aJ\u0010\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001cH\u0016J(\u0010\u001f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00110\u00100\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J(\u0010 \u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00110\u00100\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010!\u001a\u00020\u0006H\u0016J\b\u0010\"\u001a\u00020\u0006H\u0016J\b\u0010#\u001a\u00020\u0004H\u0016J\b\u0010$\u001a\u00020\u0016H\u0016J(\u0010%\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f0\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0014J\b\u0010&\u001a\u00020\u0016H$J\u000e\u0010'\u001a\b\u0012\u0004\u0012\u00020\r0\u0014H$J\u001e\u0010*\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\r2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0014H$R\u0014\u0010,\u001a\u00020\u001a8\u0004X\u0004¢\u0006\u0006\n\u0004\b!\u0010+R\u0014\u00100\u001a\u00020-8\u0004X\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00103\u001a\u0002018\u0004X\u0004¢\u0006\u0006\n\u0004\b#\u00102R\u0014\u00106\u001a\u0002048\u0004X\u0004¢\u0006\u0006\n\u0004\b \u00105R\u0014\u00109\u001a\u0002078\u0004X\u0004¢\u0006\u0006\n\u0004\b\u001f\u00108R\u0014\u0010<\u001a\u00020:8\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010;R0\u0010C\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u00060=8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010B¨\u0006F"}, d2 = {"Lcom/tplink/apps/network/manager/repo/AbstractNetworkCloudRepository;", "Lcom/tplink/apps/network/manager/repo/j1;", "Lcom/tplink/apps/network/manager/model/a;", "accountExtras", "Lio/reactivex/a;", "G", "", "providerLogin", "c0", "F", "Lio/reactivex/z;", "Lcom/tplink/apps/extensions/resource/k;", "", "", "Lcom/tplink/apps/network/cloud/basic/model/device/TCGenericDevice;", "Y", "", "Lcom/tplink/apps/network/manager/model/GenericNetwork;", "Q", "R", "", "tcMeshDeviceBeans", "Lkotlin/d1;", "k0", "tcDeviceBeans", "a0", "Lmb/d;", "P", "Lcom/tplink/cloud/context/TCAccountBean;", "accountInfo", "g", "e", "d", "a", "f", "c", "h", "J", "f0", "e0", "deviceToken", "devices", "o0", "Lmb/d;", "accountContext", "Lcom/tplink/apps/network/cloud/basic/repo/app/TcProtocolIntegratedRepository;", "b", "Lcom/tplink/apps/network/cloud/basic/repo/app/TcProtocolIntegratedRepository;", "protocolRepository", "Lcom/tplink/apps/network/cloud/basic/repo/account/n0;", "Lcom/tplink/apps/network/cloud/basic/repo/account/n0;", "accountRepository", "Lcom/tplink/apps/network/cloud/basic/repo/device/h0;", "Lcom/tplink/apps/network/cloud/basic/repo/device/h0;", "deviceRepository", "Lcom/tplink/apps/network/cloud/nbu/repo/isp/o;", "Lcom/tplink/apps/network/cloud/nbu/repo/isp/o;", "providerRepository", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "cloudSubscribe", "Lkotlin/Pair;", "Lkotlin/Pair;", "b0", "()Lkotlin/Pair;", "j0", "(Lkotlin/Pair;)V", "cloudPushTokenPair", "<init>", "(Lmb/d;Lcom/tplink/apps/network/cloud/basic/repo/app/TcProtocolIntegratedRepository;Lcom/tplink/apps/network/cloud/basic/repo/account/n0;Lcom/tplink/apps/network/cloud/basic/repo/device/h0;Lcom/tplink/apps/network/cloud/nbu/repo/isp/o;)V", "manager_release"}, k = 1, mv = {1, 7, 1})
public abstract class AbstractNetworkCloudRepository implements j1 {
    @NotNull
    @JvmField

    /* renamed from: a  reason: collision with root package name */
    protected final d f44432a;
    @NotNull
    @JvmField

    /* renamed from: b  reason: collision with root package name */
    protected final TcProtocolIntegratedRepository f44433b;
    @NotNull
    @JvmField

    /* renamed from: c  reason: collision with root package name */
    protected final n0 f44434c;
    @NotNull
    @JvmField

    /* renamed from: d  reason: collision with root package name */
    protected final h0 f44435d;
    @NotNull
    @JvmField

    /* renamed from: e  reason: collision with root package name */
    protected final o f44436e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final AtomicBoolean f44437f = new AtomicBoolean(false);
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private Pair<String, Boolean> f44438g = new Pair<>(null, Boolean.FALSE);

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/network/manager/repo/AbstractNetworkCloudRepository$a", "Lcom/tplink/apps/extensions/rx/d;", "", "t", "", "d", "manager_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends com.tplink.apps.extensions.rx.d {

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ AbstractNetworkCloudRepository f44439f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(AbstractNetworkCloudRepository abstractNetworkCloudRepository, z<Object> zVar) {
            super(1, 0, zVar, (io.reactivex.h0) null, 8, (u) null);
            this.f44439f = abstractNetworkCloudRepository;
            f0.o(zVar, "toObservable<Any>()");
        }

        /* renamed from: d */
        public boolean test(@NotNull Throwable th2) {
            TCAccountBean d10;
            f0.p(th2, "t");
            boolean z10 = (th2 instanceof CloudException) && ((CloudException) th2).getErrCode() == -20651;
            if (z10 && (d10 = this.f44439f.f44432a.d()) != null) {
                d10.setToken((String) null);
            }
            return z10;
        }
    }

    public AbstractNetworkCloudRepository(@NotNull d dVar, @NotNull TcProtocolIntegratedRepository tcProtocolIntegratedRepository, @NotNull n0 n0Var, @NotNull h0 h0Var, @NotNull o oVar) {
        f0.p(dVar, "accountContext");
        f0.p(tcProtocolIntegratedRepository, "protocolRepository");
        f0.p(n0Var, "accountRepository");
        f0.p(h0Var, "deviceRepository");
        f0.p(oVar, "providerRepository");
        this.f44432a = dVar;
        this.f44433b = tcProtocolIntegratedRepository;
        this.f44434c = n0Var;
        this.f44435d = h0Var;
        this.f44436e = oVar;
    }

    private final io.reactivex.a F(com.tplink.apps.network.manager.model.a aVar) {
        td.a.A("buildCloudDeviceObservable cloudAccountLogin");
        io.reactivex.a ignoreElements = this.f44434c.n1(this.f44432a.d(), aVar.l()).ignoreElements();
        f0.o(ignoreElements, "accountRepository.loginC…etadata).ignoreElements()");
        return ignoreElements;
    }

    /* access modifiers changed from: private */
    public final io.reactivex.a G(com.tplink.apps.network.manager.model.a aVar) {
        io.reactivex.a M = F(aVar).R(new r(new AbstractNetworkCloudRepository$cloudAccountLogin$1(this))).l(c0(aVar.m())).M(new s(this));
        f0.o(M, "private fun cloudAccount…ubscriptionInfo() }\n    }");
        return M;
    }

    /* access modifiers changed from: private */
    public static final void H(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void I(AbstractNetworkCloudRepository abstractNetworkCloudRepository) {
        f0.p(abstractNetworkCloudRepository, "this$0");
        abstractNetworkCloudRepository.f0();
    }

    /* access modifiers changed from: private */
    public static final g K(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (g) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 L(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final k M(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (k) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 N(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void O(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final z<k<Map<String, GenericNetwork>>> Q() {
        z<R> subscribeOn = R((com.tplink.apps.network.manager.model.a) null).map(new c0(AbstractNetworkCloudRepository$getAllDeviceListAndFeatureInfo$1.f44441a)).reduce(new d0()).N1().map(new e0(new AbstractNetworkCloudRepository$getAllDeviceListAndFeatureInfo$3(this))).onErrorReturn(new f0(AbstractNetworkCloudRepository$getAllDeviceListAndFeatureInfo$4.f44442a)).subscribeOn(b.d());
        f0.o(subscribeOn, "private fun getAllDevice…On(Schedulers.io())\n    }");
        return subscribeOn;
    }

    private final z<k<Map<String, TCGenericDevice>>> R(com.tplink.apps.network.manager.model.a aVar) {
        ArrayList arrayList = new ArrayList();
        z<k<Map<String, TCGenericDevice>>> doOnComplete = this.f44435d.c1(e0()).doOnNext(new t(new AbstractNetworkCloudRepository$getAllDeviceListAndFeatureInfo$5(arrayList))).doOnComplete(new u(this, aVar, arrayList));
        f0.o(doOnComplete, "tcMeshDeviceBeans = muta…ras, tcMeshDeviceBeans) }");
        return doOnComplete;
    }

    /* access modifiers changed from: private */
    public static final List S(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (List) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final List T(List list, List list2) {
        f0.p(list, "before");
        f0.p(list2, "current");
        list2.addAll(list);
        return list2;
    }

    /* access modifiers changed from: private */
    public static final k U(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (k) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final k V(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (k) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void W(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void X(AbstractNetworkCloudRepository abstractNetworkCloudRepository, com.tplink.apps.network.manager.model.a aVar, List list) {
        f0.p(abstractNetworkCloudRepository, "this$0");
        f0.p(list, "$tcMeshDeviceBeans");
        abstractNetworkCloudRepository.k0(aVar, list);
    }

    private final z<k<Map<String, TCGenericDevice>>> Y(com.tplink.apps.network.manager.model.a aVar) {
        td.a.A("buildCloudDeviceObservable getCloudDeviceList");
        z<k<Map<String, TCGenericDevice>>> retryWhen = R(aVar).filter(new a0(AbstractNetworkCloudRepository$getCloudDeviceList$1.f44443a)).retryWhen(new a(this, G(com.tplink.apps.network.manager.model.a.g(aVar, (TCAccountBean) null, (String) null, this.f44436e.a(), (ba.a) null, (gm.a) null, 27, (Object) null)).d1()));
        f0.o(retryWhen, "private fun getCloudDevi…    }\n            )\n    }");
        return retryWhen;
    }

    /* access modifiers changed from: private */
    public static final boolean Z(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    /* access modifiers changed from: private */
    public final Map<String, GenericNetwork> a0(List<TCGenericDevice> list) {
        List<TCGenericDevice> slaveDeviceList;
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        for (TCGenericDevice next : list) {
            if (next.isMaster()) {
                hashMap2.put(next.getDeviceIdMd5(), new GenericDevice((TDPGenericDevice) null, (TmpGenericDevice) null, next, 3, (u) null));
            } else {
                hashMap3.put(next.getDeviceIdMd5(), new GenericDevice((TDPGenericDevice) null, (TmpGenericDevice) null, next, 3, (u) null));
            }
        }
        for (Map.Entry value : hashMap2.entrySet()) {
            GenericDevice genericDevice = (GenericDevice) value.getValue();
            GenericNetwork genericNetwork = new GenericNetwork(genericDevice, (f) null, 2, (u) null);
            ArrayList arrayList = new ArrayList();
            arrayList.add(genericDevice);
            TCGenericDevice cloudDevice = genericDevice.getCloudDevice();
            if (!(cloudDevice == null || (slaveDeviceList = cloudDevice.getSlaveDeviceList()) == null)) {
                for (TCGenericDevice tCGenericDevice : slaveDeviceList) {
                    GenericDevice genericDevice2 = (GenericDevice) hashMap3.remove(tCGenericDevice.getDeviceIdMd5());
                    if (genericDevice2 != null) {
                        TCGenericDevice cloudDevice2 = genericDevice2.getCloudDevice();
                        if (cloudDevice2 != null) {
                            cloudDevice2.mergeFromDevice(tCGenericDevice);
                        }
                    } else {
                        genericDevice2 = new GenericDevice((TDPGenericDevice) null, (TmpGenericDevice) null, tCGenericDevice, 3, (u) null);
                    }
                    arrayList.add(genericDevice2);
                }
            }
            genericNetwork.d(arrayList);
            hashMap.put(genericNetwork.w() + genericNetwork.H(), genericNetwork);
        }
        for (Map.Entry value2 : hashMap3.entrySet()) {
            GenericDevice genericDevice3 = (GenericDevice) value2.getValue();
            String masterDeviceIdMD5 = genericDevice3.getMasterDeviceIdMD5();
            String groupIdMD5 = genericDevice3.getGroupIdMD5();
            GenericNetwork genericNetwork2 = (GenericNetwork) hashMap.get(masterDeviceIdMD5 + groupIdMD5);
            if (genericNetwork2 != null) {
                genericNetwork2.e(genericDevice3);
            } else {
                GenericNetwork genericNetwork3 = new GenericNetwork((GenericDevice) null, (f) null, 3, (u) null);
                genericNetwork3.e(genericDevice3);
                hashMap.put(masterDeviceIdMD5 + groupIdMD5, genericNetwork3);
            }
        }
        return hashMap;
    }

    private final io.reactivex.a c0(boolean z10) {
        io.reactivex.a s02 = io.reactivex.a.V(new b0(z10)).l(this.f44436e.Q().ignoreElements()).s0();
        f0.o(s02, "fromAction {\n           …ents()).onErrorComplete()");
        return s02;
    }

    /* access modifiers changed from: private */
    public static final void d0(boolean z10) {
        if (!z10) {
            throw new CloudException(a.b.f49531i, (String) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void g0(AbstractNetworkCloudRepository abstractNetworkCloudRepository) {
        f0.p(abstractNetworkCloudRepository, "this$0");
        abstractNetworkCloudRepository.f44438g = new Pair<>(abstractNetworkCloudRepository.f44438g.getFirst(), Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public static final g h0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (g) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final boolean i0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    private final void k0(com.tplink.apps.network.manager.model.a aVar, List<TCGenericDevice> list) {
        if (this.f44437f.compareAndSet(false, true)) {
            z.fromCallable(new w(aVar, this)).flatMapCompletable(new x(new AbstractNetworkCloudRepository$startCloudMessageSubscribe$2(this, list))).L(new z(this)).N0(b.d()).J0();
        }
    }

    /* access modifiers changed from: private */
    public static final String l0(com.tplink.apps.network.manager.model.a aVar, AbstractNetworkCloudRepository abstractNetworkCloudRepository) {
        f0.p(abstractNetworkCloudRepository, "this$0");
        if ((aVar != null ? aVar.j() : null) == null) {
            return abstractNetworkCloudRepository.f44438g.getFirst();
        }
        String invoke = aVar.j().invoke();
        return invoke == null ? "" : invoke;
    }

    /* access modifiers changed from: private */
    public static final g m0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (g) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void n0(AbstractNetworkCloudRepository abstractNetworkCloudRepository) {
        f0.p(abstractNetworkCloudRepository, "this$0");
        abstractNetworkCloudRepository.f44437f.compareAndSet(true, false);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public z<k<Map<String, TCGenericDevice>>> J(@NotNull com.tplink.apps.network.manager.model.a aVar) {
        f0.p(aVar, "accountExtras");
        z<k<Map<String, TCGenericDevice>>> onErrorResumeNext = this.f44433b.I2().flatMapCompletable(new n(new AbstractNetworkCloudRepository$getAccountCloudDevices$1(aVar, this))).o(Y(aVar).startWith(k.f29754e.e(u0.z()))).onErrorResumeNext(new y(AbstractNetworkCloudRepository$getAccountCloudDevices$2.f44440a));
        f0.o(onErrorResumeNext, "protected open fun getAc…    )\n            }\n    }");
        return onErrorResumeNext;
    }

    @NotNull
    public final d P() {
        return this.f44432a;
    }

    public boolean a() {
        return this.f44436e.a();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final Pair<String, Boolean> b0() {
        return this.f44438g;
    }

    @NotNull
    public io.reactivex.a c() {
        io.reactivex.a L = this.f44434c.L1().L(new v(this));
        f0.o(L, "accountRepository.logout…rst, false)\n            }");
        return L;
    }

    @NotNull
    public z<k<Map<String, GenericNetwork>>> d(@NotNull com.tplink.apps.network.manager.model.a aVar) {
        z<k<Map<String, GenericNetwork>>> zVar;
        f0.p(aVar, "accountExtras");
        if (!this.f44432a.h().n()) {
            this.f44433b.T2().subscribeOn(b.d()).subscribe();
        }
        TCAccountBean d10 = this.f44432a.d();
        if (!(d10 == null || d10.getToken() == null)) {
            String token = d10.getToken();
            f0.o(token, "accountBean.token");
            if (!(token.length() == 0)) {
                zVar = e(com.tplink.apps.network.manager.model.a.g(aVar, (TCAccountBean) null, (String) null, false, (ba.a) null, (gm.a) null, 30, (Object) null));
                z<k<Map<String, GenericNetwork>>> filter = zVar.filter(new h0(new AbstractNetworkCloudRepository$refreshAccountCloudNetworks$2(this)));
                f0.o(filter, "override fun refreshAcco…t.isPush)\n        }\n    }");
                return filter;
            }
        }
        zVar = G(com.tplink.apps.network.manager.model.a.g(aVar, (TCAccountBean) null, (String) null, a(), (ba.a) null, (gm.a) null, 27, (Object) null)).u0(new g0(AbstractNetworkCloudRepository$refreshAccountCloudNetworks$1.f44444a)).o(e(com.tplink.apps.network.manager.model.a.g(aVar, (TCAccountBean) null, (String) null, false, (ba.a) null, (gm.a) null, 30, (Object) null)));
        z<k<Map<String, GenericNetwork>>> filter2 = zVar.filter(new h0(new AbstractNetworkCloudRepository$refreshAccountCloudNetworks$2(this)));
        f0.o(filter2, "override fun refreshAcco…t.isPush)\n        }\n    }");
        return filter2;
    }

    @NotNull
    public z<k<Map<String, GenericNetwork>>> e(@NotNull com.tplink.apps.network.manager.model.a aVar) {
        f0.p(aVar, "accountExtras");
        z<R> subscribeOn = J(aVar).map(new o(new AbstractNetworkCloudRepository$getAccountCloudNetworks$1(new HashSet(), new HashMap(), this))).onErrorResumeNext(new p(new AbstractNetworkCloudRepository$getAccountCloudNetworks$2(this))).doOnSubscribe(new q(new AbstractNetworkCloudRepository$getAccountCloudNetworks$3(aVar, this))).subscribeOn(b.d());
        f0.o(subscribeOn, "override fun getAccountC…On(Schedulers.io())\n    }");
        return subscribeOn;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract List<String> e0();

    public boolean f() {
        return a() || this.f44434c.t1();
    }

    /* access modifiers changed from: protected */
    public abstract void f0();

    public void g(@NotNull TCAccountBean tCAccountBean) {
        f0.p(tCAccountBean, "accountInfo");
        this.f44434c.i0(tCAccountBean);
    }

    public void h() {
        this.f44434c.D0();
        this.f44436e.a2((Throwable) null);
    }

    /* access modifiers changed from: protected */
    public final void j0(@NotNull Pair<String, Boolean> pair) {
        f0.p(pair, "<set-?>");
        this.f44438g = pair;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract io.reactivex.a o0(@NotNull String str, @NotNull List<TCGenericDevice> list);
}
