package com.tplink.base.util.wireless.acceptance;

import android.content.Context;
import android.content.Intent;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.tplink.base.util.WifiUtil;
import java.util.List;
import java.util.concurrent.CountDownLatch;

public class c extends b {

    /* renamed from: k  reason: collision with root package name */
    private static final String f45551k = "c";
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public Context f45552a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public int f45553b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public int f45554c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public int f45555d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public int f45556e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public b f45557f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public WifiInfo f45558g;

    /* renamed from: h  reason: collision with root package name */
    private CountDownLatch f45559h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public boolean f45560i = false;

    /* renamed from: j  reason: collision with root package name */
    private WifiUtil.b f45561j = new a();

    class a implements WifiUtil.b {
        a() {
        }

        public void a(int i10) {
        }

        public void b(Boolean bool) {
        }

        public void c(WifiInfo wifiInfo) {
            WifiInfo unused = c.this.f45558g = wifiInfo;
            if (c.this.f45560i) {
                c.this.o();
            } else {
                WifiUtil.j0(c.this.f45552a);
            }
        }

        @RequiresApi(api = 21)
        public void d(List<ScanResult> list) {
            if (c.this.f45560i) {
                c.this.o();
            } else if (c.this.f45558g == null || list == null) {
                WifiUtil.s(c.this.f45552a);
            } else {
                int frequency = c.this.f45558g.getFrequency();
                int i10 = 0;
                int i11 = 0;
                for (ScanResult next : list) {
                    if (c.this.f45560i) {
                        break;
                    }
                    int i12 = next.level;
                    if (i12 >= -100 && i12 <= 0 && !next.BSSID.equals(c.this.f45558g.getBSSID())) {
                        int i13 = next.level;
                        int i14 = next.frequency;
                        if (i14 == frequency && i13 >= c.this.f45553b) {
                            i10 += i13;
                            c.j(c.this);
                        }
                        if (WifiUtil.F(i14) == WifiUtil.F(frequency) && i14 != frequency && i13 >= c.this.f45554c) {
                            i11 += i13;
                            c.m(c.this);
                        }
                    }
                }
                b n10 = c.this.f45557f;
                int i15 = c.this.f45555d;
                int l10 = c.this.f45556e;
                String str = "--";
                String valueOf = c.this.f45555d == 0 ? str : String.valueOf(i10 / c.this.f45555d);
                if (c.this.f45556e != 0) {
                    str = String.valueOf(i11 / c.this.f45556e);
                }
                n10.a(i15, l10, valueOf, str);
                c.this.o();
            }
        }

        public void e(WifiInfo wifiInfo) {
        }

        public void f(Boolean bool) {
        }

        public void g(WifiManager wifiManager, Intent intent) {
        }

        public void h() {
        }
    }

    public interface b {
        void a(int i10, int i11, String str, String str2);

        void onStart();
    }

    public c(Context context, int i10, int i11, @NonNull b bVar) {
        this.f45552a = context;
        this.f45553b = i10;
        this.f45554c = i11;
        this.f45557f = bVar;
    }

    static /* synthetic */ int j(c cVar) {
        int i10 = cVar.f45555d;
        cVar.f45555d = i10 + 1;
        return i10;
    }

    static /* synthetic */ int m(c cVar) {
        int i10 = cVar.f45556e;
        cVar.f45556e = i10 + 1;
        return i10;
    }

    /* access modifiers changed from: private */
    public void o() {
        CountDownLatch countDownLatch = this.f45559h;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }

    public void a() {
        this.f45560i = true;
        WifiUtil.l0(this.f45552a, this.f45561j);
    }

    public void b() {
        this.f45557f.onStart();
        this.f45555d = 0;
        this.f45556e = 0;
        WifiUtil.c0(this.f45552a, this.f45561j);
        this.f45559h = new CountDownLatch(1);
        WifiUtil.s(this.f45552a);
        try {
            this.f45559h.await();
        } catch (InterruptedException e10) {
            td.a.g(f45551k, e10.getMessage());
        }
        WifiUtil.l0(this.f45552a, this.f45561j);
    }
}
