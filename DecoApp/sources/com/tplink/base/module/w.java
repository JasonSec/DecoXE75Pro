package com.tplink.base.module;

import android.content.Context;
import android.net.wifi.WifiInfo;
import androidx.annotation.RequiresApi;
import com.tplink.base.entity.wireless.wirelessdata.ApTestData;
import com.tplink.base.entity.wireless.wirelessdata.DeviceListData;
import com.tplink.base.entity.wireless.wirelessdata.NetworkData;
import com.tplink.base.entity.wireless.wirelessdata.PingTestData;
import com.tplink.base.entity.wireless.wirelessdata.SafeData;
import com.tplink.base.entity.wireless.wirelessdata.SpeedData;
import com.tplink.base.entity.wireless.wirelessdata.SpeedRealtimeData;
import com.tplink.base.entity.wireless.wirelessdata.WebTestData;
import com.tplink.base.entity.wireless.wirelessdata.WiFiData;
import com.tplink.base.entity.wireless.wirelessdata.interference.InterferenceData;
import com.tplink.base.entity.wireless.wirelessdata.interference.InterferenceInfo;
import com.tplink.base.util.WifiUtil;
import com.tplink.base.util.wireless.f;
import com.tplink.base.util.wireless.k;
import com.tplink.base.util.wireless.m;
import com.tplink.base.util.wireless.n;
import com.tplink.base.util.wireless.t;
import com.tplink.base.util.wireless.x;
import com.tplink.cloud.bean.tool.result.ConnectionIpInfoResult;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

public class w {

    /* renamed from: v  reason: collision with root package name */
    private static final String f45252v = "w";

    /* renamed from: a  reason: collision with root package name */
    private m f45253a = null;

    /* renamed from: b  reason: collision with root package name */
    private com.tplink.base.util.wireless.a f45254b = null;

    /* renamed from: c  reason: collision with root package name */
    private f f45255c = null;

    /* renamed from: d  reason: collision with root package name */
    private x f45256d = null;

    /* renamed from: e  reason: collision with root package name */
    private k f45257e = null;

    /* renamed from: f  reason: collision with root package name */
    private t f45258f = null;

    /* renamed from: g  reason: collision with root package name */
    private n f45259g = null;

    /* renamed from: h  reason: collision with root package name */
    private n f45260h = null;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public com.tplink.base.lib.b<Integer> f45261i = new com.tplink.base.lib.b<>();

    /* renamed from: j  reason: collision with root package name */
    private com.tplink.base.lib.b<SafeData> f45262j = new com.tplink.base.lib.b<>();
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public com.tplink.base.lib.b<SpeedRealtimeData> f45263k = new com.tplink.base.lib.b<>();
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public com.tplink.base.lib.b<SpeedRealtimeData> f45264l = new com.tplink.base.lib.b<>();
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public com.tplink.base.lib.b<SpeedData> f45265m = new com.tplink.base.lib.b<>();

    /* renamed from: n  reason: collision with root package name */
    private com.tplink.base.lib.b<PingTestData> f45266n = new com.tplink.base.lib.b<>();
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public com.tplink.base.lib.b<InterferenceData> f45267o = new com.tplink.base.lib.b<>();
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public com.tplink.base.lib.b<List<InterferenceInfo>> f45268p = new com.tplink.base.lib.b<>();

    /* renamed from: q  reason: collision with root package name */
    private com.tplink.base.lib.b<ArrayList<WebTestData>> f45269q = new com.tplink.base.lib.b<>();

    /* renamed from: r  reason: collision with root package name */
    private com.tplink.base.lib.b<ApTestData> f45270r = new com.tplink.base.lib.b<>();

    /* renamed from: s  reason: collision with root package name */
    private com.tplink.base.lib.b<DeviceListData> f45271s = new com.tplink.base.lib.b<>();

    /* renamed from: t  reason: collision with root package name */
    private com.tplink.base.lib.b<DeviceListData> f45272t = new com.tplink.base.lib.b<>();

    /* renamed from: u  reason: collision with root package name */
    private WeakReference<Context> f45273u;

    class a implements t.c {
        a() {
        }

        public void a(SpeedData speedData, boolean z10) {
            td.a.c("speed test finish " + speedData + z10);
            if (!z10) {
                w.this.f45261i.n(-1000);
            } else {
                w.this.f45265m.n(speedData);
            }
            td.a.c("examine Speed finish " + pd.a.e());
            w.this.T();
        }

        public void b(float f10) {
            w.this.f45263k.n(new SpeedRealtimeData(f10, false));
        }

        public void c(float f10) {
            w.this.f45264l.n(new SpeedRealtimeData(f10, false));
        }

        public void d(float f10, boolean z10) {
            td.a.c("speed down finish " + f10 + z10);
            w.this.f45264l.n(new SpeedRealtimeData(f10, true));
        }
    }

    class b implements f.d {
        b() {
        }

        public void a(InterferenceData interferenceData) {
            w.this.f45267o.n(interferenceData);
            w.this.Q();
        }

        public void b(List<InterferenceInfo> list) {
        }

        public void c() {
            td.a.c("WirelessErrorCode.INTERFERENCE_TEST_ERROR");
            w.this.f45261i.n(-1003);
            w.this.Q();
        }
    }

    class c implements f.d {
        c() {
        }

        public void a(InterferenceData interferenceData) {
        }

        public void b(List<InterferenceInfo> list) {
            w.this.f45268p.n(list);
        }

        public void c() {
            w.this.f45261i.n(-1003);
        }
    }

    public w(Context context) {
        this.f45273u = new WeakReference<>(context);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J(ArrayList arrayList, boolean z10) {
        if (!z10) {
            this.f45261i.n(-1005);
        } else {
            int i10 = 0;
            long j10 = 0;
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                j10 += ((Long) arrayList.get(i11)).longValue();
            }
            ApTestData apTestData = new ApTestData();
            apTestData.connectResult = z10;
            if (arrayList.size() != 0) {
                i10 = (int) (j10 / ((long) arrayList.size()));
            }
            apTestData.connectTime = i10;
            this.f45270r.n(apTestData);
        }
        P();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K(PingTestData pingTestData) {
        this.f45266n.n(pingTestData);
        R();
        td.a.c("examine ping finish " + pd.a.e());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L(SafeData safeData) {
        this.f45262j.n(safeData);
        S();
        td.a.c("examine safe finish " + pd.a.e());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M(ArrayList arrayList, boolean z10) {
        if (z10) {
            this.f45269q.n(arrayList);
        } else {
            this.f45261i.n(-1004);
        }
        U();
    }

    private void P() {
        com.tplink.base.util.wireless.a aVar = this.f45254b;
        if (aVar != null) {
            aVar.q();
            this.f45254b = null;
        }
    }

    /* access modifiers changed from: private */
    public void Q() {
        f fVar = this.f45255c;
        if (fVar != null) {
            fVar.n();
            this.f45255c = null;
        }
    }

    private void R() {
        k kVar = this.f45257e;
        if (kVar != null) {
            kVar.h();
            this.f45257e = null;
        }
    }

    private void S() {
        m mVar = this.f45253a;
        if (mVar != null) {
            mVar.h();
            this.f45253a = null;
        }
    }

    /* access modifiers changed from: private */
    public void T() {
        t tVar = this.f45258f;
        if (tVar != null) {
            tVar.k();
            this.f45258f = null;
        }
    }

    private void U() {
        x xVar = this.f45256d;
        if (xVar != null) {
            xVar.w();
            this.f45256d = null;
        }
    }

    public void A(String str) {
        S();
        m mVar = new m(this.f45273u.get());
        this.f45253a = mVar;
        mVar.f(new s(this));
        this.f45253a.g(str);
        td.a.c("examine safe start " + pd.a.e());
    }

    public com.tplink.base.lib.b<SafeData> B() {
        return this.f45262j;
    }

    public com.tplink.base.lib.b<SpeedRealtimeData> C() {
        return this.f45264l;
    }

    public void D(ConnectionIpInfoResult connectionIpInfoResult) {
        T();
        t tVar = new t(this.f45273u.get());
        this.f45258f = tVar;
        tVar.i(new a());
        this.f45258f.j(connectionIpInfoResult);
        td.a.c("examine Speed start " + pd.a.e());
    }

    public com.tplink.base.lib.b<SpeedData> E() {
        return this.f45265m;
    }

    public com.tplink.base.lib.b<SpeedRealtimeData> F() {
        return this.f45263k;
    }

    public void G() {
        U();
        x xVar = new x(this.f45273u.get());
        this.f45256d = xVar;
        xVar.u(new v(this));
        this.f45256d.v();
    }

    public com.tplink.base.lib.b<ArrayList<WebTestData>> H() {
        return this.f45269q;
    }

    @RequiresApi(api = 21)
    public WiFiData I() {
        if (!WifiUtil.W(this.f45273u.get())) {
            return null;
        }
        WifiInfo H = WifiUtil.H(this.f45273u.get());
        return new WiFiData(WifiUtil.G(this.f45273u.get()), WifiUtil.o(this.f45273u.get()), WifiUtil.C(this.f45273u.get()), WifiUtil.x(this.f45273u.get()), WifiUtil.q(H.getFrequency()), WifiUtil.y(this.f45273u.get()), WifiUtil.w(this.f45273u.get()), WifiUtil.u(this.f45273u.get()), p(H.getFrequency()));
    }

    public void N() {
        n nVar = this.f45259g;
        if (nVar != null) {
            nVar.r();
            this.f45259g = null;
        }
        n nVar2 = new n(this.f45273u.get());
        this.f45259g = nVar2;
        nVar2.o(this.f45271s);
        this.f45259g.n(0);
        this.f45259g.q();
        this.f45261i.n(0);
    }

    public void O() {
        n nVar = this.f45260h;
        if (nVar != null) {
            nVar.r();
            this.f45260h = null;
        }
        n nVar2 = new n(this.f45273u.get());
        this.f45260h = nVar2;
        nVar2.p(this.f45272t);
        this.f45260h.n(1);
        this.f45260h.q();
        this.f45261i.n(0);
    }

    public void V() {
        f fVar = this.f45255c;
        if (fVar != null) {
            fVar.n();
            this.f45255c = null;
        }
    }

    public void W() {
        n nVar = this.f45259g;
        if (nVar != null) {
            nVar.r();
            this.f45259g = null;
        }
        this.f45261i.n(0);
    }

    public void X() {
        n nVar = this.f45260h;
        if (nVar != null) {
            nVar.r();
            this.f45260h = null;
        }
        this.f45261i.n(0);
    }

    public void Y() {
        try {
            S();
            P();
            Q();
            U();
            R();
            T();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        this.f45261i.n(0);
    }

    public void m() {
        P();
        com.tplink.base.util.wireless.a aVar = new com.tplink.base.util.wireless.a(this.f45273u.get());
        this.f45254b = aVar;
        aVar.o(new u(this));
        this.f45254b.p();
    }

    public com.tplink.base.lib.b<ApTestData> n() {
        return this.f45270r;
    }

    public com.tplink.base.lib.b<Integer> o() {
        return this.f45261i;
    }

    public String p(int i10) {
        return WifiUtil.R(i10) ? "2.4G" : WifiUtil.S(i10) ? "5G" : "6G";
    }

    public com.tplink.base.lib.b<DeviceListData> q() {
        return this.f45271s;
    }

    public com.tplink.base.lib.b<DeviceListData> r() {
        return this.f45272t;
    }

    public void s() {
        Q();
        f fVar = new f(this.f45273u.get());
        this.f45255c = fVar;
        fVar.l(new c());
        this.f45255c.m();
    }

    public void t() {
        if (!WifiUtil.W(this.f45273u.get())) {
            this.f45261i.n(-1002);
            return;
        }
        Q();
        f fVar = new f(this.f45273u.get());
        this.f45255c = fVar;
        fVar.l(new b());
        this.f45255c.m();
    }

    public com.tplink.base.lib.b<List<InterferenceInfo>> u() {
        return this.f45268p;
    }

    public com.tplink.base.lib.b<InterferenceData> v() {
        return this.f45267o;
    }

    public NetworkData w() {
        NetworkData networkData = new NetworkData(WifiUtil.x(this.f45273u.get()), WifiUtil.z(this.f45273u.get()), "", WifiUtil.y(this.f45273u.get()), WifiUtil.w(this.f45273u.get()), WifiUtil.u(this.f45273u.get()), "", "");
        networkData.encryption = WifiUtil.E(this.f45273u.get());
        networkData.operator = "";
        return networkData;
    }

    public void x(String str, int i10) {
        R();
        k kVar = new k(this.f45273u.get(), str, i10);
        this.f45257e = kVar;
        kVar.f(new t(this));
        this.f45257e.g();
        td.a.c("examine ping start " + pd.a.e());
    }

    public com.tplink.base.lib.b<PingTestData> y() {
        return this.f45266n;
    }

    public int z(Context context) {
        return WifiUtil.C(context);
    }
}
