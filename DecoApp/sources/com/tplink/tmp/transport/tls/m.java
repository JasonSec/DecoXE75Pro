package com.tplink.tmp.transport.tls;

import android.net.Network;
import com.tplink.tls.session.d;
import com.tplink.tls.session.h;
import com.tplink.tmp.transport.TransportLayerException;
import com.tplink.tmp.transport.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class m extends com.tplink.tmp.transport.a {

    /* renamed from: g  reason: collision with root package name */
    private String f58078g;

    /* renamed from: h  reason: collision with root package name */
    private int f58079h;

    /* renamed from: i  reason: collision with root package name */
    private String f58080i;

    /* renamed from: j  reason: collision with root package name */
    private String f58081j;

    /* renamed from: k  reason: collision with root package name */
    private List<d.C0463d> f58082k;

    /* renamed from: l  reason: collision with root package name */
    private d.c f58083l;

    /* renamed from: m  reason: collision with root package name */
    private Network f58084m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f58085n = false;

    /* renamed from: o  reason: collision with root package name */
    private h f58086o = null;

    /* renamed from: p  reason: collision with root package name */
    private List<String> f58087p;

    /* renamed from: q  reason: collision with root package name */
    private a f58088q;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private String f58089a;

        /* renamed from: b  reason: collision with root package name */
        private String f58090b;

        /* renamed from: c  reason: collision with root package name */
        private String f58091c;

        /* renamed from: d  reason: collision with root package name */
        private int f58092d;

        public a() {
        }

        public a(String str, String str2, String str3, int i10) {
            this.f58089a = str;
            this.f58090b = str2;
            this.f58091c = str3;
            this.f58092d = i10;
        }

        public int a() {
            return this.f58092d;
        }

        public String b() {
            return this.f58090b;
        }

        public String c() {
            return this.f58089a;
        }

        public String d() {
            return this.f58091c;
        }

        public void e(int i10) {
            this.f58092d = i10;
        }

        public void f(String str) {
            this.f58090b = str;
        }

        public void g(String str) {
            this.f58089a = str;
        }

        public void h(String str) {
            this.f58091c = str;
        }
    }

    public m(String str, int i10, String str2, String str3, Network network) {
        super("TLS", -1);
        this.f58078g = str;
        this.f58079h = i10;
        this.f58080i = str2;
        this.f58081j = str3;
        this.f58084m = network;
    }

    public void A(boolean z10) {
        this.f58085n = z10;
    }

    public void B(List<String> list) {
        this.f58087p = list;
    }

    public void C(a aVar) {
        this.f58088q = aVar;
    }

    public void D(String str, String str2, String str3, int i10) {
        this.f58088q = new a(str, str2, str3, i10);
    }

    public void E(d.c cVar) {
        this.f58083l = cVar;
    }

    public void F(String str, String str2, String str3, String str4) {
        this.f58083l = new d.c(str, str2, str3, str4, "");
    }

    public void G(String str) {
        this.f58078g = str;
    }

    public void H(String str) {
        this.f58080i = str;
    }

    public void I(int i10) {
        this.f58079h = i10;
    }

    public void J(Network network) {
        this.f58084m = network;
    }

    public void K(String str, String str2, String str3, String str4) {
        if (this.f58082k == null) {
            this.f58082k = new ArrayList();
        }
        this.f58082k.add(new d.C0463d(str, str2, str3, str4, Collections.singletonList(1), (String) null));
    }

    public void L(String str, String str2, String str3, String str4, String str5) {
        if (this.f58082k == null) {
            this.f58082k = new ArrayList();
        }
        this.f58082k.add(new d.C0463d(str, str2, str3, str4, Collections.singletonList(1), str5));
    }

    public void M(List<d.C0463d> list) {
        this.f58082k = list;
    }

    public void N(h hVar) {
        this.f58086o = hVar;
    }

    public void O(String str) {
        this.f58081j = str;
    }

    public boolean g() {
        if (this.f58085n) {
            return true;
        }
        String str = this.f58080i;
        if (str == null) {
            return super.g();
        }
        a.C0465a aVar = this.f57976c;
        return aVar != null ? !aVar.a(this.f58078g, str) : super.g();
    }

    public void h() throws TransportLayerException {
        if (this.f58078g == null || this.f58079h < 0) {
            throw new TlsTransportLayerException(-1601);
        }
        List<d.C0463d> list = this.f58082k;
        if (list != null) {
            for (d.C0463d next : list) {
                if ((next.c() == null && next.d() != null) || (next.c() != null && next.d() == null)) {
                    throw new TlsTransportLayerException(-1602);
                }
            }
        }
        d.c cVar = this.f58083l;
        if (cVar != null && ((cVar.k() != null || this.f58083l.j() != null || this.f58083l.h() != null) && (this.f58083l.k() == null || this.f58083l.j() == null || this.f58083l.h() == null))) {
            throw new TlsTransportLayerException(-1603);
        } else if (this.f58082k == null && this.f58083l == null) {
            throw new TlsTransportLayerException(TlsTransportLayerException.ERR_TRANSPORT_TLS_AUTH_PARAMS_INVALID);
        }
    }

    public List<String> n() {
        return this.f58087p;
    }

    public a o() {
        return this.f58088q;
    }

    public d.c p() {
        return this.f58083l;
    }

    public String q() {
        return this.f58078g;
    }

    public String r() {
        return this.f58080i;
    }

    public int s() {
        return this.f58079h;
    }

    public Network t() {
        return this.f58084m;
    }

    public List<d.C0463d> u() {
        return this.f58082k;
    }

    public h v() {
        return this.f58086o;
    }

    public String w() {
        return this.f58081j;
    }

    public boolean x() {
        return this.f58085n;
    }

    public boolean y() {
        h hVar = this.f58086o;
        return hVar != null && h.f57765g.equals(hVar.d());
    }

    public boolean z() {
        h hVar = this.f58086o;
        return hVar != null && h.f57764f.equals(hVar.d());
    }
}
