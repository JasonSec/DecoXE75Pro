package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.Writer;
import androidx.datastore.preferences.protobuf.s1;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

final class y implements Writer {

    /* renamed from: a  reason: collision with root package name */
    private final CodedOutputStream f10889a;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10890a;

        /* JADX WARNING: Can't wrap try/catch for region: R(26:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|26) */
        /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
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
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                androidx.datastore.preferences.protobuf.WireFormat$FieldType[] r0 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f10890a = r0
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.BOOL     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f10890a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.FIXED32     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f10890a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.INT32     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f10890a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.SFIXED32     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f10890a     // Catch:{ NoSuchFieldError -> 0x003e }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.SINT32     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f10890a     // Catch:{ NoSuchFieldError -> 0x0049 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.UINT32     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f10890a     // Catch:{ NoSuchFieldError -> 0x0054 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.FIXED64     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f10890a     // Catch:{ NoSuchFieldError -> 0x0060 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.INT64     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f10890a     // Catch:{ NoSuchFieldError -> 0x006c }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.SFIXED64     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f10890a     // Catch:{ NoSuchFieldError -> 0x0078 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.SINT64     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f10890a     // Catch:{ NoSuchFieldError -> 0x0084 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.UINT64     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r0 = f10890a     // Catch:{ NoSuchFieldError -> 0x0090 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.STRING     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.y.a.<clinit>():void");
        }
    }

    private y(CodedOutputStream codedOutputStream) {
        CodedOutputStream codedOutputStream2 = (CodedOutputStream) h1.e(codedOutputStream, "output");
        this.f10889a = codedOutputStream2;
        codedOutputStream2.f10449a = this;
    }

    public static y T(CodedOutputStream codedOutputStream) {
        y yVar = codedOutputStream.f10449a;
        return yVar != null ? yVar : new y(codedOutputStream);
    }

    private <V> void V(int i10, boolean z10, V v10, s1.b<Boolean, V> bVar) throws IOException {
        this.f10889a.g2(i10, 2);
        this.f10889a.h2(s1.b(bVar, Boolean.valueOf(z10), v10));
        s1.l(this.f10889a, bVar, Boolean.valueOf(z10), v10);
    }

    private <V> void W(int i10, s1.b<Integer, V> bVar, Map<Integer, V> map) throws IOException {
        int size = map.size();
        int[] iArr = new int[size];
        int i11 = 0;
        for (Integer intValue : map.keySet()) {
            iArr[i11] = intValue.intValue();
            i11++;
        }
        Arrays.sort(iArr);
        for (int i12 = 0; i12 < size; i12++) {
            int i13 = iArr[i12];
            V v10 = map.get(Integer.valueOf(i13));
            this.f10889a.g2(i10, 2);
            this.f10889a.h2(s1.b(bVar, Integer.valueOf(i13), v10));
            s1.l(this.f10889a, bVar, Integer.valueOf(i13), v10);
        }
    }

    private <V> void X(int i10, s1.b<Long, V> bVar, Map<Long, V> map) throws IOException {
        int size = map.size();
        long[] jArr = new long[size];
        int i11 = 0;
        for (Long longValue : map.keySet()) {
            jArr[i11] = longValue.longValue();
            i11++;
        }
        Arrays.sort(jArr);
        for (int i12 = 0; i12 < size; i12++) {
            long j10 = jArr[i12];
            V v10 = map.get(Long.valueOf(j10));
            this.f10889a.g2(i10, 2);
            this.f10889a.h2(s1.b(bVar, Long.valueOf(j10), v10));
            s1.l(this.f10889a, bVar, Long.valueOf(j10), v10);
        }
    }

    private <K, V> void Y(int i10, s1.b<K, V> bVar, Map<K, V> map) throws IOException {
        switch (a.f10890a[bVar.f10788a.ordinal()]) {
            case 1:
                V v10 = map.get(Boolean.FALSE);
                if (v10 != null) {
                    V(i10, false, v10, bVar);
                }
                V v11 = map.get(Boolean.TRUE);
                if (v11 != null) {
                    V(i10, true, v11, bVar);
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                W(i10, bVar, map);
                return;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                X(i10, bVar, map);
                return;
            case 12:
                Z(i10, bVar, map);
                return;
            default:
                throw new IllegalArgumentException("does not support key type: " + bVar.f10788a);
        }
    }

    private <V> void Z(int i10, s1.b<String, V> bVar, Map<String, V> map) throws IOException {
        int size = map.size();
        String[] strArr = new String[size];
        int i11 = 0;
        for (String str : map.keySet()) {
            strArr[i11] = str;
            i11++;
        }
        Arrays.sort(strArr);
        for (int i12 = 0; i12 < size; i12++) {
            String str2 = strArr[i12];
            V v10 = map.get(str2);
            this.f10889a.g2(i10, 2);
            this.f10889a.h2(s1.b(bVar, str2, v10));
            s1.l(this.f10889a, bVar, str2, v10);
        }
    }

    private void a0(int i10, Object obj) throws IOException {
        if (obj instanceof String) {
            this.f10889a.f(i10, (String) obj);
        } else {
            this.f10889a.O(i10, (ByteString) obj);
        }
    }

    public void A(int i10) throws IOException {
        this.f10889a.g2(i10, 3);
    }

    public void B(int i10, List<Long> list, boolean z10) throws IOException {
        int i11 = 0;
        if (z10) {
            this.f10889a.g2(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += CodedOutputStream.p0(list.get(i13).longValue());
            }
            this.f10889a.h2(i12);
            while (i11 < list.size()) {
                this.f10889a.D1(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.f10889a.t(i10, list.get(i11).longValue());
            i11++;
        }
    }

    public void C(int i10, List<Integer> list, boolean z10) throws IOException {
        int i11 = 0;
        if (z10) {
            this.f10889a.g2(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += CodedOutputStream.O0(list.get(i13).intValue());
            }
            this.f10889a.h2(i12);
            while (i11 < list.size()) {
                this.f10889a.b2(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.f10889a.z(i10, list.get(i11).intValue());
            i11++;
        }
    }

    public void D(int i10, List<Boolean> list, boolean z10) throws IOException {
        int i11 = 0;
        if (z10) {
            this.f10889a.g2(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += CodedOutputStream.b0(list.get(i13).booleanValue());
            }
            this.f10889a.h2(i12);
            while (i11 < list.size()) {
                this.f10889a.t1(list.get(i11).booleanValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.f10889a.y(i10, list.get(i11).booleanValue());
            i11++;
        }
    }

    public void E(int i10, Object obj) throws IOException {
        this.f10889a.F1(i10, (y1) obj);
    }

    public void F(int i10, float f10) throws IOException {
        this.f10889a.F(i10, f10);
    }

    public void G(int i10) throws IOException {
        this.f10889a.g2(i10, 4);
    }

    public void H(int i10, List<Integer> list, boolean z10) throws IOException {
        int i11 = 0;
        if (z10) {
            this.f10889a.g2(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += CodedOutputStream.S0(list.get(i13).intValue());
            }
            this.f10889a.h2(i12);
            while (i11 < list.size()) {
                this.f10889a.d2(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.f10889a.L(i10, list.get(i11).intValue());
            i11++;
        }
    }

    public void I(int i10, int i11) throws IOException {
        this.f10889a.I(i10, i11);
    }

    public void J(int i10, List<Long> list, boolean z10) throws IOException {
        int i11 = 0;
        if (z10) {
            this.f10889a.g2(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += CodedOutputStream.z0(list.get(i13).longValue());
            }
            this.f10889a.h2(i12);
            while (i11 < list.size()) {
                this.f10889a.K1(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.f10889a.x(i10, list.get(i11).longValue());
            i11++;
        }
    }

    public void K(int i10, List<Double> list, boolean z10) throws IOException {
        int i11 = 0;
        if (z10) {
            this.f10889a.g2(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += CodedOutputStream.j0(list.get(i13).doubleValue());
            }
            this.f10889a.h2(i12);
            while (i11 < list.size()) {
                this.f10889a.A1(list.get(i11).doubleValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.f10889a.q(i10, list.get(i11).doubleValue());
            i11++;
        }
    }

    public void L(int i10, int i11) throws IOException {
        this.f10889a.L(i10, i11);
    }

    public void M(int i10, List<ByteString> list) throws IOException {
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.f10889a.O(i10, list.get(i11));
        }
    }

    public void N(int i10, List<?> list, w2 w2Var) throws IOException {
        for (int i11 = 0; i11 < list.size(); i11++) {
            R(i10, list.get(i11), w2Var);
        }
    }

    public void O(int i10, ByteString byteString) throws IOException {
        this.f10889a.O(i10, byteString);
    }

    public void P(int i10, Object obj, w2 w2Var) throws IOException {
        this.f10889a.M1(i10, (y1) obj, w2Var);
    }

    public <K, V> void Q(int i10, s1.b<K, V> bVar, Map<K, V> map) throws IOException {
        if (this.f10889a.h1()) {
            Y(i10, bVar, map);
            return;
        }
        for (Map.Entry next : map.entrySet()) {
            this.f10889a.g2(i10, 2);
            this.f10889a.h2(s1.b(bVar, next.getKey(), next.getValue()));
            s1.l(this.f10889a, bVar, next.getKey(), next.getValue());
        }
    }

    public void R(int i10, Object obj, w2 w2Var) throws IOException {
        this.f10889a.G1(i10, (y1) obj, w2Var);
    }

    public void S(int i10, List<?> list, w2 w2Var) throws IOException {
        for (int i11 = 0; i11 < list.size(); i11++) {
            P(i10, list.get(i11), w2Var);
        }
    }

    public int U() {
        return this.f10889a.f1();
    }

    public void a(int i10, List<Float> list, boolean z10) throws IOException {
        int i11 = 0;
        if (z10) {
            this.f10889a.g2(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += CodedOutputStream.r0(list.get(i13).floatValue());
            }
            this.f10889a.h2(i12);
            while (i11 < list.size()) {
                this.f10889a.E1(list.get(i11).floatValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.f10889a.F(i10, list.get(i11).floatValue());
            i11++;
        }
    }

    public final void b(int i10, Object obj) throws IOException {
        if (obj instanceof ByteString) {
            this.f10889a.Y1(i10, (ByteString) obj);
        } else {
            this.f10889a.P1(i10, (y1) obj);
        }
    }

    public void c(int i10, int i11) throws IOException {
        this.f10889a.c(i10, i11);
    }

    public void d(int i10, List<?> list) throws IOException {
        for (int i11 = 0; i11 < list.size(); i11++) {
            E(i10, list.get(i11));
        }
    }

    public void e(int i10, List<String> list) throws IOException {
        int i11 = 0;
        if (list instanceof m1) {
            m1 m1Var = (m1) list;
            while (i11 < list.size()) {
                a0(i10, m1Var.U(i11));
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.f10889a.f(i10, list.get(i11));
            i11++;
        }
    }

    public void f(int i10, String str) throws IOException {
        this.f10889a.f(i10, str);
    }

    public void g(int i10, long j10) throws IOException {
        this.f10889a.g(i10, j10);
    }

    public void h(int i10, List<Integer> list, boolean z10) throws IOException {
        int i11 = 0;
        if (z10) {
            this.f10889a.g2(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += CodedOutputStream.x0(list.get(i13).intValue());
            }
            this.f10889a.h2(i12);
            while (i11 < list.size()) {
                this.f10889a.J1(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.f10889a.i(i10, list.get(i11).intValue());
            i11++;
        }
    }

    public void i(int i10, int i11) throws IOException {
        this.f10889a.i(i10, i11);
    }

    public void j(int i10, long j10) throws IOException {
        this.f10889a.j(i10, j10);
    }

    public void k(int i10, List<Integer> list, boolean z10) throws IOException {
        int i11 = 0;
        if (z10) {
            this.f10889a.g2(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += CodedOutputStream.n0(list.get(i13).intValue());
            }
            this.f10889a.h2(i12);
            while (i11 < list.size()) {
                this.f10889a.C1(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.f10889a.c(i10, list.get(i11).intValue());
            i11++;
        }
    }

    public void l(int i10, List<Integer> list, boolean z10) throws IOException {
        int i11 = 0;
        if (z10) {
            this.f10889a.g2(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += CodedOutputStream.Z0(list.get(i13).intValue());
            }
            this.f10889a.h2(i12);
            while (i11 < list.size()) {
                this.f10889a.h2(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.f10889a.p(i10, list.get(i11).intValue());
            i11++;
        }
    }

    public void m(int i10, List<Long> list, boolean z10) throws IOException {
        int i11 = 0;
        if (z10) {
            this.f10889a.g2(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += CodedOutputStream.U0(list.get(i13).longValue());
            }
            this.f10889a.h2(i12);
            while (i11 < list.size()) {
                this.f10889a.e2(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.f10889a.n(i10, list.get(i11).longValue());
            i11++;
        }
    }

    public void n(int i10, long j10) throws IOException {
        this.f10889a.n(i10, j10);
    }

    public void o(int i10, List<Integer> list, boolean z10) throws IOException {
        int i11 = 0;
        if (z10) {
            this.f10889a.g2(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += CodedOutputStream.l0(list.get(i13).intValue());
            }
            this.f10889a.h2(i12);
            while (i11 < list.size()) {
                this.f10889a.B1(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.f10889a.I(i10, list.get(i11).intValue());
            i11++;
        }
    }

    public void p(int i10, int i11) throws IOException {
        this.f10889a.p(i10, i11);
    }

    public void q(int i10, double d10) throws IOException {
        this.f10889a.q(i10, d10);
    }

    public void r(int i10, List<Long> list, boolean z10) throws IOException {
        int i11 = 0;
        if (z10) {
            this.f10889a.g2(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += CodedOutputStream.Q0(list.get(i13).longValue());
            }
            this.f10889a.h2(i12);
            while (i11 < list.size()) {
                this.f10889a.c2(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.f10889a.j(i10, list.get(i11).longValue());
            i11++;
        }
    }

    public void s(int i10, List<Long> list, boolean z10) throws IOException {
        int i11 = 0;
        if (z10) {
            this.f10889a.g2(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += CodedOutputStream.b1(list.get(i13).longValue());
            }
            this.f10889a.h2(i12);
            while (i11 < list.size()) {
                this.f10889a.i2(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.f10889a.g(i10, list.get(i11).longValue());
            i11++;
        }
    }

    public void t(int i10, long j10) throws IOException {
        this.f10889a.t(i10, j10);
    }

    public Writer.FieldOrder u() {
        return Writer.FieldOrder.ASCENDING;
    }

    public void v(int i10, List<?> list) throws IOException {
        for (int i11 = 0; i11 < list.size(); i11++) {
            w(i10, list.get(i11));
        }
    }

    public void w(int i10, Object obj) throws IOException {
        this.f10889a.L1(i10, (y1) obj);
    }

    public void x(int i10, long j10) throws IOException {
        this.f10889a.x(i10, j10);
    }

    public void y(int i10, boolean z10) throws IOException {
        this.f10889a.y(i10, z10);
    }

    public void z(int i10, int i11) throws IOException {
        this.f10889a.z(i10, i11);
    }
}
