package org.junit;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import org.hamcrest.j;
import org.hamcrest.k;
import org.junit.internal.ArrayComparisonFailure;
import org.junit.internal.c;
import org.junit.internal.d;

public class a {
    protected a() {
    }

    public static void A(String str, long j10, long j11) {
        if (j10 != j11) {
            f0(str, Long.valueOf(j10), Long.valueOf(j11));
        }
    }

    public static void B(String str, Object obj, Object obj2) {
        if (!b0(obj, obj2)) {
            if (!(obj instanceof String) || !(obj2 instanceof String)) {
                f0(str, obj, obj2);
                return;
            }
            if (str == null) {
                str = "";
            }
            throw new ComparisonFailure(str, (String) obj, (String) obj2);
        }
    }

    @Deprecated
    public static void C(String str, Object[] objArr, Object[] objArr2) {
        g(str, objArr, objArr2);
    }

    @Deprecated
    public static void D(Object[] objArr, Object[] objArr2) {
        p(objArr, objArr2);
    }

    public static void E(String str, boolean z10) {
        Y(str, !z10);
    }

    public static void F(boolean z10) {
        E((String) null, z10);
    }

    public static void G(double d10, double d11, double d12) {
        K((String) null, d10, d11, d12);
    }

    public static void H(float f10, float f11, float f12) {
        L((String) null, f10, f11, f12);
    }

    public static void I(long j10, long j11) {
        M((String) null, j10, j11);
    }

    public static void J(Object obj, Object obj2) {
        N((String) null, obj, obj2);
    }

    public static void K(String str, double d10, double d11, double d12) {
        if (!a0(d10, d11, d12)) {
            e0(str, Double.valueOf(d11));
        }
    }

    public static void L(String str, float f10, float f11, float f12) {
        if (!j0(f10, f11, f12)) {
            e0(str, Float.valueOf(f11));
        }
    }

    public static void M(String str, long j10, long j11) {
        if (j10 == j11) {
            e0(str, Long.valueOf(j11));
        }
    }

    public static void N(String str, Object obj, Object obj2) {
        if (b0(obj, obj2)) {
            e0(str, obj2);
        }
    }

    public static void O(Object obj) {
        P((String) null, obj);
    }

    public static void P(String str, Object obj) {
        Y(str, obj != null);
    }

    public static void Q(Object obj, Object obj2) {
        R((String) null, obj, obj2);
    }

    public static void R(String str, Object obj, Object obj2) {
        if (obj == obj2) {
            i0(str);
        }
    }

    public static void S(Object obj) {
        T((String) null, obj);
    }

    public static void T(String str, Object obj) {
        if (obj != null) {
            g0(str, obj);
        }
    }

    public static void U(Object obj, Object obj2) {
        V((String) null, obj, obj2);
    }

    public static void V(String str, Object obj, Object obj2) {
        if (obj != obj2) {
            h0(str, obj, obj2);
        }
    }

    public static <T> void W(T t10, j<? super T> jVar) {
        X("", t10, jVar);
    }

    public static <T> void X(String str, T t10, j<? super T> jVar) {
        k.b(str, t10, jVar);
    }

    public static void Y(String str, boolean z10) {
        if (!z10) {
            d0(str);
        }
    }

    public static void Z(boolean z10) {
        Y((String) null, z10);
    }

    public static void a(String str, byte[] bArr, byte[] bArr2) throws ArrayComparisonFailure {
        m0(str, bArr, bArr2);
    }

    private static boolean a0(double d10, double d11, double d12) {
        return Double.compare(d10, d11) != 0 && Math.abs(d10 - d11) > d12;
    }

    public static void b(String str, char[] cArr, char[] cArr2) throws ArrayComparisonFailure {
        m0(str, cArr, cArr2);
    }

    private static boolean b0(Object obj, Object obj2) {
        return obj == null ? obj2 == null : n0(obj, obj2);
    }

    public static void c(String str, double[] dArr, double[] dArr2, double d10) throws ArrayComparisonFailure {
        new d(d10).a(str, dArr, dArr2);
    }

    public static void c0() {
        d0((String) null);
    }

    public static void d(String str, float[] fArr, float[] fArr2, float f10) throws ArrayComparisonFailure {
        new d(f10).a(str, fArr, fArr2);
    }

    public static void d0(String str) {
        if (str == null) {
            throw new AssertionError();
        }
        throw new AssertionError(str);
    }

    public static void e(String str, int[] iArr, int[] iArr2) throws ArrayComparisonFailure {
        m0(str, iArr, iArr2);
    }

    private static void e0(String str, Object obj) {
        String str2;
        if (str != null) {
            str2 = str + ". ";
        } else {
            str2 = "Values should be different. ";
        }
        d0(str2 + "Actual: " + obj);
    }

    public static void f(String str, long[] jArr, long[] jArr2) throws ArrayComparisonFailure {
        m0(str, jArr, jArr2);
    }

    private static void f0(String str, Object obj, Object obj2) {
        d0(k0(str, obj, obj2));
    }

    public static void g(String str, Object[] objArr, Object[] objArr2) throws ArrayComparisonFailure {
        m0(str, objArr, objArr2);
    }

    private static void g0(String str, Object obj) {
        String str2;
        if (str != null) {
            str2 = str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
        } else {
            str2 = "";
        }
        d0(str2 + "expected null, but was:<" + obj + ">");
    }

    public static void h(String str, short[] sArr, short[] sArr2) throws ArrayComparisonFailure {
        m0(str, sArr, sArr2);
    }

    private static void h0(String str, Object obj, Object obj2) {
        String str2;
        if (str != null) {
            str2 = str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
        } else {
            str2 = "";
        }
        d0(str2 + "expected same:<" + obj + "> was not:<" + obj2 + ">");
    }

    public static void i(String str, boolean[] zArr, boolean[] zArr2) throws ArrayComparisonFailure {
        m0(str, zArr, zArr2);
    }

    private static void i0(String str) {
        String str2;
        if (str != null) {
            str2 = str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
        } else {
            str2 = "";
        }
        d0(str2 + "expected not same");
    }

    public static void j(byte[] bArr, byte[] bArr2) {
        a((String) null, bArr, bArr2);
    }

    private static boolean j0(float f10, float f11, float f12) {
        return Float.compare(f10, f11) != 0 && Math.abs(f10 - f11) > f12;
    }

    public static void k(char[] cArr, char[] cArr2) {
        b((String) null, cArr, cArr2);
    }

    static String k0(String str, Object obj, Object obj2) {
        String str2 = "";
        if (str != null && !str.equals(str2)) {
            str2 = str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
        }
        String valueOf = String.valueOf(obj);
        String valueOf2 = String.valueOf(obj2);
        if (valueOf.equals(valueOf2)) {
            return str2 + "expected: " + l0(obj, valueOf) + " but was: " + l0(obj2, valueOf2);
        }
        return str2 + "expected:<" + valueOf + "> but was:<" + valueOf2 + ">";
    }

    public static void l(double[] dArr, double[] dArr2, double d10) {
        c((String) null, dArr, dArr2, d10);
    }

    private static String l0(Object obj, String str) {
        String name = obj == null ? "null" : obj.getClass().getName();
        return name + "<" + str + ">";
    }

    public static void m(float[] fArr, float[] fArr2, float f10) {
        d((String) null, fArr, fArr2, f10);
    }

    private static void m0(String str, Object obj, Object obj2) throws ArrayComparisonFailure {
        new c().a(str, obj, obj2);
    }

    public static void n(int[] iArr, int[] iArr2) {
        e((String) null, iArr, iArr2);
    }

    private static boolean n0(Object obj, Object obj2) {
        return obj.equals(obj2);
    }

    public static void o(long[] jArr, long[] jArr2) {
        f((String) null, jArr, jArr2);
    }

    public static void p(Object[] objArr, Object[] objArr2) {
        g((String) null, objArr, objArr2);
    }

    public static void q(short[] sArr, short[] sArr2) {
        h((String) null, sArr, sArr2);
    }

    public static void r(boolean[] zArr, boolean[] zArr2) {
        i((String) null, zArr, zArr2);
    }

    @Deprecated
    public static void s(double d10, double d11) {
        x((String) null, d10, d11);
    }

    public static void t(double d10, double d11, double d12) {
        y((String) null, d10, d11, d12);
    }

    public static void u(float f10, float f11, float f12) {
        z((String) null, f10, f11, f12);
    }

    public static void v(long j10, long j11) {
        A((String) null, j10, j11);
    }

    public static void w(Object obj, Object obj2) {
        B((String) null, obj, obj2);
    }

    @Deprecated
    public static void x(String str, double d10, double d11) {
        d0("Use assertEquals(expected, actual, delta) to compare floating-point numbers");
    }

    public static void y(String str, double d10, double d11, double d12) {
        if (a0(d10, d11, d12)) {
            f0(str, Double.valueOf(d10), Double.valueOf(d11));
        }
    }

    public static void z(String str, float f10, float f11, float f12) {
        if (j0(f10, f11, f12)) {
            f0(str, Float.valueOf(f10), Float.valueOf(f11));
        }
    }
}
