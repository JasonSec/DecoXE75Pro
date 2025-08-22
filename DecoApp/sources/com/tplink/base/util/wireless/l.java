package com.tplink.base.util.wireless;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.wifi.ScanResult;
import android.net.wifi.SupplicantState;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.tplink.base.entity.ping.PingSetting;
import com.tplink.base.entity.roaming.RoamingParameter;
import com.tplink.base.entity.wireless.roaming.FrequencyType;
import com.tplink.base.entity.wireless.roaming.RoamingInfo;
import com.tplink.base.util.WifiUtil;
import com.tplink.base.util.v;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicLong;

public class l {

    /* renamed from: o  reason: collision with root package name */
    private static l f45723o = null;

    /* renamed from: p  reason: collision with root package name */
    private static final int f45724p = 20;

    /* renamed from: q  reason: collision with root package name */
    private static final int f45725q = -1;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public static volatile int f45726r;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public Timer f45727a;

    /* renamed from: b  reason: collision with root package name */
    private TimerTask f45728b;

    /* renamed from: c  reason: collision with root package name */
    private Process f45729c;

    /* renamed from: d  reason: collision with root package name */
    private volatile boolean f45730d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public Handler f45731e = new Handler();

    /* renamed from: f  reason: collision with root package name */
    private Runnable f45732f;

    /* renamed from: g  reason: collision with root package name */
    private long f45733g = -1;

    /* renamed from: h  reason: collision with root package name */
    private String f45734h = "";

    /* renamed from: i  reason: collision with root package name */
    private String f45735i = "";
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public AtomicLong f45736j = new AtomicLong(0);
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public List<Integer> f45737k = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public List<Integer> f45738l = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public Context f45739m;

    /* renamed from: n  reason: collision with root package name */
    private e f45740n;

    class a extends TimerTask {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f45741a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f45742b;

        a(String str, c cVar) {
            this.f45741a = str;
            this.f45742b = cVar;
        }

        public void run() {
            if (!l.this.p(this.f45741a, this.f45742b) && l.this.f45727a != null) {
                l.this.f45736j.incrementAndGet();
                l.this.f45737k.add(0);
                l.this.f45738l.add(Integer.valueOf(WifiUtil.C(l.this.f45739m)));
                this.f45742b.a(l.this.f45737k, l.this.f45738l);
            }
        }
    }

    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d f45744a;

        b(d dVar) {
            this.f45744a = dVar;
        }

        public void run() {
            l.this.j(this.f45744a);
            l.this.f45731e.postDelayed(this, 20);
        }
    }

    public interface c {
        void a(List<Integer> list, List<Integer> list2);
    }

    public interface d {
        void a(List<RoamingInfo> list);

        void b(RoamingInfo roamingInfo);
    }

    private static class e extends BroadcastReceiver {
        private e() {
        }

        /* synthetic */ e(a aVar) {
            this();
        }

        public void onReceive(Context context, Intent intent) {
            WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
            wifiManager.startScan();
            WifiInfo connectionInfo = wifiManager.getConnectionInfo();
            if (connectionInfo != null) {
                int unused = l.f45726r = connectionInfo.getRssi();
            }
        }
    }

    public l(Context context) {
        this.f45739m = context;
    }

    /* access modifiers changed from: private */
    @RequiresApi(api = 21)
    public void j(@NonNull d dVar) {
        WifiInfo H = WifiUtil.H(this.f45739m);
        String bssid = H.getBSSID();
        if (this.f45730d) {
            dVar.b(new RoamingInfo(l(H.getFrequency()), WifiUtil.G(this.f45739m), WifiUtil.o(this.f45739m), Integer.valueOf(WifiUtil.C(this.f45739m)), Integer.valueOf(WifiUtil.C(this.f45739m))));
        }
        if ((!this.f45730d || !o(H) || !this.f45734h.equals(H.getSSID()) || !this.f45735i.equals(bssid)) && this.f45733g == -1) {
            this.f45736j.set(0);
            this.f45733g = System.nanoTime();
        }
        if (o(H) && this.f45735i != null && !TextUtils.isEmpty(bssid) && !bssid.equals("00:00:00:00:00:00")) {
            if (this.f45735i.equals(bssid)) {
                this.f45733g = -1;
            } else if (this.f45734h.equals(H.getSSID())) {
                v(H, dVar);
                this.f45735i = bssid;
            }
        }
    }

    private int k(int i10, String str) {
        int i11;
        if (f45726r > i10) {
            return f45726r;
        }
        WifiManager wifiManager = (WifiManager) this.f45739m.getApplicationContext().getSystemService("wifi");
        wifiManager.startScan();
        for (ScanResult next : wifiManager.getScanResults()) {
            if (next.BSSID.equals(str) && (i11 = next.level) > i10) {
                return i11;
            }
        }
        WifiInfo connectionInfo = wifiManager.getConnectionInfo();
        return connectionInfo != null ? connectionInfo.getRssi() : i10;
    }

    private FrequencyType l(int i10) {
        return WifiUtil.R(i10) ? FrequencyType.G2_4 : WifiUtil.S(i10) ? FrequencyType.G5 : FrequencyType.G6;
    }

    public static l m(Context context) {
        if (f45723o == null) {
            synchronized (l.class) {
                if (f45723o == null) {
                    f45723o = new l(context);
                }
            }
        }
        return f45723o;
    }

    @RequiresApi(api = 21)
    private static boolean o(WifiInfo wifiInfo) {
        return wifiInfo != null && wifiInfo.getRssi() > -100 && wifiInfo.getFrequency() > 0 && wifiInfo.getNetworkId() > 0 && SupplicantState.COMPLETED.equals(wifiInfo.getSupplicantState());
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0088 A[SYNTHETIC, Splitter:B:37:0x0088] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0090 A[Catch:{ IOException -> 0x008c }] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x009b A[SYNTHETIC, Splitter:B:47:0x009b] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00a3 A[Catch:{ IOException -> 0x009f }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean p(java.lang.String r5, @androidx.annotation.NonNull com.tplink.base.util.wireless.l.c r6) {
        /*
            r4 = this;
            r0 = 0
            r4.f45730d = r0
            r1 = 0
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()     // Catch:{ IOException -> 0x0081, all -> 0x007e }
            java.lang.Process r5 = r2.exec(r5)     // Catch:{ IOException -> 0x0081, all -> 0x007e }
            r4.f45729c = r5     // Catch:{ IOException -> 0x0081, all -> 0x007e }
            java.io.InputStream r5 = r5.getInputStream()     // Catch:{ IOException -> 0x0081, all -> 0x007e }
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch:{ IOException -> 0x007a, all -> 0x0076 }
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch:{ IOException -> 0x007a, all -> 0x0076 }
            r3.<init>(r5)     // Catch:{ IOException -> 0x007a, all -> 0x0076 }
            r2.<init>(r3)     // Catch:{ IOException -> 0x007a, all -> 0x0076 }
        L_0x001c:
            java.lang.String r1 = r2.readLine()     // Catch:{ IOException -> 0x0074, all -> 0x0072 }
            if (r1 == 0) goto L_0x0060
            boolean r3 = android.text.TextUtils.isEmpty(r1)     // Catch:{ IOException -> 0x0074, all -> 0x0072 }
            if (r3 != 0) goto L_0x001c
            java.lang.String r3 = "rtt"
            boolean r3 = r1.contains(r3)     // Catch:{ IOException -> 0x0074, all -> 0x0072 }
            if (r3 == 0) goto L_0x001c
            r3 = 1
            r4.f45730d = r3     // Catch:{ IOException -> 0x0074, all -> 0x0072 }
            java.lang.String r3 = "avg"
            java.lang.Float r1 = com.tplink.base.util.v.g(r1, r3)     // Catch:{ IOException -> 0x0074, all -> 0x0072 }
            float r1 = r1.floatValue()     // Catch:{ IOException -> 0x0074, all -> 0x0072 }
            int r1 = java.lang.Math.round(r1)     // Catch:{ IOException -> 0x0074, all -> 0x0072 }
            java.util.List<java.lang.Integer> r3 = r4.f45737k     // Catch:{ IOException -> 0x0074, all -> 0x0072 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ IOException -> 0x0074, all -> 0x0072 }
            r3.add(r1)     // Catch:{ IOException -> 0x0074, all -> 0x0072 }
            java.util.List<java.lang.Integer> r1 = r4.f45738l     // Catch:{ IOException -> 0x0074, all -> 0x0072 }
            android.content.Context r3 = r4.f45739m     // Catch:{ IOException -> 0x0074, all -> 0x0072 }
            int r3 = com.tplink.base.util.WifiUtil.C(r3)     // Catch:{ IOException -> 0x0074, all -> 0x0072 }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ IOException -> 0x0074, all -> 0x0072 }
            r1.add(r3)     // Catch:{ IOException -> 0x0074, all -> 0x0072 }
            java.util.List<java.lang.Integer> r1 = r4.f45737k     // Catch:{ IOException -> 0x0074, all -> 0x0072 }
            java.util.List<java.lang.Integer> r3 = r4.f45738l     // Catch:{ IOException -> 0x0074, all -> 0x0072 }
            r6.a(r1, r3)     // Catch:{ IOException -> 0x0074, all -> 0x0072 }
        L_0x0060:
            boolean r6 = r4.f45730d     // Catch:{ IOException -> 0x0074, all -> 0x0072 }
            if (r5 == 0) goto L_0x006a
            r5.close()     // Catch:{ IOException -> 0x0068 }
            goto L_0x006a
        L_0x0068:
            r5 = move-exception
            goto L_0x006e
        L_0x006a:
            r2.close()     // Catch:{ IOException -> 0x0068 }
            goto L_0x0071
        L_0x006e:
            r5.printStackTrace()
        L_0x0071:
            return r6
        L_0x0072:
            r6 = move-exception
            goto L_0x0078
        L_0x0074:
            r6 = move-exception
            goto L_0x007c
        L_0x0076:
            r6 = move-exception
            r2 = r1
        L_0x0078:
            r1 = r5
            goto L_0x0099
        L_0x007a:
            r6 = move-exception
            r2 = r1
        L_0x007c:
            r1 = r5
            goto L_0x0083
        L_0x007e:
            r6 = move-exception
            r2 = r1
            goto L_0x0099
        L_0x0081:
            r6 = move-exception
            r2 = r1
        L_0x0083:
            r6.printStackTrace()     // Catch:{ all -> 0x0098 }
            if (r1 == 0) goto L_0x008e
            r1.close()     // Catch:{ IOException -> 0x008c }
            goto L_0x008e
        L_0x008c:
            r5 = move-exception
            goto L_0x0094
        L_0x008e:
            if (r2 == 0) goto L_0x0097
            r2.close()     // Catch:{ IOException -> 0x008c }
            goto L_0x0097
        L_0x0094:
            r5.printStackTrace()
        L_0x0097:
            return r0
        L_0x0098:
            r6 = move-exception
        L_0x0099:
            if (r1 == 0) goto L_0x00a1
            r1.close()     // Catch:{ IOException -> 0x009f }
            goto L_0x00a1
        L_0x009f:
            r5 = move-exception
            goto L_0x00a7
        L_0x00a1:
            if (r2 == 0) goto L_0x00aa
            r2.close()     // Catch:{ IOException -> 0x009f }
            goto L_0x00aa
        L_0x00a7:
            r5.printStackTrace()
        L_0x00aa:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.util.wireless.l.p(java.lang.String, com.tplink.base.util.wireless.l$c):boolean");
    }

    private void q() {
        WifiInfo H = WifiUtil.H(this.f45739m);
        this.f45734h = H.getSSID();
        this.f45735i = H.getBSSID();
    }

    private void s(RoamingParameter roamingParameter, @NonNull c cVar) {
        String e10 = v.e(roamingParameter.getAddress());
        String b10 = v.b(e10, new PingSetting(e10, 1, Integer.valueOf(roamingParameter.getPackageSize()), Float.valueOf(((float) roamingParameter.getInterval().intValue()) * 1.0f), (Integer) null, (Float) null));
        this.f45737k.clear();
        this.f45738l.clear();
        this.f45728b = new a(b10, cVar);
        Timer timer = new Timer();
        this.f45727a = timer;
        timer.schedule(this.f45728b, 1000, (long) (roamingParameter.getInterval().intValue() * 1000));
    }

    @RequiresApi(api = 21)
    private void t(@NonNull d dVar) {
        b bVar = new b(dVar);
        this.f45732f = bVar;
        this.f45731e.post(bVar);
    }

    @RequiresApi(api = 21)
    private void v(WifiInfo wifiInfo, @NonNull d dVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new RoamingInfo(Long.valueOf(this.f45736j.get()), Long.valueOf((System.nanoTime() - this.f45733g) / 1000000)));
        FrequencyType l10 = l(wifiInfo.getFrequency());
        int k10 = k(wifiInfo.getRssi(), wifiInfo.getBSSID());
        arrayList.add(new RoamingInfo(l10, wifiInfo.getSSID(), wifiInfo.getBSSID(), Integer.valueOf(k10), Integer.valueOf(k10)));
        dVar.a(arrayList);
    }

    public long n() {
        long j10 = 0;
        for (Integer intValue : this.f45737k) {
            if (intValue.intValue() == 0) {
                j10++;
            }
        }
        return j10;
    }

    @RequiresApi(api = 21)
    public void r(RoamingParameter roamingParameter, @NonNull c cVar, @NonNull d dVar) {
        e eVar = new e((a) null);
        this.f45740n = eVar;
        this.f45739m.registerReceiver(eVar, new IntentFilter("android.net.wifi.SCAN_RESULTS"));
        ((WifiManager) this.f45739m.getApplicationContext().getSystemService("wifi")).startScan();
        q();
        t(dVar);
        s(roamingParameter, cVar);
    }

    public void u() {
        Handler handler = this.f45731e;
        if (handler != null) {
            handler.removeCallbacks(this.f45732f);
        }
        Process process = this.f45729c;
        if (process != null) {
            process.destroy();
        }
        TimerTask timerTask = this.f45728b;
        if (timerTask != null) {
            timerTask.cancel();
        }
        Timer timer = this.f45727a;
        if (timer != null) {
            timer.cancel();
            this.f45727a = null;
        }
        e eVar = this.f45740n;
        if (eVar != null) {
            this.f45739m.unregisterReceiver(eVar);
            this.f45740n = null;
        }
    }
}
