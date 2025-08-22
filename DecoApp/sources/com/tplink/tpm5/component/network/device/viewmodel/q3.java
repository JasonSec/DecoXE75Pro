package com.tplink.tpm5.component.network.device.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceEthPortInfo;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceResourceInfoBean;
import com.tplink.libtpnetwork.mesh.repository.bo.device.result.DeviceResourceInfoResult;
import com.tplink.libtpnetwork.mesh.repository.c0;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.h;
import io.reactivex.disposables.b;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import lj.d;
import org.jetbrains.annotations.NotNull;

public class q3 extends h {

    /* renamed from: r  reason: collision with root package name */
    private static final int f73914r = 5;

    /* renamed from: e  reason: collision with root package name */
    private final c0 f73915e = ((c0) t.a(this.f60585c, c0.class));

    /* renamed from: f  reason: collision with root package name */
    private final d0<Void> f73916f;

    /* renamed from: g  reason: collision with root package name */
    private final d0<List<String>> f73917g = new d0<>();

    /* renamed from: h  reason: collision with root package name */
    private final f0<List<DeviceEthPortInfo.EthPortInfoBean>> f73918h = new f0<>();

    /* renamed from: i  reason: collision with root package name */
    private String f73919i = "";

    /* renamed from: j  reason: collision with root package name */
    private GenericDevice f73920j;

    /* renamed from: k  reason: collision with root package name */
    private GenericDevice f73921k;

    /* renamed from: l  reason: collision with root package name */
    private int f73922l = 0;

    /* renamed from: m  reason: collision with root package name */
    private boolean f73923m = false;

    /* renamed from: n  reason: collision with root package name */
    private b f73924n;

    /* renamed from: o  reason: collision with root package name */
    private b f73925o;

    /* renamed from: p  reason: collision with root package name */
    private int f73926p;

    /* renamed from: q  reason: collision with root package name */
    private int f73927q;

    public q3(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        d0<Void> d0Var = new d0<>();
        this.f73916f = d0Var;
        d0Var.r(this.f60585c.w(), new p3(this));
        this.f73919i = this.f60585c.B();
    }

    private List<String> B() {
        List<GenericDevice> i10 = this.f60585c.i();
        ArrayList arrayList = new ArrayList();
        for (GenericDevice next : i10) {
            if (ld.b.i0(next)) {
                arrayList.add(next.getDeviceId());
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public void F(GenericNetwork genericNetwork) {
        int i10;
        b bVar = this.f73924n;
        if (bVar != null && !bVar.isDisposed()) {
            this.f73924n.dispose();
            this.f73924n = null;
        }
        ArrayList arrayList = new ArrayList();
        if (!this.f73919i.equals(genericNetwork.u()) || !M() || genericNetwork.n() == null || ld.b.I(genericNetwork.n()) <= 0) {
            i10 = 5;
        } else {
            i10 = ld.b.I(genericNetwork.n());
            arrayList.add(this.f73915e.O());
        }
        if (this.f60585c.N2()) {
            arrayList.add(this.f73915e.K(B()).doOnNext(new m3(this)));
        }
        this.f73924n = z.mergeDelayError(arrayList, 2).retryWhen(new n3(i10)).repeatWhen(new o3(i10)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    private void H() {
        b bVar = this.f73925o;
        if (bVar != null) {
            bVar.dispose();
            this.f73925o = null;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R(List list, Long l10) throws Exception {
        list.clear();
        list.add(j(this.f73926p));
        list.add(j(this.f73927q));
        this.f73917g.n(list);
        this.f73926p += 60;
        this.f73927q += 60;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ DeviceResourceInfoBean S(k kVar) {
        if (kVar.c() == null) {
            return null;
        }
        for (DeviceResourceInfoBean next : ((DeviceResourceInfoResult) kVar.c()).getDeviceList()) {
            if (next != null && u().equals(next.getDeviceId())) {
                return next;
            }
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00a0, code lost:
        if (ld.b.s0(r1) == false) goto L_0x002b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00ab, code lost:
        if (ld.b.s0(r1) == false) goto L_0x002b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void Y() {
        /*
            r5 = this;
            com.tplink.libtpnetwork.mesh.context.c r0 = r5.f60585c
            androidx.lifecycle.LiveData r0 = r0.v()
            java.lang.Object r0 = r0.f()
            com.tplink.apps.network.manager.context.NetworkConnectionResult r0 = (com.tplink.apps.network.manager.context.NetworkConnectionResult) r0
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f60585c
            boolean r1 = r1.K()
            com.tplink.libtpnetwork.mesh.context.c r2 = r5.f60585c
            boolean r2 = r2.R3()
            com.tplink.apps.network.manager.context.NetworkConnectionResult r3 = com.tplink.apps.network.manager.context.NetworkConnectionResult.INTERNET_UNAVAILABLE
            r4 = 2
            if (r0 == r3) goto L_0x00ad
            com.tplink.apps.network.manager.context.NetworkConnectionResult r3 = com.tplink.apps.network.manager.context.NetworkConnectionResult.UNREACHABLE
            if (r0 != r3) goto L_0x0023
            goto L_0x00ad
        L_0x0023:
            r0 = 3
            if (r1 == 0) goto L_0x0029
            if (r2 == 0) goto L_0x0029
            goto L_0x002b
        L_0x0029:
            if (r1 == 0) goto L_0x002f
        L_0x002b:
            r5.f73922l = r0
            goto L_0x00af
        L_0x002f:
            com.tplink.apps.network.manager.model.GenericDevice r1 = r5.f73920j
            boolean r1 = r1.isMasterDevice()
            if (r1 == 0) goto L_0x003e
            boolean r1 = r5.P()
            if (r1 == 0) goto L_0x003e
            goto L_0x002b
        L_0x003e:
            com.tplink.apps.network.manager.model.GenericDevice r1 = r5.f73920j
            boolean r1 = ld.b.F0(r1)
            if (r1 == 0) goto L_0x0047
            goto L_0x002b
        L_0x0047:
            com.tplink.apps.network.manager.model.GenericDevice r1 = r5.f73920j
            boolean r1 = ld.b.s0(r1)
            if (r1 == 0) goto L_0x0082
            com.tplink.apps.network.manager.model.GenericDevice r1 = r5.f73921k
            if (r1 == 0) goto L_0x0082
            boolean r1 = ld.b.s0(r1)
            if (r1 == 0) goto L_0x0082
            com.tplink.apps.network.manager.model.GenericDevice r0 = r5.f73920j
            com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r0 = ld.b.t(r0)
            boolean r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.isNetworkStatusWeak(r0)
            r2 = 1
            if (r1 == 0) goto L_0x0069
        L_0x0066:
            r5.f73922l = r2
            goto L_0x00af
        L_0x0069:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.LOOP
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x0073
            r0 = 4
            goto L_0x002b
        L_0x0073:
            boolean r0 = r5.f73923m
            if (r0 == 0) goto L_0x0080
            com.tplink.apps.network.manager.model.GenericDevice r0 = r5.f73920j
            boolean r0 = r0.isMasterDevice()
            if (r0 == 0) goto L_0x0080
            goto L_0x0066
        L_0x0080:
            r0 = 0
            goto L_0x002b
        L_0x0082:
            com.tplink.apps.network.manager.model.GenericDevice r1 = r5.f73920j
            boolean r1 = r1.isAgentDevice()
            if (r1 == 0) goto L_0x00a3
            boolean r1 = r5.N()
            if (r1 == 0) goto L_0x00a3
            com.tplink.apps.network.manager.model.GenericDevice r1 = r5.f73920j
            boolean r1 = ld.b.s0(r1)
            if (r1 == 0) goto L_0x00a3
            com.tplink.apps.network.manager.model.GenericDevice r1 = r5.f73921k
            if (r1 == 0) goto L_0x00a3
            boolean r1 = ld.b.s0(r1)
            if (r1 != 0) goto L_0x00a3
            goto L_0x002b
        L_0x00a3:
            com.tplink.apps.network.manager.model.GenericDevice r1 = r5.f73921k
            if (r1 == 0) goto L_0x002b
            boolean r1 = ld.b.s0(r1)
            if (r1 == 0) goto L_0x002b
        L_0x00ad:
            r5.f73922l = r4
        L_0x00af:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.device.viewmodel.q3.Y():void");
    }

    /* access modifiers changed from: private */
    public void Z(List<DeviceEthPortInfo> list) {
        this.f73918h.n(k(list));
    }

    private String j(int i10) {
        String str;
        StringBuilder sb2;
        int i11 = i10 / 86400;
        int i12 = i10 % 86400;
        int i13 = i12 / 3600;
        int i14 = (i12 % 3600) / 60;
        if (i11 > 0) {
            str = ("" + i11 + "d") + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + i13 + "h";
            sb2 = new StringBuilder();
        } else if (i13 > 0) {
            str = "" + i13 + "h";
            sb2 = new StringBuilder();
        } else {
            return i14 + "m";
        }
        sb2.append(str);
        sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        sb2.append(i14);
        sb2.append("m");
        return sb2.toString();
    }

    private List<DeviceEthPortInfo.EthPortInfoBean> k(List<DeviceEthPortInfo> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<DeviceEthPortInfo> it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            DeviceEthPortInfo next = it2.next();
            if (this.f73919i.equals(next.getDeviceId())) {
                arrayList.addAll(next.getPortInfo());
                break;
            }
        }
        return arrayList;
    }

    public LiveData<List<String>> A() {
        return this.f73917g;
    }

    public Pair<Long, Long> C() {
        return this.f73915e.b0();
    }

    public List<d> D() {
        ArrayList arrayList = new ArrayList();
        GenericDevice p10 = p();
        if (p10 == null) {
            return arrayList;
        }
        if (!TextUtils.isEmpty(p10.getFirmwareVersion())) {
            arrayList.add(new d(R.string.common_fw_version, p10.getFirmwareVersion()));
        }
        if (!TextUtils.isEmpty(ld.b.r(p10))) {
            arrayList.add(new d(R.string.common_imei, ld.b.r(p10)));
        }
        return arrayList;
    }

    public String E() {
        return this.f60585c.J0();
    }

    public void G() {
        this.f73920j = p();
        this.f73921k = t();
        if (this.f73920j != null) {
            Y();
        }
    }

    public boolean I() {
        GenericDevice genericDevice = this.f73920j;
        return genericDevice != null && genericDevice.getDeviceId().equals(this.f60585c.r0());
    }

    public boolean J() {
        return this.f73919i.equals(u());
    }

    public boolean K() {
        return this.f60585c.N2() && ld.b.i0(this.f73920j);
    }

    public boolean L() {
        return ld.b.c0(this.f73920j);
    }

    public boolean M() {
        return this.f60585c.S2();
    }

    public boolean N() {
        return this.f60585c.t3();
    }

    public boolean O() {
        return ld.b.l0(this.f73920j);
    }

    public boolean P() {
        return this.f60585c.v4();
    }

    public boolean Q() {
        return this.f73923m;
    }

    public void W(String str) {
        this.f73919i = str;
        G();
    }

    public void X(boolean z10) {
        this.f73923m = z10;
        if (this.f73920j != null) {
            Y();
        }
    }

    public void l(int i10, int i11) {
        H();
        this.f73926p = i10;
        this.f73927q = i11;
        this.f73925o = z.interval(0, 60, TimeUnit.SECONDS, io.reactivex.schedulers.b.d()).doOnNext(new l3(this, new ArrayList())).subscribe();
    }

    public List<d> m() {
        ArrayList arrayList = new ArrayList();
        GenericDevice p10 = p();
        if (p10 == null) {
            return arrayList;
        }
        if (!TextUtils.isEmpty(p10.getDeviceMac())) {
            arrayList.add(new d(R.string.common_mac, p10.getDeviceMac()));
        }
        if (this.f73922l != 2) {
            arrayList.add(new d(R.string.common_ip, p10.getDeviceIp()));
        }
        if (!TextUtils.isEmpty(ld.b.g(p10))) {
            arrayList.add(new d(R.string.device_resource_default_ssid, ld.b.g(p10)));
        }
        if (!TextUtils.isEmpty(ld.b.f(p10))) {
            arrayList.add(new d(R.string.device_resource_default_password, ld.b.f(p10)));
        }
        return arrayList;
    }

    public LiveData<LinkedList<Integer>> n() {
        return this.f73915e.J();
    }

    public GenericDevice o() {
        return this.f73920j;
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        b bVar = this.f73924n;
        if (bVar != null && !bVar.isDisposed()) {
            this.f73924n.dispose();
            this.f73924n = null;
        }
        H();
    }

    public GenericDevice p() {
        return this.f60585c.u().g(this.f73919i);
    }

    public String q() {
        return this.f73919i;
    }

    public List<GenericDevice> r() {
        return this.f60585c.E();
    }

    public List<DeviceEthPortInfo.EthPortInfoBean> s() {
        return k(this.f73915e.S());
    }

    public GenericDevice t() {
        return this.f60585c.j();
    }

    public String u() {
        return this.f60585c.B();
    }

    public LiveData<DeviceResourceInfoBean> v() {
        return r0.b(this.f73915e.N(), new k3(this));
    }

    public int w() {
        return this.f73915e.U();
    }

    public int x() {
        return this.f73922l;
    }

    public LiveData<List<DeviceEthPortInfo.EthPortInfoBean>> y() {
        return this.f73918h;
    }

    public LiveData<Void> z() {
        return this.f73916f;
    }
}
