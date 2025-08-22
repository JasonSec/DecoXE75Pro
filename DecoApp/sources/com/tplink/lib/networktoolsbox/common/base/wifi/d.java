package com.tplink.lib.networktoolsbox.common.base.wifi;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import androidx.lifecycle.x;

public class d {

    /* renamed from: j  reason: collision with root package name */
    private static final String f54026j = "WiFiMonitor";

    /* renamed from: k  reason: collision with root package name */
    private static volatile d f54027k;

    /* renamed from: a  reason: collision with root package name */
    private String f54028a = null;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public String f54029b = null;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public boolean f54030c = false;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public boolean f54031d = false;

    /* renamed from: e  reason: collision with root package name */
    private NetConnectChangedReceiver f54032e = null;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public e f54033f = null;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public f0<Boolean> f54034g = new f0<>();
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public f0<Boolean> f54035h = new f0<>();
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public f0<Void> f54036i = new f0<>();

    class a implements a {
        a() {
        }

        public void a(boolean z10) {
            d dVar = d.this;
            boolean unused = dVar.f54031d = !Boolean.FALSE.equals(dVar.f54034g.f()) && z10;
            d.this.f54035h.q(Boolean.valueOf(d.this.f54031d));
        }

        public void b() {
            d.this.f54036i.q(null);
        }

        public void c(boolean z10) {
            d dVar = d.this;
            String unused = dVar.f54029b = dVar.f54033f.a();
            if (d.this.f54029b != null && !d.this.f54029b.isEmpty()) {
                d dVar2 = d.this;
                String unused2 = dVar2.f54029b = dVar2.f54029b.replace("\"", "");
            }
            td.a.e(d.f54026j, "Current connected wifi: " + d.this.f54029b);
            boolean unused3 = d.this.f54030c = z10;
            d.this.f54034g.q(Boolean.valueOf(z10));
        }
    }

    private d() {
    }

    public static d l() {
        if (f54027k == null) {
            synchronized (d.class) {
                if (f54027k == null) {
                    f54027k = new d();
                }
            }
        }
        return f54027k;
    }

    public void j(@NonNull Application application) {
        NetConnectChangedReceiver netConnectChangedReceiver = this.f54032e;
        if (netConnectChangedReceiver == null) {
            netConnectChangedReceiver.c(application.getApplicationContext());
        }
    }

    public String k() {
        String a10 = this.f54033f.a();
        this.f54029b = a10;
        if (!a10.isEmpty()) {
            this.f54029b = this.f54029b.replace("\"", "");
        }
        return this.f54029b;
    }

    public String m() {
        String str = this.f54028a;
        return str != null ? str : this.f54029b;
    }

    public boolean n() {
        return this.f54031d;
    }

    public boolean o() {
        return this.f54030c;
    }

    public void p() {
        this.f54028a = this.f54029b;
    }

    public void q(@NonNull Application application) {
        if (this.f54032e == null) {
            this.f54033f = new e(application);
            NetConnectChangedReceiver netConnectChangedReceiver = new NetConnectChangedReceiver();
            this.f54032e = netConnectChangedReceiver;
            netConnectChangedReceiver.a(application, new a());
        }
    }

    public void r(x xVar, g0<Boolean> g0Var) {
        this.f54034g.j(xVar, g0Var);
    }

    public void s(x xVar, g0<Void> g0Var) {
        this.f54036i.j(xVar, g0Var);
    }

    public void t(x xVar, g0<Boolean> g0Var) {
        this.f54035h.j(xVar, g0Var);
    }

    public void u(x xVar) {
        this.f54034g.p(xVar);
    }

    public void v(x xVar) {
        this.f54036i.p(xVar);
    }

    public void w(x xVar) {
        this.f54035h.p(xVar);
    }
}
