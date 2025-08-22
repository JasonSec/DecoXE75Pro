package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.WireFormat;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.jvm.internal.n;

abstract class m implements v2 {

    /* renamed from: c  reason: collision with root package name */
    private static final int f10673c = 3;

    /* renamed from: d  reason: collision with root package name */
    private static final int f10674d = 7;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10675a;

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
                f10675a = r0
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.BOOL     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f10675a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.BYTES     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f10675a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.DOUBLE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f10675a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.ENUM     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f10675a     // Catch:{ NoSuchFieldError -> 0x003e }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.FIXED32     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f10675a     // Catch:{ NoSuchFieldError -> 0x0049 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.FIXED64     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f10675a     // Catch:{ NoSuchFieldError -> 0x0054 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.FLOAT     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f10675a     // Catch:{ NoSuchFieldError -> 0x0060 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.INT32     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f10675a     // Catch:{ NoSuchFieldError -> 0x006c }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.INT64     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f10675a     // Catch:{ NoSuchFieldError -> 0x0078 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.MESSAGE     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f10675a     // Catch:{ NoSuchFieldError -> 0x0084 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.SFIXED32     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r0 = f10675a     // Catch:{ NoSuchFieldError -> 0x0090 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.SFIXED64     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                int[] r0 = f10675a     // Catch:{ NoSuchFieldError -> 0x009c }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.SINT32     // Catch:{ NoSuchFieldError -> 0x009c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                int[] r0 = f10675a     // Catch:{ NoSuchFieldError -> 0x00a8 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.SINT64     // Catch:{ NoSuchFieldError -> 0x00a8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a8 }
                r2 = 14
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00a8 }
            L_0x00a8:
                int[] r0 = f10675a     // Catch:{ NoSuchFieldError -> 0x00b4 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.STRING     // Catch:{ NoSuchFieldError -> 0x00b4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b4 }
                r2 = 15
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00b4 }
            L_0x00b4:
                int[] r0 = f10675a     // Catch:{ NoSuchFieldError -> 0x00c0 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.UINT32     // Catch:{ NoSuchFieldError -> 0x00c0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c0 }
                r2 = 16
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00c0 }
            L_0x00c0:
                int[] r0 = f10675a     // Catch:{ NoSuchFieldError -> 0x00cc }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.UINT64     // Catch:{ NoSuchFieldError -> 0x00cc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00cc }
                r2 = 17
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00cc }
            L_0x00cc:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.m.a.<clinit>():void");
        }
    }

    private static final class b extends m {

        /* renamed from: e  reason: collision with root package name */
        private final boolean f10676e;

        /* renamed from: f  reason: collision with root package name */
        private final byte[] f10677f;

        /* renamed from: g  reason: collision with root package name */
        private int f10678g;

        /* renamed from: h  reason: collision with root package name */
        private final int f10679h;

        /* renamed from: i  reason: collision with root package name */
        private int f10680i;

        /* renamed from: j  reason: collision with root package name */
        private int f10681j;

        /* renamed from: k  reason: collision with root package name */
        private int f10682k;

        public b(ByteBuffer byteBuffer, boolean z10) {
            super((a) null);
            this.f10676e = z10;
            this.f10677f = byteBuffer.array();
            int arrayOffset = byteBuffer.arrayOffset() + byteBuffer.position();
            this.f10678g = arrayOffset;
            this.f10679h = arrayOffset;
            this.f10680i = byteBuffer.arrayOffset() + byteBuffer.limit();
        }

        private boolean U() {
            return this.f10678g == this.f10680i;
        }

        private byte V() throws IOException {
            int i10 = this.f10678g;
            if (i10 != this.f10680i) {
                byte[] bArr = this.f10677f;
                this.f10678g = i10 + 1;
                return bArr[i10];
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        private Object W(WireFormat.FieldType fieldType, Class<?> cls, o0 o0Var) throws IOException {
            switch (a.f10675a[fieldType.ordinal()]) {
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

        private <T> T X(w2<T> w2Var, o0 o0Var) throws IOException {
            int i10 = this.f10682k;
            this.f10682k = WireFormat.c(WireFormat.a(this.f10681j), 4);
            try {
                T e10 = w2Var.e();
                w2Var.f(e10, this, o0Var);
                w2Var.b(e10);
                if (this.f10681j == this.f10682k) {
                    return e10;
                }
                throw InvalidProtocolBufferException.parseFailure();
            } finally {
                this.f10682k = i10;
            }
        }

        private int Y() throws IOException {
            i0(4);
            return Z();
        }

        private int Z() {
            int i10 = this.f10678g;
            byte[] bArr = this.f10677f;
            this.f10678g = i10 + 4;
            return ((bArr[i10 + 3] & 255) << BinaryMemcacheOpcodes.FLUSHQ) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        private long a0() throws IOException {
            i0(8);
            return b0();
        }

        private long b0() {
            int i10 = this.f10678g;
            byte[] bArr = this.f10677f;
            this.f10678g = i10 + 8;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        private <T> T c0(w2<T> w2Var, o0 o0Var) throws IOException {
            int f02 = f0();
            i0(f02);
            int i10 = this.f10680i;
            int i11 = this.f10678g + f02;
            this.f10680i = i11;
            try {
                T e10 = w2Var.e();
                w2Var.f(e10, this, o0Var);
                w2Var.b(e10);
                if (this.f10678g == i11) {
                    return e10;
                }
                throw InvalidProtocolBufferException.parseFailure();
            } finally {
                this.f10680i = i10;
            }
        }

        private int f0() throws IOException {
            byte b10;
            int i10 = this.f10678g;
            int i11 = this.f10680i;
            if (i11 != i10) {
                byte[] bArr = this.f10677f;
                int i12 = i10 + 1;
                byte b11 = bArr[i10];
                if (b11 >= 0) {
                    this.f10678g = i12;
                    return b11;
                } else if (i11 - i12 < 9) {
                    return (int) h0();
                } else {
                    int i13 = i12 + 1;
                    byte b12 = b11 ^ (bArr[i12] << 7);
                    if (b12 < 0) {
                        b10 = b12 ^ Byte.MIN_VALUE;
                    } else {
                        int i14 = i13 + 1;
                        byte b13 = b12 ^ (bArr[i13] << BinaryMemcacheOpcodes.APPEND);
                        if (b13 >= 0) {
                            b10 = b13 ^ 16256;
                        } else {
                            i13 = i14 + 1;
                            byte b14 = b13 ^ (bArr[i14] << BinaryMemcacheOpcodes.INCREMENTQ);
                            if (b14 < 0) {
                                b10 = b14 ^ -2080896;
                            } else {
                                i14 = i13 + 1;
                                byte b15 = bArr[i13];
                                b10 = (b14 ^ (b15 << BinaryMemcacheOpcodes.TOUCH)) ^ 266354560;
                                if (b15 < 0) {
                                    i13 = i14 + 1;
                                    if (bArr[i14] < 0) {
                                        i14 = i13 + 1;
                                        if (bArr[i13] < 0) {
                                            i13 = i14 + 1;
                                            if (bArr[i14] < 0) {
                                                i14 = i13 + 1;
                                                if (bArr[i13] < 0) {
                                                    i13 = i14 + 1;
                                                    if (bArr[i14] < 0) {
                                                        throw InvalidProtocolBufferException.malformedVarint();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        i13 = i14;
                    }
                    this.f10678g = i13;
                    return b10;
                }
            } else {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
        }

        private long h0() throws IOException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte V = V();
                j10 |= ((long) (V & n.f92537c)) << i10;
                if ((V & 128) == 0) {
                    return j10;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private void i0(int i10) throws IOException {
            if (i10 < 0 || i10 > this.f10680i - this.f10678g) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
        }

        private void j0(int i10) throws IOException {
            if (this.f10678g != i10) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
        }

        private void k0(int i10) throws IOException {
            if (WireFormat.b(this.f10681j) != i10) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }

        private void l0(int i10) throws IOException {
            i0(i10);
            this.f10678g += i10;
        }

        /* JADX WARNING: Removed duplicated region for block: B:1:0x000f A[LOOP:0: B:1:0x000f->B:4:0x001c, LOOP_START] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private void m0() throws java.io.IOException {
            /*
                r3 = this;
                int r0 = r3.f10682k
                int r1 = r3.f10681j
                int r1 = androidx.datastore.preferences.protobuf.WireFormat.a(r1)
                r2 = 4
                int r1 = androidx.datastore.preferences.protobuf.WireFormat.c(r1, r2)
                r3.f10682k = r1
            L_0x000f:
                int r1 = r3.z()
                r2 = 2147483647(0x7fffffff, float:NaN)
                if (r1 == r2) goto L_0x001e
                boolean r1 = r3.D()
                if (r1 != 0) goto L_0x000f
            L_0x001e:
                int r1 = r3.f10681j
                int r2 = r3.f10682k
                if (r1 != r2) goto L_0x0027
                r3.f10682k = r0
                return
            L_0x0027:
                androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r0 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.parseFailure()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.m.b.m0():void");
        }

        private void n0() throws IOException {
            int i10 = this.f10680i;
            int i11 = this.f10678g;
            if (i10 - i11 >= 10) {
                byte[] bArr = this.f10677f;
                int i12 = 0;
                while (i12 < 10) {
                    int i13 = i11 + 1;
                    if (bArr[i11] >= 0) {
                        this.f10678g = i13;
                        return;
                    } else {
                        i12++;
                        i11 = i13;
                    }
                }
            }
            o0();
        }

        private void o0() throws IOException {
            int i10 = 0;
            while (i10 < 10) {
                if (V() < 0) {
                    i10++;
                } else {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private void p0(int i10) throws IOException {
            i0(i10);
            if ((i10 & 3) != 0) {
                throw InvalidProtocolBufferException.parseFailure();
            }
        }

        private void q0(int i10) throws IOException {
            i0(i10);
            if ((i10 & 7) != 0) {
                throw InvalidProtocolBufferException.parseFailure();
            }
        }

        public void A(List<String> list) throws IOException {
            e0(list, false);
        }

        public void B(List<Float> list) throws IOException {
            int i10;
            int i11;
            if (list instanceof y0) {
                y0 y0Var = (y0) list;
                int b10 = WireFormat.b(this.f10681j);
                if (b10 == 2) {
                    int f02 = f0();
                    p0(f02);
                    int i12 = this.f10678g + f02;
                    while (this.f10678g < i12) {
                        y0Var.q(Float.intBitsToFloat(Z()));
                    }
                } else if (b10 == 5) {
                    do {
                        y0Var.q(readFloat());
                        if (!U()) {
                            i11 = this.f10678g;
                        } else {
                            return;
                        }
                    } while (f0() == this.f10681j);
                    this.f10678g = i11;
                } else {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            } else {
                int b11 = WireFormat.b(this.f10681j);
                if (b11 == 2) {
                    int f03 = f0();
                    p0(f03);
                    int i13 = this.f10678g + f03;
                    while (this.f10678g < i13) {
                        list.add(Float.valueOf(Float.intBitsToFloat(Z())));
                    }
                } else if (b11 == 5) {
                    do {
                        list.add(Float.valueOf(readFloat()));
                        if (!U()) {
                            i10 = this.f10678g;
                        } else {
                            return;
                        }
                    } while (f0() == this.f10681j);
                    this.f10678g = i10;
                } else {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
        }

        public boolean D() throws IOException {
            int i10;
            int i11;
            if (U() || (i10 = this.f10681j) == this.f10682k) {
                return false;
            }
            int b10 = WireFormat.b(i10);
            if (b10 != 0) {
                if (b10 == 1) {
                    i11 = 8;
                } else if (b10 == 2) {
                    i11 = f0();
                } else if (b10 == 3) {
                    m0();
                    return true;
                } else if (b10 == 5) {
                    i11 = 4;
                } else {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                l0(i11);
                return true;
            }
            n0();
            return true;
        }

        public int E() throws IOException {
            k0(5);
            return Y();
        }

        public void F(List<ByteString> list) throws IOException {
            int i10;
            if (WireFormat.b(this.f10681j) == 2) {
                do {
                    list.add(n());
                    if (!U()) {
                        i10 = this.f10678g;
                    } else {
                        return;
                    }
                } while (f0() == this.f10681j);
                this.f10678g = i10;
                return;
            }
            throw InvalidProtocolBufferException.invalidWireType();
        }

        public void G(List<Double> list) throws IOException {
            int i10;
            int i11;
            if (list instanceof z) {
                z zVar = (z) list;
                int b10 = WireFormat.b(this.f10681j);
                if (b10 == 1) {
                    do {
                        zVar.P(readDouble());
                        if (!U()) {
                            i11 = this.f10678g;
                        } else {
                            return;
                        }
                    } while (f0() == this.f10681j);
                    this.f10678g = i11;
                } else if (b10 == 2) {
                    int f02 = f0();
                    q0(f02);
                    int i12 = this.f10678g + f02;
                    while (this.f10678g < i12) {
                        zVar.P(Double.longBitsToDouble(b0()));
                    }
                } else {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            } else {
                int b11 = WireFormat.b(this.f10681j);
                if (b11 == 1) {
                    do {
                        list.add(Double.valueOf(readDouble()));
                        if (!U()) {
                            i10 = this.f10678g;
                        } else {
                            return;
                        }
                    } while (f0() == this.f10681j);
                    this.f10678g = i10;
                } else if (b11 == 2) {
                    int f03 = f0();
                    q0(f03);
                    int i13 = this.f10678g + f03;
                    while (this.f10678g < i13) {
                        list.add(Double.valueOf(Double.longBitsToDouble(b0())));
                    }
                } else {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
        }

        public long H() throws IOException {
            k0(0);
            return g0();
        }

        public String I() throws IOException {
            return d0(true);
        }

        public <T> T J(w2<T> w2Var, o0 o0Var) throws IOException {
            k0(2);
            return c0(w2Var, o0Var);
        }

        public <T> void K(List<T> list, w2<T> w2Var, o0 o0Var) throws IOException {
            int i10;
            if (WireFormat.b(this.f10681j) == 2) {
                int i11 = this.f10681j;
                do {
                    list.add(c0(w2Var, o0Var));
                    if (!U()) {
                        i10 = this.f10678g;
                    } else {
                        return;
                    }
                } while (f0() == i11);
                this.f10678g = i10;
                return;
            }
            throw InvalidProtocolBufferException.invalidWireType();
        }

        public <T> T L(w2<T> w2Var, o0 o0Var) throws IOException {
            k0(3);
            return X(w2Var, o0Var);
        }

        public <T> T M(Class<T> cls, o0 o0Var) throws IOException {
            k0(2);
            return c0(q2.a().i(cls), o0Var);
        }

        public <T> void N(List<T> list, Class<T> cls, o0 o0Var) throws IOException {
            R(list, q2.a().i(cls), o0Var);
        }

        public <T> T O(Class<T> cls, o0 o0Var) throws IOException {
            k0(3);
            return X(q2.a().i(cls), o0Var);
        }

        public <T> void P(List<T> list, Class<T> cls, o0 o0Var) throws IOException {
            K(list, q2.a().i(cls), o0Var);
        }

        /* JADX WARNING: Can't wrap try/catch for region: R(3:19|20|(2:22|35)(3:30|23|24)) */
        /* JADX WARNING: Code restructure failed: missing block: B:21:0x0052, code lost:
            if (D() != false) goto L_0x0054;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:24:0x005a, code lost:
            throw new androidx.datastore.preferences.protobuf.InvalidProtocolBufferException("Unable to parse map entry.");
         */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x004e */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public <K, V> void Q(java.util.Map<K, V> r8, androidx.datastore.preferences.protobuf.s1.b<K, V> r9, androidx.datastore.preferences.protobuf.o0 r10) throws java.io.IOException {
            /*
                r7 = this;
                r0 = 2
                r7.k0(r0)
                int r1 = r7.f0()
                r7.i0(r1)
                int r2 = r7.f10680i
                int r3 = r7.f10678g
                int r3 = r3 + r1
                r7.f10680i = r3
                K r1 = r9.f10789b     // Catch:{ all -> 0x005b }
                V r3 = r9.f10791d     // Catch:{ all -> 0x005b }
            L_0x0016:
                int r4 = r7.z()     // Catch:{ all -> 0x005b }
                r5 = 2147483647(0x7fffffff, float:NaN)
                if (r4 != r5) goto L_0x0025
                r8.put(r1, r3)     // Catch:{ all -> 0x005b }
                r7.f10680i = r2
                return
            L_0x0025:
                r5 = 1
                java.lang.String r6 = "Unable to parse map entry."
                if (r4 == r5) goto L_0x0046
                if (r4 == r0) goto L_0x0039
                boolean r4 = r7.D()     // Catch:{ InvalidWireTypeException -> 0x004e }
                if (r4 == 0) goto L_0x0033
                goto L_0x0016
            L_0x0033:
                androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r4 = new androidx.datastore.preferences.protobuf.InvalidProtocolBufferException     // Catch:{ InvalidWireTypeException -> 0x004e }
                r4.<init>((java.lang.String) r6)     // Catch:{ InvalidWireTypeException -> 0x004e }
                throw r4     // Catch:{ InvalidWireTypeException -> 0x004e }
            L_0x0039:
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r4 = r9.f10790c     // Catch:{ InvalidWireTypeException -> 0x004e }
                V r5 = r9.f10791d     // Catch:{ InvalidWireTypeException -> 0x004e }
                java.lang.Class r5 = r5.getClass()     // Catch:{ InvalidWireTypeException -> 0x004e }
                java.lang.Object r3 = r7.W(r4, r5, r10)     // Catch:{ InvalidWireTypeException -> 0x004e }
                goto L_0x0016
            L_0x0046:
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r4 = r9.f10788a     // Catch:{ InvalidWireTypeException -> 0x004e }
                r5 = 0
                java.lang.Object r1 = r7.W(r4, r5, r5)     // Catch:{ InvalidWireTypeException -> 0x004e }
                goto L_0x0016
            L_0x004e:
                boolean r4 = r7.D()     // Catch:{ all -> 0x005b }
                if (r4 == 0) goto L_0x0055
                goto L_0x0016
            L_0x0055:
                androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r8 = new androidx.datastore.preferences.protobuf.InvalidProtocolBufferException     // Catch:{ all -> 0x005b }
                r8.<init>((java.lang.String) r6)     // Catch:{ all -> 0x005b }
                throw r8     // Catch:{ all -> 0x005b }
            L_0x005b:
                r8 = move-exception
                r7.f10680i = r2
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.m.b.Q(java.util.Map, androidx.datastore.preferences.protobuf.s1$b, androidx.datastore.preferences.protobuf.o0):void");
        }

        public <T> void R(List<T> list, w2<T> w2Var, o0 o0Var) throws IOException {
            int i10;
            if (WireFormat.b(this.f10681j) == 3) {
                int i11 = this.f10681j;
                do {
                    list.add(X(w2Var, o0Var));
                    if (!U()) {
                        i10 = this.f10678g;
                    } else {
                        return;
                    }
                } while (f0() == i11);
                this.f10678g = i10;
                return;
            }
            throw InvalidProtocolBufferException.invalidWireType();
        }

        public int S() {
            return this.f10678g - this.f10679h;
        }

        public long a() throws IOException {
            k0(1);
            return a0();
        }

        public void b(List<Integer> list) throws IOException {
            int i10;
            int i11;
            if (list instanceof g1) {
                g1 g1Var = (g1) list;
                int b10 = WireFormat.b(this.f10681j);
                if (b10 == 2) {
                    int f02 = f0();
                    p0(f02);
                    int i12 = this.f10678g + f02;
                    while (this.f10678g < i12) {
                        g1Var.I(Z());
                    }
                } else if (b10 == 5) {
                    do {
                        g1Var.I(E());
                        if (!U()) {
                            i11 = this.f10678g;
                        } else {
                            return;
                        }
                    } while (f0() == this.f10681j);
                    this.f10678g = i11;
                } else {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            } else {
                int b11 = WireFormat.b(this.f10681j);
                if (b11 == 2) {
                    int f03 = f0();
                    p0(f03);
                    int i13 = this.f10678g + f03;
                    while (this.f10678g < i13) {
                        list.add(Integer.valueOf(Z()));
                    }
                } else if (b11 == 5) {
                    do {
                        list.add(Integer.valueOf(E()));
                        if (!U()) {
                            i10 = this.f10678g;
                        } else {
                            return;
                        }
                    } while (f0() == this.f10681j);
                    this.f10678g = i10;
                } else {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
        }

        public void c(List<Long> list) throws IOException {
            int i10;
            int i11;
            if (list instanceof q1) {
                q1 q1Var = (q1) list;
                int b10 = WireFormat.b(this.f10681j);
                if (b10 == 0) {
                    do {
                        q1Var.M(x());
                        if (!U()) {
                            i11 = this.f10678g;
                        } else {
                            return;
                        }
                    } while (f0() == this.f10681j);
                    this.f10678g = i11;
                } else if (b10 == 2) {
                    int f02 = this.f10678g + f0();
                    while (this.f10678g < f02) {
                        q1Var.M(w.c(g0()));
                    }
                } else {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            } else {
                int b11 = WireFormat.b(this.f10681j);
                if (b11 == 0) {
                    do {
                        list.add(Long.valueOf(x()));
                        if (!U()) {
                            i10 = this.f10678g;
                        } else {
                            return;
                        }
                    } while (f0() == this.f10681j);
                    this.f10678g = i10;
                } else if (b11 == 2) {
                    int f03 = this.f10678g + f0();
                    while (this.f10678g < f03) {
                        list.add(Long.valueOf(w.c(g0())));
                    }
                } else {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
        }

        public boolean d() throws IOException {
            k0(0);
            return f0() != 0;
        }

        public String d0(boolean z10) throws IOException {
            k0(2);
            int f02 = f0();
            if (f02 == 0) {
                return "";
            }
            i0(f02);
            if (z10) {
                byte[] bArr = this.f10677f;
                int i10 = this.f10678g;
                if (!Utf8.u(bArr, i10, i10 + f02)) {
                    throw InvalidProtocolBufferException.invalidUtf8();
                }
            }
            String str = new String(this.f10677f, this.f10678g, f02, h1.f10605a);
            this.f10678g += f02;
            return str;
        }

        public long e() throws IOException {
            k0(1);
            return a0();
        }

        public void e0(List<String> list, boolean z10) throws IOException {
            int i10;
            int i11;
            if (WireFormat.b(this.f10681j) != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            } else if (!(list instanceof m1) || z10) {
                do {
                    list.add(d0(z10));
                    if (!U()) {
                        i10 = this.f10678g;
                    } else {
                        return;
                    }
                } while (f0() == this.f10681j);
                this.f10678g = i10;
            } else {
                m1 m1Var = (m1) list;
                do {
                    m1Var.z2(n());
                    if (!U()) {
                        i11 = this.f10678g;
                    } else {
                        return;
                    }
                } while (f0() == this.f10681j);
                this.f10678g = i11;
            }
        }

        public void f(List<Long> list) throws IOException {
            int i10;
            int i11;
            int i12;
            if (list instanceof q1) {
                q1 q1Var = (q1) list;
                int b10 = WireFormat.b(this.f10681j);
                if (b10 == 0) {
                    do {
                        q1Var.M(r());
                        if (!U()) {
                            i12 = this.f10678g;
                        } else {
                            return;
                        }
                    } while (f0() == this.f10681j);
                    this.f10678g = i12;
                    return;
                } else if (b10 == 2) {
                    i10 = this.f10678g + f0();
                    while (this.f10678g < i10) {
                        q1Var.M(g0());
                    }
                } else {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            } else {
                int b11 = WireFormat.b(this.f10681j);
                if (b11 == 0) {
                    do {
                        list.add(Long.valueOf(r()));
                        if (!U()) {
                            i11 = this.f10678g;
                        } else {
                            return;
                        }
                    } while (f0() == this.f10681j);
                    this.f10678g = i11;
                    return;
                } else if (b11 == 2) {
                    i10 = this.f10678g + f0();
                    while (this.f10678g < i10) {
                        list.add(Long.valueOf(g0()));
                    }
                } else {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
            j0(i10);
        }

        public int g() throws IOException {
            k0(0);
            return f0();
        }

        public long g0() throws IOException {
            long j10;
            int i10;
            long j11;
            long j12;
            byte b10;
            int i11 = this.f10678g;
            int i12 = this.f10680i;
            if (i12 != i11) {
                byte[] bArr = this.f10677f;
                int i13 = i11 + 1;
                byte b11 = bArr[i11];
                if (b11 >= 0) {
                    this.f10678g = i13;
                    return (long) b11;
                } else if (i12 - i13 < 9) {
                    return h0();
                } else {
                    int i14 = i13 + 1;
                    byte b12 = b11 ^ (bArr[i13] << 7);
                    if (b12 < 0) {
                        b10 = b12 ^ Byte.MIN_VALUE;
                    } else {
                        int i15 = i14 + 1;
                        byte b13 = b12 ^ (bArr[i14] << BinaryMemcacheOpcodes.APPEND);
                        if (b13 >= 0) {
                            i10 = i15;
                            j10 = (long) (b13 ^ 16256);
                        } else {
                            i14 = i15 + 1;
                            byte b14 = b13 ^ (bArr[i15] << BinaryMemcacheOpcodes.INCREMENTQ);
                            if (b14 < 0) {
                                b10 = b14 ^ -2080896;
                            } else {
                                long j13 = (long) b14;
                                int i16 = i14 + 1;
                                long j14 = j13 ^ (((long) bArr[i14]) << 28);
                                if (j14 >= 0) {
                                    j12 = 266354560;
                                } else {
                                    int i17 = i16 + 1;
                                    long j15 = j14 ^ (((long) bArr[i16]) << 35);
                                    if (j15 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        i16 = i17 + 1;
                                        j14 = j15 ^ (((long) bArr[i17]) << 42);
                                        if (j14 >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            i17 = i16 + 1;
                                            j15 = j14 ^ (((long) bArr[i16]) << 49);
                                            if (j15 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                int i18 = i17 + 1;
                                                long j16 = (j15 ^ (((long) bArr[i17]) << 56)) ^ 71499008037633920L;
                                                if (j16 < 0) {
                                                    i10 = i18 + 1;
                                                    if (((long) bArr[i18]) < 0) {
                                                        throw InvalidProtocolBufferException.malformedVarint();
                                                    }
                                                } else {
                                                    i10 = i18;
                                                }
                                                j10 = j16;
                                            }
                                        }
                                    }
                                    j10 = j15 ^ j11;
                                }
                                j10 = j14 ^ j12;
                                i10 = i16;
                            }
                        }
                        this.f10678g = i10;
                        return j10;
                    }
                    j10 = (long) b10;
                    this.f10678g = i10;
                    return j10;
                }
            } else {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
        }

        public int getTag() {
            return this.f10681j;
        }

        public void h(List<Long> list) throws IOException {
            int i10;
            int i11;
            int i12;
            if (list instanceof q1) {
                q1 q1Var = (q1) list;
                int b10 = WireFormat.b(this.f10681j);
                if (b10 == 0) {
                    do {
                        q1Var.M(H());
                        if (!U()) {
                            i12 = this.f10678g;
                        } else {
                            return;
                        }
                    } while (f0() == this.f10681j);
                    this.f10678g = i12;
                    return;
                } else if (b10 == 2) {
                    i10 = this.f10678g + f0();
                    while (this.f10678g < i10) {
                        q1Var.M(g0());
                    }
                } else {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            } else {
                int b11 = WireFormat.b(this.f10681j);
                if (b11 == 0) {
                    do {
                        list.add(Long.valueOf(H()));
                        if (!U()) {
                            i11 = this.f10678g;
                        } else {
                            return;
                        }
                    } while (f0() == this.f10681j);
                    this.f10678g = i11;
                    return;
                } else if (b11 == 2) {
                    i10 = this.f10678g + f0();
                    while (this.f10678g < i10) {
                        list.add(Long.valueOf(g0()));
                    }
                } else {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
            j0(i10);
        }

        public void i(List<Integer> list) throws IOException {
            int i10;
            int i11;
            if (list instanceof g1) {
                g1 g1Var = (g1) list;
                int b10 = WireFormat.b(this.f10681j);
                if (b10 == 0) {
                    do {
                        g1Var.I(j());
                        if (!U()) {
                            i11 = this.f10678g;
                        } else {
                            return;
                        }
                    } while (f0() == this.f10681j);
                    this.f10678g = i11;
                } else if (b10 == 2) {
                    int f02 = this.f10678g + f0();
                    while (this.f10678g < f02) {
                        g1Var.I(f0());
                    }
                } else {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            } else {
                int b11 = WireFormat.b(this.f10681j);
                if (b11 == 0) {
                    do {
                        list.add(Integer.valueOf(j()));
                        if (!U()) {
                            i10 = this.f10678g;
                        } else {
                            return;
                        }
                    } while (f0() == this.f10681j);
                    this.f10678g = i10;
                } else if (b11 == 2) {
                    int f03 = this.f10678g + f0();
                    while (this.f10678g < f03) {
                        list.add(Integer.valueOf(f0()));
                    }
                } else {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
        }

        public int j() throws IOException {
            k0(0);
            return f0();
        }

        public int k() throws IOException {
            k0(0);
            return w.b(f0());
        }

        public void l(List<Boolean> list) throws IOException {
            int i10;
            int i11;
            int i12;
            if (list instanceof q) {
                q qVar = (q) list;
                int b10 = WireFormat.b(this.f10681j);
                if (b10 == 0) {
                    do {
                        qVar.z(d());
                        if (!U()) {
                            i12 = this.f10678g;
                        } else {
                            return;
                        }
                    } while (f0() == this.f10681j);
                    this.f10678g = i12;
                    return;
                } else if (b10 == 2) {
                    i10 = this.f10678g + f0();
                    while (this.f10678g < i10) {
                        qVar.z(f0() != 0);
                    }
                } else {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            } else {
                int b11 = WireFormat.b(this.f10681j);
                if (b11 == 0) {
                    do {
                        list.add(Boolean.valueOf(d()));
                        if (!U()) {
                            i11 = this.f10678g;
                        } else {
                            return;
                        }
                    } while (f0() == this.f10681j);
                    this.f10678g = i11;
                    return;
                } else if (b11 == 2) {
                    i10 = this.f10678g + f0();
                    while (this.f10678g < i10) {
                        list.add(Boolean.valueOf(f0() != 0));
                    }
                } else {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
            j0(i10);
        }

        public void m(List<String> list) throws IOException {
            e0(list, true);
        }

        public ByteString n() throws IOException {
            k0(2);
            int f02 = f0();
            if (f02 == 0) {
                return ByteString.EMPTY;
            }
            i0(f02);
            ByteString wrap = this.f10676e ? ByteString.wrap(this.f10677f, this.f10678g, f02) : ByteString.copyFrom(this.f10677f, this.f10678g, f02);
            this.f10678g += f02;
            return wrap;
        }

        public int o() throws IOException {
            k0(0);
            return f0();
        }

        public void p(List<Long> list) throws IOException {
            int i10;
            int i11;
            if (list instanceof q1) {
                q1 q1Var = (q1) list;
                int b10 = WireFormat.b(this.f10681j);
                if (b10 == 1) {
                    do {
                        q1Var.M(a());
                        if (!U()) {
                            i11 = this.f10678g;
                        } else {
                            return;
                        }
                    } while (f0() == this.f10681j);
                    this.f10678g = i11;
                } else if (b10 == 2) {
                    int f02 = f0();
                    q0(f02);
                    int i12 = this.f10678g + f02;
                    while (this.f10678g < i12) {
                        q1Var.M(b0());
                    }
                } else {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            } else {
                int b11 = WireFormat.b(this.f10681j);
                if (b11 == 1) {
                    do {
                        list.add(Long.valueOf(a()));
                        if (!U()) {
                            i10 = this.f10678g;
                        } else {
                            return;
                        }
                    } while (f0() == this.f10681j);
                    this.f10678g = i10;
                } else if (b11 == 2) {
                    int f03 = f0();
                    q0(f03);
                    int i13 = this.f10678g + f03;
                    while (this.f10678g < i13) {
                        list.add(Long.valueOf(b0()));
                    }
                } else {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
        }

        public void q(List<Integer> list) throws IOException {
            int i10;
            int i11;
            if (list instanceof g1) {
                g1 g1Var = (g1) list;
                int b10 = WireFormat.b(this.f10681j);
                if (b10 == 0) {
                    do {
                        g1Var.I(k());
                        if (!U()) {
                            i11 = this.f10678g;
                        } else {
                            return;
                        }
                    } while (f0() == this.f10681j);
                    this.f10678g = i11;
                } else if (b10 == 2) {
                    int f02 = this.f10678g + f0();
                    while (this.f10678g < f02) {
                        g1Var.I(w.b(f0()));
                    }
                } else {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            } else {
                int b11 = WireFormat.b(this.f10681j);
                if (b11 == 0) {
                    do {
                        list.add(Integer.valueOf(k()));
                        if (!U()) {
                            i10 = this.f10678g;
                        } else {
                            return;
                        }
                    } while (f0() == this.f10681j);
                    this.f10678g = i10;
                } else if (b11 == 2) {
                    int f03 = this.f10678g + f0();
                    while (this.f10678g < f03) {
                        list.add(Integer.valueOf(w.b(f0())));
                    }
                } else {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
        }

        public long r() throws IOException {
            k0(0);
            return g0();
        }

        public double readDouble() throws IOException {
            k0(1);
            return Double.longBitsToDouble(a0());
        }

        public float readFloat() throws IOException {
            k0(5);
            return Float.intBitsToFloat(Y());
        }

        public void s(List<Integer> list) throws IOException {
            int i10;
            int i11;
            if (list instanceof g1) {
                g1 g1Var = (g1) list;
                int b10 = WireFormat.b(this.f10681j);
                if (b10 == 0) {
                    do {
                        g1Var.I(g());
                        if (!U()) {
                            i11 = this.f10678g;
                        } else {
                            return;
                        }
                    } while (f0() == this.f10681j);
                    this.f10678g = i11;
                } else if (b10 == 2) {
                    int f02 = this.f10678g + f0();
                    while (this.f10678g < f02) {
                        g1Var.I(f0());
                    }
                } else {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            } else {
                int b11 = WireFormat.b(this.f10681j);
                if (b11 == 0) {
                    do {
                        list.add(Integer.valueOf(g()));
                        if (!U()) {
                            i10 = this.f10678g;
                        } else {
                            return;
                        }
                    } while (f0() == this.f10681j);
                    this.f10678g = i10;
                } else if (b11 == 2) {
                    int f03 = this.f10678g + f0();
                    while (this.f10678g < f03) {
                        list.add(Integer.valueOf(f0()));
                    }
                } else {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
        }

        public int t() throws IOException {
            k0(5);
            return Y();
        }

        public void u(List<Long> list) throws IOException {
            int i10;
            int i11;
            if (list instanceof q1) {
                q1 q1Var = (q1) list;
                int b10 = WireFormat.b(this.f10681j);
                if (b10 == 1) {
                    do {
                        q1Var.M(e());
                        if (!U()) {
                            i11 = this.f10678g;
                        } else {
                            return;
                        }
                    } while (f0() == this.f10681j);
                    this.f10678g = i11;
                } else if (b10 == 2) {
                    int f02 = f0();
                    q0(f02);
                    int i12 = this.f10678g + f02;
                    while (this.f10678g < i12) {
                        q1Var.M(b0());
                    }
                } else {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            } else {
                int b11 = WireFormat.b(this.f10681j);
                if (b11 == 1) {
                    do {
                        list.add(Long.valueOf(e()));
                        if (!U()) {
                            i10 = this.f10678g;
                        } else {
                            return;
                        }
                    } while (f0() == this.f10681j);
                    this.f10678g = i10;
                } else if (b11 == 2) {
                    int f03 = f0();
                    q0(f03);
                    int i13 = this.f10678g + f03;
                    while (this.f10678g < i13) {
                        list.add(Long.valueOf(b0()));
                    }
                } else {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
        }

        public void v(List<Integer> list) throws IOException {
            int i10;
            int i11;
            int i12;
            if (list instanceof g1) {
                g1 g1Var = (g1) list;
                int b10 = WireFormat.b(this.f10681j);
                if (b10 == 0) {
                    do {
                        g1Var.I(o());
                        if (!U()) {
                            i12 = this.f10678g;
                        } else {
                            return;
                        }
                    } while (f0() == this.f10681j);
                    this.f10678g = i12;
                    return;
                } else if (b10 == 2) {
                    i10 = this.f10678g + f0();
                    while (this.f10678g < i10) {
                        g1Var.I(f0());
                    }
                } else {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            } else {
                int b11 = WireFormat.b(this.f10681j);
                if (b11 == 0) {
                    do {
                        list.add(Integer.valueOf(o()));
                        if (!U()) {
                            i11 = this.f10678g;
                        } else {
                            return;
                        }
                    } while (f0() == this.f10681j);
                    this.f10678g = i11;
                    return;
                } else if (b11 == 2) {
                    i10 = this.f10678g + f0();
                    while (this.f10678g < i10) {
                        list.add(Integer.valueOf(f0()));
                    }
                } else {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
            j0(i10);
        }

        public void w(List<Integer> list) throws IOException {
            int i10;
            int i11;
            if (list instanceof g1) {
                g1 g1Var = (g1) list;
                int b10 = WireFormat.b(this.f10681j);
                if (b10 == 2) {
                    int f02 = f0();
                    p0(f02);
                    int i12 = this.f10678g + f02;
                    while (this.f10678g < i12) {
                        g1Var.I(Z());
                    }
                } else if (b10 == 5) {
                    do {
                        g1Var.I(t());
                        if (!U()) {
                            i11 = this.f10678g;
                        } else {
                            return;
                        }
                    } while (f0() == this.f10681j);
                    this.f10678g = i11;
                } else {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            } else {
                int b11 = WireFormat.b(this.f10681j);
                if (b11 == 2) {
                    int f03 = f0();
                    p0(f03);
                    int i13 = this.f10678g + f03;
                    while (this.f10678g < i13) {
                        list.add(Integer.valueOf(Z()));
                    }
                } else if (b11 == 5) {
                    do {
                        list.add(Integer.valueOf(t()));
                        if (!U()) {
                            i10 = this.f10678g;
                        } else {
                            return;
                        }
                    } while (f0() == this.f10681j);
                    this.f10678g = i10;
                } else {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
        }

        public long x() throws IOException {
            k0(0);
            return w.c(g0());
        }

        public String y() throws IOException {
            return d0(false);
        }

        public int z() throws IOException {
            if (U()) {
                return Integer.MAX_VALUE;
            }
            int f02 = f0();
            this.f10681j = f02;
            if (f02 == this.f10682k) {
                return Integer.MAX_VALUE;
            }
            return WireFormat.a(f02);
        }
    }

    private m() {
    }

    /* synthetic */ m(a aVar) {
        this();
    }

    public static m T(ByteBuffer byteBuffer, boolean z10) {
        if (byteBuffer.hasArray()) {
            return new b(byteBuffer, z10);
        }
        throw new IllegalArgumentException("Direct buffers not yet supported");
    }

    public boolean C() {
        return false;
    }

    public abstract int S();
}
