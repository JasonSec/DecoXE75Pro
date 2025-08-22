package com.tplink.base.module;

import android.content.Context;
import android.content.Intent;
import android.net.DhcpInfo;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Parcelable;
import com.tplink.base.entity.wifi.SimpleWifiMessage;
import com.tplink.base.module.WifiResponse;
import com.tplink.base.util.WifiUtil;
import com.tplink.base.util.q;
import java.util.HashMap;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

public class r {

    /* renamed from: a  reason: collision with root package name */
    private int f45234a = 30000;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public HashMap<String, ScanResult> f45235b = new HashMap<>();
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public ScanResult f45236c = null;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public Boolean f45237d = Boolean.FALSE;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public Timer f45238e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public Context f45239f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public com.tplink.base.lib.b<WifiResponse> f45240g = new com.tplink.base.lib.b<>();

    /* renamed from: h  reason: collision with root package name */
    private com.tplink.base.lib.b<Integer> f45241h = new com.tplink.base.lib.b<>();

    /* renamed from: i  reason: collision with root package name */
    private com.tplink.base.lib.b<Integer> f45242i = new com.tplink.base.lib.b<>();

    /* renamed from: j  reason: collision with root package name */
    private com.tplink.base.lib.b<Integer> f45243j = new com.tplink.base.lib.b<>();

    /* renamed from: k  reason: collision with root package name */
    private com.tplink.base.lib.b<Integer> f45244k = new com.tplink.base.lib.b<>();

    /* renamed from: l  reason: collision with root package name */
    private WifiUtil.b f45245l = new a();

    class a implements WifiUtil.b {
        a() {
        }

        public void a(int i10) {
            if (i10 == 1) {
                r.this.f45240g.n(new WifiResponse(WifiResponse.WifiStateResult.WIFI_SUPPLICANT_STATE_ERROR, (Object) null));
                ScanResult unused = r.this.f45236c = null;
                if (r.this.f45238e != null) {
                    r.this.f45238e.cancel();
                    Timer unused2 = r.this.f45238e = null;
                }
            }
        }

        public void b(Boolean bool) {
            HashMap hashMap = new HashMap();
            hashMap.put("isConfirmed", bool);
            r.this.f45240g.n(new WifiResponse(WifiResponse.WifiStateResult.WIFI_GPS_SERVICE_CONFIRMED, hashMap));
        }

        public void c(WifiInfo wifiInfo) {
            r.this.f45240g.n(new WifiResponse(WifiResponse.WifiStateResult.WIFI_CONNECTION_INFO, wifiInfo));
        }

        public void d(List<ScanResult> list) {
            boolean z10 = r.this.f45236c == null;
            if (!list.isEmpty()) {
                r.this.f45235b.clear();
                for (ScanResult next : list) {
                    r.this.f45235b.put(next.BSSID, next);
                    if (r.this.f45236c != null && next.BSSID.equals(r.this.f45236c.BSSID)) {
                        z10 = true;
                    }
                }
            }
            if (!z10) {
                r.this.f45240g.n(new WifiResponse(WifiResponse.WifiStateResult.WIFI_SUPPLICANT_CONNECT_ERROR, (Object) null));
                ScanResult unused = r.this.f45236c = null;
                if (r.this.f45238e != null) {
                    r.this.f45238e.cancel();
                    Timer unused2 = r.this.f45238e = null;
                }
            }
            r.this.f45240g.n(new WifiResponse(WifiResponse.WifiStateResult.WIFI_SCAN_RESULTS, list));
        }

        public void e(WifiInfo wifiInfo) {
        }

        public void f(Boolean bool) {
            com.tplink.base.lib.b bVar;
            WifiResponse wifiResponse;
            if (bool != r.this.f45237d) {
                Boolean unused = r.this.f45237d = bool;
                HashMap hashMap = new HashMap();
                hashMap.put("isWifiEnabled", bool);
                if (bool.booleanValue()) {
                    bVar = r.this.f45240g;
                    wifiResponse = new WifiResponse(WifiResponse.WifiStateResult.WIFI_STATE_CHANGED_CONNECT, hashMap);
                } else {
                    bVar = r.this.f45240g;
                    wifiResponse = new WifiResponse(WifiResponse.WifiStateResult.WIFI_STATE_CHANGED_DIS_CONNECT, hashMap);
                }
                bVar.n(wifiResponse);
            }
        }

        public void g(WifiManager wifiManager, Intent intent) {
            com.tplink.base.lib.b bVar;
            WifiResponse wifiResponse;
            Parcelable parcelableExtra = intent.getParcelableExtra("networkInfo");
            if (parcelableExtra != null) {
                if (((NetworkInfo) parcelableExtra).getState() == NetworkInfo.State.CONNECTED) {
                    bVar = r.this.f45240g;
                    wifiResponse = new WifiResponse(WifiResponse.WifiStateResult.CONNECTIVITY_CHANGED_CONNECT, (Object) null);
                } else {
                    bVar = r.this.f45240g;
                    wifiResponse = new WifiResponse(WifiResponse.WifiStateResult.CONNECTIVITY_CHANGED_DISCONNECT, (Object) null);
                }
                bVar.n(wifiResponse);
            }
            NetworkInfo B = WifiUtil.B(r.this.f45239f);
            if (B != null && B.isAvailable() && B.getType() == 1 && r.this.f45236c != null && r.this.f45236c.BSSID.equals(wifiManager.getConnectionInfo().getBSSID())) {
                ScanResult unused = r.this.f45236c = null;
                if (r.this.f45238e != null) {
                    r.this.f45238e.cancel();
                    Timer unused2 = r.this.f45238e = null;
                }
            }
        }

        public void h() {
            r.this.f45240g.n(new WifiResponse(WifiResponse.WifiStateResult.WIFI_START_SCAN_FAILED, (Object) null));
        }
    }

    class b extends TimerTask {
        b() {
        }

        public void run() {
            r.this.f45240g.n(new WifiResponse(WifiResponse.WifiStateResult.WIFI_SUPPLICANT_STATE_TIMEOUT, (Object) null));
            ScanResult unused = r.this.f45236c = null;
            WifiUtil.m(r.this.f45239f);
            r.this.f45238e.cancel();
            Timer unused2 = r.this.f45238e = null;
        }
    }

    public r(Context context) {
        this.f45239f = context;
    }

    public boolean A() {
        return WifiUtil.i0(this.f45239f, true);
    }

    public void B() {
    }

    public void C() {
        WifiUtil.j0(this.f45239f);
    }

    public void D() {
        WifiUtil.k0(this.f45239f);
    }

    public void E(Context context) {
        WifiUtil.l0(context, this.f45245l);
        WifiUtil.m0(context);
    }

    public void j(String str) {
        com.tplink.base.lib.b<Integer> bVar;
        int i10;
        com.tplink.base.lib.b<Integer> bVar2;
        int i11;
        SimpleWifiMessage simpleWifiMessage = (SimpleWifiMessage) q.f(str, SimpleWifiMessage.class);
        if (simpleWifiMessage == null) {
            bVar2 = this.f45244k;
            i11 = 1;
        } else if (!this.f45235b.containsKey(simpleWifiMessage.getBssid())) {
            bVar2 = this.f45244k;
            i11 = 2;
        } else {
            if (WifiUtil.e0(this.f45239f, this.f45235b.get(simpleWifiMessage.getBssid()))) {
                bVar = this.f45244k;
                i10 = 0;
            } else {
                bVar = this.f45244k;
                i10 = 3;
            }
            bVar.n(Integer.valueOf(i10));
            return;
        }
        bVar2.n(Integer.valueOf(i11));
    }

    public void k(String str) {
        com.tplink.base.lib.b<Integer> bVar;
        int i10;
        com.tplink.base.lib.b<Integer> bVar2;
        int i11;
        SimpleWifiMessage simpleWifiMessage = (SimpleWifiMessage) q.f(str, SimpleWifiMessage.class);
        if (simpleWifiMessage == null) {
            bVar2 = this.f45243j;
            i11 = 1;
        } else if (!this.f45235b.containsKey(simpleWifiMessage.getBssid())) {
            bVar2 = this.f45243j;
            i11 = 2;
        } else {
            if (WifiUtil.f(this.f45239f, this.f45235b.get(simpleWifiMessage.getBssid()))) {
                bVar = this.f45243j;
                i10 = 0;
            } else {
                bVar = this.f45243j;
                i10 = 3;
            }
            bVar.n(Integer.valueOf(i10));
            return;
        }
        bVar2.n(Integer.valueOf(i11));
    }

    public boolean l() {
        return WifiUtil.h(this.f45239f);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v10, resolved type: int} */
    /* JADX WARNING: type inference failed for: r0v1 */
    /* JADX WARNING: type inference failed for: r0v2 */
    /* JADX WARNING: type inference failed for: r0v9 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void m(java.lang.String r8) {
        /*
            r7 = this;
            java.lang.Class<com.tplink.base.entity.wifi.SimpleWifiMessage> r0 = com.tplink.base.entity.wifi.SimpleWifiMessage.class
            java.lang.Object r8 = com.tplink.base.util.q.f(r8, r0)
            com.tplink.base.entity.wifi.SimpleWifiMessage r8 = (com.tplink.base.entity.wifi.SimpleWifiMessage) r8
            r0 = 1
            if (r8 != 0) goto L_0x0015
            com.tplink.base.lib.b<java.lang.Integer> r8 = r7.f45241h
        L_0x000d:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r8.n(r0)
            return
        L_0x0015:
            java.util.HashMap<java.lang.String, android.net.wifi.ScanResult> r1 = r7.f45235b
            java.lang.String r2 = r8.getBssid()
            boolean r1 = r1.containsKey(r2)
            if (r1 != 0) goto L_0x0025
            com.tplink.base.lib.b<java.lang.Integer> r8 = r7.f45241h
            r0 = 2
            goto L_0x000d
        L_0x0025:
            java.util.HashMap<java.lang.String, android.net.wifi.ScanResult> r1 = r7.f45235b
            java.lang.String r2 = r8.getBssid()
            java.lang.Object r1 = r1.get(r2)
            android.net.wifi.ScanResult r1 = (android.net.wifi.ScanResult) r1
            java.util.HashMap<java.lang.String, android.net.wifi.ScanResult> r2 = r7.f45235b
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L_0x003b:
            boolean r3 = r2.hasNext()
            r4 = 0
            if (r3 == 0) goto L_0x0063
            java.lang.Object r3 = r2.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r3 = r3.getValue()
            android.net.wifi.ScanResult r3 = (android.net.wifi.ScanResult) r3
            java.lang.String r5 = r1.SSID
            java.lang.String r6 = r3.SSID
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x003b
            java.lang.String r5 = r1.BSSID
            java.lang.String r3 = r3.BSSID
            boolean r3 = r5.equals(r3)
            if (r3 != 0) goto L_0x003b
            goto L_0x0064
        L_0x0063:
            r0 = r4
        L_0x0064:
            android.content.Context r2 = r7.f45239f
            java.lang.String r8 = r8.getPassword()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r8 = com.tplink.base.util.WifiUtil.j(r2, r1, r8, r0)
            if (r8 == 0) goto L_0x009c
            java.util.Timer r8 = r7.f45238e
            if (r8 == 0) goto L_0x007e
            r8.cancel()
            r8 = 0
            r7.f45238e = r8
        L_0x007e:
            r7.f45236c = r1
            com.tplink.base.lib.b<java.lang.Integer> r8 = r7.f45241h
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r8.n(r0)
            java.util.Timer r8 = new java.util.Timer
            r8.<init>()
            r7.f45238e = r8
            com.tplink.base.module.r$b r0 = new com.tplink.base.module.r$b
            r0.<init>()
            int r1 = r7.f45234a
            long r1 = (long) r1
            r8.schedule(r0, r1)
            goto L_0x00a6
        L_0x009c:
            com.tplink.base.lib.b<java.lang.Integer> r8 = r7.f45241h
            r0 = 3
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r8.n(r0)
        L_0x00a6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.module.r.m(java.lang.String):void");
    }

    public void n(String str) {
        com.tplink.base.lib.b<Integer> bVar;
        int i10;
        com.tplink.base.lib.b<Integer> bVar2;
        int i11;
        SimpleWifiMessage simpleWifiMessage = (SimpleWifiMessage) q.f(str, SimpleWifiMessage.class);
        if (simpleWifiMessage == null) {
            bVar2 = this.f45242i;
            i11 = 1;
        } else if (!this.f45235b.containsKey(simpleWifiMessage.getBssid())) {
            bVar2 = this.f45242i;
            i11 = 2;
        } else {
            if (WifiUtil.g0(this.f45239f, this.f45235b.get(simpleWifiMessage.getBssid()))) {
                bVar = this.f45242i;
                i10 = 0;
            } else {
                bVar = this.f45242i;
                i10 = 3;
            }
            bVar.n(Integer.valueOf(i10));
            return;
        }
        bVar2.n(Integer.valueOf(i11));
    }

    public boolean o() {
        return WifiUtil.m(this.f45239f);
    }

    public com.tplink.base.lib.b<Integer> p() {
        return this.f45244k;
    }

    public com.tplink.base.lib.b<Integer> q() {
        return this.f45243j;
    }

    public com.tplink.base.lib.b<Integer> r() {
        return this.f45241h;
    }

    public WifiInfo s() {
        return WifiUtil.H(this.f45239f);
    }

    public DhcpInfo t() {
        if (!WifiUtil.W(this.f45239f)) {
            return null;
        }
        return WifiUtil.t(this.f45239f);
    }

    public com.tplink.base.lib.b<Integer> u() {
        return this.f45242i;
    }

    public void v() {
        WifiUtil.s(this.f45239f);
    }

    public com.tplink.base.lib.b<WifiResponse> w() {
        return this.f45240g;
    }

    public boolean x() {
        return WifiUtil.Y(this.f45239f);
    }

    public void y(Context context) {
        this.f45237d = Boolean.valueOf(WifiUtil.Y(context));
        WifiUtil.c0(context, this.f45245l);
        WifiUtil.d0(context);
    }

    public boolean z() {
        return WifiUtil.i0(this.f45239f, true);
    }
}
