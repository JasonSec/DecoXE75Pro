package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.WireFormat;
import com.tplink.tpm5.component.more.voip.voicemail.view.VoiceSettingInputFragment;
import java.io.IOException;
import java.util.List;

final class x implements v2 {

    /* renamed from: g  reason: collision with root package name */
    private static final int f10864g = 3;

    /* renamed from: h  reason: collision with root package name */
    private static final int f10865h = 7;

    /* renamed from: i  reason: collision with root package name */
    private static final int f10866i = 0;

    /* renamed from: c  reason: collision with root package name */
    private final w f10867c;

    /* renamed from: d  reason: collision with root package name */
    private int f10868d;

    /* renamed from: e  reason: collision with root package name */
    private int f10869e;

    /* renamed from: f  reason: collision with root package name */
    private int f10870f = 0;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10871a;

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
                f10871a = r0
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.BOOL     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f10871a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.BYTES     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f10871a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.DOUBLE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f10871a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.ENUM     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f10871a     // Catch:{ NoSuchFieldError -> 0x003e }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.FIXED32     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f10871a     // Catch:{ NoSuchFieldError -> 0x0049 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.FIXED64     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f10871a     // Catch:{ NoSuchFieldError -> 0x0054 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.FLOAT     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f10871a     // Catch:{ NoSuchFieldError -> 0x0060 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.INT32     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f10871a     // Catch:{ NoSuchFieldError -> 0x006c }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.INT64     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f10871a     // Catch:{ NoSuchFieldError -> 0x0078 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.MESSAGE     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f10871a     // Catch:{ NoSuchFieldError -> 0x0084 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.SFIXED32     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r0 = f10871a     // Catch:{ NoSuchFieldError -> 0x0090 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.SFIXED64     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                int[] r0 = f10871a     // Catch:{ NoSuchFieldError -> 0x009c }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.SINT32     // Catch:{ NoSuchFieldError -> 0x009c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                int[] r0 = f10871a     // Catch:{ NoSuchFieldError -> 0x00a8 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.SINT64     // Catch:{ NoSuchFieldError -> 0x00a8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a8 }
                r2 = 14
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00a8 }
            L_0x00a8:
                int[] r0 = f10871a     // Catch:{ NoSuchFieldError -> 0x00b4 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.STRING     // Catch:{ NoSuchFieldError -> 0x00b4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b4 }
                r2 = 15
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00b4 }
            L_0x00b4:
                int[] r0 = f10871a     // Catch:{ NoSuchFieldError -> 0x00c0 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.UINT32     // Catch:{ NoSuchFieldError -> 0x00c0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c0 }
                r2 = 16
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00c0 }
            L_0x00c0:
                int[] r0 = f10871a     // Catch:{ NoSuchFieldError -> 0x00cc }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.UINT64     // Catch:{ NoSuchFieldError -> 0x00cc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00cc }
                r2 = 17
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00cc }
            L_0x00cc:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.x.a.<clinit>():void");
        }
    }

    private x(w wVar) {
        w wVar2 = (w) h1.e(wVar, VoiceSettingInputFragment.f69184y2);
        this.f10867c = wVar2;
        wVar2.f10816d = this;
    }

    public static x S(w wVar) {
        x xVar = wVar.f10816d;
        return xVar != null ? xVar : new x(wVar);
    }

    private Object T(WireFormat.FieldType fieldType, Class<?> cls, o0 o0Var) throws IOException {
        switch (a.f10871a[fieldType.ordinal()]) {
            case 1:
                return Boolean.valueOf(d());
            case 2:
                return n();
            case 3:
                return Double.valueOf(readDouble());
            case 4:
                return Integer.valueOf(j());
            case 5:
                return Integer.valueOf(t());
            case 6:
                return Long.valueOf(a());
            case 7:
                return Float.valueOf(readFloat());
            case 8:
                return Integer.valueOf(o());
            case 9:
                return Long.valueOf(H());
            case 10:
                return M(cls, o0Var);
            case 11:
                return Integer.valueOf(E());
            case 12:
                return Long.valueOf(e());
            case 13:
                return Integer.valueOf(k());
            case 14:
                return Long.valueOf(x());
            case 15:
                return I();
            case 16:
                return Integer.valueOf(g());
            case 17:
                return Long.valueOf(r());
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    private <T> T U(w2<T> w2Var, o0 o0Var) throws IOException {
        int i10 = this.f10869e;
        this.f10869e = WireFormat.c(WireFormat.a(this.f10868d), 4);
        try {
            T e10 = w2Var.e();
            w2Var.f(e10, this, o0Var);
            w2Var.b(e10);
            if (this.f10868d == this.f10869e) {
                return e10;
            }
            throw InvalidProtocolBufferException.parseFailure();
        } finally {
            this.f10869e = i10;
        }
    }

    private <T> T V(w2<T> w2Var, o0 o0Var) throws IOException {
        int Z = this.f10867c.Z();
        w wVar = this.f10867c;
        if (wVar.f10813a < wVar.f10814b) {
            int t10 = wVar.t(Z);
            T e10 = w2Var.e();
            this.f10867c.f10813a++;
            w2Var.f(e10, this, o0Var);
            w2Var.b(e10);
            this.f10867c.a(0);
            w wVar2 = this.f10867c;
            wVar2.f10813a--;
            wVar2.s(t10);
            return e10;
        }
        throw InvalidProtocolBufferException.recursionLimitExceeded();
    }

    private void X(int i10) throws IOException {
        if (this.f10867c.h() != i10) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
    }

    private void Y(int i10) throws IOException {
        if (WireFormat.b(this.f10868d) != i10) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
    }

    private void Z(int i10) throws IOException {
        if ((i10 & 3) != 0) {
            throw InvalidProtocolBufferException.parseFailure();
        }
    }

    private void a0(int i10) throws IOException {
        if ((i10 & 7) != 0) {
            throw InvalidProtocolBufferException.parseFailure();
        }
    }

    public void A(List<String> list) throws IOException {
        W(list, false);
    }

    public void B(List<Float> list) throws IOException {
        int Y;
        int Y2;
        if (list instanceof y0) {
            y0 y0Var = (y0) list;
            int b10 = WireFormat.b(this.f10868d);
            if (b10 == 2) {
                int Z = this.f10867c.Z();
                Z(Z);
                int h10 = this.f10867c.h() + Z;
                do {
                    y0Var.q(this.f10867c.C());
                } while (this.f10867c.h() < h10);
            } else if (b10 == 5) {
                do {
                    y0Var.q(this.f10867c.C());
                    if (!this.f10867c.i()) {
                        Y2 = this.f10867c.Y();
                    } else {
                        return;
                    }
                } while (Y2 == this.f10868d);
                this.f10870f = Y2;
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else {
            int b11 = WireFormat.b(this.f10868d);
            if (b11 == 2) {
                int Z2 = this.f10867c.Z();
                Z(Z2);
                int h11 = this.f10867c.h() + Z2;
                do {
                    list.add(Float.valueOf(this.f10867c.C()));
                } while (this.f10867c.h() < h11);
            } else if (b11 == 5) {
                do {
                    list.add(Float.valueOf(this.f10867c.C()));
                    if (!this.f10867c.i()) {
                        Y = this.f10867c.Y();
                    } else {
                        return;
                    }
                } while (Y == this.f10868d);
                this.f10870f = Y;
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
    }

    public boolean C() {
        return this.f10867c.f0();
    }

    public boolean D() throws IOException {
        int i10;
        if (this.f10867c.i() || (i10 = this.f10868d) == this.f10869e) {
            return false;
        }
        return this.f10867c.g0(i10);
    }

    public int E() throws IOException {
        Y(5);
        return this.f10867c.S();
    }

    public void F(List<ByteString> list) throws IOException {
        int Y;
        if (WireFormat.b(this.f10868d) == 2) {
            do {
                list.add(n());
                if (!this.f10867c.i()) {
                    Y = this.f10867c.Y();
                } else {
                    return;
                }
            } while (Y == this.f10868d);
            this.f10870f = Y;
            return;
        }
        throw InvalidProtocolBufferException.invalidWireType();
    }

    public void G(List<Double> list) throws IOException {
        int Y;
        int Y2;
        if (list instanceof z) {
            z zVar = (z) list;
            int b10 = WireFormat.b(this.f10868d);
            if (b10 == 1) {
                do {
                    zVar.P(this.f10867c.y());
                    if (!this.f10867c.i()) {
                        Y2 = this.f10867c.Y();
                    } else {
                        return;
                    }
                } while (Y2 == this.f10868d);
                this.f10870f = Y2;
            } else if (b10 == 2) {
                int Z = this.f10867c.Z();
                a0(Z);
                int h10 = this.f10867c.h() + Z;
                do {
                    zVar.P(this.f10867c.y());
                } while (this.f10867c.h() < h10);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else {
            int b11 = WireFormat.b(this.f10868d);
            if (b11 == 1) {
                do {
                    list.add(Double.valueOf(this.f10867c.y()));
                    if (!this.f10867c.i()) {
                        Y = this.f10867c.Y();
                    } else {
                        return;
                    }
                } while (Y == this.f10868d);
                this.f10870f = Y;
            } else if (b11 == 2) {
                int Z2 = this.f10867c.Z();
                a0(Z2);
                int h11 = this.f10867c.h() + Z2;
                do {
                    list.add(Double.valueOf(this.f10867c.y()));
                } while (this.f10867c.h() < h11);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
    }

    public long H() throws IOException {
        Y(0);
        return this.f10867c.G();
    }

    public String I() throws IOException {
        Y(2);
        return this.f10867c.X();
    }

    public <T> T J(w2<T> w2Var, o0 o0Var) throws IOException {
        Y(2);
        return V(w2Var, o0Var);
    }

    public <T> void K(List<T> list, w2<T> w2Var, o0 o0Var) throws IOException {
        int Y;
        if (WireFormat.b(this.f10868d) == 2) {
            int i10 = this.f10868d;
            do {
                list.add(V(w2Var, o0Var));
                if (!this.f10867c.i() && this.f10870f == 0) {
                    Y = this.f10867c.Y();
                } else {
                    return;
                }
            } while (Y == i10);
            this.f10870f = Y;
            return;
        }
        throw InvalidProtocolBufferException.invalidWireType();
    }

    public <T> T L(w2<T> w2Var, o0 o0Var) throws IOException {
        Y(3);
        return U(w2Var, o0Var);
    }

    public <T> T M(Class<T> cls, o0 o0Var) throws IOException {
        Y(2);
        return V(q2.a().i(cls), o0Var);
    }

    public <T> void N(List<T> list, Class<T> cls, o0 o0Var) throws IOException {
        R(list, q2.a().i(cls), o0Var);
    }

    public <T> T O(Class<T> cls, o0 o0Var) throws IOException {
        Y(3);
        return U(q2.a().i(cls), o0Var);
    }

    public <T> void P(List<T> list, Class<T> cls, o0 o0Var) throws IOException {
        K(list, q2.a().i(cls), o0Var);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0053, code lost:
        if (D() != false) goto L_0x0055;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x005b, code lost:
        throw new androidx.datastore.preferences.protobuf.InvalidProtocolBufferException("Unable to parse map entry.");
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x004f */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public <K, V> void Q(java.util.Map<K, V> r8, androidx.datastore.preferences.protobuf.s1.b<K, V> r9, androidx.datastore.preferences.protobuf.o0 r10) throws java.io.IOException {
        /*
            r7 = this;
            r0 = 2
            r7.Y(r0)
            androidx.datastore.preferences.protobuf.w r1 = r7.f10867c
            int r1 = r1.Z()
            androidx.datastore.preferences.protobuf.w r2 = r7.f10867c
            int r1 = r2.t(r1)
            K r2 = r9.f10789b
            V r3 = r9.f10791d
        L_0x0014:
            int r4 = r7.z()     // Catch:{ all -> 0x0065 }
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r4 == r5) goto L_0x005c
            androidx.datastore.preferences.protobuf.w r5 = r7.f10867c     // Catch:{ all -> 0x0065 }
            boolean r5 = r5.i()     // Catch:{ all -> 0x0065 }
            if (r5 == 0) goto L_0x0026
            goto L_0x005c
        L_0x0026:
            r5 = 1
            java.lang.String r6 = "Unable to parse map entry."
            if (r4 == r5) goto L_0x0047
            if (r4 == r0) goto L_0x003a
            boolean r4 = r7.D()     // Catch:{ InvalidWireTypeException -> 0x004f }
            if (r4 == 0) goto L_0x0034
            goto L_0x0014
        L_0x0034:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r4 = new androidx.datastore.preferences.protobuf.InvalidProtocolBufferException     // Catch:{ InvalidWireTypeException -> 0x004f }
            r4.<init>((java.lang.String) r6)     // Catch:{ InvalidWireTypeException -> 0x004f }
            throw r4     // Catch:{ InvalidWireTypeException -> 0x004f }
        L_0x003a:
            androidx.datastore.preferences.protobuf.WireFormat$FieldType r4 = r9.f10790c     // Catch:{ InvalidWireTypeException -> 0x004f }
            V r5 = r9.f10791d     // Catch:{ InvalidWireTypeException -> 0x004f }
            java.lang.Class r5 = r5.getClass()     // Catch:{ InvalidWireTypeException -> 0x004f }
            java.lang.Object r3 = r7.T(r4, r5, r10)     // Catch:{ InvalidWireTypeException -> 0x004f }
            goto L_0x0014
        L_0x0047:
            androidx.datastore.preferences.protobuf.WireFormat$FieldType r4 = r9.f10788a     // Catch:{ InvalidWireTypeException -> 0x004f }
            r5 = 0
            java.lang.Object r2 = r7.T(r4, r5, r5)     // Catch:{ InvalidWireTypeException -> 0x004f }
            goto L_0x0014
        L_0x004f:
            boolean r4 = r7.D()     // Catch:{ all -> 0x0065 }
            if (r4 == 0) goto L_0x0056
            goto L_0x0014
        L_0x0056:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r8 = new androidx.datastore.preferences.protobuf.InvalidProtocolBufferException     // Catch:{ all -> 0x0065 }
            r8.<init>((java.lang.String) r6)     // Catch:{ all -> 0x0065 }
            throw r8     // Catch:{ all -> 0x0065 }
        L_0x005c:
            r8.put(r2, r3)     // Catch:{ all -> 0x0065 }
            androidx.datastore.preferences.protobuf.w r8 = r7.f10867c
            r8.s(r1)
            return
        L_0x0065:
            r8 = move-exception
            androidx.datastore.preferences.protobuf.w r9 = r7.f10867c
            r9.s(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.x.Q(java.util.Map, androidx.datastore.preferences.protobuf.s1$b, androidx.datastore.preferences.protobuf.o0):void");
    }

    public <T> void R(List<T> list, w2<T> w2Var, o0 o0Var) throws IOException {
        int Y;
        if (WireFormat.b(this.f10868d) == 3) {
            int i10 = this.f10868d;
            do {
                list.add(U(w2Var, o0Var));
                if (!this.f10867c.i() && this.f10870f == 0) {
                    Y = this.f10867c.Y();
                } else {
                    return;
                }
            } while (Y == i10);
            this.f10870f = Y;
            return;
        }
        throw InvalidProtocolBufferException.invalidWireType();
    }

    public void W(List<String> list, boolean z10) throws IOException {
        int Y;
        int Y2;
        if (WireFormat.b(this.f10868d) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        } else if (!(list instanceof m1) || z10) {
            do {
                list.add(z10 ? I() : y());
                if (!this.f10867c.i()) {
                    Y = this.f10867c.Y();
                } else {
                    return;
                }
            } while (Y == this.f10868d);
            this.f10870f = Y;
        } else {
            m1 m1Var = (m1) list;
            do {
                m1Var.z2(n());
                if (!this.f10867c.i()) {
                    Y2 = this.f10867c.Y();
                } else {
                    return;
                }
            } while (Y2 == this.f10868d);
            this.f10870f = Y2;
        }
    }

    public long a() throws IOException {
        Y(1);
        return this.f10867c.B();
    }

    public void b(List<Integer> list) throws IOException {
        int Y;
        int Y2;
        if (list instanceof g1) {
            g1 g1Var = (g1) list;
            int b10 = WireFormat.b(this.f10868d);
            if (b10 == 2) {
                int Z = this.f10867c.Z();
                Z(Z);
                int h10 = this.f10867c.h() + Z;
                do {
                    g1Var.I(this.f10867c.S());
                } while (this.f10867c.h() < h10);
            } else if (b10 == 5) {
                do {
                    g1Var.I(this.f10867c.S());
                    if (!this.f10867c.i()) {
                        Y2 = this.f10867c.Y();
                    } else {
                        return;
                    }
                } while (Y2 == this.f10868d);
                this.f10870f = Y2;
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else {
            int b11 = WireFormat.b(this.f10868d);
            if (b11 == 2) {
                int Z2 = this.f10867c.Z();
                Z(Z2);
                int h11 = this.f10867c.h() + Z2;
                do {
                    list.add(Integer.valueOf(this.f10867c.S()));
                } while (this.f10867c.h() < h11);
            } else if (b11 == 5) {
                do {
                    list.add(Integer.valueOf(this.f10867c.S()));
                    if (!this.f10867c.i()) {
                        Y = this.f10867c.Y();
                    } else {
                        return;
                    }
                } while (Y == this.f10868d);
                this.f10870f = Y;
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
    }

    public void c(List<Long> list) throws IOException {
        int i10;
        int Y;
        int Y2;
        if (list instanceof q1) {
            q1 q1Var = (q1) list;
            int b10 = WireFormat.b(this.f10868d);
            if (b10 == 0) {
                do {
                    q1Var.M(this.f10867c.V());
                    if (!this.f10867c.i()) {
                        Y2 = this.f10867c.Y();
                    } else {
                        return;
                    }
                } while (Y2 == this.f10868d);
                this.f10870f = Y2;
                return;
            } else if (b10 == 2) {
                i10 = this.f10867c.h() + this.f10867c.Z();
                do {
                    q1Var.M(this.f10867c.V());
                } while (this.f10867c.h() < i10);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else {
            int b11 = WireFormat.b(this.f10868d);
            if (b11 == 0) {
                do {
                    list.add(Long.valueOf(this.f10867c.V()));
                    if (!this.f10867c.i()) {
                        Y = this.f10867c.Y();
                    } else {
                        return;
                    }
                } while (Y == this.f10868d);
                this.f10870f = Y;
                return;
            } else if (b11 == 2) {
                i10 = this.f10867c.h() + this.f10867c.Z();
                do {
                    list.add(Long.valueOf(this.f10867c.V()));
                } while (this.f10867c.h() < i10);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
        X(i10);
    }

    public boolean d() throws IOException {
        Y(0);
        return this.f10867c.u();
    }

    public long e() throws IOException {
        Y(1);
        return this.f10867c.T();
    }

    public void f(List<Long> list) throws IOException {
        int i10;
        int Y;
        int Y2;
        if (list instanceof q1) {
            q1 q1Var = (q1) list;
            int b10 = WireFormat.b(this.f10868d);
            if (b10 == 0) {
                do {
                    q1Var.M(this.f10867c.a0());
                    if (!this.f10867c.i()) {
                        Y2 = this.f10867c.Y();
                    } else {
                        return;
                    }
                } while (Y2 == this.f10868d);
                this.f10870f = Y2;
                return;
            } else if (b10 == 2) {
                i10 = this.f10867c.h() + this.f10867c.Z();
                do {
                    q1Var.M(this.f10867c.a0());
                } while (this.f10867c.h() < i10);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else {
            int b11 = WireFormat.b(this.f10868d);
            if (b11 == 0) {
                do {
                    list.add(Long.valueOf(this.f10867c.a0()));
                    if (!this.f10867c.i()) {
                        Y = this.f10867c.Y();
                    } else {
                        return;
                    }
                } while (Y == this.f10868d);
                this.f10870f = Y;
                return;
            } else if (b11 == 2) {
                i10 = this.f10867c.h() + this.f10867c.Z();
                do {
                    list.add(Long.valueOf(this.f10867c.a0()));
                } while (this.f10867c.h() < i10);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
        X(i10);
    }

    public int g() throws IOException {
        Y(0);
        return this.f10867c.Z();
    }

    public int getTag() {
        return this.f10868d;
    }

    public void h(List<Long> list) throws IOException {
        int i10;
        int Y;
        int Y2;
        if (list instanceof q1) {
            q1 q1Var = (q1) list;
            int b10 = WireFormat.b(this.f10868d);
            if (b10 == 0) {
                do {
                    q1Var.M(this.f10867c.G());
                    if (!this.f10867c.i()) {
                        Y2 = this.f10867c.Y();
                    } else {
                        return;
                    }
                } while (Y2 == this.f10868d);
                this.f10870f = Y2;
                return;
            } else if (b10 == 2) {
                i10 = this.f10867c.h() + this.f10867c.Z();
                do {
                    q1Var.M(this.f10867c.G());
                } while (this.f10867c.h() < i10);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else {
            int b11 = WireFormat.b(this.f10868d);
            if (b11 == 0) {
                do {
                    list.add(Long.valueOf(this.f10867c.G()));
                    if (!this.f10867c.i()) {
                        Y = this.f10867c.Y();
                    } else {
                        return;
                    }
                } while (Y == this.f10868d);
                this.f10870f = Y;
                return;
            } else if (b11 == 2) {
                i10 = this.f10867c.h() + this.f10867c.Z();
                do {
                    list.add(Long.valueOf(this.f10867c.G()));
                } while (this.f10867c.h() < i10);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
        X(i10);
    }

    public void i(List<Integer> list) throws IOException {
        int i10;
        int Y;
        int Y2;
        if (list instanceof g1) {
            g1 g1Var = (g1) list;
            int b10 = WireFormat.b(this.f10868d);
            if (b10 == 0) {
                do {
                    g1Var.I(this.f10867c.z());
                    if (!this.f10867c.i()) {
                        Y2 = this.f10867c.Y();
                    } else {
                        return;
                    }
                } while (Y2 == this.f10868d);
                this.f10870f = Y2;
                return;
            } else if (b10 == 2) {
                i10 = this.f10867c.h() + this.f10867c.Z();
                do {
                    g1Var.I(this.f10867c.z());
                } while (this.f10867c.h() < i10);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else {
            int b11 = WireFormat.b(this.f10868d);
            if (b11 == 0) {
                do {
                    list.add(Integer.valueOf(this.f10867c.z()));
                    if (!this.f10867c.i()) {
                        Y = this.f10867c.Y();
                    } else {
                        return;
                    }
                } while (Y == this.f10868d);
                this.f10870f = Y;
                return;
            } else if (b11 == 2) {
                i10 = this.f10867c.h() + this.f10867c.Z();
                do {
                    list.add(Integer.valueOf(this.f10867c.z()));
                } while (this.f10867c.h() < i10);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
        X(i10);
    }

    public int j() throws IOException {
        Y(0);
        return this.f10867c.z();
    }

    public int k() throws IOException {
        Y(0);
        return this.f10867c.U();
    }

    public void l(List<Boolean> list) throws IOException {
        int i10;
        int Y;
        int Y2;
        if (list instanceof q) {
            q qVar = (q) list;
            int b10 = WireFormat.b(this.f10868d);
            if (b10 == 0) {
                do {
                    qVar.z(this.f10867c.u());
                    if (!this.f10867c.i()) {
                        Y2 = this.f10867c.Y();
                    } else {
                        return;
                    }
                } while (Y2 == this.f10868d);
                this.f10870f = Y2;
                return;
            } else if (b10 == 2) {
                i10 = this.f10867c.h() + this.f10867c.Z();
                do {
                    qVar.z(this.f10867c.u());
                } while (this.f10867c.h() < i10);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else {
            int b11 = WireFormat.b(this.f10868d);
            if (b11 == 0) {
                do {
                    list.add(Boolean.valueOf(this.f10867c.u()));
                    if (!this.f10867c.i()) {
                        Y = this.f10867c.Y();
                    } else {
                        return;
                    }
                } while (Y == this.f10868d);
                this.f10870f = Y;
                return;
            } else if (b11 == 2) {
                i10 = this.f10867c.h() + this.f10867c.Z();
                do {
                    list.add(Boolean.valueOf(this.f10867c.u()));
                } while (this.f10867c.h() < i10);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
        X(i10);
    }

    public void m(List<String> list) throws IOException {
        W(list, true);
    }

    public ByteString n() throws IOException {
        Y(2);
        return this.f10867c.x();
    }

    public int o() throws IOException {
        Y(0);
        return this.f10867c.F();
    }

    public void p(List<Long> list) throws IOException {
        int Y;
        int Y2;
        if (list instanceof q1) {
            q1 q1Var = (q1) list;
            int b10 = WireFormat.b(this.f10868d);
            if (b10 == 1) {
                do {
                    q1Var.M(this.f10867c.B());
                    if (!this.f10867c.i()) {
                        Y2 = this.f10867c.Y();
                    } else {
                        return;
                    }
                } while (Y2 == this.f10868d);
                this.f10870f = Y2;
            } else if (b10 == 2) {
                int Z = this.f10867c.Z();
                a0(Z);
                int h10 = this.f10867c.h() + Z;
                do {
                    q1Var.M(this.f10867c.B());
                } while (this.f10867c.h() < h10);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else {
            int b11 = WireFormat.b(this.f10868d);
            if (b11 == 1) {
                do {
                    list.add(Long.valueOf(this.f10867c.B()));
                    if (!this.f10867c.i()) {
                        Y = this.f10867c.Y();
                    } else {
                        return;
                    }
                } while (Y == this.f10868d);
                this.f10870f = Y;
            } else if (b11 == 2) {
                int Z2 = this.f10867c.Z();
                a0(Z2);
                int h11 = this.f10867c.h() + Z2;
                do {
                    list.add(Long.valueOf(this.f10867c.B()));
                } while (this.f10867c.h() < h11);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
    }

    public void q(List<Integer> list) throws IOException {
        int i10;
        int Y;
        int Y2;
        if (list instanceof g1) {
            g1 g1Var = (g1) list;
            int b10 = WireFormat.b(this.f10868d);
            if (b10 == 0) {
                do {
                    g1Var.I(this.f10867c.U());
                    if (!this.f10867c.i()) {
                        Y2 = this.f10867c.Y();
                    } else {
                        return;
                    }
                } while (Y2 == this.f10868d);
                this.f10870f = Y2;
                return;
            } else if (b10 == 2) {
                i10 = this.f10867c.h() + this.f10867c.Z();
                do {
                    g1Var.I(this.f10867c.U());
                } while (this.f10867c.h() < i10);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else {
            int b11 = WireFormat.b(this.f10868d);
            if (b11 == 0) {
                do {
                    list.add(Integer.valueOf(this.f10867c.U()));
                    if (!this.f10867c.i()) {
                        Y = this.f10867c.Y();
                    } else {
                        return;
                    }
                } while (Y == this.f10868d);
                this.f10870f = Y;
                return;
            } else if (b11 == 2) {
                i10 = this.f10867c.h() + this.f10867c.Z();
                do {
                    list.add(Integer.valueOf(this.f10867c.U()));
                } while (this.f10867c.h() < i10);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
        X(i10);
    }

    public long r() throws IOException {
        Y(0);
        return this.f10867c.a0();
    }

    public double readDouble() throws IOException {
        Y(1);
        return this.f10867c.y();
    }

    public float readFloat() throws IOException {
        Y(5);
        return this.f10867c.C();
    }

    public void s(List<Integer> list) throws IOException {
        int i10;
        int Y;
        int Y2;
        if (list instanceof g1) {
            g1 g1Var = (g1) list;
            int b10 = WireFormat.b(this.f10868d);
            if (b10 == 0) {
                do {
                    g1Var.I(this.f10867c.Z());
                    if (!this.f10867c.i()) {
                        Y2 = this.f10867c.Y();
                    } else {
                        return;
                    }
                } while (Y2 == this.f10868d);
                this.f10870f = Y2;
                return;
            } else if (b10 == 2) {
                i10 = this.f10867c.h() + this.f10867c.Z();
                do {
                    g1Var.I(this.f10867c.Z());
                } while (this.f10867c.h() < i10);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else {
            int b11 = WireFormat.b(this.f10868d);
            if (b11 == 0) {
                do {
                    list.add(Integer.valueOf(this.f10867c.Z()));
                    if (!this.f10867c.i()) {
                        Y = this.f10867c.Y();
                    } else {
                        return;
                    }
                } while (Y == this.f10868d);
                this.f10870f = Y;
                return;
            } else if (b11 == 2) {
                i10 = this.f10867c.h() + this.f10867c.Z();
                do {
                    list.add(Integer.valueOf(this.f10867c.Z()));
                } while (this.f10867c.h() < i10);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
        X(i10);
    }

    public int t() throws IOException {
        Y(5);
        return this.f10867c.A();
    }

    public void u(List<Long> list) throws IOException {
        int Y;
        int Y2;
        if (list instanceof q1) {
            q1 q1Var = (q1) list;
            int b10 = WireFormat.b(this.f10868d);
            if (b10 == 1) {
                do {
                    q1Var.M(this.f10867c.T());
                    if (!this.f10867c.i()) {
                        Y2 = this.f10867c.Y();
                    } else {
                        return;
                    }
                } while (Y2 == this.f10868d);
                this.f10870f = Y2;
            } else if (b10 == 2) {
                int Z = this.f10867c.Z();
                a0(Z);
                int h10 = this.f10867c.h() + Z;
                do {
                    q1Var.M(this.f10867c.T());
                } while (this.f10867c.h() < h10);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else {
            int b11 = WireFormat.b(this.f10868d);
            if (b11 == 1) {
                do {
                    list.add(Long.valueOf(this.f10867c.T()));
                    if (!this.f10867c.i()) {
                        Y = this.f10867c.Y();
                    } else {
                        return;
                    }
                } while (Y == this.f10868d);
                this.f10870f = Y;
            } else if (b11 == 2) {
                int Z2 = this.f10867c.Z();
                a0(Z2);
                int h11 = this.f10867c.h() + Z2;
                do {
                    list.add(Long.valueOf(this.f10867c.T()));
                } while (this.f10867c.h() < h11);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
    }

    public void v(List<Integer> list) throws IOException {
        int i10;
        int Y;
        int Y2;
        if (list instanceof g1) {
            g1 g1Var = (g1) list;
            int b10 = WireFormat.b(this.f10868d);
            if (b10 == 0) {
                do {
                    g1Var.I(this.f10867c.F());
                    if (!this.f10867c.i()) {
                        Y2 = this.f10867c.Y();
                    } else {
                        return;
                    }
                } while (Y2 == this.f10868d);
                this.f10870f = Y2;
                return;
            } else if (b10 == 2) {
                i10 = this.f10867c.h() + this.f10867c.Z();
                do {
                    g1Var.I(this.f10867c.F());
                } while (this.f10867c.h() < i10);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else {
            int b11 = WireFormat.b(this.f10868d);
            if (b11 == 0) {
                do {
                    list.add(Integer.valueOf(this.f10867c.F()));
                    if (!this.f10867c.i()) {
                        Y = this.f10867c.Y();
                    } else {
                        return;
                    }
                } while (Y == this.f10868d);
                this.f10870f = Y;
                return;
            } else if (b11 == 2) {
                i10 = this.f10867c.h() + this.f10867c.Z();
                do {
                    list.add(Integer.valueOf(this.f10867c.F()));
                } while (this.f10867c.h() < i10);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
        X(i10);
    }

    public void w(List<Integer> list) throws IOException {
        int Y;
        int Y2;
        if (list instanceof g1) {
            g1 g1Var = (g1) list;
            int b10 = WireFormat.b(this.f10868d);
            if (b10 == 2) {
                int Z = this.f10867c.Z();
                Z(Z);
                int h10 = this.f10867c.h() + Z;
                do {
                    g1Var.I(this.f10867c.A());
                } while (this.f10867c.h() < h10);
            } else if (b10 == 5) {
                do {
                    g1Var.I(this.f10867c.A());
                    if (!this.f10867c.i()) {
                        Y2 = this.f10867c.Y();
                    } else {
                        return;
                    }
                } while (Y2 == this.f10868d);
                this.f10870f = Y2;
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else {
            int b11 = WireFormat.b(this.f10868d);
            if (b11 == 2) {
                int Z2 = this.f10867c.Z();
                Z(Z2);
                int h11 = this.f10867c.h() + Z2;
                do {
                    list.add(Integer.valueOf(this.f10867c.A()));
                } while (this.f10867c.h() < h11);
            } else if (b11 == 5) {
                do {
                    list.add(Integer.valueOf(this.f10867c.A()));
                    if (!this.f10867c.i()) {
                        Y = this.f10867c.Y();
                    } else {
                        return;
                    }
                } while (Y == this.f10868d);
                this.f10870f = Y;
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
    }

    public long x() throws IOException {
        Y(0);
        return this.f10867c.V();
    }

    public String y() throws IOException {
        Y(2);
        return this.f10867c.W();
    }

    public int z() throws IOException {
        int i10 = this.f10870f;
        if (i10 != 0) {
            this.f10868d = i10;
            this.f10870f = 0;
        } else {
            this.f10868d = this.f10867c.Y();
        }
        int i11 = this.f10868d;
        if (i11 == 0 || i11 == this.f10869e) {
            return Integer.MAX_VALUE;
        }
        return WireFormat.a(i11);
    }
}
