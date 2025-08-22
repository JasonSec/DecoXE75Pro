package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.ByteString;
import androidx.datastore.preferences.protobuf.WireFormat;
import androidx.datastore.preferences.protobuf.Writer;
import androidx.datastore.preferences.protobuf.h1;
import androidx.datastore.preferences.protobuf.l;
import androidx.datastore.preferences.protobuf.s1;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

final class b2<T> implements w2<T> {

    /* renamed from: r  reason: collision with root package name */
    private static final int f10552r = 3;

    /* renamed from: s  reason: collision with root package name */
    private static final int f10553s = 20;

    /* renamed from: t  reason: collision with root package name */
    private static final int f10554t = 1048575;

    /* renamed from: u  reason: collision with root package name */
    private static final int f10555u = 267386880;

    /* renamed from: v  reason: collision with root package name */
    private static final int f10556v = 268435456;

    /* renamed from: w  reason: collision with root package name */
    private static final int f10557w = 536870912;

    /* renamed from: x  reason: collision with root package name */
    private static final int[] f10558x = new int[0];

    /* renamed from: y  reason: collision with root package name */
    static final int f10559y = 51;

    /* renamed from: z  reason: collision with root package name */
    private static final Unsafe f10560z = y3.R();

    /* renamed from: a  reason: collision with root package name */
    private final int[] f10561a;

    /* renamed from: b  reason: collision with root package name */
    private final Object[] f10562b;

    /* renamed from: c  reason: collision with root package name */
    private final int f10563c;

    /* renamed from: d  reason: collision with root package name */
    private final int f10564d;

    /* renamed from: e  reason: collision with root package name */
    private final y1 f10565e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f10566f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f10567g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f10568h;

    /* renamed from: i  reason: collision with root package name */
    private final boolean f10569i;

    /* renamed from: j  reason: collision with root package name */
    private final int[] f10570j;

    /* renamed from: k  reason: collision with root package name */
    private final int f10571k;

    /* renamed from: l  reason: collision with root package name */
    private final int f10572l;

    /* renamed from: m  reason: collision with root package name */
    private final i2 f10573m;

    /* renamed from: n  reason: collision with root package name */
    private final n1 f10574n;

    /* renamed from: o  reason: collision with root package name */
    private final u3<?, ?> f10575o;

    /* renamed from: p  reason: collision with root package name */
    private final p0<?> f10576p;

    /* renamed from: q  reason: collision with root package name */
    private final t1 f10577q;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10578a;

        /* JADX WARNING: Can't wrap try/catch for region: R(36:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|36) */
        /* JADX WARNING: Code restructure failed: missing block: B:37:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x006c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0078 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0084 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0090 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x009c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x00a8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x00b4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x00c0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                androidx.datastore.preferences.protobuf.WireFormat$FieldType[] r0 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f10578a = r0
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.BOOL     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f10578a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.BYTES     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f10578a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.DOUBLE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f10578a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.FIXED32     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f10578a     // Catch:{ NoSuchFieldError -> 0x003e }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.SFIXED32     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f10578a     // Catch:{ NoSuchFieldError -> 0x0049 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.FIXED64     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f10578a     // Catch:{ NoSuchFieldError -> 0x0054 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.SFIXED64     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f10578a     // Catch:{ NoSuchFieldError -> 0x0060 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.FLOAT     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f10578a     // Catch:{ NoSuchFieldError -> 0x006c }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.ENUM     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f10578a     // Catch:{ NoSuchFieldError -> 0x0078 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.INT32     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f10578a     // Catch:{ NoSuchFieldError -> 0x0084 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.UINT32     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r0 = f10578a     // Catch:{ NoSuchFieldError -> 0x0090 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.INT64     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                int[] r0 = f10578a     // Catch:{ NoSuchFieldError -> 0x009c }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.UINT64     // Catch:{ NoSuchFieldError -> 0x009c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                int[] r0 = f10578a     // Catch:{ NoSuchFieldError -> 0x00a8 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.MESSAGE     // Catch:{ NoSuchFieldError -> 0x00a8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a8 }
                r2 = 14
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00a8 }
            L_0x00a8:
                int[] r0 = f10578a     // Catch:{ NoSuchFieldError -> 0x00b4 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.SINT32     // Catch:{ NoSuchFieldError -> 0x00b4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b4 }
                r2 = 15
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00b4 }
            L_0x00b4:
                int[] r0 = f10578a     // Catch:{ NoSuchFieldError -> 0x00c0 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.SINT64     // Catch:{ NoSuchFieldError -> 0x00c0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c0 }
                r2 = 16
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00c0 }
            L_0x00c0:
                int[] r0 = f10578a     // Catch:{ NoSuchFieldError -> 0x00cc }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.STRING     // Catch:{ NoSuchFieldError -> 0x00cc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00cc }
                r2 = 17
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00cc }
            L_0x00cc:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.b2.a.<clinit>():void");
        }
    }

    private b2(int[] iArr, Object[] objArr, int i10, int i11, y1 y1Var, boolean z10, boolean z11, int[] iArr2, int i12, int i13, i2 i2Var, n1 n1Var, u3<?, ?> u3Var, p0<?> p0Var, t1 t1Var) {
        this.f10561a = iArr;
        this.f10562b = objArr;
        this.f10563c = i10;
        this.f10564d = i11;
        this.f10567g = y1Var instanceof GeneratedMessageLite;
        this.f10568h = z10;
        this.f10566f = p0Var != null && p0Var.e(y1Var);
        this.f10569i = z11;
        this.f10570j = iArr2;
        this.f10571k = i12;
        this.f10572l = i13;
        this.f10573m = i2Var;
        this.f10574n = n1Var;
        this.f10575o = u3Var;
        this.f10576p = p0Var;
        this.f10565e = y1Var;
        this.f10577q = t1Var;
    }

    private static boolean A(int i10) {
        return (i10 & 536870912) != 0;
    }

    private boolean B(T t10, int i10) {
        if (this.f10568h) {
            int s02 = s0(i10);
            long U = U(s02);
            switch (r0(s02)) {
                case 0:
                    return y3.D(t10, U) != 0.0d;
                case 1:
                    return y3.F(t10, U) != 0.0f;
                case 2:
                    return y3.L(t10, U) != 0;
                case 3:
                    return y3.L(t10, U) != 0;
                case 4:
                    return y3.I(t10, U) != 0;
                case 5:
                    return y3.L(t10, U) != 0;
                case 6:
                    return y3.I(t10, U) != 0;
                case 7:
                    return y3.u(t10, U);
                case 8:
                    Object O = y3.O(t10, U);
                    if (O instanceof String) {
                        return !((String) O).isEmpty();
                    }
                    if (O instanceof ByteString) {
                        return !ByteString.EMPTY.equals(O);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    return y3.O(t10, U) != null;
                case 10:
                    return !ByteString.EMPTY.equals(y3.O(t10, U));
                case 11:
                    return y3.I(t10, U) != 0;
                case 12:
                    return y3.I(t10, U) != 0;
                case 13:
                    return y3.I(t10, U) != 0;
                case 14:
                    return y3.L(t10, U) != 0;
                case 15:
                    return y3.I(t10, U) != 0;
                case 16:
                    return y3.L(t10, U) != 0;
                case 17:
                    return y3.O(t10, U) != null;
                default:
                    throw new IllegalArgumentException();
            }
        } else {
            int h02 = h0(i10);
            return (y3.I(t10, (long) (h02 & f10554t)) & (1 << (h02 >>> 20))) != 0;
        }
    }

    private boolean C(T t10, int i10, int i11, int i12) {
        return this.f10568h ? B(t10, i10) : (i11 & i12) != 0;
    }

    private static boolean D(Object obj, int i10, w2 w2Var) {
        return w2Var.c(y3.O(obj, U(i10)));
    }

    private <N> boolean E(Object obj, int i10, int i11) {
        List list = (List) y3.O(obj, U(i10));
        if (list.isEmpty()) {
            return true;
        }
        w2 t10 = t(i11);
        for (int i12 = 0; i12 < list.size(); i12++) {
            if (!t10.c(list.get(i12))) {
                return false;
            }
        }
        return true;
    }

    private boolean F(T t10, int i10, int i11) {
        Map<?, ?> e10 = this.f10577q.e(y3.O(t10, U(i10)));
        if (e10.isEmpty()) {
            return true;
        }
        if (this.f10577q.b(s(i11)).f10790c.getJavaType() != WireFormat.JavaType.MESSAGE) {
            return true;
        }
        w2<?> w2Var = null;
        for (Object next : e10.values()) {
            if (w2Var == null) {
                w2Var = q2.a().i(next.getClass());
            }
            if (!w2Var.c(next)) {
                return false;
            }
        }
        return true;
    }

    private boolean G(T t10, T t11, int i10) {
        long h02 = (long) (h0(i10) & f10554t);
        return y3.I(t10, h02) == y3.I(t11, h02);
    }

    private boolean H(T t10, int i10, int i11) {
        return y3.I(t10, (long) (h0(i11) & f10554t)) == i10;
    }

    private static boolean I(int i10) {
        return (i10 & 268435456) != 0;
    }

    private static List<?> J(Object obj, long j10) {
        return (List) y3.O(obj, j10);
    }

    private static <T> long K(T t10, long j10) {
        return y3.L(t10, j10);
    }

    /*  JADX ERROR: StackOverflow in pass: MarkFinallyVisitor
        jadx.core.utils.exceptions.JadxOverflowException: 
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    private <UT, UB, ET extends androidx.datastore.preferences.protobuf.x0.c<ET>> void L(androidx.datastore.preferences.protobuf.u3<UT, UB> r17, androidx.datastore.preferences.protobuf.p0<ET> r18, T r19, androidx.datastore.preferences.protobuf.v2 r20, androidx.datastore.preferences.protobuf.o0 r21) throws java.io.IOException {
        /*
            r16 = this;
            r8 = r16
            r9 = r17
            r10 = r19
            r0 = r20
            r11 = r21
            r12 = 0
            r13 = r12
            r14 = r13
        L_0x000d:
            int r1 = r20.z()     // Catch:{ all -> 0x056b }
            int r3 = r8.f0(r1)     // Catch:{ all -> 0x056b }
            if (r3 >= 0) goto L_0x008e
            r2 = 2147483647(0x7fffffff, float:NaN)
            if (r1 != r2) goto L_0x0033
            int r0 = r8.f10571k
        L_0x001e:
            int r1 = r8.f10572l
            if (r0 >= r1) goto L_0x002d
            int[] r1 = r8.f10570j
            r1 = r1[r0]
            java.lang.Object r13 = r8.o(r10, r1, r13, r9)
            int r0 = r0 + 1
            goto L_0x001e
        L_0x002d:
            if (r13 == 0) goto L_0x0032
            r9.o(r10, r13)
        L_0x0032:
            return
        L_0x0033:
            boolean r2 = r8.f10566f     // Catch:{ all -> 0x056b }
            if (r2 != 0) goto L_0x003b
            r15 = r18
            r3 = r12
            goto L_0x0044
        L_0x003b:
            androidx.datastore.preferences.protobuf.y1 r2 = r8.f10565e     // Catch:{ all -> 0x056b }
            r15 = r18
            java.lang.Object r1 = r15.b(r11, r2, r1)     // Catch:{ all -> 0x056b }
            r3 = r1
        L_0x0044:
            if (r3 == 0) goto L_0x005c
            if (r14 != 0) goto L_0x004d
            androidx.datastore.preferences.protobuf.x0 r1 = r18.d(r19)     // Catch:{ all -> 0x056b }
            r14 = r1
        L_0x004d:
            r1 = r18
            r2 = r20
            r4 = r21
            r5 = r14
            r6 = r13
            r7 = r17
            java.lang.Object r13 = r1.g(r2, r3, r4, r5, r6, r7)     // Catch:{ all -> 0x056b }
            goto L_0x000d
        L_0x005c:
            boolean r1 = r9.q(r0)     // Catch:{ all -> 0x056b }
            if (r1 == 0) goto L_0x0069
            boolean r1 = r20.D()     // Catch:{ all -> 0x056b }
            if (r1 == 0) goto L_0x0077
            goto L_0x000d
        L_0x0069:
            if (r13 != 0) goto L_0x0070
            java.lang.Object r1 = r9.f(r10)     // Catch:{ all -> 0x056b }
            r13 = r1
        L_0x0070:
            boolean r1 = r9.m(r13, r0)     // Catch:{ all -> 0x056b }
            if (r1 == 0) goto L_0x0077
            goto L_0x000d
        L_0x0077:
            int r0 = r8.f10571k
        L_0x0079:
            int r1 = r8.f10572l
            if (r0 >= r1) goto L_0x0088
            int[] r1 = r8.f10570j
            r1 = r1[r0]
            java.lang.Object r13 = r8.o(r10, r1, r13, r9)
            int r0 = r0 + 1
            goto L_0x0079
        L_0x0088:
            if (r13 == 0) goto L_0x008d
            r9.o(r10, r13)
        L_0x008d:
            return
        L_0x008e:
            r15 = r18
            int r4 = r8.s0(r3)     // Catch:{ all -> 0x056b }
            int r2 = r0(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            switch(r2) {
                case 0: goto L_0x04f9;
                case 1: goto L_0x04ec;
                case 2: goto L_0x04df;
                case 3: goto L_0x04d2;
                case 4: goto L_0x04c5;
                case 5: goto L_0x04b8;
                case 6: goto L_0x04ab;
                case 7: goto L_0x049e;
                case 8: goto L_0x0499;
                case 9: goto L_0x0468;
                case 10: goto L_0x045c;
                case 11: goto L_0x0450;
                case 12: goto L_0x0438;
                case 13: goto L_0x042c;
                case 14: goto L_0x0420;
                case 15: goto L_0x0414;
                case 16: goto L_0x0408;
                case 17: goto L_0x03d1;
                case 18: goto L_0x03c5;
                case 19: goto L_0x03b9;
                case 20: goto L_0x03ad;
                case 21: goto L_0x03a1;
                case 22: goto L_0x0395;
                case 23: goto L_0x0389;
                case 24: goto L_0x037d;
                case 25: goto L_0x0371;
                case 26: goto L_0x036c;
                case 27: goto L_0x035a;
                case 28: goto L_0x034b;
                case 29: goto L_0x033f;
                case 30: goto L_0x032c;
                case 31: goto L_0x0320;
                case 32: goto L_0x0314;
                case 33: goto L_0x0308;
                case 34: goto L_0x02fc;
                case 35: goto L_0x02ed;
                case 36: goto L_0x02de;
                case 37: goto L_0x02cf;
                case 38: goto L_0x02c0;
                case 39: goto L_0x02b1;
                case 40: goto L_0x02a2;
                case 41: goto L_0x0293;
                case 42: goto L_0x0284;
                case 43: goto L_0x0275;
                case 44: goto L_0x025e;
                case 45: goto L_0x024f;
                case 46: goto L_0x0240;
                case 47: goto L_0x0231;
                case 48: goto L_0x0222;
                case 49: goto L_0x020c;
                case 50: goto L_0x01fb;
                case 51: goto L_0x01ea;
                case 52: goto L_0x01d9;
                case 53: goto L_0x01c8;
                case 54: goto L_0x01b7;
                case 55: goto L_0x01a6;
                case 56: goto L_0x0195;
                case 57: goto L_0x0184;
                case 58: goto L_0x0173;
                case 59: goto L_0x016e;
                case 60: goto L_0x0137;
                case 61: goto L_0x012a;
                case 62: goto L_0x011a;
                case 63: goto L_0x00f7;
                case 64: goto L_0x00e7;
                case 65: goto L_0x00d7;
                case 66: goto L_0x00c7;
                case 67: goto L_0x00b7;
                case 68: goto L_0x00a3;
                default: goto L_0x009b;
            }     // Catch:{ InvalidWireTypeException -> 0x0524 }
        L_0x009b:
            if (r13 != 0) goto L_0x0507
            java.lang.Object r1 = r17.n()     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x0506
        L_0x00a3:
            long r4 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.w2 r2 = r8.t(r3)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.lang.Object r2 = r0.L(r2, r11)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.y3.q0(r10, r4, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
        L_0x00b2:
            r8.o0(r10, r1, r3)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x000d
        L_0x00b7:
            long r4 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            long r6 = r20.x()     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.lang.Long r2 = java.lang.Long.valueOf(r6)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.y3.q0(r10, r4, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x00b2
        L_0x00c7:
            long r4 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            int r2 = r20.k()     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.y3.q0(r10, r4, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x00b2
        L_0x00d7:
            long r4 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            long r6 = r20.e()     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.lang.Long r2 = java.lang.Long.valueOf(r6)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.y3.q0(r10, r4, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x00b2
        L_0x00e7:
            long r4 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            int r2 = r20.E()     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.y3.q0(r10, r4, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x00b2
        L_0x00f7:
            int r2 = r20.j()     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.h1$e r5 = r8.r(r3)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            if (r5 == 0) goto L_0x010e
            boolean r5 = r5.a(r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            if (r5 == 0) goto L_0x0108
            goto L_0x010e
        L_0x0108:
            java.lang.Object r13 = androidx.datastore.preferences.protobuf.y2.Q(r1, r2, r13, r9)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x000d
        L_0x010e:
            long r4 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.y3.q0(r10, r4, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x00b2
        L_0x011a:
            long r4 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            int r2 = r20.g()     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.y3.q0(r10, r4, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x00b2
        L_0x012a:
            long r4 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.ByteString r2 = r20.n()     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.y3.q0(r10, r4, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x00b2
        L_0x0137:
            boolean r2 = r8.H(r10, r1, r3)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            if (r2 == 0) goto L_0x015a
            long r5 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.lang.Object r2 = androidx.datastore.preferences.protobuf.y3.O(r10, r5)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.w2 r5 = r8.t(r3)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.lang.Object r5 = r0.J(r5, r11)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.lang.Object r2 = androidx.datastore.preferences.protobuf.h1.v(r2, r5)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            long r4 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.y3.q0(r10, r4, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x00b2
        L_0x015a:
            long r4 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.w2 r2 = r8.t(r3)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.lang.Object r2 = r0.J(r2, r11)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.y3.q0(r10, r4, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            r8.n0(r10, r3)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x00b2
        L_0x016e:
            r8.k0(r10, r4, r0)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x00b2
        L_0x0173:
            long r4 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            boolean r2 = r20.d()     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.y3.q0(r10, r4, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x00b2
        L_0x0184:
            long r4 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            int r2 = r20.t()     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.y3.q0(r10, r4, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x00b2
        L_0x0195:
            long r4 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            long r6 = r20.a()     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.lang.Long r2 = java.lang.Long.valueOf(r6)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.y3.q0(r10, r4, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x00b2
        L_0x01a6:
            long r4 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            int r2 = r20.o()     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.y3.q0(r10, r4, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x00b2
        L_0x01b7:
            long r4 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            long r6 = r20.r()     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.lang.Long r2 = java.lang.Long.valueOf(r6)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.y3.q0(r10, r4, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x00b2
        L_0x01c8:
            long r4 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            long r6 = r20.H()     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.lang.Long r2 = java.lang.Long.valueOf(r6)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.y3.q0(r10, r4, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x00b2
        L_0x01d9:
            long r4 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            float r2 = r20.readFloat()     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.lang.Float r2 = java.lang.Float.valueOf(r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.y3.q0(r10, r4, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x00b2
        L_0x01ea:
            long r4 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            double r6 = r20.readDouble()     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.lang.Double r2 = java.lang.Double.valueOf(r6)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.y3.q0(r10, r4, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x00b2
        L_0x01fb:
            java.lang.Object r4 = r8.s(r3)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            r1 = r16
            r2 = r19
            r5 = r21
            r6 = r20
            r1.M(r2, r3, r4, r5, r6)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x000d
        L_0x020c:
            long r4 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.w2 r6 = r8.t(r3)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            r1 = r16
            r2 = r19
            r3 = r4
            r5 = r20
            r7 = r21
            r1.i0(r2, r3, r5, r6, r7)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x000d
        L_0x0222:
            androidx.datastore.preferences.protobuf.n1 r1 = r8.f10574n     // Catch:{ InvalidWireTypeException -> 0x0524 }
            long r2 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.util.List r1 = r1.e(r10, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
        L_0x022c:
            r0.c(r1)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x000d
        L_0x0231:
            androidx.datastore.preferences.protobuf.n1 r1 = r8.f10574n     // Catch:{ InvalidWireTypeException -> 0x0524 }
            long r2 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.util.List r1 = r1.e(r10, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
        L_0x023b:
            r0.q(r1)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x000d
        L_0x0240:
            androidx.datastore.preferences.protobuf.n1 r1 = r8.f10574n     // Catch:{ InvalidWireTypeException -> 0x0524 }
            long r2 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.util.List r1 = r1.e(r10, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
        L_0x024a:
            r0.u(r1)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x000d
        L_0x024f:
            androidx.datastore.preferences.protobuf.n1 r1 = r8.f10574n     // Catch:{ InvalidWireTypeException -> 0x0524 }
            long r2 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.util.List r1 = r1.e(r10, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
        L_0x0259:
            r0.b(r1)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x000d
        L_0x025e:
            androidx.datastore.preferences.protobuf.n1 r2 = r8.f10574n     // Catch:{ InvalidWireTypeException -> 0x0524 }
            long r4 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.util.List r2 = r2.e(r10, r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            r0.i(r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.h1$e r3 = r8.r(r3)     // Catch:{ InvalidWireTypeException -> 0x0524 }
        L_0x026f:
            java.lang.Object r13 = androidx.datastore.preferences.protobuf.y2.C(r1, r2, r3, r13, r9)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x000d
        L_0x0275:
            androidx.datastore.preferences.protobuf.n1 r1 = r8.f10574n     // Catch:{ InvalidWireTypeException -> 0x0524 }
            long r2 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.util.List r1 = r1.e(r10, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
        L_0x027f:
            r0.s(r1)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x000d
        L_0x0284:
            androidx.datastore.preferences.protobuf.n1 r1 = r8.f10574n     // Catch:{ InvalidWireTypeException -> 0x0524 }
            long r2 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.util.List r1 = r1.e(r10, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
        L_0x028e:
            r0.l(r1)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x000d
        L_0x0293:
            androidx.datastore.preferences.protobuf.n1 r1 = r8.f10574n     // Catch:{ InvalidWireTypeException -> 0x0524 }
            long r2 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.util.List r1 = r1.e(r10, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
        L_0x029d:
            r0.w(r1)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x000d
        L_0x02a2:
            androidx.datastore.preferences.protobuf.n1 r1 = r8.f10574n     // Catch:{ InvalidWireTypeException -> 0x0524 }
            long r2 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.util.List r1 = r1.e(r10, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
        L_0x02ac:
            r0.p(r1)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x000d
        L_0x02b1:
            androidx.datastore.preferences.protobuf.n1 r1 = r8.f10574n     // Catch:{ InvalidWireTypeException -> 0x0524 }
            long r2 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.util.List r1 = r1.e(r10, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
        L_0x02bb:
            r0.v(r1)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x000d
        L_0x02c0:
            androidx.datastore.preferences.protobuf.n1 r1 = r8.f10574n     // Catch:{ InvalidWireTypeException -> 0x0524 }
            long r2 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.util.List r1 = r1.e(r10, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
        L_0x02ca:
            r0.f(r1)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x000d
        L_0x02cf:
            androidx.datastore.preferences.protobuf.n1 r1 = r8.f10574n     // Catch:{ InvalidWireTypeException -> 0x0524 }
            long r2 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.util.List r1 = r1.e(r10, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
        L_0x02d9:
            r0.h(r1)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x000d
        L_0x02de:
            androidx.datastore.preferences.protobuf.n1 r1 = r8.f10574n     // Catch:{ InvalidWireTypeException -> 0x0524 }
            long r2 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.util.List r1 = r1.e(r10, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
        L_0x02e8:
            r0.B(r1)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x000d
        L_0x02ed:
            androidx.datastore.preferences.protobuf.n1 r1 = r8.f10574n     // Catch:{ InvalidWireTypeException -> 0x0524 }
            long r2 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.util.List r1 = r1.e(r10, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
        L_0x02f7:
            r0.G(r1)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x000d
        L_0x02fc:
            androidx.datastore.preferences.protobuf.n1 r1 = r8.f10574n     // Catch:{ InvalidWireTypeException -> 0x0524 }
            long r2 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.util.List r1 = r1.e(r10, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x022c
        L_0x0308:
            androidx.datastore.preferences.protobuf.n1 r1 = r8.f10574n     // Catch:{ InvalidWireTypeException -> 0x0524 }
            long r2 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.util.List r1 = r1.e(r10, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x023b
        L_0x0314:
            androidx.datastore.preferences.protobuf.n1 r1 = r8.f10574n     // Catch:{ InvalidWireTypeException -> 0x0524 }
            long r2 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.util.List r1 = r1.e(r10, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x024a
        L_0x0320:
            androidx.datastore.preferences.protobuf.n1 r1 = r8.f10574n     // Catch:{ InvalidWireTypeException -> 0x0524 }
            long r2 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.util.List r1 = r1.e(r10, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x0259
        L_0x032c:
            androidx.datastore.preferences.protobuf.n1 r2 = r8.f10574n     // Catch:{ InvalidWireTypeException -> 0x0524 }
            long r4 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.util.List r2 = r2.e(r10, r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            r0.i(r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.h1$e r3 = r8.r(r3)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x026f
        L_0x033f:
            androidx.datastore.preferences.protobuf.n1 r1 = r8.f10574n     // Catch:{ InvalidWireTypeException -> 0x0524 }
            long r2 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.util.List r1 = r1.e(r10, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x027f
        L_0x034b:
            androidx.datastore.preferences.protobuf.n1 r1 = r8.f10574n     // Catch:{ InvalidWireTypeException -> 0x0524 }
            long r2 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.util.List r1 = r1.e(r10, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            r0.F(r1)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x000d
        L_0x035a:
            androidx.datastore.preferences.protobuf.w2 r5 = r8.t(r3)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            r1 = r16
            r2 = r19
            r3 = r4
            r4 = r20
            r6 = r21
            r1.j0(r2, r3, r4, r5, r6)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x000d
        L_0x036c:
            r8.l0(r10, r4, r0)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x000d
        L_0x0371:
            androidx.datastore.preferences.protobuf.n1 r1 = r8.f10574n     // Catch:{ InvalidWireTypeException -> 0x0524 }
            long r2 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.util.List r1 = r1.e(r10, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x028e
        L_0x037d:
            androidx.datastore.preferences.protobuf.n1 r1 = r8.f10574n     // Catch:{ InvalidWireTypeException -> 0x0524 }
            long r2 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.util.List r1 = r1.e(r10, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x029d
        L_0x0389:
            androidx.datastore.preferences.protobuf.n1 r1 = r8.f10574n     // Catch:{ InvalidWireTypeException -> 0x0524 }
            long r2 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.util.List r1 = r1.e(r10, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x02ac
        L_0x0395:
            androidx.datastore.preferences.protobuf.n1 r1 = r8.f10574n     // Catch:{ InvalidWireTypeException -> 0x0524 }
            long r2 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.util.List r1 = r1.e(r10, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x02bb
        L_0x03a1:
            androidx.datastore.preferences.protobuf.n1 r1 = r8.f10574n     // Catch:{ InvalidWireTypeException -> 0x0524 }
            long r2 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.util.List r1 = r1.e(r10, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x02ca
        L_0x03ad:
            androidx.datastore.preferences.protobuf.n1 r1 = r8.f10574n     // Catch:{ InvalidWireTypeException -> 0x0524 }
            long r2 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.util.List r1 = r1.e(r10, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x02d9
        L_0x03b9:
            androidx.datastore.preferences.protobuf.n1 r1 = r8.f10574n     // Catch:{ InvalidWireTypeException -> 0x0524 }
            long r2 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.util.List r1 = r1.e(r10, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x02e8
        L_0x03c5:
            androidx.datastore.preferences.protobuf.n1 r1 = r8.f10574n     // Catch:{ InvalidWireTypeException -> 0x0524 }
            long r2 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.util.List r1 = r1.e(r10, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x02f7
        L_0x03d1:
            boolean r1 = r8.B(r10, r3)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            if (r1 == 0) goto L_0x03f4
            long r1 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.lang.Object r1 = androidx.datastore.preferences.protobuf.y3.O(r10, r1)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.w2 r2 = r8.t(r3)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.lang.Object r2 = r0.L(r2, r11)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.lang.Object r1 = androidx.datastore.preferences.protobuf.h1.v(r1, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            long r2 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
        L_0x03ef:
            androidx.datastore.preferences.protobuf.y3.q0(r10, r2, r1)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x000d
        L_0x03f4:
            long r1 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.w2 r4 = r8.t(r3)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.lang.Object r4 = r0.L(r4, r11)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.y3.q0(r10, r1, r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
        L_0x0403:
            r8.n0(r10, r3)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x000d
        L_0x0408:
            long r1 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            long r4 = r20.x()     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.y3.o0(r10, r1, r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x0403
        L_0x0414:
            long r1 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            int r4 = r20.k()     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.y3.l0(r10, r1, r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x0403
        L_0x0420:
            long r1 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            long r4 = r20.e()     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.y3.o0(r10, r1, r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x0403
        L_0x042c:
            long r1 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            int r4 = r20.E()     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.y3.l0(r10, r1, r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x0403
        L_0x0438:
            int r2 = r20.j()     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.h1$e r5 = r8.r(r3)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            if (r5 == 0) goto L_0x0448
            boolean r5 = r5.a(r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            if (r5 == 0) goto L_0x0108
        L_0x0448:
            long r4 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.y3.l0(r10, r4, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x0403
        L_0x0450:
            long r1 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            int r4 = r20.g()     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.y3.l0(r10, r1, r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x0403
        L_0x045c:
            long r1 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.ByteString r4 = r20.n()     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.y3.q0(r10, r1, r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x0403
        L_0x0468:
            boolean r1 = r8.B(r10, r3)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            if (r1 == 0) goto L_0x0488
            long r1 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.lang.Object r1 = androidx.datastore.preferences.protobuf.y3.O(r10, r1)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.w2 r2 = r8.t(r3)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.lang.Object r2 = r0.J(r2, r11)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.lang.Object r1 = androidx.datastore.preferences.protobuf.h1.v(r1, r2)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            long r2 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x03ef
        L_0x0488:
            long r1 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.w2 r4 = r8.t(r3)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            java.lang.Object r4 = r0.J(r4, r11)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.y3.q0(r10, r1, r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x0403
        L_0x0499:
            r8.k0(r10, r4, r0)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x0403
        L_0x049e:
            long r1 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            boolean r4 = r20.d()     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.y3.X(r10, r1, r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x0403
        L_0x04ab:
            long r1 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            int r4 = r20.t()     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.y3.l0(r10, r1, r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x0403
        L_0x04b8:
            long r1 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            long r4 = r20.a()     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.y3.o0(r10, r1, r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x0403
        L_0x04c5:
            long r1 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            int r4 = r20.o()     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.y3.l0(r10, r1, r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x0403
        L_0x04d2:
            long r1 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            long r4 = r20.r()     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.y3.o0(r10, r1, r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x0403
        L_0x04df:
            long r1 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            long r4 = r20.H()     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.y3.o0(r10, r1, r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x0403
        L_0x04ec:
            long r1 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            float r4 = r20.readFloat()     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.y3.i0(r10, r1, r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x0403
        L_0x04f9:
            long r1 = U(r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            double r4 = r20.readDouble()     // Catch:{ InvalidWireTypeException -> 0x0524 }
            androidx.datastore.preferences.protobuf.y3.g0(r10, r1, r4)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            goto L_0x0403
        L_0x0506:
            r13 = r1
        L_0x0507:
            boolean r1 = r9.m(r13, r0)     // Catch:{ InvalidWireTypeException -> 0x0524 }
            if (r1 != 0) goto L_0x000d
            int r0 = r8.f10571k
        L_0x050f:
            int r1 = r8.f10572l
            if (r0 >= r1) goto L_0x051e
            int[] r1 = r8.f10570j
            r1 = r1[r0]
            java.lang.Object r13 = r8.o(r10, r1, r13, r9)
            int r0 = r0 + 1
            goto L_0x050f
        L_0x051e:
            if (r13 == 0) goto L_0x0523
            r9.o(r10, r13)
        L_0x0523:
            return
        L_0x0524:
            boolean r1 = r9.q(r0)     // Catch:{ all -> 0x056b }
            if (r1 == 0) goto L_0x0547
            boolean r1 = r20.D()     // Catch:{ all -> 0x056b }
            if (r1 != 0) goto L_0x000d
            int r0 = r8.f10571k
        L_0x0532:
            int r1 = r8.f10572l
            if (r0 >= r1) goto L_0x0541
            int[] r1 = r8.f10570j
            r1 = r1[r0]
            java.lang.Object r13 = r8.o(r10, r1, r13, r9)
            int r0 = r0 + 1
            goto L_0x0532
        L_0x0541:
            if (r13 == 0) goto L_0x0546
            r9.o(r10, r13)
        L_0x0546:
            return
        L_0x0547:
            if (r13 != 0) goto L_0x054e
            java.lang.Object r1 = r9.f(r10)     // Catch:{ all -> 0x056b }
            r13 = r1
        L_0x054e:
            boolean r1 = r9.m(r13, r0)     // Catch:{ all -> 0x056b }
            if (r1 != 0) goto L_0x000d
            int r0 = r8.f10571k
        L_0x0556:
            int r1 = r8.f10572l
            if (r0 >= r1) goto L_0x0565
            int[] r1 = r8.f10570j
            r1 = r1[r0]
            java.lang.Object r13 = r8.o(r10, r1, r13, r9)
            int r0 = r0 + 1
            goto L_0x0556
        L_0x0565:
            if (r13 == 0) goto L_0x056a
            r9.o(r10, r13)
        L_0x056a:
            return
        L_0x056b:
            r0 = move-exception
            int r1 = r8.f10571k
        L_0x056e:
            int r2 = r8.f10572l
            if (r1 >= r2) goto L_0x057d
            int[] r2 = r8.f10570j
            r2 = r2[r1]
            java.lang.Object r13 = r8.o(r10, r2, r13, r9)
            int r1 = r1 + 1
            goto L_0x056e
        L_0x057d:
            if (r13 == 0) goto L_0x0582
            r9.o(r10, r13)
        L_0x0582:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.b2.L(androidx.datastore.preferences.protobuf.u3, androidx.datastore.preferences.protobuf.p0, java.lang.Object, androidx.datastore.preferences.protobuf.v2, androidx.datastore.preferences.protobuf.o0):void");
    }

    private final <K, V> void M(Object obj, int i10, Object obj2, o0 o0Var, v2 v2Var) throws IOException {
        long U = U(s0(i10));
        Object O = y3.O(obj, U);
        if (O == null) {
            O = this.f10577q.d(obj2);
            y3.q0(obj, U, O);
        } else if (this.f10577q.h(O)) {
            Object d10 = this.f10577q.d(obj2);
            this.f10577q.a(d10, O);
            y3.q0(obj, U, d10);
            O = d10;
        }
        v2Var.Q(this.f10577q.c(O), this.f10577q.b(obj2), o0Var);
    }

    private void N(T t10, T t11, int i10) {
        long U = U(s0(i10));
        if (B(t11, i10)) {
            Object O = y3.O(t10, U);
            Object O2 = y3.O(t11, U);
            if (O != null && O2 != null) {
                O2 = h1.v(O, O2);
            } else if (O2 == null) {
                return;
            }
            y3.q0(t10, U, O2);
            n0(t10, i10);
        }
    }

    private void O(T t10, T t11, int i10) {
        int s02 = s0(i10);
        int T = T(i10);
        long U = U(s02);
        if (H(t11, T, i10)) {
            Object O = y3.O(t10, U);
            Object O2 = y3.O(t11, U);
            if (O != null && O2 != null) {
                O2 = h1.v(O, O2);
            } else if (O2 == null) {
                return;
            }
            y3.q0(t10, U, O2);
            o0(t10, T, i10);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x007f, code lost:
        androidx.datastore.preferences.protobuf.y3.q0(r6, r1, androidx.datastore.preferences.protobuf.y3.O(r7, r1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00a9, code lost:
        androidx.datastore.preferences.protobuf.y3.l0(r6, r1, androidx.datastore.preferences.protobuf.y3.I(r7, r1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00be, code lost:
        androidx.datastore.preferences.protobuf.y3.o0(r6, r1, androidx.datastore.preferences.protobuf.y3.L(r7, r1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00e1, code lost:
        n0(r6, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0027, code lost:
        androidx.datastore.preferences.protobuf.y3.q0(r6, r1, androidx.datastore.preferences.protobuf.y3.O(r7, r1));
        o0(r6, r3, r8);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void P(T r6, T r7, int r8) {
        /*
            r5 = this;
            int r0 = r5.s0(r8)
            long r1 = U(r0)
            int r3 = r5.T(r8)
            int r0 = r0(r0)
            switch(r0) {
                case 0: goto L_0x00d4;
                case 1: goto L_0x00c6;
                case 2: goto L_0x00b8;
                case 3: goto L_0x00b1;
                case 4: goto L_0x00a3;
                case 5: goto L_0x009c;
                case 6: goto L_0x0095;
                case 7: goto L_0x0087;
                case 8: goto L_0x0079;
                case 9: goto L_0x0074;
                case 10: goto L_0x006d;
                case 11: goto L_0x0066;
                case 12: goto L_0x005f;
                case 13: goto L_0x0058;
                case 14: goto L_0x0050;
                case 15: goto L_0x0049;
                case 16: goto L_0x0041;
                case 17: goto L_0x0074;
                case 18: goto L_0x003a;
                case 19: goto L_0x003a;
                case 20: goto L_0x003a;
                case 21: goto L_0x003a;
                case 22: goto L_0x003a;
                case 23: goto L_0x003a;
                case 24: goto L_0x003a;
                case 25: goto L_0x003a;
                case 26: goto L_0x003a;
                case 27: goto L_0x003a;
                case 28: goto L_0x003a;
                case 29: goto L_0x003a;
                case 30: goto L_0x003a;
                case 31: goto L_0x003a;
                case 32: goto L_0x003a;
                case 33: goto L_0x003a;
                case 34: goto L_0x003a;
                case 35: goto L_0x003a;
                case 36: goto L_0x003a;
                case 37: goto L_0x003a;
                case 38: goto L_0x003a;
                case 39: goto L_0x003a;
                case 40: goto L_0x003a;
                case 41: goto L_0x003a;
                case 42: goto L_0x003a;
                case 43: goto L_0x003a;
                case 44: goto L_0x003a;
                case 45: goto L_0x003a;
                case 46: goto L_0x003a;
                case 47: goto L_0x003a;
                case 48: goto L_0x003a;
                case 49: goto L_0x003a;
                case 50: goto L_0x0033;
                case 51: goto L_0x0021;
                case 52: goto L_0x0021;
                case 53: goto L_0x0021;
                case 54: goto L_0x0021;
                case 55: goto L_0x0021;
                case 56: goto L_0x0021;
                case 57: goto L_0x0021;
                case 58: goto L_0x0021;
                case 59: goto L_0x0021;
                case 60: goto L_0x001c;
                case 61: goto L_0x0015;
                case 62: goto L_0x0015;
                case 63: goto L_0x0015;
                case 64: goto L_0x0015;
                case 65: goto L_0x0015;
                case 66: goto L_0x0015;
                case 67: goto L_0x0015;
                case 68: goto L_0x001c;
                default: goto L_0x0013;
            }
        L_0x0013:
            goto L_0x00e4
        L_0x0015:
            boolean r0 = r5.H(r7, r3, r8)
            if (r0 == 0) goto L_0x00e4
            goto L_0x0027
        L_0x001c:
            r5.O(r6, r7, r8)
            goto L_0x00e4
        L_0x0021:
            boolean r0 = r5.H(r7, r3, r8)
            if (r0 == 0) goto L_0x00e4
        L_0x0027:
            java.lang.Object r7 = androidx.datastore.preferences.protobuf.y3.O(r7, r1)
            androidx.datastore.preferences.protobuf.y3.q0(r6, r1, r7)
            r5.o0(r6, r3, r8)
            goto L_0x00e4
        L_0x0033:
            androidx.datastore.preferences.protobuf.t1 r8 = r5.f10577q
            androidx.datastore.preferences.protobuf.y2.I(r8, r6, r7, r1)
            goto L_0x00e4
        L_0x003a:
            androidx.datastore.preferences.protobuf.n1 r8 = r5.f10574n
            r8.d(r6, r7, r1)
            goto L_0x00e4
        L_0x0041:
            boolean r0 = r5.B(r7, r8)
            if (r0 == 0) goto L_0x00e4
            goto L_0x00be
        L_0x0049:
            boolean r0 = r5.B(r7, r8)
            if (r0 == 0) goto L_0x00e4
            goto L_0x0065
        L_0x0050:
            boolean r0 = r5.B(r7, r8)
            if (r0 == 0) goto L_0x00e4
            goto L_0x00be
        L_0x0058:
            boolean r0 = r5.B(r7, r8)
            if (r0 == 0) goto L_0x00e4
            goto L_0x0065
        L_0x005f:
            boolean r0 = r5.B(r7, r8)
            if (r0 == 0) goto L_0x00e4
        L_0x0065:
            goto L_0x00a9
        L_0x0066:
            boolean r0 = r5.B(r7, r8)
            if (r0 == 0) goto L_0x00e4
            goto L_0x00a9
        L_0x006d:
            boolean r0 = r5.B(r7, r8)
            if (r0 == 0) goto L_0x00e4
            goto L_0x007f
        L_0x0074:
            r5.N(r6, r7, r8)
            goto L_0x00e4
        L_0x0079:
            boolean r0 = r5.B(r7, r8)
            if (r0 == 0) goto L_0x00e4
        L_0x007f:
            java.lang.Object r7 = androidx.datastore.preferences.protobuf.y3.O(r7, r1)
            androidx.datastore.preferences.protobuf.y3.q0(r6, r1, r7)
            goto L_0x00e1
        L_0x0087:
            boolean r0 = r5.B(r7, r8)
            if (r0 == 0) goto L_0x00e4
            boolean r7 = androidx.datastore.preferences.protobuf.y3.u(r7, r1)
            androidx.datastore.preferences.protobuf.y3.X(r6, r1, r7)
            goto L_0x00e1
        L_0x0095:
            boolean r0 = r5.B(r7, r8)
            if (r0 == 0) goto L_0x00e4
            goto L_0x00a9
        L_0x009c:
            boolean r0 = r5.B(r7, r8)
            if (r0 == 0) goto L_0x00e4
            goto L_0x00be
        L_0x00a3:
            boolean r0 = r5.B(r7, r8)
            if (r0 == 0) goto L_0x00e4
        L_0x00a9:
            int r7 = androidx.datastore.preferences.protobuf.y3.I(r7, r1)
            androidx.datastore.preferences.protobuf.y3.l0(r6, r1, r7)
            goto L_0x00e1
        L_0x00b1:
            boolean r0 = r5.B(r7, r8)
            if (r0 == 0) goto L_0x00e4
            goto L_0x00be
        L_0x00b8:
            boolean r0 = r5.B(r7, r8)
            if (r0 == 0) goto L_0x00e4
        L_0x00be:
            long r3 = androidx.datastore.preferences.protobuf.y3.L(r7, r1)
            androidx.datastore.preferences.protobuf.y3.o0(r6, r1, r3)
            goto L_0x00e1
        L_0x00c6:
            boolean r0 = r5.B(r7, r8)
            if (r0 == 0) goto L_0x00e4
            float r7 = androidx.datastore.preferences.protobuf.y3.F(r7, r1)
            androidx.datastore.preferences.protobuf.y3.i0(r6, r1, r7)
            goto L_0x00e1
        L_0x00d4:
            boolean r0 = r5.B(r7, r8)
            if (r0 == 0) goto L_0x00e4
            double r3 = androidx.datastore.preferences.protobuf.y3.D(r7, r1)
            androidx.datastore.preferences.protobuf.y3.g0(r6, r1, r3)
        L_0x00e1:
            r5.n0(r6, r8)
        L_0x00e4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.b2.P(java.lang.Object, java.lang.Object, int):void");
    }

    static <T> b2<T> Q(Class<T> cls, w1 w1Var, i2 i2Var, n1 n1Var, u3<?, ?> u3Var, p0<?> p0Var, t1 t1Var) {
        return w1Var instanceof u2 ? S((u2) w1Var, i2Var, n1Var, u3Var, p0Var, t1Var) : R((i3) w1Var, i2Var, n1Var, u3Var, p0Var, t1Var);
    }

    static <T> b2<T> R(i3 i3Var, i2 i2Var, n1 n1Var, u3<?, ?> u3Var, p0<?> p0Var, t1 t1Var) {
        int i10;
        int i11;
        int i12;
        boolean z10 = i3Var.g() == ProtoSyntax.PROTO3;
        s0[] d10 = i3Var.d();
        if (d10.length == 0) {
            i11 = 0;
            i10 = 0;
        } else {
            i11 = d10[0].u();
            i10 = d10[d10.length - 1].u();
        }
        int length = d10.length;
        int[] iArr = new int[(length * 3)];
        Object[] objArr = new Object[(length * 2)];
        int i13 = 0;
        int i14 = 0;
        for (s0 s0Var : d10) {
            if (s0Var.C() == FieldType.MAP) {
                i13++;
            } else if (s0Var.C().id() >= 18 && s0Var.C().id() <= 49) {
                i14++;
            }
        }
        int[] iArr2 = null;
        int[] iArr3 = i13 > 0 ? new int[i13] : null;
        if (i14 > 0) {
            iArr2 = new int[i14];
        }
        int[] c10 = i3Var.c();
        if (c10 == null) {
            c10 = f10558x;
        }
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        while (i15 < d10.length) {
            s0 s0Var2 = d10[i15];
            int u10 = s0Var2.u();
            q0(s0Var2, iArr, i16, z10, objArr);
            if (i17 < c10.length && c10[i17] == u10) {
                c10[i17] = i16;
                i17++;
            }
            if (s0Var2.C() == FieldType.MAP) {
                iArr3[i18] = i16;
                i18++;
            } else if (s0Var2.C().id() >= 18 && s0Var2.C().id() <= 49) {
                i12 = i16;
                iArr2[i19] = (int) y3.W(s0Var2.t());
                i19++;
                i15++;
                i16 = i12 + 3;
            }
            i12 = i16;
            i15++;
            i16 = i12 + 3;
        }
        if (iArr3 == null) {
            iArr3 = f10558x;
        }
        if (iArr2 == null) {
            iArr2 = f10558x;
        }
        int[] iArr4 = new int[(c10.length + iArr3.length + iArr2.length)];
        System.arraycopy(c10, 0, iArr4, 0, c10.length);
        System.arraycopy(iArr3, 0, iArr4, c10.length, iArr3.length);
        System.arraycopy(iArr2, 0, iArr4, c10.length + iArr3.length, iArr2.length);
        return new b2(iArr, objArr, i11, i10, i3Var.b(), z10, true, iArr4, c10.length, c10.length + iArr3.length, i2Var, n1Var, u3Var, p0Var, t1Var);
    }

    /* JADX WARNING: Removed duplicated region for block: B:121:0x0277  */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x027a  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x0292  */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x0295  */
    /* JADX WARNING: Removed duplicated region for block: B:157:0x033c  */
    /* JADX WARNING: Removed duplicated region for block: B:172:0x0391  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static <T> androidx.datastore.preferences.protobuf.b2<T> S(androidx.datastore.preferences.protobuf.u2 r36, androidx.datastore.preferences.protobuf.i2 r37, androidx.datastore.preferences.protobuf.n1 r38, androidx.datastore.preferences.protobuf.u3<?, ?> r39, androidx.datastore.preferences.protobuf.p0<?> r40, androidx.datastore.preferences.protobuf.t1 r41) {
        /*
            androidx.datastore.preferences.protobuf.ProtoSyntax r0 = r36.g()
            androidx.datastore.preferences.protobuf.ProtoSyntax r1 = androidx.datastore.preferences.protobuf.ProtoSyntax.PROTO3
            r2 = 0
            if (r0 != r1) goto L_0x000b
            r10 = 1
            goto L_0x000c
        L_0x000b:
            r10 = r2
        L_0x000c:
            java.lang.String r0 = r36.d()
            int r1 = r0.length()
            char r4 = r0.charAt(r2)
            r6 = 55296(0xd800, float:7.7486E-41)
            if (r4 < r6) goto L_0x0035
            r4 = r4 & 8191(0x1fff, float:1.1478E-41)
            r7 = 1
            r8 = 13
        L_0x0022:
            int r9 = r7 + 1
            char r7 = r0.charAt(r7)
            if (r7 < r6) goto L_0x0032
            r7 = r7 & 8191(0x1fff, float:1.1478E-41)
            int r7 = r7 << r8
            r4 = r4 | r7
            int r8 = r8 + 13
            r7 = r9
            goto L_0x0022
        L_0x0032:
            int r7 = r7 << r8
            r4 = r4 | r7
            goto L_0x0036
        L_0x0035:
            r9 = 1
        L_0x0036:
            int r7 = r9 + 1
            char r8 = r0.charAt(r9)
            if (r8 < r6) goto L_0x0055
            r8 = r8 & 8191(0x1fff, float:1.1478E-41)
            r9 = 13
        L_0x0042:
            int r11 = r7 + 1
            char r7 = r0.charAt(r7)
            if (r7 < r6) goto L_0x0052
            r7 = r7 & 8191(0x1fff, float:1.1478E-41)
            int r7 = r7 << r9
            r8 = r8 | r7
            int r9 = r9 + 13
            r7 = r11
            goto L_0x0042
        L_0x0052:
            int r7 = r7 << r9
            r8 = r8 | r7
            r7 = r11
        L_0x0055:
            if (r8 != 0) goto L_0x0062
            int[] r8 = f10558x
            r9 = r2
            r11 = r9
            r12 = r11
            r14 = r12
            r15 = r14
            r13 = r8
            r8 = r15
            goto L_0x0177
        L_0x0062:
            int r8 = r7 + 1
            char r7 = r0.charAt(r7)
            if (r7 < r6) goto L_0x0081
            r7 = r7 & 8191(0x1fff, float:1.1478E-41)
            r9 = 13
        L_0x006e:
            int r11 = r8 + 1
            char r8 = r0.charAt(r8)
            if (r8 < r6) goto L_0x007e
            r8 = r8 & 8191(0x1fff, float:1.1478E-41)
            int r8 = r8 << r9
            r7 = r7 | r8
            int r9 = r9 + 13
            r8 = r11
            goto L_0x006e
        L_0x007e:
            int r8 = r8 << r9
            r7 = r7 | r8
            r8 = r11
        L_0x0081:
            int r9 = r8 + 1
            char r8 = r0.charAt(r8)
            if (r8 < r6) goto L_0x00a0
            r8 = r8 & 8191(0x1fff, float:1.1478E-41)
            r11 = 13
        L_0x008d:
            int r12 = r9 + 1
            char r9 = r0.charAt(r9)
            if (r9 < r6) goto L_0x009d
            r9 = r9 & 8191(0x1fff, float:1.1478E-41)
            int r9 = r9 << r11
            r8 = r8 | r9
            int r11 = r11 + 13
            r9 = r12
            goto L_0x008d
        L_0x009d:
            int r9 = r9 << r11
            r8 = r8 | r9
            r9 = r12
        L_0x00a0:
            int r11 = r9 + 1
            char r9 = r0.charAt(r9)
            if (r9 < r6) goto L_0x00bf
            r9 = r9 & 8191(0x1fff, float:1.1478E-41)
            r12 = 13
        L_0x00ac:
            int r13 = r11 + 1
            char r11 = r0.charAt(r11)
            if (r11 < r6) goto L_0x00bc
            r11 = r11 & 8191(0x1fff, float:1.1478E-41)
            int r11 = r11 << r12
            r9 = r9 | r11
            int r12 = r12 + 13
            r11 = r13
            goto L_0x00ac
        L_0x00bc:
            int r11 = r11 << r12
            r9 = r9 | r11
            r11 = r13
        L_0x00bf:
            int r12 = r11 + 1
            char r11 = r0.charAt(r11)
            if (r11 < r6) goto L_0x00de
            r11 = r11 & 8191(0x1fff, float:1.1478E-41)
            r13 = 13
        L_0x00cb:
            int r14 = r12 + 1
            char r12 = r0.charAt(r12)
            if (r12 < r6) goto L_0x00db
            r12 = r12 & 8191(0x1fff, float:1.1478E-41)
            int r12 = r12 << r13
            r11 = r11 | r12
            int r13 = r13 + 13
            r12 = r14
            goto L_0x00cb
        L_0x00db:
            int r12 = r12 << r13
            r11 = r11 | r12
            r12 = r14
        L_0x00de:
            int r13 = r12 + 1
            char r12 = r0.charAt(r12)
            if (r12 < r6) goto L_0x00fd
            r12 = r12 & 8191(0x1fff, float:1.1478E-41)
            r14 = 13
        L_0x00ea:
            int r15 = r13 + 1
            char r13 = r0.charAt(r13)
            if (r13 < r6) goto L_0x00fa
            r13 = r13 & 8191(0x1fff, float:1.1478E-41)
            int r13 = r13 << r14
            r12 = r12 | r13
            int r14 = r14 + 13
            r13 = r15
            goto L_0x00ea
        L_0x00fa:
            int r13 = r13 << r14
            r12 = r12 | r13
            r13 = r15
        L_0x00fd:
            int r14 = r13 + 1
            char r13 = r0.charAt(r13)
            if (r13 < r6) goto L_0x011e
            r13 = r13 & 8191(0x1fff, float:1.1478E-41)
            r15 = 13
        L_0x0109:
            int r16 = r14 + 1
            char r14 = r0.charAt(r14)
            if (r14 < r6) goto L_0x011a
            r14 = r14 & 8191(0x1fff, float:1.1478E-41)
            int r14 = r14 << r15
            r13 = r13 | r14
            int r15 = r15 + 13
            r14 = r16
            goto L_0x0109
        L_0x011a:
            int r14 = r14 << r15
            r13 = r13 | r14
            r14 = r16
        L_0x011e:
            int r15 = r14 + 1
            char r14 = r0.charAt(r14)
            if (r14 < r6) goto L_0x0141
            r14 = r14 & 8191(0x1fff, float:1.1478E-41)
            r16 = 13
        L_0x012a:
            int r17 = r15 + 1
            char r15 = r0.charAt(r15)
            if (r15 < r6) goto L_0x013c
            r15 = r15 & 8191(0x1fff, float:1.1478E-41)
            int r15 = r15 << r16
            r14 = r14 | r15
            int r16 = r16 + 13
            r15 = r17
            goto L_0x012a
        L_0x013c:
            int r15 = r15 << r16
            r14 = r14 | r15
            r15 = r17
        L_0x0141:
            int r16 = r15 + 1
            char r15 = r0.charAt(r15)
            if (r15 < r6) goto L_0x0166
            r15 = r15 & 8191(0x1fff, float:1.1478E-41)
            r2 = r16
            r16 = 13
        L_0x014f:
            int r18 = r2 + 1
            char r2 = r0.charAt(r2)
            if (r2 < r6) goto L_0x0161
            r2 = r2 & 8191(0x1fff, float:1.1478E-41)
            int r2 = r2 << r16
            r15 = r15 | r2
            int r16 = r16 + 13
            r2 = r18
            goto L_0x014f
        L_0x0161:
            int r2 = r2 << r16
            r15 = r15 | r2
            r16 = r18
        L_0x0166:
            int r2 = r15 + r13
            int r2 = r2 + r14
            int[] r2 = new int[r2]
            int r14 = r7 * 2
            int r14 = r14 + r8
            r8 = r7
            r7 = r16
            r35 = r13
            r13 = r2
            r2 = r9
            r9 = r35
        L_0x0177:
            sun.misc.Unsafe r5 = f10560z
            java.lang.Object[] r18 = r36.c()
            androidx.datastore.preferences.protobuf.y1 r19 = r36.b()
            java.lang.Class r3 = r19.getClass()
            int r6 = r12 * 3
            int[] r6 = new int[r6]
            int r12 = r12 * 2
            java.lang.Object[] r12 = new java.lang.Object[r12]
            int r21 = r15 + r9
            r23 = r15
            r24 = r21
            r9 = 0
            r22 = 0
        L_0x0196:
            if (r7 >= r1) goto L_0x03e9
            int r25 = r7 + 1
            char r7 = r0.charAt(r7)
            r26 = r1
            r1 = 55296(0xd800, float:7.7486E-41)
            if (r7 < r1) goto L_0x01ca
            r7 = r7 & 8191(0x1fff, float:1.1478E-41)
            r1 = r25
            r25 = 13
        L_0x01ab:
            int r27 = r1 + 1
            char r1 = r0.charAt(r1)
            r28 = r15
            r15 = 55296(0xd800, float:7.7486E-41)
            if (r1 < r15) goto L_0x01c4
            r1 = r1 & 8191(0x1fff, float:1.1478E-41)
            int r1 = r1 << r25
            r7 = r7 | r1
            int r25 = r25 + 13
            r1 = r27
            r15 = r28
            goto L_0x01ab
        L_0x01c4:
            int r1 = r1 << r25
            r7 = r7 | r1
            r1 = r27
            goto L_0x01ce
        L_0x01ca:
            r28 = r15
            r1 = r25
        L_0x01ce:
            int r15 = r1 + 1
            char r1 = r0.charAt(r1)
            r25 = r15
            r15 = 55296(0xd800, float:7.7486E-41)
            if (r1 < r15) goto L_0x0200
            r1 = r1 & 8191(0x1fff, float:1.1478E-41)
            r15 = r25
            r25 = 13
        L_0x01e1:
            int r27 = r15 + 1
            char r15 = r0.charAt(r15)
            r29 = r10
            r10 = 55296(0xd800, float:7.7486E-41)
            if (r15 < r10) goto L_0x01fa
            r10 = r15 & 8191(0x1fff, float:1.1478E-41)
            int r10 = r10 << r25
            r1 = r1 | r10
            int r25 = r25 + 13
            r15 = r27
            r10 = r29
            goto L_0x01e1
        L_0x01fa:
            int r10 = r15 << r25
            r1 = r1 | r10
            r15 = r27
            goto L_0x0204
        L_0x0200:
            r29 = r10
            r15 = r25
        L_0x0204:
            r10 = r1 & 255(0xff, float:3.57E-43)
            r25 = r11
            r11 = r1 & 1024(0x400, float:1.435E-42)
            if (r11 == 0) goto L_0x0211
            int r11 = r9 + 1
            r13[r9] = r22
            r9 = r11
        L_0x0211:
            r11 = 51
            r31 = r9
            if (r10 < r11) goto L_0x02b0
            int r11 = r15 + 1
            char r15 = r0.charAt(r15)
            r9 = 55296(0xd800, float:7.7486E-41)
            if (r15 < r9) goto L_0x0240
            r15 = r15 & 8191(0x1fff, float:1.1478E-41)
            r33 = 13
        L_0x0226:
            int r34 = r11 + 1
            char r11 = r0.charAt(r11)
            if (r11 < r9) goto L_0x023b
            r9 = r11 & 8191(0x1fff, float:1.1478E-41)
            int r9 = r9 << r33
            r15 = r15 | r9
            int r33 = r33 + 13
            r11 = r34
            r9 = 55296(0xd800, float:7.7486E-41)
            goto L_0x0226
        L_0x023b:
            int r9 = r11 << r33
            r15 = r15 | r9
            r11 = r34
        L_0x0240:
            int r9 = r10 + -51
            r33 = r11
            r11 = 9
            if (r9 == r11) goto L_0x0262
            r11 = 17
            if (r9 != r11) goto L_0x024d
            goto L_0x0262
        L_0x024d:
            r11 = 12
            if (r9 != r11) goto L_0x026f
            r9 = r4 & 1
            r11 = 1
            if (r9 != r11) goto L_0x026f
            int r9 = r22 / 3
            int r9 = r9 * 2
            int r9 = r9 + r11
            int r11 = r14 + 1
            r14 = r18[r14]
            r12[r9] = r14
            goto L_0x026e
        L_0x0262:
            int r9 = r22 / 3
            int r9 = r9 * 2
            r11 = 1
            int r9 = r9 + r11
            int r11 = r14 + 1
            r14 = r18[r14]
            r12[r9] = r14
        L_0x026e:
            r14 = r11
        L_0x026f:
            int r15 = r15 * 2
            r9 = r18[r15]
            boolean r11 = r9 instanceof java.lang.reflect.Field
            if (r11 == 0) goto L_0x027a
            java.lang.reflect.Field r9 = (java.lang.reflect.Field) r9
            goto L_0x0282
        L_0x027a:
            java.lang.String r9 = (java.lang.String) r9
            java.lang.reflect.Field r9 = m0(r3, r9)
            r18[r15] = r9
        L_0x0282:
            r11 = r6
            r34 = r7
            long r6 = r5.objectFieldOffset(r9)
            int r6 = (int) r6
            int r15 = r15 + 1
            r7 = r18[r15]
            boolean r9 = r7 instanceof java.lang.reflect.Field
            if (r9 == 0) goto L_0x0295
            java.lang.reflect.Field r7 = (java.lang.reflect.Field) r7
            goto L_0x029d
        L_0x0295:
            java.lang.String r7 = (java.lang.String) r7
            java.lang.reflect.Field r7 = m0(r3, r7)
            r18[r15] = r7
        L_0x029d:
            r9 = r6
            long r6 = r5.objectFieldOffset(r7)
            int r6 = (int) r6
            r32 = r0
            r19 = r3
            r0 = r4
            r3 = r6
            r6 = r9
            r9 = r10
            r7 = r33
            r15 = 0
            goto L_0x03ae
        L_0x02b0:
            r11 = r6
            r34 = r7
            int r6 = r14 + 1
            r7 = r18[r14]
            java.lang.String r7 = (java.lang.String) r7
            java.lang.reflect.Field r7 = m0(r3, r7)
            r9 = 49
            r14 = 9
            if (r10 == r14) goto L_0x0325
            r14 = 17
            if (r10 != r14) goto L_0x02c8
            goto L_0x0325
        L_0x02c8:
            r14 = 27
            if (r10 == r14) goto L_0x0315
            if (r10 != r9) goto L_0x02cf
            goto L_0x0315
        L_0x02cf:
            r14 = 12
            if (r10 == r14) goto L_0x0304
            r14 = 30
            if (r10 == r14) goto L_0x0304
            r14 = 44
            if (r10 != r14) goto L_0x02dc
            goto L_0x0304
        L_0x02dc:
            r14 = 50
            if (r10 != r14) goto L_0x0302
            int r14 = r23 + 1
            r13[r23] = r22
            int r23 = r22 / 3
            int r23 = r23 * 2
            int r27 = r6 + 1
            r6 = r18[r6]
            r12[r23] = r6
            r6 = r1 & 2048(0x800, float:2.87E-42)
            if (r6 == 0) goto L_0x02fd
            int r23 = r23 + 1
            int r6 = r27 + 1
            r27 = r18[r27]
            r12[r23] = r27
            r23 = r14
            goto L_0x0331
        L_0x02fd:
            r23 = r14
            r6 = r27
            goto L_0x0331
        L_0x0302:
            r9 = 1
            goto L_0x0331
        L_0x0304:
            r14 = r4 & 1
            r9 = 1
            if (r14 != r9) goto L_0x0331
            int r14 = r22 / 3
            int r14 = r14 * 2
            int r14 = r14 + r9
            int r20 = r6 + 1
            r6 = r18[r6]
            r12[r14] = r6
            goto L_0x0321
        L_0x0315:
            r9 = 1
            int r14 = r22 / 3
            int r14 = r14 * 2
            int r14 = r14 + r9
            int r20 = r6 + 1
            r6 = r18[r6]
            r12[r14] = r6
        L_0x0321:
            r14 = r10
            r6 = r20
            goto L_0x0332
        L_0x0325:
            r9 = 1
            int r14 = r22 / 3
            int r14 = r14 * 2
            int r14 = r14 + r9
            java.lang.Class r20 = r7.getType()
            r12[r14] = r20
        L_0x0331:
            r14 = r10
        L_0x0332:
            long r9 = r5.objectFieldOffset(r7)
            int r7 = (int) r9
            r9 = r4 & 1
            r10 = 1
            if (r9 != r10) goto L_0x0391
            r9 = r14
            r14 = 17
            if (r9 > r14) goto L_0x038b
            int r14 = r15 + 1
            char r15 = r0.charAt(r15)
            r10 = 55296(0xd800, float:7.7486E-41)
            if (r15 < r10) goto L_0x0367
            r15 = r15 & 8191(0x1fff, float:1.1478E-41)
            r19 = 13
        L_0x0350:
            int r30 = r14 + 1
            char r14 = r0.charAt(r14)
            if (r14 < r10) goto L_0x0362
            r14 = r14 & 8191(0x1fff, float:1.1478E-41)
            int r14 = r14 << r19
            r15 = r15 | r14
            int r19 = r19 + 13
            r14 = r30
            goto L_0x0350
        L_0x0362:
            int r14 = r14 << r19
            r15 = r15 | r14
            r14 = r30
        L_0x0367:
            int r19 = r8 * 2
            int r30 = r15 / 32
            int r19 = r19 + r30
            r10 = r18[r19]
            r32 = r0
            boolean r0 = r10 instanceof java.lang.reflect.Field
            if (r0 == 0) goto L_0x0378
            java.lang.reflect.Field r10 = (java.lang.reflect.Field) r10
            goto L_0x0380
        L_0x0378:
            java.lang.String r10 = (java.lang.String) r10
            java.lang.reflect.Field r10 = m0(r3, r10)
            r18[r19] = r10
        L_0x0380:
            r19 = r3
            r0 = r4
            long r3 = r5.objectFieldOffset(r10)
            int r3 = (int) r3
            int r15 = r15 % 32
            goto L_0x039a
        L_0x038b:
            r32 = r0
            r19 = r3
            r0 = r4
            goto L_0x0397
        L_0x0391:
            r32 = r0
            r19 = r3
            r0 = r4
            r9 = r14
        L_0x0397:
            r14 = r15
            r3 = 0
            r15 = 0
        L_0x039a:
            r4 = 18
            if (r9 < r4) goto L_0x03a8
            r4 = 49
            if (r9 > r4) goto L_0x03a8
            int r4 = r24 + 1
            r13[r24] = r7
            r24 = r4
        L_0x03a8:
            r35 = r14
            r14 = r6
            r6 = r7
            r7 = r35
        L_0x03ae:
            int r4 = r22 + 1
            r11[r22] = r34
            int r10 = r4 + 1
            r22 = r0
            r0 = r1 & 512(0x200, float:7.175E-43)
            if (r0 == 0) goto L_0x03bd
            r0 = 536870912(0x20000000, float:1.0842022E-19)
            goto L_0x03be
        L_0x03bd:
            r0 = 0
        L_0x03be:
            r1 = r1 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L_0x03c5
            r1 = 268435456(0x10000000, float:2.5243549E-29)
            goto L_0x03c6
        L_0x03c5:
            r1 = 0
        L_0x03c6:
            r0 = r0 | r1
            int r1 = r9 << 20
            r0 = r0 | r1
            r0 = r0 | r6
            r11[r4] = r0
            int r0 = r10 + 1
            int r1 = r15 << 20
            r1 = r1 | r3
            r11[r10] = r1
            r6 = r11
            r3 = r19
            r4 = r22
            r11 = r25
            r1 = r26
            r15 = r28
            r10 = r29
            r9 = r31
            r22 = r0
            r0 = r32
            goto L_0x0196
        L_0x03e9:
            r29 = r10
            r25 = r11
            r28 = r15
            r11 = r6
            androidx.datastore.preferences.protobuf.b2 r0 = new androidx.datastore.preferences.protobuf.b2
            androidx.datastore.preferences.protobuf.y1 r9 = r36.b()
            r1 = 0
            r4 = r0
            r5 = r11
            r6 = r12
            r7 = r2
            r8 = r25
            r11 = r1
            r12 = r13
            r13 = r28
            r14 = r21
            r15 = r37
            r16 = r38
            r17 = r39
            r18 = r40
            r19 = r41
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.b2.S(androidx.datastore.preferences.protobuf.u2, androidx.datastore.preferences.protobuf.i2, androidx.datastore.preferences.protobuf.n1, androidx.datastore.preferences.protobuf.u3, androidx.datastore.preferences.protobuf.p0, androidx.datastore.preferences.protobuf.t1):androidx.datastore.preferences.protobuf.b2");
    }

    private int T(int i10) {
        return this.f10561a[i10];
    }

    private static long U(int i10) {
        return (long) (i10 & f10554t);
    }

    private static <T> boolean V(T t10, long j10) {
        return ((Boolean) y3.O(t10, j10)).booleanValue();
    }

    private static <T> double W(T t10, long j10) {
        return ((Double) y3.O(t10, j10)).doubleValue();
    }

    private static <T> float X(T t10, long j10) {
        return ((Float) y3.O(t10, j10)).floatValue();
    }

    private static <T> int Y(T t10, long j10) {
        return ((Integer) y3.O(t10, j10)).intValue();
    }

    private static <T> long Z(T t10, long j10) {
        return ((Long) y3.O(t10, j10)).longValue();
    }

    private <K, V> int a0(T t10, byte[] bArr, int i10, int i11, int i12, long j10, l.b bVar) throws IOException {
        T t11 = t10;
        long j11 = j10;
        Unsafe unsafe = f10560z;
        int i13 = i12;
        Object s10 = s(i12);
        Object object = unsafe.getObject(t10, j11);
        if (this.f10577q.h(object)) {
            Object d10 = this.f10577q.d(s10);
            this.f10577q.a(d10, object);
            unsafe.putObject(t10, j11, d10);
            object = d10;
        }
        return k(bArr, i10, i11, this.f10577q.b(s10), this.f10577q.c(object), bVar);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0134, code lost:
        r3 = java.lang.Integer.valueOf(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0141, code lost:
        r3 = java.lang.Long.valueOf(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0145, code lost:
        r12.putObject(r1, r9, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x0153, code lost:
        r12.putObject(r1, r9, r2);
        r2 = r4 + 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x0164, code lost:
        r12.putObject(r1, r9, r2);
        r2 = r4 + 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0169, code lost:
        r12.putInt(r1, r13, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:?, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:?, code lost:
        return r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int b0(T r17, byte[] r18, int r19, int r20, int r21, int r22, int r23, int r24, int r25, long r26, int r28, androidx.datastore.preferences.protobuf.l.b r29) throws java.io.IOException {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r3 = r18
            r4 = r19
            r2 = r21
            r8 = r22
            r5 = r23
            r9 = r26
            r6 = r28
            r11 = r29
            sun.misc.Unsafe r12 = f10560z
            int[] r7 = r0.f10561a
            int r13 = r6 + 2
            r7 = r7[r13]
            r13 = 1048575(0xfffff, float:1.469367E-39)
            r7 = r7 & r13
            long r13 = (long) r7
            r7 = 5
            r15 = 2
            switch(r25) {
                case 51: goto L_0x0159;
                case 52: goto L_0x0149;
                case 53: goto L_0x0139;
                case 54: goto L_0x0139;
                case 55: goto L_0x012c;
                case 56: goto L_0x0120;
                case 57: goto L_0x0115;
                case 58: goto L_0x00ff;
                case 59: goto L_0x00d1;
                case 60: goto L_0x00ad;
                case 61: goto L_0x00a3;
                case 62: goto L_0x012c;
                case 63: goto L_0x0074;
                case 64: goto L_0x0115;
                case 65: goto L_0x0120;
                case 66: goto L_0x0066;
                case 67: goto L_0x0058;
                case 68: goto L_0x0028;
                default: goto L_0x0026;
            }
        L_0x0026:
            goto L_0x016d
        L_0x0028:
            r7 = 3
            if (r5 != r7) goto L_0x016d
            r2 = r2 & -8
            r7 = r2 | 4
            androidx.datastore.preferences.protobuf.w2 r2 = r0.t(r6)
            r3 = r18
            r4 = r19
            r5 = r20
            r6 = r7
            r7 = r29
            int r2 = androidx.datastore.preferences.protobuf.l.n(r2, r3, r4, r5, r6, r7)
            int r3 = r12.getInt(r1, r13)
            if (r3 != r8) goto L_0x004b
            java.lang.Object r15 = r12.getObject(r1, r9)
            goto L_0x004c
        L_0x004b:
            r15 = 0
        L_0x004c:
            java.lang.Object r3 = r11.f10663c
            if (r15 != 0) goto L_0x0052
            goto L_0x0145
        L_0x0052:
            java.lang.Object r3 = androidx.datastore.preferences.protobuf.h1.v(r15, r3)
            goto L_0x0145
        L_0x0058:
            if (r5 != 0) goto L_0x016d
            int r2 = androidx.datastore.preferences.protobuf.l.L(r3, r4, r11)
            long r3 = r11.f10662b
            long r3 = androidx.datastore.preferences.protobuf.w.c(r3)
            goto L_0x0141
        L_0x0066:
            if (r5 != 0) goto L_0x016d
            int r2 = androidx.datastore.preferences.protobuf.l.I(r3, r4, r11)
            int r3 = r11.f10661a
            int r3 = androidx.datastore.preferences.protobuf.w.b(r3)
            goto L_0x0134
        L_0x0074:
            if (r5 != 0) goto L_0x016d
            int r3 = androidx.datastore.preferences.protobuf.l.I(r3, r4, r11)
            int r4 = r11.f10661a
            androidx.datastore.preferences.protobuf.h1$e r5 = r0.r(r6)
            if (r5 == 0) goto L_0x0096
            boolean r5 = r5.a(r4)
            if (r5 == 0) goto L_0x0089
            goto L_0x0096
        L_0x0089:
            androidx.datastore.preferences.protobuf.v3 r1 = u(r17)
            long r4 = (long) r4
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            r1.r(r2, r4)
            goto L_0x00a0
        L_0x0096:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            r12.putObject(r1, r9, r2)
            r12.putInt(r1, r13, r8)
        L_0x00a0:
            r2 = r3
            goto L_0x016e
        L_0x00a3:
            if (r5 != r15) goto L_0x016d
            int r2 = androidx.datastore.preferences.protobuf.l.b(r3, r4, r11)
            java.lang.Object r3 = r11.f10663c
            goto L_0x0145
        L_0x00ad:
            if (r5 != r15) goto L_0x016d
            androidx.datastore.preferences.protobuf.w2 r2 = r0.t(r6)
            r5 = r20
            int r2 = androidx.datastore.preferences.protobuf.l.p(r2, r3, r4, r5, r11)
            int r3 = r12.getInt(r1, r13)
            if (r3 != r8) goto L_0x00c4
            java.lang.Object r15 = r12.getObject(r1, r9)
            goto L_0x00c5
        L_0x00c4:
            r15 = 0
        L_0x00c5:
            java.lang.Object r3 = r11.f10663c
            if (r15 != 0) goto L_0x00cb
            goto L_0x0145
        L_0x00cb:
            java.lang.Object r3 = androidx.datastore.preferences.protobuf.h1.v(r15, r3)
            goto L_0x0145
        L_0x00d1:
            if (r5 != r15) goto L_0x016d
            int r2 = androidx.datastore.preferences.protobuf.l.I(r3, r4, r11)
            int r4 = r11.f10661a
            if (r4 != 0) goto L_0x00de
            java.lang.String r3 = ""
            goto L_0x0145
        L_0x00de:
            r5 = 536870912(0x20000000, float:1.0842022E-19)
            r5 = r24 & r5
            if (r5 == 0) goto L_0x00f2
            int r5 = r2 + r4
            boolean r5 = androidx.datastore.preferences.protobuf.Utf8.u(r3, r2, r5)
            if (r5 == 0) goto L_0x00ed
            goto L_0x00f2
        L_0x00ed:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r1 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.invalidUtf8()
            throw r1
        L_0x00f2:
            java.lang.String r5 = new java.lang.String
            java.nio.charset.Charset r6 = androidx.datastore.preferences.protobuf.h1.f10605a
            r5.<init>(r3, r2, r4, r6)
            r12.putObject(r1, r9, r5)
            int r2 = r2 + r4
            goto L_0x0169
        L_0x00ff:
            if (r5 != 0) goto L_0x016d
            int r2 = androidx.datastore.preferences.protobuf.l.L(r3, r4, r11)
            long r3 = r11.f10662b
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L_0x010f
            r15 = 1
            goto L_0x0110
        L_0x010f:
            r15 = 0
        L_0x0110:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r15)
            goto L_0x0145
        L_0x0115:
            if (r5 != r7) goto L_0x016d
            int r2 = androidx.datastore.preferences.protobuf.l.h(r18, r19)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L_0x0153
        L_0x0120:
            r2 = 1
            if (r5 != r2) goto L_0x016d
            long r2 = androidx.datastore.preferences.protobuf.l.j(r18, r19)
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            goto L_0x0164
        L_0x012c:
            if (r5 != 0) goto L_0x016d
            int r2 = androidx.datastore.preferences.protobuf.l.I(r3, r4, r11)
            int r3 = r11.f10661a
        L_0x0134:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto L_0x0145
        L_0x0139:
            if (r5 != 0) goto L_0x016d
            int r2 = androidx.datastore.preferences.protobuf.l.L(r3, r4, r11)
            long r3 = r11.f10662b
        L_0x0141:
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
        L_0x0145:
            r12.putObject(r1, r9, r3)
            goto L_0x0169
        L_0x0149:
            if (r5 != r7) goto L_0x016d
            float r2 = androidx.datastore.preferences.protobuf.l.l(r18, r19)
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
        L_0x0153:
            r12.putObject(r1, r9, r2)
            int r2 = r4 + 4
            goto L_0x0169
        L_0x0159:
            r2 = 1
            if (r5 != r2) goto L_0x016d
            double r2 = androidx.datastore.preferences.protobuf.l.d(r18, r19)
            java.lang.Double r2 = java.lang.Double.valueOf(r2)
        L_0x0164:
            r12.putObject(r1, r9, r2)
            int r2 = r4 + 8
        L_0x0169:
            r12.putInt(r1, r13, r8)
            goto L_0x016e
        L_0x016d:
            r2 = r4
        L_0x016e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.b2.b0(java.lang.Object, byte[], int, int, int, int, int, int, int, long, int, androidx.datastore.preferences.protobuf.l$b):int");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v7, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v4, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v2, resolved type: byte} */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x008b, code lost:
        if (r6 == 0) goto L_0x0105;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0096, code lost:
        r1 = r11.f10663c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0098, code lost:
        r9.putObject(r14, r2, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00ed, code lost:
        r2 = r4;
        r1 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0103, code lost:
        if (r6 == 0) goto L_0x0105;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0105, code lost:
        r0 = androidx.datastore.preferences.protobuf.l.I(r12, r8, r11);
        r1 = r11.f10661a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x010b, code lost:
        r9.putInt(r14, r2, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x011c, code lost:
        r0.putLong(r1, r2, r4);
        r0 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x013b, code lost:
        r0 = r8 + 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x013d, code lost:
        r1 = r7;
        r2 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x0142, code lost:
        r24 = r7;
        r15 = r8;
        r18 = r9;
        r19 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x01c4, code lost:
        if (r0 != r15) goto L_0x0223;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x01f2, code lost:
        if (r0 != r15) goto L_0x0223;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x020f, code lost:
        if (r0 != r15) goto L_0x0223;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int d0(T r28, byte[] r29, int r30, int r31, androidx.datastore.preferences.protobuf.l.b r32) throws java.io.IOException {
        /*
            r27 = this;
            r15 = r27
            r14 = r28
            r12 = r29
            r13 = r31
            r11 = r32
            sun.misc.Unsafe r9 = f10560z
            r10 = -1
            r16 = 0
            r0 = r30
            r1 = r10
            r2 = r16
        L_0x0014:
            if (r0 >= r13) goto L_0x0237
            int r3 = r0 + 1
            byte r0 = r12[r0]
            if (r0 >= 0) goto L_0x0026
            int r0 = androidx.datastore.preferences.protobuf.l.H(r0, r12, r3, r11)
            int r3 = r11.f10661a
            r8 = r0
            r17 = r3
            goto L_0x0029
        L_0x0026:
            r17 = r0
            r8 = r3
        L_0x0029:
            int r7 = r17 >>> 3
            r6 = r17 & 7
            if (r7 <= r1) goto L_0x0036
            int r2 = r2 / 3
            int r0 = r15.g0(r7, r2)
            goto L_0x003a
        L_0x0036:
            int r0 = r15.f0(r7)
        L_0x003a:
            r4 = r0
            if (r4 != r10) goto L_0x0048
            r24 = r7
            r2 = r8
            r18 = r9
            r26 = r10
            r19 = r16
            goto L_0x0213
        L_0x0048:
            int[] r0 = r15.f10561a
            int r1 = r4 + 1
            r5 = r0[r1]
            int r3 = r0(r5)
            long r1 = U(r5)
            r0 = 17
            r10 = 2
            if (r3 > r0) goto L_0x014a
            r0 = 1
            switch(r3) {
                case 0: goto L_0x0130;
                case 1: goto L_0x0121;
                case 2: goto L_0x010f;
                case 3: goto L_0x010f;
                case 4: goto L_0x0101;
                case 5: goto L_0x00f1;
                case 6: goto L_0x00e0;
                case 7: goto L_0x00c9;
                case 8: goto L_0x00b7;
                case 9: goto L_0x009c;
                case 10: goto L_0x008f;
                case 11: goto L_0x0101;
                case 12: goto L_0x0089;
                case 13: goto L_0x00e0;
                case 14: goto L_0x00f1;
                case 15: goto L_0x0079;
                case 16: goto L_0x0061;
                default: goto L_0x005f;
            }
        L_0x005f:
            goto L_0x0186
        L_0x0061:
            if (r6 != 0) goto L_0x0186
            int r6 = androidx.datastore.preferences.protobuf.l.L(r12, r8, r11)
            r19 = r1
            long r0 = r11.f10662b
            long r21 = androidx.datastore.preferences.protobuf.w.c(r0)
            r0 = r9
            r2 = r19
            r1 = r28
            r10 = r4
            r4 = r21
            goto L_0x011c
        L_0x0079:
            r2 = r1
            r10 = r4
            if (r6 != 0) goto L_0x0142
            int r0 = androidx.datastore.preferences.protobuf.l.I(r12, r8, r11)
            int r1 = r11.f10661a
            int r1 = androidx.datastore.preferences.protobuf.w.b(r1)
            goto L_0x010b
        L_0x0089:
            r2 = r1
            r10 = r4
            if (r6 != 0) goto L_0x0142
            goto L_0x0105
        L_0x008f:
            r2 = r1
            if (r6 != r10) goto L_0x0186
            int r0 = androidx.datastore.preferences.protobuf.l.b(r12, r8, r11)
        L_0x0096:
            java.lang.Object r1 = r11.f10663c
        L_0x0098:
            r9.putObject(r14, r2, r1)
            goto L_0x00ed
        L_0x009c:
            r2 = r1
            if (r6 != r10) goto L_0x0186
            androidx.datastore.preferences.protobuf.w2 r0 = r15.t(r4)
            int r0 = androidx.datastore.preferences.protobuf.l.p(r0, r12, r8, r13, r11)
            java.lang.Object r1 = r9.getObject(r14, r2)
            if (r1 != 0) goto L_0x00b0
            java.lang.Object r1 = r11.f10663c
            goto L_0x0098
        L_0x00b0:
            java.lang.Object r5 = r11.f10663c
            java.lang.Object r1 = androidx.datastore.preferences.protobuf.h1.v(r1, r5)
            goto L_0x0098
        L_0x00b7:
            r2 = r1
            if (r6 != r10) goto L_0x0186
            r0 = 536870912(0x20000000, float:1.0842022E-19)
            r0 = r0 & r5
            if (r0 != 0) goto L_0x00c4
            int r0 = androidx.datastore.preferences.protobuf.l.C(r12, r8, r11)
            goto L_0x0096
        L_0x00c4:
            int r0 = androidx.datastore.preferences.protobuf.l.F(r12, r8, r11)
            goto L_0x0096
        L_0x00c9:
            r2 = r1
            if (r6 != 0) goto L_0x0186
            int r1 = androidx.datastore.preferences.protobuf.l.L(r12, r8, r11)
            long r5 = r11.f10662b
            r19 = 0
            int r5 = (r5 > r19 ? 1 : (r5 == r19 ? 0 : -1))
            if (r5 == 0) goto L_0x00d9
            goto L_0x00db
        L_0x00d9:
            r0 = r16
        L_0x00db:
            androidx.datastore.preferences.protobuf.y3.X(r14, r2, r0)
            r0 = r1
            goto L_0x00ed
        L_0x00e0:
            r2 = r1
            r0 = 5
            if (r6 != r0) goto L_0x0186
            int r0 = androidx.datastore.preferences.protobuf.l.h(r12, r8)
            r9.putInt(r14, r2, r0)
            int r0 = r8 + 4
        L_0x00ed:
            r2 = r4
            r1 = r7
            goto L_0x013f
        L_0x00f1:
            r2 = r1
            if (r6 != r0) goto L_0x0186
            long r5 = androidx.datastore.preferences.protobuf.l.j(r12, r8)
            r0 = r9
            r1 = r28
            r10 = r4
            r4 = r5
            r0.putLong(r1, r2, r4)
            goto L_0x013b
        L_0x0101:
            r2 = r1
            r10 = r4
            if (r6 != 0) goto L_0x0142
        L_0x0105:
            int r0 = androidx.datastore.preferences.protobuf.l.I(r12, r8, r11)
            int r1 = r11.f10661a
        L_0x010b:
            r9.putInt(r14, r2, r1)
            goto L_0x013d
        L_0x010f:
            r2 = r1
            r10 = r4
            if (r6 != 0) goto L_0x0142
            int r6 = androidx.datastore.preferences.protobuf.l.L(r12, r8, r11)
            long r4 = r11.f10662b
            r0 = r9
            r1 = r28
        L_0x011c:
            r0.putLong(r1, r2, r4)
            r0 = r6
            goto L_0x013d
        L_0x0121:
            r2 = r1
            r10 = r4
            r0 = 5
            if (r6 != r0) goto L_0x0142
            float r0 = androidx.datastore.preferences.protobuf.l.l(r12, r8)
            androidx.datastore.preferences.protobuf.y3.i0(r14, r2, r0)
            int r0 = r8 + 4
            goto L_0x013d
        L_0x0130:
            r2 = r1
            r10 = r4
            if (r6 != r0) goto L_0x0142
            double r0 = androidx.datastore.preferences.protobuf.l.d(r12, r8)
            androidx.datastore.preferences.protobuf.y3.g0(r14, r2, r0)
        L_0x013b:
            int r0 = r8 + 8
        L_0x013d:
            r1 = r7
            r2 = r10
        L_0x013f:
            r10 = -1
            goto L_0x0014
        L_0x0142:
            r24 = r7
            r15 = r8
            r18 = r9
            r19 = r10
            goto L_0x018d
        L_0x014a:
            r0 = 27
            if (r3 != r0) goto L_0x0191
            if (r6 != r10) goto L_0x0186
            java.lang.Object r0 = r9.getObject(r14, r1)
            androidx.datastore.preferences.protobuf.h1$k r0 = (androidx.datastore.preferences.protobuf.h1.k) r0
            boolean r3 = r0.F()
            if (r3 != 0) goto L_0x016e
            int r3 = r0.size()
            if (r3 != 0) goto L_0x0165
            r3 = 10
            goto L_0x0167
        L_0x0165:
            int r3 = r3 * 2
        L_0x0167:
            androidx.datastore.preferences.protobuf.h1$k r0 = r0.a(r3)
            r9.putObject(r14, r1, r0)
        L_0x016e:
            r5 = r0
            androidx.datastore.preferences.protobuf.w2 r0 = r15.t(r4)
            r1 = r17
            r2 = r29
            r3 = r8
            r19 = r4
            r4 = r31
            r6 = r32
            int r0 = androidx.datastore.preferences.protobuf.l.q(r0, r1, r2, r3, r4, r5, r6)
            r1 = r7
            r2 = r19
            goto L_0x013f
        L_0x0186:
            r19 = r4
            r24 = r7
            r15 = r8
            r18 = r9
        L_0x018d:
            r26 = -1
            goto L_0x01f5
        L_0x0191:
            r19 = r4
            r0 = 49
            if (r3 > r0) goto L_0x01c8
            long r4 = (long) r5
            r0 = r27
            r20 = r1
            r1 = r28
            r2 = r29
            r10 = r3
            r3 = r8
            r22 = r4
            r4 = r31
            r5 = r17
            r30 = r6
            r6 = r7
            r24 = r7
            r7 = r30
            r15 = r8
            r8 = r19
            r18 = r9
            r25 = r10
            r26 = -1
            r9 = r22
            r11 = r25
            r12 = r20
            r14 = r32
            int r0 = r0.e0(r1, r2, r3, r4, r5, r6, r7, r8, r9, r11, r12, r14)
            if (r0 == r15) goto L_0x0212
        L_0x01c6:
            goto L_0x0223
        L_0x01c8:
            r20 = r1
            r25 = r3
            r30 = r6
            r24 = r7
            r15 = r8
            r18 = r9
            r26 = -1
            r0 = 50
            r9 = r25
            r7 = r30
            if (r9 != r0) goto L_0x01f7
            if (r7 != r10) goto L_0x01f5
            r0 = r27
            r1 = r28
            r2 = r29
            r3 = r15
            r4 = r31
            r5 = r19
            r6 = r20
            r8 = r32
            int r0 = r0.a0(r1, r2, r3, r4, r5, r6, r8)
            if (r0 == r15) goto L_0x0212
            goto L_0x01c6
        L_0x01f5:
            r2 = r15
            goto L_0x0213
        L_0x01f7:
            r0 = r27
            r1 = r28
            r2 = r29
            r3 = r15
            r4 = r31
            r8 = r5
            r5 = r17
            r6 = r24
            r10 = r20
            r12 = r19
            r13 = r32
            int r0 = r0.b0(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r13)
            if (r0 == r15) goto L_0x0212
            goto L_0x01c6
        L_0x0212:
            r2 = r0
        L_0x0213:
            androidx.datastore.preferences.protobuf.v3 r4 = u(r28)
            r0 = r17
            r1 = r29
            r3 = r31
            r5 = r32
            int r0 = androidx.datastore.preferences.protobuf.l.G(r0, r1, r2, r3, r4, r5)
        L_0x0223:
            r15 = r27
            r14 = r28
            r12 = r29
            r13 = r31
            r11 = r32
            r9 = r18
            r2 = r19
            r1 = r24
            r10 = r26
            goto L_0x0014
        L_0x0237:
            r1 = r13
            if (r0 != r1) goto L_0x023b
            return r0
        L_0x023b:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r0 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.parseFailure()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.b2.d0(java.lang.Object, byte[], int, int, androidx.datastore.preferences.protobuf.l$b):int");
    }

    private int e0(T t10, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, long j10, int i16, long j11, l.b bVar) throws IOException {
        int i17;
        T t11 = t10;
        byte[] bArr2 = bArr;
        int i18 = i10;
        int i19 = i14;
        int i20 = i15;
        long j12 = j11;
        l.b bVar2 = bVar;
        Unsafe unsafe = f10560z;
        h1.k kVar = (h1.k) unsafe.getObject(t10, j12);
        if (!kVar.F()) {
            int size = kVar.size();
            kVar = kVar.a(size == 0 ? 10 : size * 2);
            unsafe.putObject(t10, j12, kVar);
        }
        switch (i16) {
            case 18:
            case 35:
                if (i19 == 2) {
                    return l.s(bArr, i18, kVar, bVar2);
                }
                if (i19 == 1) {
                    return l.e(i12, bArr, i10, i11, kVar, bVar);
                }
                break;
            case 19:
            case 36:
                if (i19 == 2) {
                    return l.v(bArr, i18, kVar, bVar2);
                }
                if (i19 == 5) {
                    return l.m(i12, bArr, i10, i11, kVar, bVar);
                }
                break;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i19 == 2) {
                    return l.z(bArr, i18, kVar, bVar2);
                }
                if (i19 == 0) {
                    return l.M(i12, bArr, i10, i11, kVar, bVar);
                }
                break;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i19 == 2) {
                    return l.y(bArr, i18, kVar, bVar2);
                }
                if (i19 == 0) {
                    return l.J(i12, bArr, i10, i11, kVar, bVar);
                }
                break;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i19 == 2) {
                    return l.u(bArr, i18, kVar, bVar2);
                }
                if (i19 == 1) {
                    return l.k(i12, bArr, i10, i11, kVar, bVar);
                }
                break;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i19 == 2) {
                    return l.t(bArr, i18, kVar, bVar2);
                }
                if (i19 == 5) {
                    return l.i(i12, bArr, i10, i11, kVar, bVar);
                }
                break;
            case 25:
            case 42:
                if (i19 == 2) {
                    return l.r(bArr, i18, kVar, bVar2);
                }
                if (i19 == 0) {
                    return l.a(i12, bArr, i10, i11, kVar, bVar);
                }
                break;
            case 26:
                if (i19 == 2) {
                    int i21 = ((j10 & 536870912) > 0 ? 1 : ((j10 & 536870912) == 0 ? 0 : -1));
                    byte[] bArr3 = bArr;
                    int i22 = i10;
                    int i23 = i11;
                    h1.k kVar2 = kVar;
                    l.b bVar3 = bVar;
                    return i21 == 0 ? l.D(i12, bArr3, i22, i23, kVar2, bVar3) : l.E(i12, bArr3, i22, i23, kVar2, bVar3);
                }
                break;
            case 27:
                if (i19 == 2) {
                    return l.q(t(i20), i12, bArr, i10, i11, kVar, bVar);
                }
                break;
            case 28:
                if (i19 == 2) {
                    return l.c(i12, bArr, i10, i11, kVar, bVar);
                }
                break;
            case 30:
            case 44:
                if (i19 == 2) {
                    i17 = l.y(bArr, i18, kVar, bVar2);
                } else if (i19 == 0) {
                    i17 = l.J(i12, bArr, i10, i11, kVar, bVar);
                }
                GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) t11;
                v3 v3Var = generatedMessageLite.unknownFields;
                if (v3Var == v3.e()) {
                    v3Var = null;
                }
                v3 v3Var2 = (v3) y2.C(i13, kVar, r(i20), v3Var, this.f10575o);
                if (v3Var2 != null) {
                    generatedMessageLite.unknownFields = v3Var2;
                }
                return i17;
            case 33:
            case 47:
                if (i19 == 2) {
                    return l.w(bArr, i18, kVar, bVar2);
                }
                if (i19 == 0) {
                    return l.A(i12, bArr, i10, i11, kVar, bVar);
                }
                break;
            case 34:
            case 48:
                if (i19 == 2) {
                    return l.x(bArr, i18, kVar, bVar2);
                }
                if (i19 == 0) {
                    return l.B(i12, bArr, i10, i11, kVar, bVar);
                }
                break;
            case 49:
                if (i19 == 3) {
                    return l.o(t(i20), i12, bArr, i10, i11, kVar, bVar);
                }
                break;
        }
        return i18;
    }

    private int f0(int i10) {
        if (i10 < this.f10563c || i10 > this.f10564d) {
            return -1;
        }
        return p0(i10, 0);
    }

    private int g0(int i10, int i11) {
        if (i10 < this.f10563c || i10 > this.f10564d) {
            return -1;
        }
        return p0(i10, i11);
    }

    private int h0(int i10) {
        return this.f10561a[i10 + 2];
    }

    private boolean i(T t10, T t11, int i10) {
        return B(t10, i10) == B(t11, i10);
    }

    private <E> void i0(Object obj, long j10, v2 v2Var, w2<E> w2Var, o0 o0Var) throws IOException {
        v2Var.R(this.f10574n.e(obj, j10), w2Var, o0Var);
    }

    private static <T> boolean j(T t10, long j10) {
        return y3.u(t10, j10);
    }

    private <E> void j0(Object obj, int i10, v2 v2Var, w2<E> w2Var, o0 o0Var) throws IOException {
        v2Var.K(this.f10574n.e(obj, U(i10)), w2Var, o0Var);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v16, resolved type: byte} */
    /* JADX WARNING: Incorrect type for immutable var: ssa=byte, code=int, for r0v6, types: [byte, int] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private <K, V> int k(byte[] r15, int r16, int r17, androidx.datastore.preferences.protobuf.s1.b<K, V> r18, java.util.Map<K, V> r19, androidx.datastore.preferences.protobuf.l.b r20) throws java.io.IOException {
        /*
            r14 = this;
            r7 = r15
            r8 = r17
            r9 = r18
            r0 = r16
            r10 = r20
            int r0 = androidx.datastore.preferences.protobuf.l.I(r15, r0, r10)
            int r1 = r10.f10661a
            if (r1 < 0) goto L_0x0081
            int r2 = r8 - r0
            if (r1 > r2) goto L_0x0081
            int r11 = r0 + r1
            K r1 = r9.f10789b
            V r2 = r9.f10791d
            r12 = r1
            r13 = r2
        L_0x001d:
            if (r0 >= r11) goto L_0x0074
            int r1 = r0 + 1
            byte r0 = r7[r0]
            if (r0 >= 0) goto L_0x002e
            int r0 = androidx.datastore.preferences.protobuf.l.H(r0, r15, r1, r10)
            int r1 = r10.f10661a
            r2 = r0
            r0 = r1
            goto L_0x002f
        L_0x002e:
            r2 = r1
        L_0x002f:
            int r1 = r0 >>> 3
            r3 = r0 & 7
            r4 = 1
            if (r1 == r4) goto L_0x0057
            r4 = 2
            if (r1 == r4) goto L_0x003a
            goto L_0x006f
        L_0x003a:
            androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = r9.f10790c
            int r1 = r1.getWireType()
            if (r3 != r1) goto L_0x006f
            androidx.datastore.preferences.protobuf.WireFormat$FieldType r4 = r9.f10790c
            V r0 = r9.f10791d
            java.lang.Class r5 = r0.getClass()
            r0 = r14
            r1 = r15
            r3 = r17
            r6 = r20
            int r0 = r0.l(r1, r2, r3, r4, r5, r6)
            java.lang.Object r13 = r10.f10663c
            goto L_0x001d
        L_0x0057:
            androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = r9.f10788a
            int r1 = r1.getWireType()
            if (r3 != r1) goto L_0x006f
            androidx.datastore.preferences.protobuf.WireFormat$FieldType r4 = r9.f10788a
            r5 = 0
            r0 = r14
            r1 = r15
            r3 = r17
            r6 = r20
            int r0 = r0.l(r1, r2, r3, r4, r5, r6)
            java.lang.Object r12 = r10.f10663c
            goto L_0x001d
        L_0x006f:
            int r0 = androidx.datastore.preferences.protobuf.l.N(r0, r15, r2, r8, r10)
            goto L_0x001d
        L_0x0074:
            if (r0 != r11) goto L_0x007c
            r0 = r19
            r0.put(r12, r13)
            return r11
        L_0x007c:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r0 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.parseFailure()
            throw r0
        L_0x0081:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r0 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.truncatedMessage()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.b2.k(byte[], int, int, androidx.datastore.preferences.protobuf.s1$b, java.util.Map, androidx.datastore.preferences.protobuf.l$b):int");
    }

    private void k0(Object obj, int i10, v2 v2Var) throws IOException {
        long U;
        Object n10;
        if (A(i10)) {
            U = U(i10);
            n10 = v2Var.I();
        } else if (this.f10567g) {
            U = U(i10);
            n10 = v2Var.y();
        } else {
            U = U(i10);
            n10 = v2Var.n();
        }
        y3.q0(obj, U, n10);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x004d, code lost:
        r3 = java.lang.Integer.valueOf(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0051, code lost:
        r7.f10663c = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x006e, code lost:
        r7.f10663c = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x007b, code lost:
        r7.f10663c = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
        return r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:?, code lost:
        return r3 + 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
        return r3 + 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0042, code lost:
        r3 = java.lang.Long.valueOf(r3);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int l(byte[] r2, int r3, int r4, androidx.datastore.preferences.protobuf.WireFormat.FieldType r5, java.lang.Class<?> r6, androidx.datastore.preferences.protobuf.l.b r7) throws java.io.IOException {
        /*
            r1 = this;
            int[] r0 = androidx.datastore.preferences.protobuf.b2.a.f10578a
            int r5 = r5.ordinal()
            r5 = r0[r5]
            switch(r5) {
                case 1: goto L_0x0085;
                case 2: goto L_0x0080;
                case 3: goto L_0x0073;
                case 4: goto L_0x0066;
                case 5: goto L_0x0066;
                case 6: goto L_0x005d;
                case 7: goto L_0x005d;
                case 8: goto L_0x0054;
                case 9: goto L_0x0047;
                case 10: goto L_0x0047;
                case 11: goto L_0x0047;
                case 12: goto L_0x003c;
                case 13: goto L_0x003c;
                case 14: goto L_0x002f;
                case 15: goto L_0x0024;
                case 16: goto L_0x0019;
                case 17: goto L_0x0013;
                default: goto L_0x000b;
            }
        L_0x000b:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.String r3 = "unsupported field type."
            r2.<init>(r3)
            throw r2
        L_0x0013:
            int r2 = androidx.datastore.preferences.protobuf.l.F(r2, r3, r7)
            goto L_0x0099
        L_0x0019:
            int r2 = androidx.datastore.preferences.protobuf.l.L(r2, r3, r7)
            long r3 = r7.f10662b
            long r3 = androidx.datastore.preferences.protobuf.w.c(r3)
            goto L_0x0042
        L_0x0024:
            int r2 = androidx.datastore.preferences.protobuf.l.I(r2, r3, r7)
            int r3 = r7.f10661a
            int r3 = androidx.datastore.preferences.protobuf.w.b(r3)
            goto L_0x004d
        L_0x002f:
            androidx.datastore.preferences.protobuf.q2 r5 = androidx.datastore.preferences.protobuf.q2.a()
            androidx.datastore.preferences.protobuf.w2 r5 = r5.i(r6)
            int r2 = androidx.datastore.preferences.protobuf.l.p(r5, r2, r3, r4, r7)
            goto L_0x0099
        L_0x003c:
            int r2 = androidx.datastore.preferences.protobuf.l.L(r2, r3, r7)
            long r3 = r7.f10662b
        L_0x0042:
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            goto L_0x0051
        L_0x0047:
            int r2 = androidx.datastore.preferences.protobuf.l.I(r2, r3, r7)
            int r3 = r7.f10661a
        L_0x004d:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
        L_0x0051:
            r7.f10663c = r3
            goto L_0x0099
        L_0x0054:
            float r2 = androidx.datastore.preferences.protobuf.l.l(r2, r3)
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            goto L_0x006e
        L_0x005d:
            long r4 = androidx.datastore.preferences.protobuf.l.j(r2, r3)
            java.lang.Long r2 = java.lang.Long.valueOf(r4)
            goto L_0x007b
        L_0x0066:
            int r2 = androidx.datastore.preferences.protobuf.l.h(r2, r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
        L_0x006e:
            r7.f10663c = r2
            int r2 = r3 + 4
            goto L_0x0099
        L_0x0073:
            double r4 = androidx.datastore.preferences.protobuf.l.d(r2, r3)
            java.lang.Double r2 = java.lang.Double.valueOf(r4)
        L_0x007b:
            r7.f10663c = r2
            int r2 = r3 + 8
            goto L_0x0099
        L_0x0080:
            int r2 = androidx.datastore.preferences.protobuf.l.b(r2, r3, r7)
            goto L_0x0099
        L_0x0085:
            int r2 = androidx.datastore.preferences.protobuf.l.L(r2, r3, r7)
            long r3 = r7.f10662b
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L_0x0093
            r3 = 1
            goto L_0x0094
        L_0x0093:
            r3 = 0
        L_0x0094:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            goto L_0x0051
        L_0x0099:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.b2.l(byte[], int, int, androidx.datastore.preferences.protobuf.WireFormat$FieldType, java.lang.Class, androidx.datastore.preferences.protobuf.l$b):int");
    }

    private void l0(Object obj, int i10, v2 v2Var) throws IOException {
        if (A(i10)) {
            v2Var.m(this.f10574n.e(obj, U(i10)));
        } else {
            v2Var.A(this.f10574n.e(obj, U(i10)));
        }
    }

    private static <T> double m(T t10, long j10) {
        return y3.D(t10, j10);
    }

    private static Field m0(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private boolean n(T t10, T t11, int i10) {
        int s02 = s0(i10);
        long U = U(s02);
        switch (r0(s02)) {
            case 0:
                return i(t10, t11, i10) && Double.doubleToLongBits(y3.D(t10, U)) == Double.doubleToLongBits(y3.D(t11, U));
            case 1:
                return i(t10, t11, i10) && Float.floatToIntBits(y3.F(t10, U)) == Float.floatToIntBits(y3.F(t11, U));
            case 2:
                return i(t10, t11, i10) && y3.L(t10, U) == y3.L(t11, U);
            case 3:
                return i(t10, t11, i10) && y3.L(t10, U) == y3.L(t11, U);
            case 4:
                return i(t10, t11, i10) && y3.I(t10, U) == y3.I(t11, U);
            case 5:
                return i(t10, t11, i10) && y3.L(t10, U) == y3.L(t11, U);
            case 6:
                return i(t10, t11, i10) && y3.I(t10, U) == y3.I(t11, U);
            case 7:
                return i(t10, t11, i10) && y3.u(t10, U) == y3.u(t11, U);
            case 8:
                return i(t10, t11, i10) && y2.N(y3.O(t10, U), y3.O(t11, U));
            case 9:
                return i(t10, t11, i10) && y2.N(y3.O(t10, U), y3.O(t11, U));
            case 10:
                return i(t10, t11, i10) && y2.N(y3.O(t10, U), y3.O(t11, U));
            case 11:
                return i(t10, t11, i10) && y3.I(t10, U) == y3.I(t11, U);
            case 12:
                return i(t10, t11, i10) && y3.I(t10, U) == y3.I(t11, U);
            case 13:
                return i(t10, t11, i10) && y3.I(t10, U) == y3.I(t11, U);
            case 14:
                return i(t10, t11, i10) && y3.L(t10, U) == y3.L(t11, U);
            case 15:
                return i(t10, t11, i10) && y3.I(t10, U) == y3.I(t11, U);
            case 16:
                return i(t10, t11, i10) && y3.L(t10, U) == y3.L(t11, U);
            case 17:
                return i(t10, t11, i10) && y2.N(y3.O(t10, U), y3.O(t11, U));
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
            case 50:
                return y2.N(y3.O(t10, U), y3.O(t11, U));
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
                return G(t10, t11, i10) && y2.N(y3.O(t10, U), y3.O(t11, U));
            default:
                return true;
        }
    }

    private void n0(T t10, int i10) {
        if (!this.f10568h) {
            int h02 = h0(i10);
            long j10 = (long) (h02 & f10554t);
            y3.l0(t10, j10, y3.I(t10, j10) | (1 << (h02 >>> 20)));
        }
    }

    private final <UT, UB> UB o(Object obj, int i10, UB ub2, u3<UT, UB> u3Var) {
        h1.e r10;
        int T = T(i10);
        Object O = y3.O(obj, U(s0(i10)));
        if (O == null || (r10 = r(i10)) == null) {
            return ub2;
        }
        return p(i10, T, this.f10577q.c(O), r10, ub2, u3Var);
    }

    private void o0(T t10, int i10, int i11) {
        y3.l0(t10, (long) (h0(i11) & f10554t), i10);
    }

    private final <K, V, UT, UB> UB p(int i10, int i11, Map<K, V> map, h1.e eVar, UB ub2, u3<UT, UB> u3Var) {
        s1.b<?, ?> b10 = this.f10577q.b(s(i10));
        Iterator<Map.Entry<K, V>> it2 = map.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry next = it2.next();
            if (!eVar.a(((Integer) next.getValue()).intValue())) {
                if (ub2 == null) {
                    ub2 = u3Var.n();
                }
                ByteString.g newCodedBuilder = ByteString.newCodedBuilder(s1.b(b10, next.getKey(), next.getValue()));
                try {
                    s1.l(newCodedBuilder.b(), b10, next.getKey(), next.getValue());
                    u3Var.d(ub2, i11, newCodedBuilder.a());
                    it2.remove();
                } catch (IOException e10) {
                    throw new RuntimeException(e10);
                }
            }
        }
        return ub2;
    }

    private int p0(int i10, int i11) {
        int length = (this.f10561a.length / 3) - 1;
        while (i11 <= length) {
            int i12 = (length + i11) >>> 1;
            int i13 = i12 * 3;
            int T = T(i13);
            if (i10 == T) {
                return i13;
            }
            if (i10 < T) {
                length = i12 - 1;
            } else {
                i11 = i12 + 1;
            }
        }
        return -1;
    }

    private static <T> float q(T t10, long j10) {
        return y3.F(t10, j10);
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0081  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x008b  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00a5  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00c5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void q0(androidx.datastore.preferences.protobuf.s0 r8, int[] r9, int r10, boolean r11, java.lang.Object[] r12) {
        /*
            androidx.datastore.preferences.protobuf.l2 r0 = r8.y()
            r1 = 0
            if (r0 == 0) goto L_0x0027
            androidx.datastore.preferences.protobuf.FieldType r11 = r8.C()
            int r11 = r11.id()
            int r11 = r11 + 51
            java.lang.reflect.Field r2 = r0.c()
            long r2 = androidx.datastore.preferences.protobuf.y3.W(r2)
            int r2 = (int) r2
            java.lang.reflect.Field r0 = r0.a()
            long r3 = androidx.datastore.preferences.protobuf.y3.W(r0)
            int r0 = (int) r3
        L_0x0023:
            r3 = r2
            r2 = r0
            r0 = r1
            goto L_0x0073
        L_0x0027:
            androidx.datastore.preferences.protobuf.FieldType r0 = r8.C()
            java.lang.reflect.Field r2 = r8.t()
            long r2 = androidx.datastore.preferences.protobuf.y3.W(r2)
            int r2 = (int) r2
            int r3 = r0.id()
            if (r11 != 0) goto L_0x005d
            boolean r11 = r0.isList()
            if (r11 != 0) goto L_0x005d
            boolean r11 = r0.isMap()
            if (r11 != 0) goto L_0x005d
            java.lang.reflect.Field r11 = r8.A()
            long r4 = androidx.datastore.preferences.protobuf.y3.W(r11)
            int r0 = (int) r4
            int r11 = r8.B()
            int r11 = java.lang.Integer.numberOfTrailingZeros(r11)
            r7 = r0
            r0 = r11
            r11 = r3
            r3 = r2
            r2 = r7
            goto L_0x0073
        L_0x005d:
            java.lang.reflect.Field r11 = r8.r()
            if (r11 != 0) goto L_0x0068
            r0 = r1
            r11 = r3
            r3 = r2
            r2 = r0
            goto L_0x0073
        L_0x0068:
            java.lang.reflect.Field r11 = r8.r()
            long r4 = androidx.datastore.preferences.protobuf.y3.W(r11)
            int r0 = (int) r4
            r11 = r3
            goto L_0x0023
        L_0x0073:
            int r4 = r8.u()
            r9[r10] = r4
            int r4 = r10 + 1
            boolean r5 = r8.D()
            if (r5 == 0) goto L_0x0084
            r5 = 536870912(0x20000000, float:1.0842022E-19)
            goto L_0x0085
        L_0x0084:
            r5 = r1
        L_0x0085:
            boolean r6 = r8.F()
            if (r6 == 0) goto L_0x008d
            r1 = 268435456(0x10000000, float:2.5243549E-29)
        L_0x008d:
            r1 = r1 | r5
            int r11 = r11 << 20
            r11 = r11 | r1
            r11 = r11 | r3
            r9[r4] = r11
            int r11 = r10 + 2
            int r0 = r0 << 20
            r0 = r0 | r2
            r9[r11] = r0
            java.lang.Class r9 = r8.x()
            java.lang.Object r11 = r8.w()
            if (r11 == 0) goto L_0x00c5
            int r10 = r10 / 3
            int r10 = r10 * 2
            java.lang.Object r11 = r8.w()
            r12[r10] = r11
            if (r9 == 0) goto L_0x00b6
            int r10 = r10 + 1
            r12[r10] = r9
            goto L_0x00e2
        L_0x00b6:
            androidx.datastore.preferences.protobuf.h1$e r9 = r8.s()
            if (r9 == 0) goto L_0x00e2
            int r10 = r10 + 1
            androidx.datastore.preferences.protobuf.h1$e r8 = r8.s()
            r12[r10] = r8
            goto L_0x00e2
        L_0x00c5:
            if (r9 == 0) goto L_0x00d0
            int r10 = r10 / 3
            int r10 = r10 * 2
            int r10 = r10 + 1
            r12[r10] = r9
            goto L_0x00e2
        L_0x00d0:
            androidx.datastore.preferences.protobuf.h1$e r9 = r8.s()
            if (r9 == 0) goto L_0x00e2
            int r10 = r10 / 3
            int r10 = r10 * 2
            int r10 = r10 + 1
            androidx.datastore.preferences.protobuf.h1$e r8 = r8.s()
            r12[r10] = r8
        L_0x00e2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.b2.q0(androidx.datastore.preferences.protobuf.s0, int[], int, boolean, java.lang.Object[]):void");
    }

    private h1.e r(int i10) {
        return (h1.e) this.f10562b[((i10 / 3) * 2) + 1];
    }

    private static int r0(int i10) {
        return (i10 & f10555u) >>> 20;
    }

    private Object s(int i10) {
        return this.f10562b[(i10 / 3) * 2];
    }

    private int s0(int i10) {
        return this.f10561a[i10 + 1];
    }

    private w2 t(int i10) {
        int i11 = (i10 / 3) * 2;
        w2 w2Var = (w2) this.f10562b[i11];
        if (w2Var != null) {
            return w2Var;
        }
        w2 i12 = q2.a().i((Class) this.f10562b[i11 + 1]);
        this.f10562b[i11] = i12;
        return i12;
    }

    /* JADX WARNING: Removed duplicated region for block: B:171:0x049e  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void t0(T r18, androidx.datastore.preferences.protobuf.Writer r19) throws java.io.IOException {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            boolean r3 = r0.f10566f
            if (r3 == 0) goto L_0x0021
            androidx.datastore.preferences.protobuf.p0<?> r3 = r0.f10576p
            androidx.datastore.preferences.protobuf.x0 r3 = r3.c(r1)
            boolean r5 = r3.C()
            if (r5 != 0) goto L_0x0021
            java.util.Iterator r3 = r3.H()
            java.lang.Object r5 = r3.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            goto L_0x0023
        L_0x0021:
            r3 = 0
            r5 = 0
        L_0x0023:
            int[] r6 = r0.f10561a
            int r6 = r6.length
            sun.misc.Unsafe r7 = f10560z
            r9 = -1
            r10 = 0
            r11 = 0
        L_0x002b:
            if (r10 >= r6) goto L_0x049a
            int r12 = r0.s0(r10)
            int r13 = r0.T(r10)
            int r14 = r0(r12)
            boolean r15 = r0.f10568h
            if (r15 != 0) goto L_0x005e
            r15 = 17
            if (r14 > r15) goto L_0x005e
            int[] r15 = r0.f10561a
            int r16 = r10 + 2
            r15 = r15[r16]
            r16 = 1048575(0xfffff, float:1.469367E-39)
            r8 = r15 & r16
            r16 = r5
            if (r8 == r9) goto L_0x0056
            long r4 = (long) r8
            int r11 = r7.getInt(r1, r4)
            r9 = r8
        L_0x0056:
            int r4 = r15 >>> 20
            r5 = 1
            int r4 = r5 << r4
            r5 = r16
            goto L_0x0063
        L_0x005e:
            r16 = r5
            r5 = r16
            r4 = 0
        L_0x0063:
            if (r5 == 0) goto L_0x0081
            androidx.datastore.preferences.protobuf.p0<?> r8 = r0.f10576p
            int r8 = r8.a(r5)
            if (r8 > r13) goto L_0x0081
            androidx.datastore.preferences.protobuf.p0<?> r8 = r0.f10576p
            r8.j(r2, r5)
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L_0x007f
            java.lang.Object r5 = r3.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            goto L_0x0063
        L_0x007f:
            r5 = 0
            goto L_0x0063
        L_0x0081:
            r15 = r5
            r8 = r6
            long r5 = U(r12)
            switch(r14) {
                case 0: goto L_0x0489;
                case 1: goto L_0x047d;
                case 2: goto L_0x0471;
                case 3: goto L_0x0465;
                case 4: goto L_0x0459;
                case 5: goto L_0x044d;
                case 6: goto L_0x0441;
                case 7: goto L_0x0435;
                case 8: goto L_0x0429;
                case 9: goto L_0x0418;
                case 10: goto L_0x0409;
                case 11: goto L_0x03fc;
                case 12: goto L_0x03ef;
                case 13: goto L_0x03e2;
                case 14: goto L_0x03d5;
                case 15: goto L_0x03c8;
                case 16: goto L_0x03bb;
                case 17: goto L_0x03aa;
                case 18: goto L_0x039a;
                case 19: goto L_0x038a;
                case 20: goto L_0x037a;
                case 21: goto L_0x036a;
                case 22: goto L_0x035a;
                case 23: goto L_0x034a;
                case 24: goto L_0x033a;
                case 25: goto L_0x032a;
                case 26: goto L_0x031b;
                case 27: goto L_0x0308;
                case 28: goto L_0x02f9;
                case 29: goto L_0x02e9;
                case 30: goto L_0x02d9;
                case 31: goto L_0x02c9;
                case 32: goto L_0x02b9;
                case 33: goto L_0x02a9;
                case 34: goto L_0x0299;
                case 35: goto L_0x0289;
                case 36: goto L_0x0279;
                case 37: goto L_0x0269;
                case 38: goto L_0x0259;
                case 39: goto L_0x0249;
                case 40: goto L_0x0239;
                case 41: goto L_0x0229;
                case 42: goto L_0x0219;
                case 43: goto L_0x0209;
                case 44: goto L_0x01f9;
                case 45: goto L_0x01e9;
                case 46: goto L_0x01d9;
                case 47: goto L_0x01c9;
                case 48: goto L_0x01b9;
                case 49: goto L_0x01a6;
                case 50: goto L_0x019d;
                case 51: goto L_0x018e;
                case 52: goto L_0x017f;
                case 53: goto L_0x0170;
                case 54: goto L_0x0161;
                case 55: goto L_0x0152;
                case 56: goto L_0x0143;
                case 57: goto L_0x0134;
                case 58: goto L_0x0125;
                case 59: goto L_0x0116;
                case 60: goto L_0x0103;
                case 61: goto L_0x00f3;
                case 62: goto L_0x00e5;
                case 63: goto L_0x00d7;
                case 64: goto L_0x00c9;
                case 65: goto L_0x00bb;
                case 66: goto L_0x00ad;
                case 67: goto L_0x009f;
                case 68: goto L_0x008d;
                default: goto L_0x008a;
            }
        L_0x008a:
            r12 = 0
            goto L_0x0494
        L_0x008d:
            boolean r4 = r0.H(r1, r13, r10)
            if (r4 == 0) goto L_0x008a
            java.lang.Object r4 = r7.getObject(r1, r5)
            androidx.datastore.preferences.protobuf.w2 r5 = r0.t(r10)
            r2.R(r13, r4, r5)
            goto L_0x008a
        L_0x009f:
            boolean r4 = r0.H(r1, r13, r10)
            if (r4 == 0) goto L_0x008a
            long r4 = Z(r1, r5)
            r2.n(r13, r4)
            goto L_0x008a
        L_0x00ad:
            boolean r4 = r0.H(r1, r13, r10)
            if (r4 == 0) goto L_0x008a
            int r4 = Y(r1, r5)
            r2.L(r13, r4)
            goto L_0x008a
        L_0x00bb:
            boolean r4 = r0.H(r1, r13, r10)
            if (r4 == 0) goto L_0x008a
            long r4 = Z(r1, r5)
            r2.j(r13, r4)
            goto L_0x008a
        L_0x00c9:
            boolean r4 = r0.H(r1, r13, r10)
            if (r4 == 0) goto L_0x008a
            int r4 = Y(r1, r5)
            r2.z(r13, r4)
            goto L_0x008a
        L_0x00d7:
            boolean r4 = r0.H(r1, r13, r10)
            if (r4 == 0) goto L_0x008a
            int r4 = Y(r1, r5)
            r2.I(r13, r4)
            goto L_0x008a
        L_0x00e5:
            boolean r4 = r0.H(r1, r13, r10)
            if (r4 == 0) goto L_0x008a
            int r4 = Y(r1, r5)
            r2.p(r13, r4)
            goto L_0x008a
        L_0x00f3:
            boolean r4 = r0.H(r1, r13, r10)
            if (r4 == 0) goto L_0x008a
            java.lang.Object r4 = r7.getObject(r1, r5)
            androidx.datastore.preferences.protobuf.ByteString r4 = (androidx.datastore.preferences.protobuf.ByteString) r4
            r2.O(r13, r4)
            goto L_0x008a
        L_0x0103:
            boolean r4 = r0.H(r1, r13, r10)
            if (r4 == 0) goto L_0x008a
            java.lang.Object r4 = r7.getObject(r1, r5)
            androidx.datastore.preferences.protobuf.w2 r5 = r0.t(r10)
            r2.P(r13, r4, r5)
            goto L_0x008a
        L_0x0116:
            boolean r4 = r0.H(r1, r13, r10)
            if (r4 == 0) goto L_0x008a
            java.lang.Object r4 = r7.getObject(r1, r5)
            r0.x0(r13, r4, r2)
            goto L_0x008a
        L_0x0125:
            boolean r4 = r0.H(r1, r13, r10)
            if (r4 == 0) goto L_0x008a
            boolean r4 = V(r1, r5)
            r2.y(r13, r4)
            goto L_0x008a
        L_0x0134:
            boolean r4 = r0.H(r1, r13, r10)
            if (r4 == 0) goto L_0x008a
            int r4 = Y(r1, r5)
            r2.c(r13, r4)
            goto L_0x008a
        L_0x0143:
            boolean r4 = r0.H(r1, r13, r10)
            if (r4 == 0) goto L_0x008a
            long r4 = Z(r1, r5)
            r2.t(r13, r4)
            goto L_0x008a
        L_0x0152:
            boolean r4 = r0.H(r1, r13, r10)
            if (r4 == 0) goto L_0x008a
            int r4 = Y(r1, r5)
            r2.i(r13, r4)
            goto L_0x008a
        L_0x0161:
            boolean r4 = r0.H(r1, r13, r10)
            if (r4 == 0) goto L_0x008a
            long r4 = Z(r1, r5)
            r2.g(r13, r4)
            goto L_0x008a
        L_0x0170:
            boolean r4 = r0.H(r1, r13, r10)
            if (r4 == 0) goto L_0x008a
            long r4 = Z(r1, r5)
            r2.x(r13, r4)
            goto L_0x008a
        L_0x017f:
            boolean r4 = r0.H(r1, r13, r10)
            if (r4 == 0) goto L_0x008a
            float r4 = X(r1, r5)
            r2.F(r13, r4)
            goto L_0x008a
        L_0x018e:
            boolean r4 = r0.H(r1, r13, r10)
            if (r4 == 0) goto L_0x008a
            double r4 = W(r1, r5)
            r2.q(r13, r4)
            goto L_0x008a
        L_0x019d:
            java.lang.Object r4 = r7.getObject(r1, r5)
            r0.w0(r2, r13, r4, r10)
            goto L_0x008a
        L_0x01a6:
            int r4 = r0.T(r10)
            java.lang.Object r5 = r7.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            androidx.datastore.preferences.protobuf.w2 r6 = r0.t(r10)
            androidx.datastore.preferences.protobuf.y2.i0(r4, r5, r2, r6)
            goto L_0x008a
        L_0x01b9:
            int r4 = r0.T(r10)
            java.lang.Object r5 = r7.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            r12 = 1
            androidx.datastore.preferences.protobuf.y2.y0(r4, r5, r2, r12)
            goto L_0x008a
        L_0x01c9:
            r12 = 1
            int r4 = r0.T(r10)
            java.lang.Object r5 = r7.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            androidx.datastore.preferences.protobuf.y2.w0(r4, r5, r2, r12)
            goto L_0x008a
        L_0x01d9:
            r12 = 1
            int r4 = r0.T(r10)
            java.lang.Object r5 = r7.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            androidx.datastore.preferences.protobuf.y2.u0(r4, r5, r2, r12)
            goto L_0x008a
        L_0x01e9:
            r12 = 1
            int r4 = r0.T(r10)
            java.lang.Object r5 = r7.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            androidx.datastore.preferences.protobuf.y2.s0(r4, r5, r2, r12)
            goto L_0x008a
        L_0x01f9:
            r12 = 1
            int r4 = r0.T(r10)
            java.lang.Object r5 = r7.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            androidx.datastore.preferences.protobuf.y2.a0(r4, r5, r2, r12)
            goto L_0x008a
        L_0x0209:
            r12 = 1
            int r4 = r0.T(r10)
            java.lang.Object r5 = r7.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            androidx.datastore.preferences.protobuf.y2.D0(r4, r5, r2, r12)
            goto L_0x008a
        L_0x0219:
            r12 = 1
            int r4 = r0.T(r10)
            java.lang.Object r5 = r7.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            androidx.datastore.preferences.protobuf.y2.U(r4, r5, r2, r12)
            goto L_0x008a
        L_0x0229:
            r12 = 1
            int r4 = r0.T(r10)
            java.lang.Object r5 = r7.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            androidx.datastore.preferences.protobuf.y2.c0(r4, r5, r2, r12)
            goto L_0x008a
        L_0x0239:
            r12 = 1
            int r4 = r0.T(r10)
            java.lang.Object r5 = r7.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            androidx.datastore.preferences.protobuf.y2.e0(r4, r5, r2, r12)
            goto L_0x008a
        L_0x0249:
            r12 = 1
            int r4 = r0.T(r10)
            java.lang.Object r5 = r7.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            androidx.datastore.preferences.protobuf.y2.k0(r4, r5, r2, r12)
            goto L_0x008a
        L_0x0259:
            r12 = 1
            int r4 = r0.T(r10)
            java.lang.Object r5 = r7.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            androidx.datastore.preferences.protobuf.y2.F0(r4, r5, r2, r12)
            goto L_0x008a
        L_0x0269:
            r12 = 1
            int r4 = r0.T(r10)
            java.lang.Object r5 = r7.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            androidx.datastore.preferences.protobuf.y2.m0(r4, r5, r2, r12)
            goto L_0x008a
        L_0x0279:
            r12 = 1
            int r4 = r0.T(r10)
            java.lang.Object r5 = r7.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            androidx.datastore.preferences.protobuf.y2.g0(r4, r5, r2, r12)
            goto L_0x008a
        L_0x0289:
            r12 = 1
            int r4 = r0.T(r10)
            java.lang.Object r5 = r7.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            androidx.datastore.preferences.protobuf.y2.Y(r4, r5, r2, r12)
            goto L_0x008a
        L_0x0299:
            int r4 = r0.T(r10)
            java.lang.Object r5 = r7.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            r12 = 0
            androidx.datastore.preferences.protobuf.y2.y0(r4, r5, r2, r12)
            goto L_0x0494
        L_0x02a9:
            r12 = 0
            int r4 = r0.T(r10)
            java.lang.Object r5 = r7.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            androidx.datastore.preferences.protobuf.y2.w0(r4, r5, r2, r12)
            goto L_0x0494
        L_0x02b9:
            r12 = 0
            int r4 = r0.T(r10)
            java.lang.Object r5 = r7.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            androidx.datastore.preferences.protobuf.y2.u0(r4, r5, r2, r12)
            goto L_0x0494
        L_0x02c9:
            r12 = 0
            int r4 = r0.T(r10)
            java.lang.Object r5 = r7.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            androidx.datastore.preferences.protobuf.y2.s0(r4, r5, r2, r12)
            goto L_0x0494
        L_0x02d9:
            r12 = 0
            int r4 = r0.T(r10)
            java.lang.Object r5 = r7.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            androidx.datastore.preferences.protobuf.y2.a0(r4, r5, r2, r12)
            goto L_0x0494
        L_0x02e9:
            r12 = 0
            int r4 = r0.T(r10)
            java.lang.Object r5 = r7.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            androidx.datastore.preferences.protobuf.y2.D0(r4, r5, r2, r12)
            goto L_0x0494
        L_0x02f9:
            int r4 = r0.T(r10)
            java.lang.Object r5 = r7.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            androidx.datastore.preferences.protobuf.y2.W(r4, r5, r2)
            goto L_0x008a
        L_0x0308:
            int r4 = r0.T(r10)
            java.lang.Object r5 = r7.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            androidx.datastore.preferences.protobuf.w2 r6 = r0.t(r10)
            androidx.datastore.preferences.protobuf.y2.q0(r4, r5, r2, r6)
            goto L_0x008a
        L_0x031b:
            int r4 = r0.T(r10)
            java.lang.Object r5 = r7.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            androidx.datastore.preferences.protobuf.y2.B0(r4, r5, r2)
            goto L_0x008a
        L_0x032a:
            int r4 = r0.T(r10)
            java.lang.Object r5 = r7.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            r12 = 0
            androidx.datastore.preferences.protobuf.y2.U(r4, r5, r2, r12)
            goto L_0x0494
        L_0x033a:
            r12 = 0
            int r4 = r0.T(r10)
            java.lang.Object r5 = r7.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            androidx.datastore.preferences.protobuf.y2.c0(r4, r5, r2, r12)
            goto L_0x0494
        L_0x034a:
            r12 = 0
            int r4 = r0.T(r10)
            java.lang.Object r5 = r7.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            androidx.datastore.preferences.protobuf.y2.e0(r4, r5, r2, r12)
            goto L_0x0494
        L_0x035a:
            r12 = 0
            int r4 = r0.T(r10)
            java.lang.Object r5 = r7.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            androidx.datastore.preferences.protobuf.y2.k0(r4, r5, r2, r12)
            goto L_0x0494
        L_0x036a:
            r12 = 0
            int r4 = r0.T(r10)
            java.lang.Object r5 = r7.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            androidx.datastore.preferences.protobuf.y2.F0(r4, r5, r2, r12)
            goto L_0x0494
        L_0x037a:
            r12 = 0
            int r4 = r0.T(r10)
            java.lang.Object r5 = r7.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            androidx.datastore.preferences.protobuf.y2.m0(r4, r5, r2, r12)
            goto L_0x0494
        L_0x038a:
            r12 = 0
            int r4 = r0.T(r10)
            java.lang.Object r5 = r7.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            androidx.datastore.preferences.protobuf.y2.g0(r4, r5, r2, r12)
            goto L_0x0494
        L_0x039a:
            r12 = 0
            int r4 = r0.T(r10)
            java.lang.Object r5 = r7.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            androidx.datastore.preferences.protobuf.y2.Y(r4, r5, r2, r12)
            goto L_0x0494
        L_0x03aa:
            r12 = 0
            r4 = r4 & r11
            if (r4 == 0) goto L_0x0494
            java.lang.Object r4 = r7.getObject(r1, r5)
            androidx.datastore.preferences.protobuf.w2 r5 = r0.t(r10)
            r2.R(r13, r4, r5)
            goto L_0x0494
        L_0x03bb:
            r12 = 0
            r4 = r4 & r11
            if (r4 == 0) goto L_0x0494
            long r4 = r7.getLong(r1, r5)
            r2.n(r13, r4)
            goto L_0x0494
        L_0x03c8:
            r12 = 0
            r4 = r4 & r11
            if (r4 == 0) goto L_0x0494
            int r4 = r7.getInt(r1, r5)
            r2.L(r13, r4)
            goto L_0x0494
        L_0x03d5:
            r12 = 0
            r4 = r4 & r11
            if (r4 == 0) goto L_0x0494
            long r4 = r7.getLong(r1, r5)
            r2.j(r13, r4)
            goto L_0x0494
        L_0x03e2:
            r12 = 0
            r4 = r4 & r11
            if (r4 == 0) goto L_0x0494
            int r4 = r7.getInt(r1, r5)
            r2.z(r13, r4)
            goto L_0x0494
        L_0x03ef:
            r12 = 0
            r4 = r4 & r11
            if (r4 == 0) goto L_0x0494
            int r4 = r7.getInt(r1, r5)
            r2.I(r13, r4)
            goto L_0x0494
        L_0x03fc:
            r12 = 0
            r4 = r4 & r11
            if (r4 == 0) goto L_0x0494
            int r4 = r7.getInt(r1, r5)
            r2.p(r13, r4)
            goto L_0x0494
        L_0x0409:
            r12 = 0
            r4 = r4 & r11
            if (r4 == 0) goto L_0x0494
            java.lang.Object r4 = r7.getObject(r1, r5)
            androidx.datastore.preferences.protobuf.ByteString r4 = (androidx.datastore.preferences.protobuf.ByteString) r4
            r2.O(r13, r4)
            goto L_0x0494
        L_0x0418:
            r12 = 0
            r4 = r4 & r11
            if (r4 == 0) goto L_0x0494
            java.lang.Object r4 = r7.getObject(r1, r5)
            androidx.datastore.preferences.protobuf.w2 r5 = r0.t(r10)
            r2.P(r13, r4, r5)
            goto L_0x0494
        L_0x0429:
            r12 = 0
            r4 = r4 & r11
            if (r4 == 0) goto L_0x0494
            java.lang.Object r4 = r7.getObject(r1, r5)
            r0.x0(r13, r4, r2)
            goto L_0x0494
        L_0x0435:
            r12 = 0
            r4 = r4 & r11
            if (r4 == 0) goto L_0x0494
            boolean r4 = j(r1, r5)
            r2.y(r13, r4)
            goto L_0x0494
        L_0x0441:
            r12 = 0
            r4 = r4 & r11
            if (r4 == 0) goto L_0x0494
            int r4 = r7.getInt(r1, r5)
            r2.c(r13, r4)
            goto L_0x0494
        L_0x044d:
            r12 = 0
            r4 = r4 & r11
            if (r4 == 0) goto L_0x0494
            long r4 = r7.getLong(r1, r5)
            r2.t(r13, r4)
            goto L_0x0494
        L_0x0459:
            r12 = 0
            r4 = r4 & r11
            if (r4 == 0) goto L_0x0494
            int r4 = r7.getInt(r1, r5)
            r2.i(r13, r4)
            goto L_0x0494
        L_0x0465:
            r12 = 0
            r4 = r4 & r11
            if (r4 == 0) goto L_0x0494
            long r4 = r7.getLong(r1, r5)
            r2.g(r13, r4)
            goto L_0x0494
        L_0x0471:
            r12 = 0
            r4 = r4 & r11
            if (r4 == 0) goto L_0x0494
            long r4 = r7.getLong(r1, r5)
            r2.x(r13, r4)
            goto L_0x0494
        L_0x047d:
            r12 = 0
            r4 = r4 & r11
            if (r4 == 0) goto L_0x0494
            float r4 = q(r1, r5)
            r2.F(r13, r4)
            goto L_0x0494
        L_0x0489:
            r12 = 0
            r4 = r4 & r11
            if (r4 == 0) goto L_0x0494
            double r4 = m(r1, r5)
            r2.q(r13, r4)
        L_0x0494:
            int r10 = r10 + 3
            r6 = r8
            r5 = r15
            goto L_0x002b
        L_0x049a:
            r16 = r5
        L_0x049c:
            if (r5 == 0) goto L_0x04b3
            androidx.datastore.preferences.protobuf.p0<?> r4 = r0.f10576p
            r4.j(r2, r5)
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x04b1
            java.lang.Object r4 = r3.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            r5 = r4
            goto L_0x049c
        L_0x04b1:
            r5 = 0
            goto L_0x049c
        L_0x04b3:
            androidx.datastore.preferences.protobuf.u3<?, ?> r3 = r0.f10575o
            r0.y0(r3, r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.b2.t0(java.lang.Object, androidx.datastore.preferences.protobuf.Writer):void");
    }

    static v3 u(Object obj) {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        v3 v3Var = generatedMessageLite.unknownFields;
        if (v3Var != v3.e()) {
            return v3Var;
        }
        v3 p10 = v3.p();
        generatedMessageLite.unknownFields = p10;
        return p10;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x03d0, code lost:
        r14.R(r7, androidx.datastore.preferences.protobuf.y3.O(r13, U(r6)), t(r5));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x03ef, code lost:
        r14.n(r7, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x0402, code lost:
        r14.L(r7, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:0x0415, code lost:
        r14.j(r7, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:119:0x0428, code lost:
        r14.z(r7, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x043b, code lost:
        r14.I(r7, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x044e, code lost:
        r14.p(r7, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:0x0459, code lost:
        r14.O(r7, (androidx.datastore.preferences.protobuf.ByteString) androidx.datastore.preferences.protobuf.y3.O(r13, U(r6)));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x046e, code lost:
        r14.P(r7, androidx.datastore.preferences.protobuf.y3.O(r13, U(r6)), t(r5));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:136:0x0485, code lost:
        x0(r7, androidx.datastore.preferences.protobuf.y3.O(r13, U(r6)), r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:140:0x04a0, code lost:
        r14.y(r7, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:0x04b3, code lost:
        r14.c(r7, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:148:0x04c5, code lost:
        r14.t(r7, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:152:0x04d7, code lost:
        r14.i(r7, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:156:0x04e9, code lost:
        r14.g(r7, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:160:0x04fb, code lost:
        r14.x(r7, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:164:0x050d, code lost:
        r14.F(r7, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:168:0x051f, code lost:
        r14.q(r7, r8);
     */
    /* JADX WARNING: Removed duplicated region for block: B:171:0x0528  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void u0(T r13, androidx.datastore.preferences.protobuf.Writer r14) throws java.io.IOException {
        /*
            r12 = this;
            boolean r0 = r12.f10566f
            r1 = 0
            if (r0 == 0) goto L_0x001c
            androidx.datastore.preferences.protobuf.p0<?> r0 = r12.f10576p
            androidx.datastore.preferences.protobuf.x0 r0 = r0.c(r13)
            boolean r2 = r0.C()
            if (r2 != 0) goto L_0x001c
            java.util.Iterator r0 = r0.H()
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            goto L_0x001e
        L_0x001c:
            r0 = r1
            r2 = r0
        L_0x001e:
            int[] r3 = r12.f10561a
            int r3 = r3.length
            r4 = 0
            r5 = r4
        L_0x0023:
            if (r5 >= r3) goto L_0x0526
            int r6 = r12.s0(r5)
            int r7 = r12.T(r5)
        L_0x002d:
            if (r2 == 0) goto L_0x004b
            androidx.datastore.preferences.protobuf.p0<?> r8 = r12.f10576p
            int r8 = r8.a(r2)
            if (r8 > r7) goto L_0x004b
            androidx.datastore.preferences.protobuf.p0<?> r8 = r12.f10576p
            r8.j(r14, r2)
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0049
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            goto L_0x002d
        L_0x0049:
            r2 = r1
            goto L_0x002d
        L_0x004b:
            int r8 = r0(r6)
            r9 = 1
            switch(r8) {
                case 0: goto L_0x0511;
                case 1: goto L_0x04ff;
                case 2: goto L_0x04ed;
                case 3: goto L_0x04db;
                case 4: goto L_0x04c9;
                case 5: goto L_0x04b7;
                case 6: goto L_0x04a5;
                case 7: goto L_0x0492;
                case 8: goto L_0x047f;
                case 9: goto L_0x0468;
                case 10: goto L_0x0453;
                case 11: goto L_0x0440;
                case 12: goto L_0x042d;
                case 13: goto L_0x041a;
                case 14: goto L_0x0407;
                case 15: goto L_0x03f4;
                case 16: goto L_0x03e1;
                case 17: goto L_0x03ca;
                case 18: goto L_0x03b7;
                case 19: goto L_0x03a4;
                case 20: goto L_0x0391;
                case 21: goto L_0x037e;
                case 22: goto L_0x036b;
                case 23: goto L_0x0358;
                case 24: goto L_0x0345;
                case 25: goto L_0x0332;
                case 26: goto L_0x031f;
                case 27: goto L_0x0308;
                case 28: goto L_0x02f5;
                case 29: goto L_0x02e2;
                case 30: goto L_0x02cf;
                case 31: goto L_0x02bc;
                case 32: goto L_0x02a9;
                case 33: goto L_0x0296;
                case 34: goto L_0x0283;
                case 35: goto L_0x0270;
                case 36: goto L_0x025d;
                case 37: goto L_0x024a;
                case 38: goto L_0x0237;
                case 39: goto L_0x0224;
                case 40: goto L_0x0211;
                case 41: goto L_0x01fe;
                case 42: goto L_0x01eb;
                case 43: goto L_0x01d8;
                case 44: goto L_0x01c5;
                case 45: goto L_0x01b2;
                case 46: goto L_0x019f;
                case 47: goto L_0x018c;
                case 48: goto L_0x0179;
                case 49: goto L_0x0162;
                case 50: goto L_0x0155;
                case 51: goto L_0x0145;
                case 52: goto L_0x0135;
                case 53: goto L_0x0125;
                case 54: goto L_0x0115;
                case 55: goto L_0x0105;
                case 56: goto L_0x00f5;
                case 57: goto L_0x00e5;
                case 58: goto L_0x00d5;
                case 59: goto L_0x00cd;
                case 60: goto L_0x00c5;
                case 61: goto L_0x00bd;
                case 62: goto L_0x00ad;
                case 63: goto L_0x009d;
                case 64: goto L_0x008d;
                case 65: goto L_0x007d;
                case 66: goto L_0x006d;
                case 67: goto L_0x005d;
                case 68: goto L_0x0055;
                default: goto L_0x0053;
            }
        L_0x0053:
            goto L_0x0522
        L_0x0055:
            boolean r8 = r12.H(r13, r7, r5)
            if (r8 == 0) goto L_0x0522
            goto L_0x03d0
        L_0x005d:
            boolean r8 = r12.H(r13, r7, r5)
            if (r8 == 0) goto L_0x0522
            long r8 = U(r6)
            long r8 = Z(r13, r8)
            goto L_0x03ef
        L_0x006d:
            boolean r8 = r12.H(r13, r7, r5)
            if (r8 == 0) goto L_0x0522
            long r8 = U(r6)
            int r6 = Y(r13, r8)
            goto L_0x0402
        L_0x007d:
            boolean r8 = r12.H(r13, r7, r5)
            if (r8 == 0) goto L_0x0522
            long r8 = U(r6)
            long r8 = Z(r13, r8)
            goto L_0x0415
        L_0x008d:
            boolean r8 = r12.H(r13, r7, r5)
            if (r8 == 0) goto L_0x0522
            long r8 = U(r6)
            int r6 = Y(r13, r8)
            goto L_0x0428
        L_0x009d:
            boolean r8 = r12.H(r13, r7, r5)
            if (r8 == 0) goto L_0x0522
            long r8 = U(r6)
            int r6 = Y(r13, r8)
            goto L_0x043b
        L_0x00ad:
            boolean r8 = r12.H(r13, r7, r5)
            if (r8 == 0) goto L_0x0522
            long r8 = U(r6)
            int r6 = Y(r13, r8)
            goto L_0x044e
        L_0x00bd:
            boolean r8 = r12.H(r13, r7, r5)
            if (r8 == 0) goto L_0x0522
            goto L_0x0459
        L_0x00c5:
            boolean r8 = r12.H(r13, r7, r5)
            if (r8 == 0) goto L_0x0522
            goto L_0x046e
        L_0x00cd:
            boolean r8 = r12.H(r13, r7, r5)
            if (r8 == 0) goto L_0x0522
            goto L_0x0485
        L_0x00d5:
            boolean r8 = r12.H(r13, r7, r5)
            if (r8 == 0) goto L_0x0522
            long r8 = U(r6)
            boolean r6 = V(r13, r8)
            goto L_0x04a0
        L_0x00e5:
            boolean r8 = r12.H(r13, r7, r5)
            if (r8 == 0) goto L_0x0522
            long r8 = U(r6)
            int r6 = Y(r13, r8)
            goto L_0x04b3
        L_0x00f5:
            boolean r8 = r12.H(r13, r7, r5)
            if (r8 == 0) goto L_0x0522
            long r8 = U(r6)
            long r8 = Z(r13, r8)
            goto L_0x04c5
        L_0x0105:
            boolean r8 = r12.H(r13, r7, r5)
            if (r8 == 0) goto L_0x0522
            long r8 = U(r6)
            int r6 = Y(r13, r8)
            goto L_0x04d7
        L_0x0115:
            boolean r8 = r12.H(r13, r7, r5)
            if (r8 == 0) goto L_0x0522
            long r8 = U(r6)
            long r8 = Z(r13, r8)
            goto L_0x04e9
        L_0x0125:
            boolean r8 = r12.H(r13, r7, r5)
            if (r8 == 0) goto L_0x0522
            long r8 = U(r6)
            long r8 = Z(r13, r8)
            goto L_0x04fb
        L_0x0135:
            boolean r8 = r12.H(r13, r7, r5)
            if (r8 == 0) goto L_0x0522
            long r8 = U(r6)
            float r6 = X(r13, r8)
            goto L_0x050d
        L_0x0145:
            boolean r8 = r12.H(r13, r7, r5)
            if (r8 == 0) goto L_0x0522
            long r8 = U(r6)
            double r8 = W(r13, r8)
            goto L_0x051f
        L_0x0155:
            long r8 = U(r6)
            java.lang.Object r6 = androidx.datastore.preferences.protobuf.y3.O(r13, r8)
            r12.w0(r14, r7, r6, r5)
            goto L_0x0522
        L_0x0162:
            int r7 = r12.T(r5)
            long r8 = U(r6)
            java.lang.Object r6 = androidx.datastore.preferences.protobuf.y3.O(r13, r8)
            java.util.List r6 = (java.util.List) r6
            androidx.datastore.preferences.protobuf.w2 r8 = r12.t(r5)
            androidx.datastore.preferences.protobuf.y2.i0(r7, r6, r14, r8)
            goto L_0x0522
        L_0x0179:
            int r7 = r12.T(r5)
            long r10 = U(r6)
            java.lang.Object r6 = androidx.datastore.preferences.protobuf.y3.O(r13, r10)
            java.util.List r6 = (java.util.List) r6
            androidx.datastore.preferences.protobuf.y2.y0(r7, r6, r14, r9)
            goto L_0x0522
        L_0x018c:
            int r7 = r12.T(r5)
            long r10 = U(r6)
            java.lang.Object r6 = androidx.datastore.preferences.protobuf.y3.O(r13, r10)
            java.util.List r6 = (java.util.List) r6
            androidx.datastore.preferences.protobuf.y2.w0(r7, r6, r14, r9)
            goto L_0x0522
        L_0x019f:
            int r7 = r12.T(r5)
            long r10 = U(r6)
            java.lang.Object r6 = androidx.datastore.preferences.protobuf.y3.O(r13, r10)
            java.util.List r6 = (java.util.List) r6
            androidx.datastore.preferences.protobuf.y2.u0(r7, r6, r14, r9)
            goto L_0x0522
        L_0x01b2:
            int r7 = r12.T(r5)
            long r10 = U(r6)
            java.lang.Object r6 = androidx.datastore.preferences.protobuf.y3.O(r13, r10)
            java.util.List r6 = (java.util.List) r6
            androidx.datastore.preferences.protobuf.y2.s0(r7, r6, r14, r9)
            goto L_0x0522
        L_0x01c5:
            int r7 = r12.T(r5)
            long r10 = U(r6)
            java.lang.Object r6 = androidx.datastore.preferences.protobuf.y3.O(r13, r10)
            java.util.List r6 = (java.util.List) r6
            androidx.datastore.preferences.protobuf.y2.a0(r7, r6, r14, r9)
            goto L_0x0522
        L_0x01d8:
            int r7 = r12.T(r5)
            long r10 = U(r6)
            java.lang.Object r6 = androidx.datastore.preferences.protobuf.y3.O(r13, r10)
            java.util.List r6 = (java.util.List) r6
            androidx.datastore.preferences.protobuf.y2.D0(r7, r6, r14, r9)
            goto L_0x0522
        L_0x01eb:
            int r7 = r12.T(r5)
            long r10 = U(r6)
            java.lang.Object r6 = androidx.datastore.preferences.protobuf.y3.O(r13, r10)
            java.util.List r6 = (java.util.List) r6
            androidx.datastore.preferences.protobuf.y2.U(r7, r6, r14, r9)
            goto L_0x0522
        L_0x01fe:
            int r7 = r12.T(r5)
            long r10 = U(r6)
            java.lang.Object r6 = androidx.datastore.preferences.protobuf.y3.O(r13, r10)
            java.util.List r6 = (java.util.List) r6
            androidx.datastore.preferences.protobuf.y2.c0(r7, r6, r14, r9)
            goto L_0x0522
        L_0x0211:
            int r7 = r12.T(r5)
            long r10 = U(r6)
            java.lang.Object r6 = androidx.datastore.preferences.protobuf.y3.O(r13, r10)
            java.util.List r6 = (java.util.List) r6
            androidx.datastore.preferences.protobuf.y2.e0(r7, r6, r14, r9)
            goto L_0x0522
        L_0x0224:
            int r7 = r12.T(r5)
            long r10 = U(r6)
            java.lang.Object r6 = androidx.datastore.preferences.protobuf.y3.O(r13, r10)
            java.util.List r6 = (java.util.List) r6
            androidx.datastore.preferences.protobuf.y2.k0(r7, r6, r14, r9)
            goto L_0x0522
        L_0x0237:
            int r7 = r12.T(r5)
            long r10 = U(r6)
            java.lang.Object r6 = androidx.datastore.preferences.protobuf.y3.O(r13, r10)
            java.util.List r6 = (java.util.List) r6
            androidx.datastore.preferences.protobuf.y2.F0(r7, r6, r14, r9)
            goto L_0x0522
        L_0x024a:
            int r7 = r12.T(r5)
            long r10 = U(r6)
            java.lang.Object r6 = androidx.datastore.preferences.protobuf.y3.O(r13, r10)
            java.util.List r6 = (java.util.List) r6
            androidx.datastore.preferences.protobuf.y2.m0(r7, r6, r14, r9)
            goto L_0x0522
        L_0x025d:
            int r7 = r12.T(r5)
            long r10 = U(r6)
            java.lang.Object r6 = androidx.datastore.preferences.protobuf.y3.O(r13, r10)
            java.util.List r6 = (java.util.List) r6
            androidx.datastore.preferences.protobuf.y2.g0(r7, r6, r14, r9)
            goto L_0x0522
        L_0x0270:
            int r7 = r12.T(r5)
            long r10 = U(r6)
            java.lang.Object r6 = androidx.datastore.preferences.protobuf.y3.O(r13, r10)
            java.util.List r6 = (java.util.List) r6
            androidx.datastore.preferences.protobuf.y2.Y(r7, r6, r14, r9)
            goto L_0x0522
        L_0x0283:
            int r7 = r12.T(r5)
            long r8 = U(r6)
            java.lang.Object r6 = androidx.datastore.preferences.protobuf.y3.O(r13, r8)
            java.util.List r6 = (java.util.List) r6
            androidx.datastore.preferences.protobuf.y2.y0(r7, r6, r14, r4)
            goto L_0x0522
        L_0x0296:
            int r7 = r12.T(r5)
            long r8 = U(r6)
            java.lang.Object r6 = androidx.datastore.preferences.protobuf.y3.O(r13, r8)
            java.util.List r6 = (java.util.List) r6
            androidx.datastore.preferences.protobuf.y2.w0(r7, r6, r14, r4)
            goto L_0x0522
        L_0x02a9:
            int r7 = r12.T(r5)
            long r8 = U(r6)
            java.lang.Object r6 = androidx.datastore.preferences.protobuf.y3.O(r13, r8)
            java.util.List r6 = (java.util.List) r6
            androidx.datastore.preferences.protobuf.y2.u0(r7, r6, r14, r4)
            goto L_0x0522
        L_0x02bc:
            int r7 = r12.T(r5)
            long r8 = U(r6)
            java.lang.Object r6 = androidx.datastore.preferences.protobuf.y3.O(r13, r8)
            java.util.List r6 = (java.util.List) r6
            androidx.datastore.preferences.protobuf.y2.s0(r7, r6, r14, r4)
            goto L_0x0522
        L_0x02cf:
            int r7 = r12.T(r5)
            long r8 = U(r6)
            java.lang.Object r6 = androidx.datastore.preferences.protobuf.y3.O(r13, r8)
            java.util.List r6 = (java.util.List) r6
            androidx.datastore.preferences.protobuf.y2.a0(r7, r6, r14, r4)
            goto L_0x0522
        L_0x02e2:
            int r7 = r12.T(r5)
            long r8 = U(r6)
            java.lang.Object r6 = androidx.datastore.preferences.protobuf.y3.O(r13, r8)
            java.util.List r6 = (java.util.List) r6
            androidx.datastore.preferences.protobuf.y2.D0(r7, r6, r14, r4)
            goto L_0x0522
        L_0x02f5:
            int r7 = r12.T(r5)
            long r8 = U(r6)
            java.lang.Object r6 = androidx.datastore.preferences.protobuf.y3.O(r13, r8)
            java.util.List r6 = (java.util.List) r6
            androidx.datastore.preferences.protobuf.y2.W(r7, r6, r14)
            goto L_0x0522
        L_0x0308:
            int r7 = r12.T(r5)
            long r8 = U(r6)
            java.lang.Object r6 = androidx.datastore.preferences.protobuf.y3.O(r13, r8)
            java.util.List r6 = (java.util.List) r6
            androidx.datastore.preferences.protobuf.w2 r8 = r12.t(r5)
            androidx.datastore.preferences.protobuf.y2.q0(r7, r6, r14, r8)
            goto L_0x0522
        L_0x031f:
            int r7 = r12.T(r5)
            long r8 = U(r6)
            java.lang.Object r6 = androidx.datastore.preferences.protobuf.y3.O(r13, r8)
            java.util.List r6 = (java.util.List) r6
            androidx.datastore.preferences.protobuf.y2.B0(r7, r6, r14)
            goto L_0x0522
        L_0x0332:
            int r7 = r12.T(r5)
            long r8 = U(r6)
            java.lang.Object r6 = androidx.datastore.preferences.protobuf.y3.O(r13, r8)
            java.util.List r6 = (java.util.List) r6
            androidx.datastore.preferences.protobuf.y2.U(r7, r6, r14, r4)
            goto L_0x0522
        L_0x0345:
            int r7 = r12.T(r5)
            long r8 = U(r6)
            java.lang.Object r6 = androidx.datastore.preferences.protobuf.y3.O(r13, r8)
            java.util.List r6 = (java.util.List) r6
            androidx.datastore.preferences.protobuf.y2.c0(r7, r6, r14, r4)
            goto L_0x0522
        L_0x0358:
            int r7 = r12.T(r5)
            long r8 = U(r6)
            java.lang.Object r6 = androidx.datastore.preferences.protobuf.y3.O(r13, r8)
            java.util.List r6 = (java.util.List) r6
            androidx.datastore.preferences.protobuf.y2.e0(r7, r6, r14, r4)
            goto L_0x0522
        L_0x036b:
            int r7 = r12.T(r5)
            long r8 = U(r6)
            java.lang.Object r6 = androidx.datastore.preferences.protobuf.y3.O(r13, r8)
            java.util.List r6 = (java.util.List) r6
            androidx.datastore.preferences.protobuf.y2.k0(r7, r6, r14, r4)
            goto L_0x0522
        L_0x037e:
            int r7 = r12.T(r5)
            long r8 = U(r6)
            java.lang.Object r6 = androidx.datastore.preferences.protobuf.y3.O(r13, r8)
            java.util.List r6 = (java.util.List) r6
            androidx.datastore.preferences.protobuf.y2.F0(r7, r6, r14, r4)
            goto L_0x0522
        L_0x0391:
            int r7 = r12.T(r5)
            long r8 = U(r6)
            java.lang.Object r6 = androidx.datastore.preferences.protobuf.y3.O(r13, r8)
            java.util.List r6 = (java.util.List) r6
            androidx.datastore.preferences.protobuf.y2.m0(r7, r6, r14, r4)
            goto L_0x0522
        L_0x03a4:
            int r7 = r12.T(r5)
            long r8 = U(r6)
            java.lang.Object r6 = androidx.datastore.preferences.protobuf.y3.O(r13, r8)
            java.util.List r6 = (java.util.List) r6
            androidx.datastore.preferences.protobuf.y2.g0(r7, r6, r14, r4)
            goto L_0x0522
        L_0x03b7:
            int r7 = r12.T(r5)
            long r8 = U(r6)
            java.lang.Object r6 = androidx.datastore.preferences.protobuf.y3.O(r13, r8)
            java.util.List r6 = (java.util.List) r6
            androidx.datastore.preferences.protobuf.y2.Y(r7, r6, r14, r4)
            goto L_0x0522
        L_0x03ca:
            boolean r8 = r12.B(r13, r5)
            if (r8 == 0) goto L_0x0522
        L_0x03d0:
            long r8 = U(r6)
            java.lang.Object r6 = androidx.datastore.preferences.protobuf.y3.O(r13, r8)
            androidx.datastore.preferences.protobuf.w2 r8 = r12.t(r5)
            r14.R(r7, r6, r8)
            goto L_0x0522
        L_0x03e1:
            boolean r8 = r12.B(r13, r5)
            if (r8 == 0) goto L_0x0522
            long r8 = U(r6)
            long r8 = K(r13, r8)
        L_0x03ef:
            r14.n(r7, r8)
            goto L_0x0522
        L_0x03f4:
            boolean r8 = r12.B(r13, r5)
            if (r8 == 0) goto L_0x0522
            long r8 = U(r6)
            int r6 = z(r13, r8)
        L_0x0402:
            r14.L(r7, r6)
            goto L_0x0522
        L_0x0407:
            boolean r8 = r12.B(r13, r5)
            if (r8 == 0) goto L_0x0522
            long r8 = U(r6)
            long r8 = K(r13, r8)
        L_0x0415:
            r14.j(r7, r8)
            goto L_0x0522
        L_0x041a:
            boolean r8 = r12.B(r13, r5)
            if (r8 == 0) goto L_0x0522
            long r8 = U(r6)
            int r6 = z(r13, r8)
        L_0x0428:
            r14.z(r7, r6)
            goto L_0x0522
        L_0x042d:
            boolean r8 = r12.B(r13, r5)
            if (r8 == 0) goto L_0x0522
            long r8 = U(r6)
            int r6 = z(r13, r8)
        L_0x043b:
            r14.I(r7, r6)
            goto L_0x0522
        L_0x0440:
            boolean r8 = r12.B(r13, r5)
            if (r8 == 0) goto L_0x0522
            long r8 = U(r6)
            int r6 = z(r13, r8)
        L_0x044e:
            r14.p(r7, r6)
            goto L_0x0522
        L_0x0453:
            boolean r8 = r12.B(r13, r5)
            if (r8 == 0) goto L_0x0522
        L_0x0459:
            long r8 = U(r6)
            java.lang.Object r6 = androidx.datastore.preferences.protobuf.y3.O(r13, r8)
            androidx.datastore.preferences.protobuf.ByteString r6 = (androidx.datastore.preferences.protobuf.ByteString) r6
            r14.O(r7, r6)
            goto L_0x0522
        L_0x0468:
            boolean r8 = r12.B(r13, r5)
            if (r8 == 0) goto L_0x0522
        L_0x046e:
            long r8 = U(r6)
            java.lang.Object r6 = androidx.datastore.preferences.protobuf.y3.O(r13, r8)
            androidx.datastore.preferences.protobuf.w2 r8 = r12.t(r5)
            r14.P(r7, r6, r8)
            goto L_0x0522
        L_0x047f:
            boolean r8 = r12.B(r13, r5)
            if (r8 == 0) goto L_0x0522
        L_0x0485:
            long r8 = U(r6)
            java.lang.Object r6 = androidx.datastore.preferences.protobuf.y3.O(r13, r8)
            r12.x0(r7, r6, r14)
            goto L_0x0522
        L_0x0492:
            boolean r8 = r12.B(r13, r5)
            if (r8 == 0) goto L_0x0522
            long r8 = U(r6)
            boolean r6 = j(r13, r8)
        L_0x04a0:
            r14.y(r7, r6)
            goto L_0x0522
        L_0x04a5:
            boolean r8 = r12.B(r13, r5)
            if (r8 == 0) goto L_0x0522
            long r8 = U(r6)
            int r6 = z(r13, r8)
        L_0x04b3:
            r14.c(r7, r6)
            goto L_0x0522
        L_0x04b7:
            boolean r8 = r12.B(r13, r5)
            if (r8 == 0) goto L_0x0522
            long r8 = U(r6)
            long r8 = K(r13, r8)
        L_0x04c5:
            r14.t(r7, r8)
            goto L_0x0522
        L_0x04c9:
            boolean r8 = r12.B(r13, r5)
            if (r8 == 0) goto L_0x0522
            long r8 = U(r6)
            int r6 = z(r13, r8)
        L_0x04d7:
            r14.i(r7, r6)
            goto L_0x0522
        L_0x04db:
            boolean r8 = r12.B(r13, r5)
            if (r8 == 0) goto L_0x0522
            long r8 = U(r6)
            long r8 = K(r13, r8)
        L_0x04e9:
            r14.g(r7, r8)
            goto L_0x0522
        L_0x04ed:
            boolean r8 = r12.B(r13, r5)
            if (r8 == 0) goto L_0x0522
            long r8 = U(r6)
            long r8 = K(r13, r8)
        L_0x04fb:
            r14.x(r7, r8)
            goto L_0x0522
        L_0x04ff:
            boolean r8 = r12.B(r13, r5)
            if (r8 == 0) goto L_0x0522
            long r8 = U(r6)
            float r6 = q(r13, r8)
        L_0x050d:
            r14.F(r7, r6)
            goto L_0x0522
        L_0x0511:
            boolean r8 = r12.B(r13, r5)
            if (r8 == 0) goto L_0x0522
            long r8 = U(r6)
            double r8 = m(r13, r8)
        L_0x051f:
            r14.q(r7, r8)
        L_0x0522:
            int r5 = r5 + 3
            goto L_0x0023
        L_0x0526:
            if (r2 == 0) goto L_0x053c
            androidx.datastore.preferences.protobuf.p0<?> r3 = r12.f10576p
            r3.j(r14, r2)
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x053a
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            goto L_0x0526
        L_0x053a:
            r2 = r1
            goto L_0x0526
        L_0x053c:
            androidx.datastore.preferences.protobuf.u3<?, ?> r0 = r12.f10575o
            r12.y0(r0, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.b2.u0(java.lang.Object, androidx.datastore.preferences.protobuf.Writer):void");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x03d6, code lost:
        r12.R(r5, androidx.datastore.preferences.protobuf.y3.O(r11, U(r4)), t(r3));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x03f5, code lost:
        r12.n(r5, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x0408, code lost:
        r12.L(r5, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:0x041b, code lost:
        r12.j(r5, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:119:0x042e, code lost:
        r12.z(r5, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x0441, code lost:
        r12.I(r5, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x0454, code lost:
        r12.p(r5, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:0x045f, code lost:
        r12.O(r5, (androidx.datastore.preferences.protobuf.ByteString) androidx.datastore.preferences.protobuf.y3.O(r11, U(r4)));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x0474, code lost:
        r12.P(r5, androidx.datastore.preferences.protobuf.y3.O(r11, U(r4)), t(r3));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:136:0x048b, code lost:
        x0(r5, androidx.datastore.preferences.protobuf.y3.O(r11, U(r4)), r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:140:0x04a6, code lost:
        r12.y(r5, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:0x04b9, code lost:
        r12.c(r5, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:148:0x04cb, code lost:
        r12.t(r5, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:152:0x04dd, code lost:
        r12.i(r5, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:156:0x04ef, code lost:
        r12.g(r5, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:160:0x0501, code lost:
        r12.x(r5, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:164:0x0513, code lost:
        r12.F(r5, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:168:0x0525, code lost:
        r12.q(r5, r6);
     */
    /* JADX WARNING: Removed duplicated region for block: B:171:0x052e  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void v0(T r11, androidx.datastore.preferences.protobuf.Writer r12) throws java.io.IOException {
        /*
            r10 = this;
            androidx.datastore.preferences.protobuf.u3<?, ?> r0 = r10.f10575o
            r10.y0(r0, r11, r12)
            boolean r0 = r10.f10566f
            r1 = 0
            if (r0 == 0) goto L_0x0021
            androidx.datastore.preferences.protobuf.p0<?> r0 = r10.f10576p
            androidx.datastore.preferences.protobuf.x0 r0 = r0.c(r11)
            boolean r2 = r0.C()
            if (r2 != 0) goto L_0x0021
            java.util.Iterator r0 = r0.r()
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            goto L_0x0023
        L_0x0021:
            r0 = r1
            r2 = r0
        L_0x0023:
            int[] r3 = r10.f10561a
            int r3 = r3.length
            int r3 = r3 + -3
        L_0x0028:
            if (r3 < 0) goto L_0x052c
            int r4 = r10.s0(r3)
            int r5 = r10.T(r3)
        L_0x0032:
            if (r2 == 0) goto L_0x0050
            androidx.datastore.preferences.protobuf.p0<?> r6 = r10.f10576p
            int r6 = r6.a(r2)
            if (r6 <= r5) goto L_0x0050
            androidx.datastore.preferences.protobuf.p0<?> r6 = r10.f10576p
            r6.j(r12, r2)
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x004e
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            goto L_0x0032
        L_0x004e:
            r2 = r1
            goto L_0x0032
        L_0x0050:
            int r6 = r0(r4)
            r7 = 1
            r8 = 0
            switch(r6) {
                case 0: goto L_0x0517;
                case 1: goto L_0x0505;
                case 2: goto L_0x04f3;
                case 3: goto L_0x04e1;
                case 4: goto L_0x04cf;
                case 5: goto L_0x04bd;
                case 6: goto L_0x04ab;
                case 7: goto L_0x0498;
                case 8: goto L_0x0485;
                case 9: goto L_0x046e;
                case 10: goto L_0x0459;
                case 11: goto L_0x0446;
                case 12: goto L_0x0433;
                case 13: goto L_0x0420;
                case 14: goto L_0x040d;
                case 15: goto L_0x03fa;
                case 16: goto L_0x03e7;
                case 17: goto L_0x03d0;
                case 18: goto L_0x03bd;
                case 19: goto L_0x03aa;
                case 20: goto L_0x0397;
                case 21: goto L_0x0384;
                case 22: goto L_0x0371;
                case 23: goto L_0x035e;
                case 24: goto L_0x034b;
                case 25: goto L_0x0338;
                case 26: goto L_0x0325;
                case 27: goto L_0x030e;
                case 28: goto L_0x02fb;
                case 29: goto L_0x02e8;
                case 30: goto L_0x02d5;
                case 31: goto L_0x02c2;
                case 32: goto L_0x02af;
                case 33: goto L_0x029c;
                case 34: goto L_0x0289;
                case 35: goto L_0x0276;
                case 36: goto L_0x0263;
                case 37: goto L_0x0250;
                case 38: goto L_0x023d;
                case 39: goto L_0x022a;
                case 40: goto L_0x0217;
                case 41: goto L_0x0204;
                case 42: goto L_0x01f1;
                case 43: goto L_0x01de;
                case 44: goto L_0x01cb;
                case 45: goto L_0x01b8;
                case 46: goto L_0x01a5;
                case 47: goto L_0x0192;
                case 48: goto L_0x017f;
                case 49: goto L_0x0168;
                case 50: goto L_0x015b;
                case 51: goto L_0x014b;
                case 52: goto L_0x013b;
                case 53: goto L_0x012b;
                case 54: goto L_0x011b;
                case 55: goto L_0x010b;
                case 56: goto L_0x00fb;
                case 57: goto L_0x00eb;
                case 58: goto L_0x00db;
                case 59: goto L_0x00d3;
                case 60: goto L_0x00cb;
                case 61: goto L_0x00c3;
                case 62: goto L_0x00b3;
                case 63: goto L_0x00a3;
                case 64: goto L_0x0093;
                case 65: goto L_0x0083;
                case 66: goto L_0x0073;
                case 67: goto L_0x0063;
                case 68: goto L_0x005b;
                default: goto L_0x0059;
            }
        L_0x0059:
            goto L_0x0528
        L_0x005b:
            boolean r6 = r10.H(r11, r5, r3)
            if (r6 == 0) goto L_0x0528
            goto L_0x03d6
        L_0x0063:
            boolean r6 = r10.H(r11, r5, r3)
            if (r6 == 0) goto L_0x0528
            long r6 = U(r4)
            long r6 = Z(r11, r6)
            goto L_0x03f5
        L_0x0073:
            boolean r6 = r10.H(r11, r5, r3)
            if (r6 == 0) goto L_0x0528
            long r6 = U(r4)
            int r4 = Y(r11, r6)
            goto L_0x0408
        L_0x0083:
            boolean r6 = r10.H(r11, r5, r3)
            if (r6 == 0) goto L_0x0528
            long r6 = U(r4)
            long r6 = Z(r11, r6)
            goto L_0x041b
        L_0x0093:
            boolean r6 = r10.H(r11, r5, r3)
            if (r6 == 0) goto L_0x0528
            long r6 = U(r4)
            int r4 = Y(r11, r6)
            goto L_0x042e
        L_0x00a3:
            boolean r6 = r10.H(r11, r5, r3)
            if (r6 == 0) goto L_0x0528
            long r6 = U(r4)
            int r4 = Y(r11, r6)
            goto L_0x0441
        L_0x00b3:
            boolean r6 = r10.H(r11, r5, r3)
            if (r6 == 0) goto L_0x0528
            long r6 = U(r4)
            int r4 = Y(r11, r6)
            goto L_0x0454
        L_0x00c3:
            boolean r6 = r10.H(r11, r5, r3)
            if (r6 == 0) goto L_0x0528
            goto L_0x045f
        L_0x00cb:
            boolean r6 = r10.H(r11, r5, r3)
            if (r6 == 0) goto L_0x0528
            goto L_0x0474
        L_0x00d3:
            boolean r6 = r10.H(r11, r5, r3)
            if (r6 == 0) goto L_0x0528
            goto L_0x048b
        L_0x00db:
            boolean r6 = r10.H(r11, r5, r3)
            if (r6 == 0) goto L_0x0528
            long r6 = U(r4)
            boolean r4 = V(r11, r6)
            goto L_0x04a6
        L_0x00eb:
            boolean r6 = r10.H(r11, r5, r3)
            if (r6 == 0) goto L_0x0528
            long r6 = U(r4)
            int r4 = Y(r11, r6)
            goto L_0x04b9
        L_0x00fb:
            boolean r6 = r10.H(r11, r5, r3)
            if (r6 == 0) goto L_0x0528
            long r6 = U(r4)
            long r6 = Z(r11, r6)
            goto L_0x04cb
        L_0x010b:
            boolean r6 = r10.H(r11, r5, r3)
            if (r6 == 0) goto L_0x0528
            long r6 = U(r4)
            int r4 = Y(r11, r6)
            goto L_0x04dd
        L_0x011b:
            boolean r6 = r10.H(r11, r5, r3)
            if (r6 == 0) goto L_0x0528
            long r6 = U(r4)
            long r6 = Z(r11, r6)
            goto L_0x04ef
        L_0x012b:
            boolean r6 = r10.H(r11, r5, r3)
            if (r6 == 0) goto L_0x0528
            long r6 = U(r4)
            long r6 = Z(r11, r6)
            goto L_0x0501
        L_0x013b:
            boolean r6 = r10.H(r11, r5, r3)
            if (r6 == 0) goto L_0x0528
            long r6 = U(r4)
            float r4 = X(r11, r6)
            goto L_0x0513
        L_0x014b:
            boolean r6 = r10.H(r11, r5, r3)
            if (r6 == 0) goto L_0x0528
            long r6 = U(r4)
            double r6 = W(r11, r6)
            goto L_0x0525
        L_0x015b:
            long r6 = U(r4)
            java.lang.Object r4 = androidx.datastore.preferences.protobuf.y3.O(r11, r6)
            r10.w0(r12, r5, r4, r3)
            goto L_0x0528
        L_0x0168:
            int r5 = r10.T(r3)
            long r6 = U(r4)
            java.lang.Object r4 = androidx.datastore.preferences.protobuf.y3.O(r11, r6)
            java.util.List r4 = (java.util.List) r4
            androidx.datastore.preferences.protobuf.w2 r6 = r10.t(r3)
            androidx.datastore.preferences.protobuf.y2.i0(r5, r4, r12, r6)
            goto L_0x0528
        L_0x017f:
            int r5 = r10.T(r3)
            long r8 = U(r4)
            java.lang.Object r4 = androidx.datastore.preferences.protobuf.y3.O(r11, r8)
            java.util.List r4 = (java.util.List) r4
            androidx.datastore.preferences.protobuf.y2.y0(r5, r4, r12, r7)
            goto L_0x0528
        L_0x0192:
            int r5 = r10.T(r3)
            long r8 = U(r4)
            java.lang.Object r4 = androidx.datastore.preferences.protobuf.y3.O(r11, r8)
            java.util.List r4 = (java.util.List) r4
            androidx.datastore.preferences.protobuf.y2.w0(r5, r4, r12, r7)
            goto L_0x0528
        L_0x01a5:
            int r5 = r10.T(r3)
            long r8 = U(r4)
            java.lang.Object r4 = androidx.datastore.preferences.protobuf.y3.O(r11, r8)
            java.util.List r4 = (java.util.List) r4
            androidx.datastore.preferences.protobuf.y2.u0(r5, r4, r12, r7)
            goto L_0x0528
        L_0x01b8:
            int r5 = r10.T(r3)
            long r8 = U(r4)
            java.lang.Object r4 = androidx.datastore.preferences.protobuf.y3.O(r11, r8)
            java.util.List r4 = (java.util.List) r4
            androidx.datastore.preferences.protobuf.y2.s0(r5, r4, r12, r7)
            goto L_0x0528
        L_0x01cb:
            int r5 = r10.T(r3)
            long r8 = U(r4)
            java.lang.Object r4 = androidx.datastore.preferences.protobuf.y3.O(r11, r8)
            java.util.List r4 = (java.util.List) r4
            androidx.datastore.preferences.protobuf.y2.a0(r5, r4, r12, r7)
            goto L_0x0528
        L_0x01de:
            int r5 = r10.T(r3)
            long r8 = U(r4)
            java.lang.Object r4 = androidx.datastore.preferences.protobuf.y3.O(r11, r8)
            java.util.List r4 = (java.util.List) r4
            androidx.datastore.preferences.protobuf.y2.D0(r5, r4, r12, r7)
            goto L_0x0528
        L_0x01f1:
            int r5 = r10.T(r3)
            long r8 = U(r4)
            java.lang.Object r4 = androidx.datastore.preferences.protobuf.y3.O(r11, r8)
            java.util.List r4 = (java.util.List) r4
            androidx.datastore.preferences.protobuf.y2.U(r5, r4, r12, r7)
            goto L_0x0528
        L_0x0204:
            int r5 = r10.T(r3)
            long r8 = U(r4)
            java.lang.Object r4 = androidx.datastore.preferences.protobuf.y3.O(r11, r8)
            java.util.List r4 = (java.util.List) r4
            androidx.datastore.preferences.protobuf.y2.c0(r5, r4, r12, r7)
            goto L_0x0528
        L_0x0217:
            int r5 = r10.T(r3)
            long r8 = U(r4)
            java.lang.Object r4 = androidx.datastore.preferences.protobuf.y3.O(r11, r8)
            java.util.List r4 = (java.util.List) r4
            androidx.datastore.preferences.protobuf.y2.e0(r5, r4, r12, r7)
            goto L_0x0528
        L_0x022a:
            int r5 = r10.T(r3)
            long r8 = U(r4)
            java.lang.Object r4 = androidx.datastore.preferences.protobuf.y3.O(r11, r8)
            java.util.List r4 = (java.util.List) r4
            androidx.datastore.preferences.protobuf.y2.k0(r5, r4, r12, r7)
            goto L_0x0528
        L_0x023d:
            int r5 = r10.T(r3)
            long r8 = U(r4)
            java.lang.Object r4 = androidx.datastore.preferences.protobuf.y3.O(r11, r8)
            java.util.List r4 = (java.util.List) r4
            androidx.datastore.preferences.protobuf.y2.F0(r5, r4, r12, r7)
            goto L_0x0528
        L_0x0250:
            int r5 = r10.T(r3)
            long r8 = U(r4)
            java.lang.Object r4 = androidx.datastore.preferences.protobuf.y3.O(r11, r8)
            java.util.List r4 = (java.util.List) r4
            androidx.datastore.preferences.protobuf.y2.m0(r5, r4, r12, r7)
            goto L_0x0528
        L_0x0263:
            int r5 = r10.T(r3)
            long r8 = U(r4)
            java.lang.Object r4 = androidx.datastore.preferences.protobuf.y3.O(r11, r8)
            java.util.List r4 = (java.util.List) r4
            androidx.datastore.preferences.protobuf.y2.g0(r5, r4, r12, r7)
            goto L_0x0528
        L_0x0276:
            int r5 = r10.T(r3)
            long r8 = U(r4)
            java.lang.Object r4 = androidx.datastore.preferences.protobuf.y3.O(r11, r8)
            java.util.List r4 = (java.util.List) r4
            androidx.datastore.preferences.protobuf.y2.Y(r5, r4, r12, r7)
            goto L_0x0528
        L_0x0289:
            int r5 = r10.T(r3)
            long r6 = U(r4)
            java.lang.Object r4 = androidx.datastore.preferences.protobuf.y3.O(r11, r6)
            java.util.List r4 = (java.util.List) r4
            androidx.datastore.preferences.protobuf.y2.y0(r5, r4, r12, r8)
            goto L_0x0528
        L_0x029c:
            int r5 = r10.T(r3)
            long r6 = U(r4)
            java.lang.Object r4 = androidx.datastore.preferences.protobuf.y3.O(r11, r6)
            java.util.List r4 = (java.util.List) r4
            androidx.datastore.preferences.protobuf.y2.w0(r5, r4, r12, r8)
            goto L_0x0528
        L_0x02af:
            int r5 = r10.T(r3)
            long r6 = U(r4)
            java.lang.Object r4 = androidx.datastore.preferences.protobuf.y3.O(r11, r6)
            java.util.List r4 = (java.util.List) r4
            androidx.datastore.preferences.protobuf.y2.u0(r5, r4, r12, r8)
            goto L_0x0528
        L_0x02c2:
            int r5 = r10.T(r3)
            long r6 = U(r4)
            java.lang.Object r4 = androidx.datastore.preferences.protobuf.y3.O(r11, r6)
            java.util.List r4 = (java.util.List) r4
            androidx.datastore.preferences.protobuf.y2.s0(r5, r4, r12, r8)
            goto L_0x0528
        L_0x02d5:
            int r5 = r10.T(r3)
            long r6 = U(r4)
            java.lang.Object r4 = androidx.datastore.preferences.protobuf.y3.O(r11, r6)
            java.util.List r4 = (java.util.List) r4
            androidx.datastore.preferences.protobuf.y2.a0(r5, r4, r12, r8)
            goto L_0x0528
        L_0x02e8:
            int r5 = r10.T(r3)
            long r6 = U(r4)
            java.lang.Object r4 = androidx.datastore.preferences.protobuf.y3.O(r11, r6)
            java.util.List r4 = (java.util.List) r4
            androidx.datastore.preferences.protobuf.y2.D0(r5, r4, r12, r8)
            goto L_0x0528
        L_0x02fb:
            int r5 = r10.T(r3)
            long r6 = U(r4)
            java.lang.Object r4 = androidx.datastore.preferences.protobuf.y3.O(r11, r6)
            java.util.List r4 = (java.util.List) r4
            androidx.datastore.preferences.protobuf.y2.W(r5, r4, r12)
            goto L_0x0528
        L_0x030e:
            int r5 = r10.T(r3)
            long r6 = U(r4)
            java.lang.Object r4 = androidx.datastore.preferences.protobuf.y3.O(r11, r6)
            java.util.List r4 = (java.util.List) r4
            androidx.datastore.preferences.protobuf.w2 r6 = r10.t(r3)
            androidx.datastore.preferences.protobuf.y2.q0(r5, r4, r12, r6)
            goto L_0x0528
        L_0x0325:
            int r5 = r10.T(r3)
            long r6 = U(r4)
            java.lang.Object r4 = androidx.datastore.preferences.protobuf.y3.O(r11, r6)
            java.util.List r4 = (java.util.List) r4
            androidx.datastore.preferences.protobuf.y2.B0(r5, r4, r12)
            goto L_0x0528
        L_0x0338:
            int r5 = r10.T(r3)
            long r6 = U(r4)
            java.lang.Object r4 = androidx.datastore.preferences.protobuf.y3.O(r11, r6)
            java.util.List r4 = (java.util.List) r4
            androidx.datastore.preferences.protobuf.y2.U(r5, r4, r12, r8)
            goto L_0x0528
        L_0x034b:
            int r5 = r10.T(r3)
            long r6 = U(r4)
            java.lang.Object r4 = androidx.datastore.preferences.protobuf.y3.O(r11, r6)
            java.util.List r4 = (java.util.List) r4
            androidx.datastore.preferences.protobuf.y2.c0(r5, r4, r12, r8)
            goto L_0x0528
        L_0x035e:
            int r5 = r10.T(r3)
            long r6 = U(r4)
            java.lang.Object r4 = androidx.datastore.preferences.protobuf.y3.O(r11, r6)
            java.util.List r4 = (java.util.List) r4
            androidx.datastore.preferences.protobuf.y2.e0(r5, r4, r12, r8)
            goto L_0x0528
        L_0x0371:
            int r5 = r10.T(r3)
            long r6 = U(r4)
            java.lang.Object r4 = androidx.datastore.preferences.protobuf.y3.O(r11, r6)
            java.util.List r4 = (java.util.List) r4
            androidx.datastore.preferences.protobuf.y2.k0(r5, r4, r12, r8)
            goto L_0x0528
        L_0x0384:
            int r5 = r10.T(r3)
            long r6 = U(r4)
            java.lang.Object r4 = androidx.datastore.preferences.protobuf.y3.O(r11, r6)
            java.util.List r4 = (java.util.List) r4
            androidx.datastore.preferences.protobuf.y2.F0(r5, r4, r12, r8)
            goto L_0x0528
        L_0x0397:
            int r5 = r10.T(r3)
            long r6 = U(r4)
            java.lang.Object r4 = androidx.datastore.preferences.protobuf.y3.O(r11, r6)
            java.util.List r4 = (java.util.List) r4
            androidx.datastore.preferences.protobuf.y2.m0(r5, r4, r12, r8)
            goto L_0x0528
        L_0x03aa:
            int r5 = r10.T(r3)
            long r6 = U(r4)
            java.lang.Object r4 = androidx.datastore.preferences.protobuf.y3.O(r11, r6)
            java.util.List r4 = (java.util.List) r4
            androidx.datastore.preferences.protobuf.y2.g0(r5, r4, r12, r8)
            goto L_0x0528
        L_0x03bd:
            int r5 = r10.T(r3)
            long r6 = U(r4)
            java.lang.Object r4 = androidx.datastore.preferences.protobuf.y3.O(r11, r6)
            java.util.List r4 = (java.util.List) r4
            androidx.datastore.preferences.protobuf.y2.Y(r5, r4, r12, r8)
            goto L_0x0528
        L_0x03d0:
            boolean r6 = r10.B(r11, r3)
            if (r6 == 0) goto L_0x0528
        L_0x03d6:
            long r6 = U(r4)
            java.lang.Object r4 = androidx.datastore.preferences.protobuf.y3.O(r11, r6)
            androidx.datastore.preferences.protobuf.w2 r6 = r10.t(r3)
            r12.R(r5, r4, r6)
            goto L_0x0528
        L_0x03e7:
            boolean r6 = r10.B(r11, r3)
            if (r6 == 0) goto L_0x0528
            long r6 = U(r4)
            long r6 = K(r11, r6)
        L_0x03f5:
            r12.n(r5, r6)
            goto L_0x0528
        L_0x03fa:
            boolean r6 = r10.B(r11, r3)
            if (r6 == 0) goto L_0x0528
            long r6 = U(r4)
            int r4 = z(r11, r6)
        L_0x0408:
            r12.L(r5, r4)
            goto L_0x0528
        L_0x040d:
            boolean r6 = r10.B(r11, r3)
            if (r6 == 0) goto L_0x0528
            long r6 = U(r4)
            long r6 = K(r11, r6)
        L_0x041b:
            r12.j(r5, r6)
            goto L_0x0528
        L_0x0420:
            boolean r6 = r10.B(r11, r3)
            if (r6 == 0) goto L_0x0528
            long r6 = U(r4)
            int r4 = z(r11, r6)
        L_0x042e:
            r12.z(r5, r4)
            goto L_0x0528
        L_0x0433:
            boolean r6 = r10.B(r11, r3)
            if (r6 == 0) goto L_0x0528
            long r6 = U(r4)
            int r4 = z(r11, r6)
        L_0x0441:
            r12.I(r5, r4)
            goto L_0x0528
        L_0x0446:
            boolean r6 = r10.B(r11, r3)
            if (r6 == 0) goto L_0x0528
            long r6 = U(r4)
            int r4 = z(r11, r6)
        L_0x0454:
            r12.p(r5, r4)
            goto L_0x0528
        L_0x0459:
            boolean r6 = r10.B(r11, r3)
            if (r6 == 0) goto L_0x0528
        L_0x045f:
            long r6 = U(r4)
            java.lang.Object r4 = androidx.datastore.preferences.protobuf.y3.O(r11, r6)
            androidx.datastore.preferences.protobuf.ByteString r4 = (androidx.datastore.preferences.protobuf.ByteString) r4
            r12.O(r5, r4)
            goto L_0x0528
        L_0x046e:
            boolean r6 = r10.B(r11, r3)
            if (r6 == 0) goto L_0x0528
        L_0x0474:
            long r6 = U(r4)
            java.lang.Object r4 = androidx.datastore.preferences.protobuf.y3.O(r11, r6)
            androidx.datastore.preferences.protobuf.w2 r6 = r10.t(r3)
            r12.P(r5, r4, r6)
            goto L_0x0528
        L_0x0485:
            boolean r6 = r10.B(r11, r3)
            if (r6 == 0) goto L_0x0528
        L_0x048b:
            long r6 = U(r4)
            java.lang.Object r4 = androidx.datastore.preferences.protobuf.y3.O(r11, r6)
            r10.x0(r5, r4, r12)
            goto L_0x0528
        L_0x0498:
            boolean r6 = r10.B(r11, r3)
            if (r6 == 0) goto L_0x0528
            long r6 = U(r4)
            boolean r4 = j(r11, r6)
        L_0x04a6:
            r12.y(r5, r4)
            goto L_0x0528
        L_0x04ab:
            boolean r6 = r10.B(r11, r3)
            if (r6 == 0) goto L_0x0528
            long r6 = U(r4)
            int r4 = z(r11, r6)
        L_0x04b9:
            r12.c(r5, r4)
            goto L_0x0528
        L_0x04bd:
            boolean r6 = r10.B(r11, r3)
            if (r6 == 0) goto L_0x0528
            long r6 = U(r4)
            long r6 = K(r11, r6)
        L_0x04cb:
            r12.t(r5, r6)
            goto L_0x0528
        L_0x04cf:
            boolean r6 = r10.B(r11, r3)
            if (r6 == 0) goto L_0x0528
            long r6 = U(r4)
            int r4 = z(r11, r6)
        L_0x04dd:
            r12.i(r5, r4)
            goto L_0x0528
        L_0x04e1:
            boolean r6 = r10.B(r11, r3)
            if (r6 == 0) goto L_0x0528
            long r6 = U(r4)
            long r6 = K(r11, r6)
        L_0x04ef:
            r12.g(r5, r6)
            goto L_0x0528
        L_0x04f3:
            boolean r6 = r10.B(r11, r3)
            if (r6 == 0) goto L_0x0528
            long r6 = U(r4)
            long r6 = K(r11, r6)
        L_0x0501:
            r12.x(r5, r6)
            goto L_0x0528
        L_0x0505:
            boolean r6 = r10.B(r11, r3)
            if (r6 == 0) goto L_0x0528
            long r6 = U(r4)
            float r4 = q(r11, r6)
        L_0x0513:
            r12.F(r5, r4)
            goto L_0x0528
        L_0x0517:
            boolean r6 = r10.B(r11, r3)
            if (r6 == 0) goto L_0x0528
            long r6 = U(r4)
            double r6 = m(r11, r6)
        L_0x0525:
            r12.q(r5, r6)
        L_0x0528:
            int r3 = r3 + -3
            goto L_0x0028
        L_0x052c:
            if (r2 == 0) goto L_0x0543
            androidx.datastore.preferences.protobuf.p0<?> r11 = r10.f10576p
            r11.j(r12, r2)
            boolean r11 = r0.hasNext()
            if (r11 == 0) goto L_0x0541
            java.lang.Object r11 = r0.next()
            java.util.Map$Entry r11 = (java.util.Map.Entry) r11
            r2 = r11
            goto L_0x052c
        L_0x0541:
            r2 = r1
            goto L_0x052c
        L_0x0543:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.b2.v0(java.lang.Object, androidx.datastore.preferences.protobuf.Writer):void");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x01e0, code lost:
        if (r0.f10569i != false) goto L_0x025a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x01f2, code lost:
        if (r0.f10569i != false) goto L_0x025a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x0203, code lost:
        if (r0.f10569i != false) goto L_0x025a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x0214, code lost:
        if (r0.f10569i != false) goto L_0x025a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x0225, code lost:
        if (r0.f10569i != false) goto L_0x025a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:120:0x0236, code lost:
        if (r0.f10569i != false) goto L_0x025a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:0x0247, code lost:
        if (r0.f10569i != false) goto L_0x025a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:128:0x0258, code lost:
        if (r0.f10569i != false) goto L_0x025a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:129:0x025a, code lost:
        r2.putInt(r1, (long) r11, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:0x025e, code lost:
        r4 = (androidx.datastore.preferences.protobuf.CodedOutputStream.X0(r9) + androidx.datastore.preferences.protobuf.CodedOutputStream.Z0(r3)) + r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:0x030b, code lost:
        r6 = r6 + r3;
        r10 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:0x0320, code lost:
        if ((r7 & r14) != 0) goto L_0x0322;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x0322, code lost:
        r3 = androidx.datastore.preferences.protobuf.CodedOutputStream.t0(r9, (androidx.datastore.preferences.protobuf.y1) r2.getObject(r1, r12), t(r5));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x0339, code lost:
        r3 = androidx.datastore.preferences.protobuf.CodedOutputStream.T0(r9, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:158:0x0346, code lost:
        r3 = androidx.datastore.preferences.protobuf.CodedOutputStream.R0(r9, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:160:0x034d, code lost:
        if ((r7 & r14) != 0) goto L_0x034f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:161:0x034f, code lost:
        r3 = androidx.datastore.preferences.protobuf.CodedOutputStream.P0(r9, 0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:163:0x0356, code lost:
        if ((r7 & r14) != 0) goto L_0x0358;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:164:0x0358, code lost:
        r4 = androidx.datastore.preferences.protobuf.CodedOutputStream.N0(r9, 0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:165:0x035d, code lost:
        r6 = r6 + r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:169:0x0367, code lost:
        r3 = androidx.datastore.preferences.protobuf.CodedOutputStream.k0(r9, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:173:0x0374, code lost:
        r3 = androidx.datastore.preferences.protobuf.CodedOutputStream.Y0(r9, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:175:0x037b, code lost:
        if ((r7 & r14) != 0) goto L_0x037d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:176:0x037d, code lost:
        r3 = androidx.datastore.preferences.protobuf.CodedOutputStream.g0(r9, (androidx.datastore.preferences.protobuf.ByteString) r2.getObject(r1, r12));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:178:0x038a, code lost:
        if ((r7 & r14) != 0) goto L_0x038c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:179:0x038c, code lost:
        r3 = androidx.datastore.preferences.protobuf.y2.p(r9, r2.getObject(r1, r12), t(r5));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:187:0x03b7, code lost:
        if ((r7 & r14) != 0) goto L_0x03b9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:188:0x03b9, code lost:
        r3 = androidx.datastore.preferences.protobuf.CodedOutputStream.a0(r9, true);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:211:0x0414, code lost:
        r5 = r5 + 3;
        r4 = r16;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0069, code lost:
        if (H(r1, r9, r5) != false) goto L_0x0322;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0089, code lost:
        if (H(r1, r9, r5) != false) goto L_0x034f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0091, code lost:
        if (H(r1, r9, r5) != false) goto L_0x0358;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00b1, code lost:
        if (H(r1, r9, r5) != false) goto L_0x037d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00b9, code lost:
        if (H(r1, r9, r5) != false) goto L_0x038c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00df, code lost:
        if (H(r1, r9, r5) != false) goto L_0x03b9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x0174, code lost:
        if (r0.f10569i != false) goto L_0x025a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0186, code lost:
        if (r0.f10569i != false) goto L_0x025a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x0198, code lost:
        if (r0.f10569i != false) goto L_0x025a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x01aa, code lost:
        if (r0.f10569i != false) goto L_0x025a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x01bc, code lost:
        if (r0.f10569i != false) goto L_0x025a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x01ce, code lost:
        if (r0.f10569i != false) goto L_0x025a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int w(T r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            sun.misc.Unsafe r2 = f10560z
            r4 = -1
            r5 = 0
            r6 = 0
            r7 = 0
        L_0x000a:
            int[] r8 = r0.f10561a
            int r8 = r8.length
            if (r5 >= r8) goto L_0x041a
            int r8 = r0.s0(r5)
            int r9 = r0.T(r5)
            int r10 = r0(r8)
            r11 = 17
            r12 = 1048575(0xfffff, float:1.469367E-39)
            r13 = 1
            if (r10 > r11) goto L_0x0039
            int[] r11 = r0.f10561a
            int r14 = r5 + 2
            r11 = r11[r14]
            r12 = r12 & r11
            int r14 = r11 >>> 20
            int r14 = r13 << r14
            r15 = r14
            if (r12 == r4) goto L_0x0037
            long r13 = (long) r12
            int r7 = r2.getInt(r1, r13)
            r4 = r12
        L_0x0037:
            r14 = r15
            goto L_0x0057
        L_0x0039:
            boolean r11 = r0.f10569i
            if (r11 == 0) goto L_0x0055
            androidx.datastore.preferences.protobuf.FieldType r11 = androidx.datastore.preferences.protobuf.FieldType.DOUBLE_LIST_PACKED
            int r11 = r11.id()
            if (r10 < r11) goto L_0x0055
            androidx.datastore.preferences.protobuf.FieldType r11 = androidx.datastore.preferences.protobuf.FieldType.SINT64_LIST_PACKED
            int r11 = r11.id()
            if (r10 > r11) goto L_0x0055
            int[] r11 = r0.f10561a
            int r13 = r5 + 2
            r11 = r11[r13]
            r11 = r11 & r12
            goto L_0x0056
        L_0x0055:
            r11 = 0
        L_0x0056:
            r14 = 0
        L_0x0057:
            long r12 = U(r8)
            r8 = 0
            r16 = r4
            r3 = 0
            switch(r10) {
                case 0: goto L_0x0408;
                case 1: goto L_0x03fe;
                case 2: goto L_0x03f0;
                case 3: goto L_0x03e2;
                case 4: goto L_0x03d4;
                case 5: goto L_0x03ca;
                case 6: goto L_0x03c0;
                case 7: goto L_0x03b5;
                case 8: goto L_0x0399;
                case 9: goto L_0x0388;
                case 10: goto L_0x0379;
                case 11: goto L_0x036c;
                case 12: goto L_0x035f;
                case 13: goto L_0x0354;
                case 14: goto L_0x034b;
                case 15: goto L_0x033e;
                case 16: goto L_0x0331;
                case 17: goto L_0x031e;
                case 18: goto L_0x030f;
                case 19: goto L_0x0300;
                case 20: goto L_0x02f4;
                case 21: goto L_0x02e8;
                case 22: goto L_0x02dc;
                case 23: goto L_0x02d0;
                case 24: goto L_0x0300;
                case 25: goto L_0x02c4;
                case 26: goto L_0x02b9;
                case 27: goto L_0x02aa;
                case 28: goto L_0x029e;
                case 29: goto L_0x0291;
                case 30: goto L_0x0284;
                case 31: goto L_0x0300;
                case 32: goto L_0x02d0;
                case 33: goto L_0x0277;
                case 34: goto L_0x026a;
                case 35: goto L_0x024a;
                case 36: goto L_0x0239;
                case 37: goto L_0x0228;
                case 38: goto L_0x0217;
                case 39: goto L_0x0206;
                case 40: goto L_0x01f5;
                case 41: goto L_0x01e4;
                case 42: goto L_0x01d2;
                case 43: goto L_0x01c0;
                case 44: goto L_0x01ae;
                case 45: goto L_0x019c;
                case 46: goto L_0x018a;
                case 47: goto L_0x0178;
                case 48: goto L_0x0166;
                case 49: goto L_0x0156;
                case 50: goto L_0x0146;
                case 51: goto L_0x0138;
                case 52: goto L_0x012c;
                case 53: goto L_0x011c;
                case 54: goto L_0x010c;
                case 55: goto L_0x00fc;
                case 56: goto L_0x00f0;
                case 57: goto L_0x00e3;
                case 58: goto L_0x00db;
                case 59: goto L_0x00bd;
                case 60: goto L_0x00b5;
                case 61: goto L_0x00ad;
                case 62: goto L_0x00a1;
                case 63: goto L_0x0095;
                case 64: goto L_0x008d;
                case 65: goto L_0x0085;
                case 66: goto L_0x0079;
                case 67: goto L_0x006d;
                case 68: goto L_0x0065;
                default: goto L_0x0063;
            }
        L_0x0063:
            goto L_0x031b
        L_0x0065:
            boolean r3 = r0.H(r1, r9, r5)
            if (r3 == 0) goto L_0x031b
            goto L_0x0322
        L_0x006d:
            boolean r3 = r0.H(r1, r9, r5)
            if (r3 == 0) goto L_0x031b
            long r3 = Z(r1, r12)
            goto L_0x0339
        L_0x0079:
            boolean r3 = r0.H(r1, r9, r5)
            if (r3 == 0) goto L_0x031b
            int r3 = Y(r1, r12)
            goto L_0x0346
        L_0x0085:
            boolean r8 = r0.H(r1, r9, r5)
            if (r8 == 0) goto L_0x031b
            goto L_0x034f
        L_0x008d:
            boolean r3 = r0.H(r1, r9, r5)
            if (r3 == 0) goto L_0x031b
            goto L_0x0358
        L_0x0095:
            boolean r3 = r0.H(r1, r9, r5)
            if (r3 == 0) goto L_0x031b
            int r3 = Y(r1, r12)
            goto L_0x0367
        L_0x00a1:
            boolean r3 = r0.H(r1, r9, r5)
            if (r3 == 0) goto L_0x031b
            int r3 = Y(r1, r12)
            goto L_0x0374
        L_0x00ad:
            boolean r3 = r0.H(r1, r9, r5)
            if (r3 == 0) goto L_0x031b
            goto L_0x037d
        L_0x00b5:
            boolean r3 = r0.H(r1, r9, r5)
            if (r3 == 0) goto L_0x031b
            goto L_0x038c
        L_0x00bd:
            boolean r3 = r0.H(r1, r9, r5)
            if (r3 == 0) goto L_0x031b
            java.lang.Object r3 = r2.getObject(r1, r12)
            boolean r4 = r3 instanceof androidx.datastore.preferences.protobuf.ByteString
            if (r4 == 0) goto L_0x00d3
            androidx.datastore.preferences.protobuf.ByteString r3 = (androidx.datastore.preferences.protobuf.ByteString) r3
            int r3 = androidx.datastore.preferences.protobuf.CodedOutputStream.g0(r9, r3)
            goto L_0x031a
        L_0x00d3:
            java.lang.String r3 = (java.lang.String) r3
            int r3 = androidx.datastore.preferences.protobuf.CodedOutputStream.V0(r9, r3)
            goto L_0x031a
        L_0x00db:
            boolean r3 = r0.H(r1, r9, r5)
            if (r3 == 0) goto L_0x031b
            goto L_0x03b9
        L_0x00e3:
            boolean r3 = r0.H(r1, r9, r5)
            if (r3 == 0) goto L_0x031b
            r3 = 0
            int r4 = androidx.datastore.preferences.protobuf.CodedOutputStream.m0(r9, r3)
            goto L_0x035d
        L_0x00f0:
            boolean r8 = r0.H(r1, r9, r5)
            if (r8 == 0) goto L_0x031b
            int r3 = androidx.datastore.preferences.protobuf.CodedOutputStream.o0(r9, r3)
            goto L_0x031a
        L_0x00fc:
            boolean r3 = r0.H(r1, r9, r5)
            if (r3 == 0) goto L_0x031b
            int r3 = Y(r1, r12)
            int r3 = androidx.datastore.preferences.protobuf.CodedOutputStream.w0(r9, r3)
            goto L_0x031a
        L_0x010c:
            boolean r3 = r0.H(r1, r9, r5)
            if (r3 == 0) goto L_0x031b
            long r3 = Z(r1, r12)
            int r3 = androidx.datastore.preferences.protobuf.CodedOutputStream.a1(r9, r3)
            goto L_0x031a
        L_0x011c:
            boolean r3 = r0.H(r1, r9, r5)
            if (r3 == 0) goto L_0x031b
            long r3 = Z(r1, r12)
            int r3 = androidx.datastore.preferences.protobuf.CodedOutputStream.y0(r9, r3)
            goto L_0x031a
        L_0x012c:
            boolean r3 = r0.H(r1, r9, r5)
            if (r3 == 0) goto L_0x031b
            int r3 = androidx.datastore.preferences.protobuf.CodedOutputStream.q0(r9, r8)
            goto L_0x031a
        L_0x0138:
            boolean r3 = r0.H(r1, r9, r5)
            if (r3 == 0) goto L_0x031b
            r3 = 0
            int r3 = androidx.datastore.preferences.protobuf.CodedOutputStream.i0(r9, r3)
            goto L_0x031a
        L_0x0146:
            androidx.datastore.preferences.protobuf.t1 r3 = r0.f10577q
            java.lang.Object r4 = r2.getObject(r1, r12)
            java.lang.Object r8 = r0.s(r5)
            int r3 = r3.g(r9, r4, r8)
            goto L_0x031a
        L_0x0156:
            java.lang.Object r3 = r2.getObject(r1, r12)
            java.util.List r3 = (java.util.List) r3
            androidx.datastore.preferences.protobuf.w2 r4 = r0.t(r5)
            int r3 = androidx.datastore.preferences.protobuf.y2.k(r9, r3, r4)
            goto L_0x031a
        L_0x0166:
            java.lang.Object r3 = r2.getObject(r1, r12)
            java.util.List r3 = (java.util.List) r3
            int r3 = androidx.datastore.preferences.protobuf.y2.v(r3)
            if (r3 <= 0) goto L_0x031b
            boolean r4 = r0.f10569i
            if (r4 == 0) goto L_0x025e
            goto L_0x025a
        L_0x0178:
            java.lang.Object r3 = r2.getObject(r1, r12)
            java.util.List r3 = (java.util.List) r3
            int r3 = androidx.datastore.preferences.protobuf.y2.t(r3)
            if (r3 <= 0) goto L_0x031b
            boolean r4 = r0.f10569i
            if (r4 == 0) goto L_0x025e
            goto L_0x025a
        L_0x018a:
            java.lang.Object r3 = r2.getObject(r1, r12)
            java.util.List r3 = (java.util.List) r3
            int r3 = androidx.datastore.preferences.protobuf.y2.i(r3)
            if (r3 <= 0) goto L_0x031b
            boolean r4 = r0.f10569i
            if (r4 == 0) goto L_0x025e
            goto L_0x025a
        L_0x019c:
            java.lang.Object r3 = r2.getObject(r1, r12)
            java.util.List r3 = (java.util.List) r3
            int r3 = androidx.datastore.preferences.protobuf.y2.g(r3)
            if (r3 <= 0) goto L_0x031b
            boolean r4 = r0.f10569i
            if (r4 == 0) goto L_0x025e
            goto L_0x025a
        L_0x01ae:
            java.lang.Object r3 = r2.getObject(r1, r12)
            java.util.List r3 = (java.util.List) r3
            int r3 = androidx.datastore.preferences.protobuf.y2.e(r3)
            if (r3 <= 0) goto L_0x031b
            boolean r4 = r0.f10569i
            if (r4 == 0) goto L_0x025e
            goto L_0x025a
        L_0x01c0:
            java.lang.Object r3 = r2.getObject(r1, r12)
            java.util.List r3 = (java.util.List) r3
            int r3 = androidx.datastore.preferences.protobuf.y2.y(r3)
            if (r3 <= 0) goto L_0x031b
            boolean r4 = r0.f10569i
            if (r4 == 0) goto L_0x025e
            goto L_0x025a
        L_0x01d2:
            java.lang.Object r3 = r2.getObject(r1, r12)
            java.util.List r3 = (java.util.List) r3
            int r3 = androidx.datastore.preferences.protobuf.y2.b(r3)
            if (r3 <= 0) goto L_0x031b
            boolean r4 = r0.f10569i
            if (r4 == 0) goto L_0x025e
            goto L_0x025a
        L_0x01e4:
            java.lang.Object r3 = r2.getObject(r1, r12)
            java.util.List r3 = (java.util.List) r3
            int r3 = androidx.datastore.preferences.protobuf.y2.g(r3)
            if (r3 <= 0) goto L_0x031b
            boolean r4 = r0.f10569i
            if (r4 == 0) goto L_0x025e
            goto L_0x025a
        L_0x01f5:
            java.lang.Object r3 = r2.getObject(r1, r12)
            java.util.List r3 = (java.util.List) r3
            int r3 = androidx.datastore.preferences.protobuf.y2.i(r3)
            if (r3 <= 0) goto L_0x031b
            boolean r4 = r0.f10569i
            if (r4 == 0) goto L_0x025e
            goto L_0x025a
        L_0x0206:
            java.lang.Object r3 = r2.getObject(r1, r12)
            java.util.List r3 = (java.util.List) r3
            int r3 = androidx.datastore.preferences.protobuf.y2.m(r3)
            if (r3 <= 0) goto L_0x031b
            boolean r4 = r0.f10569i
            if (r4 == 0) goto L_0x025e
            goto L_0x025a
        L_0x0217:
            java.lang.Object r3 = r2.getObject(r1, r12)
            java.util.List r3 = (java.util.List) r3
            int r3 = androidx.datastore.preferences.protobuf.y2.A(r3)
            if (r3 <= 0) goto L_0x031b
            boolean r4 = r0.f10569i
            if (r4 == 0) goto L_0x025e
            goto L_0x025a
        L_0x0228:
            java.lang.Object r3 = r2.getObject(r1, r12)
            java.util.List r3 = (java.util.List) r3
            int r3 = androidx.datastore.preferences.protobuf.y2.o(r3)
            if (r3 <= 0) goto L_0x031b
            boolean r4 = r0.f10569i
            if (r4 == 0) goto L_0x025e
            goto L_0x025a
        L_0x0239:
            java.lang.Object r3 = r2.getObject(r1, r12)
            java.util.List r3 = (java.util.List) r3
            int r3 = androidx.datastore.preferences.protobuf.y2.g(r3)
            if (r3 <= 0) goto L_0x031b
            boolean r4 = r0.f10569i
            if (r4 == 0) goto L_0x025e
            goto L_0x025a
        L_0x024a:
            java.lang.Object r3 = r2.getObject(r1, r12)
            java.util.List r3 = (java.util.List) r3
            int r3 = androidx.datastore.preferences.protobuf.y2.i(r3)
            if (r3 <= 0) goto L_0x031b
            boolean r4 = r0.f10569i
            if (r4 == 0) goto L_0x025e
        L_0x025a:
            long r10 = (long) r11
            r2.putInt(r1, r10, r3)
        L_0x025e:
            int r4 = androidx.datastore.preferences.protobuf.CodedOutputStream.X0(r9)
            int r8 = androidx.datastore.preferences.protobuf.CodedOutputStream.Z0(r3)
            int r4 = r4 + r8
            int r4 = r4 + r3
            goto L_0x035d
        L_0x026a:
            java.lang.Object r3 = r2.getObject(r1, r12)
            java.util.List r3 = (java.util.List) r3
            r4 = 0
            int r3 = androidx.datastore.preferences.protobuf.y2.u(r9, r3, r4)
            goto L_0x030b
        L_0x0277:
            r4 = 0
            java.lang.Object r3 = r2.getObject(r1, r12)
            java.util.List r3 = (java.util.List) r3
            int r3 = androidx.datastore.preferences.protobuf.y2.s(r9, r3, r4)
            goto L_0x030b
        L_0x0284:
            r4 = 0
            java.lang.Object r3 = r2.getObject(r1, r12)
            java.util.List r3 = (java.util.List) r3
            int r3 = androidx.datastore.preferences.protobuf.y2.d(r9, r3, r4)
            goto L_0x030b
        L_0x0291:
            r4 = 0
            java.lang.Object r3 = r2.getObject(r1, r12)
            java.util.List r3 = (java.util.List) r3
            int r3 = androidx.datastore.preferences.protobuf.y2.x(r9, r3, r4)
            goto L_0x031a
        L_0x029e:
            java.lang.Object r3 = r2.getObject(r1, r12)
            java.util.List r3 = (java.util.List) r3
            int r3 = androidx.datastore.preferences.protobuf.y2.c(r9, r3)
            goto L_0x031a
        L_0x02aa:
            java.lang.Object r3 = r2.getObject(r1, r12)
            java.util.List r3 = (java.util.List) r3
            androidx.datastore.preferences.protobuf.w2 r4 = r0.t(r5)
            int r3 = androidx.datastore.preferences.protobuf.y2.r(r9, r3, r4)
            goto L_0x031a
        L_0x02b9:
            java.lang.Object r3 = r2.getObject(r1, r12)
            java.util.List r3 = (java.util.List) r3
            int r3 = androidx.datastore.preferences.protobuf.y2.w(r9, r3)
            goto L_0x031a
        L_0x02c4:
            java.lang.Object r3 = r2.getObject(r1, r12)
            java.util.List r3 = (java.util.List) r3
            r4 = 0
            int r3 = androidx.datastore.preferences.protobuf.y2.a(r9, r3, r4)
            goto L_0x030b
        L_0x02d0:
            r4 = 0
            java.lang.Object r3 = r2.getObject(r1, r12)
            java.util.List r3 = (java.util.List) r3
            int r3 = androidx.datastore.preferences.protobuf.y2.h(r9, r3, r4)
            goto L_0x030b
        L_0x02dc:
            r4 = 0
            java.lang.Object r3 = r2.getObject(r1, r12)
            java.util.List r3 = (java.util.List) r3
            int r3 = androidx.datastore.preferences.protobuf.y2.l(r9, r3, r4)
            goto L_0x030b
        L_0x02e8:
            r4 = 0
            java.lang.Object r3 = r2.getObject(r1, r12)
            java.util.List r3 = (java.util.List) r3
            int r3 = androidx.datastore.preferences.protobuf.y2.z(r9, r3, r4)
            goto L_0x030b
        L_0x02f4:
            r4 = 0
            java.lang.Object r3 = r2.getObject(r1, r12)
            java.util.List r3 = (java.util.List) r3
            int r3 = androidx.datastore.preferences.protobuf.y2.n(r9, r3, r4)
            goto L_0x030b
        L_0x0300:
            r4 = 0
            java.lang.Object r3 = r2.getObject(r1, r12)
            java.util.List r3 = (java.util.List) r3
            int r3 = androidx.datastore.preferences.protobuf.y2.f(r9, r3, r4)
        L_0x030b:
            int r6 = r6 + r3
            r10 = r4
            goto L_0x0414
        L_0x030f:
            r4 = 0
            java.lang.Object r3 = r2.getObject(r1, r12)
            java.util.List r3 = (java.util.List) r3
            int r3 = androidx.datastore.preferences.protobuf.y2.h(r9, r3, r4)
        L_0x031a:
            int r6 = r6 + r3
        L_0x031b:
            r10 = 0
            goto L_0x0414
        L_0x031e:
            r3 = r7 & r14
            if (r3 == 0) goto L_0x031b
        L_0x0322:
            java.lang.Object r3 = r2.getObject(r1, r12)
            androidx.datastore.preferences.protobuf.y1 r3 = (androidx.datastore.preferences.protobuf.y1) r3
            androidx.datastore.preferences.protobuf.w2 r4 = r0.t(r5)
            int r3 = androidx.datastore.preferences.protobuf.CodedOutputStream.t0(r9, r3, r4)
            goto L_0x031a
        L_0x0331:
            r3 = r7 & r14
            if (r3 == 0) goto L_0x031b
            long r3 = r2.getLong(r1, r12)
        L_0x0339:
            int r3 = androidx.datastore.preferences.protobuf.CodedOutputStream.T0(r9, r3)
            goto L_0x031a
        L_0x033e:
            r3 = r7 & r14
            if (r3 == 0) goto L_0x031b
            int r3 = r2.getInt(r1, r12)
        L_0x0346:
            int r3 = androidx.datastore.preferences.protobuf.CodedOutputStream.R0(r9, r3)
            goto L_0x031a
        L_0x034b:
            r8 = r7 & r14
            if (r8 == 0) goto L_0x031b
        L_0x034f:
            int r3 = androidx.datastore.preferences.protobuf.CodedOutputStream.P0(r9, r3)
            goto L_0x031a
        L_0x0354:
            r3 = r7 & r14
            if (r3 == 0) goto L_0x031b
        L_0x0358:
            r3 = 0
            int r4 = androidx.datastore.preferences.protobuf.CodedOutputStream.N0(r9, r3)
        L_0x035d:
            int r6 = r6 + r4
            goto L_0x031b
        L_0x035f:
            r3 = r7 & r14
            if (r3 == 0) goto L_0x031b
            int r3 = r2.getInt(r1, r12)
        L_0x0367:
            int r3 = androidx.datastore.preferences.protobuf.CodedOutputStream.k0(r9, r3)
            goto L_0x031a
        L_0x036c:
            r3 = r7 & r14
            if (r3 == 0) goto L_0x031b
            int r3 = r2.getInt(r1, r12)
        L_0x0374:
            int r3 = androidx.datastore.preferences.protobuf.CodedOutputStream.Y0(r9, r3)
            goto L_0x031a
        L_0x0379:
            r3 = r7 & r14
            if (r3 == 0) goto L_0x031b
        L_0x037d:
            java.lang.Object r3 = r2.getObject(r1, r12)
            androidx.datastore.preferences.protobuf.ByteString r3 = (androidx.datastore.preferences.protobuf.ByteString) r3
            int r3 = androidx.datastore.preferences.protobuf.CodedOutputStream.g0(r9, r3)
            goto L_0x031a
        L_0x0388:
            r3 = r7 & r14
            if (r3 == 0) goto L_0x031b
        L_0x038c:
            java.lang.Object r3 = r2.getObject(r1, r12)
            androidx.datastore.preferences.protobuf.w2 r4 = r0.t(r5)
            int r3 = androidx.datastore.preferences.protobuf.y2.p(r9, r3, r4)
            goto L_0x031a
        L_0x0399:
            r3 = r7 & r14
            if (r3 == 0) goto L_0x031b
            java.lang.Object r3 = r2.getObject(r1, r12)
            boolean r4 = r3 instanceof androidx.datastore.preferences.protobuf.ByteString
            if (r4 == 0) goto L_0x03ad
            androidx.datastore.preferences.protobuf.ByteString r3 = (androidx.datastore.preferences.protobuf.ByteString) r3
            int r3 = androidx.datastore.preferences.protobuf.CodedOutputStream.g0(r9, r3)
            goto L_0x031a
        L_0x03ad:
            java.lang.String r3 = (java.lang.String) r3
            int r3 = androidx.datastore.preferences.protobuf.CodedOutputStream.V0(r9, r3)
            goto L_0x031a
        L_0x03b5:
            r3 = r7 & r14
            if (r3 == 0) goto L_0x031b
        L_0x03b9:
            r3 = 1
            int r3 = androidx.datastore.preferences.protobuf.CodedOutputStream.a0(r9, r3)
            goto L_0x031a
        L_0x03c0:
            r3 = r7 & r14
            if (r3 == 0) goto L_0x031b
            r10 = 0
            int r3 = androidx.datastore.preferences.protobuf.CodedOutputStream.m0(r9, r10)
            goto L_0x0413
        L_0x03ca:
            r10 = 0
            r8 = r7 & r14
            if (r8 == 0) goto L_0x0414
            int r3 = androidx.datastore.preferences.protobuf.CodedOutputStream.o0(r9, r3)
            goto L_0x0413
        L_0x03d4:
            r10 = 0
            r3 = r7 & r14
            if (r3 == 0) goto L_0x0414
            int r3 = r2.getInt(r1, r12)
            int r3 = androidx.datastore.preferences.protobuf.CodedOutputStream.w0(r9, r3)
            goto L_0x0413
        L_0x03e2:
            r10 = 0
            r3 = r7 & r14
            if (r3 == 0) goto L_0x0414
            long r3 = r2.getLong(r1, r12)
            int r3 = androidx.datastore.preferences.protobuf.CodedOutputStream.a1(r9, r3)
            goto L_0x0413
        L_0x03f0:
            r10 = 0
            r3 = r7 & r14
            if (r3 == 0) goto L_0x0414
            long r3 = r2.getLong(r1, r12)
            int r3 = androidx.datastore.preferences.protobuf.CodedOutputStream.y0(r9, r3)
            goto L_0x0413
        L_0x03fe:
            r10 = 0
            r3 = r7 & r14
            if (r3 == 0) goto L_0x0414
            int r3 = androidx.datastore.preferences.protobuf.CodedOutputStream.q0(r9, r8)
            goto L_0x0413
        L_0x0408:
            r10 = 0
            r3 = r7 & r14
            if (r3 == 0) goto L_0x0414
            r3 = 0
            int r3 = androidx.datastore.preferences.protobuf.CodedOutputStream.i0(r9, r3)
        L_0x0413:
            int r6 = r6 + r3
        L_0x0414:
            int r5 = r5 + 3
            r4 = r16
            goto L_0x000a
        L_0x041a:
            androidx.datastore.preferences.protobuf.u3<?, ?> r2 = r0.f10575o
            int r2 = r0.y(r2, r1)
            int r6 = r6 + r2
            boolean r2 = r0.f10566f
            if (r2 == 0) goto L_0x0430
            androidx.datastore.preferences.protobuf.p0<?> r2 = r0.f10576p
            androidx.datastore.preferences.protobuf.x0 r1 = r2.c(r1)
            int r1 = r1.z()
            int r6 = r6 + r1
        L_0x0430:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.b2.w(java.lang.Object):int");
    }

    private <K, V> void w0(Writer writer, int i10, Object obj, int i11) throws IOException {
        if (obj != null) {
            writer.Q(i10, this.f10577q.b(s(i11)), this.f10577q.e(obj));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:102:0x01db, code lost:
        if (r0.f10569i != false) goto L_0x0210;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x01ec, code lost:
        if (r0.f10569i != false) goto L_0x0210;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x01fd, code lost:
        if (r0.f10569i != false) goto L_0x0210;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x020e, code lost:
        if (r0.f10569i != false) goto L_0x0210;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:0x0210, code lost:
        r2.putInt(r1, (long) r6, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x0214, code lost:
        r6 = (androidx.datastore.preferences.protobuf.CodedOutputStream.X0(r8) + androidx.datastore.preferences.protobuf.CodedOutputStream.Z0(r7)) + r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:0x0299, code lost:
        r5 = r5 + r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x02a2, code lost:
        r6 = androidx.datastore.preferences.protobuf.CodedOutputStream.t0(r8, (androidx.datastore.preferences.protobuf.y1) androidx.datastore.preferences.protobuf.y3.O(r1, r9), t(r4));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:137:0x02bb, code lost:
        r6 = androidx.datastore.preferences.protobuf.CodedOutputStream.T0(r8, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:141:0x02ca, code lost:
        r6 = androidx.datastore.preferences.protobuf.CodedOutputStream.R0(r8, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:0x02d5, code lost:
        r6 = androidx.datastore.preferences.protobuf.CodedOutputStream.P0(r8, 0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:147:0x02e0, code lost:
        r6 = androidx.datastore.preferences.protobuf.CodedOutputStream.N0(r8, 0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:151:0x02ef, code lost:
        r6 = androidx.datastore.preferences.protobuf.CodedOutputStream.k0(r8, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:155:0x02fe, code lost:
        r6 = androidx.datastore.preferences.protobuf.CodedOutputStream.Y0(r8, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:158:0x0309, code lost:
        r6 = androidx.datastore.preferences.protobuf.y3.O(r1, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:159:0x030d, code lost:
        r6 = androidx.datastore.preferences.protobuf.CodedOutputStream.g0(r8, (androidx.datastore.preferences.protobuf.ByteString) r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:162:0x031a, code lost:
        r6 = androidx.datastore.preferences.protobuf.y2.p(r8, androidx.datastore.preferences.protobuf.y3.O(r1, r9), t(r4));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:166:0x0334, code lost:
        if ((r6 instanceof androidx.datastore.preferences.protobuf.ByteString) != false) goto L_0x030d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:169:0x033e, code lost:
        r6 = androidx.datastore.preferences.protobuf.CodedOutputStream.a0(r8, true);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:172:0x034a, code lost:
        r6 = androidx.datastore.preferences.protobuf.CodedOutputStream.m0(r8, 0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:175:0x0356, code lost:
        r6 = androidx.datastore.preferences.protobuf.CodedOutputStream.o0(r8, 0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:179:0x0366, code lost:
        r6 = androidx.datastore.preferences.protobuf.CodedOutputStream.w0(r8, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:183:0x0376, code lost:
        r6 = androidx.datastore.preferences.protobuf.CodedOutputStream.a1(r8, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:187:0x0386, code lost:
        r6 = androidx.datastore.preferences.protobuf.CodedOutputStream.y0(r8, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:190:0x0392, code lost:
        r6 = androidx.datastore.preferences.protobuf.CodedOutputStream.q0(r8, 0.0f);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:193:0x039e, code lost:
        r6 = androidx.datastore.preferences.protobuf.CodedOutputStream.i0(r8, 0.0d);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:194:0x03a6, code lost:
        r4 = r4 + 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00a6, code lost:
        if ((r6 instanceof androidx.datastore.preferences.protobuf.ByteString) != false) goto L_0x030d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00aa, code lost:
        r6 = androidx.datastore.preferences.protobuf.CodedOutputStream.V0(r8, (java.lang.String) r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x012a, code lost:
        if (r0.f10569i != false) goto L_0x0210;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x013c, code lost:
        if (r0.f10569i != false) goto L_0x0210;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x014e, code lost:
        if (r0.f10569i != false) goto L_0x0210;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x0160, code lost:
        if (r0.f10569i != false) goto L_0x0210;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x0172, code lost:
        if (r0.f10569i != false) goto L_0x0210;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x0184, code lost:
        if (r0.f10569i != false) goto L_0x0210;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x0196, code lost:
        if (r0.f10569i != false) goto L_0x0210;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x01a8, code lost:
        if (r0.f10569i != false) goto L_0x0210;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x01b9, code lost:
        if (r0.f10569i != false) goto L_0x0210;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x01ca, code lost:
        if (r0.f10569i != false) goto L_0x0210;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int x(T r16) {
        /*
            r15 = this;
            r0 = r15
            r1 = r16
            sun.misc.Unsafe r2 = f10560z
            r3 = 0
            r4 = r3
            r5 = r4
        L_0x0008:
            int[] r6 = r0.f10561a
            int r6 = r6.length
            if (r4 >= r6) goto L_0x03aa
            int r6 = r15.s0(r4)
            int r7 = r0(r6)
            int r8 = r15.T(r4)
            long r9 = U(r6)
            androidx.datastore.preferences.protobuf.FieldType r6 = androidx.datastore.preferences.protobuf.FieldType.DOUBLE_LIST_PACKED
            int r6 = r6.id()
            if (r7 < r6) goto L_0x0038
            androidx.datastore.preferences.protobuf.FieldType r6 = androidx.datastore.preferences.protobuf.FieldType.SINT64_LIST_PACKED
            int r6 = r6.id()
            if (r7 > r6) goto L_0x0038
            int[] r6 = r0.f10561a
            int r11 = r4 + 2
            r6 = r6[r11]
            r11 = 1048575(0xfffff, float:1.469367E-39)
            r6 = r6 & r11
            goto L_0x0039
        L_0x0038:
            r6 = r3
        L_0x0039:
            r11 = 1
            r12 = 0
            r13 = 0
            switch(r7) {
                case 0: goto L_0x0398;
                case 1: goto L_0x038c;
                case 2: goto L_0x037c;
                case 3: goto L_0x036c;
                case 4: goto L_0x035c;
                case 5: goto L_0x0350;
                case 6: goto L_0x0344;
                case 7: goto L_0x0338;
                case 8: goto L_0x0328;
                case 9: goto L_0x0314;
                case 10: goto L_0x0303;
                case 11: goto L_0x02f4;
                case 12: goto L_0x02e5;
                case 13: goto L_0x02da;
                case 14: goto L_0x02cf;
                case 15: goto L_0x02c0;
                case 16: goto L_0x02b1;
                case 17: goto L_0x029c;
                case 18: goto L_0x0291;
                case 19: goto L_0x0288;
                case 20: goto L_0x027f;
                case 21: goto L_0x0276;
                case 22: goto L_0x026d;
                case 23: goto L_0x0291;
                case 24: goto L_0x0288;
                case 25: goto L_0x0264;
                case 26: goto L_0x025b;
                case 27: goto L_0x024e;
                case 28: goto L_0x0245;
                case 29: goto L_0x023c;
                case 30: goto L_0x0233;
                case 31: goto L_0x0288;
                case 32: goto L_0x0291;
                case 33: goto L_0x022a;
                case 34: goto L_0x0220;
                case 35: goto L_0x0200;
                case 36: goto L_0x01ef;
                case 37: goto L_0x01de;
                case 38: goto L_0x01cd;
                case 39: goto L_0x01bc;
                case 40: goto L_0x01ab;
                case 41: goto L_0x019a;
                case 42: goto L_0x0188;
                case 43: goto L_0x0176;
                case 44: goto L_0x0164;
                case 45: goto L_0x0152;
                case 46: goto L_0x0140;
                case 47: goto L_0x012e;
                case 48: goto L_0x011c;
                case 49: goto L_0x010e;
                case 50: goto L_0x00fe;
                case 51: goto L_0x00f6;
                case 52: goto L_0x00ee;
                case 53: goto L_0x00e2;
                case 54: goto L_0x00d6;
                case 55: goto L_0x00ca;
                case 56: goto L_0x00c2;
                case 57: goto L_0x00ba;
                case 58: goto L_0x00b2;
                case 59: goto L_0x009a;
                case 60: goto L_0x0092;
                case 61: goto L_0x008a;
                case 62: goto L_0x007e;
                case 63: goto L_0x0072;
                case 64: goto L_0x006a;
                case 65: goto L_0x0062;
                case 66: goto L_0x0056;
                case 67: goto L_0x004a;
                case 68: goto L_0x0042;
                default: goto L_0x0040;
            }
        L_0x0040:
            goto L_0x03a6
        L_0x0042:
            boolean r6 = r15.H(r1, r8, r4)
            if (r6 == 0) goto L_0x03a6
            goto L_0x02a2
        L_0x004a:
            boolean r6 = r15.H(r1, r8, r4)
            if (r6 == 0) goto L_0x03a6
            long r6 = Z(r1, r9)
            goto L_0x02bb
        L_0x0056:
            boolean r6 = r15.H(r1, r8, r4)
            if (r6 == 0) goto L_0x03a6
            int r6 = Y(r1, r9)
            goto L_0x02ca
        L_0x0062:
            boolean r6 = r15.H(r1, r8, r4)
            if (r6 == 0) goto L_0x03a6
            goto L_0x02d5
        L_0x006a:
            boolean r6 = r15.H(r1, r8, r4)
            if (r6 == 0) goto L_0x03a6
            goto L_0x02e0
        L_0x0072:
            boolean r6 = r15.H(r1, r8, r4)
            if (r6 == 0) goto L_0x03a6
            int r6 = Y(r1, r9)
            goto L_0x02ef
        L_0x007e:
            boolean r6 = r15.H(r1, r8, r4)
            if (r6 == 0) goto L_0x03a6
            int r6 = Y(r1, r9)
            goto L_0x02fe
        L_0x008a:
            boolean r6 = r15.H(r1, r8, r4)
            if (r6 == 0) goto L_0x03a6
            goto L_0x0309
        L_0x0092:
            boolean r6 = r15.H(r1, r8, r4)
            if (r6 == 0) goto L_0x03a6
            goto L_0x031a
        L_0x009a:
            boolean r6 = r15.H(r1, r8, r4)
            if (r6 == 0) goto L_0x03a6
            java.lang.Object r6 = androidx.datastore.preferences.protobuf.y3.O(r1, r9)
            boolean r7 = r6 instanceof androidx.datastore.preferences.protobuf.ByteString
            if (r7 == 0) goto L_0x00aa
        L_0x00a8:
            goto L_0x030d
        L_0x00aa:
            java.lang.String r6 = (java.lang.String) r6
            int r6 = androidx.datastore.preferences.protobuf.CodedOutputStream.V0(r8, r6)
            goto L_0x0299
        L_0x00b2:
            boolean r6 = r15.H(r1, r8, r4)
            if (r6 == 0) goto L_0x03a6
            goto L_0x033e
        L_0x00ba:
            boolean r6 = r15.H(r1, r8, r4)
            if (r6 == 0) goto L_0x03a6
            goto L_0x034a
        L_0x00c2:
            boolean r6 = r15.H(r1, r8, r4)
            if (r6 == 0) goto L_0x03a6
            goto L_0x0356
        L_0x00ca:
            boolean r6 = r15.H(r1, r8, r4)
            if (r6 == 0) goto L_0x03a6
            int r6 = Y(r1, r9)
            goto L_0x0366
        L_0x00d6:
            boolean r6 = r15.H(r1, r8, r4)
            if (r6 == 0) goto L_0x03a6
            long r6 = Z(r1, r9)
            goto L_0x0376
        L_0x00e2:
            boolean r6 = r15.H(r1, r8, r4)
            if (r6 == 0) goto L_0x03a6
            long r6 = Z(r1, r9)
            goto L_0x0386
        L_0x00ee:
            boolean r6 = r15.H(r1, r8, r4)
            if (r6 == 0) goto L_0x03a6
            goto L_0x0392
        L_0x00f6:
            boolean r6 = r15.H(r1, r8, r4)
            if (r6 == 0) goto L_0x03a6
            goto L_0x039e
        L_0x00fe:
            androidx.datastore.preferences.protobuf.t1 r6 = r0.f10577q
            java.lang.Object r7 = androidx.datastore.preferences.protobuf.y3.O(r1, r9)
            java.lang.Object r9 = r15.s(r4)
            int r6 = r6.g(r8, r7, r9)
            goto L_0x0299
        L_0x010e:
            java.util.List r6 = J(r1, r9)
            androidx.datastore.preferences.protobuf.w2 r7 = r15.t(r4)
            int r6 = androidx.datastore.preferences.protobuf.y2.k(r8, r6, r7)
            goto L_0x0299
        L_0x011c:
            java.lang.Object r7 = r2.getObject(r1, r9)
            java.util.List r7 = (java.util.List) r7
            int r7 = androidx.datastore.preferences.protobuf.y2.v(r7)
            if (r7 <= 0) goto L_0x03a6
            boolean r9 = r0.f10569i
            if (r9 == 0) goto L_0x0214
            goto L_0x0210
        L_0x012e:
            java.lang.Object r7 = r2.getObject(r1, r9)
            java.util.List r7 = (java.util.List) r7
            int r7 = androidx.datastore.preferences.protobuf.y2.t(r7)
            if (r7 <= 0) goto L_0x03a6
            boolean r9 = r0.f10569i
            if (r9 == 0) goto L_0x0214
            goto L_0x0210
        L_0x0140:
            java.lang.Object r7 = r2.getObject(r1, r9)
            java.util.List r7 = (java.util.List) r7
            int r7 = androidx.datastore.preferences.protobuf.y2.i(r7)
            if (r7 <= 0) goto L_0x03a6
            boolean r9 = r0.f10569i
            if (r9 == 0) goto L_0x0214
            goto L_0x0210
        L_0x0152:
            java.lang.Object r7 = r2.getObject(r1, r9)
            java.util.List r7 = (java.util.List) r7
            int r7 = androidx.datastore.preferences.protobuf.y2.g(r7)
            if (r7 <= 0) goto L_0x03a6
            boolean r9 = r0.f10569i
            if (r9 == 0) goto L_0x0214
            goto L_0x0210
        L_0x0164:
            java.lang.Object r7 = r2.getObject(r1, r9)
            java.util.List r7 = (java.util.List) r7
            int r7 = androidx.datastore.preferences.protobuf.y2.e(r7)
            if (r7 <= 0) goto L_0x03a6
            boolean r9 = r0.f10569i
            if (r9 == 0) goto L_0x0214
            goto L_0x0210
        L_0x0176:
            java.lang.Object r7 = r2.getObject(r1, r9)
            java.util.List r7 = (java.util.List) r7
            int r7 = androidx.datastore.preferences.protobuf.y2.y(r7)
            if (r7 <= 0) goto L_0x03a6
            boolean r9 = r0.f10569i
            if (r9 == 0) goto L_0x0214
            goto L_0x0210
        L_0x0188:
            java.lang.Object r7 = r2.getObject(r1, r9)
            java.util.List r7 = (java.util.List) r7
            int r7 = androidx.datastore.preferences.protobuf.y2.b(r7)
            if (r7 <= 0) goto L_0x03a6
            boolean r9 = r0.f10569i
            if (r9 == 0) goto L_0x0214
            goto L_0x0210
        L_0x019a:
            java.lang.Object r7 = r2.getObject(r1, r9)
            java.util.List r7 = (java.util.List) r7
            int r7 = androidx.datastore.preferences.protobuf.y2.g(r7)
            if (r7 <= 0) goto L_0x03a6
            boolean r9 = r0.f10569i
            if (r9 == 0) goto L_0x0214
            goto L_0x0210
        L_0x01ab:
            java.lang.Object r7 = r2.getObject(r1, r9)
            java.util.List r7 = (java.util.List) r7
            int r7 = androidx.datastore.preferences.protobuf.y2.i(r7)
            if (r7 <= 0) goto L_0x03a6
            boolean r9 = r0.f10569i
            if (r9 == 0) goto L_0x0214
            goto L_0x0210
        L_0x01bc:
            java.lang.Object r7 = r2.getObject(r1, r9)
            java.util.List r7 = (java.util.List) r7
            int r7 = androidx.datastore.preferences.protobuf.y2.m(r7)
            if (r7 <= 0) goto L_0x03a6
            boolean r9 = r0.f10569i
            if (r9 == 0) goto L_0x0214
            goto L_0x0210
        L_0x01cd:
            java.lang.Object r7 = r2.getObject(r1, r9)
            java.util.List r7 = (java.util.List) r7
            int r7 = androidx.datastore.preferences.protobuf.y2.A(r7)
            if (r7 <= 0) goto L_0x03a6
            boolean r9 = r0.f10569i
            if (r9 == 0) goto L_0x0214
            goto L_0x0210
        L_0x01de:
            java.lang.Object r7 = r2.getObject(r1, r9)
            java.util.List r7 = (java.util.List) r7
            int r7 = androidx.datastore.preferences.protobuf.y2.o(r7)
            if (r7 <= 0) goto L_0x03a6
            boolean r9 = r0.f10569i
            if (r9 == 0) goto L_0x0214
            goto L_0x0210
        L_0x01ef:
            java.lang.Object r7 = r2.getObject(r1, r9)
            java.util.List r7 = (java.util.List) r7
            int r7 = androidx.datastore.preferences.protobuf.y2.g(r7)
            if (r7 <= 0) goto L_0x03a6
            boolean r9 = r0.f10569i
            if (r9 == 0) goto L_0x0214
            goto L_0x0210
        L_0x0200:
            java.lang.Object r7 = r2.getObject(r1, r9)
            java.util.List r7 = (java.util.List) r7
            int r7 = androidx.datastore.preferences.protobuf.y2.i(r7)
            if (r7 <= 0) goto L_0x03a6
            boolean r9 = r0.f10569i
            if (r9 == 0) goto L_0x0214
        L_0x0210:
            long r9 = (long) r6
            r2.putInt(r1, r9, r7)
        L_0x0214:
            int r6 = androidx.datastore.preferences.protobuf.CodedOutputStream.X0(r8)
            int r8 = androidx.datastore.preferences.protobuf.CodedOutputStream.Z0(r7)
            int r6 = r6 + r8
            int r6 = r6 + r7
            goto L_0x0299
        L_0x0220:
            java.util.List r6 = J(r1, r9)
            int r6 = androidx.datastore.preferences.protobuf.y2.u(r8, r6, r3)
            goto L_0x0299
        L_0x022a:
            java.util.List r6 = J(r1, r9)
            int r6 = androidx.datastore.preferences.protobuf.y2.s(r8, r6, r3)
            goto L_0x0299
        L_0x0233:
            java.util.List r6 = J(r1, r9)
            int r6 = androidx.datastore.preferences.protobuf.y2.d(r8, r6, r3)
            goto L_0x0299
        L_0x023c:
            java.util.List r6 = J(r1, r9)
            int r6 = androidx.datastore.preferences.protobuf.y2.x(r8, r6, r3)
            goto L_0x0299
        L_0x0245:
            java.util.List r6 = J(r1, r9)
            int r6 = androidx.datastore.preferences.protobuf.y2.c(r8, r6)
            goto L_0x0299
        L_0x024e:
            java.util.List r6 = J(r1, r9)
            androidx.datastore.preferences.protobuf.w2 r7 = r15.t(r4)
            int r6 = androidx.datastore.preferences.protobuf.y2.r(r8, r6, r7)
            goto L_0x0299
        L_0x025b:
            java.util.List r6 = J(r1, r9)
            int r6 = androidx.datastore.preferences.protobuf.y2.w(r8, r6)
            goto L_0x0299
        L_0x0264:
            java.util.List r6 = J(r1, r9)
            int r6 = androidx.datastore.preferences.protobuf.y2.a(r8, r6, r3)
            goto L_0x0299
        L_0x026d:
            java.util.List r6 = J(r1, r9)
            int r6 = androidx.datastore.preferences.protobuf.y2.l(r8, r6, r3)
            goto L_0x0299
        L_0x0276:
            java.util.List r6 = J(r1, r9)
            int r6 = androidx.datastore.preferences.protobuf.y2.z(r8, r6, r3)
            goto L_0x0299
        L_0x027f:
            java.util.List r6 = J(r1, r9)
            int r6 = androidx.datastore.preferences.protobuf.y2.n(r8, r6, r3)
            goto L_0x0299
        L_0x0288:
            java.util.List r6 = J(r1, r9)
            int r6 = androidx.datastore.preferences.protobuf.y2.f(r8, r6, r3)
            goto L_0x0299
        L_0x0291:
            java.util.List r6 = J(r1, r9)
            int r6 = androidx.datastore.preferences.protobuf.y2.h(r8, r6, r3)
        L_0x0299:
            int r5 = r5 + r6
            goto L_0x03a6
        L_0x029c:
            boolean r6 = r15.B(r1, r4)
            if (r6 == 0) goto L_0x03a6
        L_0x02a2:
            java.lang.Object r6 = androidx.datastore.preferences.protobuf.y3.O(r1, r9)
            androidx.datastore.preferences.protobuf.y1 r6 = (androidx.datastore.preferences.protobuf.y1) r6
            androidx.datastore.preferences.protobuf.w2 r7 = r15.t(r4)
            int r6 = androidx.datastore.preferences.protobuf.CodedOutputStream.t0(r8, r6, r7)
            goto L_0x0299
        L_0x02b1:
            boolean r6 = r15.B(r1, r4)
            if (r6 == 0) goto L_0x03a6
            long r6 = androidx.datastore.preferences.protobuf.y3.L(r1, r9)
        L_0x02bb:
            int r6 = androidx.datastore.preferences.protobuf.CodedOutputStream.T0(r8, r6)
            goto L_0x0299
        L_0x02c0:
            boolean r6 = r15.B(r1, r4)
            if (r6 == 0) goto L_0x03a6
            int r6 = androidx.datastore.preferences.protobuf.y3.I(r1, r9)
        L_0x02ca:
            int r6 = androidx.datastore.preferences.protobuf.CodedOutputStream.R0(r8, r6)
            goto L_0x0299
        L_0x02cf:
            boolean r6 = r15.B(r1, r4)
            if (r6 == 0) goto L_0x03a6
        L_0x02d5:
            int r6 = androidx.datastore.preferences.protobuf.CodedOutputStream.P0(r8, r13)
            goto L_0x0299
        L_0x02da:
            boolean r6 = r15.B(r1, r4)
            if (r6 == 0) goto L_0x03a6
        L_0x02e0:
            int r6 = androidx.datastore.preferences.protobuf.CodedOutputStream.N0(r8, r3)
            goto L_0x0299
        L_0x02e5:
            boolean r6 = r15.B(r1, r4)
            if (r6 == 0) goto L_0x03a6
            int r6 = androidx.datastore.preferences.protobuf.y3.I(r1, r9)
        L_0x02ef:
            int r6 = androidx.datastore.preferences.protobuf.CodedOutputStream.k0(r8, r6)
            goto L_0x0299
        L_0x02f4:
            boolean r6 = r15.B(r1, r4)
            if (r6 == 0) goto L_0x03a6
            int r6 = androidx.datastore.preferences.protobuf.y3.I(r1, r9)
        L_0x02fe:
            int r6 = androidx.datastore.preferences.protobuf.CodedOutputStream.Y0(r8, r6)
            goto L_0x0299
        L_0x0303:
            boolean r6 = r15.B(r1, r4)
            if (r6 == 0) goto L_0x03a6
        L_0x0309:
            java.lang.Object r6 = androidx.datastore.preferences.protobuf.y3.O(r1, r9)
        L_0x030d:
            androidx.datastore.preferences.protobuf.ByteString r6 = (androidx.datastore.preferences.protobuf.ByteString) r6
            int r6 = androidx.datastore.preferences.protobuf.CodedOutputStream.g0(r8, r6)
            goto L_0x0299
        L_0x0314:
            boolean r6 = r15.B(r1, r4)
            if (r6 == 0) goto L_0x03a6
        L_0x031a:
            java.lang.Object r6 = androidx.datastore.preferences.protobuf.y3.O(r1, r9)
            androidx.datastore.preferences.protobuf.w2 r7 = r15.t(r4)
            int r6 = androidx.datastore.preferences.protobuf.y2.p(r8, r6, r7)
            goto L_0x0299
        L_0x0328:
            boolean r6 = r15.B(r1, r4)
            if (r6 == 0) goto L_0x03a6
            java.lang.Object r6 = androidx.datastore.preferences.protobuf.y3.O(r1, r9)
            boolean r7 = r6 instanceof androidx.datastore.preferences.protobuf.ByteString
            if (r7 == 0) goto L_0x00aa
            goto L_0x00a8
        L_0x0338:
            boolean r6 = r15.B(r1, r4)
            if (r6 == 0) goto L_0x03a6
        L_0x033e:
            int r6 = androidx.datastore.preferences.protobuf.CodedOutputStream.a0(r8, r11)
            goto L_0x0299
        L_0x0344:
            boolean r6 = r15.B(r1, r4)
            if (r6 == 0) goto L_0x03a6
        L_0x034a:
            int r6 = androidx.datastore.preferences.protobuf.CodedOutputStream.m0(r8, r3)
            goto L_0x0299
        L_0x0350:
            boolean r6 = r15.B(r1, r4)
            if (r6 == 0) goto L_0x03a6
        L_0x0356:
            int r6 = androidx.datastore.preferences.protobuf.CodedOutputStream.o0(r8, r13)
            goto L_0x0299
        L_0x035c:
            boolean r6 = r15.B(r1, r4)
            if (r6 == 0) goto L_0x03a6
            int r6 = androidx.datastore.preferences.protobuf.y3.I(r1, r9)
        L_0x0366:
            int r6 = androidx.datastore.preferences.protobuf.CodedOutputStream.w0(r8, r6)
            goto L_0x0299
        L_0x036c:
            boolean r6 = r15.B(r1, r4)
            if (r6 == 0) goto L_0x03a6
            long r6 = androidx.datastore.preferences.protobuf.y3.L(r1, r9)
        L_0x0376:
            int r6 = androidx.datastore.preferences.protobuf.CodedOutputStream.a1(r8, r6)
            goto L_0x0299
        L_0x037c:
            boolean r6 = r15.B(r1, r4)
            if (r6 == 0) goto L_0x03a6
            long r6 = androidx.datastore.preferences.protobuf.y3.L(r1, r9)
        L_0x0386:
            int r6 = androidx.datastore.preferences.protobuf.CodedOutputStream.y0(r8, r6)
            goto L_0x0299
        L_0x038c:
            boolean r6 = r15.B(r1, r4)
            if (r6 == 0) goto L_0x03a6
        L_0x0392:
            int r6 = androidx.datastore.preferences.protobuf.CodedOutputStream.q0(r8, r12)
            goto L_0x0299
        L_0x0398:
            boolean r6 = r15.B(r1, r4)
            if (r6 == 0) goto L_0x03a6
        L_0x039e:
            r6 = 0
            int r6 = androidx.datastore.preferences.protobuf.CodedOutputStream.i0(r8, r6)
            goto L_0x0299
        L_0x03a6:
            int r4 = r4 + 3
            goto L_0x0008
        L_0x03aa:
            androidx.datastore.preferences.protobuf.u3<?, ?> r2 = r0.f10575o
            int r1 = r15.y(r2, r1)
            int r5 = r5 + r1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.b2.x(java.lang.Object):int");
    }

    private void x0(int i10, Object obj, Writer writer) throws IOException {
        if (obj instanceof String) {
            writer.f(i10, (String) obj);
        } else {
            writer.O(i10, (ByteString) obj);
        }
    }

    private <UT, UB> int y(u3<UT, UB> u3Var, T t10) {
        return u3Var.h(u3Var.g(t10));
    }

    private <UT, UB> void y0(u3<UT, UB> u3Var, T t10, Writer writer) throws IOException {
        u3Var.t(u3Var.g(t10), writer);
    }

    private static <T> int z(T t10, long j10) {
        return y3.I(t10, j10);
    }

    public void a(T t10, T t11) {
        t11.getClass();
        for (int i10 = 0; i10 < this.f10561a.length; i10 += 3) {
            P(t10, t11, i10);
        }
        if (!this.f10568h) {
            y2.J(this.f10575o, t10, t11);
            if (this.f10566f) {
                y2.H(this.f10576p, t10, t11);
            }
        }
    }

    public void b(T t10) {
        int i10;
        int i11 = this.f10571k;
        while (true) {
            i10 = this.f10572l;
            if (i11 >= i10) {
                break;
            }
            long U = U(s0(this.f10570j[i11]));
            Object O = y3.O(t10, U);
            if (O != null) {
                y3.q0(t10, U, this.f10577q.f(O));
            }
            i11++;
        }
        int length = this.f10570j.length;
        while (i10 < length) {
            this.f10574n.c(t10, (long) this.f10570j[i10]);
            i10++;
        }
        this.f10575o.j(t10);
        if (this.f10566f) {
            this.f10576p.f(t10);
        }
    }

    public final boolean c(T t10) {
        int i10;
        int i11 = -1;
        int i12 = 0;
        for (int i13 = 0; i13 < this.f10571k; i13++) {
            int i14 = this.f10570j[i13];
            int T = T(i14);
            int s02 = s0(i14);
            if (!this.f10568h) {
                int i15 = this.f10561a[i14 + 2];
                int i16 = f10554t & i15;
                i10 = 1 << (i15 >>> 20);
                if (i16 != i11) {
                    i12 = f10560z.getInt(t10, (long) i16);
                    i11 = i16;
                }
            } else {
                i10 = 0;
            }
            if (I(s02) && !C(t10, i14, i12, i10)) {
                return false;
            }
            int r02 = r0(s02);
            if (r02 != 9 && r02 != 17) {
                if (r02 != 27) {
                    if (r02 == 60 || r02 == 68) {
                        if (H(t10, T, i14) && !D(t10, s02, t(i14))) {
                            return false;
                        }
                    } else if (r02 != 49) {
                        if (r02 == 50 && !F(t10, s02, i14)) {
                            return false;
                        }
                    }
                }
                if (!E(t10, s02, i14)) {
                    return false;
                }
            } else if (C(t10, i14, i12, i10) && !D(t10, s02, t(i14))) {
                return false;
            }
        }
        return !this.f10566f || this.f10576p.c(t10).E();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v3, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v4, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v8, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v6, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v4, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v11, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v14, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v6, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v9, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v10, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v7, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v11, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v6, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v3, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v19, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v3, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v4, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v4, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v21, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v6, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v9, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v14, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v11, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v10, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v37, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v10, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v11, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v13, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v18, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v12, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v13, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r29v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v14, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r29v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v15, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v19, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v17, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v17, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v20, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r29v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v19, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v20, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r29v3, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v21, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v22, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r29v4, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v23, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v24, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v21, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r29v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v26, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r29v6, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v27, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v28, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r29v7, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v29, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v30, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v31, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v32, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v33, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v34, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v35, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v36, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v37, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v38, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r29v8, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v39, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v37, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v69, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v19, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v20, resolved type: byte} */
    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:117:0x0340, code lost:
        if (r0 != r15) goto L_0x0342;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:125:0x0389, code lost:
        if (r0 != r15) goto L_0x0342;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:128:0x03aa, code lost:
        if (r0 != r15) goto L_0x0342;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:129:0x03ad, code lost:
        r2 = r0;
        r8 = r18;
        r0 = r35;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00f3, code lost:
        r12 = r32;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x0151, code lost:
        r11 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x01a9, code lost:
        r10.putObject(r14, r2, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x01ec, code lost:
        r6 = r6 | r20;
        r2 = r8;
        r3 = r13;
        r1 = r17;
        r13 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0216, code lost:
        r11 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x022f, code lost:
        r10.putInt(r14, r2, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x024a, code lost:
        r10.putLong(r31, r2, r4);
        r6 = r6 | r20;
        r2 = r8;
        r0 = r11;
        r3 = r13;
        r1 = r17;
        r13 = r34;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x0259, code lost:
        r11 = r35;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x028f, code lost:
        r0 = r11 + 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x0291, code lost:
        r6 = r6 | r20;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x0293, code lost:
        r11 = r35;
        r2 = r8;
        r3 = r13;
        r1 = r17;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x029b, code lost:
        r0 = r35;
        r22 = r6;
        r19 = r7;
        r20 = r8;
        r28 = r10;
        r2 = r11;
        r8 = r13;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:137:0x03d1  */
    /* JADX WARNING: Removed duplicated region for block: B:138:0x03e3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int c0(T r31, byte[] r32, int r33, int r34, int r35, androidx.datastore.preferences.protobuf.l.b r36) throws java.io.IOException {
        /*
            r30 = this;
            r15 = r30
            r14 = r31
            r12 = r32
            r13 = r34
            r11 = r35
            r9 = r36
            sun.misc.Unsafe r10 = f10560z
            r16 = 0
            r0 = r33
            r2 = r16
            r3 = r2
            r6 = r3
            r1 = -1
            r7 = -1
        L_0x0018:
            if (r0 >= r13) goto L_0x0406
            int r3 = r0 + 1
            byte r0 = r12[r0]
            if (r0 >= 0) goto L_0x0029
            int r0 = androidx.datastore.preferences.protobuf.l.H(r0, r12, r3, r9)
            int r3 = r9.f10661a
            r4 = r0
            r5 = r3
            goto L_0x002b
        L_0x0029:
            r5 = r0
            r4 = r3
        L_0x002b:
            int r3 = r5 >>> 3
            r0 = r5 & 7
            r8 = 3
            if (r3 <= r1) goto L_0x0038
            int r2 = r2 / r8
            int r1 = r15.g0(r3, r2)
            goto L_0x003c
        L_0x0038:
            int r1 = r15.f0(r3)
        L_0x003c:
            r2 = r1
            r1 = -1
            if (r2 != r1) goto L_0x004f
            r17 = r3
            r2 = r4
            r8 = r5
            r22 = r6
            r19 = r7
            r28 = r10
            r0 = r11
            r20 = r16
            goto L_0x03b2
        L_0x004f:
            int[] r1 = r15.f10561a
            int r18 = r2 + 1
            r1 = r1[r18]
            int r8 = r0(r1)
            long r11 = U(r1)
            r18 = r5
            r5 = 17
            r19 = r1
            if (r8 > r5) goto L_0x02a9
            int[] r5 = r15.f10561a
            int r20 = r2 + 2
            r5 = r5[r20]
            int r20 = r5 >>> 20
            r1 = 1
            int r20 = r1 << r20
            r22 = 1048575(0xfffff, float:1.469367E-39)
            r5 = r5 & r22
            if (r5 == r7) goto L_0x0087
            r13 = -1
            r17 = r2
            if (r7 == r13) goto L_0x0080
            long r1 = (long) r7
            r10.putInt(r14, r1, r6)
        L_0x0080:
            long r1 = (long) r5
            int r6 = r10.getInt(r14, r1)
            r7 = r5
            goto L_0x008a
        L_0x0087:
            r17 = r2
            r13 = -1
        L_0x008a:
            r1 = 5
            switch(r8) {
                case 0: goto L_0x0277;
                case 1: goto L_0x025d;
                case 2: goto L_0x0234;
                case 3: goto L_0x0234;
                case 4: goto L_0x0219;
                case 5: goto L_0x01f5;
                case 6: goto L_0x01d2;
                case 7: goto L_0x01ad;
                case 8: goto L_0x0186;
                case 9: goto L_0x0156;
                case 10: goto L_0x013a;
                case 11: goto L_0x0219;
                case 12: goto L_0x010d;
                case 13: goto L_0x01d2;
                case 14: goto L_0x01f5;
                case 15: goto L_0x00f6;
                case 16: goto L_0x00dc;
                case 17: goto L_0x009d;
                default: goto L_0x008e;
            }
        L_0x008e:
            r12 = r32
            r11 = r4
            r8 = r17
            r17 = r3
            r29 = r18
            r18 = r13
            r13 = r29
            goto L_0x029b
        L_0x009d:
            r2 = 3
            if (r0 != r2) goto L_0x00d5
            int r0 = r3 << 3
            r5 = r0 | 4
            r2 = r17
            androidx.datastore.preferences.protobuf.w2 r0 = r15.t(r2)
            r1 = r32
            r8 = r2
            r2 = r4
            r17 = r3
            r3 = r34
            r4 = r5
            r13 = r18
            r5 = r36
            int r0 = androidx.datastore.preferences.protobuf.l.n(r0, r1, r2, r3, r4, r5)
            r1 = r6 & r20
            if (r1 != 0) goto L_0x00c2
            java.lang.Object r1 = r9.f10663c
            goto L_0x00cc
        L_0x00c2:
            java.lang.Object r1 = r10.getObject(r14, r11)
            java.lang.Object r2 = r9.f10663c
            java.lang.Object r1 = androidx.datastore.preferences.protobuf.h1.v(r1, r2)
        L_0x00cc:
            r10.putObject(r14, r11, r1)
            r6 = r6 | r20
            r12 = r32
            goto L_0x0293
        L_0x00d5:
            r8 = r17
            r13 = r18
            r17 = r3
            goto L_0x00f3
        L_0x00dc:
            r8 = r17
            r13 = r18
            r17 = r3
            if (r0 != 0) goto L_0x00f3
            r2 = r11
            r12 = r32
            int r11 = androidx.datastore.preferences.protobuf.l.L(r12, r4, r9)
            long r0 = r9.f10662b
            long r4 = androidx.datastore.preferences.protobuf.w.c(r0)
            goto L_0x024a
        L_0x00f3:
            r12 = r32
            goto L_0x0151
        L_0x00f6:
            r8 = r17
            r13 = r18
            r17 = r3
            r2 = r11
            r12 = r32
            if (r0 != 0) goto L_0x0151
            int r0 = androidx.datastore.preferences.protobuf.l.I(r12, r4, r9)
            int r1 = r9.f10661a
            int r1 = androidx.datastore.preferences.protobuf.w.b(r1)
            goto L_0x022f
        L_0x010d:
            r8 = r17
            r13 = r18
            r17 = r3
            r2 = r11
            r12 = r32
            if (r0 != 0) goto L_0x0151
            int r0 = androidx.datastore.preferences.protobuf.l.I(r12, r4, r9)
            int r1 = r9.f10661a
            androidx.datastore.preferences.protobuf.h1$e r4 = r15.r(r8)
            if (r4 == 0) goto L_0x022f
            boolean r4 = r4.a(r1)
            if (r4 == 0) goto L_0x012c
            goto L_0x022f
        L_0x012c:
            androidx.datastore.preferences.protobuf.v3 r2 = u(r31)
            long r3 = (long) r1
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            r2.r(r13, r1)
            goto L_0x0293
        L_0x013a:
            r8 = r17
            r13 = r18
            r1 = 2
            r17 = r3
            r2 = r11
            r12 = r32
            if (r0 != r1) goto L_0x0151
            int r0 = androidx.datastore.preferences.protobuf.l.b(r12, r4, r9)
            java.lang.Object r1 = r9.f10663c
            r10.putObject(r14, r2, r1)
            goto L_0x0291
        L_0x0151:
            r11 = r4
            r18 = -1
            goto L_0x029b
        L_0x0156:
            r8 = r17
            r13 = r18
            r1 = 2
            r17 = r3
            r2 = r11
            r12 = r32
            if (r0 != r1) goto L_0x0180
            androidx.datastore.preferences.protobuf.w2 r0 = r15.t(r8)
            r11 = r34
            r18 = -1
            int r0 = androidx.datastore.preferences.protobuf.l.p(r0, r12, r4, r11, r9)
            r1 = r6 & r20
            if (r1 != 0) goto L_0x0175
            java.lang.Object r1 = r9.f10663c
            goto L_0x01a9
        L_0x0175:
            java.lang.Object r1 = r10.getObject(r14, r2)
            java.lang.Object r4 = r9.f10663c
            java.lang.Object r1 = androidx.datastore.preferences.protobuf.h1.v(r1, r4)
            goto L_0x01a9
        L_0x0180:
            r11 = r34
            r18 = -1
            goto L_0x0216
        L_0x0186:
            r8 = r17
            r1 = 2
            r17 = r3
            r2 = r11
            r12 = r32
            r11 = r34
            r29 = r18
            r18 = r13
            r13 = r29
            if (r0 != r1) goto L_0x0216
            r0 = 536870912(0x20000000, float:1.0842022E-19)
            r0 = r19 & r0
            if (r0 != 0) goto L_0x01a3
            int r0 = androidx.datastore.preferences.protobuf.l.C(r12, r4, r9)
            goto L_0x01a7
        L_0x01a3:
            int r0 = androidx.datastore.preferences.protobuf.l.F(r12, r4, r9)
        L_0x01a7:
            java.lang.Object r1 = r9.f10663c
        L_0x01a9:
            r10.putObject(r14, r2, r1)
            goto L_0x01ec
        L_0x01ad:
            r8 = r17
            r17 = r3
            r2 = r11
            r12 = r32
            r11 = r34
            r29 = r18
            r18 = r13
            r13 = r29
            if (r0 != 0) goto L_0x0216
            int r0 = androidx.datastore.preferences.protobuf.l.L(r12, r4, r9)
            long r4 = r9.f10662b
            r23 = 0
            int r1 = (r4 > r23 ? 1 : (r4 == r23 ? 0 : -1))
            if (r1 == 0) goto L_0x01cc
            r1 = 1
            goto L_0x01ce
        L_0x01cc:
            r1 = r16
        L_0x01ce:
            androidx.datastore.preferences.protobuf.y3.X(r14, r2, r1)
            goto L_0x01ec
        L_0x01d2:
            r8 = r17
            r17 = r3
            r2 = r11
            r12 = r32
            r11 = r34
            r29 = r18
            r18 = r13
            r13 = r29
            if (r0 != r1) goto L_0x0216
            int r0 = androidx.datastore.preferences.protobuf.l.h(r12, r4)
            r10.putInt(r14, r2, r0)
            int r0 = r4 + 4
        L_0x01ec:
            r6 = r6 | r20
            r2 = r8
            r3 = r13
            r1 = r17
            r13 = r11
            goto L_0x0259
        L_0x01f5:
            r8 = r17
            r1 = 1
            r17 = r3
            r2 = r11
            r12 = r32
            r11 = r34
            r29 = r18
            r18 = r13
            r13 = r29
            if (r0 != r1) goto L_0x0216
            long r21 = androidx.datastore.preferences.protobuf.l.j(r12, r4)
            r0 = r10
            r1 = r31
            r11 = r4
            r4 = r21
            r0.putLong(r1, r2, r4)
            goto L_0x028f
        L_0x0216:
            r11 = r4
            goto L_0x029b
        L_0x0219:
            r8 = r17
            r17 = r3
            r2 = r11
            r12 = r32
            r11 = r4
            r29 = r18
            r18 = r13
            r13 = r29
            if (r0 != 0) goto L_0x029b
            int r0 = androidx.datastore.preferences.protobuf.l.I(r12, r11, r9)
            int r1 = r9.f10661a
        L_0x022f:
            r10.putInt(r14, r2, r1)
            goto L_0x0291
        L_0x0234:
            r8 = r17
            r17 = r3
            r2 = r11
            r12 = r32
            r11 = r4
            r29 = r18
            r18 = r13
            r13 = r29
            if (r0 != 0) goto L_0x029b
            int r11 = androidx.datastore.preferences.protobuf.l.L(r12, r11, r9)
            long r4 = r9.f10662b
        L_0x024a:
            r0 = r10
            r1 = r31
            r0.putLong(r1, r2, r4)
            r6 = r6 | r20
            r2 = r8
            r0 = r11
            r3 = r13
            r1 = r17
            r13 = r34
        L_0x0259:
            r11 = r35
            goto L_0x0018
        L_0x025d:
            r8 = r17
            r17 = r3
            r2 = r11
            r12 = r32
            r11 = r4
            r29 = r18
            r18 = r13
            r13 = r29
            if (r0 != r1) goto L_0x029b
            float r0 = androidx.datastore.preferences.protobuf.l.l(r12, r11)
            androidx.datastore.preferences.protobuf.y3.i0(r14, r2, r0)
            int r0 = r11 + 4
            goto L_0x0291
        L_0x0277:
            r8 = r17
            r1 = 1
            r17 = r3
            r2 = r11
            r12 = r32
            r11 = r4
            r29 = r18
            r18 = r13
            r13 = r29
            if (r0 != r1) goto L_0x029b
            double r0 = androidx.datastore.preferences.protobuf.l.d(r12, r11)
            androidx.datastore.preferences.protobuf.y3.g0(r14, r2, r0)
        L_0x028f:
            int r0 = r11 + 8
        L_0x0291:
            r6 = r6 | r20
        L_0x0293:
            r11 = r35
            r2 = r8
            r3 = r13
            r1 = r17
            goto L_0x02f8
        L_0x029b:
            r0 = r35
            r22 = r6
            r19 = r7
            r20 = r8
            r28 = r10
            r2 = r11
            r8 = r13
            goto L_0x03b2
        L_0x02a9:
            r5 = r2
            r17 = r3
            r2 = r11
            r13 = r18
            r18 = -1
            r12 = r32
            r11 = r4
            r1 = 27
            if (r8 != r1) goto L_0x0309
            r1 = 2
            if (r0 != r1) goto L_0x02fc
            java.lang.Object r0 = r10.getObject(r14, r2)
            androidx.datastore.preferences.protobuf.h1$k r0 = (androidx.datastore.preferences.protobuf.h1.k) r0
            boolean r1 = r0.F()
            if (r1 != 0) goto L_0x02d9
            int r1 = r0.size()
            if (r1 != 0) goto L_0x02d0
            r1 = 10
            goto L_0x02d2
        L_0x02d0:
            int r1 = r1 * 2
        L_0x02d2:
            androidx.datastore.preferences.protobuf.h1$k r0 = r0.a(r1)
            r10.putObject(r14, r2, r0)
        L_0x02d9:
            r8 = r0
            androidx.datastore.preferences.protobuf.w2 r0 = r15.t(r5)
            r1 = r13
            r2 = r32
            r3 = r11
            r4 = r34
            r20 = r5
            r5 = r8
            r22 = r6
            r6 = r36
            int r0 = androidx.datastore.preferences.protobuf.l.q(r0, r1, r2, r3, r4, r5, r6)
            r11 = r35
            r3 = r13
            r1 = r17
            r2 = r20
            r6 = r22
        L_0x02f8:
            r13 = r34
            goto L_0x0018
        L_0x02fc:
            r20 = r5
            r22 = r6
            r19 = r7
            r28 = r10
            r15 = r11
            r18 = r13
            goto L_0x038c
        L_0x0309:
            r20 = r5
            r22 = r6
            r1 = 49
            if (r8 > r1) goto L_0x035c
            r1 = r19
            long r5 = (long) r1
            r4 = r0
            r0 = r30
            r1 = r31
            r23 = r2
            r2 = r32
            r3 = r11
            r33 = r4
            r4 = r34
            r25 = r5
            r5 = r13
            r6 = r17
            r19 = r7
            r7 = r33
            r27 = r8
            r8 = r20
            r28 = r10
            r9 = r25
            r15 = r11
            r11 = r27
            r18 = r13
            r12 = r23
            r14 = r36
            int r0 = r0.e0(r1, r2, r3, r4, r5, r6, r7, r8, r9, r11, r12, r14)
            if (r0 == r15) goto L_0x03ad
        L_0x0342:
            r15 = r30
            r14 = r31
            r12 = r32
            r13 = r34
            r11 = r35
            r9 = r36
            r1 = r17
            r3 = r18
            r7 = r19
            r2 = r20
            r6 = r22
        L_0x0358:
            r10 = r28
            goto L_0x0018
        L_0x035c:
            r33 = r0
            r23 = r2
            r27 = r8
            r28 = r10
            r15 = r11
            r18 = r13
            r1 = r19
            r19 = r7
            r0 = 50
            r9 = r27
            r7 = r33
            if (r9 != r0) goto L_0x0392
            r0 = 2
            if (r7 != r0) goto L_0x038c
            r0 = r30
            r1 = r31
            r2 = r32
            r3 = r15
            r4 = r34
            r5 = r20
            r6 = r23
            r8 = r36
            int r0 = r0.a0(r1, r2, r3, r4, r5, r6, r8)
            if (r0 == r15) goto L_0x03ad
            goto L_0x0342
        L_0x038c:
            r0 = r35
            r2 = r15
            r8 = r18
            goto L_0x03b2
        L_0x0392:
            r0 = r30
            r8 = r1
            r1 = r31
            r2 = r32
            r3 = r15
            r4 = r34
            r5 = r18
            r6 = r17
            r10 = r23
            r12 = r20
            r13 = r36
            int r0 = r0.b0(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r13)
            if (r0 == r15) goto L_0x03ad
            goto L_0x0342
        L_0x03ad:
            r2 = r0
            r8 = r18
            r0 = r35
        L_0x03b2:
            if (r8 != r0) goto L_0x03c0
            if (r0 == 0) goto L_0x03c0
            r9 = r30
            r10 = r0
            r0 = r2
            r3 = r8
            r7 = r19
            r6 = r22
            goto L_0x040e
        L_0x03c0:
            r9 = r30
            r10 = r0
            boolean r0 = r9.f10566f
            r11 = r36
            if (r0 == 0) goto L_0x03e3
            androidx.datastore.preferences.protobuf.o0 r0 = r11.f10664d
            androidx.datastore.preferences.protobuf.o0 r1 = androidx.datastore.preferences.protobuf.o0.d()
            if (r0 == r1) goto L_0x03e3
            androidx.datastore.preferences.protobuf.y1 r5 = r9.f10565e
            androidx.datastore.preferences.protobuf.u3<?, ?> r6 = r9.f10575o
            r0 = r8
            r1 = r32
            r3 = r34
            r4 = r31
            r7 = r36
            int r0 = androidx.datastore.preferences.protobuf.l.g(r0, r1, r2, r3, r4, r5, r6, r7)
            goto L_0x03f2
        L_0x03e3:
            androidx.datastore.preferences.protobuf.v3 r4 = u(r31)
            r0 = r8
            r1 = r32
            r3 = r34
            r5 = r36
            int r0 = androidx.datastore.preferences.protobuf.l.G(r0, r1, r2, r3, r4, r5)
        L_0x03f2:
            r14 = r31
            r12 = r32
            r13 = r34
            r3 = r8
            r15 = r9
            r9 = r11
            r1 = r17
            r7 = r19
            r2 = r20
            r6 = r22
            r11 = r10
            goto L_0x0358
        L_0x0406:
            r22 = r6
            r19 = r7
            r28 = r10
            r10 = r11
            r9 = r15
        L_0x040e:
            r1 = -1
            if (r7 == r1) goto L_0x041a
            long r1 = (long) r7
            r4 = r31
            r5 = r28
            r5.putInt(r4, r1, r6)
            goto L_0x041c
        L_0x041a:
            r4 = r31
        L_0x041c:
            int r1 = r9.f10571k
            r2 = 0
        L_0x041f:
            int r5 = r9.f10572l
            if (r1 >= r5) goto L_0x0432
            int[] r5 = r9.f10570j
            r5 = r5[r1]
            androidx.datastore.preferences.protobuf.u3<?, ?> r6 = r9.f10575o
            java.lang.Object r2 = r9.o(r4, r5, r2, r6)
            androidx.datastore.preferences.protobuf.v3 r2 = (androidx.datastore.preferences.protobuf.v3) r2
            int r1 = r1 + 1
            goto L_0x041f
        L_0x0432:
            if (r2 == 0) goto L_0x0439
            androidx.datastore.preferences.protobuf.u3<?, ?> r1 = r9.f10575o
            r1.o(r4, r2)
        L_0x0439:
            r1 = r34
            if (r10 != 0) goto L_0x0445
            if (r0 != r1) goto L_0x0440
            goto L_0x0449
        L_0x0440:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r0 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.parseFailure()
            throw r0
        L_0x0445:
            if (r0 > r1) goto L_0x044a
            if (r3 != r10) goto L_0x044a
        L_0x0449:
            return r0
        L_0x044a:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r0 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.parseFailure()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.b2.c0(java.lang.Object, byte[], int, int, int, androidx.datastore.preferences.protobuf.l$b):int");
    }

    public int d(T t10) {
        return this.f10568h ? x(t10) : w(t10);
    }

    public T e() {
        return this.f10573m.a(this.f10565e);
    }

    public boolean equals(T t10, T t11) {
        int length = this.f10561a.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            if (!n(t10, t11, i10)) {
                return false;
            }
        }
        if (!this.f10575o.g(t10).equals(this.f10575o.g(t11))) {
            return false;
        }
        if (this.f10566f) {
            return this.f10576p.c(t10).equals(this.f10576p.c(t11));
        }
        return true;
    }

    public void f(T t10, v2 v2Var, o0 o0Var) throws IOException {
        o0Var.getClass();
        L(this.f10575o, this.f10576p, t10, v2Var, o0Var);
    }

    public void g(T t10, Writer writer) throws IOException {
        if (writer.u() == Writer.FieldOrder.DESCENDING) {
            v0(t10, writer);
        } else if (this.f10568h) {
            u0(t10, writer);
        } else {
            t0(t10, writer);
        }
    }

    public void h(T t10, byte[] bArr, int i10, int i11, l.b bVar) throws IOException {
        if (this.f10568h) {
            d0(t10, bArr, i10, i11, bVar);
        } else {
            c0(t10, bArr, i10, i11, 0, bVar);
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x005f, code lost:
        r3 = androidx.datastore.preferences.protobuf.y3.O(r9, r5);
        r2 = r2 * 53;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0091, code lost:
        r2 = r2 * 53;
        r3 = Y(r9, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00a6, code lost:
        r2 = r2 * 53;
        r3 = Z(r9, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00cc, code lost:
        if (r3 != null) goto L_0x00e0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00cf, code lost:
        r2 = r2 * 53;
        r3 = androidx.datastore.preferences.protobuf.y3.O(r9, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00d5, code lost:
        r3 = r3.hashCode();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00de, code lost:
        if (r3 != null) goto L_0x00e0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00e0, code lost:
        r7 = r3.hashCode();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00e4, code lost:
        r2 = (r2 * 53) + r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00e8, code lost:
        r2 = r2 * 53;
        r3 = ((java.lang.String) androidx.datastore.preferences.protobuf.y3.O(r9, r5)).hashCode();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00fb, code lost:
        r3 = androidx.datastore.preferences.protobuf.h1.k(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0114, code lost:
        r3 = java.lang.Float.floatToIntBits(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x011f, code lost:
        r3 = java.lang.Double.doubleToLongBits(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0123, code lost:
        r3 = androidx.datastore.preferences.protobuf.h1.s(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x0127, code lost:
        r2 = r2 + r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0128, code lost:
        r1 = r1 + 3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int hashCode(T r9) {
        /*
            r8 = this;
            int[] r0 = r8.f10561a
            int r0 = r0.length
            r1 = 0
            r2 = r1
        L_0x0005:
            if (r1 >= r0) goto L_0x012c
            int r3 = r8.s0(r1)
            int r4 = r8.T(r1)
            long r5 = U(r3)
            int r3 = r0(r3)
            r7 = 37
            switch(r3) {
                case 0: goto L_0x0119;
                case 1: goto L_0x010e;
                case 2: goto L_0x0107;
                case 3: goto L_0x0107;
                case 4: goto L_0x0100;
                case 5: goto L_0x0107;
                case 6: goto L_0x0100;
                case 7: goto L_0x00f5;
                case 8: goto L_0x00e8;
                case 9: goto L_0x00da;
                case 10: goto L_0x00cf;
                case 11: goto L_0x0100;
                case 12: goto L_0x0100;
                case 13: goto L_0x0100;
                case 14: goto L_0x0107;
                case 15: goto L_0x0100;
                case 16: goto L_0x0107;
                case 17: goto L_0x00c8;
                case 18: goto L_0x00cf;
                case 19: goto L_0x00cf;
                case 20: goto L_0x00cf;
                case 21: goto L_0x00cf;
                case 22: goto L_0x00cf;
                case 23: goto L_0x00cf;
                case 24: goto L_0x00cf;
                case 25: goto L_0x00cf;
                case 26: goto L_0x00cf;
                case 27: goto L_0x00cf;
                case 28: goto L_0x00cf;
                case 29: goto L_0x00cf;
                case 30: goto L_0x00cf;
                case 31: goto L_0x00cf;
                case 32: goto L_0x00cf;
                case 33: goto L_0x00cf;
                case 34: goto L_0x00cf;
                case 35: goto L_0x00cf;
                case 36: goto L_0x00cf;
                case 37: goto L_0x00cf;
                case 38: goto L_0x00cf;
                case 39: goto L_0x00cf;
                case 40: goto L_0x00cf;
                case 41: goto L_0x00cf;
                case 42: goto L_0x00cf;
                case 43: goto L_0x00cf;
                case 44: goto L_0x00cf;
                case 45: goto L_0x00cf;
                case 46: goto L_0x00cf;
                case 47: goto L_0x00cf;
                case 48: goto L_0x00cf;
                case 49: goto L_0x00cf;
                case 50: goto L_0x00cf;
                case 51: goto L_0x00bb;
                case 52: goto L_0x00ae;
                case 53: goto L_0x00a0;
                case 54: goto L_0x0099;
                case 55: goto L_0x008b;
                case 56: goto L_0x0084;
                case 57: goto L_0x007d;
                case 58: goto L_0x006f;
                case 59: goto L_0x0067;
                case 60: goto L_0x0059;
                case 61: goto L_0x0051;
                case 62: goto L_0x004a;
                case 63: goto L_0x0043;
                case 64: goto L_0x003c;
                case 65: goto L_0x0034;
                case 66: goto L_0x002d;
                case 67: goto L_0x0025;
                case 68: goto L_0x001e;
                default: goto L_0x001c;
            }
        L_0x001c:
            goto L_0x0128
        L_0x001e:
            boolean r3 = r8.H(r9, r4, r1)
            if (r3 == 0) goto L_0x0128
            goto L_0x005f
        L_0x0025:
            boolean r3 = r8.H(r9, r4, r1)
            if (r3 == 0) goto L_0x0128
            goto L_0x00a6
        L_0x002d:
            boolean r3 = r8.H(r9, r4, r1)
            if (r3 == 0) goto L_0x0128
            goto L_0x0049
        L_0x0034:
            boolean r3 = r8.H(r9, r4, r1)
            if (r3 == 0) goto L_0x0128
            goto L_0x00a6
        L_0x003c:
            boolean r3 = r8.H(r9, r4, r1)
            if (r3 == 0) goto L_0x0128
            goto L_0x0049
        L_0x0043:
            boolean r3 = r8.H(r9, r4, r1)
            if (r3 == 0) goto L_0x0128
        L_0x0049:
            goto L_0x0091
        L_0x004a:
            boolean r3 = r8.H(r9, r4, r1)
            if (r3 == 0) goto L_0x0128
            goto L_0x0091
        L_0x0051:
            boolean r3 = r8.H(r9, r4, r1)
            if (r3 == 0) goto L_0x0128
            goto L_0x00cf
        L_0x0059:
            boolean r3 = r8.H(r9, r4, r1)
            if (r3 == 0) goto L_0x0128
        L_0x005f:
            java.lang.Object r3 = androidx.datastore.preferences.protobuf.y3.O(r9, r5)
            int r2 = r2 * 53
            goto L_0x00d5
        L_0x0067:
            boolean r3 = r8.H(r9, r4, r1)
            if (r3 == 0) goto L_0x0128
            goto L_0x00e8
        L_0x006f:
            boolean r3 = r8.H(r9, r4, r1)
            if (r3 == 0) goto L_0x0128
            int r2 = r2 * 53
            boolean r3 = V(r9, r5)
            goto L_0x00fb
        L_0x007d:
            boolean r3 = r8.H(r9, r4, r1)
            if (r3 == 0) goto L_0x0128
            goto L_0x0091
        L_0x0084:
            boolean r3 = r8.H(r9, r4, r1)
            if (r3 == 0) goto L_0x0128
            goto L_0x00a6
        L_0x008b:
            boolean r3 = r8.H(r9, r4, r1)
            if (r3 == 0) goto L_0x0128
        L_0x0091:
            int r2 = r2 * 53
            int r3 = Y(r9, r5)
            goto L_0x0127
        L_0x0099:
            boolean r3 = r8.H(r9, r4, r1)
            if (r3 == 0) goto L_0x0128
            goto L_0x00a6
        L_0x00a0:
            boolean r3 = r8.H(r9, r4, r1)
            if (r3 == 0) goto L_0x0128
        L_0x00a6:
            int r2 = r2 * 53
            long r3 = Z(r9, r5)
            goto L_0x0123
        L_0x00ae:
            boolean r3 = r8.H(r9, r4, r1)
            if (r3 == 0) goto L_0x0128
            int r2 = r2 * 53
            float r3 = X(r9, r5)
            goto L_0x0114
        L_0x00bb:
            boolean r3 = r8.H(r9, r4, r1)
            if (r3 == 0) goto L_0x0128
            int r2 = r2 * 53
            double r3 = W(r9, r5)
            goto L_0x011f
        L_0x00c8:
            java.lang.Object r3 = androidx.datastore.preferences.protobuf.y3.O(r9, r5)
            if (r3 == 0) goto L_0x00e4
            goto L_0x00e0
        L_0x00cf:
            int r2 = r2 * 53
            java.lang.Object r3 = androidx.datastore.preferences.protobuf.y3.O(r9, r5)
        L_0x00d5:
            int r3 = r3.hashCode()
            goto L_0x0127
        L_0x00da:
            java.lang.Object r3 = androidx.datastore.preferences.protobuf.y3.O(r9, r5)
            if (r3 == 0) goto L_0x00e4
        L_0x00e0:
            int r7 = r3.hashCode()
        L_0x00e4:
            int r2 = r2 * 53
            int r2 = r2 + r7
            goto L_0x0128
        L_0x00e8:
            int r2 = r2 * 53
            java.lang.Object r3 = androidx.datastore.preferences.protobuf.y3.O(r9, r5)
            java.lang.String r3 = (java.lang.String) r3
            int r3 = r3.hashCode()
            goto L_0x0127
        L_0x00f5:
            int r2 = r2 * 53
            boolean r3 = androidx.datastore.preferences.protobuf.y3.u(r9, r5)
        L_0x00fb:
            int r3 = androidx.datastore.preferences.protobuf.h1.k(r3)
            goto L_0x0127
        L_0x0100:
            int r2 = r2 * 53
            int r3 = androidx.datastore.preferences.protobuf.y3.I(r9, r5)
            goto L_0x0127
        L_0x0107:
            int r2 = r2 * 53
            long r3 = androidx.datastore.preferences.protobuf.y3.L(r9, r5)
            goto L_0x0123
        L_0x010e:
            int r2 = r2 * 53
            float r3 = androidx.datastore.preferences.protobuf.y3.F(r9, r5)
        L_0x0114:
            int r3 = java.lang.Float.floatToIntBits(r3)
            goto L_0x0127
        L_0x0119:
            int r2 = r2 * 53
            double r3 = androidx.datastore.preferences.protobuf.y3.D(r9, r5)
        L_0x011f:
            long r3 = java.lang.Double.doubleToLongBits(r3)
        L_0x0123:
            int r3 = androidx.datastore.preferences.protobuf.h1.s(r3)
        L_0x0127:
            int r2 = r2 + r3
        L_0x0128:
            int r1 = r1 + 3
            goto L_0x0005
        L_0x012c:
            int r2 = r2 * 53
            androidx.datastore.preferences.protobuf.u3<?, ?> r0 = r8.f10575o
            java.lang.Object r0 = r0.g(r9)
            int r0 = r0.hashCode()
            int r2 = r2 + r0
            boolean r0 = r8.f10566f
            if (r0 == 0) goto L_0x014a
            int r2 = r2 * 53
            androidx.datastore.preferences.protobuf.p0<?> r0 = r8.f10576p
            androidx.datastore.preferences.protobuf.x0 r9 = r0.c(r9)
            int r9 = r9.hashCode()
            int r2 = r2 + r9
        L_0x014a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.b2.hashCode(java.lang.Object):int");
    }

    /* access modifiers changed from: package-private */
    public int v() {
        return this.f10561a.length * 3;
    }
}
