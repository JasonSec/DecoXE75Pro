package com.google.android.icing.protobuf;

import com.google.android.icing.protobuf.WireFormat;
import com.tplink.tpm5.component.more.voip.voicemail.view.VoiceSettingInputFragment;
import java.io.IOException;
import java.util.List;

final class x implements v2 {

    /* renamed from: g  reason: collision with root package name */
    private static final int f15991g = 3;

    /* renamed from: h  reason: collision with root package name */
    private static final int f15992h = 7;

    /* renamed from: i  reason: collision with root package name */
    private static final int f15993i = 0;

    /* renamed from: c  reason: collision with root package name */
    private final w f15994c;

    /* renamed from: d  reason: collision with root package name */
    private int f15995d;

    /* renamed from: e  reason: collision with root package name */
    private int f15996e;

    /* renamed from: f  reason: collision with root package name */
    private int f15997f = 0;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15998a;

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
                com.google.android.icing.protobuf.WireFormat$FieldType[] r0 = com.google.android.icing.protobuf.WireFormat.FieldType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f15998a = r0
                com.google.android.icing.protobuf.WireFormat$FieldType r1 = com.google.android.icing.protobuf.WireFormat.FieldType.BOOL     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15998a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.protobuf.WireFormat$FieldType r1 = com.google.android.icing.protobuf.WireFormat.FieldType.BYTES     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15998a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.protobuf.WireFormat$FieldType r1 = com.google.android.icing.protobuf.WireFormat.FieldType.DOUBLE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f15998a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.protobuf.WireFormat$FieldType r1 = com.google.android.icing.protobuf.WireFormat.FieldType.ENUM     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f15998a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.protobuf.WireFormat$FieldType r1 = com.google.android.icing.protobuf.WireFormat.FieldType.FIXED32     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f15998a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.protobuf.WireFormat$FieldType r1 = com.google.android.icing.protobuf.WireFormat.FieldType.FIXED64     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f15998a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.android.icing.protobuf.WireFormat$FieldType r1 = com.google.android.icing.protobuf.WireFormat.FieldType.FLOAT     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f15998a     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.google.android.icing.protobuf.WireFormat$FieldType r1 = com.google.android.icing.protobuf.WireFormat.FieldType.INT32     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f15998a     // Catch:{ NoSuchFieldError -> 0x006c }
                com.google.android.icing.protobuf.WireFormat$FieldType r1 = com.google.android.icing.protobuf.WireFormat.FieldType.INT64     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f15998a     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.google.android.icing.protobuf.WireFormat$FieldType r1 = com.google.android.icing.protobuf.WireFormat.FieldType.MESSAGE     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f15998a     // Catch:{ NoSuchFieldError -> 0x0084 }
                com.google.android.icing.protobuf.WireFormat$FieldType r1 = com.google.android.icing.protobuf.WireFormat.FieldType.SFIXED32     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r0 = f15998a     // Catch:{ NoSuchFieldError -> 0x0090 }
                com.google.android.icing.protobuf.WireFormat$FieldType r1 = com.google.android.icing.protobuf.WireFormat.FieldType.SFIXED64     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                int[] r0 = f15998a     // Catch:{ NoSuchFieldError -> 0x009c }
                com.google.android.icing.protobuf.WireFormat$FieldType r1 = com.google.android.icing.protobuf.WireFormat.FieldType.SINT32     // Catch:{ NoSuchFieldError -> 0x009c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                int[] r0 = f15998a     // Catch:{ NoSuchFieldError -> 0x00a8 }
                com.google.android.icing.protobuf.WireFormat$FieldType r1 = com.google.android.icing.protobuf.WireFormat.FieldType.SINT64     // Catch:{ NoSuchFieldError -> 0x00a8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a8 }
                r2 = 14
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00a8 }
            L_0x00a8:
                int[] r0 = f15998a     // Catch:{ NoSuchFieldError -> 0x00b4 }
                com.google.android.icing.protobuf.WireFormat$FieldType r1 = com.google.android.icing.protobuf.WireFormat.FieldType.STRING     // Catch:{ NoSuchFieldError -> 0x00b4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b4 }
                r2 = 15
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00b4 }
            L_0x00b4:
                int[] r0 = f15998a     // Catch:{ NoSuchFieldError -> 0x00c0 }
                com.google.android.icing.protobuf.WireFormat$FieldType r1 = com.google.android.icing.protobuf.WireFormat.FieldType.UINT32     // Catch:{ NoSuchFieldError -> 0x00c0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c0 }
                r2 = 16
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00c0 }
            L_0x00c0:
                int[] r0 = f15998a     // Catch:{ NoSuchFieldError -> 0x00cc }
                com.google.android.icing.protobuf.WireFormat$FieldType r1 = com.google.android.icing.protobuf.WireFormat.FieldType.UINT64     // Catch:{ NoSuchFieldError -> 0x00cc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00cc }
                r2 = 17
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00cc }
            L_0x00cc:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.protobuf.x.a.<clinit>():void");
        }
    }

    private x(w wVar) {
        w wVar2 = (w) h1.e(wVar, VoiceSettingInputFragment.f69184y2);
        this.f15994c = wVar2;
        wVar2.f15943d = this;
    }

    public static x S(w wVar) {
        x xVar = wVar.f15943d;
        return xVar != null ? xVar : new x(wVar);
    }

    private Object T(WireFormat.FieldType fieldType, Class<?> cls, o0 o0Var) throws IOException {
        switch (a.f15998a[fieldType.ordinal()]) {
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
        int i10 = this.f15996e;
        this.f15996e = WireFormat.c(WireFormat.a(this.f15995d), 4);
        try {
            T e10 = w2Var.e();
            w2Var.f(e10, this, o0Var);
            w2Var.b(e10);
            if (this.f15995d == this.f15996e) {
                return e10;
            }
            throw InvalidProtocolBufferException.parseFailure();
        } finally {
            this.f15996e = i10;
        }
    }

    private <T> T V(w2<T> w2Var, o0 o0Var) throws IOException {
        int Z = this.f15994c.Z();
        w wVar = this.f15994c;
        if (wVar.f15940a < wVar.f15941b) {
            int t10 = wVar.t(Z);
            T e10 = w2Var.e();
            this.f15994c.f15940a++;
            w2Var.f(e10, this, o0Var);
            w2Var.b(e10);
            this.f15994c.a(0);
            w wVar2 = this.f15994c;
            wVar2.f15940a--;
            wVar2.s(t10);
            return e10;
        }
        throw InvalidProtocolBufferException.recursionLimitExceeded();
    }

    private void X(int i10) throws IOException {
        if (this.f15994c.h() != i10) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
    }

    private void Y(int i10) throws IOException {
        if (WireFormat.b(this.f15995d) != i10) {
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
            int b10 = WireFormat.b(this.f15995d);
            if (b10 == 2) {
                int Z = this.f15994c.Z();
                Z(Z);
                int h10 = this.f15994c.h() + Z;
                do {
                    y0Var.q(this.f15994c.C());
                } while (this.f15994c.h() < h10);
            } else if (b10 == 5) {
                do {
                    y0Var.q(this.f15994c.C());
                    if (!this.f15994c.i()) {
                        Y2 = this.f15994c.Y();
                    } else {
                        return;
                    }
                } while (Y2 == this.f15995d);
                this.f15997f = Y2;
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else {
            int b11 = WireFormat.b(this.f15995d);
            if (b11 == 2) {
                int Z2 = this.f15994c.Z();
                Z(Z2);
                int h11 = this.f15994c.h() + Z2;
                do {
                    list.add(Float.valueOf(this.f15994c.C()));
                } while (this.f15994c.h() < h11);
            } else if (b11 == 5) {
                do {
                    list.add(Float.valueOf(this.f15994c.C()));
                    if (!this.f15994c.i()) {
                        Y = this.f15994c.Y();
                    } else {
                        return;
                    }
                } while (Y == this.f15995d);
                this.f15997f = Y;
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
    }

    public boolean C() {
        return this.f15994c.f0();
    }

    public boolean D() throws IOException {
        int i10;
        if (this.f15994c.i() || (i10 = this.f15995d) == this.f15996e) {
            return false;
        }
        return this.f15994c.g0(i10);
    }

    public int E() throws IOException {
        Y(5);
        return this.f15994c.S();
    }

    public void F(List<ByteString> list) throws IOException {
        int Y;
        if (WireFormat.b(this.f15995d) == 2) {
            do {
                list.add(n());
                if (!this.f15994c.i()) {
                    Y = this.f15994c.Y();
                } else {
                    return;
                }
            } while (Y == this.f15995d);
            this.f15997f = Y;
            return;
        }
        throw InvalidProtocolBufferException.invalidWireType();
    }

    public void G(List<Double> list) throws IOException {
        int Y;
        int Y2;
        if (list instanceof z) {
            z zVar = (z) list;
            int b10 = WireFormat.b(this.f15995d);
            if (b10 == 1) {
                do {
                    zVar.P(this.f15994c.y());
                    if (!this.f15994c.i()) {
                        Y2 = this.f15994c.Y();
                    } else {
                        return;
                    }
                } while (Y2 == this.f15995d);
                this.f15997f = Y2;
            } else if (b10 == 2) {
                int Z = this.f15994c.Z();
                a0(Z);
                int h10 = this.f15994c.h() + Z;
                do {
                    zVar.P(this.f15994c.y());
                } while (this.f15994c.h() < h10);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else {
            int b11 = WireFormat.b(this.f15995d);
            if (b11 == 1) {
                do {
                    list.add(Double.valueOf(this.f15994c.y()));
                    if (!this.f15994c.i()) {
                        Y = this.f15994c.Y();
                    } else {
                        return;
                    }
                } while (Y == this.f15995d);
                this.f15997f = Y;
            } else if (b11 == 2) {
                int Z2 = this.f15994c.Z();
                a0(Z2);
                int h11 = this.f15994c.h() + Z2;
                do {
                    list.add(Double.valueOf(this.f15994c.y()));
                } while (this.f15994c.h() < h11);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
    }

    public long H() throws IOException {
        Y(0);
        return this.f15994c.G();
    }

    public String I() throws IOException {
        Y(2);
        return this.f15994c.X();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0053, code lost:
        if (D() != false) goto L_0x0055;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x005b, code lost:
        throw new com.google.android.icing.protobuf.InvalidProtocolBufferException("Unable to parse map entry.");
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x004f */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public <K, V> void J(java.util.Map<K, V> r8, com.google.android.icing.protobuf.s1.b<K, V> r9, com.google.android.icing.protobuf.o0 r10) throws java.io.IOException {
        /*
            r7 = this;
            r0 = 2
            r7.Y(r0)
            com.google.android.icing.protobuf.w r1 = r7.f15994c
            int r1 = r1.Z()
            com.google.android.icing.protobuf.w r2 = r7.f15994c
            int r1 = r2.t(r1)
            K r2 = r9.f15916b
            V r3 = r9.f15918d
        L_0x0014:
            int r4 = r7.z()     // Catch:{ all -> 0x0065 }
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r4 == r5) goto L_0x005c
            com.google.android.icing.protobuf.w r5 = r7.f15994c     // Catch:{ all -> 0x0065 }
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
            com.google.android.icing.protobuf.InvalidProtocolBufferException r4 = new com.google.android.icing.protobuf.InvalidProtocolBufferException     // Catch:{ InvalidWireTypeException -> 0x004f }
            r4.<init>((java.lang.String) r6)     // Catch:{ InvalidWireTypeException -> 0x004f }
            throw r4     // Catch:{ InvalidWireTypeException -> 0x004f }
        L_0x003a:
            com.google.android.icing.protobuf.WireFormat$FieldType r4 = r9.f15917c     // Catch:{ InvalidWireTypeException -> 0x004f }
            V r5 = r9.f15918d     // Catch:{ InvalidWireTypeException -> 0x004f }
            java.lang.Class r5 = r5.getClass()     // Catch:{ InvalidWireTypeException -> 0x004f }
            java.lang.Object r3 = r7.T(r4, r5, r10)     // Catch:{ InvalidWireTypeException -> 0x004f }
            goto L_0x0014
        L_0x0047:
            com.google.android.icing.protobuf.WireFormat$FieldType r4 = r9.f15915a     // Catch:{ InvalidWireTypeException -> 0x004f }
            r5 = 0
            java.lang.Object r2 = r7.T(r4, r5, r5)     // Catch:{ InvalidWireTypeException -> 0x004f }
            goto L_0x0014
        L_0x004f:
            boolean r4 = r7.D()     // Catch:{ all -> 0x0065 }
            if (r4 == 0) goto L_0x0056
            goto L_0x0014
        L_0x0056:
            com.google.android.icing.protobuf.InvalidProtocolBufferException r8 = new com.google.android.icing.protobuf.InvalidProtocolBufferException     // Catch:{ all -> 0x0065 }
            r8.<init>((java.lang.String) r6)     // Catch:{ all -> 0x0065 }
            throw r8     // Catch:{ all -> 0x0065 }
        L_0x005c:
            r8.put(r2, r3)     // Catch:{ all -> 0x0065 }
            com.google.android.icing.protobuf.w r8 = r7.f15994c
            r8.s(r1)
            return
        L_0x0065:
            r8 = move-exception
            com.google.android.icing.protobuf.w r9 = r7.f15994c
            r9.s(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.protobuf.x.J(java.util.Map, com.google.android.icing.protobuf.s1$b, com.google.android.icing.protobuf.o0):void");
    }

    public <T> T K(w2<T> w2Var, o0 o0Var) throws IOException {
        Y(2);
        return V(w2Var, o0Var);
    }

    public <T> void L(List<T> list, w2<T> w2Var, o0 o0Var) throws IOException {
        int Y;
        if (WireFormat.b(this.f15995d) == 3) {
            int i10 = this.f15995d;
            do {
                list.add(U(w2Var, o0Var));
                if (!this.f15994c.i() && this.f15997f == 0) {
                    Y = this.f15994c.Y();
                } else {
                    return;
                }
            } while (Y == i10);
            this.f15997f = Y;
            return;
        }
        throw InvalidProtocolBufferException.invalidWireType();
    }

    public <T> T M(Class<T> cls, o0 o0Var) throws IOException {
        Y(2);
        return V(q2.a().i(cls), o0Var);
    }

    public <T> void N(List<T> list, Class<T> cls, o0 o0Var) throws IOException {
        L(list, q2.a().i(cls), o0Var);
    }

    public <T> T O(w2<T> w2Var, o0 o0Var) throws IOException {
        Y(3);
        return U(w2Var, o0Var);
    }

    public <T> void P(List<T> list, w2<T> w2Var, o0 o0Var) throws IOException {
        int Y;
        if (WireFormat.b(this.f15995d) == 2) {
            int i10 = this.f15995d;
            do {
                list.add(V(w2Var, o0Var));
                if (!this.f15994c.i() && this.f15997f == 0) {
                    Y = this.f15994c.Y();
                } else {
                    return;
                }
            } while (Y == i10);
            this.f15997f = Y;
            return;
        }
        throw InvalidProtocolBufferException.invalidWireType();
    }

    public <T> T Q(Class<T> cls, o0 o0Var) throws IOException {
        Y(3);
        return U(q2.a().i(cls), o0Var);
    }

    public <T> void R(List<T> list, Class<T> cls, o0 o0Var) throws IOException {
        P(list, q2.a().i(cls), o0Var);
    }

    public void W(List<String> list, boolean z10) throws IOException {
        int Y;
        int Y2;
        if (WireFormat.b(this.f15995d) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        } else if (!(list instanceof m1) || z10) {
            do {
                list.add(z10 ? I() : y());
                if (!this.f15994c.i()) {
                    Y = this.f15994c.Y();
                } else {
                    return;
                }
            } while (Y == this.f15995d);
            this.f15997f = Y;
        } else {
            m1 m1Var = (m1) list;
            do {
                m1Var.H1(n());
                if (!this.f15994c.i()) {
                    Y2 = this.f15994c.Y();
                } else {
                    return;
                }
            } while (Y2 == this.f15995d);
            this.f15997f = Y2;
        }
    }

    public long a() throws IOException {
        Y(1);
        return this.f15994c.B();
    }

    public void b(List<Integer> list) throws IOException {
        int Y;
        int Y2;
        if (list instanceof g1) {
            g1 g1Var = (g1) list;
            int b10 = WireFormat.b(this.f15995d);
            if (b10 == 2) {
                int Z = this.f15994c.Z();
                Z(Z);
                int h10 = this.f15994c.h() + Z;
                do {
                    g1Var.I(this.f15994c.S());
                } while (this.f15994c.h() < h10);
            } else if (b10 == 5) {
                do {
                    g1Var.I(this.f15994c.S());
                    if (!this.f15994c.i()) {
                        Y2 = this.f15994c.Y();
                    } else {
                        return;
                    }
                } while (Y2 == this.f15995d);
                this.f15997f = Y2;
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else {
            int b11 = WireFormat.b(this.f15995d);
            if (b11 == 2) {
                int Z2 = this.f15994c.Z();
                Z(Z2);
                int h11 = this.f15994c.h() + Z2;
                do {
                    list.add(Integer.valueOf(this.f15994c.S()));
                } while (this.f15994c.h() < h11);
            } else if (b11 == 5) {
                do {
                    list.add(Integer.valueOf(this.f15994c.S()));
                    if (!this.f15994c.i()) {
                        Y = this.f15994c.Y();
                    } else {
                        return;
                    }
                } while (Y == this.f15995d);
                this.f15997f = Y;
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
            int b10 = WireFormat.b(this.f15995d);
            if (b10 == 0) {
                do {
                    q1Var.M(this.f15994c.V());
                    if (!this.f15994c.i()) {
                        Y2 = this.f15994c.Y();
                    } else {
                        return;
                    }
                } while (Y2 == this.f15995d);
                this.f15997f = Y2;
                return;
            } else if (b10 == 2) {
                i10 = this.f15994c.h() + this.f15994c.Z();
                do {
                    q1Var.M(this.f15994c.V());
                } while (this.f15994c.h() < i10);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else {
            int b11 = WireFormat.b(this.f15995d);
            if (b11 == 0) {
                do {
                    list.add(Long.valueOf(this.f15994c.V()));
                    if (!this.f15994c.i()) {
                        Y = this.f15994c.Y();
                    } else {
                        return;
                    }
                } while (Y == this.f15995d);
                this.f15997f = Y;
                return;
            } else if (b11 == 2) {
                i10 = this.f15994c.h() + this.f15994c.Z();
                do {
                    list.add(Long.valueOf(this.f15994c.V()));
                } while (this.f15994c.h() < i10);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
        X(i10);
    }

    public boolean d() throws IOException {
        Y(0);
        return this.f15994c.u();
    }

    public long e() throws IOException {
        Y(1);
        return this.f15994c.T();
    }

    public void f(List<Long> list) throws IOException {
        int i10;
        int Y;
        int Y2;
        if (list instanceof q1) {
            q1 q1Var = (q1) list;
            int b10 = WireFormat.b(this.f15995d);
            if (b10 == 0) {
                do {
                    q1Var.M(this.f15994c.a0());
                    if (!this.f15994c.i()) {
                        Y2 = this.f15994c.Y();
                    } else {
                        return;
                    }
                } while (Y2 == this.f15995d);
                this.f15997f = Y2;
                return;
            } else if (b10 == 2) {
                i10 = this.f15994c.h() + this.f15994c.Z();
                do {
                    q1Var.M(this.f15994c.a0());
                } while (this.f15994c.h() < i10);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else {
            int b11 = WireFormat.b(this.f15995d);
            if (b11 == 0) {
                do {
                    list.add(Long.valueOf(this.f15994c.a0()));
                    if (!this.f15994c.i()) {
                        Y = this.f15994c.Y();
                    } else {
                        return;
                    }
                } while (Y == this.f15995d);
                this.f15997f = Y;
                return;
            } else if (b11 == 2) {
                i10 = this.f15994c.h() + this.f15994c.Z();
                do {
                    list.add(Long.valueOf(this.f15994c.a0()));
                } while (this.f15994c.h() < i10);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
        X(i10);
    }

    public int g() throws IOException {
        Y(0);
        return this.f15994c.Z();
    }

    public int getTag() {
        return this.f15995d;
    }

    public void h(List<Long> list) throws IOException {
        int i10;
        int Y;
        int Y2;
        if (list instanceof q1) {
            q1 q1Var = (q1) list;
            int b10 = WireFormat.b(this.f15995d);
            if (b10 == 0) {
                do {
                    q1Var.M(this.f15994c.G());
                    if (!this.f15994c.i()) {
                        Y2 = this.f15994c.Y();
                    } else {
                        return;
                    }
                } while (Y2 == this.f15995d);
                this.f15997f = Y2;
                return;
            } else if (b10 == 2) {
                i10 = this.f15994c.h() + this.f15994c.Z();
                do {
                    q1Var.M(this.f15994c.G());
                } while (this.f15994c.h() < i10);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else {
            int b11 = WireFormat.b(this.f15995d);
            if (b11 == 0) {
                do {
                    list.add(Long.valueOf(this.f15994c.G()));
                    if (!this.f15994c.i()) {
                        Y = this.f15994c.Y();
                    } else {
                        return;
                    }
                } while (Y == this.f15995d);
                this.f15997f = Y;
                return;
            } else if (b11 == 2) {
                i10 = this.f15994c.h() + this.f15994c.Z();
                do {
                    list.add(Long.valueOf(this.f15994c.G()));
                } while (this.f15994c.h() < i10);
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
            int b10 = WireFormat.b(this.f15995d);
            if (b10 == 0) {
                do {
                    g1Var.I(this.f15994c.z());
                    if (!this.f15994c.i()) {
                        Y2 = this.f15994c.Y();
                    } else {
                        return;
                    }
                } while (Y2 == this.f15995d);
                this.f15997f = Y2;
                return;
            } else if (b10 == 2) {
                i10 = this.f15994c.h() + this.f15994c.Z();
                do {
                    g1Var.I(this.f15994c.z());
                } while (this.f15994c.h() < i10);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else {
            int b11 = WireFormat.b(this.f15995d);
            if (b11 == 0) {
                do {
                    list.add(Integer.valueOf(this.f15994c.z()));
                    if (!this.f15994c.i()) {
                        Y = this.f15994c.Y();
                    } else {
                        return;
                    }
                } while (Y == this.f15995d);
                this.f15997f = Y;
                return;
            } else if (b11 == 2) {
                i10 = this.f15994c.h() + this.f15994c.Z();
                do {
                    list.add(Integer.valueOf(this.f15994c.z()));
                } while (this.f15994c.h() < i10);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
        X(i10);
    }

    public int j() throws IOException {
        Y(0);
        return this.f15994c.z();
    }

    public int k() throws IOException {
        Y(0);
        return this.f15994c.U();
    }

    public void l(List<Boolean> list) throws IOException {
        int i10;
        int Y;
        int Y2;
        if (list instanceof q) {
            q qVar = (q) list;
            int b10 = WireFormat.b(this.f15995d);
            if (b10 == 0) {
                do {
                    qVar.z(this.f15994c.u());
                    if (!this.f15994c.i()) {
                        Y2 = this.f15994c.Y();
                    } else {
                        return;
                    }
                } while (Y2 == this.f15995d);
                this.f15997f = Y2;
                return;
            } else if (b10 == 2) {
                i10 = this.f15994c.h() + this.f15994c.Z();
                do {
                    qVar.z(this.f15994c.u());
                } while (this.f15994c.h() < i10);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else {
            int b11 = WireFormat.b(this.f15995d);
            if (b11 == 0) {
                do {
                    list.add(Boolean.valueOf(this.f15994c.u()));
                    if (!this.f15994c.i()) {
                        Y = this.f15994c.Y();
                    } else {
                        return;
                    }
                } while (Y == this.f15995d);
                this.f15997f = Y;
                return;
            } else if (b11 == 2) {
                i10 = this.f15994c.h() + this.f15994c.Z();
                do {
                    list.add(Boolean.valueOf(this.f15994c.u()));
                } while (this.f15994c.h() < i10);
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
        return this.f15994c.x();
    }

    public int o() throws IOException {
        Y(0);
        return this.f15994c.F();
    }

    public void p(List<Long> list) throws IOException {
        int Y;
        int Y2;
        if (list instanceof q1) {
            q1 q1Var = (q1) list;
            int b10 = WireFormat.b(this.f15995d);
            if (b10 == 1) {
                do {
                    q1Var.M(this.f15994c.B());
                    if (!this.f15994c.i()) {
                        Y2 = this.f15994c.Y();
                    } else {
                        return;
                    }
                } while (Y2 == this.f15995d);
                this.f15997f = Y2;
            } else if (b10 == 2) {
                int Z = this.f15994c.Z();
                a0(Z);
                int h10 = this.f15994c.h() + Z;
                do {
                    q1Var.M(this.f15994c.B());
                } while (this.f15994c.h() < h10);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else {
            int b11 = WireFormat.b(this.f15995d);
            if (b11 == 1) {
                do {
                    list.add(Long.valueOf(this.f15994c.B()));
                    if (!this.f15994c.i()) {
                        Y = this.f15994c.Y();
                    } else {
                        return;
                    }
                } while (Y == this.f15995d);
                this.f15997f = Y;
            } else if (b11 == 2) {
                int Z2 = this.f15994c.Z();
                a0(Z2);
                int h11 = this.f15994c.h() + Z2;
                do {
                    list.add(Long.valueOf(this.f15994c.B()));
                } while (this.f15994c.h() < h11);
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
            int b10 = WireFormat.b(this.f15995d);
            if (b10 == 0) {
                do {
                    g1Var.I(this.f15994c.U());
                    if (!this.f15994c.i()) {
                        Y2 = this.f15994c.Y();
                    } else {
                        return;
                    }
                } while (Y2 == this.f15995d);
                this.f15997f = Y2;
                return;
            } else if (b10 == 2) {
                i10 = this.f15994c.h() + this.f15994c.Z();
                do {
                    g1Var.I(this.f15994c.U());
                } while (this.f15994c.h() < i10);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else {
            int b11 = WireFormat.b(this.f15995d);
            if (b11 == 0) {
                do {
                    list.add(Integer.valueOf(this.f15994c.U()));
                    if (!this.f15994c.i()) {
                        Y = this.f15994c.Y();
                    } else {
                        return;
                    }
                } while (Y == this.f15995d);
                this.f15997f = Y;
                return;
            } else if (b11 == 2) {
                i10 = this.f15994c.h() + this.f15994c.Z();
                do {
                    list.add(Integer.valueOf(this.f15994c.U()));
                } while (this.f15994c.h() < i10);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
        X(i10);
    }

    public long r() throws IOException {
        Y(0);
        return this.f15994c.a0();
    }

    public double readDouble() throws IOException {
        Y(1);
        return this.f15994c.y();
    }

    public float readFloat() throws IOException {
        Y(5);
        return this.f15994c.C();
    }

    public void s(List<Integer> list) throws IOException {
        int i10;
        int Y;
        int Y2;
        if (list instanceof g1) {
            g1 g1Var = (g1) list;
            int b10 = WireFormat.b(this.f15995d);
            if (b10 == 0) {
                do {
                    g1Var.I(this.f15994c.Z());
                    if (!this.f15994c.i()) {
                        Y2 = this.f15994c.Y();
                    } else {
                        return;
                    }
                } while (Y2 == this.f15995d);
                this.f15997f = Y2;
                return;
            } else if (b10 == 2) {
                i10 = this.f15994c.h() + this.f15994c.Z();
                do {
                    g1Var.I(this.f15994c.Z());
                } while (this.f15994c.h() < i10);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else {
            int b11 = WireFormat.b(this.f15995d);
            if (b11 == 0) {
                do {
                    list.add(Integer.valueOf(this.f15994c.Z()));
                    if (!this.f15994c.i()) {
                        Y = this.f15994c.Y();
                    } else {
                        return;
                    }
                } while (Y == this.f15995d);
                this.f15997f = Y;
                return;
            } else if (b11 == 2) {
                i10 = this.f15994c.h() + this.f15994c.Z();
                do {
                    list.add(Integer.valueOf(this.f15994c.Z()));
                } while (this.f15994c.h() < i10);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
        X(i10);
    }

    public int t() throws IOException {
        Y(5);
        return this.f15994c.A();
    }

    public void u(List<Long> list) throws IOException {
        int Y;
        int Y2;
        if (list instanceof q1) {
            q1 q1Var = (q1) list;
            int b10 = WireFormat.b(this.f15995d);
            if (b10 == 1) {
                do {
                    q1Var.M(this.f15994c.T());
                    if (!this.f15994c.i()) {
                        Y2 = this.f15994c.Y();
                    } else {
                        return;
                    }
                } while (Y2 == this.f15995d);
                this.f15997f = Y2;
            } else if (b10 == 2) {
                int Z = this.f15994c.Z();
                a0(Z);
                int h10 = this.f15994c.h() + Z;
                do {
                    q1Var.M(this.f15994c.T());
                } while (this.f15994c.h() < h10);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else {
            int b11 = WireFormat.b(this.f15995d);
            if (b11 == 1) {
                do {
                    list.add(Long.valueOf(this.f15994c.T()));
                    if (!this.f15994c.i()) {
                        Y = this.f15994c.Y();
                    } else {
                        return;
                    }
                } while (Y == this.f15995d);
                this.f15997f = Y;
            } else if (b11 == 2) {
                int Z2 = this.f15994c.Z();
                a0(Z2);
                int h11 = this.f15994c.h() + Z2;
                do {
                    list.add(Long.valueOf(this.f15994c.T()));
                } while (this.f15994c.h() < h11);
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
            int b10 = WireFormat.b(this.f15995d);
            if (b10 == 0) {
                do {
                    g1Var.I(this.f15994c.F());
                    if (!this.f15994c.i()) {
                        Y2 = this.f15994c.Y();
                    } else {
                        return;
                    }
                } while (Y2 == this.f15995d);
                this.f15997f = Y2;
                return;
            } else if (b10 == 2) {
                i10 = this.f15994c.h() + this.f15994c.Z();
                do {
                    g1Var.I(this.f15994c.F());
                } while (this.f15994c.h() < i10);
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else {
            int b11 = WireFormat.b(this.f15995d);
            if (b11 == 0) {
                do {
                    list.add(Integer.valueOf(this.f15994c.F()));
                    if (!this.f15994c.i()) {
                        Y = this.f15994c.Y();
                    } else {
                        return;
                    }
                } while (Y == this.f15995d);
                this.f15997f = Y;
                return;
            } else if (b11 == 2) {
                i10 = this.f15994c.h() + this.f15994c.Z();
                do {
                    list.add(Integer.valueOf(this.f15994c.F()));
                } while (this.f15994c.h() < i10);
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
            int b10 = WireFormat.b(this.f15995d);
            if (b10 == 2) {
                int Z = this.f15994c.Z();
                Z(Z);
                int h10 = this.f15994c.h() + Z;
                do {
                    g1Var.I(this.f15994c.A());
                } while (this.f15994c.h() < h10);
            } else if (b10 == 5) {
                do {
                    g1Var.I(this.f15994c.A());
                    if (!this.f15994c.i()) {
                        Y2 = this.f15994c.Y();
                    } else {
                        return;
                    }
                } while (Y2 == this.f15995d);
                this.f15997f = Y2;
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else {
            int b11 = WireFormat.b(this.f15995d);
            if (b11 == 2) {
                int Z2 = this.f15994c.Z();
                Z(Z2);
                int h11 = this.f15994c.h() + Z2;
                do {
                    list.add(Integer.valueOf(this.f15994c.A()));
                } while (this.f15994c.h() < h11);
            } else if (b11 == 5) {
                do {
                    list.add(Integer.valueOf(this.f15994c.A()));
                    if (!this.f15994c.i()) {
                        Y = this.f15994c.Y();
                    } else {
                        return;
                    }
                } while (Y == this.f15995d);
                this.f15997f = Y;
            } else {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
    }

    public long x() throws IOException {
        Y(0);
        return this.f15994c.V();
    }

    public String y() throws IOException {
        Y(2);
        return this.f15994c.W();
    }

    public int z() throws IOException {
        int i10 = this.f15997f;
        if (i10 != 0) {
            this.f15995d = i10;
            this.f15997f = 0;
        } else {
            this.f15995d = this.f15994c.Y();
        }
        int i11 = this.f15995d;
        if (i11 == 0 || i11 == this.f15996e) {
            return Integer.MAX_VALUE;
        }
        return WireFormat.a(i11);
    }
}
