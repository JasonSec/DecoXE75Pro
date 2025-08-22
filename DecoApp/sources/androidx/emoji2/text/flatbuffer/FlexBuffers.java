package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import kotlin.z0;

public class FlexBuffers {
    public static final int A = 26;
    public static final int B = 36;
    /* access modifiers changed from: private */
    public static final p C = new a(new byte[]{0}, 1);
    static final /* synthetic */ boolean D = false;

    /* renamed from: a  reason: collision with root package name */
    public static final int f11207a = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final int f11208b = 1;

    /* renamed from: c  reason: collision with root package name */
    public static final int f11209c = 2;

    /* renamed from: d  reason: collision with root package name */
    public static final int f11210d = 3;

    /* renamed from: e  reason: collision with root package name */
    public static final int f11211e = 4;

    /* renamed from: f  reason: collision with root package name */
    public static final int f11212f = 5;

    /* renamed from: g  reason: collision with root package name */
    public static final int f11213g = 6;

    /* renamed from: h  reason: collision with root package name */
    public static final int f11214h = 7;

    /* renamed from: i  reason: collision with root package name */
    public static final int f11215i = 8;

    /* renamed from: j  reason: collision with root package name */
    public static final int f11216j = 9;

    /* renamed from: k  reason: collision with root package name */
    public static final int f11217k = 10;

    /* renamed from: l  reason: collision with root package name */
    public static final int f11218l = 11;

    /* renamed from: m  reason: collision with root package name */
    public static final int f11219m = 12;

    /* renamed from: n  reason: collision with root package name */
    public static final int f11220n = 13;

    /* renamed from: o  reason: collision with root package name */
    public static final int f11221o = 14;

    /* renamed from: p  reason: collision with root package name */
    public static final int f11222p = 15;

    /* renamed from: q  reason: collision with root package name */
    public static final int f11223q = 16;

    /* renamed from: r  reason: collision with root package name */
    public static final int f11224r = 17;

    /* renamed from: s  reason: collision with root package name */
    public static final int f11225s = 18;

    /* renamed from: t  reason: collision with root package name */
    public static final int f11226t = 19;

    /* renamed from: u  reason: collision with root package name */
    public static final int f11227u = 20;

    /* renamed from: v  reason: collision with root package name */
    public static final int f11228v = 21;

    /* renamed from: w  reason: collision with root package name */
    public static final int f11229w = 22;

    /* renamed from: x  reason: collision with root package name */
    public static final int f11230x = 23;

    /* renamed from: y  reason: collision with root package name */
    public static final int f11231y = 24;

    /* renamed from: z  reason: collision with root package name */
    public static final int f11232z = 25;

    public static class FlexBufferException extends RuntimeException {
        FlexBufferException(String str) {
            super(str);
        }
    }

    public static class a extends g {

        /* renamed from: e  reason: collision with root package name */
        static final a f11233e = new a(FlexBuffers.C, 1, 1);

        /* renamed from: f  reason: collision with root package name */
        static final /* synthetic */ boolean f11234f = false;

        a(p pVar, int i10, int i11) {
            super(pVar, i10, i11);
        }

        public static a d() {
            return f11233e;
        }

        public StringBuilder a(StringBuilder sb2) {
            sb2.append('\"');
            sb2.append(this.f11238a.i(this.f11239b, b()));
            sb2.append('\"');
            return sb2;
        }

        public /* bridge */ /* synthetic */ int b() {
            return super.b();
        }

        public ByteBuffer c() {
            ByteBuffer wrap = ByteBuffer.wrap(this.f11238a.f());
            wrap.position(this.f11239b);
            wrap.limit(this.f11239b + b());
            return wrap.asReadOnlyBuffer().slice();
        }

        public byte e(int i10) {
            return this.f11238a.get(this.f11239b + i10);
        }

        public byte[] f() {
            int b10 = b();
            byte[] bArr = new byte[b10];
            for (int i10 = 0; i10 < b10; i10++) {
                bArr[i10] = this.f11238a.get(this.f11239b + i10);
            }
            return bArr;
        }

        public String toString() {
            return this.f11238a.i(this.f11239b, b());
        }
    }

    public static class b extends e {
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public static final b f11235d = new b(FlexBuffers.C, 0, 0);

        b(p pVar, int i10, int i11) {
            super(pVar, i10, i11);
        }

        public static b d() {
            return f11235d;
        }

        public StringBuilder a(StringBuilder sb2) {
            sb2.append(toString());
            return sb2;
        }

        /* access modifiers changed from: package-private */
        public int c(byte[] bArr) {
            byte b10;
            byte b11;
            int i10 = this.f11239b;
            int i11 = 0;
            do {
                b10 = this.f11238a.get(i10);
                b11 = bArr[i11];
                if (b10 == 0) {
                    return b10 - b11;
                }
                i10++;
                i11++;
                if (i11 == bArr.length) {
                    return b10 - b11;
                }
            } while (b10 == b11);
            return b10 - b11;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return bVar.f11239b == this.f11239b && bVar.f11240c == this.f11240c;
        }

        public int hashCode() {
            return this.f11239b ^ this.f11240c;
        }

        public String toString() {
            int i10 = this.f11239b;
            while (this.f11238a.get(i10) != 0) {
                i10++;
            }
            int i11 = this.f11239b;
            return this.f11238a.i(i11, i10 - i11);
        }
    }

    public static class c {

        /* renamed from: a  reason: collision with root package name */
        private final h f11236a;

        c(h hVar) {
            this.f11236a = hVar;
        }

        public b a(int i10) {
            if (i10 >= b()) {
                return b.f11235d;
            }
            h hVar = this.f11236a;
            h hVar2 = this.f11236a;
            p pVar = hVar2.f11238a;
            return new b(pVar, FlexBuffers.i(pVar, hVar.f11239b + (i10 * hVar.f11240c), hVar2.f11240c), 1);
        }

        public int b() {
            return this.f11236a.b();
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append('[');
            for (int i10 = 0; i10 < this.f11236a.b(); i10++) {
                this.f11236a.d(i10).z(sb2);
                if (i10 != this.f11236a.b() - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append("]");
            return sb2.toString();
        }
    }

    public static class d extends j {

        /* renamed from: f  reason: collision with root package name */
        private static final d f11237f = new d(FlexBuffers.C, 1, 1);

        d(p pVar, int i10, int i11) {
            super(pVar, i10, i11);
        }

        private int f(c cVar, byte[] bArr) {
            int b10 = cVar.b() - 1;
            int i10 = 0;
            while (i10 <= b10) {
                int i11 = (i10 + b10) >>> 1;
                int c10 = cVar.a(i11).c(bArr);
                if (c10 < 0) {
                    i10 = i11 + 1;
                } else if (c10 <= 0) {
                    return i11;
                } else {
                    b10 = i11 - 1;
                }
            }
            return -(i10 + 1);
        }

        public static d g() {
            return f11237f;
        }

        public StringBuilder a(StringBuilder sb2) {
            sb2.append("{ ");
            c j10 = j();
            int b10 = b();
            j k10 = k();
            for (int i10 = 0; i10 < b10; i10++) {
                sb2.append('\"');
                sb2.append(j10.a(i10).toString());
                sb2.append("\" : ");
                sb2.append(k10.d(i10).toString());
                if (i10 != b10 - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append(" }");
            return sb2;
        }

        public f h(String str) {
            return i(str.getBytes(StandardCharsets.UTF_8));
        }

        public f i(byte[] bArr) {
            c j10 = j();
            int b10 = j10.b();
            int f10 = f(j10, bArr);
            return (f10 < 0 || f10 >= b10) ? f.f11241f : d(f10);
        }

        public c j() {
            int i10 = this.f11239b - (this.f11240c * 3);
            p pVar = this.f11238a;
            int c10 = FlexBuffers.i(pVar, i10, this.f11240c);
            p pVar2 = this.f11238a;
            int i11 = this.f11240c;
            return new c(new h(pVar, c10, FlexBuffers.n(pVar2, i10 + i11, i11), 4));
        }

        public j k() {
            return new j(this.f11238a, this.f11239b, this.f11240c);
        }
    }

    private static abstract class e {

        /* renamed from: a  reason: collision with root package name */
        p f11238a;

        /* renamed from: b  reason: collision with root package name */
        int f11239b;

        /* renamed from: c  reason: collision with root package name */
        int f11240c;

        e(p pVar, int i10, int i11) {
            this.f11238a = pVar;
            this.f11239b = i10;
            this.f11240c = i11;
        }

        public abstract StringBuilder a(StringBuilder sb2);

        public String toString() {
            return a(new StringBuilder(128)).toString();
        }
    }

    public static class f {
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public static final f f11241f = new f(FlexBuffers.C, 0, 1, 0);

        /* renamed from: a  reason: collision with root package name */
        private p f11242a;

        /* renamed from: b  reason: collision with root package name */
        private int f11243b;

        /* renamed from: c  reason: collision with root package name */
        private int f11244c;

        /* renamed from: d  reason: collision with root package name */
        private int f11245d;

        /* renamed from: e  reason: collision with root package name */
        private int f11246e;

        f(p pVar, int i10, int i11, int i12) {
            this(pVar, i10, i11, 1 << (i12 & 3), i12 >> 2);
        }

        f(p pVar, int i10, int i11, int i12, int i13) {
            this.f11242a = pVar;
            this.f11243b = i10;
            this.f11244c = i11;
            this.f11245d = i12;
            this.f11246e = i13;
        }

        public a b() {
            if (!m() && !v()) {
                return a.d();
            }
            p pVar = this.f11242a;
            return new a(pVar, FlexBuffers.i(pVar, this.f11243b, this.f11244c), this.f11245d);
        }

        public boolean c() {
            return n() ? this.f11242a.get(this.f11243b) != 0 : j() != 0;
        }

        public double d() {
            int i10 = this.f11246e;
            if (i10 == 3) {
                return FlexBuffers.m(this.f11242a, this.f11243b, this.f11244c);
            }
            if (i10 == 1) {
                return (double) FlexBuffers.n(this.f11242a, this.f11243b, this.f11244c);
            }
            if (i10 != 2) {
                if (i10 == 5) {
                    return Double.parseDouble(i());
                }
                if (i10 == 6) {
                    p pVar = this.f11242a;
                    return (double) FlexBuffers.n(pVar, FlexBuffers.i(pVar, this.f11243b, this.f11244c), this.f11245d);
                } else if (i10 == 7) {
                    p pVar2 = this.f11242a;
                    return (double) FlexBuffers.p(pVar2, FlexBuffers.i(pVar2, this.f11243b, this.f11244c), this.f11245d);
                } else if (i10 == 8) {
                    p pVar3 = this.f11242a;
                    return FlexBuffers.m(pVar3, FlexBuffers.i(pVar3, this.f11243b, this.f11244c), this.f11245d);
                } else if (i10 == 10) {
                    return (double) k().b();
                } else {
                    if (i10 != 26) {
                        return 0.0d;
                    }
                }
            }
            return (double) FlexBuffers.p(this.f11242a, this.f11243b, this.f11244c);
        }

        public int e() {
            int i10 = this.f11246e;
            if (i10 == 1) {
                return FlexBuffers.n(this.f11242a, this.f11243b, this.f11244c);
            }
            if (i10 == 2) {
                return (int) FlexBuffers.p(this.f11242a, this.f11243b, this.f11244c);
            }
            if (i10 == 3) {
                return (int) FlexBuffers.m(this.f11242a, this.f11243b, this.f11244c);
            }
            if (i10 == 5) {
                return Integer.parseInt(i());
            }
            if (i10 == 6) {
                p pVar = this.f11242a;
                return FlexBuffers.n(pVar, FlexBuffers.i(pVar, this.f11243b, this.f11244c), this.f11245d);
            } else if (i10 == 7) {
                p pVar2 = this.f11242a;
                return (int) FlexBuffers.p(pVar2, FlexBuffers.i(pVar2, this.f11243b, this.f11244c), this.f11244c);
            } else if (i10 == 8) {
                p pVar3 = this.f11242a;
                return (int) FlexBuffers.m(pVar3, FlexBuffers.i(pVar3, this.f11243b, this.f11244c), this.f11245d);
            } else if (i10 == 10) {
                return k().b();
            } else {
                if (i10 != 26) {
                    return 0;
                }
                return FlexBuffers.n(this.f11242a, this.f11243b, this.f11244c);
            }
        }

        public b f() {
            if (!r()) {
                return b.d();
            }
            p pVar = this.f11242a;
            return new b(pVar, FlexBuffers.i(pVar, this.f11243b, this.f11244c), this.f11245d);
        }

        public long g() {
            int i10 = this.f11246e;
            if (i10 == 1) {
                return FlexBuffers.o(this.f11242a, this.f11243b, this.f11244c);
            }
            if (i10 == 2) {
                return FlexBuffers.p(this.f11242a, this.f11243b, this.f11244c);
            }
            if (i10 == 3) {
                return (long) FlexBuffers.m(this.f11242a, this.f11243b, this.f11244c);
            }
            if (i10 == 5) {
                try {
                    return Long.parseLong(i());
                } catch (NumberFormatException unused) {
                    return 0;
                }
            } else if (i10 == 6) {
                p pVar = this.f11242a;
                return FlexBuffers.o(pVar, FlexBuffers.i(pVar, this.f11243b, this.f11244c), this.f11245d);
            } else if (i10 == 7) {
                p pVar2 = this.f11242a;
                return FlexBuffers.p(pVar2, FlexBuffers.i(pVar2, this.f11243b, this.f11244c), this.f11244c);
            } else if (i10 == 8) {
                p pVar3 = this.f11242a;
                return (long) FlexBuffers.m(pVar3, FlexBuffers.i(pVar3, this.f11243b, this.f11244c), this.f11245d);
            } else if (i10 == 10) {
                return (long) k().b();
            } else {
                if (i10 != 26) {
                    return 0;
                }
                return (long) FlexBuffers.n(this.f11242a, this.f11243b, this.f11244c);
            }
        }

        public d h() {
            if (!s()) {
                return d.g();
            }
            p pVar = this.f11242a;
            return new d(pVar, FlexBuffers.i(pVar, this.f11243b, this.f11244c), this.f11245d);
        }

        public String i() {
            int c10;
            p pVar;
            int i10;
            if (v()) {
                c10 = FlexBuffers.i(this.f11242a, this.f11243b, this.f11244c);
                p pVar2 = this.f11242a;
                int i11 = this.f11245d;
                i10 = (int) FlexBuffers.p(pVar2, c10 - i11, i11);
                pVar = this.f11242a;
            } else if (!r()) {
                return "";
            } else {
                c10 = FlexBuffers.i(this.f11242a, this.f11243b, this.f11245d);
                int i12 = c10;
                while (this.f11242a.get(i12) != 0) {
                    i12++;
                }
                pVar = this.f11242a;
                i10 = i12 - c10;
            }
            return pVar.i(c10, i10);
        }

        public long j() {
            int i10 = this.f11246e;
            if (i10 == 2) {
                return FlexBuffers.p(this.f11242a, this.f11243b, this.f11244c);
            }
            if (i10 == 1) {
                return FlexBuffers.o(this.f11242a, this.f11243b, this.f11244c);
            }
            if (i10 == 3) {
                return (long) FlexBuffers.m(this.f11242a, this.f11243b, this.f11244c);
            }
            if (i10 == 10) {
                return (long) k().b();
            }
            if (i10 == 26) {
                return (long) FlexBuffers.n(this.f11242a, this.f11243b, this.f11244c);
            }
            if (i10 == 5) {
                return Long.parseLong(i());
            }
            if (i10 == 6) {
                p pVar = this.f11242a;
                return FlexBuffers.o(pVar, FlexBuffers.i(pVar, this.f11243b, this.f11244c), this.f11245d);
            } else if (i10 == 7) {
                p pVar2 = this.f11242a;
                return FlexBuffers.p(pVar2, FlexBuffers.i(pVar2, this.f11243b, this.f11244c), this.f11245d);
            } else if (i10 != 8) {
                return 0;
            } else {
                p pVar3 = this.f11242a;
                return (long) FlexBuffers.m(pVar3, FlexBuffers.i(pVar3, this.f11243b, this.f11244c), this.f11244c);
            }
        }

        public j k() {
            if (y()) {
                p pVar = this.f11242a;
                return new j(pVar, FlexBuffers.i(pVar, this.f11243b, this.f11244c), this.f11245d);
            }
            int i10 = this.f11246e;
            if (i10 == 15) {
                p pVar2 = this.f11242a;
                return new h(pVar2, FlexBuffers.i(pVar2, this.f11243b, this.f11244c), this.f11245d, 4);
            } else if (!FlexBuffers.k(i10)) {
                return j.c();
            } else {
                p pVar3 = this.f11242a;
                return new h(pVar3, FlexBuffers.i(pVar3, this.f11243b, this.f11244c), this.f11245d, FlexBuffers.r(this.f11246e));
            }
        }

        public int l() {
            return this.f11246e;
        }

        public boolean m() {
            return this.f11246e == 25;
        }

        public boolean n() {
            return this.f11246e == 26;
        }

        public boolean o() {
            int i10 = this.f11246e;
            return i10 == 3 || i10 == 8;
        }

        public boolean p() {
            int i10 = this.f11246e;
            return i10 == 1 || i10 == 6;
        }

        public boolean q() {
            return p() || x();
        }

        public boolean r() {
            return this.f11246e == 4;
        }

        public boolean s() {
            return this.f11246e == 9;
        }

        public boolean t() {
            return this.f11246e == 0;
        }

        public String toString() {
            return z(new StringBuilder(128)).toString();
        }

        public boolean u() {
            return q() || o();
        }

        public boolean v() {
            return this.f11246e == 5;
        }

        public boolean w() {
            return FlexBuffers.k(this.f11246e);
        }

        public boolean x() {
            int i10 = this.f11246e;
            return i10 == 2 || i10 == 7;
        }

        public boolean y() {
            int i10 = this.f11246e;
            return i10 == 10 || i10 == 9;
        }

        /* access modifiers changed from: package-private */
        public StringBuilder z(StringBuilder sb2) {
            int i10 = this.f11246e;
            if (i10 != 36) {
                switch (i10) {
                    case 0:
                        sb2.append("null");
                        return sb2;
                    case 1:
                    case 6:
                        sb2.append(g());
                        return sb2;
                    case 2:
                    case 7:
                        sb2.append(j());
                        return sb2;
                    case 3:
                    case 8:
                        sb2.append(d());
                        return sb2;
                    case 4:
                        b f10 = f();
                        sb2.append('\"');
                        StringBuilder a10 = f10.a(sb2);
                        a10.append('\"');
                        return a10;
                    case 5:
                        sb2.append('\"');
                        sb2.append(i());
                        sb2.append('\"');
                        return sb2;
                    case 9:
                        return h().a(sb2);
                    case 10:
                        return k().a(sb2);
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                        break;
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                        throw new FlexBufferException("not_implemented:" + this.f11246e);
                    case 25:
                        return b().a(sb2);
                    case 26:
                        sb2.append(c());
                        return sb2;
                    default:
                        return sb2;
                }
            }
            sb2.append(k());
            return sb2;
        }
    }

    private static abstract class g extends e {

        /* renamed from: d  reason: collision with root package name */
        protected final int f11247d;

        g(p pVar, int i10, int i11) {
            super(pVar, i10, i11);
            this.f11247d = FlexBuffers.n(this.f11238a, i10 - i11, i11);
        }

        public int b() {
            return this.f11247d;
        }
    }

    public static class h extends j {

        /* renamed from: g  reason: collision with root package name */
        private static final h f11248g = new h(FlexBuffers.C, 1, 1, 1);

        /* renamed from: f  reason: collision with root package name */
        private final int f11249f;

        h(p pVar, int i10, int i11, int i12) {
            super(pVar, i10, i11);
            this.f11249f = i12;
        }

        public static h f() {
            return f11248g;
        }

        public f d(int i10) {
            if (i10 >= b()) {
                return f.f11241f;
            }
            return new f(this.f11238a, this.f11239b + (i10 * this.f11240c), this.f11240c, 1, this.f11249f);
        }

        public int g() {
            return this.f11249f;
        }

        public boolean h() {
            return this == f11248g;
        }
    }

    static class i {
        i() {
        }

        static int a(byte b10) {
            return b10 & 255;
        }

        static long b(int i10) {
            return ((long) i10) & 4294967295L;
        }

        static int c(short s10) {
            return s10 & z0.f92958d;
        }
    }

    public static class j extends g {

        /* renamed from: e  reason: collision with root package name */
        private static final j f11250e = new j(FlexBuffers.C, 1, 1);

        j(p pVar, int i10, int i11) {
            super(pVar, i10, i11);
        }

        public static j c() {
            return f11250e;
        }

        public StringBuilder a(StringBuilder sb2) {
            sb2.append("[ ");
            int b10 = b();
            for (int i10 = 0; i10 < b10; i10++) {
                d(i10).z(sb2);
                if (i10 != b10 - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append(" ]");
            return sb2;
        }

        public /* bridge */ /* synthetic */ int b() {
            return super.b();
        }

        public f d(int i10) {
            long b10 = (long) b();
            long j10 = (long) i10;
            if (j10 >= b10) {
                return f.f11241f;
            }
            int a10 = i.a(this.f11238a.get((int) (((long) this.f11239b) + (b10 * ((long) this.f11240c)) + j10)));
            return new f(this.f11238a, this.f11239b + (i10 * this.f11240c), this.f11240c, a10);
        }

        public boolean e() {
            return this == f11250e;
        }

        public /* bridge */ /* synthetic */ String toString() {
            return super.toString();
        }
    }

    public static f g(p pVar) {
        int a10 = pVar.a() - 1;
        byte b10 = pVar.get(a10);
        int i10 = a10 - 1;
        return new f(pVar, i10 - b10, b10, i.a(pVar.get(i10)));
    }

    @Deprecated
    public static f h(ByteBuffer byteBuffer) {
        return g(byteBuffer.hasArray() ? new a(byteBuffer.array(), byteBuffer.limit()) : new d(byteBuffer));
    }

    /* access modifiers changed from: private */
    public static int i(p pVar, int i10, int i11) {
        return (int) (((long) i10) - p(pVar, i10, i11));
    }

    static boolean j(int i10) {
        return i10 <= 3 || i10 == 26;
    }

    static boolean k(int i10) {
        return (i10 >= 11 && i10 <= 15) || i10 == 36;
    }

    static boolean l(int i10) {
        return (i10 >= 1 && i10 <= 4) || i10 == 26;
    }

    /* access modifiers changed from: private */
    public static double m(p pVar, int i10, int i11) {
        if (i11 == 4) {
            return (double) pVar.getFloat(i10);
        }
        if (i11 != 8) {
            return -1.0d;
        }
        return pVar.getDouble(i10);
    }

    /* access modifiers changed from: private */
    public static int n(p pVar, int i10, int i11) {
        return (int) o(pVar, i10, i11);
    }

    /* access modifiers changed from: private */
    public static long o(p pVar, int i10, int i11) {
        int i12;
        if (i11 == 1) {
            i12 = pVar.get(i10);
        } else if (i11 == 2) {
            i12 = pVar.getShort(i10);
        } else if (i11 == 4) {
            i12 = pVar.getInt(i10);
        } else if (i11 != 8) {
            return -1;
        } else {
            return pVar.getLong(i10);
        }
        return (long) i12;
    }

    /* access modifiers changed from: private */
    public static long p(p pVar, int i10, int i11) {
        if (i11 == 1) {
            return (long) i.a(pVar.get(i10));
        }
        if (i11 == 2) {
            return (long) i.c(pVar.getShort(i10));
        }
        if (i11 == 4) {
            return i.b(pVar.getInt(i10));
        }
        if (i11 != 8) {
            return -1;
        }
        return pVar.getLong(i10);
    }

    static int q(int i10, int i11) {
        if (i11 == 0) {
            return (i10 - 1) + 11;
        }
        if (i11 == 2) {
            return (i10 - 1) + 16;
        }
        if (i11 == 3) {
            return (i10 - 1) + 19;
        }
        if (i11 != 4) {
            return 0;
        }
        return (i10 - 1) + 22;
    }

    static int r(int i10) {
        return (i10 - 11) + 1;
    }
}
