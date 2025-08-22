package com.tplink.base.module;

import android.content.Context;
import android.text.TextUtils;
import com.tplink.base.entity.speed.LanSpeedParams;
import com.tplink.base.entity.speed.SpeedResult;
import com.tplink.base.entity.speed.SpeedTestServer;
import com.tplink.base.entity.speed.SpeedTestStatue;
import com.tplink.base.util.speed.LanSpeedUtil;
import com.tplink.base.util.speed.m;
import com.tplink.base.util.speed.o;
import com.tplink.cloud.bean.tool.result.ConnectionIpInfoResult;
import java.util.HashSet;
import java.util.Set;

public class m {
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public static final String f45204g = "m";
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public Context f45205a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public com.tplink.base.lib.b<Integer> f45206b = new com.tplink.base.lib.b<>();

    /* renamed from: c  reason: collision with root package name */
    private com.tplink.base.lib.b<SpeedTestServer> f45207c = new com.tplink.base.lib.b<>();
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public com.tplink.base.lib.b<Set<SpeedTestServer>> f45208d = new com.tplink.base.lib.b<>();
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public com.tplink.base.lib.b<SpeedResult> f45209e = new com.tplink.base.lib.b<>();
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public com.tplink.base.lib.b<SpeedResult> f45210f = new com.tplink.base.lib.b<>();

    class a implements m.j {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Set f45211a;

        /* renamed from: com.tplink.base.module.m$a$a  reason: collision with other inner class name */
        class C0388a implements m.i {
            C0388a() {
            }

            public void a(Set<SpeedTestServer> set) {
                m.this.f45208d.n(set);
            }

            public void b(Exception exc) {
                com.tplink.base.lib.b j10;
                int i10;
                td.a.g(m.f45204g, exc.getMessage());
                if (a.this.f45211a.isEmpty() && a.this.f45211a.isEmpty()) {
                    j10 = m.this.f45206b;
                    i10 = -1101;
                } else {
                    j10 = m.this.f45208d;
                    i10 = a.this.f45211a;
                }
                j10.n(i10);
            }
        }

        a(Set set) {
            this.f45211a = set;
        }

        public void a(Set<SpeedTestServer> set) {
            this.f45211a.clear();
            this.f45211a.addAll(set);
            com.tplink.base.util.speed.m.E(m.this.f45205a, this.f45211a, new C0388a());
        }
    }

    class b implements o {
        b() {
        }

        public void a(float f10) {
            m.this.f45209e.n(new SpeedResult(SpeedTestStatue.DOWNLOAD, Float.valueOf(f10), (String) null));
        }

        public void b(float f10) {
            m.this.f45209e.n(new SpeedResult(SpeedTestStatue.UPLOAD, Float.valueOf(f10), (String) null));
        }

        public void c() {
            m.this.f45209e.n(new SpeedResult(SpeedTestStatue.COMPLETION, Float.valueOf(0.0f), (String) null));
        }

        public void d() {
            m.this.f45209e.n(new SpeedResult(SpeedTestStatue.DOWNLOADFINISH, Float.valueOf(0.0f), (String) null));
        }

        public void onError(String str) {
            m.this.f45209e.n(new SpeedResult(SpeedTestStatue.ERROR, Float.valueOf(0.0f), str));
        }
    }

    class c implements e {
        c() {
        }

        public void a(SpeedTestServer speedTestServer) {
            m.this.w(speedTestServer.getUrl());
        }

        public void b(int i10) {
        }
    }

    class d implements o {
        d() {
        }

        public void a(float f10) {
            m.this.f45210f.n(new SpeedResult(SpeedTestStatue.DOWNLOAD, Float.valueOf(f10), (String) null));
        }

        public void b(float f10) {
            m.this.f45210f.n(new SpeedResult(SpeedTestStatue.UPLOAD, Float.valueOf(f10), (String) null));
        }

        public void c() {
            m.this.f45210f.n(new SpeedResult(SpeedTestStatue.COMPLETION, Float.valueOf(0.0f), (String) null));
        }

        public void d() {
        }

        public void onError(String str) {
            m.this.f45210f.n(new SpeedResult(SpeedTestStatue.ERROR, Float.valueOf(0.0f), str));
        }
    }

    public interface e {
        void a(SpeedTestServer speedTestServer);

        void b(int i10);
    }

    public m(Context context) {
        this.f45205a = context;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r(e eVar, SpeedTestServer speedTestServer) {
        if (speedTestServer != null) {
            this.f45207c.n(speedTestServer);
            eVar.a(speedTestServer);
            return;
        }
        this.f45206b.n(Integer.valueOf(bb.c.f35581b));
        eVar.b(bb.c.f35581b);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(Set set) {
        this.f45208d.n(set);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(ConnectionIpInfoResult connectionIpInfoResult, e eVar) {
        com.tplink.base.util.speed.m.x(this.f45205a, connectionIpInfoResult, 1000, new j(this, eVar), new k(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u() {
        com.tplink.base.util.speed.m.C(this.f45205a, new a(new HashSet()));
    }

    public com.tplink.base.lib.b<SpeedTestServer> k() {
        return this.f45207c;
    }

    public void l(ConnectionIpInfoResult connectionIpInfoResult, e eVar) {
        new Thread(new i(this, connectionIpInfoResult, eVar)).start();
    }

    public com.tplink.base.lib.b<Integer> m() {
        return this.f45206b;
    }

    public com.tplink.base.lib.b<SpeedResult> n() {
        return this.f45209e;
    }

    public com.tplink.base.lib.b<SpeedResult> o() {
        return this.f45210f;
    }

    public com.tplink.base.lib.b<Set<SpeedTestServer>> p() {
        return this.f45208d;
    }

    public void q() {
        new Thread(new l(this)).start();
    }

    public boolean v(ConnectionIpInfoResult connectionIpInfoResult) {
        l(connectionIpInfoResult, new c());
        return true;
    }

    public boolean w(String str) {
        td.a.e("startInternetSpeedTest", str);
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        com.tplink.base.util.speed.m.f0(str, 30, new b());
        return true;
    }

    public boolean x(LanSpeedParams lanSpeedParams) {
        if (lanSpeedParams == null || TextUtils.isEmpty(lanSpeedParams.getServerAddress()) || lanSpeedParams.getProtocol() == null || TextUtils.isEmpty(lanSpeedParams.getProtocol().getValue()) || lanSpeedParams.getDuration() <= 0 || lanSpeedParams.getThreadNum() <= 0) {
            return false;
        }
        LanSpeedUtil.r(this.f45205a, lanSpeedParams, new d());
        return true;
    }

    public void y() {
        LanSpeedUtil.s();
    }

    public void z() {
        com.tplink.base.util.speed.m.i0();
    }
}
