package jcifs.dcerpc.msrpc;

import jcifs.dcerpc.ndr.NdrException;

public class w {

    public static class a extends jcifs.dcerpc.f {

        /* renamed from: g  reason: collision with root package name */
        public int f90904g;

        /* renamed from: h  reason: collision with root package name */
        public String f90905h;

        /* renamed from: i  reason: collision with root package name */
        public l f90906i;

        public a(String str, l lVar) {
            this.f90905h = str;
            this.f90906i = lVar;
        }

        public void q(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            if (aVar.e() != 0) {
                if (this.f90906i == null) {
                    this.f90906i = new l();
                }
                this.f90906i.j(aVar);
            }
            this.f90904g = aVar.e();
        }

        public void x(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.l(this.f90905h, 1);
            String str = this.f90905h;
            if (str != null) {
                aVar.o(str);
            }
        }

        public int y() {
            return 28;
        }
    }

    public static class b extends jcifs.dcerpc.f {

        /* renamed from: g  reason: collision with root package name */
        public int f90907g;

        /* renamed from: h  reason: collision with root package name */
        public String f90908h;

        /* renamed from: i  reason: collision with root package name */
        public int f90909i;

        /* renamed from: j  reason: collision with root package name */
        public jcifs.dcerpc.ndr.d f90910j;

        public b(String str, int i10, jcifs.dcerpc.ndr.d dVar) {
            this.f90908h = str;
            this.f90909i = i10;
            this.f90910j = dVar;
        }

        public void q(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.e();
            if (aVar.e() != 0) {
                if (this.f90910j == null) {
                    this.f90910j = new c();
                }
                aVar = aVar.f90963g;
                this.f90910j.j(aVar);
            }
            this.f90907g = aVar.e();
        }

        public void x(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.l(this.f90908h, 1);
            String str = this.f90908h;
            if (str != null) {
                aVar.o(str);
            }
            aVar.k(this.f90909i);
        }

        public int y() {
            return 21;
        }
    }

    public static class c extends jcifs.dcerpc.ndr.d {

        /* renamed from: a  reason: collision with root package name */
        public int f90911a;

        /* renamed from: b  reason: collision with root package name */
        public String f90912b;

        public void j(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            this.f90911a = aVar.e();
            if (aVar.e() != 0) {
                this.f90912b = aVar.f90963g.h();
            }
        }

        public void l(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            aVar.k(this.f90911a);
            aVar.l(this.f90912b, 1);
            String str = this.f90912b;
            if (str != null) {
                aVar.f90963g.o(str);
            }
        }
    }

    public static class d extends jcifs.dcerpc.f {

        /* renamed from: g  reason: collision with root package name */
        public int f90913g;

        /* renamed from: h  reason: collision with root package name */
        public String f90914h;

        /* renamed from: i  reason: collision with root package name */
        public int f90915i;

        /* renamed from: j  reason: collision with root package name */
        public jcifs.dcerpc.ndr.d f90916j;

        /* renamed from: k  reason: collision with root package name */
        public int f90917k;

        /* renamed from: l  reason: collision with root package name */
        public int f90918l;

        /* renamed from: m  reason: collision with root package name */
        public int f90919m;

        public d(String str, int i10, jcifs.dcerpc.ndr.d dVar, int i11, int i12, int i13) {
            this.f90914h = str;
            this.f90915i = i10;
            this.f90916j = dVar;
            this.f90917k = i11;
            this.f90918l = i12;
            this.f90919m = i13;
        }

        public void q(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            this.f90915i = aVar.e();
            aVar.e();
            if (aVar.e() != 0) {
                if (this.f90916j == null) {
                    this.f90916j = new i();
                }
                aVar = aVar.f90963g;
                this.f90916j.j(aVar);
            }
            this.f90918l = aVar.e();
            this.f90919m = aVar.e();
            this.f90913g = aVar.e();
        }

        public void x(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.l(this.f90914h, 1);
            String str = this.f90914h;
            if (str != null) {
                aVar.o(str);
            }
            aVar.k(this.f90915i);
            aVar.k(this.f90915i);
            aVar.l(this.f90916j, 1);
            jcifs.dcerpc.ndr.d dVar = this.f90916j;
            if (dVar != null) {
                aVar = aVar.f90963g;
                dVar.l(aVar);
            }
            aVar.k(this.f90917k);
            aVar.k(this.f90919m);
        }

        public int y() {
            return 15;
        }
    }

    public static class e extends jcifs.dcerpc.f {

        /* renamed from: g  reason: collision with root package name */
        public int f90920g;

        /* renamed from: h  reason: collision with root package name */
        public String f90921h;

        /* renamed from: i  reason: collision with root package name */
        public String f90922i;

        /* renamed from: j  reason: collision with root package name */
        public int f90923j;

        /* renamed from: k  reason: collision with root package name */
        public jcifs.dcerpc.ndr.d f90924k;

        public e(String str, String str2, int i10, jcifs.dcerpc.ndr.d dVar) {
            this.f90921h = str;
            this.f90922i = str2;
            this.f90923j = i10;
            this.f90924k = dVar;
        }

        public void q(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.e();
            if (aVar.e() != 0) {
                if (this.f90924k == null) {
                    this.f90924k = new f();
                }
                aVar = aVar.f90963g;
                this.f90924k.j(aVar);
            }
            this.f90920g = aVar.e();
        }

        public void x(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.l(this.f90921h, 1);
            String str = this.f90921h;
            if (str != null) {
                aVar.o(str);
            }
            aVar.o(this.f90922i);
            aVar.k(this.f90923j);
        }

        public int y() {
            return 16;
        }
    }

    public static class f extends jcifs.dcerpc.ndr.d {

        /* renamed from: a  reason: collision with root package name */
        public String f90925a;

        public void j(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            if (aVar.e() != 0) {
                this.f90925a = aVar.f90963g.h();
            }
        }

        public void l(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            aVar.l(this.f90925a, 1);
            String str = this.f90925a;
            if (str != null) {
                aVar.f90963g.o(str);
            }
        }
    }

    public static class g extends jcifs.dcerpc.ndr.d {

        /* renamed from: a  reason: collision with root package name */
        public String f90926a;

        /* renamed from: b  reason: collision with root package name */
        public int f90927b;

        /* renamed from: c  reason: collision with root package name */
        public String f90928c;

        public void j(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            int e10 = aVar.e();
            this.f90927b = aVar.e();
            int e11 = aVar.e();
            if (e10 != 0) {
                aVar = aVar.f90963g;
                this.f90926a = aVar.h();
            }
            if (e11 != 0) {
                this.f90928c = aVar.f90963g.h();
            }
        }

        public void l(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            aVar.l(this.f90926a, 1);
            aVar.k(this.f90927b);
            aVar.l(this.f90928c, 1);
            String str = this.f90926a;
            if (str != null) {
                aVar = aVar.f90963g;
                aVar.o(str);
            }
            String str2 = this.f90928c;
            if (str2 != null) {
                aVar.f90963g.o(str2);
            }
        }
    }

    public static class h extends jcifs.dcerpc.ndr.d {

        /* renamed from: a  reason: collision with root package name */
        public String f90929a;

        /* renamed from: b  reason: collision with root package name */
        public int f90930b;

        /* renamed from: c  reason: collision with root package name */
        public String f90931c;

        /* renamed from: d  reason: collision with root package name */
        public int f90932d;

        /* renamed from: e  reason: collision with root package name */
        public int f90933e;

        /* renamed from: f  reason: collision with root package name */
        public int f90934f;

        /* renamed from: g  reason: collision with root package name */
        public String f90935g;

        /* renamed from: h  reason: collision with root package name */
        public String f90936h;

        /* renamed from: i  reason: collision with root package name */
        public int f90937i;

        /* renamed from: j  reason: collision with root package name */
        public byte[] f90938j;

        public void j(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            int e10 = aVar.e();
            this.f90930b = aVar.e();
            int e11 = aVar.e();
            this.f90932d = aVar.e();
            this.f90933e = aVar.e();
            this.f90934f = aVar.e();
            int e12 = aVar.e();
            int e13 = aVar.e();
            this.f90937i = aVar.e();
            int e14 = aVar.e();
            if (e10 != 0) {
                aVar = aVar.f90963g;
                this.f90929a = aVar.h();
            }
            if (e11 != 0) {
                aVar = aVar.f90963g;
                this.f90931c = aVar.h();
            }
            if (e12 != 0) {
                aVar = aVar.f90963g;
                this.f90935g = aVar.h();
            }
            if (e13 != 0) {
                aVar = aVar.f90963g;
                this.f90936h = aVar.h();
            }
            if (e14 != 0) {
                jcifs.dcerpc.ndr.a aVar2 = aVar.f90963g;
                int e15 = aVar2.e();
                int i10 = aVar2.f90961e;
                aVar2.a(e15 * 1);
                if (this.f90938j == null) {
                    if (e15 < 0 || e15 > 65535) {
                        throw new NdrException(NdrException.INVALID_CONFORMANCE);
                    }
                    this.f90938j = new byte[e15];
                }
                jcifs.dcerpc.ndr.a i11 = aVar2.i(i10);
                for (int i12 = 0; i12 < e15; i12++) {
                    this.f90938j[i12] = (byte) i11.g();
                }
            }
        }

        public void l(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            aVar.l(this.f90929a, 1);
            aVar.k(this.f90930b);
            aVar.l(this.f90931c, 1);
            aVar.k(this.f90932d);
            aVar.k(this.f90933e);
            aVar.k(this.f90934f);
            aVar.l(this.f90935g, 1);
            aVar.l(this.f90936h, 1);
            aVar.k(this.f90937i);
            aVar.l(this.f90938j, 1);
            String str = this.f90929a;
            if (str != null) {
                aVar = aVar.f90963g;
                aVar.o(str);
            }
            String str2 = this.f90931c;
            if (str2 != null) {
                aVar = aVar.f90963g;
                aVar.o(str2);
            }
            String str3 = this.f90935g;
            if (str3 != null) {
                aVar = aVar.f90963g;
                aVar.o(str3);
            }
            String str4 = this.f90936h;
            if (str4 != null) {
                aVar = aVar.f90963g;
                aVar.o(str4);
            }
            if (this.f90938j != null) {
                jcifs.dcerpc.ndr.a aVar2 = aVar.f90963g;
                int i10 = this.f90937i;
                aVar2.k(i10);
                int i11 = aVar2.f90961e;
                aVar2.a(i10 * 1);
                jcifs.dcerpc.ndr.a i12 = aVar2.i(i11);
                for (int i13 = 0; i13 < i10; i13++) {
                    i12.n(this.f90938j[i13]);
                }
            }
        }
    }

    public static class i extends jcifs.dcerpc.ndr.d {

        /* renamed from: a  reason: collision with root package name */
        public int f90939a;

        /* renamed from: b  reason: collision with root package name */
        public f[] f90940b;

        public void j(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            this.f90939a = aVar.e();
            if (aVar.e() != 0) {
                jcifs.dcerpc.ndr.a aVar2 = aVar.f90963g;
                int e10 = aVar2.e();
                int i10 = aVar2.f90961e;
                aVar2.a(e10 * 4);
                if (this.f90940b == null) {
                    if (e10 < 0 || e10 > 65535) {
                        throw new NdrException(NdrException.INVALID_CONFORMANCE);
                    }
                    this.f90940b = new f[e10];
                }
                jcifs.dcerpc.ndr.a i11 = aVar2.i(i10);
                for (int i12 = 0; i12 < e10; i12++) {
                    f[] fVarArr = this.f90940b;
                    if (fVarArr[i12] == null) {
                        fVarArr[i12] = new f();
                    }
                    this.f90940b[i12].j(i11);
                }
            }
        }

        public void l(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            aVar.k(this.f90939a);
            aVar.l(this.f90940b, 1);
            if (this.f90940b != null) {
                jcifs.dcerpc.ndr.a aVar2 = aVar.f90963g;
                int i10 = this.f90939a;
                aVar2.k(i10);
                int i11 = aVar2.f90961e;
                aVar2.a(i10 * 4);
                jcifs.dcerpc.ndr.a i12 = aVar2.i(i11);
                for (int i13 = 0; i13 < i10; i13++) {
                    this.f90940b[i13].l(i12);
                }
            }
        }
    }

    public static class j extends jcifs.dcerpc.ndr.d {

        /* renamed from: a  reason: collision with root package name */
        public int f90941a;

        /* renamed from: b  reason: collision with root package name */
        public g[] f90942b;

        public void j(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            this.f90941a = aVar.e();
            if (aVar.e() != 0) {
                jcifs.dcerpc.ndr.a aVar2 = aVar.f90963g;
                int e10 = aVar2.e();
                int i10 = aVar2.f90961e;
                aVar2.a(e10 * 12);
                if (this.f90942b == null) {
                    if (e10 < 0 || e10 > 65535) {
                        throw new NdrException(NdrException.INVALID_CONFORMANCE);
                    }
                    this.f90942b = new g[e10];
                }
                jcifs.dcerpc.ndr.a i11 = aVar2.i(i10);
                for (int i12 = 0; i12 < e10; i12++) {
                    g[] gVarArr = this.f90942b;
                    if (gVarArr[i12] == null) {
                        gVarArr[i12] = new g();
                    }
                    this.f90942b[i12].j(i11);
                }
            }
        }

        public void l(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            aVar.k(this.f90941a);
            aVar.l(this.f90942b, 1);
            if (this.f90942b != null) {
                jcifs.dcerpc.ndr.a aVar2 = aVar.f90963g;
                int i10 = this.f90941a;
                aVar2.k(i10);
                int i11 = aVar2.f90961e;
                aVar2.a(i10 * 12);
                jcifs.dcerpc.ndr.a i12 = aVar2.i(i11);
                for (int i13 = 0; i13 < i10; i13++) {
                    this.f90942b[i13].l(i12);
                }
            }
        }
    }

    public static class k extends jcifs.dcerpc.ndr.d {

        /* renamed from: a  reason: collision with root package name */
        public int f90943a;

        /* renamed from: b  reason: collision with root package name */
        public h[] f90944b;

        public void j(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            this.f90943a = aVar.e();
            if (aVar.e() != 0) {
                jcifs.dcerpc.ndr.a aVar2 = aVar.f90963g;
                int e10 = aVar2.e();
                int i10 = aVar2.f90961e;
                aVar2.a(e10 * 40);
                if (this.f90944b == null) {
                    if (e10 < 0 || e10 > 65535) {
                        throw new NdrException(NdrException.INVALID_CONFORMANCE);
                    }
                    this.f90944b = new h[e10];
                }
                jcifs.dcerpc.ndr.a i11 = aVar2.i(i10);
                for (int i12 = 0; i12 < e10; i12++) {
                    h[] hVarArr = this.f90944b;
                    if (hVarArr[i12] == null) {
                        hVarArr[i12] = new h();
                    }
                    this.f90944b[i12].j(i11);
                }
            }
        }

        public void l(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            aVar.k(this.f90943a);
            aVar.l(this.f90944b, 1);
            if (this.f90944b != null) {
                jcifs.dcerpc.ndr.a aVar2 = aVar.f90963g;
                int i10 = this.f90943a;
                aVar2.k(i10);
                int i11 = aVar2.f90961e;
                aVar2.a(i10 * 40);
                jcifs.dcerpc.ndr.a i12 = aVar2.i(i11);
                for (int i13 = 0; i13 < i10; i13++) {
                    this.f90944b[i13].l(i12);
                }
            }
        }
    }

    public static class l extends jcifs.dcerpc.ndr.d {

        /* renamed from: a  reason: collision with root package name */
        public int f90945a;

        /* renamed from: b  reason: collision with root package name */
        public int f90946b;

        /* renamed from: c  reason: collision with root package name */
        public int f90947c;

        /* renamed from: d  reason: collision with root package name */
        public int f90948d;

        /* renamed from: e  reason: collision with root package name */
        public int f90949e;

        /* renamed from: f  reason: collision with root package name */
        public int f90950f;

        /* renamed from: g  reason: collision with root package name */
        public int f90951g;

        /* renamed from: h  reason: collision with root package name */
        public int f90952h;

        /* renamed from: i  reason: collision with root package name */
        public int f90953i;

        /* renamed from: j  reason: collision with root package name */
        public int f90954j;

        /* renamed from: k  reason: collision with root package name */
        public int f90955k;

        /* renamed from: l  reason: collision with root package name */
        public int f90956l;

        public void j(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            this.f90945a = aVar.e();
            this.f90946b = aVar.e();
            this.f90947c = aVar.e();
            this.f90948d = aVar.e();
            this.f90949e = aVar.e();
            this.f90950f = aVar.e();
            this.f90951g = aVar.e();
            this.f90952h = aVar.e();
            this.f90953i = aVar.e();
            this.f90954j = aVar.e();
            this.f90955k = aVar.e();
            this.f90956l = aVar.e();
        }

        public void l(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            aVar.k(this.f90945a);
            aVar.k(this.f90946b);
            aVar.k(this.f90947c);
            aVar.k(this.f90948d);
            aVar.k(this.f90949e);
            aVar.k(this.f90950f);
            aVar.k(this.f90951g);
            aVar.k(this.f90952h);
            aVar.k(this.f90953i);
            aVar.k(this.f90954j);
            aVar.k(this.f90955k);
            aVar.k(this.f90956l);
        }
    }

    public static String a() {
        return "4b324fc8-1670-01d3-1278-5a47bf6ee188:3.0";
    }
}
