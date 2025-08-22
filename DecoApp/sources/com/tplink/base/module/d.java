package com.tplink.base.module;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.lifecycle.f0;
import com.tplink.base.entity.operator.PortScanResult;
import com.tplink.base.entity.operator.PortScanSetting;
import com.tplink.base.util.operator.PortScanUtil;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private Context f45165a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public Boolean f45166b = Boolean.TRUE;

    /* renamed from: c  reason: collision with root package name */
    private volatile BroadcastReceiver f45167c = null;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public Lock f45168d = new ReentrantLock();
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public Deque<PortScanResult> f45169e = new ArrayDeque();
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public Deque<PortScanResult> f45170f = new ArrayDeque();
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public Thread f45171g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public Timer f45172h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public boolean f45173i = false;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public long f45174j = 300;

    /* renamed from: k  reason: collision with root package name */
    public f0<String> f45175k = new f0<>();

    /* renamed from: l  reason: collision with root package name */
    public f0<Boolean> f45176l = new f0<>();

    /* renamed from: m  reason: collision with root package name */
    public f0<PortScanResult> f45177m = new f0<>();

    /* renamed from: n  reason: collision with root package name */
    public f0<Boolean> f45178n = new f0<>();

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortScanSetting f45179a;

        /* renamed from: com.tplink.base.module.d$a$a  reason: collision with other inner class name */
        class C0387a implements PortScanUtil.b {
            C0387a() {
            }

            public void a(PortScanResult portScanResult) {
                d.this.f45168d.lock();
                (portScanResult.getOpen().booleanValue() ? d.this.f45169e : d.this.f45170f).addLast(portScanResult);
                d.this.f45168d.unlock();
            }

            public void onFinish() {
                d.this.v();
                if (d.this.f45171g != null) {
                    d.this.f45171g.interrupt();
                }
            }
        }

        a(PortScanSetting portScanSetting) {
            this.f45179a = portScanSetting;
        }

        public void run() {
            if (this.f45179a == null) {
                d.this.v();
                d.this.f45175k.n("error");
            }
            d.this.f45168d.lock();
            d.this.f45169e.clear();
            d.this.f45170f.clear();
            d.this.f45168d.unlock();
            PortScanUtil.PortScanStatus n10 = PortScanUtil.n(this.f45179a, new C0387a());
            boolean unused = d.this.f45173i = false;
            d.this.u();
            if (n10 == PortScanUtil.PortScanStatus.SUCCESS) {
                d.this.f45175k.n("success");
            } else if (n10 == PortScanUtil.PortScanStatus.EMPTY_LISTENER || n10 == PortScanUtil.PortScanStatus.MULTIPLE_SCAN_ERROR) {
                d.this.v();
            } else {
                d.this.v();
                d.this.f45175k.n(n10.getValue());
            }
        }
    }

    class b extends BroadcastReceiver {
        b() {
        }

        public void onReceive(Context context, Intent intent) {
            if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                return;
            }
            if (d.this.f45166b.booleanValue()) {
                Boolean unused = d.this.f45166b = Boolean.FALSE;
                return;
            }
            PortScanUtil.j();
            d.this.f45176l.n(Boolean.TRUE);
        }
    }

    class c implements Runnable {

        class a extends TimerTask {
            a() {
            }

            public void run() {
                d.this.f45168d.lock();
                if (d.this.f45173i) {
                    d.this.f45168d.unlock();
                } else if (d.this.f45169e.isEmpty()) {
                    d.this.f45168d.unlock();
                    d.this.f45178n.n(Boolean.TRUE);
                } else {
                    d.this.f45177m.n((PortScanResult) d.this.f45169e.removeFirst());
                    d.this.f45168d.unlock();
                    return;
                }
                d.this.f45172h.cancel();
            }
        }

        c() {
        }

        public void run() {
            PortScanResult portScanResult;
            d dVar;
            while (!d.this.f45171g.isInterrupted()) {
                try {
                    Thread.sleep(d.this.f45174j);
                    d.this.f45168d.lock();
                    if (!d.this.f45169e.isEmpty()) {
                        portScanResult = (PortScanResult) d.this.f45169e.removeFirst();
                        dVar = d.this;
                    } else if (!d.this.f45170f.isEmpty()) {
                        int random = (int) (Math.random() * ((double) d.this.f45170f.size()));
                        while (true) {
                            int i10 = random - 1;
                            if (random <= 0 || d.this.f45170f.size() <= 1) {
                                portScanResult = (PortScanResult) d.this.f45170f.removeLast();
                                d.this.f45170f.clear();
                                dVar = d.this;
                            } else {
                                d.this.f45170f.removeLast();
                                random = i10;
                            }
                        }
                        portScanResult = (PortScanResult) d.this.f45170f.removeLast();
                        d.this.f45170f.clear();
                        dVar = d.this;
                    } else {
                        d.this.f45168d.unlock();
                    }
                    dVar.f45177m.n(portScanResult);
                    d.this.f45168d.unlock();
                } catch (Exception unused) {
                }
            }
            if (d.this.f45173i || d.this.f45169e.isEmpty()) {
                d.this.f45178n.n(Boolean.TRUE);
                return;
            }
            Timer unused2 = d.this.f45172h = new Timer();
            d.this.f45172h.schedule(new a(), d.this.f45174j, d.this.f45174j);
        }
    }

    public d(Context context) {
        this.f45165a = context;
    }

    private void s() {
        if (this.f45167c == null) {
            this.f45167c = new b();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            this.f45166b = Boolean.TRUE;
            this.f45165a.getApplicationContext().registerReceiver(this.f45167c, intentFilter);
        }
    }

    /* access modifiers changed from: private */
    public void u() {
        Thread thread = new Thread(new c());
        this.f45171g = thread;
        thread.start();
    }

    /* access modifiers changed from: private */
    public void v() {
        if (this.f45167c != null) {
            try {
                this.f45165a.getApplicationContext().unregisterReceiver(this.f45167c);
            } catch (IllegalArgumentException unused) {
                td.a.A("Receiver not registered");
            } catch (Throwable th2) {
                this.f45167c = null;
                throw th2;
            }
            this.f45167c = null;
        }
    }

    public f0<Boolean> n() {
        return this.f45176l;
    }

    public f0<PortScanResult> o() {
        return this.f45177m;
    }

    public f0<Boolean> p() {
        return this.f45178n;
    }

    public f0<String> q() {
        return this.f45175k;
    }

    public void r() {
        PortScanUtil.k();
    }

    public void t(PortScanSetting portScanSetting) {
        s();
        new Thread(new a(portScanSetting)).start();
    }

    public void w() {
        this.f45168d.lock();
        this.f45169e.clear();
        this.f45170f.clear();
        this.f45168d.unlock();
        Thread thread = this.f45171g;
        if (thread != null) {
            thread.interrupt();
        }
        Timer timer = this.f45172h;
        if (timer != null) {
            timer.cancel();
        }
        this.f45173i = true;
        v();
        PortScanUtil.p();
    }
}
