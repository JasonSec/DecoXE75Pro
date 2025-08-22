package org.bouncycastle.crypto.digests;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.engines.l1;
import org.bouncycastle.crypto.params.j2;
import org.bouncycastle.util.j;
import org.bouncycastle.util.m;

public class n0 implements m {

    /* renamed from: j  reason: collision with root package name */
    public static final int f34407j = 256;

    /* renamed from: k  reason: collision with root package name */
    public static final int f34408k = 512;

    /* renamed from: l  reason: collision with root package name */
    public static final int f34409l = 1024;

    /* renamed from: m  reason: collision with root package name */
    private static final int f34410m = 0;

    /* renamed from: n  reason: collision with root package name */
    private static final int f34411n = 4;

    /* renamed from: o  reason: collision with root package name */
    private static final int f34412o = 48;

    /* renamed from: p  reason: collision with root package name */
    private static final int f34413p = 63;

    /* renamed from: q  reason: collision with root package name */
    private static final Hashtable f34414q = new Hashtable();

    /* renamed from: a  reason: collision with root package name */
    final l1 f34415a;

    /* renamed from: b  reason: collision with root package name */
    private final int f34416b;

    /* renamed from: c  reason: collision with root package name */
    long[] f34417c;

    /* renamed from: d  reason: collision with root package name */
    private long[] f34418d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f34419e;

    /* renamed from: f  reason: collision with root package name */
    private b[] f34420f;

    /* renamed from: g  reason: collision with root package name */
    private b[] f34421g;

    /* renamed from: h  reason: collision with root package name */
    private final c f34422h;

    /* renamed from: i  reason: collision with root package name */
    private final byte[] f34423i;

    private static class a {

        /* renamed from: a  reason: collision with root package name */
        private byte[] f34424a;

        public a(long j10) {
            byte[] bArr = new byte[32];
            this.f34424a = bArr;
            bArr[0] = jcifs.internal.smb1.trans.a.f91201k2;
            bArr[1] = 72;
            bArr[2] = 65;
            bArr[3] = 51;
            bArr[4] = 1;
            bArr[5] = 0;
            l1.n(j10, bArr, 8);
        }

        public byte[] a() {
            return this.f34424a;
        }
    }

    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private int f34425a;

        /* renamed from: b  reason: collision with root package name */
        private byte[] f34426b;

        public b(int i10, byte[] bArr) {
            this.f34425a = i10;
            this.f34426b = bArr;
        }

        public int a() {
            return this.f34425a;
        }

        public byte[] b() {
            return this.f34426b;
        }
    }

    private class c {

        /* renamed from: a  reason: collision with root package name */
        private final d f34427a = new d();

        /* renamed from: b  reason: collision with root package name */
        private byte[] f34428b;

        /* renamed from: c  reason: collision with root package name */
        private int f34429c;

        /* renamed from: d  reason: collision with root package name */
        private long[] f34430d;

        public c(int i10) {
            byte[] bArr = new byte[i10];
            this.f34428b = bArr;
            this.f34430d = new long[(bArr.length / 8)];
        }

        private void b(long[] jArr) {
            long[] jArr2;
            n0 n0Var = n0.this;
            n0Var.f34415a.i(true, n0Var.f34417c, this.f34427a.c());
            int i10 = 0;
            while (true) {
                jArr2 = this.f34430d;
                if (i10 >= jArr2.length) {
                    break;
                }
                jArr2[i10] = l1.h(this.f34428b, i10 * 8);
                i10++;
            }
            n0.this.f34415a.j(jArr2, jArr);
            for (int i11 = 0; i11 < jArr.length; i11++) {
                jArr[i11] = jArr[i11] ^ this.f34430d[i11];
            }
        }

        public void a(long[] jArr) {
            int i10 = this.f34429c;
            while (true) {
                byte[] bArr = this.f34428b;
                if (i10 < bArr.length) {
                    bArr[i10] = 0;
                    i10++;
                } else {
                    this.f34427a.h(true);
                    b(jArr);
                    return;
                }
            }
        }

        public void c(int i10) {
            this.f34427a.f();
            this.f34427a.j(i10);
            this.f34429c = 0;
        }

        public void d(c cVar) {
            this.f34428b = org.bouncycastle.util.a.q(cVar.f34428b, this.f34428b);
            this.f34429c = cVar.f34429c;
            this.f34430d = org.bouncycastle.util.a.u(cVar.f34430d, this.f34430d);
            this.f34427a.g(cVar.f34427a);
        }

        public void e(byte[] bArr, int i10, int i11, long[] jArr) {
            int i12 = 0;
            while (i11 > i12) {
                if (this.f34429c == this.f34428b.length) {
                    b(jArr);
                    this.f34427a.i(false);
                    this.f34429c = 0;
                }
                int min = Math.min(i11 - i12, this.f34428b.length - this.f34429c);
                System.arraycopy(bArr, i10 + i12, this.f34428b, this.f34429c, min);
                i12 += min;
                this.f34429c += min;
                this.f34427a.a(min);
            }
        }
    }

    private static class d {

        /* renamed from: c  reason: collision with root package name */
        private static final long f34432c = 9223372034707292160L;

        /* renamed from: d  reason: collision with root package name */
        private static final long f34433d = Long.MIN_VALUE;

        /* renamed from: e  reason: collision with root package name */
        private static final long f34434e = 4611686018427387904L;

        /* renamed from: a  reason: collision with root package name */
        private long[] f34435a = new long[2];

        /* renamed from: b  reason: collision with root package name */
        private boolean f34436b;

        public d() {
            f();
        }

        public void a(int i10) {
            if (this.f34436b) {
                long[] jArr = this.f34435a;
                long[] jArr2 = {jArr[0] & 4294967295L, (jArr[0] >>> 32) & 4294967295L, jArr[1] & 4294967295L};
                long j10 = (long) i10;
                for (int i11 = 0; i11 < 3; i11++) {
                    long j11 = j10 + jArr2[i11];
                    jArr2[i11] = j11;
                    j10 = j11 >>> 32;
                }
                long[] jArr3 = this.f34435a;
                jArr3[0] = ((jArr2[1] & 4294967295L) << 32) | (jArr2[0] & 4294967295L);
                jArr3[1] = (jArr2[2] & 4294967295L) | (jArr3[1] & -4294967296L);
                return;
            }
            long[] jArr4 = this.f34435a;
            long j12 = jArr4[0] + ((long) i10);
            jArr4[0] = j12;
            if (j12 > f34432c) {
                this.f34436b = true;
            }
        }

        public int b() {
            return (int) ((this.f34435a[1] >>> 56) & 63);
        }

        public long[] c() {
            return this.f34435a;
        }

        public boolean d() {
            return (this.f34435a[1] & Long.MIN_VALUE) != 0;
        }

        public boolean e() {
            return (this.f34435a[1] & f34434e) != 0;
        }

        public void f() {
            long[] jArr = this.f34435a;
            jArr[0] = 0;
            jArr[1] = 0;
            this.f34436b = false;
            i(true);
        }

        public void g(d dVar) {
            this.f34435a = org.bouncycastle.util.a.u(dVar.f34435a, this.f34435a);
            this.f34436b = dVar.f34436b;
        }

        public void h(boolean z10) {
            if (z10) {
                long[] jArr = this.f34435a;
                jArr[1] = jArr[1] | Long.MIN_VALUE;
                return;
            }
            long[] jArr2 = this.f34435a;
            jArr2[1] = jArr2[1] & Long.MAX_VALUE;
        }

        public void i(boolean z10) {
            if (z10) {
                long[] jArr = this.f34435a;
                jArr[1] = jArr[1] | f34434e;
                return;
            }
            long[] jArr2 = this.f34435a;
            jArr2[1] = jArr2[1] & -4611686018427387905L;
        }

        public void j(int i10) {
            long[] jArr = this.f34435a;
            jArr[1] = (jArr[1] & -274877906944L) | ((((long) i10) & 63) << 56);
        }

        public String toString() {
            return b() + " first: " + e() + ", final: " + d();
        }
    }

    static {
        l(256, 128, new long[]{-2228972824489528736L, -8629553674646093540L, 1155188648486244218L, -3677226592081559102L});
        l(256, 160, new long[]{1450197650740764312L, 3081844928540042640L, -3136097061834271170L, 3301952811952417661L});
        l(256, p1.f96724s4, new long[]{-4176654842910610933L, -8688192972455077604L, -7364642305011795836L, 4056579644589979102L});
        l(256, 256, new long[]{-243853671043386295L, 3443677322885453875L, -5531612722399640561L, 7662005193972177513L});
        l(512, 128, new long[]{-6288014694233956526L, 2204638249859346602L, 3502419045458743507L, -4829063503441264548L, 983504137758028059L, 1880512238245786339L, -6715892782214108542L, 7602827311880509485L});
        l(512, 160, new long[]{2934123928682216849L, -4399710721982728305L, 1684584802963255058L, 5744138295201861711L, 2444857010922934358L, -2807833639722848072L, -5121587834665610502L, 118355523173251694L});
        l(512, p1.f96724s4, new long[]{-3688341020067007964L, -3772225436291745297L, -8300862168937575580L, 4146387520469897396L, 1106145742801415120L, 7455425944880474941L, -7351063101234211863L, -7048981346965512457L});
        l(512, 384, new long[]{-6631894876634615969L, -5692838220127733084L, -7099962856338682626L, -2911352911530754598L, 2000907093792408677L, 9140007292425499655L, 6093301768906360022L, 2769176472213098488L});
        l(512, 512, new long[]{5261240102383538638L, 978932832955457283L, -8083517948103779378L, -7339365279355032399L, 6752626034097301424L, -1531723821829733388L, -7417126464950782685L, -5901786942805128141L});
    }

    public n0(int i10, int i11) {
        this.f34423i = new byte[1];
        if (i11 % 8 == 0) {
            this.f34416b = i11 / 8;
            l1 l1Var = new l1(i10);
            this.f34415a = l1Var;
            this.f34422h = new c(l1Var.getBlockSize());
            return;
        }
        throw new IllegalArgumentException("Output size must be a multiple of 8 bits. :" + i11);
    }

    public n0(n0 n0Var) {
        this(n0Var.g() * 8, n0Var.h() * 8);
        c(n0Var);
    }

    private void a() {
        if (this.f34422h == null) {
            throw new IllegalArgumentException("Skein engine is not initialised.");
        }
    }

    private static b[] b(b[] bVarArr, b[] bVarArr2) {
        if (bVarArr == null) {
            return null;
        }
        if (bVarArr2 == null || bVarArr2.length != bVarArr.length) {
            bVarArr2 = new b[bVarArr.length];
        }
        System.arraycopy(bVarArr, 0, bVarArr2, 0, bVarArr2.length);
        return bVarArr2;
    }

    private void c(n0 n0Var) {
        this.f34422h.d(n0Var.f34422h);
        this.f34417c = org.bouncycastle.util.a.u(n0Var.f34417c, this.f34417c);
        this.f34418d = org.bouncycastle.util.a.u(n0Var.f34418d, this.f34418d);
        this.f34419e = org.bouncycastle.util.a.q(n0Var.f34419e, this.f34419e);
        this.f34420f = b(n0Var.f34420f, this.f34420f);
        this.f34421g = b(n0Var.f34421g, this.f34421g);
    }

    private void e() {
        long[] jArr = (long[]) f34414q.get(u(g(), h()));
        int i10 = 0;
        if (this.f34419e != null || jArr == null) {
            this.f34417c = new long[(g() / 8)];
            byte[] bArr = this.f34419e;
            if (bArr != null) {
                p(0, bArr);
            }
            p(4, new a((long) (this.f34416b * 8)).a());
        } else {
            this.f34417c = org.bouncycastle.util.a.t(jArr);
        }
        if (this.f34420f != null) {
            while (true) {
                b[] bVarArr = this.f34420f;
                if (i10 >= bVarArr.length) {
                    break;
                }
                b bVar = bVarArr[i10];
                p(bVar.a(), bVar.b());
                i10++;
            }
        }
        this.f34418d = org.bouncycastle.util.a.t(this.f34417c);
    }

    private void k(Hashtable hashtable) {
        Enumeration keys = hashtable.keys();
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        while (keys.hasMoreElements()) {
            Integer num = (Integer) keys.nextElement();
            byte[] bArr = (byte[]) hashtable.get(num);
            if (num.intValue() == 0) {
                this.f34419e = bArr;
            } else if (num.intValue() < 48) {
                vector.addElement(new b(num.intValue(), bArr));
            } else {
                vector2.addElement(new b(num.intValue(), bArr));
            }
        }
        b[] bVarArr = new b[vector.size()];
        this.f34420f = bVarArr;
        vector.copyInto(bVarArr);
        o(this.f34420f);
        b[] bVarArr2 = new b[vector2.size()];
        this.f34421g = bVarArr2;
        vector2.copyInto(bVarArr2);
        o(this.f34421g);
    }

    private static void l(int i10, int i11, long[] jArr) {
        f34414q.put(u(i10 / 8, i11 / 8), jArr);
    }

    private void m(long j10, byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[8];
        l1.n(j10, bArr2, 0);
        long[] jArr = new long[this.f34417c.length];
        r(63);
        this.f34422h.e(bArr2, 0, 8, jArr);
        this.f34422h.a(jArr);
        int i12 = ((i11 + 8) - 1) / 8;
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = i13 * 8;
            int min = Math.min(8, i11 - i14);
            if (min == 8) {
                l1.n(jArr[i13], bArr, i14 + i10);
            } else {
                l1.n(jArr[i13], bArr2, 0);
                System.arraycopy(bArr2, 0, bArr, i14 + i10, min);
            }
        }
    }

    private static void o(b[] bVarArr) {
        if (bVarArr != null) {
            for (int i10 = 1; i10 < bVarArr.length; i10++) {
                b bVar = bVarArr[i10];
                int i11 = i10;
                while (i11 > 0) {
                    int i12 = i11 - 1;
                    if (bVar.a() >= bVarArr[i12].a()) {
                        break;
                    }
                    bVarArr[i11] = bVarArr[i12];
                    i11 = i12;
                }
                bVarArr[i11] = bVar;
            }
        }
    }

    private void p(int i10, byte[] bArr) {
        r(i10);
        this.f34422h.e(bArr, 0, bArr.length, this.f34417c);
        q();
    }

    private void q() {
        this.f34422h.a(this.f34417c);
    }

    private void r(int i10) {
        this.f34422h.c(i10);
    }

    private static Integer u(int i10, int i11) {
        return j.g(i10 | (i11 << 16));
    }

    public m copy() {
        return new n0(this);
    }

    public int f(byte[] bArr, int i10) {
        a();
        if (bArr.length >= this.f34416b + i10) {
            q();
            if (this.f34421g != null) {
                int i11 = 0;
                while (true) {
                    b[] bVarArr = this.f34421g;
                    if (i11 >= bVarArr.length) {
                        break;
                    }
                    b bVar = bVarArr[i11];
                    p(bVar.a(), bVar.b());
                    i11++;
                }
            }
            int g10 = g();
            int i12 = ((this.f34416b + g10) - 1) / g10;
            for (int i13 = 0; i13 < i12; i13++) {
                int i14 = i13 * g10;
                m((long) i13, bArr, i10 + i14, Math.min(g10, this.f34416b - i14));
            }
            n();
            return this.f34416b;
        }
        throw new OutputLengthException("Output buffer is too short to hold output");
    }

    public int g() {
        return this.f34415a.getBlockSize();
    }

    public int h() {
        return this.f34416b;
    }

    public void i(m mVar) {
        n0 n0Var = (n0) mVar;
        if (g() == n0Var.g() && this.f34416b == n0Var.f34416b) {
            c(n0Var);
            return;
        }
        throw new IllegalArgumentException("Incompatible parameters in provided SkeinEngine.");
    }

    public void j(j2 j2Var) {
        this.f34417c = null;
        this.f34419e = null;
        this.f34420f = null;
        this.f34421g = null;
        if (j2Var != null) {
            if (j2Var.b().length >= 16) {
                k(j2Var.e());
            } else {
                throw new IllegalArgumentException("Skein key must be at least 128 bits.");
            }
        }
        e();
        r(48);
    }

    public void n() {
        long[] jArr = this.f34418d;
        long[] jArr2 = this.f34417c;
        System.arraycopy(jArr, 0, jArr2, 0, jArr2.length);
        r(48);
    }

    public void s(byte b10) {
        byte[] bArr = this.f34423i;
        bArr[0] = b10;
        t(bArr, 0, 1);
    }

    public void t(byte[] bArr, int i10, int i11) {
        a();
        this.f34422h.e(bArr, i10, i11, this.f34417c);
    }
}
