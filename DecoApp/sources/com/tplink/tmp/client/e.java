package com.tplink.tmp.client;

import com.tplink.tmp.business.g;
import com.tplink.tmp.business.h;
import com.tplink.tmp.exception.TPGeneralNetworkException;
import com.tplink.tmp.tmp.h0;
import com.tplink.tmp.tmp.i0;
import com.tplink.tmp.transport.TransportLayerException;
import com.tplink.tmp.transport.k;
import com.tplink.tmp.transport.l;
import io.reactivex.z;

public class e {

    /* renamed from: d  reason: collision with root package name */
    private static final String f57884d = "AppTMPClient";

    /* renamed from: a  reason: collision with root package name */
    private final g f57885a;

    /* renamed from: b  reason: collision with root package name */
    private final k.a f57886b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f57887c;

    public static class b {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public g f57888a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public k.a f57889b;

        /* renamed from: c  reason: collision with root package name */
        private h f57890c;

        /* renamed from: d  reason: collision with root package name */
        private g.b f57891d;

        /* renamed from: e  reason: collision with root package name */
        private i0 f57892e;

        /* renamed from: f  reason: collision with root package name */
        private h0.b f57893f;

        /* renamed from: g  reason: collision with root package name */
        private l f57894g;

        /* renamed from: h  reason: collision with root package name */
        private com.tplink.tmp.transport.a f57895h;

        /* renamed from: i  reason: collision with root package name */
        private g.a f57896i;

        public e c() {
            com.tplink.tmp.transport.a aVar;
            if (this.f57890c != null) {
                if (this.f57891d == null) {
                    if (this.f57892e != null) {
                        if (this.f57893f == null) {
                            l lVar = this.f57894g;
                            if (lVar == null || (aVar = this.f57895h) == null) {
                                throw new IllegalArgumentException("transportLayerFactory & transportParams can not be null");
                            }
                            this.f57893f = new v(lVar.a(aVar));
                        }
                        this.f57891d = new f(this.f57892e.a(this.f57893f));
                    } else {
                        throw new IllegalArgumentException("tmpLayerFactory can not be null");
                    }
                }
                g a10 = this.f57890c.a(this.f57891d);
                this.f57888a = a10;
                h0.b bVar = this.f57893f;
                if (bVar instanceof k.a) {
                    this.f57889b = (k.a) bVar;
                }
                g.a aVar2 = this.f57896i;
                if (aVar2 != null) {
                    a10.w(aVar2);
                }
                return new e(this);
            }
            throw new IllegalArgumentException("appBusinessLayerFactory can not be null");
        }

        public b d(g.a aVar) {
            this.f57896i = aVar;
            return this;
        }

        public b e(h hVar) {
            this.f57890c = hVar;
            return this;
        }

        public b f(g.b bVar) {
            this.f57891d = bVar;
            return this;
        }

        public b g(i0 i0Var) {
            this.f57892e = i0Var;
            return this;
        }

        public b h(h0.b bVar) {
            this.f57893f = bVar;
            return this;
        }

        public b i(l lVar) {
            this.f57894g = lVar;
            return this;
        }

        public b j(com.tplink.tmp.transport.a aVar) {
            this.f57895h = aVar;
            return this;
        }
    }

    private e(b bVar) {
        this.f57887c = true;
        this.f57885a = bVar.f57888a;
        this.f57886b = bVar.f57889b;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ h h(byte[] bArr) throws Exception {
        return new h(0, bArr);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean i(g gVar, Throwable th2) throws Exception {
        boolean z10 = false;
        boolean z11 = gVar == null || gVar.c();
        if (TPGeneralNetworkException.isConnectableRetryException(th2) && z11) {
            z10 = true;
        }
        com.tplink.tmp.util.a.b(2, f57884d, "isConnectableRetryException " + z10);
        return z10;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j() throws Exception {
        this.f57887c = true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(Throwable th2) throws Exception {
        this.f57887c = !TPGeneralNetworkException.isConnectionException(th2);
    }

    public void e() {
        this.f57885a.g();
        this.f57887c = false;
    }

    public io.reactivex.a f(String str, String str2) {
        k.a aVar = this.f57886b;
        return aVar == null ? io.reactivex.a.T(new TransportLayerException(-1201)) : aVar.c(str, str2);
    }

    public boolean g() {
        return this.f57887c;
    }

    public z<h> l(g gVar) {
        return this.f57885a.r(gVar == null ? 0 : gVar.a(), gVar == null ? null : gVar.b()).map(new a()).retry(1, new b(gVar)).doOnComplete(new c(this)).doOnError(new d(this));
    }

    public io.reactivex.a m(String str, String str2) {
        k.a aVar = this.f57886b;
        return aVar == null ? io.reactivex.a.T(new TransportLayerException(-1201)) : aVar.i(str, str2);
    }
}
