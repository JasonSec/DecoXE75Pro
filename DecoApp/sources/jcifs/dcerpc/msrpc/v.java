package jcifs.dcerpc.msrpc;

import jcifs.dcerpc.k;
import jcifs.dcerpc.msrpc.t;
import jcifs.dcerpc.ndr.NdrException;

public class v {

    /* renamed from: a  reason: collision with root package name */
    public static final int f90842a = 1;

    /* renamed from: b  reason: collision with root package name */
    public static final int f90843b = 2;

    /* renamed from: c  reason: collision with root package name */
    public static final int f90844c = 4;

    /* renamed from: d  reason: collision with root package name */
    public static final int f90845d = 8;

    /* renamed from: e  reason: collision with root package name */
    public static final int f90846e = 16;

    /* renamed from: f  reason: collision with root package name */
    public static final int f90847f = 32;

    /* renamed from: g  reason: collision with root package name */
    public static final int f90848g = 64;

    /* renamed from: h  reason: collision with root package name */
    public static final int f90849h = 128;

    /* renamed from: i  reason: collision with root package name */
    public static final int f90850i = 256;

    /* renamed from: j  reason: collision with root package name */
    public static final int f90851j = 512;

    /* renamed from: k  reason: collision with root package name */
    public static final int f90852k = 1024;

    /* renamed from: l  reason: collision with root package name */
    public static final int f90853l = 2048;

    /* renamed from: m  reason: collision with root package name */
    public static final int f90854m = 4096;

    /* renamed from: n  reason: collision with root package name */
    public static final int f90855n = 8192;

    /* renamed from: o  reason: collision with root package name */
    public static final int f90856o = 16384;

    /* renamed from: p  reason: collision with root package name */
    public static final int f90857p = 32768;

    /* renamed from: q  reason: collision with root package name */
    public static final int f90858q = 65536;

    /* renamed from: r  reason: collision with root package name */
    public static final int f90859r = 1;

    /* renamed from: s  reason: collision with root package name */
    public static final int f90860s = 2;

    /* renamed from: t  reason: collision with root package name */
    public static final int f90861t = 4;

    /* renamed from: u  reason: collision with root package name */
    public static final int f90862u = 8;

    /* renamed from: v  reason: collision with root package name */
    public static final int f90863v = 16;

    /* renamed from: w  reason: collision with root package name */
    public static final int f90864w = 536870912;

    /* renamed from: x  reason: collision with root package name */
    public static final int f90865x = -1073741824;

    public static class a extends jcifs.dcerpc.f {

        /* renamed from: g  reason: collision with root package name */
        public int f90866g;

        /* renamed from: h  reason: collision with root package name */
        public k.a f90867h;

        public a(k.a aVar) {
            this.f90867h = aVar;
        }

        public void q(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            this.f90866g = aVar.e();
        }

        public void x(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            this.f90867h.l(aVar);
        }

        public int y() {
            return 1;
        }
    }

    public static class b extends jcifs.dcerpc.f {

        /* renamed from: g  reason: collision with root package name */
        public int f90868g;

        /* renamed from: h  reason: collision with root package name */
        public String f90869h;

        /* renamed from: i  reason: collision with root package name */
        public int f90870i;

        /* renamed from: j  reason: collision with root package name */
        public k.a f90871j;

        public b(String str, int i10, k.a aVar) {
            this.f90869h = str;
            this.f90870i = i10;
            this.f90871j = aVar;
        }

        public void q(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            this.f90871j.j(aVar);
            this.f90868g = aVar.e();
        }

        public void x(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.l(this.f90869h, 1);
            String str = this.f90869h;
            if (str != null) {
                aVar.o(str);
            }
            aVar.k(this.f90870i);
        }

        public int y() {
            return 57;
        }
    }

    public static class c extends jcifs.dcerpc.f {

        /* renamed from: g  reason: collision with root package name */
        public int f90872g;

        /* renamed from: h  reason: collision with root package name */
        public String f90873h;

        /* renamed from: i  reason: collision with root package name */
        public int f90874i;

        /* renamed from: j  reason: collision with root package name */
        public int f90875j;

        /* renamed from: k  reason: collision with root package name */
        public k.a f90876k;

        public c(String str, int i10, int i11, k.a aVar) {
            this.f90873h = str;
            this.f90874i = i10;
            this.f90875j = i11;
            this.f90876k = aVar;
        }

        public void q(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            this.f90876k.j(aVar);
            this.f90872g = aVar.e();
        }

        public void x(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.l(this.f90873h, 1);
            String str = this.f90873h;
            if (str != null) {
                aVar.o(str);
            }
            aVar.k(this.f90874i);
            aVar.k(this.f90875j);
        }

        public int y() {
            return 62;
        }
    }

    public static class d extends jcifs.dcerpc.f {

        /* renamed from: g  reason: collision with root package name */
        public int f90877g;

        /* renamed from: h  reason: collision with root package name */
        public k.a f90878h;

        /* renamed from: i  reason: collision with root package name */
        public int f90879i;

        /* renamed from: j  reason: collision with root package name */
        public int f90880j;

        /* renamed from: k  reason: collision with root package name */
        public j f90881k;

        /* renamed from: l  reason: collision with root package name */
        public int f90882l;

        public d(k.a aVar, int i10, int i11, j jVar, int i12) {
            this.f90878h = aVar;
            this.f90879i = i10;
            this.f90880j = i11;
            this.f90881k = jVar;
            this.f90882l = i12;
        }

        public void q(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            this.f90879i = aVar.e();
            if (aVar.e() != 0) {
                if (this.f90881k == null) {
                    this.f90881k = new j();
                }
                this.f90881k.j(aVar);
            }
            this.f90882l = aVar.e();
            this.f90877g = aVar.e();
        }

        public void x(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            this.f90878h.l(aVar);
            aVar.k(this.f90879i);
            aVar.k(this.f90880j);
        }

        public int y() {
            return 15;
        }
    }

    public static class e extends jcifs.dcerpc.f {

        /* renamed from: g  reason: collision with root package name */
        public int f90883g;

        /* renamed from: h  reason: collision with root package name */
        public k.a f90884h;

        /* renamed from: i  reason: collision with root package name */
        public t.k f90885i;

        public e(k.a aVar, t.k kVar) {
            this.f90884h = aVar;
            this.f90885i = kVar;
        }

        public void q(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            this.f90885i.j(aVar);
            this.f90883g = aVar.e();
        }

        public void x(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            this.f90884h.l(aVar);
        }

        public int y() {
            return 33;
        }
    }

    public static class f extends jcifs.dcerpc.f {

        /* renamed from: g  reason: collision with root package name */
        public int f90886g;

        /* renamed from: h  reason: collision with root package name */
        public k.a f90887h;

        /* renamed from: i  reason: collision with root package name */
        public int f90888i;

        /* renamed from: j  reason: collision with root package name */
        public int f90889j;

        /* renamed from: k  reason: collision with root package name */
        public k.a f90890k;

        public f(k.a aVar, int i10, int i11, k.a aVar2) {
            this.f90887h = aVar;
            this.f90888i = i10;
            this.f90889j = i11;
            this.f90890k = aVar2;
        }

        public void q(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            this.f90890k.j(aVar);
            this.f90886g = aVar.e();
        }

        public void x(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            this.f90887h.l(aVar);
            aVar.k(this.f90888i);
            aVar.k(this.f90889j);
        }

        public int y() {
            return 27;
        }
    }

    public static class g extends jcifs.dcerpc.f {

        /* renamed from: g  reason: collision with root package name */
        public int f90891g;

        /* renamed from: h  reason: collision with root package name */
        public k.a f90892h;

        /* renamed from: i  reason: collision with root package name */
        public int f90893i;

        /* renamed from: j  reason: collision with root package name */
        public k.b f90894j;

        /* renamed from: k  reason: collision with root package name */
        public k.a f90895k;

        public g(k.a aVar, int i10, k.b bVar, k.a aVar2) {
            this.f90892h = aVar;
            this.f90893i = i10;
            this.f90894j = bVar;
            this.f90895k = aVar2;
        }

        public void q(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            this.f90895k.j(aVar);
            this.f90891g = aVar.e();
        }

        public void x(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            this.f90892h.l(aVar);
            aVar.k(this.f90893i);
            this.f90894j.l(aVar);
        }

        public int y() {
            return 7;
        }
    }

    public static class h extends jcifs.dcerpc.ndr.d {

        /* renamed from: a  reason: collision with root package name */
        public int f90896a;

        /* renamed from: b  reason: collision with root package name */
        public int f90897b;

        public void j(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            this.f90896a = aVar.e();
            this.f90897b = aVar.e();
        }

        public void l(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            aVar.k(this.f90896a);
            aVar.k(this.f90897b);
        }
    }

    public static class i extends jcifs.dcerpc.ndr.d {

        /* renamed from: a  reason: collision with root package name */
        public int f90898a;

        /* renamed from: b  reason: collision with root package name */
        public h[] f90899b;

        public void j(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            this.f90898a = aVar.e();
            if (aVar.e() != 0) {
                jcifs.dcerpc.ndr.a aVar2 = aVar.f90963g;
                int e10 = aVar2.e();
                int i10 = aVar2.f90961e;
                aVar2.a(e10 * 8);
                if (this.f90899b == null) {
                    if (e10 < 0 || e10 > 65535) {
                        throw new NdrException(NdrException.INVALID_CONFORMANCE);
                    }
                    this.f90899b = new h[e10];
                }
                jcifs.dcerpc.ndr.a i11 = aVar2.i(i10);
                for (int i12 = 0; i12 < e10; i12++) {
                    h[] hVarArr = this.f90899b;
                    if (hVarArr[i12] == null) {
                        hVarArr[i12] = new h();
                    }
                    this.f90899b[i12].j(i11);
                }
            }
        }

        public void l(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            aVar.k(this.f90898a);
            aVar.l(this.f90899b, 1);
            if (this.f90899b != null) {
                jcifs.dcerpc.ndr.a aVar2 = aVar.f90963g;
                int i10 = this.f90898a;
                aVar2.k(i10);
                int i11 = aVar2.f90961e;
                aVar2.a(i10 * 8);
                jcifs.dcerpc.ndr.a i12 = aVar2.i(i11);
                for (int i13 = 0; i13 < i10; i13++) {
                    this.f90899b[i13].l(i12);
                }
            }
        }
    }

    public static class j extends jcifs.dcerpc.ndr.d {

        /* renamed from: a  reason: collision with root package name */
        public int f90900a;

        /* renamed from: b  reason: collision with root package name */
        public k[] f90901b;

        public void j(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            this.f90900a = aVar.e();
            if (aVar.e() != 0) {
                jcifs.dcerpc.ndr.a aVar2 = aVar.f90963g;
                int e10 = aVar2.e();
                int i10 = aVar2.f90961e;
                aVar2.a(e10 * 12);
                if (this.f90901b == null) {
                    if (e10 < 0 || e10 > 65535) {
                        throw new NdrException(NdrException.INVALID_CONFORMANCE);
                    }
                    this.f90901b = new k[e10];
                }
                jcifs.dcerpc.ndr.a i11 = aVar2.i(i10);
                for (int i12 = 0; i12 < e10; i12++) {
                    k[] kVarArr = this.f90901b;
                    if (kVarArr[i12] == null) {
                        kVarArr[i12] = new k();
                    }
                    this.f90901b[i12].j(i11);
                }
            }
        }

        public void l(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            aVar.k(this.f90900a);
            aVar.l(this.f90901b, 1);
            if (this.f90901b != null) {
                jcifs.dcerpc.ndr.a aVar2 = aVar.f90963g;
                int i10 = this.f90900a;
                aVar2.k(i10);
                int i11 = aVar2.f90961e;
                aVar2.a(i10 * 12);
                jcifs.dcerpc.ndr.a i12 = aVar2.i(i11);
                for (int i13 = 0; i13 < i10; i13++) {
                    this.f90901b[i13].l(i12);
                }
            }
        }
    }

    public static class k extends jcifs.dcerpc.ndr.d {

        /* renamed from: a  reason: collision with root package name */
        public int f90902a;

        /* renamed from: b  reason: collision with root package name */
        public k.c f90903b;

        public void j(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            this.f90902a = aVar.e();
            aVar.b(4);
            if (this.f90903b == null) {
                this.f90903b = new k.c();
            }
            this.f90903b.f90719a = (short) aVar.f();
            this.f90903b.f90720b = (short) aVar.f();
            if (aVar.e() != 0) {
                jcifs.dcerpc.ndr.a aVar2 = aVar.f90963g;
                int e10 = aVar2.e();
                aVar2.e();
                int e11 = aVar2.e();
                int i10 = aVar2.f90961e;
                aVar2.a(e11 * 2);
                k.c cVar = this.f90903b;
                if (cVar.f90721c == null) {
                    if (e10 < 0 || e10 > 65535) {
                        throw new NdrException(NdrException.INVALID_CONFORMANCE);
                    }
                    cVar.f90721c = new short[e10];
                }
                jcifs.dcerpc.ndr.a i11 = aVar2.i(i10);
                for (int i12 = 0; i12 < e11; i12++) {
                    this.f90903b.f90721c[i12] = (short) i11.f();
                }
            }
        }

        public void l(jcifs.dcerpc.ndr.a aVar) throws NdrException {
            aVar.b(4);
            aVar.k(this.f90902a);
            aVar.m(this.f90903b.f90719a);
            aVar.m(this.f90903b.f90720b);
            aVar.l(this.f90903b.f90721c, 1);
            k.c cVar = this.f90903b;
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
                    i12.m(this.f90903b.f90721c[i13]);
                }
            }
        }
    }

    public static String a() {
        return "12345778-1234-abcd-ef00-0123456789ac:1.0";
    }
}
