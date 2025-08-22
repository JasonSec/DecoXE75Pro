package jcifs.dcerpc.msrpc;

import jcifs.dcerpc.ndr.NdrException;

public class u {

    /* renamed from: a  reason: collision with root package name */
    public static final int f90809a = 256;

    /* renamed from: b  reason: collision with root package name */
    public static final int f90810b = 512;

    /* renamed from: c  reason: collision with root package name */
    public static final int f90811c = 1;

    /* renamed from: d  reason: collision with root package name */
    public static final int f90812d = 2;

    /* renamed from: e  reason: collision with root package name */
    public static final int f90813e = 4;

    public static class a extends jcifs.dcerpc.ndr.d {

        /* renamed from: a  reason: collision with root package name */
        public int f90814a;

        /* renamed from: b  reason: collision with root package name */
        public f[] f90815b;

        public void j(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            this.f90814a = aVar.e();
            if (aVar.e() != 0) {
                jcifs.dcerpc.ndr.a aVar2 = aVar.f90963g;
                int e10 = aVar2.e();
                int i10 = aVar2.f90961e;
                aVar2.a(e10 * 4);
                if (this.f90815b == null) {
                    if (e10 < 0 || e10 > 65535) {
                        throw new NdrException(NdrException.INVALID_CONFORMANCE);
                    }
                    this.f90815b = new f[e10];
                }
                jcifs.dcerpc.ndr.a i11 = aVar2.i(i10);
                for (int i12 = 0; i12 < e10; i12++) {
                    f[] fVarArr = this.f90815b;
                    if (fVarArr[i12] == null) {
                        fVarArr[i12] = new f();
                    }
                    this.f90815b[i12].j(i11);
                }
            }
        }

        public void l(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            aVar.k(this.f90814a);
            aVar.l(this.f90815b, 1);
            if (this.f90815b != null) {
                jcifs.dcerpc.ndr.a aVar2 = aVar.f90963g;
                int i10 = this.f90814a;
                aVar2.k(i10);
                int i11 = aVar2.f90961e;
                aVar2.a(i10 * 4);
                jcifs.dcerpc.ndr.a i12 = aVar2.i(i11);
                for (int i13 = 0; i13 < i10; i13++) {
                    this.f90815b[i13].l(i12);
                }
            }
        }
    }

    public static class b extends jcifs.dcerpc.ndr.d {

        /* renamed from: a  reason: collision with root package name */
        public int f90816a;

        /* renamed from: b  reason: collision with root package name */
        public g[] f90817b;

        public void j(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            this.f90816a = aVar.e();
            if (aVar.e() != 0) {
                jcifs.dcerpc.ndr.a aVar2 = aVar.f90963g;
                int e10 = aVar2.e();
                int i10 = aVar2.f90961e;
                aVar2.a(e10 * 4);
                if (this.f90817b == null) {
                    if (e10 < 0 || e10 > 65535) {
                        throw new NdrException(NdrException.INVALID_CONFORMANCE);
                    }
                    this.f90817b = new g[e10];
                }
                jcifs.dcerpc.ndr.a i11 = aVar2.i(i10);
                for (int i12 = 0; i12 < e10; i12++) {
                    g[] gVarArr = this.f90817b;
                    if (gVarArr[i12] == null) {
                        gVarArr[i12] = new g();
                    }
                    this.f90817b[i12].j(i11);
                }
            }
        }

        public void l(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            aVar.k(this.f90816a);
            aVar.l(this.f90817b, 1);
            if (this.f90817b != null) {
                jcifs.dcerpc.ndr.a aVar2 = aVar.f90963g;
                int i10 = this.f90816a;
                aVar2.k(i10);
                int i11 = aVar2.f90961e;
                aVar2.a(i10 * 4);
                jcifs.dcerpc.ndr.a i12 = aVar2.i(i11);
                for (int i13 = 0; i13 < i10; i13++) {
                    this.f90817b[i13].l(i12);
                }
            }
        }
    }

    public static class c extends jcifs.dcerpc.ndr.d {

        /* renamed from: a  reason: collision with root package name */
        public int f90818a;

        /* renamed from: b  reason: collision with root package name */
        public h[] f90819b;

        public void j(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            this.f90818a = aVar.e();
            if (aVar.e() != 0) {
                jcifs.dcerpc.ndr.a aVar2 = aVar.f90963g;
                int e10 = aVar2.e();
                int i10 = aVar2.f90961e;
                aVar2.a(e10 * 8);
                if (this.f90819b == null) {
                    if (e10 < 0 || e10 > 65535) {
                        throw new NdrException(NdrException.INVALID_CONFORMANCE);
                    }
                    this.f90819b = new h[e10];
                }
                jcifs.dcerpc.ndr.a i11 = aVar2.i(i10);
                for (int i12 = 0; i12 < e10; i12++) {
                    h[] hVarArr = this.f90819b;
                    if (hVarArr[i12] == null) {
                        hVarArr[i12] = new h();
                    }
                    this.f90819b[i12].j(i11);
                }
            }
        }

        public void l(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            aVar.k(this.f90818a);
            aVar.l(this.f90819b, 1);
            if (this.f90819b != null) {
                jcifs.dcerpc.ndr.a aVar2 = aVar.f90963g;
                int i10 = this.f90818a;
                aVar2.k(i10);
                int i11 = aVar2.f90961e;
                aVar2.a(i10 * 8);
                jcifs.dcerpc.ndr.a i12 = aVar2.i(i11);
                for (int i13 = 0; i13 < i10; i13++) {
                    this.f90819b[i13].l(i12);
                }
            }
        }
    }

    public static class d extends jcifs.dcerpc.ndr.d {

        /* renamed from: a  reason: collision with root package name */
        public int f90820a;

        /* renamed from: b  reason: collision with root package name */
        public i[] f90821b;

        public void j(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            this.f90820a = aVar.e();
            if (aVar.e() != 0) {
                jcifs.dcerpc.ndr.a aVar2 = aVar.f90963g;
                int e10 = aVar2.e();
                int i10 = aVar2.f90961e;
                aVar2.a(e10 * 20);
                if (this.f90821b == null) {
                    if (e10 < 0 || e10 > 65535) {
                        throw new NdrException(NdrException.INVALID_CONFORMANCE);
                    }
                    this.f90821b = new i[e10];
                }
                jcifs.dcerpc.ndr.a i11 = aVar2.i(i10);
                for (int i12 = 0; i12 < e10; i12++) {
                    i[] iVarArr = this.f90821b;
                    if (iVarArr[i12] == null) {
                        iVarArr[i12] = new i();
                    }
                    this.f90821b[i12].j(i11);
                }
            }
        }

        public void l(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            aVar.k(this.f90820a);
            aVar.l(this.f90821b, 1);
            if (this.f90821b != null) {
                jcifs.dcerpc.ndr.a aVar2 = aVar.f90963g;
                int i10 = this.f90820a;
                aVar2.k(i10);
                int i11 = aVar2.f90961e;
                aVar2.a(i10 * 20);
                jcifs.dcerpc.ndr.a i12 = aVar2.i(i11);
                for (int i13 = 0; i13 < i10; i13++) {
                    this.f90821b[i13].l(i12);
                }
            }
        }
    }

    public static class e extends jcifs.dcerpc.ndr.d {

        /* renamed from: a  reason: collision with root package name */
        public int f90822a;

        /* renamed from: b  reason: collision with root package name */
        public jcifs.dcerpc.ndr.d f90823b;

        public void j(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            this.f90822a = aVar.e();
            aVar.e();
            if (aVar.e() != 0) {
                if (this.f90823b == null) {
                    this.f90823b = new a();
                }
                this.f90823b.j(aVar.f90963g);
            }
        }

        public void l(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            aVar.k(this.f90822a);
            aVar.k(this.f90822a);
            aVar.l(this.f90823b, 1);
            jcifs.dcerpc.ndr.d dVar = this.f90823b;
            if (dVar != null) {
                dVar.l(aVar.f90963g);
            }
        }
    }

    public static class f extends jcifs.dcerpc.ndr.d {

        /* renamed from: a  reason: collision with root package name */
        public String f90824a;

        public void j(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            if (aVar.e() != 0) {
                this.f90824a = aVar.f90963g.h();
            }
        }

        public void l(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            aVar.l(this.f90824a, 1);
            String str = this.f90824a;
            if (str != null) {
                aVar.f90963g.o(str);
            }
        }
    }

    public static class g extends jcifs.dcerpc.ndr.d {

        /* renamed from: a  reason: collision with root package name */
        public String f90825a;

        public void j(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            if (aVar.e() != 0) {
                this.f90825a = aVar.f90963g.h();
            }
        }

        public void l(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            aVar.l(this.f90825a, 1);
            String str = this.f90825a;
            if (str != null) {
                aVar.f90963g.o(str);
            }
        }
    }

    public static class h extends jcifs.dcerpc.ndr.d {

        /* renamed from: a  reason: collision with root package name */
        public int f90826a;

        /* renamed from: b  reason: collision with root package name */
        public String f90827b;

        public void j(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            this.f90826a = aVar.e();
            if (aVar.e() != 0) {
                this.f90827b = aVar.f90963g.h();
            }
        }

        public void l(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            aVar.k(this.f90826a);
            aVar.l(this.f90827b, 1);
            String str = this.f90827b;
            if (str != null) {
                aVar.f90963g.o(str);
            }
        }
    }

    public static class i extends jcifs.dcerpc.ndr.d {

        /* renamed from: a  reason: collision with root package name */
        public String f90828a;

        /* renamed from: b  reason: collision with root package name */
        public String f90829b;

        /* renamed from: c  reason: collision with root package name */
        public int f90830c;

        /* renamed from: d  reason: collision with root package name */
        public int f90831d;

        /* renamed from: e  reason: collision with root package name */
        public j[] f90832e;

        public void j(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            int e10 = aVar.e();
            int e11 = aVar.e();
            this.f90830c = aVar.e();
            this.f90831d = aVar.e();
            int e12 = aVar.e();
            if (e10 != 0) {
                aVar = aVar.f90963g;
                this.f90828a = aVar.h();
            }
            if (e11 != 0) {
                aVar = aVar.f90963g;
                this.f90829b = aVar.h();
            }
            if (e12 != 0) {
                jcifs.dcerpc.ndr.a aVar2 = aVar.f90963g;
                int e13 = aVar2.e();
                int i10 = aVar2.f90961e;
                aVar2.a(e13 * 12);
                if (this.f90832e == null) {
                    if (e13 < 0 || e13 > 65535) {
                        throw new NdrException(NdrException.INVALID_CONFORMANCE);
                    }
                    this.f90832e = new j[e13];
                }
                jcifs.dcerpc.ndr.a i11 = aVar2.i(i10);
                for (int i12 = 0; i12 < e13; i12++) {
                    j[] jVarArr = this.f90832e;
                    if (jVarArr[i12] == null) {
                        jVarArr[i12] = new j();
                    }
                    this.f90832e[i12].j(i11);
                }
            }
        }

        public void l(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            aVar.l(this.f90828a, 1);
            aVar.l(this.f90829b, 1);
            aVar.k(this.f90830c);
            aVar.k(this.f90831d);
            aVar.l(this.f90832e, 1);
            String str = this.f90828a;
            if (str != null) {
                aVar = aVar.f90963g;
                aVar.o(str);
            }
            String str2 = this.f90829b;
            if (str2 != null) {
                aVar = aVar.f90963g;
                aVar.o(str2);
            }
            if (this.f90832e != null) {
                jcifs.dcerpc.ndr.a aVar2 = aVar.f90963g;
                int i10 = this.f90831d;
                aVar2.k(i10);
                int i11 = aVar2.f90961e;
                aVar2.a(i10 * 12);
                jcifs.dcerpc.ndr.a i12 = aVar2.i(i11);
                for (int i13 = 0; i13 < i10; i13++) {
                    this.f90832e[i13].l(i12);
                }
            }
        }
    }

    public static class j extends jcifs.dcerpc.ndr.d {

        /* renamed from: a  reason: collision with root package name */
        public int f90833a;

        /* renamed from: b  reason: collision with root package name */
        public String f90834b;

        /* renamed from: c  reason: collision with root package name */
        public String f90835c;

        public void j(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            this.f90833a = aVar.e();
            int e10 = aVar.e();
            int e11 = aVar.e();
            if (e10 != 0) {
                aVar = aVar.f90963g;
                this.f90834b = aVar.h();
            }
            if (e11 != 0) {
                this.f90835c = aVar.f90963g.h();
            }
        }

        public void l(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            aVar.k(this.f90833a);
            aVar.l(this.f90834b, 1);
            aVar.l(this.f90835c, 1);
            String str = this.f90834b;
            if (str != null) {
                aVar = aVar.f90963g;
                aVar.o(str);
            }
            String str2 = this.f90835c;
            if (str2 != null) {
                aVar.f90963g.o(str2);
            }
        }
    }

    public static class k extends jcifs.dcerpc.f {

        /* renamed from: g  reason: collision with root package name */
        public int f90836g;

        /* renamed from: h  reason: collision with root package name */
        public String f90837h;

        /* renamed from: i  reason: collision with root package name */
        public int f90838i;

        /* renamed from: j  reason: collision with root package name */
        public int f90839j;

        /* renamed from: k  reason: collision with root package name */
        public e f90840k;

        /* renamed from: l  reason: collision with root package name */
        public jcifs.dcerpc.ndr.c f90841l;

        public k(String str, int i10, int i11, e eVar, jcifs.dcerpc.ndr.c cVar) {
            this.f90837h = str;
            this.f90838i = i10;
            this.f90839j = i11;
            this.f90840k = eVar;
            this.f90841l = cVar;
        }

        public void q(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            if (aVar.e() != 0) {
                if (this.f90840k == null) {
                    this.f90840k = new e();
                }
                this.f90840k.j(aVar);
            }
            if (aVar.e() != 0) {
                this.f90841l.j(aVar);
            }
            this.f90836g = aVar.e();
        }

        public void x(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.o(this.f90837h);
            aVar.k(this.f90838i);
            aVar.k(this.f90839j);
            aVar.l(this.f90840k, 1);
            e eVar = this.f90840k;
            if (eVar != null) {
                eVar.l(aVar);
            }
            aVar.l(this.f90841l, 1);
            jcifs.dcerpc.ndr.c cVar = this.f90841l;
            if (cVar != null) {
                cVar.l(aVar);
            }
        }

        public int y() {
            return 21;
        }
    }

    public static String a() {
        return "4fc742e0-4a10-11cf-8273-00aa004ae673:3.0";
    }
}
