package com.tplink.base.util.wireless.acceptance;

import android.content.Context;
import android.content.Intent;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import androidx.annotation.NonNull;
import com.tplink.base.util.WifiUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.CountDownLatch;

public class a extends b {
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public static final String f45535m = "a";
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public Context f45536a;

    /* renamed from: b  reason: collision with root package name */
    private int f45537b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public long f45538c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public List<Long> f45539d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    private d f45540e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public long f45541f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public WifiConfiguration f45542g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public boolean f45543h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public Timer f45544i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public CountDownLatch f45545j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public boolean f45546k = false;

    /* renamed from: l  reason: collision with root package name */
    private WifiUtil.b f45547l = new C0397a();

    /* renamed from: com.tplink.base.util.wireless.acceptance.a$a  reason: collision with other inner class name */
    class C0397a implements WifiUtil.b {
        C0397a() {
        }

        public void a(int i10) {
        }

        public void b(Boolean bool) {
        }

        public void c(WifiInfo wifiInfo) {
        }

        public void d(List<ScanResult> list) {
        }

        public void e(WifiInfo wifiInfo) {
        }

        public void f(Boolean bool) {
            int I = WifiUtil.I(a.this.f45536a);
            if (I == 1 || I == 0) {
                td.a.g(a.f45535m, "AP CONNECTIVITY TEST FAILED");
                a.this.s(true);
            }
        }

        public void g(WifiManager wifiManager, Intent intent) {
            if (((NetworkInfo) intent.getParcelableExtra("networkInfo")) != null && WifiUtil.X(a.this.f45536a) != a.this.f45543h) {
                if (a.this.f45544i != null) {
                    a.this.f45544i.cancel();
                    a.this.f45544i.purge();
                }
                if (WifiUtil.X(a.this.f45536a)) {
                    if (a.this.f45541f != 0) {
                        boolean unused = a.this.f45543h = true;
                        a.this.f45539d.add(Long.valueOf(System.currentTimeMillis() - a.this.f45541f));
                        a.this.t();
                        if (a.this.f45545j == null || a.this.f45545j.getCount() <= 0 || a.this.f45546k) {
                            a.this.s(false);
                            return;
                        }
                        WifiUtil.m(a.this.f45536a);
                        a.this.r(false);
                    }
                } else if (a.this.f45546k) {
                    a.this.s(false);
                } else {
                    boolean unused2 = a.this.f45543h = false;
                    long unused3 = a.this.f45541f = System.currentTimeMillis();
                    if (a.this.f45542g != null) {
                        WifiUtil.n(a.this.f45536a, a.this.f45542g.networkId, true);
                    }
                    a.this.r(true);
                }
            }
        }

        public void h() {
        }
    }

    class b extends TimerTask {
        b() {
        }

        public void run() {
            if (a.this.f45546k) {
                a.this.s(false);
            } else if (!WifiUtil.X(a.this.f45536a)) {
                boolean unused = a.this.f45543h = false;
                long unused2 = a.this.f45541f = System.currentTimeMillis();
                if (a.this.f45542g != null) {
                    WifiUtil.n(a.this.f45536a, a.this.f45542g.networkId, true);
                }
                a.this.r(true);
            }
        }
    }

    class c extends TimerTask {
        c() {
        }

        public void run() {
            if (a.this.f45546k) {
                a.this.s(false);
            } else if (WifiUtil.X(a.this.f45536a)) {
                boolean unused = a.this.f45543h = true;
                a.this.f45539d.add(Long.valueOf(a.this.f45538c + 1));
                a.this.t();
                if (a.this.f45545j == null || a.this.f45545j.getCount() <= 0) {
                    a.this.s(false);
                    return;
                }
                WifiUtil.m(a.this.f45536a);
                a.this.r(false);
            }
        }
    }

    public interface d {
        void a(List<Long> list);

        void b();

        void onStart();
    }

    public a(Context context, int i10, long j10, @NonNull d dVar) {
        this.f45536a = context;
        this.f45537b = i10;
        this.f45538c = j10;
        this.f45540e = dVar;
    }

    /* access modifiers changed from: private */
    public void r(boolean z10) {
        this.f45544i = new Timer();
        this.f45544i.schedule(z10 ? new b() : new c(), this.f45538c);
    }

    /* access modifiers changed from: private */
    public void s(boolean z10) {
        Timer timer = this.f45544i;
        if (timer != null) {
            timer.cancel();
            this.f45544i.purge();
        }
        WifiUtil.l0(this.f45536a, this.f45547l);
        d dVar = this.f45540e;
        if (dVar != null) {
            if (z10) {
                dVar.b();
            } else {
                dVar.a(this.f45539d);
            }
        }
        while (true) {
            CountDownLatch countDownLatch = this.f45545j;
            if (countDownLatch != null && countDownLatch.getCount() > 0) {
                this.f45545j.countDown();
            } else {
                return;
            }
        }
    }

    /* access modifiers changed from: private */
    public void t() {
        CountDownLatch countDownLatch = this.f45545j;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }

    public void a() {
        this.f45546k = true;
        WifiUtil.l0(this.f45536a, this.f45547l);
    }

    public void b() {
        d dVar = this.f45540e;
        if (dVar != null) {
            dVar.onStart();
        }
        this.f45543h = true;
        Context context = this.f45536a;
        this.f45542g = WifiUtil.r(context, WifiUtil.G(context), WifiUtil.o(this.f45536a));
        this.f45545j = new CountDownLatch(this.f45537b);
        WifiUtil.c0(this.f45536a, this.f45547l);
        WifiUtil.m(this.f45536a);
        r(false);
        try {
            this.f45545j.await();
        } catch (InterruptedException e10) {
            td.a.g(f45535m, e10.getMessage());
        }
    }
}
