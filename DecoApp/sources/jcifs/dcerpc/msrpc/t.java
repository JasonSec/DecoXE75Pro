package jcifs.dcerpc.msrpc;

import jcifs.dcerpc.k;
import jcifs.dcerpc.ndr.NdrException;

public class t {

    /* renamed from: a  reason: collision with root package name */
    public static final int f90737a = 2;

    /* renamed from: b  reason: collision with root package name */
    public static final int f90738b = 3;

    /* renamed from: c  reason: collision with root package name */
    public static final int f90739c = 5;

    /* renamed from: d  reason: collision with root package name */
    public static final int f90740d = 6;

    /* renamed from: e  reason: collision with root package name */
    public static final int f90741e = 9;

    /* renamed from: f  reason: collision with root package name */
    public static final int f90742f = 12;

    /* renamed from: g  reason: collision with root package name */
    public static final int f90743g = 0;

    /* renamed from: h  reason: collision with root package name */
    public static final int f90744h = 1;

    /* renamed from: i  reason: collision with root package name */
    public static final int f90745i = 2;

    /* renamed from: j  reason: collision with root package name */
    public static final int f90746j = 3;

    /* renamed from: k  reason: collision with root package name */
    public static final int f90747k = 4;

    /* renamed from: l  reason: collision with root package name */
    public static final int f90748l = 5;

    /* renamed from: m  reason: collision with root package name */
    public static final int f90749m = 6;

    /* renamed from: n  reason: collision with root package name */
    public static final int f90750n = 7;

    /* renamed from: o  reason: collision with root package name */
    public static final int f90751o = 8;

    public static class a extends jcifs.dcerpc.f {

        /* renamed from: g  reason: collision with root package name */
        public int f90752g;

        /* renamed from: h  reason: collision with root package name */
        public k.a f90753h;

        public a(k.a aVar) {
            this.f90753h = aVar;
        }

        public void q(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            this.f90753h.j(aVar);
            this.f90752g = aVar.e();
        }

        public void x(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            this.f90753h.l(aVar);
        }

        public int y() {
            return 0;
        }
    }

    public static class b extends jcifs.dcerpc.ndr.d {

        /* renamed from: a  reason: collision with root package name */
        public k.c f90754a;

        /* renamed from: b  reason: collision with root package name */
        public k.c f90755b;

        /* renamed from: c  reason: collision with root package name */
        public k.c f90756c;

        /* renamed from: d  reason: collision with root package name */
        public k.d f90757d;

        /* renamed from: e  reason: collision with root package name */
        public k.b f90758e;

        public void j(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            aVar.b(4);
            if (this.f90754a == null) {
                this.f90754a = new k.c();
            }
            this.f90754a.f90719a = (short) aVar.f();
            this.f90754a.f90720b = (short) aVar.f();
            int e10 = aVar.e();
            aVar.b(4);
            if (this.f90755b == null) {
                this.f90755b = new k.c();
            }
            this.f90755b.f90719a = (short) aVar.f();
            this.f90755b.f90720b = (short) aVar.f();
            int e11 = aVar.e();
            aVar.b(4);
            if (this.f90756c == null) {
                this.f90756c = new k.c();
            }
            this.f90756c.f90719a = (short) aVar.f();
            this.f90756c.f90720b = (short) aVar.f();
            int e12 = aVar.e();
            aVar.b(4);
            if (this.f90757d == null) {
                this.f90757d = new k.d();
            }
            this.f90757d.f90722a = aVar.e();
            this.f90757d.f90723b = (short) aVar.f();
            this.f90757d.f90724c = (short) aVar.f();
            this.f90757d.f90725d = (byte) aVar.g();
            this.f90757d.f90726e = (byte) aVar.g();
            int i10 = aVar.f90961e;
            aVar.a(6);
            int e13 = aVar.e();
            if (e10 != 0) {
                jcifs.dcerpc.ndr.a aVar2 = aVar.f90963g;
                int e14 = aVar2.e();
                aVar2.e();
                int e15 = aVar2.e();
                int i11 = aVar2.f90961e;
                aVar2.a(e15 * 2);
                k.c cVar = this.f90754a;
                if (cVar.f90721c == null) {
                    if (e14 < 0 || e14 > 65535) {
                        throw new NdrException(NdrException.INVALID_CONFORMANCE);
                    }
                    cVar.f90721c = new short[e14];
                }
                aVar = aVar2.i(i11);
                for (int i12 = 0; i12 < e15; i12++) {
                    this.f90754a.f90721c[i12] = (short) aVar.f();
                }
            }
            if (e11 != 0) {
                jcifs.dcerpc.ndr.a aVar3 = aVar.f90963g;
                int e16 = aVar3.e();
                aVar3.e();
                int e17 = aVar3.e();
                int i13 = aVar3.f90961e;
                aVar3.a(e17 * 2);
                k.c cVar2 = this.f90755b;
                if (cVar2.f90721c == null) {
                    if (e16 < 0 || e16 > 65535) {
                        throw new NdrException(NdrException.INVALID_CONFORMANCE);
                    }
                    cVar2.f90721c = new short[e16];
                }
                aVar = aVar3.i(i13);
                for (int i14 = 0; i14 < e17; i14++) {
                    this.f90755b.f90721c[i14] = (short) aVar.f();
                }
            }
            if (e12 != 0) {
                jcifs.dcerpc.ndr.a aVar4 = aVar.f90963g;
                int e18 = aVar4.e();
                aVar4.e();
                int e19 = aVar4.e();
                int i15 = aVar4.f90961e;
                aVar4.a(e19 * 2);
                k.c cVar3 = this.f90756c;
                if (cVar3.f90721c == null) {
                    if (e18 < 0 || e18 > 65535) {
                        throw new NdrException(NdrException.INVALID_CONFORMANCE);
                    }
                    cVar3.f90721c = new short[e18];
                }
                aVar = aVar4.i(i15);
                for (int i16 = 0; i16 < e19; i16++) {
                    this.f90756c.f90721c[i16] = (short) aVar.f();
                }
            }
            k.d dVar = this.f90757d;
            if (dVar.f90727f == null) {
                dVar.f90727f = new byte[6];
            }
            jcifs.dcerpc.ndr.a i17 = aVar.i(i10);
            for (int i18 = 0; i18 < 6; i18++) {
                this.f90757d.f90727f[i18] = (byte) i17.g();
            }
            if (e13 != 0) {
                if (this.f90758e == null) {
                    this.f90758e = new k.b();
                }
                this.f90758e.j(i17.f90963g);
            }
        }

        public void l(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            aVar.m(this.f90754a.f90719a);
            aVar.m(this.f90754a.f90720b);
            aVar.l(this.f90754a.f90721c, 1);
            aVar.m(this.f90755b.f90719a);
            aVar.m(this.f90755b.f90720b);
            aVar.l(this.f90755b.f90721c, 1);
            aVar.m(this.f90756c.f90719a);
            aVar.m(this.f90756c.f90720b);
            aVar.l(this.f90756c.f90721c, 1);
            aVar.k(this.f90757d.f90722a);
            aVar.m(this.f90757d.f90723b);
            aVar.m(this.f90757d.f90724c);
            aVar.n(this.f90757d.f90725d);
            aVar.n(this.f90757d.f90726e);
            int i10 = aVar.f90961e;
            aVar.a(6);
            aVar.l(this.f90758e, 1);
            k.c cVar = this.f90754a;
            if (cVar.f90721c != null) {
                jcifs.dcerpc.ndr.a aVar2 = aVar.f90963g;
                int i11 = cVar.f90719a / 2;
                aVar2.k(cVar.f90720b / 2);
                aVar2.k(0);
                aVar2.k(i11);
                int i12 = aVar2.f90961e;
                aVar2.a(i11 * 2);
                aVar = aVar2.i(i12);
                for (int i13 = 0; i13 < i11; i13++) {
                    aVar.m(this.f90754a.f90721c[i13]);
                }
            }
            k.c cVar2 = this.f90755b;
            if (cVar2.f90721c != null) {
                jcifs.dcerpc.ndr.a aVar3 = aVar.f90963g;
                int i14 = cVar2.f90719a / 2;
                aVar3.k(cVar2.f90720b / 2);
                aVar3.k(0);
                aVar3.k(i14);
                int i15 = aVar3.f90961e;
                aVar3.a(i14 * 2);
                aVar = aVar3.i(i15);
                for (int i16 = 0; i16 < i14; i16++) {
                    aVar.m(this.f90755b.f90721c[i16]);
                }
            }
            k.c cVar3 = this.f90756c;
            if (cVar3.f90721c != null) {
                jcifs.dcerpc.ndr.a aVar4 = aVar.f90963g;
                int i17 = cVar3.f90719a / 2;
                aVar4.k(cVar3.f90720b / 2);
                aVar4.k(0);
                aVar4.k(i17);
                int i18 = aVar4.f90961e;
                aVar4.a(i17 * 2);
                aVar = aVar4.i(i18);
                for (int i19 = 0; i19 < i17; i19++) {
                    aVar.m(this.f90756c.f90721c[i19]);
                }
            }
            jcifs.dcerpc.ndr.a i20 = aVar.i(i10);
            for (int i21 = 0; i21 < 6; i21++) {
                i20.n(this.f90757d.f90727f[i21]);
            }
            k.b bVar = this.f90758e;
            if (bVar != null) {
                bVar.l(i20.f90963g);
            }
        }
    }

    public static class c extends jcifs.dcerpc.ndr.d {

        /* renamed from: a  reason: collision with root package name */
        public k.c f90759a;

        /* renamed from: b  reason: collision with root package name */
        public k.b f90760b;

        public void j(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            aVar.b(4);
            if (this.f90759a == null) {
                this.f90759a = new k.c();
            }
            this.f90759a.f90719a = (short) aVar.f();
            this.f90759a.f90720b = (short) aVar.f();
            int e10 = aVar.e();
            int e11 = aVar.e();
            if (e10 != 0) {
                jcifs.dcerpc.ndr.a aVar2 = aVar.f90963g;
                int e12 = aVar2.e();
                aVar2.e();
                int e13 = aVar2.e();
                int i10 = aVar2.f90961e;
                aVar2.a(e13 * 2);
                k.c cVar = this.f90759a;
                if (cVar.f90721c == null) {
                    if (e12 < 0 || e12 > 65535) {
                        throw new NdrException(NdrException.INVALID_CONFORMANCE);
                    }
                    cVar.f90721c = new short[e12];
                }
                aVar = aVar2.i(i10);
                for (int i11 = 0; i11 < e13; i11++) {
                    this.f90759a.f90721c[i11] = (short) aVar.f();
                }
            }
            if (e11 != 0) {
                if (this.f90760b == null) {
                    this.f90760b = new k.b();
                }
                this.f90760b.j(aVar.f90963g);
            }
        }

        public void l(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            aVar.m(this.f90759a.f90719a);
            aVar.m(this.f90759a.f90720b);
            aVar.l(this.f90759a.f90721c, 1);
            aVar.l(this.f90760b, 1);
            k.c cVar = this.f90759a;
            if (cVar.f90721c != null) {
                jcifs.dcerpc.ndr.a aVar2 = aVar.f90963g;
                int i10 = cVar.f90719a / 2;
                aVar2.k(cVar.f90720b / 2);
                aVar2.k(0);
                aVar2.k(i10);
                int i11 = aVar2.f90961e;
                aVar2.a(i10 * 2);
                aVar = aVar2.i(i11);
                for (int i12 = 0; i12 < i10; i12++) {
                    aVar.m(this.f90759a.f90721c[i12]);
                }
            }
            k.b bVar = this.f90760b;
            if (bVar != null) {
                bVar.l(aVar.f90963g);
            }
        }
    }

    public static class d extends jcifs.dcerpc.f {

        /* renamed from: g  reason: collision with root package name */
        public int f90761g;

        /* renamed from: h  reason: collision with root package name */
        public k.a f90762h;

        /* renamed from: i  reason: collision with root package name */
        public k f90763i;

        /* renamed from: j  reason: collision with root package name */
        public j f90764j;

        /* renamed from: k  reason: collision with root package name */
        public m f90765k;

        /* renamed from: l  reason: collision with root package name */
        public short f90766l;

        /* renamed from: m  reason: collision with root package name */
        public int f90767m;

        public d(k.a aVar, k kVar, j jVar, m mVar, short s10, int i10) {
            this.f90762h = aVar;
            this.f90763i = kVar;
            this.f90764j = jVar;
            this.f90765k = mVar;
            this.f90766l = s10;
            this.f90767m = i10;
        }

        public void q(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            if (aVar.e() != 0) {
                if (this.f90764j == null) {
                    this.f90764j = new j();
                }
                this.f90764j.j(aVar);
            }
            this.f90765k.j(aVar);
            this.f90767m = aVar.e();
            this.f90761g = aVar.e();
        }

        public void x(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            this.f90762h.l(aVar);
            this.f90763i.l(aVar);
            this.f90765k.l(aVar);
            aVar.m(this.f90766l);
            aVar.k(this.f90767m);
        }

        public int y() {
            return 15;
        }
    }

    public static class e extends jcifs.dcerpc.ndr.d {

        /* renamed from: a  reason: collision with root package name */
        public int f90768a;

        /* renamed from: b  reason: collision with root package name */
        public jcifs.dcerpc.ndr.f f90769b;

        /* renamed from: c  reason: collision with root package name */
        public k.c f90770c;

        /* renamed from: d  reason: collision with root package name */
        public int f90771d;

        /* renamed from: e  reason: collision with root package name */
        public int f90772e;

        /* renamed from: f  reason: collision with root package name */
        public g f90773f;

        public void j(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            this.f90768a = aVar.e();
            int e10 = aVar.e();
            int e11 = aVar.e();
            this.f90771d = aVar.e();
            this.f90772e = aVar.e();
            int e12 = aVar.e();
            if (e10 != 0) {
                aVar = aVar.f90963g;
                this.f90769b.j(aVar);
            }
            if (e11 != 0) {
                if (this.f90770c == null) {
                    this.f90770c = new k.c();
                }
                aVar = aVar.f90963g;
                this.f90770c.j(aVar);
            }
            if (e12 != 0) {
                if (this.f90773f == null) {
                    this.f90773f = new g();
                }
                this.f90773f.j(aVar.f90963g);
            }
        }

        public void l(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            aVar.k(this.f90768a);
            aVar.l(this.f90769b, 1);
            aVar.l(this.f90770c, 1);
            aVar.k(this.f90771d);
            aVar.k(this.f90772e);
            aVar.l(this.f90773f, 1);
            jcifs.dcerpc.ndr.f fVar = this.f90769b;
            if (fVar != null) {
                aVar = aVar.f90963g;
                fVar.l(aVar);
            }
            k.c cVar = this.f90770c;
            if (cVar != null) {
                aVar = aVar.f90963g;
                cVar.l(aVar);
            }
            g gVar = this.f90773f;
            if (gVar != null) {
                gVar.l(aVar.f90963g);
            }
        }
    }

    public static class f extends jcifs.dcerpc.f {

        /* renamed from: g  reason: collision with root package name */
        public int f90774g;

        /* renamed from: h  reason: collision with root package name */
        public String f90775h;

        /* renamed from: i  reason: collision with root package name */
        public e f90776i;

        /* renamed from: j  reason: collision with root package name */
        public int f90777j;

        /* renamed from: k  reason: collision with root package name */
        public k.a f90778k;

        public f(String str, e eVar, int i10, k.a aVar) {
            this.f90775h = str;
            this.f90776i = eVar;
            this.f90777j = i10;
            this.f90778k = aVar;
        }

        public void q(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            this.f90778k.j(aVar);
            this.f90774g = aVar.e();
        }

        public void x(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.l(this.f90775h, 1);
            String str = this.f90775h;
            if (str != null) {
                aVar.o(str);
            }
            this.f90776i.l(aVar);
            aVar.k(this.f90777j);
        }

        public int y() {
            return 44;
        }
    }

    public static class g extends jcifs.dcerpc.ndr.d {

        /* renamed from: a  reason: collision with root package name */
        public int f90779a;

        /* renamed from: b  reason: collision with root package name */
        public short f90780b;

        /* renamed from: c  reason: collision with root package name */
        public byte f90781c;

        /* renamed from: d  reason: collision with root package name */
        public byte f90782d;

        public void j(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            this.f90779a = aVar.e();
            this.f90780b = (short) aVar.f();
            this.f90781c = (byte) aVar.g();
            this.f90782d = (byte) aVar.g();
        }

        public void l(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            aVar.k(this.f90779a);
            aVar.m(this.f90780b);
            aVar.n(this.f90781c);
            aVar.n(this.f90782d);
        }
    }

    public static class h extends jcifs.dcerpc.f {

        /* renamed from: g  reason: collision with root package name */
        public int f90783g;

        /* renamed from: h  reason: collision with root package name */
        public k.a f90784h;

        /* renamed from: i  reason: collision with root package name */
        public short f90785i;

        /* renamed from: j  reason: collision with root package name */
        public jcifs.dcerpc.ndr.d f90786j;

        public h(k.a aVar, short s10, jcifs.dcerpc.ndr.d dVar) {
            this.f90784h = aVar;
            this.f90785i = s10;
            this.f90786j = dVar;
        }

        public void q(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            if (aVar.e() != 0) {
                aVar.f();
                this.f90786j.j(aVar);
            }
            this.f90783g = aVar.e();
        }

        public void x(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            this.f90784h.l(aVar);
            aVar.m(this.f90785i);
        }

        public int y() {
            return 46;
        }
    }

    public static class i extends jcifs.dcerpc.f {

        /* renamed from: g  reason: collision with root package name */
        public int f90787g;

        /* renamed from: h  reason: collision with root package name */
        public k.a f90788h;

        /* renamed from: i  reason: collision with root package name */
        public short f90789i;

        /* renamed from: j  reason: collision with root package name */
        public jcifs.dcerpc.ndr.d f90790j;

        public i(k.a aVar, short s10, jcifs.dcerpc.ndr.d dVar) {
            this.f90788h = aVar;
            this.f90789i = s10;
            this.f90790j = dVar;
        }

        public void q(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            if (aVar.e() != 0) {
                aVar.f();
                this.f90790j.j(aVar);
            }
            this.f90787g = aVar.e();
        }

        public void x(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            this.f90788h.l(aVar);
            aVar.m(this.f90789i);
        }

        public int y() {
            return 7;
        }
    }

    public static class j extends jcifs.dcerpc.ndr.d {

        /* renamed from: a  reason: collision with root package name */
        public int f90791a;

        /* renamed from: b  reason: collision with root package name */
        public q[] f90792b;

        /* renamed from: c  reason: collision with root package name */
        public int f90793c;

        public void j(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            this.f90791a = aVar.e();
            int e10 = aVar.e();
            this.f90793c = aVar.e();
            if (e10 != 0) {
                jcifs.dcerpc.ndr.a aVar2 = aVar.f90963g;
                int e11 = aVar2.e();
                int i10 = aVar2.f90961e;
                aVar2.a(e11 * 12);
                if (this.f90792b == null) {
                    if (e11 < 0 || e11 > 65535) {
                        throw new NdrException(NdrException.INVALID_CONFORMANCE);
                    }
                    this.f90792b = new q[e11];
                }
                jcifs.dcerpc.ndr.a i11 = aVar2.i(i10);
                for (int i12 = 0; i12 < e11; i12++) {
                    q[] qVarArr = this.f90792b;
                    if (qVarArr[i12] == null) {
                        qVarArr[i12] = new q();
                    }
                    this.f90792b[i12].j(i11);
                }
            }
        }

        public void l(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            aVar.k(this.f90791a);
            aVar.l(this.f90792b, 1);
            aVar.k(this.f90793c);
            if (this.f90792b != null) {
                jcifs.dcerpc.ndr.a aVar2 = aVar.f90963g;
                int i10 = this.f90791a;
                aVar2.k(i10);
                int i11 = aVar2.f90961e;
                aVar2.a(i10 * 12);
                jcifs.dcerpc.ndr.a i12 = aVar2.i(i11);
                for (int i13 = 0; i13 < i10; i13++) {
                    this.f90792b[i13].l(i12);
                }
            }
        }
    }

    public static class k extends jcifs.dcerpc.ndr.d {

        /* renamed from: a  reason: collision with root package name */
        public int f90794a;

        /* renamed from: b  reason: collision with root package name */
        public l[] f90795b;

        public void j(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            this.f90794a = aVar.e();
            if (aVar.e() != 0) {
                jcifs.dcerpc.ndr.a aVar2 = aVar.f90963g;
                int e10 = aVar2.e();
                int i10 = aVar2.f90961e;
                aVar2.a(e10 * 4);
                if (this.f90795b == null) {
                    if (e10 < 0 || e10 > 65535) {
                        throw new NdrException(NdrException.INVALID_CONFORMANCE);
                    }
                    this.f90795b = new l[e10];
                }
                jcifs.dcerpc.ndr.a i11 = aVar2.i(i10);
                for (int i12 = 0; i12 < e10; i12++) {
                    l[] lVarArr = this.f90795b;
                    if (lVarArr[i12] == null) {
                        lVarArr[i12] = new l();
                    }
                    this.f90795b[i12].j(i11);
                }
            }
        }

        public void l(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            aVar.k(this.f90794a);
            aVar.l(this.f90795b, 1);
            if (this.f90795b != null) {
                jcifs.dcerpc.ndr.a aVar2 = aVar.f90963g;
                int i10 = this.f90794a;
                aVar2.k(i10);
                int i11 = aVar2.f90961e;
                aVar2.a(i10 * 4);
                jcifs.dcerpc.ndr.a i12 = aVar2.i(i11);
                for (int i13 = 0; i13 < i10; i13++) {
                    this.f90795b[i13].l(i12);
                }
            }
        }
    }

    public static class l extends jcifs.dcerpc.ndr.d {

        /* renamed from: a  reason: collision with root package name */
        public k.b f90796a;

        public void j(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            if (aVar.e() != 0) {
                if (this.f90796a == null) {
                    this.f90796a = new k.b();
                }
                this.f90796a.j(aVar.f90963g);
            }
        }

        public void l(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            aVar.l(this.f90796a, 1);
            k.b bVar = this.f90796a;
            if (bVar != null) {
                bVar.l(aVar.f90963g);
            }
        }
    }

    public static class m extends jcifs.dcerpc.ndr.d {

        /* renamed from: a  reason: collision with root package name */
        public int f90797a;

        /* renamed from: b  reason: collision with root package name */
        public o[] f90798b;

        public void j(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            this.f90797a = aVar.e();
            if (aVar.e() != 0) {
                jcifs.dcerpc.ndr.a aVar2 = aVar.f90963g;
                int e10 = aVar2.e();
                int i10 = aVar2.f90961e;
                aVar2.a(e10 * 16);
                if (this.f90798b == null) {
                    if (e10 < 0 || e10 > 65535) {
                        throw new NdrException(NdrException.INVALID_CONFORMANCE);
                    }
                    this.f90798b = new o[e10];
                }
                jcifs.dcerpc.ndr.a i11 = aVar2.i(i10);
                for (int i12 = 0; i12 < e10; i12++) {
                    o[] oVarArr = this.f90798b;
                    if (oVarArr[i12] == null) {
                        oVarArr[i12] = new o();
                    }
                    this.f90798b[i12].j(i11);
                }
            }
        }

        public void l(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            aVar.k(this.f90797a);
            aVar.l(this.f90798b, 1);
            if (this.f90798b != null) {
                jcifs.dcerpc.ndr.a aVar2 = aVar.f90963g;
                int i10 = this.f90797a;
                aVar2.k(i10);
                int i11 = aVar2.f90961e;
                aVar2.a(i10 * 16);
                jcifs.dcerpc.ndr.a i12 = aVar2.i(i11);
                for (int i13 = 0; i13 < i10; i13++) {
                    this.f90798b[i13].l(i12);
                }
            }
        }
    }

    public static class n extends jcifs.dcerpc.ndr.d {

        /* renamed from: a  reason: collision with root package name */
        public int f90799a;

        /* renamed from: b  reason: collision with root package name */
        public p[] f90800b;

        public void j(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            this.f90799a = aVar.e();
            if (aVar.e() != 0) {
                jcifs.dcerpc.ndr.a aVar2 = aVar.f90963g;
                int e10 = aVar2.e();
                int i10 = aVar2.f90961e;
                aVar2.a(e10 * 12);
                if (this.f90800b == null) {
                    if (e10 < 0 || e10 > 65535) {
                        throw new NdrException(NdrException.INVALID_CONFORMANCE);
                    }
                    this.f90800b = new p[e10];
                }
                jcifs.dcerpc.ndr.a i11 = aVar2.i(i10);
                for (int i12 = 0; i12 < e10; i12++) {
                    p[] pVarArr = this.f90800b;
                    if (pVarArr[i12] == null) {
                        pVarArr[i12] = new p();
                    }
                    this.f90800b[i12].j(i11);
                }
            }
        }

        public void l(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            aVar.k(this.f90799a);
            aVar.l(this.f90800b, 1);
            if (this.f90800b != null) {
                jcifs.dcerpc.ndr.a aVar2 = aVar.f90963g;
                int i10 = this.f90799a;
                aVar2.k(i10);
                int i11 = aVar2.f90961e;
                aVar2.a(i10 * 12);
                jcifs.dcerpc.ndr.a i12 = aVar2.i(i11);
                for (int i13 = 0; i13 < i10; i13++) {
                    this.f90800b[i13].l(i12);
                }
            }
        }
    }

    public static class o extends jcifs.dcerpc.ndr.d {

        /* renamed from: a  reason: collision with root package name */
        public short f90801a;

        /* renamed from: b  reason: collision with root package name */
        public k.c f90802b;

        /* renamed from: c  reason: collision with root package name */
        public int f90803c;

        public void j(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            this.f90801a = (short) aVar.f();
            aVar.b(4);
            if (this.f90802b == null) {
                this.f90802b = new k.c();
            }
            this.f90802b.f90719a = (short) aVar.f();
            this.f90802b.f90720b = (short) aVar.f();
            int e10 = aVar.e();
            this.f90803c = aVar.e();
            if (e10 != 0) {
                jcifs.dcerpc.ndr.a aVar2 = aVar.f90963g;
                int e11 = aVar2.e();
                aVar2.e();
                int e12 = aVar2.e();
                int i10 = aVar2.f90961e;
                aVar2.a(e12 * 2);
                k.c cVar = this.f90802b;
                if (cVar.f90721c == null) {
                    if (e11 < 0 || e11 > 65535) {
                        throw new NdrException(NdrException.INVALID_CONFORMANCE);
                    }
                    cVar.f90721c = new short[e11];
                }
                jcifs.dcerpc.ndr.a i11 = aVar2.i(i10);
                for (int i12 = 0; i12 < e12; i12++) {
                    this.f90802b.f90721c[i12] = (short) i11.f();
                }
            }
        }

        public void l(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            aVar.m(this.f90801a);
            aVar.m(this.f90802b.f90719a);
            aVar.m(this.f90802b.f90720b);
            aVar.l(this.f90802b.f90721c, 1);
            aVar.k(this.f90803c);
            k.c cVar = this.f90802b;
            if (cVar.f90721c != null) {
                jcifs.dcerpc.ndr.a aVar2 = aVar.f90963g;
                int i10 = cVar.f90719a / 2;
                aVar2.k(cVar.f90720b / 2);
                aVar2.k(0);
                aVar2.k(i10);
                int i11 = aVar2.f90961e;
                aVar2.a(i10 * 2);
                jcifs.dcerpc.ndr.a i12 = aVar2.i(i11);
                for (int i13 = 0; i13 < i10; i13++) {
                    i12.m(this.f90802b.f90721c[i13]);
                }
            }
        }
    }

    public static class p extends jcifs.dcerpc.ndr.d {

        /* renamed from: a  reason: collision with root package name */
        public int f90804a;

        /* renamed from: b  reason: collision with root package name */
        public int f90805b;

        /* renamed from: c  reason: collision with root package name */
        public int f90806c;

        public void j(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            this.f90804a = aVar.f();
            this.f90805b = aVar.e();
            this.f90806c = aVar.e();
        }

        public void l(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            aVar.m(this.f90804a);
            aVar.k(this.f90805b);
            aVar.k(this.f90806c);
        }
    }

    public static class q extends jcifs.dcerpc.ndr.d {

        /* renamed from: a  reason: collision with root package name */
        public k.c f90807a;

        /* renamed from: b  reason: collision with root package name */
        public k.b f90808b;

        public void j(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            aVar.b(4);
            if (this.f90807a == null) {
                this.f90807a = new k.c();
            }
            this.f90807a.f90719a = (short) aVar.f();
            this.f90807a.f90720b = (short) aVar.f();
            int e10 = aVar.e();
            int e11 = aVar.e();
            if (e10 != 0) {
                jcifs.dcerpc.ndr.a aVar2 = aVar.f90963g;
                int e12 = aVar2.e();
                aVar2.e();
                int e13 = aVar2.e();
                int i10 = aVar2.f90961e;
                aVar2.a(e13 * 2);
                k.c cVar = this.f90807a;
                if (cVar.f90721c == null) {
                    if (e12 < 0 || e12 > 65535) {
                        throw new NdrException(NdrException.INVALID_CONFORMANCE);
                    }
                    cVar.f90721c = new short[e12];
                }
                aVar = aVar2.i(i10);
                for (int i11 = 0; i11 < e13; i11++) {
                    this.f90807a.f90721c[i11] = (short) aVar.f();
                }
            }
            if (e11 != 0) {
                if (this.f90808b == null) {
                    this.f90808b = new k.b();
                }
                this.f90808b.j(aVar.f90963g);
            }
        }

        public void l(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            aVar.m(this.f90807a.f90719a);
            aVar.m(this.f90807a.f90720b);
            aVar.l(this.f90807a.f90721c, 1);
            aVar.l(this.f90808b, 1);
            k.c cVar = this.f90807a;
            if (cVar.f90721c != null) {
                jcifs.dcerpc.ndr.a aVar2 = aVar.f90963g;
                int i10 = cVar.f90719a / 2;
                aVar2.k(cVar.f90720b / 2);
                aVar2.k(0);
                aVar2.k(i10);
                int i11 = aVar2.f90961e;
                aVar2.a(i10 * 2);
                aVar = aVar2.i(i11);
                for (int i12 = 0; i12 < i10; i12++) {
                    aVar.m(this.f90807a.f90721c[i12]);
                }
            }
            k.b bVar = this.f90808b;
            if (bVar != null) {
                bVar.l(aVar.f90963g);
            }
        }
    }

    public static String a() {
        return "12345778-1234-abcd-ef00-0123456789ab:0.0";
    }
}
