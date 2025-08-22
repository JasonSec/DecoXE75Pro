package androidx.emoji2.text.flatbuffer;

import androidx.emoji2.text.flatbuffer.FlexBuffers;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import org.xbill.DNS.TTL;

public class j {

    /* renamed from: h  reason: collision with root package name */
    public static final int f11284h = 0;

    /* renamed from: i  reason: collision with root package name */
    public static final int f11285i = 1;

    /* renamed from: j  reason: collision with root package name */
    public static final int f11286j = 2;

    /* renamed from: k  reason: collision with root package name */
    public static final int f11287k = 3;

    /* renamed from: l  reason: collision with root package name */
    public static final int f11288l = 4;

    /* renamed from: m  reason: collision with root package name */
    public static final int f11289m = 7;

    /* renamed from: n  reason: collision with root package name */
    private static final int f11290n = 0;

    /* renamed from: o  reason: collision with root package name */
    private static final int f11291o = 1;

    /* renamed from: p  reason: collision with root package name */
    private static final int f11292p = 2;

    /* renamed from: q  reason: collision with root package name */
    private static final int f11293q = 3;

    /* renamed from: r  reason: collision with root package name */
    static final /* synthetic */ boolean f11294r = false;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final q f11295a;

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<b> f11296b;

    /* renamed from: c  reason: collision with root package name */
    private final HashMap<String, Integer> f11297c;

    /* renamed from: d  reason: collision with root package name */
    private final HashMap<String, Integer> f11298d;

    /* renamed from: e  reason: collision with root package name */
    private final int f11299e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f11300f;

    /* renamed from: g  reason: collision with root package name */
    private Comparator<b> f11301g;

    class a implements Comparator<b> {
        a() {
        }

        /* renamed from: a */
        public int compare(b bVar, b bVar2) {
            byte b10;
            byte b11;
            int i10 = bVar.f11308e;
            int i11 = bVar2.f11308e;
            do {
                b10 = j.this.f11295a.get(i10);
                b11 = j.this.f11295a.get(i11);
                if (b10 == 0) {
                    return b10 - b11;
                }
                i10++;
                i11++;
            } while (b10 == b11);
            return b10 - b11;
        }
    }

    private static class b {

        /* renamed from: f  reason: collision with root package name */
        static final /* synthetic */ boolean f11303f = false;

        /* renamed from: a  reason: collision with root package name */
        final int f11304a;

        /* renamed from: b  reason: collision with root package name */
        final int f11305b;

        /* renamed from: c  reason: collision with root package name */
        final double f11306c;

        /* renamed from: d  reason: collision with root package name */
        long f11307d;

        /* renamed from: e  reason: collision with root package name */
        int f11308e;

        b(int i10, int i11, int i12, double d10) {
            this.f11308e = i10;
            this.f11304a = i11;
            this.f11305b = i12;
            this.f11306c = d10;
            this.f11307d = Long.MIN_VALUE;
        }

        b(int i10, int i11, int i12, long j10) {
            this.f11308e = i10;
            this.f11304a = i11;
            this.f11305b = i12;
            this.f11307d = j10;
            this.f11306c = Double.MIN_VALUE;
        }

        static b f(int i10, int i11, int i12, int i13) {
            return new b(i10, i12, i13, (long) i11);
        }

        static b g(int i10, boolean z10) {
            return new b(i10, 26, 0, z10 ? 1 : 0);
        }

        /* access modifiers changed from: private */
        public int h(int i10, int i11) {
            return i(this.f11304a, this.f11305b, this.f11307d, i10, i11);
        }

        /* access modifiers changed from: private */
        public static int i(int i10, int i11, long j10, int i12, int i13) {
            if (FlexBuffers.j(i10)) {
                return i11;
            }
            for (int i14 = 1; i14 <= 32; i14 *= 2) {
                int E = j.E((long) ((int) (((long) ((q(i12, i14) + i12) + (i13 * i14))) - j10)));
                if ((1 << E) == ((long) i14)) {
                    return E;
                }
            }
            return 3;
        }

        static b j(int i10, float f10) {
            return new b(i10, 3, 2, (double) f10);
        }

        static b k(int i10, double d10) {
            return new b(i10, 3, 3, d10);
        }

        static b l(int i10, int i11) {
            return new b(i10, 1, 1, (long) i11);
        }

        static b m(int i10, int i11) {
            return new b(i10, 1, 2, (long) i11);
        }

        static b n(int i10, long j10) {
            return new b(i10, 1, 3, j10);
        }

        static b o(int i10, int i11) {
            return new b(i10, 1, 0, (long) i11);
        }

        private static byte p(int i10, int i11) {
            return (byte) (i10 | (i11 << 2));
        }

        /* access modifiers changed from: private */
        public static int q(int i10, int i11) {
            return ((~i10) + 1) & (i11 - 1);
        }

        /* access modifiers changed from: private */
        public byte r() {
            return s(0);
        }

        /* access modifiers changed from: private */
        public byte s(int i10) {
            return p(t(i10), this.f11304a);
        }

        private int t(int i10) {
            return FlexBuffers.j(this.f11304a) ? Math.max(this.f11305b, i10) : this.f11305b;
        }

        static b u(int i10, int i11) {
            return new b(i10, 2, 1, (long) i11);
        }

        static b v(int i10, int i11) {
            return new b(i10, 2, 2, (long) i11);
        }

        static b w(int i10, long j10) {
            return new b(i10, 2, 3, j10);
        }

        static b x(int i10, int i11) {
            return new b(i10, 2, 0, (long) i11);
        }
    }

    public j() {
        this(256);
    }

    public j(int i10) {
        this((q) new a(i10), 1);
    }

    public j(q qVar, int i10) {
        this.f11296b = new ArrayList<>();
        this.f11297c = new HashMap<>();
        this.f11298d = new HashMap<>();
        this.f11300f = false;
        this.f11301g = new a();
        this.f11295a = qVar;
        this.f11299e = i10;
    }

    public j(ByteBuffer byteBuffer) {
        this(byteBuffer, 1);
    }

    @Deprecated
    public j(ByteBuffer byteBuffer, int i10) {
        this((q) new a(byteBuffer.array()), i10);
    }

    private void A(String str, long j10) {
        this.f11296b.add(b.w(u(str), j10));
    }

    static int E(long j10) {
        if (j10 <= ((long) FlexBuffers.i.a((byte) -1))) {
            return 0;
        }
        if (j10 <= ((long) FlexBuffers.i.c(-1))) {
            return 1;
        }
        return j10 <= FlexBuffers.i.b(-1) ? 2 : 3;
    }

    private void F(b bVar, int i10) {
        int i11 = bVar.f11304a;
        if (!(i11 == 0 || i11 == 1 || i11 == 2)) {
            if (i11 == 3) {
                H(bVar.f11306c, i10);
                return;
            } else if (i11 != 26) {
                J(bVar.f11307d, i10);
                return;
            }
        }
        I(bVar.f11307d, i10);
    }

    private b G(int i10, byte[] bArr, int i11, boolean z10) {
        int E = E((long) bArr.length);
        I((long) bArr.length, b(E));
        int m10 = this.f11295a.m();
        this.f11295a.t(bArr, 0, bArr.length);
        if (z10) {
            this.f11295a.o((byte) 0);
        }
        return b.f(i10, m10, i11, E);
    }

    private void H(double d10, int i10) {
        if (i10 == 4) {
            this.f11295a.n((float) d10);
        } else if (i10 == 8) {
            this.f11295a.c(d10);
        }
    }

    private void I(long j10, int i10) {
        if (i10 == 1) {
            this.f11295a.o((byte) ((int) j10));
        } else if (i10 == 2) {
            this.f11295a.p((short) ((int) j10));
        } else if (i10 == 4) {
            this.f11295a.s((int) j10);
        } else if (i10 == 8) {
            this.f11295a.u(j10);
        }
    }

    private void J(long j10, int i10) {
        I((long) ((int) (((long) this.f11295a.m()) - j10)), i10);
    }

    private b K(int i10, String str) {
        return G(i10, str.getBytes(StandardCharsets.UTF_8), 5, true);
    }

    private int b(int i10) {
        int i11 = 1 << i10;
        int a10 = b.q(this.f11295a.m(), i11);
        while (true) {
            int i12 = a10 - 1;
            if (a10 == 0) {
                return i11;
            }
            this.f11295a.o((byte) 0);
            a10 = i12;
        }
    }

    private b c(int i10, int i11) {
        long j10 = (long) i11;
        int max = Math.max(0, E(j10));
        int i12 = i10;
        while (i12 < this.f11296b.size()) {
            i12++;
            max = Math.max(max, b.i(4, 0, (long) this.f11296b.get(i12).f11308e, this.f11295a.m(), i12));
        }
        int b10 = b(max);
        I(j10, b10);
        int m10 = this.f11295a.m();
        while (i10 < this.f11296b.size()) {
            int i13 = this.f11296b.get(i10).f11308e;
            J((long) this.f11296b.get(i10).f11308e, b10);
            i10++;
        }
        return new b(-1, FlexBuffers.q(4, 0), max, (long) m10);
    }

    private b d(int i10, int i11, int i12, boolean z10, boolean z11, b bVar) {
        int i13;
        int i14;
        b bVar2 = bVar;
        int i15 = i12;
        long j10 = (long) i15;
        int max = Math.max(0, E(j10));
        if (bVar2 != null) {
            max = Math.max(max, bVar2.h(this.f11295a.m(), 0));
            i13 = 3;
        } else {
            i13 = 1;
        }
        int i16 = 4;
        int i17 = max;
        for (int i18 = i11; i18 < this.f11296b.size(); i18++) {
            i17 = Math.max(i17, this.f11296b.get(i18).h(this.f11295a.m(), i18 + i13));
            int i19 = i11;
            if (z10 && i18 == i19) {
                i16 = this.f11296b.get(i18).f11304a;
                if (!FlexBuffers.l(i16)) {
                    throw new FlexBuffers.FlexBufferException("TypedVector does not support this element type");
                }
            }
        }
        int i20 = i11;
        int b10 = b(i17);
        if (bVar2 != null) {
            J(bVar2.f11307d, b10);
            I(1 << bVar2.f11305b, b10);
        }
        if (!z11) {
            I(j10, b10);
        }
        int m10 = this.f11295a.m();
        for (int i21 = i20; i21 < this.f11296b.size(); i21++) {
            F(this.f11296b.get(i21), b10);
        }
        if (!z10) {
            while (i20 < this.f11296b.size()) {
                this.f11295a.o(this.f11296b.get(i20).s(i17));
                i20++;
            }
        }
        if (bVar2 != null) {
            i14 = 9;
        } else if (z10) {
            if (!z11) {
                i15 = 0;
            }
            i14 = FlexBuffers.q(i16, i15);
        } else {
            i14 = 10;
        }
        return new b(i10, i14, i17, (long) m10);
    }

    private int u(String str) {
        if (str == null) {
            return -1;
        }
        int m10 = this.f11295a.m();
        if ((this.f11299e & 1) != 0) {
            Integer num = this.f11297c.get(str);
            if (num != null) {
                return num.intValue();
            }
            byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
            this.f11295a.t(bytes, 0, bytes.length);
        } else {
            byte[] bytes2 = str.getBytes(StandardCharsets.UTF_8);
            this.f11295a.t(bytes2, 0, bytes2.length);
        }
        this.f11295a.o((byte) 0);
        this.f11297c.put(str, Integer.valueOf(m10));
        return m10;
    }

    private void z(String str, long j10) {
        int u10 = u(str);
        int E = E(j10);
        this.f11296b.add(E == 0 ? b.x(u10, (int) j10) : E == 1 ? b.u(u10, (int) j10) : E == 2 ? b.v(u10, (int) j10) : b.w(u10, j10));
    }

    public void B(BigInteger bigInteger) {
        A((String) null, bigInteger.longValue());
    }

    public int C() {
        return this.f11296b.size();
    }

    public int D() {
        return this.f11296b.size();
    }

    public int e(String str, int i10) {
        int u10 = u(str);
        ArrayList<b> arrayList = this.f11296b;
        Collections.sort(arrayList.subList(i10, arrayList.size()), this.f11301g);
        int i11 = i10;
        b d10 = d(u10, i11, this.f11296b.size() - i10, false, false, c(i10, this.f11296b.size() - i10));
        while (this.f11296b.size() > i10) {
            ArrayList<b> arrayList2 = this.f11296b;
            arrayList2.remove(arrayList2.size() - 1);
        }
        this.f11296b.add(d10);
        return (int) d10.f11307d;
    }

    public int f(String str, int i10, boolean z10, boolean z11) {
        b d10 = d(u(str), i10, this.f11296b.size() - i10, z10, z11, (b) null);
        while (this.f11296b.size() > i10) {
            ArrayList<b> arrayList = this.f11296b;
            arrayList.remove(arrayList.size() - 1);
        }
        this.f11296b.add(d10);
        return (int) d10.f11307d;
    }

    public ByteBuffer g() {
        int b10 = b(this.f11296b.get(0).h(this.f11295a.m(), 0));
        F(this.f11296b.get(0), b10);
        this.f11295a.o(this.f11296b.get(0).r());
        this.f11295a.o((byte) b10);
        this.f11300f = true;
        return ByteBuffer.wrap(this.f11295a.f(), 0, this.f11295a.m());
    }

    public q h() {
        return this.f11295a;
    }

    public int i(String str, byte[] bArr) {
        b G = G(u(str), bArr, 25, false);
        this.f11296b.add(G);
        return (int) G.f11307d;
    }

    public int j(byte[] bArr) {
        return i((String) null, bArr);
    }

    public void k(String str, boolean z10) {
        this.f11296b.add(b.g(u(str), z10));
    }

    public void l(boolean z10) {
        k((String) null, z10);
    }

    public void m(double d10) {
        o((String) null, d10);
    }

    public void n(float f10) {
        p((String) null, f10);
    }

    public void o(String str, double d10) {
        this.f11296b.add(b.k(u(str), d10));
    }

    public void p(String str, float f10) {
        this.f11296b.add(b.j(u(str), f10));
    }

    public void q(int i10) {
        s((String) null, i10);
    }

    public void r(long j10) {
        t((String) null, j10);
    }

    public void s(String str, int i10) {
        t(str, (long) i10);
    }

    public void t(String str, long j10) {
        ArrayList<b> arrayList;
        b n10;
        int u10 = u(str);
        if (-128 <= j10 && j10 <= 127) {
            arrayList = this.f11296b;
            n10 = b.o(u10, (int) j10);
        } else if (-32768 <= j10 && j10 <= 32767) {
            arrayList = this.f11296b;
            n10 = b.l(u10, (int) j10);
        } else if (-2147483648L > j10 || j10 > TTL.MAX_VALUE) {
            arrayList = this.f11296b;
            n10 = b.n(u10, j10);
        } else {
            arrayList = this.f11296b;
            n10 = b.m(u10, (int) j10);
        }
        arrayList.add(n10);
    }

    public int v(String str) {
        return w((String) null, str);
    }

    public int w(String str, String str2) {
        int u10 = u(str);
        if ((this.f11299e & 2) != 0) {
            Integer num = this.f11298d.get(str2);
            if (num == null) {
                b K = K(u10, str2);
                this.f11298d.put(str2, Integer.valueOf((int) K.f11307d));
                this.f11296b.add(K);
                return (int) K.f11307d;
            }
            this.f11296b.add(b.f(u10, num.intValue(), 5, E((long) str2.length())));
            return num.intValue();
        }
        b K2 = K(u10, str2);
        this.f11296b.add(K2);
        return (int) K2.f11307d;
    }

    public void x(int i10) {
        z((String) null, (long) i10);
    }

    public void y(long j10) {
        z((String) null, j10);
    }
}
