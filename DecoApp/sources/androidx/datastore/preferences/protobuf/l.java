package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.GeneratedMessageLite;
import androidx.datastore.preferences.protobuf.h1;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.IOException;
import kotlin.jvm.internal.n;

final class l {

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10660a;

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
                f10660a = r0
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.DOUBLE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f10660a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.FLOAT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f10660a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.INT64     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f10660a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.UINT64     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f10660a     // Catch:{ NoSuchFieldError -> 0x003e }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.INT32     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f10660a     // Catch:{ NoSuchFieldError -> 0x0049 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.UINT32     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f10660a     // Catch:{ NoSuchFieldError -> 0x0054 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.FIXED64     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f10660a     // Catch:{ NoSuchFieldError -> 0x0060 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.SFIXED64     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f10660a     // Catch:{ NoSuchFieldError -> 0x006c }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.FIXED32     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f10660a     // Catch:{ NoSuchFieldError -> 0x0078 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.SFIXED32     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f10660a     // Catch:{ NoSuchFieldError -> 0x0084 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.BOOL     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r0 = f10660a     // Catch:{ NoSuchFieldError -> 0x0090 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.SINT32     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                int[] r0 = f10660a     // Catch:{ NoSuchFieldError -> 0x009c }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.SINT64     // Catch:{ NoSuchFieldError -> 0x009c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                int[] r0 = f10660a     // Catch:{ NoSuchFieldError -> 0x00a8 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.ENUM     // Catch:{ NoSuchFieldError -> 0x00a8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a8 }
                r2 = 14
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00a8 }
            L_0x00a8:
                int[] r0 = f10660a     // Catch:{ NoSuchFieldError -> 0x00b4 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.BYTES     // Catch:{ NoSuchFieldError -> 0x00b4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b4 }
                r2 = 15
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00b4 }
            L_0x00b4:
                int[] r0 = f10660a     // Catch:{ NoSuchFieldError -> 0x00c0 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.STRING     // Catch:{ NoSuchFieldError -> 0x00c0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c0 }
                r2 = 16
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00c0 }
            L_0x00c0:
                int[] r0 = f10660a     // Catch:{ NoSuchFieldError -> 0x00cc }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.GROUP     // Catch:{ NoSuchFieldError -> 0x00cc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00cc }
                r2 = 17
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00cc }
            L_0x00cc:
                int[] r0 = f10660a     // Catch:{ NoSuchFieldError -> 0x00d8 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.MESSAGE     // Catch:{ NoSuchFieldError -> 0x00d8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00d8 }
                r2 = 18
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00d8 }
            L_0x00d8:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.l.a.<clinit>():void");
        }
    }

    static final class b {

        /* renamed from: a  reason: collision with root package name */
        public int f10661a;

        /* renamed from: b  reason: collision with root package name */
        public long f10662b;

        /* renamed from: c  reason: collision with root package name */
        public Object f10663c;

        /* renamed from: d  reason: collision with root package name */
        public final o0 f10664d;

        b() {
            this.f10664d = o0.d();
        }

        b(o0 o0Var) {
            o0Var.getClass();
            this.f10664d = o0Var;
        }
    }

    l() {
    }

    static int A(int i10, byte[] bArr, int i11, int i12, h1.k<?> kVar, b bVar) {
        g1 g1Var = (g1) kVar;
        int I = I(bArr, i11, bVar);
        while (true) {
            g1Var.I(w.b(bVar.f10661a));
            if (I >= i12) {
                break;
            }
            int I2 = I(bArr, I, bVar);
            if (i10 != bVar.f10661a) {
                break;
            }
            I = I(bArr, I2, bVar);
        }
        return I;
    }

    static int B(int i10, byte[] bArr, int i11, int i12, h1.k<?> kVar, b bVar) {
        q1 q1Var = (q1) kVar;
        int L = L(bArr, i11, bVar);
        while (true) {
            q1Var.M(w.c(bVar.f10662b));
            if (L >= i12) {
                break;
            }
            int I = I(bArr, L, bVar);
            if (i10 != bVar.f10661a) {
                break;
            }
            L = L(bArr, I, bVar);
        }
        return L;
    }

    static int C(byte[] bArr, int i10, b bVar) throws InvalidProtocolBufferException {
        int I = I(bArr, i10, bVar);
        int i11 = bVar.f10661a;
        if (i11 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        } else if (i11 == 0) {
            bVar.f10663c = "";
            return I;
        } else {
            bVar.f10663c = new String(bArr, I, i11, h1.f10605a);
            return I + i11;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x001d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static int D(int r4, byte[] r5, int r6, int r7, androidx.datastore.preferences.protobuf.h1.k<?> r8, androidx.datastore.preferences.protobuf.l.b r9) throws androidx.datastore.preferences.protobuf.InvalidProtocolBufferException {
        /*
            int r6 = I(r5, r6, r9)
            int r0 = r9.f10661a
            if (r0 < 0) goto L_0x003f
            java.lang.String r1 = ""
            if (r0 != 0) goto L_0x0010
        L_0x000c:
            r8.add(r1)
            goto L_0x001b
        L_0x0010:
            java.lang.String r2 = new java.lang.String
            java.nio.charset.Charset r3 = androidx.datastore.preferences.protobuf.h1.f10605a
            r2.<init>(r5, r6, r0, r3)
        L_0x0017:
            r8.add(r2)
            int r6 = r6 + r0
        L_0x001b:
            if (r6 >= r7) goto L_0x003e
            int r0 = I(r5, r6, r9)
            int r2 = r9.f10661a
            if (r4 == r2) goto L_0x0026
            goto L_0x003e
        L_0x0026:
            int r6 = I(r5, r0, r9)
            int r0 = r9.f10661a
            if (r0 < 0) goto L_0x0039
            if (r0 != 0) goto L_0x0031
            goto L_0x000c
        L_0x0031:
            java.lang.String r2 = new java.lang.String
            java.nio.charset.Charset r3 = androidx.datastore.preferences.protobuf.h1.f10605a
            r2.<init>(r5, r6, r0, r3)
            goto L_0x0017
        L_0x0039:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r4 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.negativeSize()
            throw r4
        L_0x003e:
            return r6
        L_0x003f:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r4 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.negativeSize()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.l.D(int, byte[], int, int, androidx.datastore.preferences.protobuf.h1$k, androidx.datastore.preferences.protobuf.l$b):int");
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static int E(int r5, byte[] r6, int r7, int r8, androidx.datastore.preferences.protobuf.h1.k<?> r9, androidx.datastore.preferences.protobuf.l.b r10) throws androidx.datastore.preferences.protobuf.InvalidProtocolBufferException {
        /*
            int r7 = I(r6, r7, r10)
            int r0 = r10.f10661a
            if (r0 < 0) goto L_0x0059
            java.lang.String r1 = ""
            if (r0 != 0) goto L_0x0010
        L_0x000c:
            r9.add(r1)
            goto L_0x0023
        L_0x0010:
            int r2 = r7 + r0
            boolean r3 = androidx.datastore.preferences.protobuf.Utf8.u(r6, r7, r2)
            if (r3 == 0) goto L_0x0054
            java.lang.String r3 = new java.lang.String
            java.nio.charset.Charset r4 = androidx.datastore.preferences.protobuf.h1.f10605a
            r3.<init>(r6, r7, r0, r4)
        L_0x001f:
            r9.add(r3)
            r7 = r2
        L_0x0023:
            if (r7 >= r8) goto L_0x0053
            int r0 = I(r6, r7, r10)
            int r2 = r10.f10661a
            if (r5 == r2) goto L_0x002e
            goto L_0x0053
        L_0x002e:
            int r7 = I(r6, r0, r10)
            int r0 = r10.f10661a
            if (r0 < 0) goto L_0x004e
            if (r0 != 0) goto L_0x0039
            goto L_0x000c
        L_0x0039:
            int r2 = r7 + r0
            boolean r3 = androidx.datastore.preferences.protobuf.Utf8.u(r6, r7, r2)
            if (r3 == 0) goto L_0x0049
            java.lang.String r3 = new java.lang.String
            java.nio.charset.Charset r4 = androidx.datastore.preferences.protobuf.h1.f10605a
            r3.<init>(r6, r7, r0, r4)
            goto L_0x001f
        L_0x0049:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r5 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.invalidUtf8()
            throw r5
        L_0x004e:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r5 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.negativeSize()
            throw r5
        L_0x0053:
            return r7
        L_0x0054:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r5 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.invalidUtf8()
            throw r5
        L_0x0059:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r5 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.negativeSize()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.l.E(int, byte[], int, int, androidx.datastore.preferences.protobuf.h1$k, androidx.datastore.preferences.protobuf.l$b):int");
    }

    static int F(byte[] bArr, int i10, b bVar) throws InvalidProtocolBufferException {
        int I = I(bArr, i10, bVar);
        int i11 = bVar.f10661a;
        if (i11 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        } else if (i11 == 0) {
            bVar.f10663c = "";
            return I;
        } else {
            bVar.f10663c = Utf8.h(bArr, I, i11);
            return I + i11;
        }
    }

    static int G(int i10, byte[] bArr, int i11, int i12, v3 v3Var, b bVar) throws InvalidProtocolBufferException {
        if (WireFormat.a(i10) != 0) {
            int b10 = WireFormat.b(i10);
            if (b10 == 0) {
                int L = L(bArr, i11, bVar);
                v3Var.r(i10, Long.valueOf(bVar.f10662b));
                return L;
            } else if (b10 == 1) {
                v3Var.r(i10, Long.valueOf(j(bArr, i11)));
                return i11 + 8;
            } else if (b10 == 2) {
                int I = I(bArr, i11, bVar);
                int i13 = bVar.f10661a;
                if (i13 < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                } else if (i13 <= bArr.length - I) {
                    v3Var.r(i10, i13 == 0 ? ByteString.EMPTY : ByteString.copyFrom(bArr, I, i13));
                    return I + i13;
                } else {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
            } else if (b10 == 3) {
                v3 p10 = v3.p();
                int i14 = (i10 & -8) | 4;
                int i15 = 0;
                while (true) {
                    if (i11 >= i12) {
                        break;
                    }
                    int I2 = I(bArr, i11, bVar);
                    int i16 = bVar.f10661a;
                    i15 = i16;
                    if (i16 == i14) {
                        i11 = I2;
                        break;
                    }
                    int G = G(i15, bArr, I2, i12, p10, bVar);
                    i15 = i16;
                    i11 = G;
                }
                if (i11 > i12 || i15 != i14) {
                    throw InvalidProtocolBufferException.parseFailure();
                }
                v3Var.r(i10, p10);
                return i11;
            } else if (b10 == 5) {
                v3Var.r(i10, Integer.valueOf(h(bArr, i11)));
                return i11 + 4;
            } else {
                throw InvalidProtocolBufferException.invalidTag();
            }
        } else {
            throw InvalidProtocolBufferException.invalidTag();
        }
    }

    static int H(int i10, byte[] bArr, int i11, b bVar) {
        int i12;
        int i13;
        int i14 = i10 & 127;
        int i15 = i11 + 1;
        byte b10 = bArr[i11];
        if (b10 >= 0) {
            i13 = b10 << 7;
        } else {
            int i16 = i14 | ((b10 & n.f92537c) << 7);
            int i17 = i15 + 1;
            byte b11 = bArr[i15];
            if (b11 >= 0) {
                i12 = b11 << BinaryMemcacheOpcodes.APPEND;
            } else {
                i14 = i16 | ((b11 & n.f92537c) << BinaryMemcacheOpcodes.APPEND);
                i15 = i17 + 1;
                byte b12 = bArr[i17];
                if (b12 >= 0) {
                    i13 = b12 << BinaryMemcacheOpcodes.INCREMENTQ;
                } else {
                    i16 = i14 | ((b12 & n.f92537c) << BinaryMemcacheOpcodes.INCREMENTQ);
                    i17 = i15 + 1;
                    byte b13 = bArr[i15];
                    if (b13 >= 0) {
                        i12 = b13 << BinaryMemcacheOpcodes.TOUCH;
                    } else {
                        int i18 = i16 | ((b13 & n.f92537c) << BinaryMemcacheOpcodes.TOUCH);
                        while (true) {
                            int i19 = i17 + 1;
                            if (bArr[i17] < 0) {
                                i17 = i19;
                            } else {
                                bVar.f10661a = i18;
                                return i19;
                            }
                        }
                    }
                }
            }
            bVar.f10661a = i16 | i12;
            return i17;
        }
        bVar.f10661a = i14 | i13;
        return i15;
    }

    static int I(byte[] bArr, int i10, b bVar) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 < 0) {
            return H(b10, bArr, i11, bVar);
        }
        bVar.f10661a = b10;
        return i11;
    }

    static int J(int i10, byte[] bArr, int i11, int i12, h1.k<?> kVar, b bVar) {
        g1 g1Var = (g1) kVar;
        int I = I(bArr, i11, bVar);
        while (true) {
            g1Var.I(bVar.f10661a);
            if (I >= i12) {
                break;
            }
            int I2 = I(bArr, I, bVar);
            if (i10 != bVar.f10661a) {
                break;
            }
            I = I(bArr, I2, bVar);
        }
        return I;
    }

    static int K(long j10, byte[] bArr, int i10, b bVar) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        long j11 = (j10 & 127) | (((long) (b10 & n.f92537c)) << 7);
        int i12 = 7;
        while (b10 < 0) {
            int i13 = i11 + 1;
            byte b11 = bArr[i11];
            i12 += 7;
            j11 |= ((long) (b11 & n.f92537c)) << i12;
            byte b12 = b11;
            i11 = i13;
            b10 = b12;
        }
        bVar.f10662b = j11;
        return i11;
    }

    static int L(byte[] bArr, int i10, b bVar) {
        int i11 = i10 + 1;
        long j10 = (long) bArr[i10];
        if (j10 < 0) {
            return K(j10, bArr, i11, bVar);
        }
        bVar.f10662b = j10;
        return i11;
    }

    static int M(int i10, byte[] bArr, int i11, int i12, h1.k<?> kVar, b bVar) {
        q1 q1Var = (q1) kVar;
        int L = L(bArr, i11, bVar);
        while (true) {
            q1Var.M(bVar.f10662b);
            if (L >= i12) {
                break;
            }
            int I = I(bArr, L, bVar);
            if (i10 != bVar.f10661a) {
                break;
            }
            L = L(bArr, I, bVar);
        }
        return L;
    }

    static int N(int i10, byte[] bArr, int i11, int i12, b bVar) throws InvalidProtocolBufferException {
        if (WireFormat.a(i10) != 0) {
            int b10 = WireFormat.b(i10);
            if (b10 == 0) {
                return L(bArr, i11, bVar);
            }
            if (b10 == 1) {
                return i11 + 8;
            }
            if (b10 == 2) {
                return I(bArr, i11, bVar) + bVar.f10661a;
            }
            if (b10 == 3) {
                int i13 = (i10 & -8) | 4;
                int i14 = 0;
                while (i11 < i12) {
                    i11 = I(bArr, i11, bVar);
                    i14 = bVar.f10661a;
                    if (i14 == i13) {
                        break;
                    }
                    i11 = N(i14, bArr, i11, i12, bVar);
                }
                if (i11 <= i12 && i14 == i13) {
                    return i11;
                }
                throw InvalidProtocolBufferException.parseFailure();
            } else if (b10 == 5) {
                return i11 + 4;
            } else {
                throw InvalidProtocolBufferException.invalidTag();
            }
        } else {
            throw InvalidProtocolBufferException.invalidTag();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x002c, code lost:
        return r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:1:0x000e, code lost:
        if (r12.f10662b != 0) goto L_0x0010;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0010, code lost:
        r0 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0012, code lost:
        r0 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0013, code lost:
        r11.z(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0016, code lost:
        if (r9 >= r10) goto L_0x002c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0018, code lost:
        r0 = I(r8, r9, r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x001e, code lost:
        if (r7 == r12.f10661a) goto L_0x0021;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0021, code lost:
        r9 = L(r8, r0, r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0029, code lost:
        if (r12.f10662b == 0) goto L_0x0012;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static int a(int r7, byte[] r8, int r9, int r10, androidx.datastore.preferences.protobuf.h1.k<?> r11, androidx.datastore.preferences.protobuf.l.b r12) {
        /*
            androidx.datastore.preferences.protobuf.q r11 = (androidx.datastore.preferences.protobuf.q) r11
            int r9 = L(r8, r9, r12)
            long r0 = r12.f10662b
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            r4 = 0
            if (r0 == 0) goto L_0x0012
        L_0x0010:
            r0 = r1
            goto L_0x0013
        L_0x0012:
            r0 = r4
        L_0x0013:
            r11.z(r0)
            if (r9 >= r10) goto L_0x002c
            int r0 = I(r8, r9, r12)
            int r5 = r12.f10661a
            if (r7 == r5) goto L_0x0021
            goto L_0x002c
        L_0x0021:
            int r9 = L(r8, r0, r12)
            long r5 = r12.f10662b
            int r0 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r0 == 0) goto L_0x0012
            goto L_0x0010
        L_0x002c:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.l.a(int, byte[], int, int, androidx.datastore.preferences.protobuf.h1$k, androidx.datastore.preferences.protobuf.l$b):int");
    }

    static int b(byte[] bArr, int i10, b bVar) throws InvalidProtocolBufferException {
        int I = I(bArr, i10, bVar);
        int i11 = bVar.f10661a;
        if (i11 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        } else if (i11 > bArr.length - I) {
            throw InvalidProtocolBufferException.truncatedMessage();
        } else if (i11 == 0) {
            bVar.f10663c = ByteString.EMPTY;
            return I;
        } else {
            bVar.f10663c = ByteString.copyFrom(bArr, I, i11);
            return I + i11;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0027, code lost:
        r4 = I(r3, r0, r7);
        r0 = r7.f10661a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x002d, code lost:
        if (r0 < 0) goto L_0x003b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0031, code lost:
        if (r0 > (r3.length - r4)) goto L_0x0036;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0033, code lost:
        if (r0 != 0) goto L_0x0014;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x003a, code lost:
        throw androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.truncatedMessage();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x003f, code lost:
        throw androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.negativeSize();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0040, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000c, code lost:
        if (r0 == 0) goto L_0x000e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000e, code lost:
        r6.add(androidx.datastore.preferences.protobuf.ByteString.EMPTY);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0014, code lost:
        r6.add(androidx.datastore.preferences.protobuf.ByteString.copyFrom(r3, r4, r0));
        r4 = r4 + r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x001c, code lost:
        if (r4 >= r5) goto L_0x0040;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001e, code lost:
        r0 = I(r3, r4, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0024, code lost:
        if (r2 == r7.f10661a) goto L_0x0027;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static int c(int r2, byte[] r3, int r4, int r5, androidx.datastore.preferences.protobuf.h1.k<?> r6, androidx.datastore.preferences.protobuf.l.b r7) throws androidx.datastore.preferences.protobuf.InvalidProtocolBufferException {
        /*
            int r4 = I(r3, r4, r7)
            int r0 = r7.f10661a
            if (r0 < 0) goto L_0x0046
            int r1 = r3.length
            int r1 = r1 - r4
            if (r0 > r1) goto L_0x0041
            if (r0 != 0) goto L_0x0014
        L_0x000e:
            androidx.datastore.preferences.protobuf.ByteString r0 = androidx.datastore.preferences.protobuf.ByteString.EMPTY
            r6.add(r0)
            goto L_0x001c
        L_0x0014:
            androidx.datastore.preferences.protobuf.ByteString r1 = androidx.datastore.preferences.protobuf.ByteString.copyFrom(r3, r4, r0)
            r6.add(r1)
            int r4 = r4 + r0
        L_0x001c:
            if (r4 >= r5) goto L_0x0040
            int r0 = I(r3, r4, r7)
            int r1 = r7.f10661a
            if (r2 == r1) goto L_0x0027
            goto L_0x0040
        L_0x0027:
            int r4 = I(r3, r0, r7)
            int r0 = r7.f10661a
            if (r0 < 0) goto L_0x003b
            int r1 = r3.length
            int r1 = r1 - r4
            if (r0 > r1) goto L_0x0036
            if (r0 != 0) goto L_0x0014
            goto L_0x000e
        L_0x0036:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r2 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.truncatedMessage()
            throw r2
        L_0x003b:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r2 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.negativeSize()
            throw r2
        L_0x0040:
            return r4
        L_0x0041:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r2 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.truncatedMessage()
            throw r2
        L_0x0046:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r2 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.negativeSize()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.l.c(int, byte[], int, int, androidx.datastore.preferences.protobuf.h1$k, androidx.datastore.preferences.protobuf.l$b):int");
    }

    static double d(byte[] bArr, int i10) {
        return Double.longBitsToDouble(j(bArr, i10));
    }

    static int e(int i10, byte[] bArr, int i11, int i12, h1.k<?> kVar, b bVar) {
        z zVar = (z) kVar;
        zVar.P(d(bArr, i11));
        int i13 = i11 + 8;
        while (i13 < i12) {
            int I = I(bArr, i13, bVar);
            if (i10 != bVar.f10661a) {
                break;
            }
            zVar.P(d(bArr, I));
            i13 = I + 8;
        }
        return i13;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0145, code lost:
        r2 = r14.f10663c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x019e, code lost:
        r2 = java.lang.Long.valueOf(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x01ab, code lost:
        r9 = r9 + 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x01b6, code lost:
        r9 = r9 + 8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static int f(int r7, byte[] r8, int r9, int r10, androidx.datastore.preferences.protobuf.GeneratedMessageLite.e<?, ?> r11, androidx.datastore.preferences.protobuf.GeneratedMessageLite.h<?, ?> r12, androidx.datastore.preferences.protobuf.u3<androidx.datastore.preferences.protobuf.v3, androidx.datastore.preferences.protobuf.v3> r13, androidx.datastore.preferences.protobuf.l.b r14) throws java.io.IOException {
        /*
            androidx.datastore.preferences.protobuf.x0<androidx.datastore.preferences.protobuf.GeneratedMessageLite$g> r0 = r11.extensions
            int r7 = r7 >>> 3
            androidx.datastore.preferences.protobuf.GeneratedMessageLite$g r1 = r12.f10496d
            boolean r1 = r1.d()
            r2 = 0
            if (r1 == 0) goto L_0x00cb
            androidx.datastore.preferences.protobuf.GeneratedMessageLite$g r1 = r12.f10496d
            boolean r1 = r1.isPacked()
            if (r1 == 0) goto L_0x00cb
            int[] r10 = androidx.datastore.preferences.protobuf.l.a.f10660a
            androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = r12.b()
            int r1 = r1.ordinal()
            r10 = r10[r1]
            switch(r10) {
                case 1: goto L_0x00bb;
                case 2: goto L_0x00b1;
                case 3: goto L_0x00a7;
                case 4: goto L_0x00a7;
                case 5: goto L_0x009d;
                case 6: goto L_0x009d;
                case 7: goto L_0x0093;
                case 8: goto L_0x0093;
                case 9: goto L_0x0089;
                case 10: goto L_0x0089;
                case 11: goto L_0x007f;
                case 12: goto L_0x0075;
                case 13: goto L_0x006b;
                case 14: goto L_0x0041;
                default: goto L_0x0024;
            }
        L_0x0024:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "Type cannot be packed: "
            r8.append(r9)
            androidx.datastore.preferences.protobuf.GeneratedMessageLite$g r9 = r12.f10496d
            androidx.datastore.preferences.protobuf.WireFormat$FieldType r9 = r9.f()
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        L_0x0041:
            androidx.datastore.preferences.protobuf.g1 r10 = new androidx.datastore.preferences.protobuf.g1
            r10.<init>()
            int r8 = y(r8, r9, r10, r14)
            androidx.datastore.preferences.protobuf.v3 r9 = r11.unknownFields
            androidx.datastore.preferences.protobuf.v3 r14 = androidx.datastore.preferences.protobuf.v3.e()
            if (r9 != r14) goto L_0x0053
            goto L_0x0054
        L_0x0053:
            r2 = r9
        L_0x0054:
            androidx.datastore.preferences.protobuf.GeneratedMessageLite$g r9 = r12.f10496d
            androidx.datastore.preferences.protobuf.h1$d r9 = r9.b()
            java.lang.Object r7 = androidx.datastore.preferences.protobuf.y2.B(r7, r10, r9, r2, r13)
            androidx.datastore.preferences.protobuf.v3 r7 = (androidx.datastore.preferences.protobuf.v3) r7
            if (r7 == 0) goto L_0x0064
            r11.unknownFields = r7
        L_0x0064:
            androidx.datastore.preferences.protobuf.GeneratedMessageLite$g r7 = r12.f10496d
            r0.O(r7, r10)
            goto L_0x01eb
        L_0x006b:
            androidx.datastore.preferences.protobuf.q1 r7 = new androidx.datastore.preferences.protobuf.q1
            r7.<init>()
            int r8 = x(r8, r9, r7, r14)
            goto L_0x00c4
        L_0x0075:
            androidx.datastore.preferences.protobuf.g1 r7 = new androidx.datastore.preferences.protobuf.g1
            r7.<init>()
            int r8 = w(r8, r9, r7, r14)
            goto L_0x00c4
        L_0x007f:
            androidx.datastore.preferences.protobuf.q r7 = new androidx.datastore.preferences.protobuf.q
            r7.<init>()
            int r8 = r(r8, r9, r7, r14)
            goto L_0x00c4
        L_0x0089:
            androidx.datastore.preferences.protobuf.g1 r7 = new androidx.datastore.preferences.protobuf.g1
            r7.<init>()
            int r8 = t(r8, r9, r7, r14)
            goto L_0x00c4
        L_0x0093:
            androidx.datastore.preferences.protobuf.q1 r7 = new androidx.datastore.preferences.protobuf.q1
            r7.<init>()
            int r8 = u(r8, r9, r7, r14)
            goto L_0x00c4
        L_0x009d:
            androidx.datastore.preferences.protobuf.g1 r7 = new androidx.datastore.preferences.protobuf.g1
            r7.<init>()
            int r8 = y(r8, r9, r7, r14)
            goto L_0x00c4
        L_0x00a7:
            androidx.datastore.preferences.protobuf.q1 r7 = new androidx.datastore.preferences.protobuf.q1
            r7.<init>()
            int r8 = z(r8, r9, r7, r14)
            goto L_0x00c4
        L_0x00b1:
            androidx.datastore.preferences.protobuf.y0 r7 = new androidx.datastore.preferences.protobuf.y0
            r7.<init>()
            int r8 = v(r8, r9, r7, r14)
            goto L_0x00c4
        L_0x00bb:
            androidx.datastore.preferences.protobuf.z r7 = new androidx.datastore.preferences.protobuf.z
            r7.<init>()
            int r8 = s(r8, r9, r7, r14)
        L_0x00c4:
            androidx.datastore.preferences.protobuf.GeneratedMessageLite$g r9 = r12.f10496d
            r0.O(r9, r7)
            goto L_0x01eb
        L_0x00cb:
            androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = r12.b()
            androidx.datastore.preferences.protobuf.WireFormat$FieldType r3 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.ENUM
            if (r1 != r3) goto L_0x00f9
            int r9 = I(r8, r9, r14)
            androidx.datastore.preferences.protobuf.GeneratedMessageLite$g r8 = r12.f10496d
            androidx.datastore.preferences.protobuf.h1$d r8 = r8.b()
            int r10 = r14.f10661a
            androidx.datastore.preferences.protobuf.h1$c r8 = r8.a(r10)
            if (r8 != 0) goto L_0x0191
            androidx.datastore.preferences.protobuf.v3 r8 = r11.unknownFields
            androidx.datastore.preferences.protobuf.v3 r10 = androidx.datastore.preferences.protobuf.v3.e()
            if (r8 != r10) goto L_0x00f3
            androidx.datastore.preferences.protobuf.v3 r8 = androidx.datastore.preferences.protobuf.v3.p()
            r11.unknownFields = r8
        L_0x00f3:
            int r10 = r14.f10661a
            androidx.datastore.preferences.protobuf.y2.Q(r7, r10, r8, r13)
            return r9
        L_0x00f9:
            int[] r11 = androidx.datastore.preferences.protobuf.l.a.f10660a
            androidx.datastore.preferences.protobuf.WireFormat$FieldType r13 = r12.b()
            int r13 = r13.ordinal()
            r11 = r11[r13]
            switch(r11) {
                case 1: goto L_0x01ae;
                case 2: goto L_0x01a3;
                case 3: goto L_0x0198;
                case 4: goto L_0x0198;
                case 5: goto L_0x018d;
                case 6: goto L_0x018d;
                case 7: goto L_0x0184;
                case 8: goto L_0x0184;
                case 9: goto L_0x017b;
                case 10: goto L_0x017b;
                case 11: goto L_0x0167;
                case 12: goto L_0x015c;
                case 13: goto L_0x0151;
                case 14: goto L_0x0149;
                case 15: goto L_0x0141;
                case 16: goto L_0x013c;
                case 17: goto L_0x011f;
                case 18: goto L_0x010a;
                default: goto L_0x0108;
            }
        L_0x0108:
            goto L_0x01b8
        L_0x010a:
            androidx.datastore.preferences.protobuf.q2 r7 = androidx.datastore.preferences.protobuf.q2.a()
            androidx.datastore.preferences.protobuf.y1 r11 = r12.c()
            java.lang.Class r11 = r11.getClass()
            androidx.datastore.preferences.protobuf.w2 r7 = r7.i(r11)
            int r9 = p(r7, r8, r9, r10, r14)
            goto L_0x0145
        L_0x011f:
            int r7 = r7 << 3
            r5 = r7 | 4
            androidx.datastore.preferences.protobuf.q2 r7 = androidx.datastore.preferences.protobuf.q2.a()
            androidx.datastore.preferences.protobuf.y1 r11 = r12.c()
            java.lang.Class r11 = r11.getClass()
            androidx.datastore.preferences.protobuf.w2 r1 = r7.i(r11)
            r2 = r8
            r3 = r9
            r4 = r10
            r6 = r14
            int r9 = n(r1, r2, r3, r4, r5, r6)
            goto L_0x0145
        L_0x013c:
            int r9 = C(r8, r9, r14)
            goto L_0x0145
        L_0x0141:
            int r9 = b(r8, r9, r14)
        L_0x0145:
            java.lang.Object r2 = r14.f10663c
            goto L_0x01b8
        L_0x0149:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "Shouldn't reach here."
            r7.<init>(r8)
            throw r7
        L_0x0151:
            int r9 = L(r8, r9, r14)
            long r7 = r14.f10662b
            long r7 = androidx.datastore.preferences.protobuf.w.c(r7)
            goto L_0x019e
        L_0x015c:
            int r9 = I(r8, r9, r14)
            int r7 = r14.f10661a
            int r7 = androidx.datastore.preferences.protobuf.w.b(r7)
            goto L_0x0193
        L_0x0167:
            int r9 = L(r8, r9, r14)
            long r7 = r14.f10662b
            r10 = 0
            int r7 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r7 == 0) goto L_0x0175
            r7 = 1
            goto L_0x0176
        L_0x0175:
            r7 = 0
        L_0x0176:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r7)
            goto L_0x01b8
        L_0x017b:
            int r7 = h(r8, r9)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r7)
            goto L_0x01ab
        L_0x0184:
            long r7 = j(r8, r9)
            java.lang.Long r2 = java.lang.Long.valueOf(r7)
            goto L_0x01b6
        L_0x018d:
            int r9 = I(r8, r9, r14)
        L_0x0191:
            int r7 = r14.f10661a
        L_0x0193:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r7)
            goto L_0x01b8
        L_0x0198:
            int r9 = L(r8, r9, r14)
            long r7 = r14.f10662b
        L_0x019e:
            java.lang.Long r2 = java.lang.Long.valueOf(r7)
            goto L_0x01b8
        L_0x01a3:
            float r7 = l(r8, r9)
            java.lang.Float r2 = java.lang.Float.valueOf(r7)
        L_0x01ab:
            int r9 = r9 + 4
            goto L_0x01b8
        L_0x01ae:
            double r7 = d(r8, r9)
            java.lang.Double r2 = java.lang.Double.valueOf(r7)
        L_0x01b6:
            int r9 = r9 + 8
        L_0x01b8:
            boolean r7 = r12.f()
            if (r7 == 0) goto L_0x01c4
            androidx.datastore.preferences.protobuf.GeneratedMessageLite$g r7 = r12.f10496d
            r0.h(r7, r2)
            goto L_0x01ea
        L_0x01c4:
            int[] r7 = androidx.datastore.preferences.protobuf.l.a.f10660a
            androidx.datastore.preferences.protobuf.WireFormat$FieldType r8 = r12.b()
            int r8 = r8.ordinal()
            r7 = r7[r8]
            r8 = 17
            if (r7 == r8) goto L_0x01d9
            r8 = 18
            if (r7 == r8) goto L_0x01d9
            goto L_0x01e5
        L_0x01d9:
            androidx.datastore.preferences.protobuf.GeneratedMessageLite$g r7 = r12.f10496d
            java.lang.Object r7 = r0.u(r7)
            if (r7 == 0) goto L_0x01e5
            java.lang.Object r2 = androidx.datastore.preferences.protobuf.h1.v(r7, r2)
        L_0x01e5:
            androidx.datastore.preferences.protobuf.GeneratedMessageLite$g r7 = r12.f10496d
            r0.O(r7, r2)
        L_0x01ea:
            r8 = r9
        L_0x01eb:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.l.f(int, byte[], int, int, androidx.datastore.preferences.protobuf.GeneratedMessageLite$e, androidx.datastore.preferences.protobuf.GeneratedMessageLite$h, androidx.datastore.preferences.protobuf.u3, androidx.datastore.preferences.protobuf.l$b):int");
    }

    static int g(int i10, byte[] bArr, int i11, int i12, Object obj, y1 y1Var, u3<v3, v3> u3Var, b bVar) throws IOException {
        GeneratedMessageLite.h c10 = bVar.f10664d.c(y1Var, i10 >>> 3);
        if (c10 == null) {
            return G(i10, bArr, i11, i12, b2.u(obj), bVar);
        }
        GeneratedMessageLite.e eVar = (GeneratedMessageLite.e) obj;
        eVar.E2();
        return f(i10, bArr, i11, i12, eVar, c10, u3Var, bVar);
    }

    static int h(byte[] bArr, int i10) {
        return ((bArr[i10 + 3] & 255) << BinaryMemcacheOpcodes.FLUSHQ) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    static int i(int i10, byte[] bArr, int i11, int i12, h1.k<?> kVar, b bVar) {
        g1 g1Var = (g1) kVar;
        g1Var.I(h(bArr, i11));
        int i13 = i11 + 4;
        while (i13 < i12) {
            int I = I(bArr, i13, bVar);
            if (i10 != bVar.f10661a) {
                break;
            }
            g1Var.I(h(bArr, I));
            i13 = I + 4;
        }
        return i13;
    }

    static long j(byte[] bArr, int i10) {
        return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
    }

    static int k(int i10, byte[] bArr, int i11, int i12, h1.k<?> kVar, b bVar) {
        q1 q1Var = (q1) kVar;
        q1Var.M(j(bArr, i11));
        int i13 = i11 + 8;
        while (i13 < i12) {
            int I = I(bArr, i13, bVar);
            if (i10 != bVar.f10661a) {
                break;
            }
            q1Var.M(j(bArr, I));
            i13 = I + 8;
        }
        return i13;
    }

    static float l(byte[] bArr, int i10) {
        return Float.intBitsToFloat(h(bArr, i10));
    }

    static int m(int i10, byte[] bArr, int i11, int i12, h1.k<?> kVar, b bVar) {
        y0 y0Var = (y0) kVar;
        y0Var.q(l(bArr, i11));
        int i13 = i11 + 4;
        while (i13 < i12) {
            int I = I(bArr, i13, bVar);
            if (i10 != bVar.f10661a) {
                break;
            }
            y0Var.q(l(bArr, I));
            i13 = I + 4;
        }
        return i13;
    }

    static int n(w2 w2Var, byte[] bArr, int i10, int i11, int i12, b bVar) throws IOException {
        b2 b2Var = (b2) w2Var;
        Object e10 = b2Var.e();
        int c02 = b2Var.c0(e10, bArr, i10, i11, i12, bVar);
        b2Var.b(e10);
        bVar.f10663c = e10;
        return c02;
    }

    static int o(w2 w2Var, int i10, byte[] bArr, int i11, int i12, h1.k<?> kVar, b bVar) throws IOException {
        int i13 = (i10 & -8) | 4;
        int n10 = n(w2Var, bArr, i11, i12, i13, bVar);
        while (true) {
            kVar.add(bVar.f10663c);
            if (n10 >= i12) {
                break;
            }
            int I = I(bArr, n10, bVar);
            if (i10 != bVar.f10661a) {
                break;
            }
            n10 = n(w2Var, bArr, I, i12, i13, bVar);
        }
        return n10;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v6, resolved type: byte} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static int p(androidx.datastore.preferences.protobuf.w2 r6, byte[] r7, int r8, int r9, androidx.datastore.preferences.protobuf.l.b r10) throws java.io.IOException {
        /*
            int r0 = r8 + 1
            byte r8 = r7[r8]
            if (r8 >= 0) goto L_0x000c
            int r0 = H(r8, r7, r0, r10)
            int r8 = r10.f10661a
        L_0x000c:
            r3 = r0
            if (r8 < 0) goto L_0x0025
            int r9 = r9 - r3
            if (r8 > r9) goto L_0x0025
            java.lang.Object r9 = r6.e()
            int r8 = r8 + r3
            r0 = r6
            r1 = r9
            r2 = r7
            r4 = r8
            r5 = r10
            r0.h(r1, r2, r3, r4, r5)
            r6.b(r9)
            r10.f10663c = r9
            return r8
        L_0x0025:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r6 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.truncatedMessage()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.l.p(androidx.datastore.preferences.protobuf.w2, byte[], int, int, androidx.datastore.preferences.protobuf.l$b):int");
    }

    static int q(w2<?> w2Var, int i10, byte[] bArr, int i11, int i12, h1.k<?> kVar, b bVar) throws IOException {
        int p10 = p(w2Var, bArr, i11, i12, bVar);
        while (true) {
            kVar.add(bVar.f10663c);
            if (p10 >= i12) {
                break;
            }
            int I = I(bArr, p10, bVar);
            if (i10 != bVar.f10661a) {
                break;
            }
            p10 = p(w2Var, bArr, I, i12, bVar);
        }
        return p10;
    }

    static int r(byte[] bArr, int i10, h1.k<?> kVar, b bVar) throws IOException {
        q qVar = (q) kVar;
        int I = I(bArr, i10, bVar);
        int i11 = bVar.f10661a + I;
        while (I < i11) {
            I = L(bArr, I, bVar);
            qVar.z(bVar.f10662b != 0);
        }
        if (I == i11) {
            return I;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    static int s(byte[] bArr, int i10, h1.k<?> kVar, b bVar) throws IOException {
        z zVar = (z) kVar;
        int I = I(bArr, i10, bVar);
        int i11 = bVar.f10661a + I;
        while (I < i11) {
            zVar.P(d(bArr, I));
            I += 8;
        }
        if (I == i11) {
            return I;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    static int t(byte[] bArr, int i10, h1.k<?> kVar, b bVar) throws IOException {
        g1 g1Var = (g1) kVar;
        int I = I(bArr, i10, bVar);
        int i11 = bVar.f10661a + I;
        while (I < i11) {
            g1Var.I(h(bArr, I));
            I += 4;
        }
        if (I == i11) {
            return I;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    static int u(byte[] bArr, int i10, h1.k<?> kVar, b bVar) throws IOException {
        q1 q1Var = (q1) kVar;
        int I = I(bArr, i10, bVar);
        int i11 = bVar.f10661a + I;
        while (I < i11) {
            q1Var.M(j(bArr, I));
            I += 8;
        }
        if (I == i11) {
            return I;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    static int v(byte[] bArr, int i10, h1.k<?> kVar, b bVar) throws IOException {
        y0 y0Var = (y0) kVar;
        int I = I(bArr, i10, bVar);
        int i11 = bVar.f10661a + I;
        while (I < i11) {
            y0Var.q(l(bArr, I));
            I += 4;
        }
        if (I == i11) {
            return I;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    static int w(byte[] bArr, int i10, h1.k<?> kVar, b bVar) throws IOException {
        g1 g1Var = (g1) kVar;
        int I = I(bArr, i10, bVar);
        int i11 = bVar.f10661a + I;
        while (I < i11) {
            I = I(bArr, I, bVar);
            g1Var.I(w.b(bVar.f10661a));
        }
        if (I == i11) {
            return I;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    static int x(byte[] bArr, int i10, h1.k<?> kVar, b bVar) throws IOException {
        q1 q1Var = (q1) kVar;
        int I = I(bArr, i10, bVar);
        int i11 = bVar.f10661a + I;
        while (I < i11) {
            I = L(bArr, I, bVar);
            q1Var.M(w.c(bVar.f10662b));
        }
        if (I == i11) {
            return I;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    static int y(byte[] bArr, int i10, h1.k<?> kVar, b bVar) throws IOException {
        g1 g1Var = (g1) kVar;
        int I = I(bArr, i10, bVar);
        int i11 = bVar.f10661a + I;
        while (I < i11) {
            I = I(bArr, I, bVar);
            g1Var.I(bVar.f10661a);
        }
        if (I == i11) {
            return I;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    static int z(byte[] bArr, int i10, h1.k<?> kVar, b bVar) throws IOException {
        q1 q1Var = (q1) kVar;
        int I = I(bArr, i10, bVar);
        int i11 = bVar.f10661a + I;
        while (I < i11) {
            I = L(bArr, I, bVar);
            q1Var.M(bVar.f10662b);
        }
        if (I == i11) {
            return I;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }
}
