package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.h1;
import androidx.datastore.preferences.protobuf.x0;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

final class y2 {

    /* renamed from: a  reason: collision with root package name */
    private static final Class<?> f10894a = D();

    /* renamed from: b  reason: collision with root package name */
    private static final u3<?, ?> f10895b = F(false);

    /* renamed from: c  reason: collision with root package name */
    private static final u3<?, ?> f10896c = F(true);

    /* renamed from: d  reason: collision with root package name */
    private static final u3<?, ?> f10897d = new w3();

    /* renamed from: e  reason: collision with root package name */
    private static final int f10898e = 40;

    private y2() {
    }

    static int A(List<Long> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof q1) {
            q1 q1Var = (q1) list;
            i10 = 0;
            while (i11 < size) {
                i10 += CodedOutputStream.b1(q1Var.getLong(i11));
                i11++;
            }
        } else {
            int i12 = 0;
            while (i11 < size) {
                i12 = i10 + CodedOutputStream.b1(list.get(i11).longValue());
                i11++;
            }
        }
        return i10;
    }

    private static void A0(int i10, String str, Writer writer) throws IOException {
        if (str != null && !str.isEmpty()) {
            writer.f(i10, str);
        }
    }

    static <UT, UB> UB B(int i10, List<Integer> list, h1.d<?> dVar, UB ub2, u3<UT, UB> u3Var) {
        if (dVar == null) {
            return ub2;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                int intValue = list.get(i12).intValue();
                if (dVar.a(intValue) != null) {
                    if (i12 != i11) {
                        list.set(i11, Integer.valueOf(intValue));
                    }
                    i11++;
                } else {
                    ub2 = Q(i10, intValue, ub2, u3Var);
                }
            }
            if (i11 != size) {
                list.subList(i11, size).clear();
            }
        } else {
            Iterator<Integer> it2 = list.iterator();
            while (it2.hasNext()) {
                int intValue2 = it2.next().intValue();
                if (dVar.a(intValue2) == null) {
                    ub2 = Q(i10, intValue2, ub2, u3Var);
                    it2.remove();
                }
            }
        }
        return ub2;
    }

    public static void B0(int i10, List<String> list, Writer writer) throws IOException {
        if (list != null && !list.isEmpty()) {
            writer.e(i10, list);
        }
    }

    static <UT, UB> UB C(int i10, List<Integer> list, h1.e eVar, UB ub2, u3<UT, UB> u3Var) {
        if (eVar == null) {
            return ub2;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                int intValue = list.get(i12).intValue();
                if (eVar.a(intValue)) {
                    if (i12 != i11) {
                        list.set(i11, Integer.valueOf(intValue));
                    }
                    i11++;
                } else {
                    ub2 = Q(i10, intValue, ub2, u3Var);
                }
            }
            if (i11 != size) {
                list.subList(i11, size).clear();
            }
        } else {
            Iterator<Integer> it2 = list.iterator();
            while (it2.hasNext()) {
                int intValue2 = it2.next().intValue();
                if (!eVar.a(intValue2)) {
                    ub2 = Q(i10, intValue2, ub2, u3Var);
                    it2.remove();
                }
            }
        }
        return ub2;
    }

    public static void C0(int i10, int i11, Writer writer) throws IOException {
        if (i11 != 0) {
            writer.p(i10, i11);
        }
    }

    private static Class<?> D() {
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void D0(int i10, List<Integer> list, Writer writer, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            writer.l(i10, list, z10);
        }
    }

    static Object E(Class<?> cls, String str) {
        try {
            Field[] declaredFields = Class.forName(cls.getName() + "$" + R(str, true) + "DefaultEntryHolder").getDeclaredFields();
            if (declaredFields.length == 1) {
                return y3.Q(declaredFields[0]);
            }
            throw new IllegalStateException("Unable to look up map field default entry holder class for " + str + " in " + cls.getName());
        } catch (Throwable th2) {
            throw new RuntimeException(th2);
        }
    }

    public static void E0(int i10, long j10, Writer writer) throws IOException {
        if (j10 != 0) {
            writer.g(i10, j10);
        }
    }

    private static u3<?, ?> F(boolean z10) {
        try {
            Class<?> G = G();
            if (G == null) {
                return null;
            }
            return (u3) G.getConstructor(new Class[]{Boolean.TYPE}).newInstance(new Object[]{Boolean.valueOf(z10)});
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void F0(int i10, List<Long> list, Writer writer, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            writer.s(i10, list, z10);
        }
    }

    private static Class<?> G() {
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    static <T, FT extends x0.c<FT>> void H(p0<FT> p0Var, T t10, T t11) {
        x0<FT> c10 = p0Var.c(t11);
        if (!c10.C()) {
            p0Var.d(t10).J(c10);
        }
    }

    static <T> void I(t1 t1Var, T t10, T t11, long j10) {
        y3.q0(t10, j10, t1Var.a(y3.O(t10, j10), y3.O(t11, j10)));
    }

    static <T, UT, UB> void J(u3<UT, UB> u3Var, T t10, T t11) {
        u3Var.p(t10, u3Var.k(u3Var.g(t10), u3Var.g(t11)));
    }

    public static u3<?, ?> K() {
        return f10895b;
    }

    public static u3<?, ?> L() {
        return f10896c;
    }

    public static void M(Class<?> cls) {
        Class<?> cls2;
        if (!GeneratedMessageLite.class.isAssignableFrom(cls) && (cls2 = f10894a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    static boolean N(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static boolean O(int i10, int i11, int i12) {
        if (i11 < 40) {
            return true;
        }
        long j10 = (long) i12;
        return ((((long) i11) - ((long) i10)) + 1) + 9 <= ((2 * j10) + 3) + ((j10 + 3) * 3);
    }

    public static boolean P(s0[] s0VarArr) {
        if (s0VarArr.length == 0) {
            return false;
        }
        return O(s0VarArr[0].u(), s0VarArr[s0VarArr.length - 1].u(), s0VarArr.length);
    }

    static <UT, UB> UB Q(int i10, int i11, UB ub2, u3<UT, UB> u3Var) {
        if (ub2 == null) {
            ub2 = u3Var.n();
        }
        u3Var.e(ub2, i10, (long) i11);
        return ub2;
    }

    static String R(String str, boolean z10) {
        int i10;
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < str.length(); i11++) {
            char charAt = str.charAt(i11);
            if ('a' <= charAt && charAt <= 'z') {
                if (z10) {
                    i10 = charAt - ' ';
                }
                sb2.append(charAt);
                z10 = false;
            } else if ('A' > charAt || charAt > 'Z') {
                if ('0' <= charAt && charAt <= '9') {
                    sb2.append(charAt);
                }
                z10 = true;
            } else {
                if (i11 == 0 && !z10) {
                    i10 = charAt + ' ';
                }
                sb2.append(charAt);
                z10 = false;
            }
            sb2.append((char) i10);
            z10 = false;
        }
        return sb2.toString();
    }

    public static u3<?, ?> S() {
        return f10897d;
    }

    public static void T(int i10, boolean z10, Writer writer) throws IOException {
        if (z10) {
            writer.y(i10, true);
        }
    }

    public static void U(int i10, List<Boolean> list, Writer writer, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            writer.D(i10, list, z10);
        }
    }

    public static void V(int i10, ByteString byteString, Writer writer) throws IOException {
        if (byteString != null && !byteString.isEmpty()) {
            writer.O(i10, byteString);
        }
    }

    public static void W(int i10, List<ByteString> list, Writer writer) throws IOException {
        if (list != null && !list.isEmpty()) {
            writer.M(i10, list);
        }
    }

    public static void X(int i10, double d10, Writer writer) throws IOException {
        if (Double.compare(d10, 0.0d) != 0) {
            writer.q(i10, d10);
        }
    }

    public static void Y(int i10, List<Double> list, Writer writer, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            writer.K(i10, list, z10);
        }
    }

    public static void Z(int i10, int i11, Writer writer) throws IOException {
        if (i11 != 0) {
            writer.I(i10, i11);
        }
    }

    static int a(int i10, List<?> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z10 ? CodedOutputStream.X0(i10) + CodedOutputStream.D0(size) : size * CodedOutputStream.a0(i10, true);
    }

    public static void a0(int i10, List<Integer> list, Writer writer, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            writer.o(i10, list, z10);
        }
    }

    static int b(List<?> list) {
        return list.size();
    }

    public static void b0(int i10, int i11, Writer writer) throws IOException {
        if (i11 != 0) {
            writer.c(i10, i11);
        }
    }

    static int c(int i10, List<ByteString> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int X0 = size * CodedOutputStream.X0(i10);
        for (int i11 = 0; i11 < list.size(); i11++) {
            X0 += CodedOutputStream.h0(list.get(i11));
        }
        return X0;
    }

    public static void c0(int i10, List<Integer> list, Writer writer, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            writer.k(i10, list, z10);
        }
    }

    static int d(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int e10 = e(list);
        int X0 = CodedOutputStream.X0(i10);
        return z10 ? X0 + CodedOutputStream.D0(e10) : e10 + (size * X0);
    }

    public static void d0(int i10, long j10, Writer writer) throws IOException {
        if (j10 != 0) {
            writer.t(i10, j10);
        }
    }

    static int e(List<Integer> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof g1) {
            g1 g1Var = (g1) list;
            i10 = 0;
            while (i11 < size) {
                i10 += CodedOutputStream.l0(g1Var.getInt(i11));
                i11++;
            }
        } else {
            int i12 = 0;
            while (i11 < size) {
                i12 = i10 + CodedOutputStream.l0(list.get(i11).intValue());
                i11++;
            }
        }
        return i10;
    }

    public static void e0(int i10, List<Long> list, Writer writer, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            writer.B(i10, list, z10);
        }
    }

    static int f(int i10, List<?> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z10 ? CodedOutputStream.X0(i10) + CodedOutputStream.D0(size * 4) : size * CodedOutputStream.m0(i10, 0);
    }

    public static void f0(int i10, float f10, Writer writer) throws IOException {
        if (Float.compare(f10, 0.0f) != 0) {
            writer.F(i10, f10);
        }
    }

    static int g(List<?> list) {
        return list.size() * 4;
    }

    public static void g0(int i10, List<Float> list, Writer writer, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            writer.a(i10, list, z10);
        }
    }

    static int h(int i10, List<?> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z10 ? CodedOutputStream.X0(i10) + CodedOutputStream.D0(size * 8) : size * CodedOutputStream.o0(i10, 0);
    }

    public static void h0(int i10, List<?> list, Writer writer) throws IOException {
        if (list != null && !list.isEmpty()) {
            writer.d(i10, list);
        }
    }

    static int i(List<?> list) {
        return list.size() * 8;
    }

    public static void i0(int i10, List<?> list, Writer writer, w2 w2Var) throws IOException {
        if (list != null && !list.isEmpty()) {
            writer.N(i10, list, w2Var);
        }
    }

    static int j(int i10, List<y1> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            i11 += CodedOutputStream.s0(i10, list.get(i12));
        }
        return i11;
    }

    public static void j0(int i10, int i11, Writer writer) throws IOException {
        if (i11 != 0) {
            writer.i(i10, i11);
        }
    }

    static int k(int i10, List<y1> list, w2 w2Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            i11 += CodedOutputStream.t0(i10, list.get(i12), w2Var);
        }
        return i11;
    }

    public static void k0(int i10, List<Integer> list, Writer writer, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            writer.h(i10, list, z10);
        }
    }

    static int l(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m10 = m(list);
        int X0 = CodedOutputStream.X0(i10);
        return z10 ? X0 + CodedOutputStream.D0(m10) : m10 + (size * X0);
    }

    public static void l0(int i10, long j10, Writer writer) throws IOException {
        if (j10 != 0) {
            writer.x(i10, j10);
        }
    }

    static int m(List<Integer> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof g1) {
            g1 g1Var = (g1) list;
            i10 = 0;
            while (i11 < size) {
                i10 += CodedOutputStream.x0(g1Var.getInt(i11));
                i11++;
            }
        } else {
            int i12 = 0;
            while (i11 < size) {
                i12 = i10 + CodedOutputStream.x0(list.get(i11).intValue());
                i11++;
            }
        }
        return i10;
    }

    public static void m0(int i10, List<Long> list, Writer writer, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            writer.J(i10, list, z10);
        }
    }

    static int n(int i10, List<Long> list, boolean z10) {
        if (list.size() == 0) {
            return 0;
        }
        int o10 = o(list);
        return z10 ? CodedOutputStream.X0(i10) + CodedOutputStream.D0(o10) : o10 + (list.size() * CodedOutputStream.X0(i10));
    }

    public static void n0(int i10, List<?> list, Writer writer) throws IOException {
        if (list != null && !list.isEmpty()) {
            Iterator<?> it2 = list.iterator();
            while (it2.hasNext()) {
                ((k1) it2.next()).o(writer, i10);
            }
        }
    }

    static int o(List<Long> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof q1) {
            q1 q1Var = (q1) list;
            i10 = 0;
            while (i11 < size) {
                i10 += CodedOutputStream.z0(q1Var.getLong(i11));
                i11++;
            }
        } else {
            int i12 = 0;
            while (i11 < size) {
                i12 = i10 + CodedOutputStream.z0(list.get(i11).longValue());
                i11++;
            }
        }
        return i10;
    }

    public static void o0(int i10, Object obj, Writer writer) throws IOException {
        if (obj != null) {
            writer.w(i10, obj);
        }
    }

    static int p(int i10, Object obj, w2 w2Var) {
        return obj instanceof k1 ? CodedOutputStream.B0(i10, (k1) obj) : CodedOutputStream.G0(i10, (y1) obj, w2Var);
    }

    public static void p0(int i10, List<?> list, Writer writer) throws IOException {
        if (list != null && !list.isEmpty()) {
            writer.v(i10, list);
        }
    }

    static int q(int i10, List<?> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int X0 = CodedOutputStream.X0(i10) * size;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = list.get(i11);
            X0 += obj instanceof k1 ? CodedOutputStream.C0((k1) obj) : CodedOutputStream.H0((y1) obj);
        }
        return X0;
    }

    public static void q0(int i10, List<?> list, Writer writer, w2 w2Var) throws IOException {
        if (list != null && !list.isEmpty()) {
            writer.S(i10, list, w2Var);
        }
    }

    static int r(int i10, List<?> list, w2 w2Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int X0 = CodedOutputStream.X0(i10) * size;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = list.get(i11);
            X0 += obj instanceof k1 ? CodedOutputStream.C0((k1) obj) : CodedOutputStream.I0((y1) obj, w2Var);
        }
        return X0;
    }

    public static void r0(int i10, int i11, Writer writer) throws IOException {
        if (i11 != 0) {
            writer.z(i10, i11);
        }
    }

    static int s(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int t10 = t(list);
        int X0 = CodedOutputStream.X0(i10);
        return z10 ? X0 + CodedOutputStream.D0(t10) : t10 + (size * X0);
    }

    public static void s0(int i10, List<Integer> list, Writer writer, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            writer.C(i10, list, z10);
        }
    }

    static int t(List<Integer> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof g1) {
            g1 g1Var = (g1) list;
            i10 = 0;
            while (i11 < size) {
                i10 += CodedOutputStream.S0(g1Var.getInt(i11));
                i11++;
            }
        } else {
            int i12 = 0;
            while (i11 < size) {
                i12 = i10 + CodedOutputStream.S0(list.get(i11).intValue());
                i11++;
            }
        }
        return i10;
    }

    public static void t0(int i10, long j10, Writer writer) throws IOException {
        if (j10 != 0) {
            writer.j(i10, j10);
        }
    }

    static int u(int i10, List<Long> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int v10 = v(list);
        int X0 = CodedOutputStream.X0(i10);
        return z10 ? X0 + CodedOutputStream.D0(v10) : v10 + (size * X0);
    }

    public static void u0(int i10, List<Long> list, Writer writer, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            writer.r(i10, list, z10);
        }
    }

    static int v(List<Long> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof q1) {
            q1 q1Var = (q1) list;
            i10 = 0;
            while (i11 < size) {
                i10 += CodedOutputStream.U0(q1Var.getLong(i11));
                i11++;
            }
        } else {
            int i12 = 0;
            while (i11 < size) {
                i12 = i10 + CodedOutputStream.U0(list.get(i11).longValue());
                i11++;
            }
        }
        return i10;
    }

    public static void v0(int i10, int i11, Writer writer) throws IOException {
        if (i11 != 0) {
            writer.L(i10, i11);
        }
    }

    static int w(int i10, List<?> list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        int X0 = CodedOutputStream.X0(i10) * size;
        if (list instanceof m1) {
            m1 m1Var = (m1) list;
            while (i11 < size) {
                Object U = m1Var.U(i11);
                X0 += U instanceof ByteString ? CodedOutputStream.h0((ByteString) U) : CodedOutputStream.W0((String) U);
                i11++;
            }
        } else {
            while (i11 < size) {
                Object obj = list.get(i11);
                X0 += obj instanceof ByteString ? CodedOutputStream.h0((ByteString) obj) : CodedOutputStream.W0((String) obj);
                i11++;
            }
        }
        return X0;
    }

    public static void w0(int i10, List<Integer> list, Writer writer, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            writer.H(i10, list, z10);
        }
    }

    static int x(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int y10 = y(list);
        int X0 = CodedOutputStream.X0(i10);
        return z10 ? X0 + CodedOutputStream.D0(y10) : y10 + (size * X0);
    }

    public static void x0(int i10, long j10, Writer writer) throws IOException {
        if (j10 != 0) {
            writer.n(i10, j10);
        }
    }

    static int y(List<Integer> list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof g1) {
            g1 g1Var = (g1) list;
            i10 = 0;
            while (i11 < size) {
                i10 += CodedOutputStream.Z0(g1Var.getInt(i11));
                i11++;
            }
        } else {
            int i12 = 0;
            while (i11 < size) {
                i12 = i10 + CodedOutputStream.Z0(list.get(i11).intValue());
                i11++;
            }
        }
        return i10;
    }

    public static void y0(int i10, List<Long> list, Writer writer, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            writer.m(i10, list, z10);
        }
    }

    static int z(int i10, List<Long> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int A = A(list);
        int X0 = CodedOutputStream.X0(i10);
        return z10 ? X0 + CodedOutputStream.D0(A) : A + (size * X0);
    }

    public static void z0(int i10, Object obj, Writer writer) throws IOException {
        if (obj instanceof String) {
            A0(i10, (String) obj, writer);
        } else {
            V(i10, (ByteString) obj, writer);
        }
    }
}
