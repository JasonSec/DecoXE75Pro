package com.google.android.icing.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

final class y3 {

    /* renamed from: a  reason: collision with root package name */
    private static final Logger f16026a = Logger.getLogger(y3.class.getName());

    /* renamed from: b  reason: collision with root package name */
    private static final Unsafe f16027b = R();

    /* renamed from: c  reason: collision with root package name */
    private static final Class<?> f16028c = e.b();

    /* renamed from: d  reason: collision with root package name */
    private static final boolean f16029d = q(Long.TYPE);

    /* renamed from: e  reason: collision with root package name */
    private static final boolean f16030e = q(Integer.TYPE);

    /* renamed from: f  reason: collision with root package name */
    private static final e f16031f = N();

    /* renamed from: g  reason: collision with root package name */
    private static final boolean f16032g = t0();

    /* renamed from: h  reason: collision with root package name */
    private static final boolean f16033h = s0();

    /* renamed from: i  reason: collision with root package name */
    static final long f16034i;

    /* renamed from: j  reason: collision with root package name */
    private static final long f16035j;

    /* renamed from: k  reason: collision with root package name */
    private static final long f16036k;

    /* renamed from: l  reason: collision with root package name */
    private static final long f16037l;

    /* renamed from: m  reason: collision with root package name */
    private static final long f16038m;

    /* renamed from: n  reason: collision with root package name */
    private static final long f16039n;

    /* renamed from: o  reason: collision with root package name */
    private static final long f16040o;

    /* renamed from: p  reason: collision with root package name */
    private static final long f16041p;

    /* renamed from: q  reason: collision with root package name */
    private static final long f16042q;

    /* renamed from: r  reason: collision with root package name */
    private static final long f16043r;

    /* renamed from: s  reason: collision with root package name */
    private static final long f16044s;

    /* renamed from: t  reason: collision with root package name */
    private static final long f16045t;

    /* renamed from: u  reason: collision with root package name */
    private static final long f16046u;

    /* renamed from: v  reason: collision with root package name */
    private static final long f16047v = s(m());

    /* renamed from: w  reason: collision with root package name */
    private static final int f16048w = 8;

    /* renamed from: x  reason: collision with root package name */
    private static final int f16049x = 7;

    /* renamed from: y  reason: collision with root package name */
    private static final int f16050y;

    /* renamed from: z  reason: collision with root package name */
    static final boolean f16051z = (ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN);

    static class a implements PrivilegedExceptionAction<Unsafe> {
        a() {
        }

        /* renamed from: a */
        public Unsafe run() throws Exception {
            Class<Unsafe> cls = Unsafe.class;
            for (Field field : cls.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get((Object) null);
                if (cls.isInstance(obj)) {
                    return cls.cast(obj);
                }
            }
            return null;
        }
    }

    private static final class b extends e {

        /* renamed from: b  reason: collision with root package name */
        private static final long f16052b = -1;

        b(Unsafe unsafe) {
            super(unsafe);
        }

        private static int A(long j10) {
            return (int) (j10 & -1);
        }

        public void c(long j10, byte[] bArr, long j11, long j12) {
            throw new UnsupportedOperationException();
        }

        public void d(byte[] bArr, long j10, long j11, long j12) {
            throw new UnsupportedOperationException();
        }

        public boolean e(Object obj, long j10) {
            return y3.f16051z ? y3.w(obj, j10) : y3.x(obj, j10);
        }

        public byte f(long j10) {
            throw new UnsupportedOperationException();
        }

        public byte g(Object obj, long j10) {
            return y3.f16051z ? y3.B(obj, j10) : y3.C(obj, j10);
        }

        public double h(Object obj, long j10) {
            return Double.longBitsToDouble(m(obj, j10));
        }

        public float i(Object obj, long j10) {
            return Float.intBitsToFloat(k(obj, j10));
        }

        public int j(long j10) {
            throw new UnsupportedOperationException();
        }

        public long l(long j10) {
            throw new UnsupportedOperationException();
        }

        public Object o(Field field) {
            try {
                return field.get((Object) null);
            } catch (IllegalAccessException unused) {
                return null;
            }
        }

        public void q(Object obj, long j10, boolean z10) {
            if (y3.f16051z) {
                y3.Z(obj, j10, z10);
            } else {
                y3.a0(obj, j10, z10);
            }
        }

        public void r(long j10, byte b10) {
            throw new UnsupportedOperationException();
        }

        public void s(Object obj, long j10, byte b10) {
            if (y3.f16051z) {
                y3.e0(obj, j10, b10);
            } else {
                y3.f0(obj, j10, b10);
            }
        }

        public void t(Object obj, long j10, double d10) {
            y(obj, j10, Double.doubleToLongBits(d10));
        }

        public void u(Object obj, long j10, float f10) {
            w(obj, j10, Float.floatToIntBits(f10));
        }

        public void v(long j10, int i10) {
            throw new UnsupportedOperationException();
        }

        public void x(long j10, long j11) {
            throw new UnsupportedOperationException();
        }
    }

    private static final class c extends e {
        c(Unsafe unsafe) {
            super(unsafe);
        }

        public void c(long j10, byte[] bArr, long j11, long j12) {
            throw new UnsupportedOperationException();
        }

        public void d(byte[] bArr, long j10, long j11, long j12) {
            throw new UnsupportedOperationException();
        }

        public boolean e(Object obj, long j10) {
            return y3.f16051z ? y3.w(obj, j10) : y3.x(obj, j10);
        }

        public byte f(long j10) {
            throw new UnsupportedOperationException();
        }

        public byte g(Object obj, long j10) {
            return y3.f16051z ? y3.B(obj, j10) : y3.C(obj, j10);
        }

        public double h(Object obj, long j10) {
            return Double.longBitsToDouble(m(obj, j10));
        }

        public float i(Object obj, long j10) {
            return Float.intBitsToFloat(k(obj, j10));
        }

        public int j(long j10) {
            throw new UnsupportedOperationException();
        }

        public long l(long j10) {
            throw new UnsupportedOperationException();
        }

        public Object o(Field field) {
            try {
                return field.get((Object) null);
            } catch (IllegalAccessException unused) {
                return null;
            }
        }

        public void q(Object obj, long j10, boolean z10) {
            if (y3.f16051z) {
                y3.Z(obj, j10, z10);
            } else {
                y3.a0(obj, j10, z10);
            }
        }

        public void r(long j10, byte b10) {
            throw new UnsupportedOperationException();
        }

        public void s(Object obj, long j10, byte b10) {
            if (y3.f16051z) {
                y3.e0(obj, j10, b10);
            } else {
                y3.f0(obj, j10, b10);
            }
        }

        public void t(Object obj, long j10, double d10) {
            y(obj, j10, Double.doubleToLongBits(d10));
        }

        public void u(Object obj, long j10, float f10) {
            w(obj, j10, Float.floatToIntBits(f10));
        }

        public void v(long j10, int i10) {
            throw new UnsupportedOperationException();
        }

        public void x(long j10, long j11) {
            throw new UnsupportedOperationException();
        }
    }

    private static final class d extends e {
        d(Unsafe unsafe) {
            super(unsafe);
        }

        public void c(long j10, byte[] bArr, long j11, long j12) {
            this.f16053a.copyMemory((Object) null, j10, bArr, y3.f16034i + j11, j12);
        }

        public void d(byte[] bArr, long j10, long j11, long j12) {
            this.f16053a.copyMemory(bArr, y3.f16034i + j10, (Object) null, j11, j12);
        }

        public boolean e(Object obj, long j10) {
            return this.f16053a.getBoolean(obj, j10);
        }

        public byte f(long j10) {
            return this.f16053a.getByte(j10);
        }

        public byte g(Object obj, long j10) {
            return this.f16053a.getByte(obj, j10);
        }

        public double h(Object obj, long j10) {
            return this.f16053a.getDouble(obj, j10);
        }

        public float i(Object obj, long j10) {
            return this.f16053a.getFloat(obj, j10);
        }

        public int j(long j10) {
            return this.f16053a.getInt(j10);
        }

        public long l(long j10) {
            return this.f16053a.getLong(j10);
        }

        public Object o(Field field) {
            return n(this.f16053a.staticFieldBase(field), this.f16053a.staticFieldOffset(field));
        }

        public void q(Object obj, long j10, boolean z10) {
            this.f16053a.putBoolean(obj, j10, z10);
        }

        public void r(long j10, byte b10) {
            this.f16053a.putByte(j10, b10);
        }

        public void s(Object obj, long j10, byte b10) {
            this.f16053a.putByte(obj, j10, b10);
        }

        public void t(Object obj, long j10, double d10) {
            this.f16053a.putDouble(obj, j10, d10);
        }

        public void u(Object obj, long j10, float f10) {
            this.f16053a.putFloat(obj, j10, f10);
        }

        public void v(long j10, int i10) {
            this.f16053a.putInt(j10, i10);
        }

        public void x(long j10, long j11) {
            this.f16053a.putLong(j10, j11);
        }
    }

    private static abstract class e {

        /* renamed from: a  reason: collision with root package name */
        Unsafe f16053a;

        e(Unsafe unsafe) {
            this.f16053a = unsafe;
        }

        public final int a(Class<?> cls) {
            return this.f16053a.arrayBaseOffset(cls);
        }

        public final int b(Class<?> cls) {
            return this.f16053a.arrayIndexScale(cls);
        }

        public abstract void c(long j10, byte[] bArr, long j11, long j12);

        public abstract void d(byte[] bArr, long j10, long j11, long j12);

        public abstract boolean e(Object obj, long j10);

        public abstract byte f(long j10);

        public abstract byte g(Object obj, long j10);

        public abstract double h(Object obj, long j10);

        public abstract float i(Object obj, long j10);

        public abstract int j(long j10);

        public final int k(Object obj, long j10) {
            return this.f16053a.getInt(obj, j10);
        }

        public abstract long l(long j10);

        public final long m(Object obj, long j10) {
            return this.f16053a.getLong(obj, j10);
        }

        public final Object n(Object obj, long j10) {
            return this.f16053a.getObject(obj, j10);
        }

        public abstract Object o(Field field);

        public final long p(Field field) {
            return this.f16053a.objectFieldOffset(field);
        }

        public abstract void q(Object obj, long j10, boolean z10);

        public abstract void r(long j10, byte b10);

        public abstract void s(Object obj, long j10, byte b10);

        public abstract void t(Object obj, long j10, double d10);

        public abstract void u(Object obj, long j10, float f10);

        public abstract void v(long j10, int i10);

        public final void w(Object obj, long j10, int i10) {
            this.f16053a.putInt(obj, j10, i10);
        }

        public abstract void x(long j10, long j11);

        public final void y(Object obj, long j10, long j11) {
            this.f16053a.putLong(obj, j10, j11);
        }

        public final void z(Object obj, long j10, Object obj2) {
            this.f16053a.putObject(obj, j10, obj2);
        }
    }

    static {
        long k10 = (long) k(byte[].class);
        f16034i = k10;
        Class<boolean[]> cls = boolean[].class;
        f16035j = (long) k(cls);
        f16036k = (long) l(cls);
        Class<int[]> cls2 = int[].class;
        f16037l = (long) k(cls2);
        f16038m = (long) l(cls2);
        Class<long[]> cls3 = long[].class;
        f16039n = (long) k(cls3);
        f16040o = (long) l(cls3);
        Class<float[]> cls4 = float[].class;
        f16041p = (long) k(cls4);
        f16042q = (long) l(cls4);
        Class<double[]> cls5 = double[].class;
        f16043r = (long) k(cls5);
        f16044s = (long) l(cls5);
        Class<Object[]> cls6 = Object[].class;
        f16045t = (long) k(cls6);
        f16046u = (long) l(cls6);
        f16050y = (int) (k10 & 7);
    }

    private y3() {
    }

    static byte A(byte[] bArr, long j10) {
        return f16031f.g(bArr, f16034i + j10);
    }

    /* access modifiers changed from: private */
    public static byte B(Object obj, long j10) {
        return (byte) ((I(obj, -4 & j10) >>> ((int) (((~j10) & 3) << 3))) & 255);
    }

    /* access modifiers changed from: private */
    public static byte C(Object obj, long j10) {
        return (byte) ((I(obj, -4 & j10) >>> ((int) ((j10 & 3) << 3))) & 255);
    }

    static double D(Object obj, long j10) {
        return f16031f.h(obj, j10);
    }

    static double E(double[] dArr, long j10) {
        return f16031f.h(dArr, f16043r + (j10 * f16044s));
    }

    static float F(Object obj, long j10) {
        return f16031f.i(obj, j10);
    }

    static float G(float[] fArr, long j10) {
        return f16031f.i(fArr, f16041p + (j10 * f16042q));
    }

    static int H(long j10) {
        return f16031f.j(j10);
    }

    static int I(Object obj, long j10) {
        return f16031f.k(obj, j10);
    }

    static int J(int[] iArr, long j10) {
        return f16031f.k(iArr, f16037l + (j10 * f16038m));
    }

    static long K(long j10) {
        return f16031f.l(j10);
    }

    static long L(Object obj, long j10) {
        return f16031f.m(obj, j10);
    }

    static long M(long[] jArr, long j10) {
        return f16031f.m(jArr, f16039n + (j10 * f16040o));
    }

    private static e N() {
        Unsafe unsafe = f16027b;
        if (unsafe == null) {
            return null;
        }
        if (!e.c()) {
            return new d(unsafe);
        }
        if (f16029d) {
            return new c(unsafe);
        }
        if (f16030e) {
            return new b(unsafe);
        }
        return null;
    }

    static Object O(Object obj, long j10) {
        return f16031f.n(obj, j10);
    }

    static Object P(Object[] objArr, long j10) {
        return f16031f.n(objArr, f16045t + (j10 * f16046u));
    }

    static Object Q(Field field) {
        return f16031f.o(field);
    }

    static Unsafe R() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    static boolean S() {
        return f16033h;
    }

    static boolean T() {
        return f16032g;
    }

    static boolean U() {
        return f16029d;
    }

    static int V(byte[] bArr, int i10, byte[] bArr2, int i11, int i12) {
        if (i10 < 0 || i11 < 0 || i12 < 0 || i10 + i12 > bArr.length || i11 + i12 > bArr2.length) {
            throw new IndexOutOfBoundsException();
        }
        int i13 = 0;
        if (f16033h) {
            int i14 = (f16050y + i10) & 7;
            while (i13 < i12 && (i14 & 7) != 0) {
                if (bArr[i10 + i13] != bArr2[i11 + i13]) {
                    return i13;
                }
                i13++;
                i14++;
            }
            int i15 = ((i12 - i13) & -8) + i13;
            while (i13 < i15) {
                long j10 = f16034i;
                long j11 = (long) i13;
                long L = L(bArr, ((long) i10) + j10 + j11);
                long L2 = L(bArr2, j10 + ((long) i11) + j11);
                if (L != L2) {
                    return i13 + t(L, L2);
                }
                i13 += 8;
            }
        }
        while (i13 < i12) {
            if (bArr[i10 + i13] != bArr2[i11 + i13]) {
                return i13;
            }
            i13++;
        }
        return -1;
    }

    static long W(Field field) {
        return f16031f.p(field);
    }

    static void X(Object obj, long j10, boolean z10) {
        f16031f.q(obj, j10, z10);
    }

    static void Y(boolean[] zArr, long j10, boolean z10) {
        f16031f.q(zArr, f16035j + (j10 * f16036k), z10);
    }

    /* access modifiers changed from: private */
    public static void Z(Object obj, long j10, boolean z10) {
        e0(obj, j10, z10 ? (byte) 1 : 0);
    }

    /* access modifiers changed from: private */
    public static void a0(Object obj, long j10, boolean z10) {
        f0(obj, j10, z10 ? (byte) 1 : 0);
    }

    static void b0(long j10, byte b10) {
        f16031f.r(j10, b10);
    }

    static void c0(Object obj, long j10, byte b10) {
        f16031f.s(obj, j10, b10);
    }

    static void d0(byte[] bArr, long j10, byte b10) {
        f16031f.s(bArr, f16034i + j10, b10);
    }

    /* access modifiers changed from: private */
    public static void e0(Object obj, long j10, byte b10) {
        long j11 = -4 & j10;
        int I = I(obj, j11);
        int i10 = ((~((int) j10)) & 3) << 3;
        l0(obj, j11, ((255 & b10) << i10) | (I & (~(255 << i10))));
    }

    /* access modifiers changed from: private */
    public static void f0(Object obj, long j10, byte b10) {
        long j11 = -4 & j10;
        int i10 = (((int) j10) & 3) << 3;
        l0(obj, j11, ((255 & b10) << i10) | (I(obj, j11) & (~(255 << i10))));
    }

    static void g0(Object obj, long j10, double d10) {
        f16031f.t(obj, j10, d10);
    }

    static void h0(double[] dArr, long j10, double d10) {
        f16031f.t(dArr, f16043r + (j10 * f16044s), d10);
    }

    static long i(ByteBuffer byteBuffer) {
        return f16031f.m(byteBuffer, f16047v);
    }

    static void i0(Object obj, long j10, float f10) {
        f16031f.u(obj, j10, f10);
    }

    static <T> T j(Class<T> cls) {
        try {
            return f16027b.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    static void j0(float[] fArr, long j10, float f10) {
        f16031f.u(fArr, f16041p + (j10 * f16042q), f10);
    }

    private static int k(Class<?> cls) {
        if (f16033h) {
            return f16031f.a(cls);
        }
        return -1;
    }

    static void k0(long j10, int i10) {
        f16031f.v(j10, i10);
    }

    private static int l(Class<?> cls) {
        if (f16033h) {
            return f16031f.b(cls);
        }
        return -1;
    }

    static void l0(Object obj, long j10, int i10) {
        f16031f.w(obj, j10, i10);
    }

    private static Field m() {
        Field r10;
        Class<Buffer> cls = Buffer.class;
        if (e.c() && (r10 = r(cls, "effectiveDirectAddress")) != null) {
            return r10;
        }
        Field r11 = r(cls, "address");
        if (r11 == null || r11.getType() != Long.TYPE) {
            return null;
        }
        return r11;
    }

    static void m0(int[] iArr, long j10, int i10) {
        f16031f.w(iArr, f16037l + (j10 * f16038m), i10);
    }

    static void n(long j10, byte[] bArr, long j11, long j12) {
        f16031f.c(j10, bArr, j11, j12);
    }

    static void n0(long j10, long j11) {
        f16031f.x(j10, j11);
    }

    static void o(byte[] bArr, long j10, long j11, long j12) {
        f16031f.d(bArr, j10, j11, j12);
    }

    static void o0(Object obj, long j10, long j11) {
        f16031f.y(obj, j10, j11);
    }

    static void p(byte[] bArr, long j10, byte[] bArr2, long j11, long j12) {
        System.arraycopy(bArr, (int) j10, bArr2, (int) j11, (int) j12);
    }

    static void p0(long[] jArr, long j10, long j11) {
        f16031f.y(jArr, f16039n + (j10 * f16040o), j11);
    }

    private static boolean q(Class<?> cls) {
        Class<byte[]> cls2 = byte[].class;
        if (!e.c()) {
            return false;
        }
        try {
            Class<?> cls3 = f16028c;
            Class cls4 = Boolean.TYPE;
            cls3.getMethod("peekLong", new Class[]{cls, cls4});
            cls3.getMethod("pokeLong", new Class[]{cls, Long.TYPE, cls4});
            Class cls5 = Integer.TYPE;
            cls3.getMethod("pokeInt", new Class[]{cls, cls5, cls4});
            cls3.getMethod("peekInt", new Class[]{cls, cls4});
            cls3.getMethod("pokeByte", new Class[]{cls, Byte.TYPE});
            cls3.getMethod("peekByte", new Class[]{cls});
            cls3.getMethod("pokeByteArray", new Class[]{cls, cls2, cls5, cls5});
            cls3.getMethod("peekByteArray", new Class[]{cls, cls2, cls5, cls5});
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    static void q0(Object obj, long j10, Object obj2) {
        f16031f.z(obj, j10, obj2);
    }

    private static Field r(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    static void r0(Object[] objArr, long j10, Object obj) {
        f16031f.z(objArr, f16045t + (j10 * f16046u), obj);
    }

    private static long s(Field field) {
        e eVar;
        if (field == null || (eVar = f16031f) == null) {
            return -1;
        }
        return eVar.p(field);
    }

    private static boolean s0() {
        Class<Class> cls = Class.class;
        Class<Object> cls2 = Object.class;
        Unsafe unsafe = f16027b;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls3 = unsafe.getClass();
            cls3.getMethod("objectFieldOffset", new Class[]{Field.class});
            cls3.getMethod("arrayBaseOffset", new Class[]{cls});
            cls3.getMethod("arrayIndexScale", new Class[]{cls});
            Class cls4 = Long.TYPE;
            cls3.getMethod("getInt", new Class[]{cls2, cls4});
            cls3.getMethod("putInt", new Class[]{cls2, cls4, Integer.TYPE});
            cls3.getMethod("getLong", new Class[]{cls2, cls4});
            cls3.getMethod("putLong", new Class[]{cls2, cls4, cls4});
            cls3.getMethod("getObject", new Class[]{cls2, cls4});
            cls3.getMethod("putObject", new Class[]{cls2, cls4, cls2});
            if (e.c()) {
                return true;
            }
            cls3.getMethod("getByte", new Class[]{cls2, cls4});
            cls3.getMethod("putByte", new Class[]{cls2, cls4, Byte.TYPE});
            cls3.getMethod("getBoolean", new Class[]{cls2, cls4});
            cls3.getMethod("putBoolean", new Class[]{cls2, cls4, Boolean.TYPE});
            cls3.getMethod("getFloat", new Class[]{cls2, cls4});
            cls3.getMethod("putFloat", new Class[]{cls2, cls4, Float.TYPE});
            cls3.getMethod("getDouble", new Class[]{cls2, cls4});
            cls3.getMethod("putDouble", new Class[]{cls2, cls4, Double.TYPE});
            return true;
        } catch (Throwable th2) {
            Logger logger = f16026a;
            Level level = Level.WARNING;
            logger.log(level, "platform method missing - proto runtime falling back to safer methods: " + th2);
            return false;
        }
    }

    private static int t(long j10, long j11) {
        long j12 = j10 ^ j11;
        return (f16051z ? Long.numberOfLeadingZeros(j12) : Long.numberOfTrailingZeros(j12)) >> 3;
    }

    private static boolean t0() {
        Class<Object> cls = Object.class;
        Unsafe unsafe = f16027b;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls2 = unsafe.getClass();
            cls2.getMethod("objectFieldOffset", new Class[]{Field.class});
            Class cls3 = Long.TYPE;
            cls2.getMethod("getLong", new Class[]{cls, cls3});
            if (m() == null) {
                return false;
            }
            if (e.c()) {
                return true;
            }
            cls2.getMethod("getByte", new Class[]{cls3});
            cls2.getMethod("putByte", new Class[]{cls3, Byte.TYPE});
            cls2.getMethod("getInt", new Class[]{cls3});
            cls2.getMethod("putInt", new Class[]{cls3, Integer.TYPE});
            cls2.getMethod("getLong", new Class[]{cls3});
            cls2.getMethod("putLong", new Class[]{cls3, cls3});
            cls2.getMethod("copyMemory", new Class[]{cls3, cls3, cls3});
            cls2.getMethod("copyMemory", new Class[]{cls, cls3, cls, cls3, cls3});
            return true;
        } catch (Throwable th2) {
            Logger logger = f16026a;
            Level level = Level.WARNING;
            logger.log(level, "platform method missing - proto runtime falling back to safer methods: " + th2);
            return false;
        }
    }

    static boolean u(Object obj, long j10) {
        return f16031f.e(obj, j10);
    }

    static boolean v(boolean[] zArr, long j10) {
        return f16031f.e(zArr, f16035j + (j10 * f16036k));
    }

    /* access modifiers changed from: private */
    public static boolean w(Object obj, long j10) {
        return B(obj, j10) != 0;
    }

    /* access modifiers changed from: private */
    public static boolean x(Object obj, long j10) {
        return C(obj, j10) != 0;
    }

    static byte y(long j10) {
        return f16031f.f(j10);
    }

    static byte z(Object obj, long j10) {
        return f16031f.g(obj, j10);
    }
}
