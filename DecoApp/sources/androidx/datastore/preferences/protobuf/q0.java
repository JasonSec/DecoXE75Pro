package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.GeneratedMessageLite;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

final class q0 extends p0<GeneratedMessageLite.g> {

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10733a;

        /* JADX WARNING: Can't wrap try/catch for region: R(36:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|(3:35|36|38)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(38:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|38) */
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
        /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x00cc */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                androidx.datastore.preferences.protobuf.WireFormat$FieldType[] r0 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f10733a = r0
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.DOUBLE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f10733a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.FLOAT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f10733a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.INT64     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f10733a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.UINT64     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f10733a     // Catch:{ NoSuchFieldError -> 0x003e }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.INT32     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f10733a     // Catch:{ NoSuchFieldError -> 0x0049 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.FIXED64     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f10733a     // Catch:{ NoSuchFieldError -> 0x0054 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.FIXED32     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f10733a     // Catch:{ NoSuchFieldError -> 0x0060 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.BOOL     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f10733a     // Catch:{ NoSuchFieldError -> 0x006c }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.UINT32     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f10733a     // Catch:{ NoSuchFieldError -> 0x0078 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.SFIXED32     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f10733a     // Catch:{ NoSuchFieldError -> 0x0084 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.SFIXED64     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r0 = f10733a     // Catch:{ NoSuchFieldError -> 0x0090 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.SINT32     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                int[] r0 = f10733a     // Catch:{ NoSuchFieldError -> 0x009c }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.SINT64     // Catch:{ NoSuchFieldError -> 0x009c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                int[] r0 = f10733a     // Catch:{ NoSuchFieldError -> 0x00a8 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.ENUM     // Catch:{ NoSuchFieldError -> 0x00a8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a8 }
                r2 = 14
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00a8 }
            L_0x00a8:
                int[] r0 = f10733a     // Catch:{ NoSuchFieldError -> 0x00b4 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.BYTES     // Catch:{ NoSuchFieldError -> 0x00b4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b4 }
                r2 = 15
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00b4 }
            L_0x00b4:
                int[] r0 = f10733a     // Catch:{ NoSuchFieldError -> 0x00c0 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.STRING     // Catch:{ NoSuchFieldError -> 0x00c0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c0 }
                r2 = 16
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00c0 }
            L_0x00c0:
                int[] r0 = f10733a     // Catch:{ NoSuchFieldError -> 0x00cc }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.GROUP     // Catch:{ NoSuchFieldError -> 0x00cc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00cc }
                r2 = 17
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00cc }
            L_0x00cc:
                int[] r0 = f10733a     // Catch:{ NoSuchFieldError -> 0x00d8 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.MESSAGE     // Catch:{ NoSuchFieldError -> 0x00d8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00d8 }
                r2 = 18
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00d8 }
            L_0x00d8:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.q0.a.<clinit>():void");
        }
    }

    q0() {
    }

    /* access modifiers changed from: package-private */
    public int a(Map.Entry<?, ?> entry) {
        return ((GeneratedMessageLite.g) entry.getKey()).getNumber();
    }

    /* access modifiers changed from: package-private */
    public Object b(o0 o0Var, y1 y1Var, int i10) {
        return o0Var.c(y1Var, i10);
    }

    /* access modifiers changed from: package-private */
    public x0<GeneratedMessageLite.g> c(Object obj) {
        return ((GeneratedMessageLite.e) obj).extensions;
    }

    /* access modifiers changed from: package-private */
    public x0<GeneratedMessageLite.g> d(Object obj) {
        return ((GeneratedMessageLite.e) obj).E2();
    }

    /* access modifiers changed from: package-private */
    public boolean e(y1 y1Var) {
        return y1Var instanceof GeneratedMessageLite.e;
    }

    /* access modifiers changed from: package-private */
    public void f(Object obj) {
        c(obj).I();
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x016d, code lost:
        r4 = java.lang.Long.valueOf(r0);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public <UT, UB> UB g(androidx.datastore.preferences.protobuf.v2 r4, java.lang.Object r5, androidx.datastore.preferences.protobuf.o0 r6, androidx.datastore.preferences.protobuf.x0<androidx.datastore.preferences.protobuf.GeneratedMessageLite.g> r7, UB r8, androidx.datastore.preferences.protobuf.u3<UT, UB> r9) throws java.io.IOException {
        /*
            r3 = this;
            androidx.datastore.preferences.protobuf.GeneratedMessageLite$h r5 = (androidx.datastore.preferences.protobuf.GeneratedMessageLite.h) r5
            int r0 = r5.d()
            androidx.datastore.preferences.protobuf.GeneratedMessageLite$g r1 = r5.f10496d
            boolean r1 = r1.d()
            if (r1 == 0) goto L_0x00d2
            androidx.datastore.preferences.protobuf.GeneratedMessageLite$g r1 = r5.f10496d
            boolean r1 = r1.isPacked()
            if (r1 == 0) goto L_0x00d2
            int[] r6 = androidx.datastore.preferences.protobuf.q0.a.f10733a
            androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = r5.b()
            int r1 = r1.ordinal()
            r6 = r6[r1]
            switch(r6) {
                case 1: goto L_0x00c3;
                case 2: goto L_0x00ba;
                case 3: goto L_0x00b1;
                case 4: goto L_0x00a8;
                case 5: goto L_0x009f;
                case 6: goto L_0x0096;
                case 7: goto L_0x008d;
                case 8: goto L_0x0084;
                case 9: goto L_0x007b;
                case 10: goto L_0x0072;
                case 11: goto L_0x0069;
                case 12: goto L_0x0060;
                case 13: goto L_0x0056;
                case 14: goto L_0x0042;
                default: goto L_0x0025;
            }
        L_0x0025:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "Type cannot be packed: "
            r6.append(r7)
            androidx.datastore.preferences.protobuf.GeneratedMessageLite$g r5 = r5.f10496d
            androidx.datastore.preferences.protobuf.WireFormat$FieldType r5 = r5.f()
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            r4.<init>(r5)
            throw r4
        L_0x0042:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r4.i(r6)
            androidx.datastore.preferences.protobuf.GeneratedMessageLite$g r4 = r5.f10496d
            androidx.datastore.preferences.protobuf.h1$d r4 = r4.b()
            java.lang.Object r8 = androidx.datastore.preferences.protobuf.y2.B(r0, r6, r4, r8, r9)
            goto L_0x00cb
        L_0x0056:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r4.c(r6)
            goto L_0x00cb
        L_0x0060:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r4.q(r6)
            goto L_0x00cb
        L_0x0069:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r4.u(r6)
            goto L_0x00cb
        L_0x0072:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r4.b(r6)
            goto L_0x00cb
        L_0x007b:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r4.s(r6)
            goto L_0x00cb
        L_0x0084:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r4.l(r6)
            goto L_0x00cb
        L_0x008d:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r4.w(r6)
            goto L_0x00cb
        L_0x0096:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r4.p(r6)
            goto L_0x00cb
        L_0x009f:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r4.v(r6)
            goto L_0x00cb
        L_0x00a8:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r4.f(r6)
            goto L_0x00cb
        L_0x00b1:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r4.h(r6)
            goto L_0x00cb
        L_0x00ba:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r4.B(r6)
            goto L_0x00cb
        L_0x00c3:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r4.G(r6)
        L_0x00cb:
            androidx.datastore.preferences.protobuf.GeneratedMessageLite$g r4 = r5.f10496d
            r7.O(r4, r6)
            goto L_0x01b5
        L_0x00d2:
            androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = r5.b()
            androidx.datastore.preferences.protobuf.WireFormat$FieldType r2 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.ENUM
            if (r1 != r2) goto L_0x00ef
            int r4 = r4.o()
            androidx.datastore.preferences.protobuf.GeneratedMessageLite$g r6 = r5.f10496d
            androidx.datastore.preferences.protobuf.h1$d r6 = r6.b()
            androidx.datastore.preferences.protobuf.h1$c r6 = r6.a(r4)
            if (r6 != 0) goto L_0x015f
            java.lang.Object r4 = androidx.datastore.preferences.protobuf.y2.Q(r0, r4, r8, r9)
            return r4
        L_0x00ef:
            int[] r9 = androidx.datastore.preferences.protobuf.q0.a.f10733a
            androidx.datastore.preferences.protobuf.WireFormat$FieldType r0 = r5.b()
            int r0 = r0.ordinal()
            r9 = r9[r0]
            switch(r9) {
                case 1: goto L_0x017b;
                case 2: goto L_0x0172;
                case 3: goto L_0x0169;
                case 4: goto L_0x0164;
                case 5: goto L_0x015b;
                case 6: goto L_0x0156;
                case 7: goto L_0x0151;
                case 8: goto L_0x0148;
                case 9: goto L_0x0143;
                case 10: goto L_0x013e;
                case 11: goto L_0x0139;
                case 12: goto L_0x0134;
                case 13: goto L_0x012f;
                case 14: goto L_0x0127;
                case 15: goto L_0x0122;
                case 16: goto L_0x011d;
                case 17: goto L_0x010f;
                case 18: goto L_0x0101;
                default: goto L_0x00fe;
            }
        L_0x00fe:
            r4 = 0
            goto L_0x0183
        L_0x0101:
            androidx.datastore.preferences.protobuf.y1 r9 = r5.c()
            java.lang.Class r9 = r9.getClass()
            java.lang.Object r4 = r4.M(r9, r6)
            goto L_0x0183
        L_0x010f:
            androidx.datastore.preferences.protobuf.y1 r9 = r5.c()
            java.lang.Class r9 = r9.getClass()
            java.lang.Object r4 = r4.O(r9, r6)
            goto L_0x0183
        L_0x011d:
            java.lang.String r4 = r4.y()
            goto L_0x0183
        L_0x0122:
            androidx.datastore.preferences.protobuf.ByteString r4 = r4.n()
            goto L_0x0183
        L_0x0127:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "Shouldn't reach here."
            r4.<init>(r5)
            throw r4
        L_0x012f:
            long r0 = r4.x()
            goto L_0x016d
        L_0x0134:
            int r4 = r4.k()
            goto L_0x015f
        L_0x0139:
            long r0 = r4.e()
            goto L_0x016d
        L_0x013e:
            int r4 = r4.E()
            goto L_0x015f
        L_0x0143:
            int r4 = r4.g()
            goto L_0x015f
        L_0x0148:
            boolean r4 = r4.d()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            goto L_0x0183
        L_0x0151:
            int r4 = r4.t()
            goto L_0x015f
        L_0x0156:
            long r0 = r4.a()
            goto L_0x016d
        L_0x015b:
            int r4 = r4.o()
        L_0x015f:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            goto L_0x0183
        L_0x0164:
            long r0 = r4.r()
            goto L_0x016d
        L_0x0169:
            long r0 = r4.H()
        L_0x016d:
            java.lang.Long r4 = java.lang.Long.valueOf(r0)
            goto L_0x0183
        L_0x0172:
            float r4 = r4.readFloat()
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            goto L_0x0183
        L_0x017b:
            double r0 = r4.readDouble()
            java.lang.Double r4 = java.lang.Double.valueOf(r0)
        L_0x0183:
            boolean r6 = r5.f()
            if (r6 == 0) goto L_0x018f
            androidx.datastore.preferences.protobuf.GeneratedMessageLite$g r5 = r5.f10496d
            r7.h(r5, r4)
            goto L_0x01b5
        L_0x018f:
            int[] r6 = androidx.datastore.preferences.protobuf.q0.a.f10733a
            androidx.datastore.preferences.protobuf.WireFormat$FieldType r9 = r5.b()
            int r9 = r9.ordinal()
            r6 = r6[r9]
            r9 = 17
            if (r6 == r9) goto L_0x01a4
            r9 = 18
            if (r6 == r9) goto L_0x01a4
            goto L_0x01b0
        L_0x01a4:
            androidx.datastore.preferences.protobuf.GeneratedMessageLite$g r6 = r5.f10496d
            java.lang.Object r6 = r7.u(r6)
            if (r6 == 0) goto L_0x01b0
            java.lang.Object r4 = androidx.datastore.preferences.protobuf.h1.v(r6, r4)
        L_0x01b0:
            androidx.datastore.preferences.protobuf.GeneratedMessageLite$g r5 = r5.f10496d
            r7.O(r5, r4)
        L_0x01b5:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.q0.g(androidx.datastore.preferences.protobuf.v2, java.lang.Object, androidx.datastore.preferences.protobuf.o0, androidx.datastore.preferences.protobuf.x0, java.lang.Object, androidx.datastore.preferences.protobuf.u3):java.lang.Object");
    }

    /* access modifiers changed from: package-private */
    public void h(v2 v2Var, Object obj, o0 o0Var, x0<GeneratedMessageLite.g> x0Var) throws IOException {
        GeneratedMessageLite.h hVar = (GeneratedMessageLite.h) obj;
        x0Var.O(hVar.f10496d, v2Var.M(hVar.c().getClass(), o0Var));
    }

    /* access modifiers changed from: package-private */
    public void i(ByteString byteString, Object obj, o0 o0Var, x0<GeneratedMessageLite.g> x0Var) throws IOException {
        GeneratedMessageLite.h hVar = (GeneratedMessageLite.h) obj;
        y1 x02 = hVar.c().L0().x0();
        m T = m.T(ByteBuffer.wrap(byteString.toByteArray()), true);
        q2.a().f(x02, T, o0Var);
        x0Var.O(hVar.f10496d, x02);
        if (T.z() != Integer.MAX_VALUE) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
    }

    /* access modifiers changed from: package-private */
    public void j(Writer writer, Map.Entry<?, ?> entry) throws IOException {
        GeneratedMessageLite.g gVar = (GeneratedMessageLite.g) entry.getKey();
        if (gVar.d()) {
            switch (a.f10733a[gVar.f().ordinal()]) {
                case 1:
                    y2.Y(gVar.getNumber(), (List) entry.getValue(), writer, gVar.isPacked());
                    return;
                case 2:
                    y2.g0(gVar.getNumber(), (List) entry.getValue(), writer, gVar.isPacked());
                    return;
                case 3:
                    y2.m0(gVar.getNumber(), (List) entry.getValue(), writer, gVar.isPacked());
                    return;
                case 4:
                    y2.F0(gVar.getNumber(), (List) entry.getValue(), writer, gVar.isPacked());
                    return;
                case 5:
                case 14:
                    y2.k0(gVar.getNumber(), (List) entry.getValue(), writer, gVar.isPacked());
                    return;
                case 6:
                    y2.e0(gVar.getNumber(), (List) entry.getValue(), writer, gVar.isPacked());
                    return;
                case 7:
                    y2.c0(gVar.getNumber(), (List) entry.getValue(), writer, gVar.isPacked());
                    return;
                case 8:
                    y2.U(gVar.getNumber(), (List) entry.getValue(), writer, gVar.isPacked());
                    return;
                case 9:
                    y2.D0(gVar.getNumber(), (List) entry.getValue(), writer, gVar.isPacked());
                    return;
                case 10:
                    y2.s0(gVar.getNumber(), (List) entry.getValue(), writer, gVar.isPacked());
                    return;
                case 11:
                    y2.u0(gVar.getNumber(), (List) entry.getValue(), writer, gVar.isPacked());
                    return;
                case 12:
                    y2.w0(gVar.getNumber(), (List) entry.getValue(), writer, gVar.isPacked());
                    return;
                case 13:
                    y2.y0(gVar.getNumber(), (List) entry.getValue(), writer, gVar.isPacked());
                    return;
                case 15:
                    y2.W(gVar.getNumber(), (List) entry.getValue(), writer);
                    return;
                case 16:
                    y2.B0(gVar.getNumber(), (List) entry.getValue(), writer);
                    return;
                case 17:
                    List list = (List) entry.getValue();
                    if (list != null && !list.isEmpty()) {
                        y2.i0(gVar.getNumber(), (List) entry.getValue(), writer, q2.a().i(list.get(0).getClass()));
                        return;
                    }
                    return;
                case 18:
                    List list2 = (List) entry.getValue();
                    if (list2 != null && !list2.isEmpty()) {
                        y2.q0(gVar.getNumber(), (List) entry.getValue(), writer, q2.a().i(list2.get(0).getClass()));
                        return;
                    }
                    return;
                default:
                    return;
            }
        } else {
            switch (a.f10733a[gVar.f().ordinal()]) {
                case 1:
                    writer.q(gVar.getNumber(), ((Double) entry.getValue()).doubleValue());
                    return;
                case 2:
                    writer.F(gVar.getNumber(), ((Float) entry.getValue()).floatValue());
                    return;
                case 3:
                    writer.x(gVar.getNumber(), ((Long) entry.getValue()).longValue());
                    return;
                case 4:
                    writer.g(gVar.getNumber(), ((Long) entry.getValue()).longValue());
                    return;
                case 5:
                case 14:
                    writer.i(gVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    return;
                case 6:
                    writer.t(gVar.getNumber(), ((Long) entry.getValue()).longValue());
                    return;
                case 7:
                    writer.c(gVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    return;
                case 8:
                    writer.y(gVar.getNumber(), ((Boolean) entry.getValue()).booleanValue());
                    return;
                case 9:
                    writer.p(gVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    return;
                case 10:
                    writer.z(gVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    return;
                case 11:
                    writer.j(gVar.getNumber(), ((Long) entry.getValue()).longValue());
                    return;
                case 12:
                    writer.L(gVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    return;
                case 13:
                    writer.n(gVar.getNumber(), ((Long) entry.getValue()).longValue());
                    return;
                case 15:
                    writer.O(gVar.getNumber(), (ByteString) entry.getValue());
                    return;
                case 16:
                    writer.f(gVar.getNumber(), (String) entry.getValue());
                    return;
                case 17:
                    writer.R(gVar.getNumber(), entry.getValue(), q2.a().i(entry.getValue().getClass()));
                    return;
                case 18:
                    writer.P(gVar.getNumber(), entry.getValue(), q2.a().i(entry.getValue().getClass()));
                    return;
                default:
                    return;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void k(Object obj, x0<GeneratedMessageLite.g> x0Var) {
        ((GeneratedMessageLite.e) obj).extensions = x0Var;
    }
}
