package androidx.emoji2.text.flatbuffer;

import java.io.IOException;
import java.io.InputStream;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

public class i {

    /* renamed from: o  reason: collision with root package name */
    static final /* synthetic */ boolean f11267o = false;

    /* renamed from: a  reason: collision with root package name */
    ByteBuffer f11268a;

    /* renamed from: b  reason: collision with root package name */
    int f11269b;

    /* renamed from: c  reason: collision with root package name */
    int f11270c;

    /* renamed from: d  reason: collision with root package name */
    int[] f11271d;

    /* renamed from: e  reason: collision with root package name */
    int f11272e;

    /* renamed from: f  reason: collision with root package name */
    boolean f11273f;

    /* renamed from: g  reason: collision with root package name */
    boolean f11274g;

    /* renamed from: h  reason: collision with root package name */
    int f11275h;

    /* renamed from: i  reason: collision with root package name */
    int[] f11276i;

    /* renamed from: j  reason: collision with root package name */
    int f11277j;

    /* renamed from: k  reason: collision with root package name */
    int f11278k;

    /* renamed from: l  reason: collision with root package name */
    boolean f11279l;

    /* renamed from: m  reason: collision with root package name */
    b f11280m;

    /* renamed from: n  reason: collision with root package name */
    final Utf8 f11281n;

    static class a extends InputStream {

        /* renamed from: a  reason: collision with root package name */
        ByteBuffer f11282a;

        public a(ByteBuffer byteBuffer) {
            this.f11282a = byteBuffer;
        }

        public int read() throws IOException {
            try {
                return this.f11282a.get() & 255;
            } catch (BufferUnderflowException unused) {
                return -1;
            }
        }
    }

    public static abstract class b {
        public abstract ByteBuffer a(int i10);

        public void b(ByteBuffer byteBuffer) {
        }
    }

    public static final class c extends b {

        /* renamed from: a  reason: collision with root package name */
        public static final c f11283a = new c();

        public ByteBuffer a(int i10) {
            return ByteBuffer.allocate(i10).order(ByteOrder.LITTLE_ENDIAN);
        }
    }

    public i() {
        this(1024);
    }

    public i(int i10) {
        this(i10, c.f11283a, (ByteBuffer) null, Utf8.d());
    }

    public i(int i10, b bVar) {
        this(i10, bVar, (ByteBuffer) null, Utf8.d());
    }

    public i(int i10, b bVar, ByteBuffer byteBuffer, Utf8 utf8) {
        this.f11270c = 1;
        this.f11271d = null;
        this.f11272e = 0;
        this.f11273f = false;
        this.f11274g = false;
        this.f11276i = new int[16];
        this.f11277j = 0;
        this.f11278k = 0;
        this.f11279l = false;
        i10 = i10 <= 0 ? 1 : i10;
        this.f11280m = bVar;
        if (byteBuffer != null) {
            this.f11268a = byteBuffer;
            byteBuffer.clear();
            this.f11268a.order(ByteOrder.LITTLE_ENDIAN);
        } else {
            this.f11268a = bVar.a(i10);
        }
        this.f11281n = utf8;
        this.f11269b = this.f11268a.capacity();
    }

    public i(ByteBuffer byteBuffer) {
        this(byteBuffer, (b) new c());
    }

    public i(ByteBuffer byteBuffer, b bVar) {
        this(byteBuffer.capacity(), bVar, byteBuffer, Utf8.d());
    }

    @Deprecated
    private int C() {
        L();
        return this.f11269b;
    }

    static ByteBuffer N(ByteBuffer byteBuffer, b bVar) {
        int capacity = byteBuffer.capacity();
        if ((-1073741824 & capacity) == 0) {
            int i10 = capacity == 0 ? 1 : capacity << 1;
            byteBuffer.position(0);
            ByteBuffer a10 = bVar.a(i10);
            a10.position(a10.clear().capacity() - capacity);
            a10.put(byteBuffer);
            return a10;
        }
        throw new AssertionError("FlatBuffers: cannot grow buffer beyond 2 gigabytes.");
    }

    public static boolean P(u uVar, int i10) {
        return uVar.d(i10) != 0;
    }

    public int A(int[] iArr) {
        Q();
        h0(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            n(iArr[length]);
        }
        return E();
    }

    public ByteBuffer B() {
        L();
        return this.f11268a;
    }

    public int D() {
        int i10;
        if (this.f11271d == null || !this.f11273f) {
            throw new AssertionError("FlatBuffers: endTable called without startTable");
        }
        j(0);
        int R = R();
        int i11 = this.f11272e - 1;
        while (i11 >= 0 && this.f11271d[i11] == 0) {
            i11--;
        }
        int i12 = i11 + 1;
        while (i11 >= 0) {
            int i13 = this.f11271d[i11];
            q((short) (i13 != 0 ? R - i13 : 0));
            i11--;
        }
        q((short) (R - this.f11275h));
        q((short) ((i12 + 2) * 2));
        int i14 = 0;
        loop2:
        while (true) {
            if (i14 >= this.f11277j) {
                i10 = 0;
                break;
            }
            int capacity = this.f11268a.capacity() - this.f11276i[i14];
            int i15 = this.f11269b;
            short s10 = this.f11268a.getShort(capacity);
            if (s10 == this.f11268a.getShort(i15)) {
                int i16 = 2;
                while (i16 < s10) {
                    if (this.f11268a.getShort(capacity + i16) == this.f11268a.getShort(i15 + i16)) {
                        i16 += 2;
                    }
                }
                i10 = this.f11276i[i14];
                break loop2;
            }
            i14++;
        }
        if (i10 != 0) {
            int capacity2 = this.f11268a.capacity() - R;
            this.f11269b = capacity2;
            this.f11268a.putInt(capacity2, i10 - R);
        } else {
            int i17 = this.f11277j;
            int[] iArr = this.f11276i;
            if (i17 == iArr.length) {
                this.f11276i = Arrays.copyOf(iArr, i17 * 2);
            }
            int[] iArr2 = this.f11276i;
            int i18 = this.f11277j;
            this.f11277j = i18 + 1;
            iArr2[i18] = R();
            ByteBuffer byteBuffer = this.f11268a;
            byteBuffer.putInt(byteBuffer.capacity() - R, R() - R);
        }
        this.f11273f = false;
        return R;
    }

    public int E() {
        if (this.f11273f) {
            this.f11273f = false;
            Y(this.f11278k);
            return R();
        }
        throw new AssertionError("FlatBuffers: endVector called without startVector");
    }

    public void F(int i10) {
        I(i10, false);
    }

    public void G(int i10, String str) {
        H(i10, str, false);
    }

    /* access modifiers changed from: protected */
    public void H(int i10, String str, boolean z10) {
        T(this.f11270c, (z10 ? 4 : 0) + 8);
        if (str.length() == 4) {
            for (int i11 = 3; i11 >= 0; i11--) {
                d((byte) str.charAt(i11));
            }
            I(i10, z10);
            return;
        }
        throw new AssertionError("FlatBuffers: file identifier must be length 4");
    }

    /* access modifiers changed from: protected */
    public void I(int i10, boolean z10) {
        T(this.f11270c, (z10 ? 4 : 0) + 4);
        n(i10);
        if (z10) {
            j(this.f11268a.capacity() - this.f11269b);
        }
        this.f11268a.position(this.f11269b);
        this.f11274g = true;
    }

    public void J(int i10) {
        I(i10, true);
    }

    public void K(int i10, String str) {
        H(i10, str, true);
    }

    public void L() {
        if (!this.f11274g) {
            throw new AssertionError("FlatBuffers: you can only access the serialized buffer after it has been finished by FlatBufferBuilder.finish().");
        }
    }

    public i M(boolean z10) {
        this.f11279l = z10;
        return this;
    }

    public i O(ByteBuffer byteBuffer, b bVar) {
        this.f11280m = bVar;
        this.f11268a = byteBuffer;
        byteBuffer.clear();
        this.f11268a.order(ByteOrder.LITTLE_ENDIAN);
        this.f11270c = 1;
        this.f11269b = this.f11268a.capacity();
        this.f11272e = 0;
        this.f11273f = false;
        this.f11274g = false;
        this.f11275h = 0;
        this.f11277j = 0;
        this.f11278k = 0;
        return this;
    }

    public void Q() {
        if (this.f11273f) {
            throw new AssertionError("FlatBuffers: object serialization must not be nested.");
        }
    }

    public int R() {
        return this.f11268a.capacity() - this.f11269b;
    }

    public void S(int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            ByteBuffer byteBuffer = this.f11268a;
            int i12 = this.f11269b - 1;
            this.f11269b = i12;
            byteBuffer.put(i12, (byte) 0);
        }
    }

    public void T(int i10, int i11) {
        if (i10 > this.f11270c) {
            this.f11270c = i10;
        }
        int i12 = ((~((this.f11268a.capacity() - this.f11269b) + i11)) + 1) & (i10 - 1);
        while (this.f11269b < i12 + i10 + i11) {
            int capacity = this.f11268a.capacity();
            ByteBuffer byteBuffer = this.f11268a;
            ByteBuffer N = N(byteBuffer, this.f11280m);
            this.f11268a = N;
            if (byteBuffer != N) {
                this.f11280m.b(byteBuffer);
            }
            this.f11269b += this.f11268a.capacity() - capacity;
        }
        S(i12);
    }

    public void U(boolean z10) {
        ByteBuffer byteBuffer = this.f11268a;
        int i10 = this.f11269b - 1;
        this.f11269b = i10;
        byteBuffer.put(i10, z10 ? (byte) 1 : 0);
    }

    public void V(byte b10) {
        ByteBuffer byteBuffer = this.f11268a;
        int i10 = this.f11269b - 1;
        this.f11269b = i10;
        byteBuffer.put(i10, b10);
    }

    public void W(double d10) {
        ByteBuffer byteBuffer = this.f11268a;
        int i10 = this.f11269b - 8;
        this.f11269b = i10;
        byteBuffer.putDouble(i10, d10);
    }

    public void X(float f10) {
        ByteBuffer byteBuffer = this.f11268a;
        int i10 = this.f11269b - 4;
        this.f11269b = i10;
        byteBuffer.putFloat(i10, f10);
    }

    public void Y(int i10) {
        ByteBuffer byteBuffer = this.f11268a;
        int i11 = this.f11269b - 4;
        this.f11269b = i11;
        byteBuffer.putInt(i11, i10);
    }

    public void Z(long j10) {
        ByteBuffer byteBuffer = this.f11268a;
        int i10 = this.f11269b - 8;
        this.f11269b = i10;
        byteBuffer.putLong(i10, j10);
    }

    public void a(int i10) {
        if (i10 != R()) {
            throw new AssertionError("FlatBuffers: struct must be serialized inline.");
        }
    }

    public void a0(short s10) {
        ByteBuffer byteBuffer = this.f11268a;
        int i10 = this.f11269b - 2;
        this.f11269b = i10;
        byteBuffer.putShort(i10, s10);
    }

    public void b(int i10, boolean z10, boolean z11) {
        if (this.f11279l || z10 != z11) {
            c(z10);
            f0(i10);
        }
    }

    public void b0(int i10, int i11) {
        int capacity = this.f11268a.capacity() - i10;
        if (!(this.f11268a.getShort((capacity - this.f11268a.getInt(capacity)) + i11) != 0)) {
            throw new AssertionError("FlatBuffers: field " + i11 + " must be set");
        }
    }

    public void c(boolean z10) {
        T(1, 0);
        U(z10);
    }

    public byte[] c0() {
        return d0(this.f11269b, this.f11268a.capacity() - this.f11269b);
    }

    public void d(byte b10) {
        T(1, 0);
        V(b10);
    }

    public byte[] d0(int i10, int i11) {
        L();
        byte[] bArr = new byte[i11];
        this.f11268a.position(i10);
        this.f11268a.get(bArr);
        return bArr;
    }

    public void e(int i10, byte b10, int i11) {
        if (this.f11279l || b10 != i11) {
            d(b10);
            f0(i10);
        }
    }

    public InputStream e0() {
        L();
        ByteBuffer duplicate = this.f11268a.duplicate();
        duplicate.position(this.f11269b);
        duplicate.limit(this.f11268a.capacity());
        return new a(duplicate);
    }

    public void f(double d10) {
        T(8, 0);
        W(d10);
    }

    public void f0(int i10) {
        this.f11271d[i10] = R();
    }

    public void g(int i10, double d10, double d11) {
        if (this.f11279l || d10 != d11) {
            f(d10);
            f0(i10);
        }
    }

    public void g0(int i10) {
        Q();
        int[] iArr = this.f11271d;
        if (iArr == null || iArr.length < i10) {
            this.f11271d = new int[i10];
        }
        this.f11272e = i10;
        Arrays.fill(this.f11271d, 0, i10, 0);
        this.f11273f = true;
        this.f11275h = R();
    }

    public void h(float f10) {
        T(4, 0);
        X(f10);
    }

    public void h0(int i10, int i11, int i12) {
        Q();
        this.f11278k = i11;
        int i13 = i10 * i11;
        T(4, i13);
        T(i12, i13);
        this.f11273f = true;
    }

    public void i(int i10, float f10, double d10) {
        if (this.f11279l || ((double) f10) != d10) {
            h(f10);
            f0(i10);
        }
    }

    public void j(int i10) {
        T(4, 0);
        Y(i10);
    }

    public void k(int i10, int i11, int i12) {
        if (this.f11279l || i11 != i12) {
            j(i11);
            f0(i10);
        }
    }

    public void l(int i10, long j10, long j11) {
        if (this.f11279l || j10 != j11) {
            m(j10);
            f0(i10);
        }
    }

    public void m(long j10) {
        T(8, 0);
        Z(j10);
    }

    public void n(int i10) {
        T(4, 0);
        Y((R() - i10) + 4);
    }

    public void o(int i10, int i11, int i12) {
        if (this.f11279l || i11 != i12) {
            n(i11);
            f0(i10);
        }
    }

    public void p(int i10, short s10, int i11) {
        if (this.f11279l || s10 != i11) {
            q(s10);
            f0(i10);
        }
    }

    public void q(short s10) {
        T(2, 0);
        a0(s10);
    }

    public void r(int i10, int i11, int i12) {
        if (i11 != i12) {
            a(i11);
            f0(i10);
        }
    }

    public void s() {
        this.f11269b = this.f11268a.capacity();
        this.f11268a.clear();
        this.f11270c = 1;
        while (true) {
            int i10 = this.f11272e;
            if (i10 > 0) {
                int[] iArr = this.f11271d;
                int i11 = i10 - 1;
                this.f11272e = i11;
                iArr[i11] = 0;
            } else {
                this.f11272e = 0;
                this.f11273f = false;
                this.f11274g = false;
                this.f11275h = 0;
                this.f11277j = 0;
                this.f11278k = 0;
                return;
            }
        }
    }

    public int t(ByteBuffer byteBuffer) {
        int remaining = byteBuffer.remaining();
        h0(1, remaining, 1);
        ByteBuffer byteBuffer2 = this.f11268a;
        int i10 = this.f11269b - remaining;
        this.f11269b = i10;
        byteBuffer2.position(i10);
        this.f11268a.put(byteBuffer);
        return E();
    }

    public int u(byte[] bArr) {
        int length = bArr.length;
        h0(1, length, 1);
        ByteBuffer byteBuffer = this.f11268a;
        int i10 = this.f11269b - length;
        this.f11269b = i10;
        byteBuffer.position(i10);
        this.f11268a.put(bArr);
        return E();
    }

    public int v(byte[] bArr, int i10, int i11) {
        h0(1, i11, 1);
        ByteBuffer byteBuffer = this.f11268a;
        int i12 = this.f11269b - i11;
        this.f11269b = i12;
        byteBuffer.position(i12);
        this.f11268a.put(bArr, i10, i11);
        return E();
    }

    public <T extends u> int w(T t10, int[] iArr) {
        t10.t(iArr, this.f11268a);
        return A(iArr);
    }

    public int x(CharSequence charSequence) {
        int c10 = this.f11281n.c(charSequence);
        d((byte) 0);
        h0(1, c10, 1);
        ByteBuffer byteBuffer = this.f11268a;
        int i10 = this.f11269b - c10;
        this.f11269b = i10;
        byteBuffer.position(i10);
        this.f11281n.b(charSequence, this.f11268a);
        return E();
    }

    public int y(ByteBuffer byteBuffer) {
        int remaining = byteBuffer.remaining();
        d((byte) 0);
        h0(1, remaining, 1);
        ByteBuffer byteBuffer2 = this.f11268a;
        int i10 = this.f11269b - remaining;
        this.f11269b = i10;
        byteBuffer2.position(i10);
        this.f11268a.put(byteBuffer);
        return E();
    }

    public ByteBuffer z(int i10, int i11, int i12) {
        int i13 = i10 * i11;
        h0(i10, i11, i12);
        ByteBuffer byteBuffer = this.f11268a;
        int i14 = this.f11269b - i13;
        this.f11269b = i14;
        byteBuffer.position(i14);
        ByteBuffer order = this.f11268a.slice().order(ByteOrder.LITTLE_ENDIAN);
        order.limit(i13);
        return order;
    }
}
