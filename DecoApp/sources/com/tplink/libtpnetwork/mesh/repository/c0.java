package com.tplink.libtpnetwork.mesh.repository;

import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.lifecycle.CoroutineLiveDataKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceEthPortInfo;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceResourceInfoBean;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSpeedBean;
import com.tplink.libtpnetwork.mesh.repository.bo.device.TMPDeviceBaseBean;
import com.tplink.libtpnetwork.mesh.repository.bo.device.params.DeviceAliasParams;
import com.tplink.libtpnetwork.mesh.repository.bo.device.params.DeviceEthPortParam;
import com.tplink.libtpnetwork.mesh.repository.bo.device.params.DeviceGatewayParams;
import com.tplink.libtpnetwork.mesh.repository.bo.device.params.DeviceIdListParams;
import com.tplink.libtpnetwork.mesh.repository.bo.device.params.DeviceIdParams;
import com.tplink.libtpnetwork.mesh.repository.bo.device.params.DeviceNickParams;
import com.tplink.libtpnetwork.mesh.repository.bo.device.params.DeviceRemoveParams;
import com.tplink.libtpnetwork.mesh.repository.bo.device.params.DeviceTopologyParams;
import com.tplink.libtpnetwork.mesh.repository.bo.device.params.OwnershipTransferParams;
import com.tplink.libtpnetwork.mesh.repository.bo.device.result.DeviceEthPortResult;
import com.tplink.libtpnetwork.mesh.repository.bo.device.result.DeviceGatewayResult;
import com.tplink.libtpnetwork.mesh.repository.bo.device.result.DeviceListResult;
import com.tplink.libtpnetwork.mesh.repository.bo.device.result.DeviceRebootResult;
import com.tplink.libtpnetwork.mesh.repository.bo.device.result.DeviceResourceInfoResult;
import com.tplink.libtpnetwork.mesh.repository.bo.device.result.DeviceSpeedListResult;
import com.tplink.libtpnetwork.mesh.repository.bo.device.result.SignalLevelListResult;
import io.reactivex.a;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import ol.o;

public class c0 extends d {

    /* renamed from: t  reason: collision with root package name */
    private static final String f56627t = "deviceModel";

    /* renamed from: u  reason: collision with root package name */
    private static final String f56628u = "TMPDeviceList";

    /* renamed from: v  reason: collision with root package name */
    private static final String f56629v = "TMPDeviceResource";

    /* renamed from: w  reason: collision with root package name */
    private static final int f56630w = 5000;

    /* renamed from: a  reason: collision with root package name */
    private final List<TMPDeviceBaseBean> f56631a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final List<String> f56632b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, DeviceSpeedBean> f56633c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private final Map<String, SignalLevelListResult> f56634d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    private final f0<Map<String, SignalLevelListResult>> f56635e = new f0<>();

    /* renamed from: f  reason: collision with root package name */
    private final f0<k<DeviceListResult>> f56636f = new f0<>();

    /* renamed from: g  reason: collision with root package name */
    private final f0<Map<String, DeviceSpeedBean>> f56637g = new f0<>();

    /* renamed from: h  reason: collision with root package name */
    private final f0<k<DeviceResourceInfoResult>> f56638h = new f0<>();

    /* renamed from: i  reason: collision with root package name */
    private final f0<LinkedList<Integer>> f56639i = new f0<>();

    /* renamed from: j  reason: collision with root package name */
    private DeviceNickParams f56640j = null;

    /* renamed from: k  reason: collision with root package name */
    private long f56641k = 0;

    /* renamed from: l  reason: collision with root package name */
    private long f56642l = 0;

    /* renamed from: m  reason: collision with root package name */
    private long f56643m = 0;

    /* renamed from: n  reason: collision with root package name */
    private boolean f56644n = true;

    /* renamed from: o  reason: collision with root package name */
    private final LinkedList<Integer> f56645o = new LinkedList<>(Arrays.asList(new Integer[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0}));

    /* renamed from: p  reason: collision with root package name */
    private final LinkedList<Long> f56646p = new LinkedList<>(Arrays.asList(new Long[]{0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L}));

    /* renamed from: q  reason: collision with root package name */
    private boolean f56647q = false;

    /* renamed from: r  reason: collision with root package name */
    private final List<String> f56648r = new ArrayList();

    /* renamed from: s  reason: collision with root package name */
    private final List<DeviceEthPortInfo> f56649s = new ArrayList();

    protected c0(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A0(b bVar) throws Exception {
        ((c) this.networkContext).F(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ DeviceListResult B0(DeviceNickParams deviceNickParams) throws Exception {
        this.f56640j = I(deviceNickParams);
        X0(deviceNickParams);
        return new DeviceListResult();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DeviceListResult C0(Boolean bool) throws Exception {
        return new DeviceListResult();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ DeviceListResult D0(Throwable th2) throws Exception {
        X0(this.f56640j);
        return new DeviceListResult();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E0(b bVar) throws Exception {
        ((c) this.networkContext).F(Boolean.TRUE);
    }

    private DeviceNickParams I(DeviceNickParams deviceNickParams) {
        DeviceNickParams deviceNickParams2 = new DeviceNickParams();
        Iterator<TMPDeviceBaseBean> it2 = this.f56631a.iterator();
        while (true) {
            if (it2.hasNext()) {
                if (TextUtils.equals(it2.next().getDeviceId(), deviceNickParams.getDeviceId())) {
                    deviceNickParams2.setCustomNickname(deviceNickParams.getCustomNickname());
                    deviceNickParams2.setNickname(deviceNickParams.getNickname());
                    deviceNickParams2.setDeviceId(deviceNickParams.getDeviceId());
                    break;
                }
            } else {
                break;
            }
        }
        return deviceNickParams2;
    }

    private List<DeviceIdParams> S0(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (String deviceIdParams : list) {
            arrayList.add(new DeviceIdParams(deviceIdParams));
        }
        return arrayList;
    }

    private DeviceIdParams T() {
        return new DeviceIdParams(((c) this.networkContext).B());
    }

    private void T0(DeviceResourceInfoResult deviceResourceInfoResult) {
        if (deviceResourceInfoResult != null && deviceResourceInfoResult.getDeviceList() != null) {
            for (DeviceResourceInfoBean next : deviceResourceInfoResult.getDeviceList()) {
                if (((c) this.networkContext).B().equals(next.getDeviceId()) && next.getCpuUsage() != null) {
                    this.f56645o.add(next.getCpuUsage());
                    this.f56645o.removeFirst();
                    this.f56646p.add(Long.valueOf(System.currentTimeMillis()));
                    this.f56646p.removeFirst();
                    this.f56639i.n(this.f56645o);
                    return;
                }
            }
        }
    }

    private void U0(String str, SignalLevelListResult signalLevelListResult) {
        this.f56634d.put(str, signalLevelListResult);
        this.f56635e.n(this.f56634d);
    }

    /* access modifiers changed from: private */
    public List<DeviceSpeedBean> V0(DeviceSpeedListResult deviceSpeedListResult) {
        for (DeviceSpeedBean next : deviceSpeedListResult.getDeviceSpeedList()) {
            this.f56633c.put(next.getDeviceId(), next);
        }
        this.f56637g.n(this.f56633c);
        return deviceSpeedListResult.getDeviceSpeedList();
    }

    private void W0() {
        ((c) this.networkContext).g0(ld.b.R(new ArrayList(this.f56631a)));
    }

    private void X0(DeviceNickParams deviceNickParams) {
        for (TMPDeviceBaseBean next : this.f56631a) {
            if (TextUtils.equals(next.getDeviceId(), deviceNickParams.getDeviceId())) {
                next.setNickname(deviceNickParams.getNickname());
                next.setCustomNickname(deviceNickParams.getCustomNickname());
                W0();
                return;
            }
        }
    }

    private void Y0(DeviceTopologyParams deviceTopologyParams) {
        for (TMPDeviceBaseBean next : this.f56631a) {
            if (TextUtils.equals(next.getDeviceId(), deviceTopologyParams.getDeviceId())) {
                next.setTopology(deviceTopologyParams.getTopology());
                W0();
                return;
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:40:0x00d5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void Z0(com.tplink.libtpnetwork.mesh.repository.bo.device.result.DeviceListResult r5) {
        /*
            r4 = this;
            long r0 = java.lang.System.currentTimeMillis()
            r4.f56643m = r0
            java.util.List<com.tplink.libtpnetwork.mesh.repository.bo.device.TMPDeviceBaseBean> r0 = r4.f56631a
            r0.clear()
            java.util.List r0 = r5.getWarnings()
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
        L_0x0014:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x002f
            java.lang.Object r2 = r0.next()
            com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceWaringBean r2 = (com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceWaringBean) r2
            if (r1 != 0) goto L_0x0027
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        L_0x0027:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumNetworkWarningMsg r2 = r2.getMsg()
            r1.add(r2)
            goto L_0x0014
        L_0x002f:
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.List r2 = r5.getDeviceList()
            r0.<init>(r2)
            java.util.List r2 = r5.getAgentList()
            if (r2 == 0) goto L_0x007f
            java.util.List r2 = r5.getAgentList()
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L_0x007f
            java.util.List r2 = r5.getAgentList()
            r0.addAll(r2)
            r2 = 1
            r4.f56647q = r2
            java.util.List<java.lang.String> r2 = r4.f56648r
            r2.clear()
            T r2 = r4.networkContext
            com.tplink.libtpnetwork.mesh.context.c r2 = (com.tplink.libtpnetwork.mesh.context.c) r2
            boolean r2 = r2.t3()
            if (r2 == 0) goto L_0x0082
            java.util.List r5 = r5.getAgentList()
            java.util.Iterator r5 = r5.iterator()
        L_0x0069:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L_0x0082
            java.lang.Object r2 = r5.next()
            com.tplink.libtpnetwork.mesh.repository.bo.device.TMPAgentBean r2 = (com.tplink.libtpnetwork.mesh.repository.bo.device.TMPAgentBean) r2
            java.util.List<java.lang.String> r3 = r4.f56648r
            java.lang.String r2 = r2.getDeviceId()
            r3.add(r2)
            goto L_0x0069
        L_0x007f:
            r5 = 0
            r4.f56647q = r5
        L_0x0082:
            java.util.Iterator r5 = r0.iterator()
        L_0x0086:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L_0x00de
            java.lang.Object r0 = r5.next()
            com.tplink.libtpnetwork.mesh.repository.bo.device.TMPDeviceBaseBean r0 = (com.tplink.libtpnetwork.mesh.repository.bo.device.TMPDeviceBaseBean) r0
            java.util.List<java.lang.String> r2 = r4.f56632b
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L_0x00a7
            java.util.List<java.lang.String> r2 = r4.f56632b
            java.lang.String r3 = r0.getDeviceId()
            boolean r2 = r2.contains(r3)
            if (r2 == 0) goto L_0x00a7
            goto L_0x0086
        L_0x00a7:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r2 = r0.getInetErrorMsg()
            if (r2 != 0) goto L_0x00bc
            boolean r2 = r0.isMaster()
            if (r2 == 0) goto L_0x00b6
            com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r2 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_UNKNOWN
            goto L_0x00b8
        L_0x00b6:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r2 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_UNKNOWN_SLAVE
        L_0x00b8:
            r0.setInetErrorMsg(r2)
            goto L_0x00d3
        L_0x00bc:
            boolean r2 = r0.isInetAvailable()
            if (r2 == 0) goto L_0x00d3
            com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r2 = r0.getInetErrorMsg()
            boolean r2 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.isNetworkStatusWeak(r2)
            if (r2 == 0) goto L_0x00d3
            boolean r2 = r4.f56644n
            if (r2 != 0) goto L_0x00d3
            com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r2 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WELL
            goto L_0x00b8
        L_0x00d3:
            if (r1 == 0) goto L_0x00d8
            r0.setWarningMsgList(r1)
        L_0x00d8:
            java.util.List<com.tplink.libtpnetwork.mesh.repository.bo.device.TMPDeviceBaseBean> r2 = r4.f56631a
            r2.add(r0)
            goto L_0x0086
        L_0x00de:
            r4.W0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.repository.c0.Z0(com.tplink.libtpnetwork.mesh.repository.bo.device.result.DeviceListResult):void");
    }

    private void a1(@NonNull List<DeviceNickParams> list) {
        HashMap hashMap = new HashMap();
        for (DeviceNickParams next : list) {
            hashMap.put(next.getDeviceId(), next);
        }
        for (TMPDeviceBaseBean next2 : this.f56631a) {
            DeviceNickParams deviceNickParams = (DeviceNickParams) hashMap.get(next2.getDeviceId());
            if (deviceNickParams != null) {
                next2.setNickname(deviceNickParams.getNickname());
                next2.setCustomNickname(deviceNickParams.getCustomNickname());
            }
        }
        W0();
    }

    private void b1(List<String> list) {
        for (String next : list) {
            Iterator<TMPDeviceBaseBean> it2 = this.f56631a.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                TMPDeviceBaseBean next2 = it2.next();
                if (TextUtils.equals(next, next2.getDeviceId())) {
                    this.f56631a.remove(next2);
                    break;
                }
            }
        }
        W0();
    }

    private void c1() {
        for (TMPDeviceBaseBean next : this.f56631a) {
            if (next.isInetAvailable() && EnumDeviceInternetErrorType.isNetworkStatusWeak(next.getInetErrorMsg()) && !this.f56644n) {
                next.setInetErrorMsg(EnumDeviceInternetErrorType.INTERNET_WELL);
            }
        }
        W0();
    }

    /* access modifiers changed from: private */
    public boolean d0() {
        return System.currentTimeMillis() - this.f56643m > CoroutineLiveDataKt.f11872a;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ List g0(DeviceListResult deviceListResult) throws Exception {
        ArrayList arrayList = new ArrayList(deviceListResult.getDeviceList());
        arrayList.addAll(deviceListResult.getAgentList());
        return arrayList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 h0(Boolean bool) throws Exception {
        if (Boolean.TRUE.equals(bool) || this.f56636f.f() == null || this.f56636f.f().c() == null) {
            return L();
        }
        ArrayList arrayList = new ArrayList(((DeviceListResult) this.f56636f.f().c()).getDeviceList());
        arrayList.addAll(((DeviceListResult) this.f56636f.f().c()).getAgentList());
        return z.just(arrayList);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List i0(DeviceEthPortResult deviceEthPortResult) throws Exception {
        this.f56649s.clear();
        this.f56649s.addAll(deviceEthPortResult.getDeviceEthPortInfos());
        return this.f56649s;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ DeviceListResult j0(DeviceListResult deviceListResult) throws Exception {
        Z0(deviceListResult);
        return deviceListResult;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 k0(DeviceListResult deviceListResult) throws Exception {
        return z.just(this.f56631a);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ DeviceResourceInfoResult l0(DeviceResourceInfoResult deviceResourceInfoResult) throws Exception {
        T0(deviceResourceInfoResult);
        return deviceResourceInfoResult;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m0(Boolean bool) throws Exception {
        this.f56644n = bool.booleanValue();
        c1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n0(DeviceIdParams deviceIdParams, SignalLevelListResult signalLevelListResult) throws Exception {
        U0(deviceIdParams.getDeviceId(), signalLevelListResult);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ List o0(DeviceListResult deviceListResult) throws Exception {
        ArrayList arrayList = new ArrayList(deviceListResult.getDeviceList());
        arrayList.addAll(deviceListResult.getAgentList());
        return arrayList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p0(List list) throws Exception {
        ((c) this.networkContext).g0(ld.b.R(list));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q0(boolean z10, b bVar) throws Exception {
        ((c) this.networkContext).F(Boolean.valueOf(z10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List r0() throws Exception {
        ArrayList arrayList = new ArrayList();
        for (TMPDeviceBaseBean deviceId : this.f56631a) {
            arrayList.add(deviceId.getDeviceId());
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g s0(List list) throws Exception {
        return H0(list, true, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ DeviceListResult t0(List list, Boolean bool) throws Exception {
        b1(list);
        return new DeviceListResult();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u0(boolean z10, boolean z11, b bVar) throws Exception {
        ((c) this.networkContext).F(Boolean.valueOf(z10 || z11));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v0(b bVar) throws Exception {
        ((c) this.networkContext).F(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ DeviceListResult w0(List list, Boolean bool) throws Exception {
        b1(list);
        return new DeviceListResult();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x0(List list, b bVar) throws Exception {
        this.f56632b.addAll(list);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y0(List list, b bVar) throws Exception {
        a1(list);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ DeviceListResult z0(DeviceTopologyParams deviceTopologyParams, Boolean bool) throws Exception {
        Y0(deviceTopologyParams);
        return new DeviceListResult();
    }

    public z<List<TMPDeviceBaseBean>> F() {
        return z.concat(loadFromDatabase(f56628u, DeviceListResult.class).x0(new w()).N1(), (z<R>) L());
    }

    public z<DeviceRebootResult> F0(List<String> list, boolean z10) {
        return postRequestForSet(r.f56500z, new DeviceIdListParams(S0(list)), DeviceRebootResult.class).U(new d(this, z10)).N1();
    }

    public z<List<TMPDeviceBaseBean>> G() {
        return z.fromCallable(new q(this)).flatMap(new r(this));
    }

    public a G0() {
        return z.fromCallable(new j(this)).flatMapCompletable(new k(this));
    }

    public List<String> H() {
        return this.f56648r;
    }

    public a H0(List<String> list, boolean z10, boolean z11) {
        return postRequestForSet(r.L, new DeviceRemoveParams(z10, S0(list)), Boolean.class, DeviceListResult.class, Boolean.TRUE, (Callable) null, new u(this, list), (o) null, f56628u, this.f56636f).t0().R(new v(this, z11, z10));
    }

    public a I0() {
        return postRequestForSet(r.W1, null, Boolean.class).U(new p(this)).t0();
    }

    public LiveData<LinkedList<Integer>> J() {
        return this.f56639i;
    }

    public a J0(List<String> list) {
        a R = postRequestForSet(r.L, new DeviceRemoveParams(false, S0(list)), Boolean.class, DeviceListResult.class, Boolean.TRUE, (Callable) null, new m(this, list), (o) null, f56628u, this.f56636f).t0().R(new n(this, list));
        List<String> list2 = this.f56632b;
        Objects.requireNonNull(list2);
        return R.L(new o(list2));
    }

    public z<List<DeviceEthPortInfo>> K(List<String> list) {
        return postRequestForGet(r.f56285f9, new DeviceEthPortParam(list), DeviceEthPortResult.class).x0(new h(this)).N1();
    }

    public a K0(List<DeviceNickParams> list) {
        return postRequestForSet(r.S9, new DeviceAliasParams(list), Boolean.class).U(new a(this, list)).t0();
    }

    public z<List<TMPDeviceBaseBean>> L() {
        return postRequestForGet(r.f56423s, null, DeviceListResult.class, new f(this), (ol.g<Throwable>) null, f56628u, this.f56636f).f0(new g(this));
    }

    public a L0(DeviceTopologyParams deviceTopologyParams) {
        return postRequestForSet(r.f56337k1, deviceTopologyParams, Boolean.class, DeviceListResult.class, Boolean.TRUE, (Callable) null, new t(this, deviceTopologyParams), (o) null, f56628u, this.f56636f).t0();
    }

    public LiveData<k<DeviceListResult>> M() {
        return this.f56636f;
    }

    public z<DeviceGatewayResult> M0(String str) {
        return postRequestForSet(r.I1, new DeviceGatewayParams(str, ((c) this.networkContext).w0(), ((c) this.networkContext).x0()), DeviceGatewayResult.class).U(new i(this)).N1();
    }

    public LiveData<k<DeviceResourceInfoResult>> N() {
        return this.f56638h;
    }

    public a N0(DeviceNickParams deviceNickParams) {
        return postRequestForSet(r.f56287g, deviceNickParams, Boolean.class, DeviceListResult.class, Boolean.TRUE, new x(this, deviceNickParams), new y(), new z(this), f56628u, this.f56636f).t0();
    }

    public z<DeviceResourceInfoResult> O() {
        return postRequestForGet(r.f56476w8, new DeviceIdListParams(Collections.singletonList(T())), DeviceResourceInfoResult.class, new c(this), (ol.g<Throwable>) null, f56629v, this.f56638h).N1();
    }

    public void O0() {
        this.f56644n = false;
        c1();
        this.mNetworkDataStoreDAO.o1();
    }

    public LiveData<Map<String, SignalLevelListResult>> P() {
        return this.f56635e;
    }

    public void P0(long j10) {
        this.f56642l = j10;
    }

    public z<List<DeviceSpeedBean>> Q(List<String> list) {
        return postRequestForGet(r.f56481x2, new DeviceIdListParams(S0(list)), DeviceSpeedListResult.class).x0(new b(this)).N1();
    }

    public void Q0(long j10) {
        this.f56641k = j10;
    }

    public LiveData<Map<String, DeviceSpeedBean>> R() {
        return this.f56637g;
    }

    public a R0(String str) {
        return postRequestForSet(r.W2, new OwnershipTransferParams(((c) this.networkContext).g().d().getCloudUserName(), str), Boolean.class).U(new s(this)).t0();
    }

    public List<DeviceEthPortInfo> S() {
        return this.f56649s;
    }

    public int U() {
        int i10 = 0;
        for (int i11 = 0; i11 < this.f56645o.size(); i11++) {
            int intValue = this.f56645o.get(i11).intValue();
            if (intValue >= i10) {
                i10 = intValue;
            }
        }
        return i10;
    }

    public void V() {
        this.mNetworkDataStoreDAO.W().subscribeOn(io.reactivex.schedulers.b.d()).doOnNext(new e(this)).subscribe();
    }

    public long W() {
        return this.f56642l;
    }

    public List<String> X() {
        return this.f56632b;
    }

    public z<SignalLevelListResult> Y(DeviceIdParams deviceIdParams) {
        return postRequestForGet(r.f56370n1, deviceIdParams, SignalLevelListResult.class).V(new l(this, deviceIdParams)).N1();
    }

    public long Z() {
        return this.f56641k;
    }

    public List<TMPDeviceBaseBean> a0() {
        return this.f56631a;
    }

    public Pair<Long, Long> b0() {
        LinkedList<Long> linkedList = this.f56646p;
        return new Pair<>(this.f56646p.get(0), linkedList.get(linkedList.size() - 1));
    }

    public boolean c0(String str) {
        if (str == null) {
            return false;
        }
        for (TMPDeviceBaseBean deviceId : this.f56631a) {
            if (str.contains(deviceId.getDeviceId())) {
                return true;
            }
        }
        return false;
    }

    public boolean e0() {
        k f10 = this.f56636f.f();
        return f10 != null && f10.h();
    }

    public boolean f0() {
        return this.f56647q;
    }

    /* access modifiers changed from: protected */
    public String getModuleTag() {
        return f56627t;
    }

    /* access modifiers changed from: protected */
    public void preloadCacheData() {
        super.preloadCacheData();
        loadFromDatabase(f56628u, DeviceListResult.class).x0(new a0()).V(new b0(this)).S0().t0().J0();
    }
}
