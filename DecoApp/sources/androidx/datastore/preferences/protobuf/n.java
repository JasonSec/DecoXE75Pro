package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.Utf8;
import androidx.datastore.preferences.protobuf.WireFormat;
import androidx.datastore.preferences.protobuf.Writer;
import androidx.datastore.preferences.protobuf.h1;
import androidx.datastore.preferences.protobuf.s1;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import org.apache.commons.net.nntp.h;

abstract class n extends t implements Writer {

    /* renamed from: e  reason: collision with root package name */
    public static final int f10684e = 4096;

    /* renamed from: f  reason: collision with root package name */
    private static final int f10685f = 1;

    /* renamed from: g  reason: collision with root package name */
    private static final int f10686g = 2;

    /* renamed from: a  reason: collision with root package name */
    private final r f10687a;

    /* renamed from: b  reason: collision with root package name */
    private final int f10688b;

    /* renamed from: c  reason: collision with root package name */
    final ArrayDeque<d> f10689c;

    /* renamed from: d  reason: collision with root package name */
    int f10690d;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10691a;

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
                f10691a = r0
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.BOOL     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f10691a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.FIXED32     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f10691a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.FIXED64     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f10691a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.INT32     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f10691a     // Catch:{ NoSuchFieldError -> 0x003e }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.INT64     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f10691a     // Catch:{ NoSuchFieldError -> 0x0049 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.SFIXED32     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f10691a     // Catch:{ NoSuchFieldError -> 0x0054 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.SFIXED64     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f10691a     // Catch:{ NoSuchFieldError -> 0x0060 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.SINT32     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f10691a     // Catch:{ NoSuchFieldError -> 0x006c }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.SINT64     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f10691a     // Catch:{ NoSuchFieldError -> 0x0078 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.STRING     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f10691a     // Catch:{ NoSuchFieldError -> 0x0084 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.UINT32     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r0 = f10691a     // Catch:{ NoSuchFieldError -> 0x0090 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.UINT64     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                int[] r0 = f10691a     // Catch:{ NoSuchFieldError -> 0x009c }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.FLOAT     // Catch:{ NoSuchFieldError -> 0x009c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                int[] r0 = f10691a     // Catch:{ NoSuchFieldError -> 0x00a8 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.DOUBLE     // Catch:{ NoSuchFieldError -> 0x00a8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a8 }
                r2 = 14
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00a8 }
            L_0x00a8:
                int[] r0 = f10691a     // Catch:{ NoSuchFieldError -> 0x00b4 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.MESSAGE     // Catch:{ NoSuchFieldError -> 0x00b4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b4 }
                r2 = 15
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00b4 }
            L_0x00b4:
                int[] r0 = f10691a     // Catch:{ NoSuchFieldError -> 0x00c0 }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.BYTES     // Catch:{ NoSuchFieldError -> 0x00c0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c0 }
                r2 = 16
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00c0 }
            L_0x00c0:
                int[] r0 = f10691a     // Catch:{ NoSuchFieldError -> 0x00cc }
                androidx.datastore.preferences.protobuf.WireFormat$FieldType r1 = androidx.datastore.preferences.protobuf.WireFormat.FieldType.ENUM     // Catch:{ NoSuchFieldError -> 0x00cc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00cc }
                r2 = 17
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00cc }
            L_0x00cc:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.n.a.<clinit>():void");
        }
    }

    private static final class b extends n {

        /* renamed from: h  reason: collision with root package name */
        private ByteBuffer f10692h;

        /* renamed from: i  reason: collision with root package name */
        private int f10693i;

        /* renamed from: j  reason: collision with root package name */
        private int f10694j;

        b(r rVar, int i10) {
            super(rVar, i10, (a) null);
            Z0();
        }

        private int Y0() {
            return this.f10693i - this.f10694j;
        }

        private void Z0() {
            b1(f0());
        }

        private void a1(int i10) {
            b1(g0(i10));
        }

        private void b1(d dVar) {
            if (dVar.d()) {
                ByteBuffer f10 = dVar.f();
                if (f10.isDirect()) {
                    b0();
                    this.f10689c.addFirst(dVar);
                    this.f10692h = f10;
                    f10.limit(f10.capacity());
                    this.f10692h.position(0);
                    this.f10692h.order(ByteOrder.LITTLE_ENDIAN);
                    int limit = this.f10692h.limit() - 1;
                    this.f10693i = limit;
                    this.f10694j = limit;
                    return;
                }
                throw new RuntimeException("Allocator returned non-direct buffer");
            }
            throw new RuntimeException("Allocated buffer does not have NIO buffer");
        }

        private int c1() {
            return this.f10694j + 1;
        }

        private void d1(int i10) {
            ByteBuffer byteBuffer = this.f10692h;
            int i11 = this.f10694j;
            this.f10694j = i11 - 1;
            byteBuffer.put(i11, (byte) (i10 >>> 28));
            int i12 = this.f10694j - 4;
            this.f10694j = i12;
            this.f10692h.putInt(i12 + 1, (i10 & 127) | 128 | ((((i10 >>> 21) & 127) | 128) << 24) | ((((i10 >>> 14) & 127) | 128) << 16) | ((((i10 >>> 7) & 127) | 128) << 8));
        }

        private void e1(int i10) {
            int i11 = this.f10694j - 4;
            this.f10694j = i11;
            this.f10692h.putInt(i11 + 1, (i10 & 127) | 128 | ((266338304 & i10) << 3) | (((2080768 & i10) | 2097152) << 2) | (((i10 & 16256) | 16384) << 1));
        }

        private void f1(int i10) {
            ByteBuffer byteBuffer = this.f10692h;
            int i11 = this.f10694j;
            this.f10694j = i11 - 1;
            byteBuffer.put(i11, (byte) i10);
        }

        private void g1(int i10) {
            int i11 = this.f10694j - 3;
            this.f10694j = i11;
            this.f10692h.putInt(i11, (((i10 & 127) | 128) << 8) | ((2080768 & i10) << 10) | (((i10 & 16256) | 16384) << 9));
        }

        private void h1(int i10) {
            int i11 = this.f10694j - 2;
            this.f10694j = i11;
            this.f10692h.putShort(i11 + 1, (short) ((i10 & 127) | 128 | ((i10 & 16256) << 1)));
        }

        private void i1(long j10) {
            int i10 = this.f10694j - 8;
            this.f10694j = i10;
            this.f10692h.putLong(i10 + 1, (j10 & 127) | 128 | ((71494644084506624L & j10) << 7) | (((558551906910208L & j10) | 562949953421312L) << 6) | (((4363686772736L & j10) | 4398046511104L) << 5) | (((34091302912L & j10) | 34359738368L) << 4) | (((266338304 & j10) | 268435456) << 3) | (((2080768 & j10) | 2097152) << 2) | (((16256 & j10) | 16384) << 1));
        }

        private void j1(long j10) {
            int i10 = this.f10694j - 8;
            this.f10694j = i10;
            this.f10692h.putLong(i10 + 1, (j10 & 127) | 128 | (((71494644084506624L & j10) | 72057594037927936L) << 7) | (((558551906910208L & j10) | 562949953421312L) << 6) | (((4363686772736L & j10) | 4398046511104L) << 5) | (((34091302912L & j10) | 34359738368L) << 4) | (((266338304 & j10) | 268435456) << 3) | (((2080768 & j10) | 2097152) << 2) | (((16256 & j10) | 16384) << 1));
        }

        private void k1(long j10) {
            int i10 = this.f10694j - 5;
            this.f10694j = i10;
            this.f10692h.putLong(i10 - 2, (((j10 & 127) | 128) << 24) | ((34091302912L & j10) << 28) | (((266338304 & j10) | 268435456) << 27) | (((2080768 & j10) | 2097152) << 26) | (((16256 & j10) | 16384) << 25));
        }

        private void l1(long j10) {
            e1((int) j10);
        }

        private void m1(long j10) {
            ByteBuffer byteBuffer = this.f10692h;
            int i10 = this.f10694j;
            this.f10694j = i10 - 1;
            byteBuffer.put(i10, (byte) ((int) (j10 >>> 56)));
            j1(j10 & 72057594037927935L);
        }

        private void n1(long j10) {
            f1((int) j10);
        }

        private void o1(long j10) {
            int i10 = this.f10694j - 7;
            this.f10694j = i10;
            this.f10692h.putLong(i10, (((j10 & 127) | 128) << 8) | ((558551906910208L & j10) << 14) | (((4363686772736L & j10) | 4398046511104L) << 13) | (((34091302912L & j10) | 34359738368L) << 12) | (((266338304 & j10) | 268435456) << 11) | (((2080768 & j10) | 2097152) << 10) | (((16256 & j10) | 16384) << 9));
        }

        private void p1(long j10) {
            int i10 = this.f10694j - 6;
            this.f10694j = i10;
            this.f10692h.putLong(i10 - 1, (((j10 & 127) | 128) << 16) | ((4363686772736L & j10) << 21) | (((34091302912L & j10) | 34359738368L) << 20) | (((266338304 & j10) | 268435456) << 19) | (((2080768 & j10) | 2097152) << 18) | (((16256 & j10) | 16384) << 17));
        }

        private void q1(long j10) {
            ByteBuffer byteBuffer = this.f10692h;
            int i10 = this.f10694j;
            this.f10694j = i10 - 1;
            byteBuffer.put(i10, (byte) ((int) (j10 >>> 63)));
            ByteBuffer byteBuffer2 = this.f10692h;
            int i11 = this.f10694j;
            this.f10694j = i11 - 1;
            byteBuffer2.put(i11, (byte) ((int) (((j10 >>> 56) & 127) | 128)));
            j1(j10 & 72057594037927935L);
        }

        private void r1(long j10) {
            g1((int) j10);
        }

        private void s1(long j10) {
            h1((int) j10);
        }

        public void A(int i10) {
            R0(i10, 3);
        }

        /* access modifiers changed from: package-private */
        public void A0(long j10) {
            int i10 = this.f10694j - 8;
            this.f10694j = i10;
            this.f10692h.putLong(i10 + 1, j10);
        }

        public void E(int i10, Object obj) throws IOException {
            R0(i10, 4);
            q2.a().k(obj, this);
            R0(i10, 3);
        }

        /* access modifiers changed from: package-private */
        public void F0(int i10) {
            if (i10 >= 0) {
                W0(i10);
            } else {
                X0((long) i10);
            }
        }

        public void G(int i10) {
            R0(i10, 4);
        }

        /* access modifiers changed from: package-private */
        public void K0(int i10) {
            W0(CodedOutputStream.c1(i10));
        }

        public void L(int i10, int i11) {
            r0(10);
            K0(i11);
            R0(i10, 0);
        }

        /* access modifiers changed from: package-private */
        public void N0(long j10) {
            X0(CodedOutputStream.d1(j10));
        }

        public void O(int i10, ByteString byteString) {
            try {
                byteString.writeToReverse(this);
                r0(10);
                W0(byteString.size());
                R0(i10, 2);
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        }

        public void P(int i10, Object obj, w2 w2Var) throws IOException {
            int c02 = c0();
            w2Var.g(obj, this);
            r0(10);
            W0(c0() - c02);
            R0(i10, 2);
        }

        /* access modifiers changed from: package-private */
        public void Q0(String str) {
            int i10;
            ByteBuffer byteBuffer;
            int i11;
            int i12;
            int i13;
            int i14;
            char charAt;
            r0(str.length());
            int length = str.length() - 1;
            this.f10694j -= length;
            while (length >= 0 && (charAt = str.charAt(length)) < 128) {
                this.f10692h.put(this.f10694j + length, (byte) charAt);
                length--;
            }
            if (length == -1) {
                this.f10694j--;
                return;
            }
            this.f10694j += length;
            while (length >= 0) {
                char charAt2 = str.charAt(length);
                if (charAt2 >= 128 || (i14 = this.f10694j) < 0) {
                    if (charAt2 < 2048 && (i13 = this.f10694j) > 0) {
                        ByteBuffer byteBuffer2 = this.f10692h;
                        this.f10694j = i13 - 1;
                        byteBuffer2.put(i13, (byte) ((charAt2 & '?') | 128));
                        byteBuffer = this.f10692h;
                        i10 = this.f10694j;
                        this.f10694j = i10 - 1;
                        i11 = (charAt2 >>> 6) | 960;
                    } else if ((charAt2 < 55296 || 57343 < charAt2) && (i12 = this.f10694j) > 1) {
                        ByteBuffer byteBuffer3 = this.f10692h;
                        this.f10694j = i12 - 1;
                        byteBuffer3.put(i12, (byte) ((charAt2 & '?') | 128));
                        ByteBuffer byteBuffer4 = this.f10692h;
                        int i15 = this.f10694j;
                        this.f10694j = i15 - 1;
                        byteBuffer4.put(i15, (byte) (((charAt2 >>> 6) & 63) | 128));
                        byteBuffer = this.f10692h;
                        i10 = this.f10694j;
                        this.f10694j = i10 - 1;
                        i11 = (charAt2 >>> 12) | h.G;
                    } else if (this.f10694j > 2) {
                        if (length != 0) {
                            char charAt3 = str.charAt(length - 1);
                            if (Character.isSurrogatePair(charAt3, charAt2)) {
                                length--;
                                int codePoint = Character.toCodePoint(charAt3, charAt2);
                                ByteBuffer byteBuffer5 = this.f10692h;
                                int i16 = this.f10694j;
                                this.f10694j = i16 - 1;
                                byteBuffer5.put(i16, (byte) ((codePoint & 63) | 128));
                                ByteBuffer byteBuffer6 = this.f10692h;
                                int i17 = this.f10694j;
                                this.f10694j = i17 - 1;
                                byteBuffer6.put(i17, (byte) (((codePoint >>> 6) & 63) | 128));
                                ByteBuffer byteBuffer7 = this.f10692h;
                                int i18 = this.f10694j;
                                this.f10694j = i18 - 1;
                                byteBuffer7.put(i18, (byte) (((codePoint >>> 12) & 63) | 128));
                                byteBuffer = this.f10692h;
                                i10 = this.f10694j;
                                this.f10694j = i10 - 1;
                                i11 = (codePoint >>> 18) | 240;
                            }
                        }
                        throw new Utf8.UnpairedSurrogateException(length - 1, length);
                    } else {
                        r0(length);
                        length++;
                    }
                    byteBuffer.put(i10, (byte) i11);
                } else {
                    ByteBuffer byteBuffer8 = this.f10692h;
                    this.f10694j = i14 - 1;
                    byteBuffer8.put(i14, (byte) charAt2);
                }
                length--;
            }
        }

        public void R(int i10, Object obj, w2 w2Var) throws IOException {
            R0(i10, 4);
            w2Var.g(obj, this);
            R0(i10, 3);
        }

        /* access modifiers changed from: package-private */
        public void R0(int i10, int i11) {
            W0(WireFormat.c(i10, i11));
        }

        public void T(byte b10) {
            ByteBuffer byteBuffer = this.f10692h;
            int i10 = this.f10694j;
            this.f10694j = i10 - 1;
            byteBuffer.put(i10, b10);
        }

        public void U(ByteBuffer byteBuffer) {
            int remaining = byteBuffer.remaining();
            if (c1() < remaining) {
                a1(remaining);
            }
            int i10 = this.f10694j - remaining;
            this.f10694j = i10;
            this.f10692h.position(i10 + 1);
            this.f10692h.put(byteBuffer);
        }

        public void V(byte[] bArr, int i10, int i11) {
            if (c1() < i11) {
                a1(i11);
            }
            int i12 = this.f10694j - i11;
            this.f10694j = i12;
            this.f10692h.position(i12 + 1);
            this.f10692h.put(bArr, i10, i11);
        }

        public void W(ByteBuffer byteBuffer) {
            int remaining = byteBuffer.remaining();
            if (c1() < remaining) {
                this.f10690d += remaining;
                this.f10689c.addFirst(d.j(byteBuffer));
                Z0();
                return;
            }
            int i10 = this.f10694j - remaining;
            this.f10694j = i10;
            this.f10692h.position(i10 + 1);
            this.f10692h.put(byteBuffer);
        }

        /* access modifiers changed from: package-private */
        public void W0(int i10) {
            if ((i10 & -128) == 0) {
                f1(i10);
            } else if ((i10 & -16384) == 0) {
                h1(i10);
            } else if ((-2097152 & i10) == 0) {
                g1(i10);
            } else if ((-268435456 & i10) == 0) {
                e1(i10);
            } else {
                d1(i10);
            }
        }

        public void X(byte[] bArr, int i10, int i11) {
            if (c1() < i11) {
                this.f10690d += i11;
                this.f10689c.addFirst(d.l(bArr, i10, i11));
                Z0();
                return;
            }
            int i12 = this.f10694j - i11;
            this.f10694j = i12;
            this.f10692h.position(i12 + 1);
            this.f10692h.put(bArr, i10, i11);
        }

        /* access modifiers changed from: package-private */
        public void X0(long j10) {
            switch (n.a0(j10)) {
                case 1:
                    n1(j10);
                    return;
                case 2:
                    s1(j10);
                    return;
                case 3:
                    r1(j10);
                    return;
                case 4:
                    l1(j10);
                    return;
                case 5:
                    k1(j10);
                    return;
                case 6:
                    p1(j10);
                    return;
                case 7:
                    o1(j10);
                    return;
                case 8:
                    i1(j10);
                    return;
                case 9:
                    m1(j10);
                    return;
                case 10:
                    q1(j10);
                    return;
                default:
                    return;
            }
        }

        /* access modifiers changed from: package-private */
        public void b0() {
            if (this.f10692h != null) {
                this.f10690d += Y0();
                this.f10692h.position(this.f10694j + 1);
                this.f10692h = null;
                this.f10694j = 0;
                this.f10693i = 0;
            }
        }

        public void c(int i10, int i11) {
            r0(9);
            x0(i11);
            R0(i10, 5);
        }

        public int c0() {
            return this.f10690d + Y0();
        }

        public void f(int i10, String str) {
            int c02 = c0();
            Q0(str);
            r0(10);
            W0(c0() - c02);
            R0(i10, 2);
        }

        public void g(int i10, long j10) {
            r0(15);
            X0(j10);
            R0(i10, 0);
        }

        public void i(int i10, int i11) {
            r0(15);
            F0(i11);
            R0(i10, 0);
        }

        public void n(int i10, long j10) {
            r0(15);
            N0(j10);
            R0(i10, 0);
        }

        public void p(int i10, int i11) {
            r0(10);
            W0(i11);
            R0(i10, 0);
        }

        /* access modifiers changed from: package-private */
        public void r0(int i10) {
            if (c1() < i10) {
                a1(i10);
            }
        }

        /* access modifiers changed from: package-private */
        public void s0(boolean z10) {
            T(z10 ? (byte) 1 : 0);
        }

        public void t(int i10, long j10) {
            r0(13);
            A0(j10);
            R0(i10, 1);
        }

        public void w(int i10, Object obj) throws IOException {
            int c02 = c0();
            q2.a().k(obj, this);
            r0(10);
            W0(c0() - c02);
            R0(i10, 2);
        }

        /* access modifiers changed from: package-private */
        public void x0(int i10) {
            int i11 = this.f10694j - 4;
            this.f10694j = i11;
            this.f10692h.putInt(i11 + 1, i10);
        }

        public void y(int i10, boolean z10) {
            r0(6);
            T(z10 ? (byte) 1 : 0);
            R0(i10, 0);
        }
    }

    private static final class c extends n {

        /* renamed from: h  reason: collision with root package name */
        private d f10695h;

        /* renamed from: i  reason: collision with root package name */
        private byte[] f10696i;

        /* renamed from: j  reason: collision with root package name */
        private int f10697j;

        /* renamed from: k  reason: collision with root package name */
        private int f10698k;

        /* renamed from: l  reason: collision with root package name */
        private int f10699l;

        /* renamed from: m  reason: collision with root package name */
        private int f10700m;

        /* renamed from: n  reason: collision with root package name */
        private int f10701n;

        c(r rVar, int i10) {
            super(rVar, i10, (a) null);
            Z0();
        }

        private void Z0() {
            b1(j0());
        }

        private void a1(int i10) {
            b1(k0(i10));
        }

        private void b1(d dVar) {
            if (dVar.c()) {
                b0();
                this.f10689c.addFirst(dVar);
                this.f10695h = dVar;
                this.f10696i = dVar.a();
                int b10 = dVar.b();
                this.f10698k = dVar.e() + b10;
                int g10 = b10 + dVar.g();
                this.f10697j = g10;
                this.f10699l = g10 - 1;
                int i10 = this.f10698k - 1;
                this.f10700m = i10;
                this.f10701n = i10;
                return;
            }
            throw new RuntimeException("Allocator returned non-heap buffer");
        }

        private void d1(int i10) {
            byte[] bArr = this.f10696i;
            int i11 = this.f10701n;
            int i12 = i11 - 1;
            bArr[i11] = (byte) (i10 >>> 28);
            int i13 = i12 - 1;
            bArr[i12] = (byte) (((i10 >>> 21) & 127) | 128);
            int i14 = i13 - 1;
            bArr[i13] = (byte) (((i10 >>> 14) & 127) | 128);
            int i15 = i14 - 1;
            bArr[i14] = (byte) (((i10 >>> 7) & 127) | 128);
            this.f10701n = i15 - 1;
            bArr[i15] = (byte) ((i10 & 127) | 128);
        }

        private void e1(int i10) {
            byte[] bArr = this.f10696i;
            int i11 = this.f10701n;
            int i12 = i11 - 1;
            bArr[i11] = (byte) (i10 >>> 21);
            int i13 = i12 - 1;
            bArr[i12] = (byte) (((i10 >>> 14) & 127) | 128);
            int i14 = i13 - 1;
            bArr[i13] = (byte) (((i10 >>> 7) & 127) | 128);
            this.f10701n = i14 - 1;
            bArr[i14] = (byte) ((i10 & 127) | 128);
        }

        private void f1(int i10) {
            byte[] bArr = this.f10696i;
            int i11 = this.f10701n;
            this.f10701n = i11 - 1;
            bArr[i11] = (byte) i10;
        }

        private void g1(int i10) {
            byte[] bArr = this.f10696i;
            int i11 = this.f10701n;
            int i12 = i11 - 1;
            bArr[i11] = (byte) (i10 >>> 14);
            int i13 = i12 - 1;
            bArr[i12] = (byte) (((i10 >>> 7) & 127) | 128);
            this.f10701n = i13 - 1;
            bArr[i13] = (byte) ((i10 & 127) | 128);
        }

        private void h1(int i10) {
            byte[] bArr = this.f10696i;
            int i11 = this.f10701n;
            int i12 = i11 - 1;
            bArr[i11] = (byte) (i10 >>> 7);
            this.f10701n = i12 - 1;
            bArr[i12] = (byte) ((i10 & 127) | 128);
        }

        private void i1(long j10) {
            byte[] bArr = this.f10696i;
            int i10 = this.f10701n;
            int i11 = i10 - 1;
            bArr[i10] = (byte) ((int) (j10 >>> 49));
            int i12 = i11 - 1;
            bArr[i11] = (byte) ((int) (((j10 >>> 42) & 127) | 128));
            int i13 = i12 - 1;
            bArr[i12] = (byte) ((int) (((j10 >>> 35) & 127) | 128));
            int i14 = i13 - 1;
            bArr[i13] = (byte) ((int) (((j10 >>> 28) & 127) | 128));
            int i15 = i14 - 1;
            bArr[i14] = (byte) ((int) (((j10 >>> 21) & 127) | 128));
            int i16 = i15 - 1;
            bArr[i15] = (byte) ((int) (((j10 >>> 14) & 127) | 128));
            int i17 = i16 - 1;
            bArr[i16] = (byte) ((int) (((j10 >>> 7) & 127) | 128));
            this.f10701n = i17 - 1;
            bArr[i17] = (byte) ((int) ((j10 & 127) | 128));
        }

        private void j1(long j10) {
            byte[] bArr = this.f10696i;
            int i10 = this.f10701n;
            int i11 = i10 - 1;
            bArr[i10] = (byte) ((int) (j10 >>> 28));
            int i12 = i11 - 1;
            bArr[i11] = (byte) ((int) (((j10 >>> 21) & 127) | 128));
            int i13 = i12 - 1;
            bArr[i12] = (byte) ((int) (((j10 >>> 14) & 127) | 128));
            int i14 = i13 - 1;
            bArr[i13] = (byte) ((int) (((j10 >>> 7) & 127) | 128));
            this.f10701n = i14 - 1;
            bArr[i14] = (byte) ((int) ((j10 & 127) | 128));
        }

        private void k1(long j10) {
            byte[] bArr = this.f10696i;
            int i10 = this.f10701n;
            int i11 = i10 - 1;
            bArr[i10] = (byte) ((int) (j10 >>> 21));
            int i12 = i11 - 1;
            bArr[i11] = (byte) ((int) (((j10 >>> 14) & 127) | 128));
            int i13 = i12 - 1;
            bArr[i12] = (byte) ((int) (((j10 >>> 7) & 127) | 128));
            this.f10701n = i13 - 1;
            bArr[i13] = (byte) ((int) ((j10 & 127) | 128));
        }

        private void l1(long j10) {
            byte[] bArr = this.f10696i;
            int i10 = this.f10701n;
            int i11 = i10 - 1;
            bArr[i10] = (byte) ((int) (j10 >>> 56));
            int i12 = i11 - 1;
            bArr[i11] = (byte) ((int) (((j10 >>> 49) & 127) | 128));
            int i13 = i12 - 1;
            bArr[i12] = (byte) ((int) (((j10 >>> 42) & 127) | 128));
            int i14 = i13 - 1;
            bArr[i13] = (byte) ((int) (((j10 >>> 35) & 127) | 128));
            int i15 = i14 - 1;
            bArr[i14] = (byte) ((int) (((j10 >>> 28) & 127) | 128));
            int i16 = i15 - 1;
            bArr[i15] = (byte) ((int) (((j10 >>> 21) & 127) | 128));
            int i17 = i16 - 1;
            bArr[i16] = (byte) ((int) (((j10 >>> 14) & 127) | 128));
            int i18 = i17 - 1;
            bArr[i17] = (byte) ((int) (((j10 >>> 7) & 127) | 128));
            this.f10701n = i18 - 1;
            bArr[i18] = (byte) ((int) ((j10 & 127) | 128));
        }

        private void m1(long j10) {
            byte[] bArr = this.f10696i;
            int i10 = this.f10701n;
            this.f10701n = i10 - 1;
            bArr[i10] = (byte) ((int) j10);
        }

        private void n1(long j10) {
            byte[] bArr = this.f10696i;
            int i10 = this.f10701n;
            int i11 = i10 - 1;
            bArr[i10] = (byte) ((int) (j10 >>> 42));
            int i12 = i11 - 1;
            bArr[i11] = (byte) ((int) (((j10 >>> 35) & 127) | 128));
            int i13 = i12 - 1;
            bArr[i12] = (byte) ((int) (((j10 >>> 28) & 127) | 128));
            int i14 = i13 - 1;
            bArr[i13] = (byte) ((int) (((j10 >>> 21) & 127) | 128));
            int i15 = i14 - 1;
            bArr[i14] = (byte) ((int) (((j10 >>> 14) & 127) | 128));
            int i16 = i15 - 1;
            bArr[i15] = (byte) ((int) (((j10 >>> 7) & 127) | 128));
            this.f10701n = i16 - 1;
            bArr[i16] = (byte) ((int) ((j10 & 127) | 128));
        }

        private void o1(long j10) {
            byte[] bArr = this.f10696i;
            int i10 = this.f10701n;
            int i11 = i10 - 1;
            bArr[i10] = (byte) ((int) (j10 >>> 35));
            int i12 = i11 - 1;
            bArr[i11] = (byte) ((int) (((j10 >>> 28) & 127) | 128));
            int i13 = i12 - 1;
            bArr[i12] = (byte) ((int) (((j10 >>> 21) & 127) | 128));
            int i14 = i13 - 1;
            bArr[i13] = (byte) ((int) (((j10 >>> 14) & 127) | 128));
            int i15 = i14 - 1;
            bArr[i14] = (byte) ((int) (((j10 >>> 7) & 127) | 128));
            this.f10701n = i15 - 1;
            bArr[i15] = (byte) ((int) ((j10 & 127) | 128));
        }

        private void p1(long j10) {
            byte[] bArr = this.f10696i;
            int i10 = this.f10701n;
            int i11 = i10 - 1;
            bArr[i10] = (byte) ((int) (j10 >>> 63));
            int i12 = i11 - 1;
            bArr[i11] = (byte) ((int) (((j10 >>> 56) & 127) | 128));
            int i13 = i12 - 1;
            bArr[i12] = (byte) ((int) (((j10 >>> 49) & 127) | 128));
            int i14 = i13 - 1;
            bArr[i13] = (byte) ((int) (((j10 >>> 42) & 127) | 128));
            int i15 = i14 - 1;
            bArr[i14] = (byte) ((int) (((j10 >>> 35) & 127) | 128));
            int i16 = i15 - 1;
            bArr[i15] = (byte) ((int) (((j10 >>> 28) & 127) | 128));
            int i17 = i16 - 1;
            bArr[i16] = (byte) ((int) (((j10 >>> 21) & 127) | 128));
            int i18 = i17 - 1;
            bArr[i17] = (byte) ((int) (((j10 >>> 14) & 127) | 128));
            int i19 = i18 - 1;
            bArr[i18] = (byte) ((int) (((j10 >>> 7) & 127) | 128));
            this.f10701n = i19 - 1;
            bArr[i19] = (byte) ((int) ((j10 & 127) | 128));
        }

        private void q1(long j10) {
            byte[] bArr = this.f10696i;
            int i10 = this.f10701n;
            int i11 = i10 - 1;
            bArr[i10] = (byte) (((int) j10) >>> 14);
            int i12 = i11 - 1;
            bArr[i11] = (byte) ((int) (((j10 >>> 7) & 127) | 128));
            this.f10701n = i12 - 1;
            bArr[i12] = (byte) ((int) ((j10 & 127) | 128));
        }

        private void r1(long j10) {
            byte[] bArr = this.f10696i;
            int i10 = this.f10701n;
            int i11 = i10 - 1;
            bArr[i10] = (byte) ((int) (j10 >>> 7));
            this.f10701n = i11 - 1;
            bArr[i11] = (byte) ((((int) j10) & 127) | 128);
        }

        public void A(int i10) {
            R0(i10, 3);
        }

        /* access modifiers changed from: package-private */
        public void A0(long j10) {
            byte[] bArr = this.f10696i;
            int i10 = this.f10701n;
            int i11 = i10 - 1;
            bArr[i10] = (byte) (((int) (j10 >> 56)) & 255);
            int i12 = i11 - 1;
            bArr[i11] = (byte) (((int) (j10 >> 48)) & 255);
            int i13 = i12 - 1;
            bArr[i12] = (byte) (((int) (j10 >> 40)) & 255);
            int i14 = i13 - 1;
            bArr[i13] = (byte) (((int) (j10 >> 32)) & 255);
            int i15 = i14 - 1;
            bArr[i14] = (byte) (((int) (j10 >> 24)) & 255);
            int i16 = i15 - 1;
            bArr[i15] = (byte) (((int) (j10 >> 16)) & 255);
            int i17 = i16 - 1;
            bArr[i16] = (byte) (((int) (j10 >> 8)) & 255);
            this.f10701n = i17 - 1;
            bArr[i17] = (byte) (((int) j10) & 255);
        }

        public void E(int i10, Object obj) throws IOException {
            R0(i10, 4);
            q2.a().k(obj, this);
            R0(i10, 3);
        }

        /* access modifiers changed from: package-private */
        public void F0(int i10) {
            if (i10 >= 0) {
                W0(i10);
            } else {
                X0((long) i10);
            }
        }

        public void G(int i10) {
            R0(i10, 4);
        }

        /* access modifiers changed from: package-private */
        public void K0(int i10) {
            W0(CodedOutputStream.c1(i10));
        }

        public void L(int i10, int i11) throws IOException {
            r0(10);
            K0(i11);
            R0(i10, 0);
        }

        /* access modifiers changed from: package-private */
        public void N0(long j10) {
            X0(CodedOutputStream.d1(j10));
        }

        public void O(int i10, ByteString byteString) throws IOException {
            try {
                byteString.writeToReverse(this);
                r0(10);
                W0(byteString.size());
                R0(i10, 2);
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        }

        public void P(int i10, Object obj, w2 w2Var) throws IOException {
            int c02 = c0();
            w2Var.g(obj, this);
            r0(10);
            W0(c0() - c02);
            R0(i10, 2);
        }

        /* access modifiers changed from: package-private */
        public void Q0(String str) {
            int i10;
            int i11;
            int i12;
            char charAt;
            r0(str.length());
            int length = str.length() - 1;
            this.f10701n -= length;
            while (length >= 0 && (charAt = str.charAt(length)) < 128) {
                this.f10696i[this.f10701n + length] = (byte) charAt;
                length--;
            }
            if (length == -1) {
                this.f10701n--;
                return;
            }
            this.f10701n += length;
            while (length >= 0) {
                char charAt2 = str.charAt(length);
                if (charAt2 < 128 && (i12 = this.f10701n) > this.f10699l) {
                    byte[] bArr = this.f10696i;
                    this.f10701n = i12 - 1;
                    bArr[i12] = (byte) charAt2;
                } else if (charAt2 < 2048 && (i11 = this.f10701n) > this.f10697j) {
                    byte[] bArr2 = this.f10696i;
                    int i13 = i11 - 1;
                    bArr2[i11] = (byte) ((charAt2 & '?') | 128);
                    this.f10701n = i13 - 1;
                    bArr2[i13] = (byte) ((charAt2 >>> 6) | 960);
                } else if ((charAt2 < 55296 || 57343 < charAt2) && (i10 = this.f10701n) > this.f10697j + 1) {
                    byte[] bArr3 = this.f10696i;
                    int i14 = i10 - 1;
                    bArr3[i10] = (byte) ((charAt2 & '?') | 128);
                    int i15 = i14 - 1;
                    bArr3[i14] = (byte) (((charAt2 >>> 6) & 63) | 128);
                    this.f10701n = i15 - 1;
                    bArr3[i15] = (byte) ((charAt2 >>> 12) | h.G);
                } else if (this.f10701n > this.f10697j + 2) {
                    if (length != 0) {
                        char charAt3 = str.charAt(length - 1);
                        if (Character.isSurrogatePair(charAt3, charAt2)) {
                            length--;
                            int codePoint = Character.toCodePoint(charAt3, charAt2);
                            byte[] bArr4 = this.f10696i;
                            int i16 = this.f10701n;
                            int i17 = i16 - 1;
                            bArr4[i16] = (byte) ((codePoint & 63) | 128);
                            int i18 = i17 - 1;
                            bArr4[i17] = (byte) (((codePoint >>> 6) & 63) | 128);
                            int i19 = i18 - 1;
                            bArr4[i18] = (byte) (((codePoint >>> 12) & 63) | 128);
                            this.f10701n = i19 - 1;
                            bArr4[i19] = (byte) ((codePoint >>> 18) | 240);
                        }
                    }
                    throw new Utf8.UnpairedSurrogateException(length - 1, length);
                } else {
                    r0(length);
                    length++;
                }
                length--;
            }
        }

        public void R(int i10, Object obj, w2 w2Var) throws IOException {
            R0(i10, 4);
            w2Var.g(obj, this);
            R0(i10, 3);
        }

        /* access modifiers changed from: package-private */
        public void R0(int i10, int i11) {
            W0(WireFormat.c(i10, i11));
        }

        public void T(byte b10) {
            byte[] bArr = this.f10696i;
            int i10 = this.f10701n;
            this.f10701n = i10 - 1;
            bArr[i10] = b10;
        }

        public void U(ByteBuffer byteBuffer) {
            int remaining = byteBuffer.remaining();
            if (c1() < remaining) {
                a1(remaining);
            }
            int i10 = this.f10701n - remaining;
            this.f10701n = i10;
            byteBuffer.get(this.f10696i, i10 + 1, remaining);
        }

        public void V(byte[] bArr, int i10, int i11) {
            if (c1() < i11) {
                a1(i11);
            }
            int i12 = this.f10701n - i11;
            this.f10701n = i12;
            System.arraycopy(bArr, i10, this.f10696i, i12 + 1, i11);
        }

        public void W(ByteBuffer byteBuffer) {
            int remaining = byteBuffer.remaining();
            if (c1() < remaining) {
                this.f10690d += remaining;
                this.f10689c.addFirst(d.j(byteBuffer));
                Z0();
            }
            int i10 = this.f10701n - remaining;
            this.f10701n = i10;
            byteBuffer.get(this.f10696i, i10 + 1, remaining);
        }

        /* access modifiers changed from: package-private */
        public void W0(int i10) {
            if ((i10 & -128) == 0) {
                f1(i10);
            } else if ((i10 & -16384) == 0) {
                h1(i10);
            } else if ((-2097152 & i10) == 0) {
                g1(i10);
            } else if ((-268435456 & i10) == 0) {
                e1(i10);
            } else {
                d1(i10);
            }
        }

        public void X(byte[] bArr, int i10, int i11) {
            if (c1() < i11) {
                this.f10690d += i11;
                this.f10689c.addFirst(d.l(bArr, i10, i11));
                Z0();
                return;
            }
            int i12 = this.f10701n - i11;
            this.f10701n = i12;
            System.arraycopy(bArr, i10, this.f10696i, i12 + 1, i11);
        }

        /* access modifiers changed from: package-private */
        public void X0(long j10) {
            switch (n.a0(j10)) {
                case 1:
                    m1(j10);
                    return;
                case 2:
                    r1(j10);
                    return;
                case 3:
                    q1(j10);
                    return;
                case 4:
                    k1(j10);
                    return;
                case 5:
                    j1(j10);
                    return;
                case 6:
                    o1(j10);
                    return;
                case 7:
                    n1(j10);
                    return;
                case 8:
                    i1(j10);
                    return;
                case 9:
                    l1(j10);
                    return;
                case 10:
                    p1(j10);
                    return;
                default:
                    return;
            }
        }

        /* access modifiers changed from: package-private */
        public int Y0() {
            return this.f10700m - this.f10701n;
        }

        /* access modifiers changed from: package-private */
        public void b0() {
            if (this.f10695h != null) {
                this.f10690d += Y0();
                d dVar = this.f10695h;
                dVar.h((this.f10701n - dVar.b()) + 1);
                this.f10695h = null;
                this.f10701n = 0;
                this.f10700m = 0;
            }
        }

        public void c(int i10, int i11) throws IOException {
            r0(9);
            x0(i11);
            R0(i10, 5);
        }

        public int c0() {
            return this.f10690d + Y0();
        }

        /* access modifiers changed from: package-private */
        public int c1() {
            return this.f10701n - this.f10699l;
        }

        public void f(int i10, String str) throws IOException {
            int c02 = c0();
            Q0(str);
            r0(10);
            W0(c0() - c02);
            R0(i10, 2);
        }

        public void g(int i10, long j10) throws IOException {
            r0(15);
            X0(j10);
            R0(i10, 0);
        }

        public void i(int i10, int i11) throws IOException {
            r0(15);
            F0(i11);
            R0(i10, 0);
        }

        public void n(int i10, long j10) throws IOException {
            r0(15);
            N0(j10);
            R0(i10, 0);
        }

        public void p(int i10, int i11) throws IOException {
            r0(10);
            W0(i11);
            R0(i10, 0);
        }

        /* access modifiers changed from: package-private */
        public void r0(int i10) {
            if (c1() < i10) {
                a1(i10);
            }
        }

        /* access modifiers changed from: package-private */
        public void s0(boolean z10) {
            T(z10 ? (byte) 1 : 0);
        }

        public void t(int i10, long j10) throws IOException {
            r0(13);
            A0(j10);
            R0(i10, 1);
        }

        public void w(int i10, Object obj) throws IOException {
            int c02 = c0();
            q2.a().k(obj, this);
            r0(10);
            W0(c0() - c02);
            R0(i10, 2);
        }

        /* access modifiers changed from: package-private */
        public void x0(int i10) {
            byte[] bArr = this.f10696i;
            int i11 = this.f10701n;
            int i12 = i11 - 1;
            bArr[i11] = (byte) ((i10 >> 24) & 255);
            int i13 = i12 - 1;
            bArr[i12] = (byte) ((i10 >> 16) & 255);
            int i14 = i13 - 1;
            bArr[i13] = (byte) ((i10 >> 8) & 255);
            this.f10701n = i14 - 1;
            bArr[i14] = (byte) (i10 & 255);
        }

        public void y(int i10, boolean z10) throws IOException {
            r0(6);
            T(z10 ? (byte) 1 : 0);
            R0(i10, 0);
        }
    }

    private static final class d extends n {

        /* renamed from: h  reason: collision with root package name */
        private ByteBuffer f10702h;

        /* renamed from: i  reason: collision with root package name */
        private long f10703i;

        /* renamed from: j  reason: collision with root package name */
        private long f10704j;

        /* renamed from: k  reason: collision with root package name */
        private long f10705k;

        d(r rVar, int i10) {
            super(rVar, i10, (a) null);
            c1();
        }

        private int Z0() {
            return (int) (this.f10705k - this.f10703i);
        }

        private int a1() {
            return (int) (this.f10704j - this.f10705k);
        }

        /* access modifiers changed from: private */
        public static boolean b1() {
            return y3.T();
        }

        private void c1() {
            e1(f0());
        }

        private void d1(int i10) {
            e1(g0(i10));
        }

        private void e1(d dVar) {
            if (dVar.d()) {
                ByteBuffer f10 = dVar.f();
                if (f10.isDirect()) {
                    b0();
                    this.f10689c.addFirst(dVar);
                    this.f10702h = f10;
                    f10.limit(f10.capacity());
                    this.f10702h.position(0);
                    long i10 = y3.i(this.f10702h);
                    this.f10703i = i10;
                    long limit = i10 + ((long) (this.f10702h.limit() - 1));
                    this.f10704j = limit;
                    this.f10705k = limit;
                    return;
                }
                throw new RuntimeException("Allocator returned non-direct buffer");
            }
            throw new RuntimeException("Allocated buffer does not have NIO buffer");
        }

        private int f1() {
            return Z0() + 1;
        }

        private void g1(int i10) {
            long j10 = this.f10705k;
            this.f10705k = j10 - 1;
            y3.b0(j10, (byte) (i10 >>> 28));
            long j11 = this.f10705k;
            this.f10705k = j11 - 1;
            y3.b0(j11, (byte) (((i10 >>> 21) & 127) | 128));
            long j12 = this.f10705k;
            this.f10705k = j12 - 1;
            y3.b0(j12, (byte) (((i10 >>> 14) & 127) | 128));
            long j13 = this.f10705k;
            this.f10705k = j13 - 1;
            y3.b0(j13, (byte) (((i10 >>> 7) & 127) | 128));
            long j14 = this.f10705k;
            this.f10705k = j14 - 1;
            y3.b0(j14, (byte) ((i10 & 127) | 128));
        }

        private void h1(int i10) {
            long j10 = this.f10705k;
            this.f10705k = j10 - 1;
            y3.b0(j10, (byte) (i10 >>> 21));
            long j11 = this.f10705k;
            this.f10705k = j11 - 1;
            y3.b0(j11, (byte) (((i10 >>> 14) & 127) | 128));
            long j12 = this.f10705k;
            this.f10705k = j12 - 1;
            y3.b0(j12, (byte) (((i10 >>> 7) & 127) | 128));
            long j13 = this.f10705k;
            this.f10705k = j13 - 1;
            y3.b0(j13, (byte) ((i10 & 127) | 128));
        }

        private void i1(int i10) {
            long j10 = this.f10705k;
            this.f10705k = j10 - 1;
            y3.b0(j10, (byte) i10);
        }

        private void j1(int i10) {
            long j10 = this.f10705k;
            this.f10705k = j10 - 1;
            y3.b0(j10, (byte) (i10 >>> 14));
            long j11 = this.f10705k;
            this.f10705k = j11 - 1;
            y3.b0(j11, (byte) (((i10 >>> 7) & 127) | 128));
            long j12 = this.f10705k;
            this.f10705k = j12 - 1;
            y3.b0(j12, (byte) ((i10 & 127) | 128));
        }

        private void k1(int i10) {
            long j10 = this.f10705k;
            this.f10705k = j10 - 1;
            y3.b0(j10, (byte) (i10 >>> 7));
            long j11 = this.f10705k;
            this.f10705k = j11 - 1;
            y3.b0(j11, (byte) ((i10 & 127) | 128));
        }

        private void l1(long j10) {
            long j11 = this.f10705k;
            this.f10705k = j11 - 1;
            y3.b0(j11, (byte) ((int) (j10 >>> 49)));
            long j12 = this.f10705k;
            this.f10705k = j12 - 1;
            y3.b0(j12, (byte) ((int) (((j10 >>> 42) & 127) | 128)));
            long j13 = this.f10705k;
            this.f10705k = j13 - 1;
            y3.b0(j13, (byte) ((int) (((j10 >>> 35) & 127) | 128)));
            long j14 = this.f10705k;
            this.f10705k = j14 - 1;
            y3.b0(j14, (byte) ((int) (((j10 >>> 28) & 127) | 128)));
            long j15 = this.f10705k;
            this.f10705k = j15 - 1;
            y3.b0(j15, (byte) ((int) (((j10 >>> 21) & 127) | 128)));
            long j16 = this.f10705k;
            this.f10705k = j16 - 1;
            y3.b0(j16, (byte) ((int) (((j10 >>> 14) & 127) | 128)));
            long j17 = this.f10705k;
            this.f10705k = j17 - 1;
            y3.b0(j17, (byte) ((int) (((j10 >>> 7) & 127) | 128)));
            long j18 = this.f10705k;
            this.f10705k = j18 - 1;
            y3.b0(j18, (byte) ((int) ((j10 & 127) | 128)));
        }

        private void m1(long j10) {
            long j11 = this.f10705k;
            this.f10705k = j11 - 1;
            y3.b0(j11, (byte) ((int) (j10 >>> 28)));
            long j12 = this.f10705k;
            this.f10705k = j12 - 1;
            y3.b0(j12, (byte) ((int) (((j10 >>> 21) & 127) | 128)));
            long j13 = this.f10705k;
            this.f10705k = j13 - 1;
            y3.b0(j13, (byte) ((int) (((j10 >>> 14) & 127) | 128)));
            long j14 = this.f10705k;
            this.f10705k = j14 - 1;
            y3.b0(j14, (byte) ((int) (((j10 >>> 7) & 127) | 128)));
            long j15 = this.f10705k;
            this.f10705k = j15 - 1;
            y3.b0(j15, (byte) ((int) ((j10 & 127) | 128)));
        }

        private void n1(long j10) {
            long j11 = this.f10705k;
            this.f10705k = j11 - 1;
            y3.b0(j11, (byte) ((int) (j10 >>> 21)));
            long j12 = this.f10705k;
            this.f10705k = j12 - 1;
            y3.b0(j12, (byte) ((int) (((j10 >>> 14) & 127) | 128)));
            long j13 = this.f10705k;
            this.f10705k = j13 - 1;
            y3.b0(j13, (byte) ((int) (((j10 >>> 7) & 127) | 128)));
            long j14 = this.f10705k;
            this.f10705k = j14 - 1;
            y3.b0(j14, (byte) ((int) ((j10 & 127) | 128)));
        }

        private void o1(long j10) {
            long j11 = this.f10705k;
            this.f10705k = j11 - 1;
            y3.b0(j11, (byte) ((int) (j10 >>> 56)));
            long j12 = this.f10705k;
            this.f10705k = j12 - 1;
            y3.b0(j12, (byte) ((int) (((j10 >>> 49) & 127) | 128)));
            long j13 = this.f10705k;
            this.f10705k = j13 - 1;
            y3.b0(j13, (byte) ((int) (((j10 >>> 42) & 127) | 128)));
            long j14 = this.f10705k;
            this.f10705k = j14 - 1;
            y3.b0(j14, (byte) ((int) (((j10 >>> 35) & 127) | 128)));
            long j15 = this.f10705k;
            this.f10705k = j15 - 1;
            y3.b0(j15, (byte) ((int) (((j10 >>> 28) & 127) | 128)));
            long j16 = this.f10705k;
            this.f10705k = j16 - 1;
            y3.b0(j16, (byte) ((int) (((j10 >>> 21) & 127) | 128)));
            long j17 = this.f10705k;
            this.f10705k = j17 - 1;
            y3.b0(j17, (byte) ((int) (((j10 >>> 14) & 127) | 128)));
            long j18 = this.f10705k;
            this.f10705k = j18 - 1;
            y3.b0(j18, (byte) ((int) (((j10 >>> 7) & 127) | 128)));
            long j19 = this.f10705k;
            this.f10705k = j19 - 1;
            y3.b0(j19, (byte) ((int) ((j10 & 127) | 128)));
        }

        private void p1(long j10) {
            long j11 = this.f10705k;
            this.f10705k = j11 - 1;
            y3.b0(j11, (byte) ((int) j10));
        }

        private void q1(long j10) {
            long j11 = this.f10705k;
            this.f10705k = j11 - 1;
            y3.b0(j11, (byte) ((int) (j10 >>> 42)));
            long j12 = this.f10705k;
            this.f10705k = j12 - 1;
            y3.b0(j12, (byte) ((int) (((j10 >>> 35) & 127) | 128)));
            long j13 = this.f10705k;
            this.f10705k = j13 - 1;
            y3.b0(j13, (byte) ((int) (((j10 >>> 28) & 127) | 128)));
            long j14 = this.f10705k;
            this.f10705k = j14 - 1;
            y3.b0(j14, (byte) ((int) (((j10 >>> 21) & 127) | 128)));
            long j15 = this.f10705k;
            this.f10705k = j15 - 1;
            y3.b0(j15, (byte) ((int) (((j10 >>> 14) & 127) | 128)));
            long j16 = this.f10705k;
            this.f10705k = j16 - 1;
            y3.b0(j16, (byte) ((int) (((j10 >>> 7) & 127) | 128)));
            long j17 = this.f10705k;
            this.f10705k = j17 - 1;
            y3.b0(j17, (byte) ((int) ((j10 & 127) | 128)));
        }

        private void r1(long j10) {
            long j11 = this.f10705k;
            this.f10705k = j11 - 1;
            y3.b0(j11, (byte) ((int) (j10 >>> 35)));
            long j12 = this.f10705k;
            this.f10705k = j12 - 1;
            y3.b0(j12, (byte) ((int) (((j10 >>> 28) & 127) | 128)));
            long j13 = this.f10705k;
            this.f10705k = j13 - 1;
            y3.b0(j13, (byte) ((int) (((j10 >>> 21) & 127) | 128)));
            long j14 = this.f10705k;
            this.f10705k = j14 - 1;
            y3.b0(j14, (byte) ((int) (((j10 >>> 14) & 127) | 128)));
            long j15 = this.f10705k;
            this.f10705k = j15 - 1;
            y3.b0(j15, (byte) ((int) (((j10 >>> 7) & 127) | 128)));
            long j16 = this.f10705k;
            this.f10705k = j16 - 1;
            y3.b0(j16, (byte) ((int) ((j10 & 127) | 128)));
        }

        private void s1(long j10) {
            long j11 = this.f10705k;
            this.f10705k = j11 - 1;
            y3.b0(j11, (byte) ((int) (j10 >>> 63)));
            long j12 = this.f10705k;
            this.f10705k = j12 - 1;
            y3.b0(j12, (byte) ((int) (((j10 >>> 56) & 127) | 128)));
            long j13 = this.f10705k;
            this.f10705k = j13 - 1;
            y3.b0(j13, (byte) ((int) (((j10 >>> 49) & 127) | 128)));
            long j14 = this.f10705k;
            this.f10705k = j14 - 1;
            y3.b0(j14, (byte) ((int) (((j10 >>> 42) & 127) | 128)));
            long j15 = this.f10705k;
            this.f10705k = j15 - 1;
            y3.b0(j15, (byte) ((int) (((j10 >>> 35) & 127) | 128)));
            long j16 = this.f10705k;
            this.f10705k = j16 - 1;
            y3.b0(j16, (byte) ((int) (((j10 >>> 28) & 127) | 128)));
            long j17 = this.f10705k;
            this.f10705k = j17 - 1;
            y3.b0(j17, (byte) ((int) (((j10 >>> 21) & 127) | 128)));
            long j18 = this.f10705k;
            this.f10705k = j18 - 1;
            y3.b0(j18, (byte) ((int) (((j10 >>> 14) & 127) | 128)));
            long j19 = this.f10705k;
            this.f10705k = j19 - 1;
            y3.b0(j19, (byte) ((int) (((j10 >>> 7) & 127) | 128)));
            long j20 = this.f10705k;
            this.f10705k = j20 - 1;
            y3.b0(j20, (byte) ((int) ((j10 & 127) | 128)));
        }

        private void t1(long j10) {
            long j11 = this.f10705k;
            this.f10705k = j11 - 1;
            y3.b0(j11, (byte) (((int) j10) >>> 14));
            long j12 = this.f10705k;
            this.f10705k = j12 - 1;
            y3.b0(j12, (byte) ((int) (((j10 >>> 7) & 127) | 128)));
            long j13 = this.f10705k;
            this.f10705k = j13 - 1;
            y3.b0(j13, (byte) ((int) ((j10 & 127) | 128)));
        }

        private void u1(long j10) {
            long j11 = this.f10705k;
            this.f10705k = j11 - 1;
            y3.b0(j11, (byte) ((int) (j10 >>> 7)));
            long j12 = this.f10705k;
            this.f10705k = j12 - 1;
            y3.b0(j12, (byte) ((((int) j10) & 127) | 128));
        }

        public void A(int i10) {
            R0(i10, 3);
        }

        /* access modifiers changed from: package-private */
        public void A0(long j10) {
            long j11 = this.f10705k;
            this.f10705k = j11 - 1;
            y3.b0(j11, (byte) (((int) (j10 >> 56)) & 255));
            long j12 = this.f10705k;
            this.f10705k = j12 - 1;
            y3.b0(j12, (byte) (((int) (j10 >> 48)) & 255));
            long j13 = this.f10705k;
            this.f10705k = j13 - 1;
            y3.b0(j13, (byte) (((int) (j10 >> 40)) & 255));
            long j14 = this.f10705k;
            this.f10705k = j14 - 1;
            y3.b0(j14, (byte) (((int) (j10 >> 32)) & 255));
            long j15 = this.f10705k;
            this.f10705k = j15 - 1;
            y3.b0(j15, (byte) (((int) (j10 >> 24)) & 255));
            long j16 = this.f10705k;
            this.f10705k = j16 - 1;
            y3.b0(j16, (byte) (((int) (j10 >> 16)) & 255));
            long j17 = this.f10705k;
            this.f10705k = j17 - 1;
            y3.b0(j17, (byte) (((int) (j10 >> 8)) & 255));
            long j18 = this.f10705k;
            this.f10705k = j18 - 1;
            y3.b0(j18, (byte) (((int) j10) & 255));
        }

        public void E(int i10, Object obj) throws IOException {
            R0(i10, 4);
            q2.a().k(obj, this);
            R0(i10, 3);
        }

        /* access modifiers changed from: package-private */
        public void F0(int i10) {
            if (i10 >= 0) {
                W0(i10);
            } else {
                X0((long) i10);
            }
        }

        public void G(int i10) {
            R0(i10, 4);
        }

        /* access modifiers changed from: package-private */
        public void K0(int i10) {
            W0(CodedOutputStream.c1(i10));
        }

        public void L(int i10, int i11) {
            r0(10);
            K0(i11);
            R0(i10, 0);
        }

        /* access modifiers changed from: package-private */
        public void N0(long j10) {
            X0(CodedOutputStream.d1(j10));
        }

        public void O(int i10, ByteString byteString) {
            try {
                byteString.writeToReverse(this);
                r0(10);
                W0(byteString.size());
                R0(i10, 2);
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        }

        public void P(int i10, Object obj, w2 w2Var) throws IOException {
            int c02 = c0();
            w2Var.g(obj, this);
            r0(10);
            W0(c0() - c02);
            R0(i10, 2);
        }

        /* access modifiers changed from: package-private */
        public void Q0(String str) {
            long j10;
            char charAt;
            r0(str.length());
            int length = str.length();
            while (true) {
                length--;
                if (length >= 0 && (charAt = str.charAt(length)) < 128) {
                    long j11 = this.f10705k;
                    this.f10705k = j11 - 1;
                    y3.b0(j11, (byte) charAt);
                }
            }
            if (length != -1) {
                while (length >= 0) {
                    char charAt2 = str.charAt(length);
                    if (charAt2 < 128) {
                        j10 = this.f10705k;
                        if (j10 >= this.f10703i) {
                            this.f10705k = j10 - 1;
                            y3.b0(j10, (byte) charAt2);
                            length--;
                        }
                    }
                    if (charAt2 < 2048) {
                        long j12 = this.f10705k;
                        if (j12 > this.f10703i) {
                            this.f10705k = j12 - 1;
                            y3.b0(j12, (byte) ((charAt2 & '?') | 128));
                            j10 = this.f10705k;
                            this.f10705k = j10 - 1;
                            charAt2 = (charAt2 >>> 6) | 960;
                            y3.b0(j10, (byte) charAt2);
                            length--;
                        }
                    }
                    if (charAt2 < 55296 || 57343 < charAt2) {
                        long j13 = this.f10705k;
                        if (j13 > this.f10703i + 1) {
                            this.f10705k = j13 - 1;
                            y3.b0(j13, (byte) ((charAt2 & '?') | 128));
                            long j14 = this.f10705k;
                            this.f10705k = j14 - 1;
                            y3.b0(j14, (byte) (((charAt2 >>> 6) & 63) | 128));
                            j10 = this.f10705k;
                            this.f10705k = j10 - 1;
                            charAt2 = (charAt2 >>> 12) | 480;
                            y3.b0(j10, (byte) charAt2);
                            length--;
                        }
                    }
                    if (this.f10705k > this.f10703i + 2) {
                        if (length != 0) {
                            char charAt3 = str.charAt(length - 1);
                            if (Character.isSurrogatePair(charAt3, charAt2)) {
                                length--;
                                int codePoint = Character.toCodePoint(charAt3, charAt2);
                                long j15 = this.f10705k;
                                this.f10705k = j15 - 1;
                                y3.b0(j15, (byte) ((codePoint & 63) | 128));
                                long j16 = this.f10705k;
                                this.f10705k = j16 - 1;
                                y3.b0(j16, (byte) (((codePoint >>> 6) & 63) | 128));
                                long j17 = this.f10705k;
                                this.f10705k = j17 - 1;
                                y3.b0(j17, (byte) (((codePoint >>> 12) & 63) | 128));
                                j10 = this.f10705k;
                                this.f10705k = j10 - 1;
                                charAt2 = (codePoint >>> 18) | 240;
                                y3.b0(j10, (byte) charAt2);
                                length--;
                            }
                        }
                        throw new Utf8.UnpairedSurrogateException(length - 1, length);
                    }
                    r0(length);
                    length++;
                    length--;
                }
            }
        }

        public void R(int i10, Object obj, w2 w2Var) throws IOException {
            R0(i10, 4);
            w2Var.g(obj, this);
            R0(i10, 3);
        }

        /* access modifiers changed from: package-private */
        public void R0(int i10, int i11) {
            W0(WireFormat.c(i10, i11));
        }

        public void T(byte b10) {
            long j10 = this.f10705k;
            this.f10705k = j10 - 1;
            y3.b0(j10, b10);
        }

        public void U(ByteBuffer byteBuffer) {
            int remaining = byteBuffer.remaining();
            if (f1() < remaining) {
                d1(remaining);
            }
            this.f10705k -= (long) remaining;
            this.f10702h.position(Z0() + 1);
            this.f10702h.put(byteBuffer);
        }

        public void V(byte[] bArr, int i10, int i11) {
            if (f1() < i11) {
                d1(i11);
            }
            this.f10705k -= (long) i11;
            this.f10702h.position(Z0() + 1);
            this.f10702h.put(bArr, i10, i11);
        }

        public void W(ByteBuffer byteBuffer) {
            int remaining = byteBuffer.remaining();
            if (f1() < remaining) {
                this.f10690d += remaining;
                this.f10689c.addFirst(d.j(byteBuffer));
                c1();
                return;
            }
            this.f10705k -= (long) remaining;
            this.f10702h.position(Z0() + 1);
            this.f10702h.put(byteBuffer);
        }

        /* access modifiers changed from: package-private */
        public void W0(int i10) {
            if ((i10 & -128) == 0) {
                i1(i10);
            } else if ((i10 & -16384) == 0) {
                k1(i10);
            } else if ((-2097152 & i10) == 0) {
                j1(i10);
            } else if ((-268435456 & i10) == 0) {
                h1(i10);
            } else {
                g1(i10);
            }
        }

        public void X(byte[] bArr, int i10, int i11) {
            if (f1() < i11) {
                this.f10690d += i11;
                this.f10689c.addFirst(d.l(bArr, i10, i11));
                c1();
                return;
            }
            this.f10705k -= (long) i11;
            this.f10702h.position(Z0() + 1);
            this.f10702h.put(bArr, i10, i11);
        }

        /* access modifiers changed from: package-private */
        public void X0(long j10) {
            switch (n.a0(j10)) {
                case 1:
                    p1(j10);
                    return;
                case 2:
                    u1(j10);
                    return;
                case 3:
                    t1(j10);
                    return;
                case 4:
                    n1(j10);
                    return;
                case 5:
                    m1(j10);
                    return;
                case 6:
                    r1(j10);
                    return;
                case 7:
                    q1(j10);
                    return;
                case 8:
                    l1(j10);
                    return;
                case 9:
                    o1(j10);
                    return;
                case 10:
                    s1(j10);
                    return;
                default:
                    return;
            }
        }

        /* access modifiers changed from: package-private */
        public void b0() {
            if (this.f10702h != null) {
                this.f10690d += a1();
                this.f10702h.position(Z0() + 1);
                this.f10702h = null;
                this.f10705k = 0;
                this.f10704j = 0;
            }
        }

        public void c(int i10, int i11) {
            r0(9);
            x0(i11);
            R0(i10, 5);
        }

        public int c0() {
            return this.f10690d + a1();
        }

        public void f(int i10, String str) {
            int c02 = c0();
            Q0(str);
            r0(10);
            W0(c0() - c02);
            R0(i10, 2);
        }

        public void g(int i10, long j10) {
            r0(15);
            X0(j10);
            R0(i10, 0);
        }

        public void i(int i10, int i11) {
            r0(15);
            F0(i11);
            R0(i10, 0);
        }

        public void n(int i10, long j10) {
            r0(15);
            N0(j10);
            R0(i10, 0);
        }

        public void p(int i10, int i11) {
            r0(10);
            W0(i11);
            R0(i10, 0);
        }

        /* access modifiers changed from: package-private */
        public void r0(int i10) {
            if (f1() < i10) {
                d1(i10);
            }
        }

        /* access modifiers changed from: package-private */
        public void s0(boolean z10) {
            T(z10 ? (byte) 1 : 0);
        }

        public void t(int i10, long j10) {
            r0(13);
            A0(j10);
            R0(i10, 1);
        }

        public void w(int i10, Object obj) throws IOException {
            int c02 = c0();
            q2.a().k(obj, this);
            r0(10);
            W0(c0() - c02);
            R0(i10, 2);
        }

        /* access modifiers changed from: package-private */
        public void x0(int i10) {
            long j10 = this.f10705k;
            this.f10705k = j10 - 1;
            y3.b0(j10, (byte) ((i10 >> 24) & 255));
            long j11 = this.f10705k;
            this.f10705k = j11 - 1;
            y3.b0(j11, (byte) ((i10 >> 16) & 255));
            long j12 = this.f10705k;
            this.f10705k = j12 - 1;
            y3.b0(j12, (byte) ((i10 >> 8) & 255));
            long j13 = this.f10705k;
            this.f10705k = j13 - 1;
            y3.b0(j13, (byte) (i10 & 255));
        }

        public void y(int i10, boolean z10) {
            r0(6);
            T(z10 ? (byte) 1 : 0);
            R0(i10, 0);
        }
    }

    private static final class e extends n {

        /* renamed from: h  reason: collision with root package name */
        private d f10706h;

        /* renamed from: i  reason: collision with root package name */
        private byte[] f10707i;

        /* renamed from: j  reason: collision with root package name */
        private long f10708j;

        /* renamed from: k  reason: collision with root package name */
        private long f10709k;

        /* renamed from: l  reason: collision with root package name */
        private long f10710l;

        /* renamed from: m  reason: collision with root package name */
        private long f10711m;

        /* renamed from: n  reason: collision with root package name */
        private long f10712n;

        e(r rVar, int i10) {
            super(rVar, i10, (a) null);
            b1();
        }

        private int Y0() {
            return (int) this.f10712n;
        }

        static boolean a1() {
            return y3.S();
        }

        private void b1() {
            d1(j0());
        }

        private void c1(int i10) {
            d1(k0(i10));
        }

        private void d1(d dVar) {
            if (dVar.c()) {
                b0();
                this.f10689c.addFirst(dVar);
                this.f10706h = dVar;
                this.f10707i = dVar.a();
                int b10 = dVar.b();
                this.f10709k = (long) (dVar.e() + b10);
                long g10 = (long) (b10 + dVar.g());
                this.f10708j = g10;
                this.f10710l = g10 - 1;
                long j10 = this.f10709k - 1;
                this.f10711m = j10;
                this.f10712n = j10;
                return;
            }
            throw new RuntimeException("Allocator returned non-heap buffer");
        }

        private void f1(int i10) {
            byte[] bArr = this.f10707i;
            long j10 = this.f10712n;
            this.f10712n = j10 - 1;
            y3.d0(bArr, j10, (byte) (i10 >>> 28));
            byte[] bArr2 = this.f10707i;
            long j11 = this.f10712n;
            this.f10712n = j11 - 1;
            y3.d0(bArr2, j11, (byte) (((i10 >>> 21) & 127) | 128));
            byte[] bArr3 = this.f10707i;
            long j12 = this.f10712n;
            this.f10712n = j12 - 1;
            y3.d0(bArr3, j12, (byte) (((i10 >>> 14) & 127) | 128));
            byte[] bArr4 = this.f10707i;
            long j13 = this.f10712n;
            this.f10712n = j13 - 1;
            y3.d0(bArr4, j13, (byte) (((i10 >>> 7) & 127) | 128));
            byte[] bArr5 = this.f10707i;
            long j14 = this.f10712n;
            this.f10712n = j14 - 1;
            y3.d0(bArr5, j14, (byte) ((i10 & 127) | 128));
        }

        private void g1(int i10) {
            byte[] bArr = this.f10707i;
            long j10 = this.f10712n;
            this.f10712n = j10 - 1;
            y3.d0(bArr, j10, (byte) (i10 >>> 21));
            byte[] bArr2 = this.f10707i;
            long j11 = this.f10712n;
            this.f10712n = j11 - 1;
            y3.d0(bArr2, j11, (byte) (((i10 >>> 14) & 127) | 128));
            byte[] bArr3 = this.f10707i;
            long j12 = this.f10712n;
            this.f10712n = j12 - 1;
            y3.d0(bArr3, j12, (byte) (((i10 >>> 7) & 127) | 128));
            byte[] bArr4 = this.f10707i;
            long j13 = this.f10712n;
            this.f10712n = j13 - 1;
            y3.d0(bArr4, j13, (byte) ((i10 & 127) | 128));
        }

        private void h1(int i10) {
            byte[] bArr = this.f10707i;
            long j10 = this.f10712n;
            this.f10712n = j10 - 1;
            y3.d0(bArr, j10, (byte) i10);
        }

        private void i1(int i10) {
            byte[] bArr = this.f10707i;
            long j10 = this.f10712n;
            this.f10712n = j10 - 1;
            y3.d0(bArr, j10, (byte) (i10 >>> 14));
            byte[] bArr2 = this.f10707i;
            long j11 = this.f10712n;
            this.f10712n = j11 - 1;
            y3.d0(bArr2, j11, (byte) (((i10 >>> 7) & 127) | 128));
            byte[] bArr3 = this.f10707i;
            long j12 = this.f10712n;
            this.f10712n = j12 - 1;
            y3.d0(bArr3, j12, (byte) ((i10 & 127) | 128));
        }

        private void j1(int i10) {
            byte[] bArr = this.f10707i;
            long j10 = this.f10712n;
            this.f10712n = j10 - 1;
            y3.d0(bArr, j10, (byte) (i10 >>> 7));
            byte[] bArr2 = this.f10707i;
            long j11 = this.f10712n;
            this.f10712n = j11 - 1;
            y3.d0(bArr2, j11, (byte) ((i10 & 127) | 128));
        }

        private void k1(long j10) {
            byte[] bArr = this.f10707i;
            long j11 = this.f10712n;
            this.f10712n = j11 - 1;
            y3.d0(bArr, j11, (byte) ((int) (j10 >>> 49)));
            byte[] bArr2 = this.f10707i;
            long j12 = this.f10712n;
            this.f10712n = j12 - 1;
            y3.d0(bArr2, j12, (byte) ((int) (((j10 >>> 42) & 127) | 128)));
            byte[] bArr3 = this.f10707i;
            long j13 = this.f10712n;
            this.f10712n = j13 - 1;
            y3.d0(bArr3, j13, (byte) ((int) (((j10 >>> 35) & 127) | 128)));
            byte[] bArr4 = this.f10707i;
            long j14 = this.f10712n;
            this.f10712n = j14 - 1;
            y3.d0(bArr4, j14, (byte) ((int) (((j10 >>> 28) & 127) | 128)));
            byte[] bArr5 = this.f10707i;
            long j15 = this.f10712n;
            this.f10712n = j15 - 1;
            y3.d0(bArr5, j15, (byte) ((int) (((j10 >>> 21) & 127) | 128)));
            byte[] bArr6 = this.f10707i;
            long j16 = this.f10712n;
            this.f10712n = j16 - 1;
            y3.d0(bArr6, j16, (byte) ((int) (((j10 >>> 14) & 127) | 128)));
            byte[] bArr7 = this.f10707i;
            long j17 = this.f10712n;
            this.f10712n = j17 - 1;
            y3.d0(bArr7, j17, (byte) ((int) (((j10 >>> 7) & 127) | 128)));
            byte[] bArr8 = this.f10707i;
            long j18 = this.f10712n;
            this.f10712n = j18 - 1;
            y3.d0(bArr8, j18, (byte) ((int) ((j10 & 127) | 128)));
        }

        private void l1(long j10) {
            byte[] bArr = this.f10707i;
            long j11 = this.f10712n;
            this.f10712n = j11 - 1;
            y3.d0(bArr, j11, (byte) ((int) (j10 >>> 28)));
            byte[] bArr2 = this.f10707i;
            long j12 = this.f10712n;
            this.f10712n = j12 - 1;
            y3.d0(bArr2, j12, (byte) ((int) (((j10 >>> 21) & 127) | 128)));
            byte[] bArr3 = this.f10707i;
            long j13 = this.f10712n;
            this.f10712n = j13 - 1;
            y3.d0(bArr3, j13, (byte) ((int) (((j10 >>> 14) & 127) | 128)));
            byte[] bArr4 = this.f10707i;
            long j14 = this.f10712n;
            this.f10712n = j14 - 1;
            y3.d0(bArr4, j14, (byte) ((int) (((j10 >>> 7) & 127) | 128)));
            byte[] bArr5 = this.f10707i;
            long j15 = this.f10712n;
            this.f10712n = j15 - 1;
            y3.d0(bArr5, j15, (byte) ((int) ((j10 & 127) | 128)));
        }

        private void m1(long j10) {
            byte[] bArr = this.f10707i;
            long j11 = this.f10712n;
            this.f10712n = j11 - 1;
            y3.d0(bArr, j11, (byte) ((int) (j10 >>> 21)));
            byte[] bArr2 = this.f10707i;
            long j12 = this.f10712n;
            this.f10712n = j12 - 1;
            y3.d0(bArr2, j12, (byte) ((int) (((j10 >>> 14) & 127) | 128)));
            byte[] bArr3 = this.f10707i;
            long j13 = this.f10712n;
            this.f10712n = j13 - 1;
            y3.d0(bArr3, j13, (byte) ((int) (((j10 >>> 7) & 127) | 128)));
            byte[] bArr4 = this.f10707i;
            long j14 = this.f10712n;
            this.f10712n = j14 - 1;
            y3.d0(bArr4, j14, (byte) ((int) ((j10 & 127) | 128)));
        }

        private void n1(long j10) {
            byte[] bArr = this.f10707i;
            long j11 = this.f10712n;
            this.f10712n = j11 - 1;
            y3.d0(bArr, j11, (byte) ((int) (j10 >>> 56)));
            byte[] bArr2 = this.f10707i;
            long j12 = this.f10712n;
            this.f10712n = j12 - 1;
            y3.d0(bArr2, j12, (byte) ((int) (((j10 >>> 49) & 127) | 128)));
            byte[] bArr3 = this.f10707i;
            long j13 = this.f10712n;
            this.f10712n = j13 - 1;
            y3.d0(bArr3, j13, (byte) ((int) (((j10 >>> 42) & 127) | 128)));
            byte[] bArr4 = this.f10707i;
            long j14 = this.f10712n;
            this.f10712n = j14 - 1;
            y3.d0(bArr4, j14, (byte) ((int) (((j10 >>> 35) & 127) | 128)));
            byte[] bArr5 = this.f10707i;
            long j15 = this.f10712n;
            this.f10712n = j15 - 1;
            y3.d0(bArr5, j15, (byte) ((int) (((j10 >>> 28) & 127) | 128)));
            byte[] bArr6 = this.f10707i;
            long j16 = this.f10712n;
            this.f10712n = j16 - 1;
            y3.d0(bArr6, j16, (byte) ((int) (((j10 >>> 21) & 127) | 128)));
            byte[] bArr7 = this.f10707i;
            long j17 = this.f10712n;
            this.f10712n = j17 - 1;
            y3.d0(bArr7, j17, (byte) ((int) (((j10 >>> 14) & 127) | 128)));
            byte[] bArr8 = this.f10707i;
            long j18 = this.f10712n;
            this.f10712n = j18 - 1;
            y3.d0(bArr8, j18, (byte) ((int) (((j10 >>> 7) & 127) | 128)));
            byte[] bArr9 = this.f10707i;
            long j19 = this.f10712n;
            this.f10712n = j19 - 1;
            y3.d0(bArr9, j19, (byte) ((int) ((j10 & 127) | 128)));
        }

        private void o1(long j10) {
            byte[] bArr = this.f10707i;
            long j11 = this.f10712n;
            this.f10712n = j11 - 1;
            y3.d0(bArr, j11, (byte) ((int) j10));
        }

        private void p1(long j10) {
            byte[] bArr = this.f10707i;
            long j11 = this.f10712n;
            this.f10712n = j11 - 1;
            y3.d0(bArr, j11, (byte) ((int) (j10 >>> 42)));
            byte[] bArr2 = this.f10707i;
            long j12 = this.f10712n;
            this.f10712n = j12 - 1;
            y3.d0(bArr2, j12, (byte) ((int) (((j10 >>> 35) & 127) | 128)));
            byte[] bArr3 = this.f10707i;
            long j13 = this.f10712n;
            this.f10712n = j13 - 1;
            y3.d0(bArr3, j13, (byte) ((int) (((j10 >>> 28) & 127) | 128)));
            byte[] bArr4 = this.f10707i;
            long j14 = this.f10712n;
            this.f10712n = j14 - 1;
            y3.d0(bArr4, j14, (byte) ((int) (((j10 >>> 21) & 127) | 128)));
            byte[] bArr5 = this.f10707i;
            long j15 = this.f10712n;
            this.f10712n = j15 - 1;
            y3.d0(bArr5, j15, (byte) ((int) (((j10 >>> 14) & 127) | 128)));
            byte[] bArr6 = this.f10707i;
            long j16 = this.f10712n;
            this.f10712n = j16 - 1;
            y3.d0(bArr6, j16, (byte) ((int) (((j10 >>> 7) & 127) | 128)));
            byte[] bArr7 = this.f10707i;
            long j17 = this.f10712n;
            this.f10712n = j17 - 1;
            y3.d0(bArr7, j17, (byte) ((int) ((j10 & 127) | 128)));
        }

        private void q1(long j10) {
            byte[] bArr = this.f10707i;
            long j11 = this.f10712n;
            this.f10712n = j11 - 1;
            y3.d0(bArr, j11, (byte) ((int) (j10 >>> 35)));
            byte[] bArr2 = this.f10707i;
            long j12 = this.f10712n;
            this.f10712n = j12 - 1;
            y3.d0(bArr2, j12, (byte) ((int) (((j10 >>> 28) & 127) | 128)));
            byte[] bArr3 = this.f10707i;
            long j13 = this.f10712n;
            this.f10712n = j13 - 1;
            y3.d0(bArr3, j13, (byte) ((int) (((j10 >>> 21) & 127) | 128)));
            byte[] bArr4 = this.f10707i;
            long j14 = this.f10712n;
            this.f10712n = j14 - 1;
            y3.d0(bArr4, j14, (byte) ((int) (((j10 >>> 14) & 127) | 128)));
            byte[] bArr5 = this.f10707i;
            long j15 = this.f10712n;
            this.f10712n = j15 - 1;
            y3.d0(bArr5, j15, (byte) ((int) (((j10 >>> 7) & 127) | 128)));
            byte[] bArr6 = this.f10707i;
            long j16 = this.f10712n;
            this.f10712n = j16 - 1;
            y3.d0(bArr6, j16, (byte) ((int) ((j10 & 127) | 128)));
        }

        private void r1(long j10) {
            byte[] bArr = this.f10707i;
            long j11 = this.f10712n;
            this.f10712n = j11 - 1;
            y3.d0(bArr, j11, (byte) ((int) (j10 >>> 63)));
            byte[] bArr2 = this.f10707i;
            long j12 = this.f10712n;
            this.f10712n = j12 - 1;
            y3.d0(bArr2, j12, (byte) ((int) (((j10 >>> 56) & 127) | 128)));
            byte[] bArr3 = this.f10707i;
            long j13 = this.f10712n;
            this.f10712n = j13 - 1;
            y3.d0(bArr3, j13, (byte) ((int) (((j10 >>> 49) & 127) | 128)));
            byte[] bArr4 = this.f10707i;
            long j14 = this.f10712n;
            this.f10712n = j14 - 1;
            y3.d0(bArr4, j14, (byte) ((int) (((j10 >>> 42) & 127) | 128)));
            byte[] bArr5 = this.f10707i;
            long j15 = this.f10712n;
            this.f10712n = j15 - 1;
            y3.d0(bArr5, j15, (byte) ((int) (((j10 >>> 35) & 127) | 128)));
            byte[] bArr6 = this.f10707i;
            long j16 = this.f10712n;
            this.f10712n = j16 - 1;
            y3.d0(bArr6, j16, (byte) ((int) (((j10 >>> 28) & 127) | 128)));
            byte[] bArr7 = this.f10707i;
            long j17 = this.f10712n;
            this.f10712n = j17 - 1;
            y3.d0(bArr7, j17, (byte) ((int) (((j10 >>> 21) & 127) | 128)));
            byte[] bArr8 = this.f10707i;
            long j18 = this.f10712n;
            this.f10712n = j18 - 1;
            y3.d0(bArr8, j18, (byte) ((int) (((j10 >>> 14) & 127) | 128)));
            byte[] bArr9 = this.f10707i;
            long j19 = this.f10712n;
            this.f10712n = j19 - 1;
            y3.d0(bArr9, j19, (byte) ((int) (((j10 >>> 7) & 127) | 128)));
            byte[] bArr10 = this.f10707i;
            long j20 = this.f10712n;
            this.f10712n = j20 - 1;
            y3.d0(bArr10, j20, (byte) ((int) ((j10 & 127) | 128)));
        }

        private void s1(long j10) {
            byte[] bArr = this.f10707i;
            long j11 = this.f10712n;
            this.f10712n = j11 - 1;
            y3.d0(bArr, j11, (byte) (((int) j10) >>> 14));
            byte[] bArr2 = this.f10707i;
            long j12 = this.f10712n;
            this.f10712n = j12 - 1;
            y3.d0(bArr2, j12, (byte) ((int) (((j10 >>> 7) & 127) | 128)));
            byte[] bArr3 = this.f10707i;
            long j13 = this.f10712n;
            this.f10712n = j13 - 1;
            y3.d0(bArr3, j13, (byte) ((int) ((j10 & 127) | 128)));
        }

        private void t1(long j10) {
            byte[] bArr = this.f10707i;
            long j11 = this.f10712n;
            this.f10712n = j11 - 1;
            y3.d0(bArr, j11, (byte) ((int) (j10 >>> 7)));
            byte[] bArr2 = this.f10707i;
            long j12 = this.f10712n;
            this.f10712n = j12 - 1;
            y3.d0(bArr2, j12, (byte) ((((int) j10) & 127) | 128));
        }

        public void A(int i10) {
            R0(i10, 3);
        }

        /* access modifiers changed from: package-private */
        public void A0(long j10) {
            byte[] bArr = this.f10707i;
            long j11 = this.f10712n;
            this.f10712n = j11 - 1;
            y3.d0(bArr, j11, (byte) (((int) (j10 >> 56)) & 255));
            byte[] bArr2 = this.f10707i;
            long j12 = this.f10712n;
            this.f10712n = j12 - 1;
            y3.d0(bArr2, j12, (byte) (((int) (j10 >> 48)) & 255));
            byte[] bArr3 = this.f10707i;
            long j13 = this.f10712n;
            this.f10712n = j13 - 1;
            y3.d0(bArr3, j13, (byte) (((int) (j10 >> 40)) & 255));
            byte[] bArr4 = this.f10707i;
            long j14 = this.f10712n;
            this.f10712n = j14 - 1;
            y3.d0(bArr4, j14, (byte) (((int) (j10 >> 32)) & 255));
            byte[] bArr5 = this.f10707i;
            long j15 = this.f10712n;
            this.f10712n = j15 - 1;
            y3.d0(bArr5, j15, (byte) (((int) (j10 >> 24)) & 255));
            byte[] bArr6 = this.f10707i;
            long j16 = this.f10712n;
            this.f10712n = j16 - 1;
            y3.d0(bArr6, j16, (byte) (((int) (j10 >> 16)) & 255));
            byte[] bArr7 = this.f10707i;
            long j17 = this.f10712n;
            this.f10712n = j17 - 1;
            y3.d0(bArr7, j17, (byte) (((int) (j10 >> 8)) & 255));
            byte[] bArr8 = this.f10707i;
            long j18 = this.f10712n;
            this.f10712n = j18 - 1;
            y3.d0(bArr8, j18, (byte) (((int) j10) & 255));
        }

        public void E(int i10, Object obj) throws IOException {
            R0(i10, 4);
            q2.a().k(obj, this);
            R0(i10, 3);
        }

        /* access modifiers changed from: package-private */
        public void F0(int i10) {
            if (i10 >= 0) {
                W0(i10);
            } else {
                X0((long) i10);
            }
        }

        public void G(int i10) {
            R0(i10, 4);
        }

        /* access modifiers changed from: package-private */
        public void K0(int i10) {
            W0(CodedOutputStream.c1(i10));
        }

        public void L(int i10, int i11) {
            r0(10);
            K0(i11);
            R0(i10, 0);
        }

        /* access modifiers changed from: package-private */
        public void N0(long j10) {
            X0(CodedOutputStream.d1(j10));
        }

        public void O(int i10, ByteString byteString) {
            try {
                byteString.writeToReverse(this);
                r0(10);
                W0(byteString.size());
                R0(i10, 2);
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        }

        public void P(int i10, Object obj, w2 w2Var) throws IOException {
            int c02 = c0();
            w2Var.g(obj, this);
            r0(10);
            W0(c0() - c02);
            R0(i10, 2);
        }

        /* access modifiers changed from: package-private */
        public void Q0(String str) {
            char charAt;
            r0(str.length());
            int length = str.length();
            while (true) {
                length--;
                if (length >= 0 && (charAt = str.charAt(length)) < 128) {
                    byte[] bArr = this.f10707i;
                    long j10 = this.f10712n;
                    this.f10712n = j10 - 1;
                    y3.d0(bArr, j10, (byte) charAt);
                }
            }
            if (length != -1) {
                while (length >= 0) {
                    char charAt2 = str.charAt(length);
                    if (charAt2 < 128) {
                        long j11 = this.f10712n;
                        if (j11 > this.f10710l) {
                            byte[] bArr2 = this.f10707i;
                            this.f10712n = j11 - 1;
                            y3.d0(bArr2, j11, (byte) charAt2);
                            length--;
                        }
                    }
                    if (charAt2 < 2048) {
                        long j12 = this.f10712n;
                        if (j12 > this.f10708j) {
                            byte[] bArr3 = this.f10707i;
                            this.f10712n = j12 - 1;
                            y3.d0(bArr3, j12, (byte) ((charAt2 & '?') | 128));
                            byte[] bArr4 = this.f10707i;
                            long j13 = this.f10712n;
                            this.f10712n = j13 - 1;
                            y3.d0(bArr4, j13, (byte) ((charAt2 >>> 6) | 960));
                            length--;
                        }
                    }
                    if (charAt2 < 55296 || 57343 < charAt2) {
                        long j14 = this.f10712n;
                        if (j14 > this.f10708j + 1) {
                            byte[] bArr5 = this.f10707i;
                            this.f10712n = j14 - 1;
                            y3.d0(bArr5, j14, (byte) ((charAt2 & '?') | 128));
                            byte[] bArr6 = this.f10707i;
                            long j15 = this.f10712n;
                            this.f10712n = j15 - 1;
                            y3.d0(bArr6, j15, (byte) (((charAt2 >>> 6) & 63) | 128));
                            byte[] bArr7 = this.f10707i;
                            long j16 = this.f10712n;
                            this.f10712n = j16 - 1;
                            y3.d0(bArr7, j16, (byte) ((charAt2 >>> 12) | h.G));
                            length--;
                        }
                    }
                    if (this.f10712n > this.f10708j + 2) {
                        if (length != 0) {
                            char charAt3 = str.charAt(length - 1);
                            if (Character.isSurrogatePair(charAt3, charAt2)) {
                                length--;
                                int codePoint = Character.toCodePoint(charAt3, charAt2);
                                byte[] bArr8 = this.f10707i;
                                long j17 = this.f10712n;
                                this.f10712n = j17 - 1;
                                y3.d0(bArr8, j17, (byte) ((codePoint & 63) | 128));
                                byte[] bArr9 = this.f10707i;
                                long j18 = this.f10712n;
                                this.f10712n = j18 - 1;
                                y3.d0(bArr9, j18, (byte) (((codePoint >>> 6) & 63) | 128));
                                byte[] bArr10 = this.f10707i;
                                long j19 = this.f10712n;
                                this.f10712n = j19 - 1;
                                y3.d0(bArr10, j19, (byte) (((codePoint >>> 12) & 63) | 128));
                                byte[] bArr11 = this.f10707i;
                                long j20 = this.f10712n;
                                this.f10712n = j20 - 1;
                                y3.d0(bArr11, j20, (byte) ((codePoint >>> 18) | 240));
                            }
                        }
                        throw new Utf8.UnpairedSurrogateException(length - 1, length);
                    }
                    r0(length);
                    length++;
                    length--;
                }
            }
        }

        public void R(int i10, Object obj, w2 w2Var) throws IOException {
            R0(i10, 4);
            w2Var.g(obj, this);
            R0(i10, 3);
        }

        /* access modifiers changed from: package-private */
        public void R0(int i10, int i11) {
            W0(WireFormat.c(i10, i11));
        }

        public void T(byte b10) {
            byte[] bArr = this.f10707i;
            long j10 = this.f10712n;
            this.f10712n = j10 - 1;
            y3.d0(bArr, j10, b10);
        }

        public void U(ByteBuffer byteBuffer) {
            int remaining = byteBuffer.remaining();
            r0(remaining);
            this.f10712n -= (long) remaining;
            byteBuffer.get(this.f10707i, Y0() + 1, remaining);
        }

        public void V(byte[] bArr, int i10, int i11) {
            if (i10 < 0 || i10 + i11 > bArr.length) {
                throw new ArrayIndexOutOfBoundsException(String.format("value.length=%d, offset=%d, length=%d", new Object[]{Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i11)}));
            }
            r0(i11);
            this.f10712n -= (long) i11;
            System.arraycopy(bArr, i10, this.f10707i, Y0() + 1, i11);
        }

        public void W(ByteBuffer byteBuffer) {
            int remaining = byteBuffer.remaining();
            if (e1() < remaining) {
                this.f10690d += remaining;
                this.f10689c.addFirst(d.j(byteBuffer));
                b1();
            }
            this.f10712n -= (long) remaining;
            byteBuffer.get(this.f10707i, Y0() + 1, remaining);
        }

        /* access modifiers changed from: package-private */
        public void W0(int i10) {
            if ((i10 & -128) == 0) {
                h1(i10);
            } else if ((i10 & -16384) == 0) {
                j1(i10);
            } else if ((-2097152 & i10) == 0) {
                i1(i10);
            } else if ((-268435456 & i10) == 0) {
                g1(i10);
            } else {
                f1(i10);
            }
        }

        public void X(byte[] bArr, int i10, int i11) {
            if (i10 < 0 || i10 + i11 > bArr.length) {
                throw new ArrayIndexOutOfBoundsException(String.format("value.length=%d, offset=%d, length=%d", new Object[]{Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i11)}));
            } else if (e1() < i11) {
                this.f10690d += i11;
                this.f10689c.addFirst(d.l(bArr, i10, i11));
                b1();
            } else {
                this.f10712n -= (long) i11;
                System.arraycopy(bArr, i10, this.f10707i, Y0() + 1, i11);
            }
        }

        /* access modifiers changed from: package-private */
        public void X0(long j10) {
            switch (n.a0(j10)) {
                case 1:
                    o1(j10);
                    return;
                case 2:
                    t1(j10);
                    return;
                case 3:
                    s1(j10);
                    return;
                case 4:
                    m1(j10);
                    return;
                case 5:
                    l1(j10);
                    return;
                case 6:
                    q1(j10);
                    return;
                case 7:
                    p1(j10);
                    return;
                case 8:
                    k1(j10);
                    return;
                case 9:
                    n1(j10);
                    return;
                case 10:
                    r1(j10);
                    return;
                default:
                    return;
            }
        }

        /* access modifiers changed from: package-private */
        public int Z0() {
            return (int) (this.f10711m - this.f10712n);
        }

        /* access modifiers changed from: package-private */
        public void b0() {
            if (this.f10706h != null) {
                this.f10690d += Z0();
                this.f10706h.h((Y0() - this.f10706h.b()) + 1);
                this.f10706h = null;
                this.f10712n = 0;
                this.f10711m = 0;
            }
        }

        public void c(int i10, int i11) {
            r0(9);
            x0(i11);
            R0(i10, 5);
        }

        public int c0() {
            return this.f10690d + Z0();
        }

        /* access modifiers changed from: package-private */
        public int e1() {
            return (int) (this.f10712n - this.f10710l);
        }

        public void f(int i10, String str) {
            int c02 = c0();
            Q0(str);
            r0(10);
            W0(c0() - c02);
            R0(i10, 2);
        }

        public void g(int i10, long j10) {
            r0(15);
            X0(j10);
            R0(i10, 0);
        }

        public void i(int i10, int i11) {
            r0(15);
            F0(i11);
            R0(i10, 0);
        }

        public void n(int i10, long j10) {
            r0(15);
            N0(j10);
            R0(i10, 0);
        }

        public void p(int i10, int i11) {
            r0(10);
            W0(i11);
            R0(i10, 0);
        }

        /* access modifiers changed from: package-private */
        public void r0(int i10) {
            if (e1() < i10) {
                c1(i10);
            }
        }

        /* access modifiers changed from: package-private */
        public void s0(boolean z10) {
            T(z10 ? (byte) 1 : 0);
        }

        public void t(int i10, long j10) {
            r0(13);
            A0(j10);
            R0(i10, 1);
        }

        public void w(int i10, Object obj) throws IOException {
            int c02 = c0();
            q2.a().k(obj, this);
            r0(10);
            W0(c0() - c02);
            R0(i10, 2);
        }

        /* access modifiers changed from: package-private */
        public void x0(int i10) {
            byte[] bArr = this.f10707i;
            long j10 = this.f10712n;
            this.f10712n = j10 - 1;
            y3.d0(bArr, j10, (byte) ((i10 >> 24) & 255));
            byte[] bArr2 = this.f10707i;
            long j11 = this.f10712n;
            this.f10712n = j11 - 1;
            y3.d0(bArr2, j11, (byte) ((i10 >> 16) & 255));
            byte[] bArr3 = this.f10707i;
            long j12 = this.f10712n;
            this.f10712n = j12 - 1;
            y3.d0(bArr3, j12, (byte) ((i10 >> 8) & 255));
            byte[] bArr4 = this.f10707i;
            long j13 = this.f10712n;
            this.f10712n = j13 - 1;
            y3.d0(bArr4, j13, (byte) (i10 & 255));
        }

        public void y(int i10, boolean z10) {
            r0(6);
            T(z10 ? (byte) 1 : 0);
            R0(i10, 0);
        }
    }

    private n(r rVar, int i10) {
        this.f10689c = new ArrayDeque<>(4);
        if (i10 > 0) {
            this.f10687a = (r) h1.e(rVar, "alloc");
            this.f10688b = i10;
            return;
        }
        throw new IllegalArgumentException("chunkSize must be > 0");
    }

    /* synthetic */ n(r rVar, int i10, a aVar) {
        this(rVar, i10);
    }

    private final void B0(int i10, q1 q1Var, boolean z10) throws IOException {
        if (z10) {
            r0((q1Var.size() * 8) + 10);
            int c02 = c0();
            for (int size = q1Var.size() - 1; size >= 0; size--) {
                A0(q1Var.getLong(size));
            }
            W0(c0() - c02);
            R0(i10, 2);
            return;
        }
        for (int size2 = q1Var.size() - 1; size2 >= 0; size2--) {
            t(i10, q1Var.getLong(size2));
        }
    }

    private final void C0(int i10, List<Long> list, boolean z10) throws IOException {
        if (z10) {
            r0((list.size() * 8) + 10);
            int c02 = c0();
            for (int size = list.size() - 1; size >= 0; size--) {
                A0(list.get(size).longValue());
            }
            W0(c0() - c02);
            R0(i10, 2);
            return;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            t(i10, list.get(size2).longValue());
        }
    }

    private final void D0(int i10, y0 y0Var, boolean z10) throws IOException {
        if (z10) {
            r0((y0Var.size() * 4) + 10);
            int c02 = c0();
            for (int size = y0Var.size() - 1; size >= 0; size--) {
                x0(Float.floatToRawIntBits(y0Var.getFloat(size)));
            }
            W0(c0() - c02);
            R0(i10, 2);
            return;
        }
        for (int size2 = y0Var.size() - 1; size2 >= 0; size2--) {
            F(i10, y0Var.getFloat(size2));
        }
    }

    private final void E0(int i10, List<Float> list, boolean z10) throws IOException {
        if (z10) {
            r0((list.size() * 4) + 10);
            int c02 = c0();
            for (int size = list.size() - 1; size >= 0; size--) {
                x0(Float.floatToRawIntBits(list.get(size).floatValue()));
            }
            W0(c0() - c02);
            R0(i10, 2);
            return;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            F(i10, list.get(size2).floatValue());
        }
    }

    private final void G0(int i10, g1 g1Var, boolean z10) throws IOException {
        if (z10) {
            r0((g1Var.size() * 10) + 10);
            int c02 = c0();
            for (int size = g1Var.size() - 1; size >= 0; size--) {
                F0(g1Var.getInt(size));
            }
            W0(c0() - c02);
            R0(i10, 2);
            return;
        }
        for (int size2 = g1Var.size() - 1; size2 >= 0; size2--) {
            i(i10, g1Var.getInt(size2));
        }
    }

    private final void H0(int i10, List<Integer> list, boolean z10) throws IOException {
        if (z10) {
            r0((list.size() * 10) + 10);
            int c02 = c0();
            for (int size = list.size() - 1; size >= 0; size--) {
                F0(list.get(size).intValue());
            }
            W0(c0() - c02);
            R0(i10, 2);
            return;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            i(i10, list.get(size2).intValue());
        }
    }

    private void I0(int i10, Object obj) throws IOException {
        if (obj instanceof String) {
            f(i10, (String) obj);
        } else {
            O(i10, (ByteString) obj);
        }
    }

    static final void J0(Writer writer, int i10, WireFormat.FieldType fieldType, Object obj) throws IOException {
        int intValue;
        switch (a.f10691a[fieldType.ordinal()]) {
            case 1:
                writer.y(i10, ((Boolean) obj).booleanValue());
                return;
            case 2:
                writer.c(i10, ((Integer) obj).intValue());
                return;
            case 3:
                writer.t(i10, ((Long) obj).longValue());
                return;
            case 4:
                writer.i(i10, ((Integer) obj).intValue());
                return;
            case 5:
                writer.x(i10, ((Long) obj).longValue());
                return;
            case 6:
                writer.z(i10, ((Integer) obj).intValue());
                return;
            case 7:
                writer.j(i10, ((Long) obj).longValue());
                return;
            case 8:
                writer.L(i10, ((Integer) obj).intValue());
                return;
            case 9:
                writer.n(i10, ((Long) obj).longValue());
                return;
            case 10:
                writer.f(i10, (String) obj);
                return;
            case 11:
                writer.p(i10, ((Integer) obj).intValue());
                return;
            case 12:
                writer.g(i10, ((Long) obj).longValue());
                return;
            case 13:
                writer.F(i10, ((Float) obj).floatValue());
                return;
            case 14:
                writer.q(i10, ((Double) obj).doubleValue());
                return;
            case 15:
                writer.w(i10, obj);
                return;
            case 16:
                writer.O(i10, (ByteString) obj);
                return;
            case 17:
                if (obj instanceof h1.c) {
                    intValue = ((h1.c) obj).getNumber();
                } else if (obj instanceof Integer) {
                    intValue = ((Integer) obj).intValue();
                } else {
                    throw new IllegalArgumentException("Unexpected type for enum in map.");
                }
                writer.I(i10, intValue);
                return;
            default:
                throw new IllegalArgumentException("Unsupported map value type for: " + fieldType);
        }
    }

    private final void L0(int i10, g1 g1Var, boolean z10) throws IOException {
        if (z10) {
            r0((g1Var.size() * 5) + 10);
            int c02 = c0();
            for (int size = g1Var.size() - 1; size >= 0; size--) {
                K0(g1Var.getInt(size));
            }
            W0(c0() - c02);
            R0(i10, 2);
            return;
        }
        for (int size2 = g1Var.size() - 1; size2 >= 0; size2--) {
            L(i10, g1Var.getInt(size2));
        }
    }

    private final void M0(int i10, List<Integer> list, boolean z10) throws IOException {
        if (z10) {
            r0((list.size() * 5) + 10);
            int c02 = c0();
            for (int size = list.size() - 1; size >= 0; size--) {
                K0(list.get(size).intValue());
            }
            W0(c0() - c02);
            R0(i10, 2);
            return;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            L(i10, list.get(size2).intValue());
        }
    }

    private final void O0(int i10, q1 q1Var, boolean z10) throws IOException {
        if (z10) {
            r0((q1Var.size() * 10) + 10);
            int c02 = c0();
            for (int size = q1Var.size() - 1; size >= 0; size--) {
                N0(q1Var.getLong(size));
            }
            W0(c0() - c02);
            R0(i10, 2);
            return;
        }
        for (int size2 = q1Var.size() - 1; size2 >= 0; size2--) {
            n(i10, q1Var.getLong(size2));
        }
    }

    private final void P0(int i10, List<Long> list, boolean z10) throws IOException {
        if (z10) {
            r0((list.size() * 10) + 10);
            int c02 = c0();
            for (int size = list.size() - 1; size >= 0; size--) {
                N0(list.get(size).longValue());
            }
            W0(c0() - c02);
            R0(i10, 2);
            return;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            n(i10, list.get(size2).longValue());
        }
    }

    private final void S0(int i10, g1 g1Var, boolean z10) throws IOException {
        if (z10) {
            r0((g1Var.size() * 5) + 10);
            int c02 = c0();
            for (int size = g1Var.size() - 1; size >= 0; size--) {
                W0(g1Var.getInt(size));
            }
            W0(c0() - c02);
            R0(i10, 2);
            return;
        }
        for (int size2 = g1Var.size() - 1; size2 >= 0; size2--) {
            p(i10, g1Var.getInt(size2));
        }
    }

    private final void T0(int i10, List<Integer> list, boolean z10) throws IOException {
        if (z10) {
            r0((list.size() * 5) + 10);
            int c02 = c0();
            for (int size = list.size() - 1; size >= 0; size--) {
                W0(list.get(size).intValue());
            }
            W0(c0() - c02);
            R0(i10, 2);
            return;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            p(i10, list.get(size2).intValue());
        }
    }

    private final void U0(int i10, q1 q1Var, boolean z10) throws IOException {
        if (z10) {
            r0((q1Var.size() * 10) + 10);
            int c02 = c0();
            for (int size = q1Var.size() - 1; size >= 0; size--) {
                X0(q1Var.getLong(size));
            }
            W0(c0() - c02);
            R0(i10, 2);
            return;
        }
        for (int size2 = q1Var.size() - 1; size2 >= 0; size2--) {
            g(i10, q1Var.getLong(size2));
        }
    }

    private final void V0(int i10, List<Long> list, boolean z10) throws IOException {
        if (z10) {
            r0((list.size() * 10) + 10);
            int c02 = c0();
            for (int size = list.size() - 1; size >= 0; size--) {
                X0(list.get(size).longValue());
            }
            W0(c0() - c02);
            R0(i10, 2);
            return;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            g(i10, list.get(size2).longValue());
        }
    }

    /* access modifiers changed from: private */
    public static byte a0(long j10) {
        byte b10;
        if ((-128 & j10) == 0) {
            return 1;
        }
        if (j10 < 0) {
            return 10;
        }
        if ((-34359738368L & j10) != 0) {
            b10 = (byte) 6;
            j10 >>>= 28;
        } else {
            b10 = 2;
        }
        if ((-2097152 & j10) != 0) {
            b10 = (byte) (b10 + 2);
            j10 >>>= 14;
        }
        return (j10 & -16384) != 0 ? (byte) (b10 + 1) : b10;
    }

    static boolean d0() {
        return d.b1();
    }

    static boolean e0() {
        return e.a1();
    }

    public static n h0(r rVar) {
        return i0(rVar, 4096);
    }

    public static n i0(r rVar, int i10) {
        return d0() ? p0(rVar, i10) : n0(rVar, i10);
    }

    public static n l0(r rVar) {
        return m0(rVar, 4096);
    }

    public static n m0(r rVar, int i10) {
        return e0() ? q0(rVar, i10) : o0(rVar, i10);
    }

    static n n0(r rVar, int i10) {
        return new b(rVar, i10);
    }

    static n o0(r rVar, int i10) {
        return new c(rVar, i10);
    }

    static n p0(r rVar, int i10) {
        if (d0()) {
            return new d(rVar, i10);
        }
        throw new UnsupportedOperationException("Unsafe operations not supported");
    }

    static n q0(r rVar, int i10) {
        if (e0()) {
            return new e(rVar, i10);
        }
        throw new UnsupportedOperationException("Unsafe operations not supported");
    }

    private final void t0(int i10, q qVar, boolean z10) throws IOException {
        if (z10) {
            r0(qVar.size() + 10);
            int c02 = c0();
            for (int size = qVar.size() - 1; size >= 0; size--) {
                s0(qVar.getBoolean(size));
            }
            W0(c0() - c02);
            R0(i10, 2);
            return;
        }
        for (int size2 = qVar.size() - 1; size2 >= 0; size2--) {
            y(i10, qVar.getBoolean(size2));
        }
    }

    private final void u0(int i10, List<Boolean> list, boolean z10) throws IOException {
        if (z10) {
            r0(list.size() + 10);
            int c02 = c0();
            for (int size = list.size() - 1; size >= 0; size--) {
                s0(list.get(size).booleanValue());
            }
            W0(c0() - c02);
            R0(i10, 2);
            return;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            y(i10, list.get(size2).booleanValue());
        }
    }

    private final void v0(int i10, z zVar, boolean z10) throws IOException {
        if (z10) {
            r0((zVar.size() * 8) + 10);
            int c02 = c0();
            for (int size = zVar.size() - 1; size >= 0; size--) {
                A0(Double.doubleToRawLongBits(zVar.getDouble(size)));
            }
            W0(c0() - c02);
            R0(i10, 2);
            return;
        }
        for (int size2 = zVar.size() - 1; size2 >= 0; size2--) {
            q(i10, zVar.getDouble(size2));
        }
    }

    private final void w0(int i10, List<Double> list, boolean z10) throws IOException {
        if (z10) {
            r0((list.size() * 8) + 10);
            int c02 = c0();
            for (int size = list.size() - 1; size >= 0; size--) {
                A0(Double.doubleToRawLongBits(list.get(size).doubleValue()));
            }
            W0(c0() - c02);
            R0(i10, 2);
            return;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            q(i10, list.get(size2).doubleValue());
        }
    }

    private final void y0(int i10, g1 g1Var, boolean z10) throws IOException {
        if (z10) {
            r0((g1Var.size() * 4) + 10);
            int c02 = c0();
            for (int size = g1Var.size() - 1; size >= 0; size--) {
                x0(g1Var.getInt(size));
            }
            W0(c0() - c02);
            R0(i10, 2);
            return;
        }
        for (int size2 = g1Var.size() - 1; size2 >= 0; size2--) {
            c(i10, g1Var.getInt(size2));
        }
    }

    private final void z0(int i10, List<Integer> list, boolean z10) throws IOException {
        if (z10) {
            r0((list.size() * 4) + 10);
            int c02 = c0();
            for (int size = list.size() - 1; size >= 0; size--) {
                x0(list.get(size).intValue());
            }
            W0(c0() - c02);
            R0(i10, 2);
            return;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            c(i10, list.get(size2).intValue());
        }
    }

    /* access modifiers changed from: package-private */
    public abstract void A0(long j10);

    public final void B(int i10, List<Long> list, boolean z10) throws IOException {
        if (list instanceof q1) {
            B0(i10, (q1) list, z10);
        } else {
            C0(i10, list, z10);
        }
    }

    public final void C(int i10, List<Integer> list, boolean z10) throws IOException {
        k(i10, list, z10);
    }

    public final void D(int i10, List<Boolean> list, boolean z10) throws IOException {
        if (list instanceof q) {
            t0(i10, (q) list, z10);
        } else {
            u0(i10, list, z10);
        }
    }

    public final void F(int i10, float f10) throws IOException {
        c(i10, Float.floatToRawIntBits(f10));
    }

    /* access modifiers changed from: package-private */
    public abstract void F0(int i10);

    public final void H(int i10, List<Integer> list, boolean z10) throws IOException {
        if (list instanceof g1) {
            L0(i10, (g1) list, z10);
        } else {
            M0(i10, list, z10);
        }
    }

    public final void I(int i10, int i11) throws IOException {
        i(i10, i11);
    }

    public final void J(int i10, List<Long> list, boolean z10) throws IOException {
        s(i10, list, z10);
    }

    public final void K(int i10, List<Double> list, boolean z10) throws IOException {
        if (list instanceof z) {
            v0(i10, (z) list, z10);
        } else {
            w0(i10, list, z10);
        }
    }

    /* access modifiers changed from: package-private */
    public abstract void K0(int i10);

    public final void M(int i10, List<ByteString> list) throws IOException {
        for (int size = list.size() - 1; size >= 0; size--) {
            O(i10, list.get(size));
        }
    }

    public final void N(int i10, List<?> list, w2 w2Var) throws IOException {
        for (int size = list.size() - 1; size >= 0; size--) {
            R(i10, list.get(size), w2Var);
        }
    }

    /* access modifiers changed from: package-private */
    public abstract void N0(long j10);

    public <K, V> void Q(int i10, s1.b<K, V> bVar, Map<K, V> map) throws IOException {
        for (Map.Entry next : map.entrySet()) {
            int c02 = c0();
            J0(this, 2, bVar.f10790c, next.getValue());
            J0(this, 1, bVar.f10788a, next.getKey());
            W0(c0() - c02);
            R0(i10, 2);
        }
    }

    /* access modifiers changed from: package-private */
    public abstract void Q0(String str);

    /* access modifiers changed from: package-private */
    public abstract void R0(int i10, int i11);

    public final void S(int i10, List<?> list, w2 w2Var) throws IOException {
        for (int size = list.size() - 1; size >= 0; size--) {
            P(i10, list.get(size), w2Var);
        }
    }

    /* access modifiers changed from: package-private */
    public abstract void W0(int i10);

    /* access modifiers changed from: package-private */
    public abstract void X0(long j10);

    public final Queue<d> Z() {
        b0();
        return this.f10689c;
    }

    public final void a(int i10, List<Float> list, boolean z10) throws IOException {
        if (list instanceof y0) {
            D0(i10, (y0) list, z10);
        } else {
            E0(i10, list, z10);
        }
    }

    public final void b(int i10, Object obj) throws IOException {
        R0(1, 4);
        if (obj instanceof ByteString) {
            O(3, (ByteString) obj);
        } else {
            w(3, obj);
        }
        p(2, i10);
        R0(1, 3);
    }

    /* access modifiers changed from: package-private */
    public abstract void b0();

    public abstract int c0();

    public final void d(int i10, List<?> list) throws IOException {
        for (int size = list.size() - 1; size >= 0; size--) {
            E(i10, list.get(size));
        }
    }

    public final void e(int i10, List<String> list) throws IOException {
        if (list instanceof m1) {
            m1 m1Var = (m1) list;
            for (int size = list.size() - 1; size >= 0; size--) {
                I0(i10, m1Var.U(size));
            }
            return;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            f(i10, list.get(size2));
        }
    }

    /* access modifiers changed from: package-private */
    public final d f0() {
        return this.f10687a.a(this.f10688b);
    }

    /* access modifiers changed from: package-private */
    public final d g0(int i10) {
        return this.f10687a.a(Math.max(i10, this.f10688b));
    }

    public final void h(int i10, List<Integer> list, boolean z10) throws IOException {
        if (list instanceof g1) {
            G0(i10, (g1) list, z10);
        } else {
            H0(i10, list, z10);
        }
    }

    public final void j(int i10, long j10) throws IOException {
        t(i10, j10);
    }

    /* access modifiers changed from: package-private */
    public final d j0() {
        return this.f10687a.b(this.f10688b);
    }

    public final void k(int i10, List<Integer> list, boolean z10) throws IOException {
        if (list instanceof g1) {
            y0(i10, (g1) list, z10);
        } else {
            z0(i10, list, z10);
        }
    }

    /* access modifiers changed from: package-private */
    public final d k0(int i10) {
        return this.f10687a.b(Math.max(i10, this.f10688b));
    }

    public final void l(int i10, List<Integer> list, boolean z10) throws IOException {
        if (list instanceof g1) {
            S0(i10, (g1) list, z10);
        } else {
            T0(i10, list, z10);
        }
    }

    public final void m(int i10, List<Long> list, boolean z10) throws IOException {
        if (list instanceof q1) {
            O0(i10, (q1) list, z10);
        } else {
            P0(i10, list, z10);
        }
    }

    public final void o(int i10, List<Integer> list, boolean z10) throws IOException {
        h(i10, list, z10);
    }

    public final void q(int i10, double d10) throws IOException {
        t(i10, Double.doubleToRawLongBits(d10));
    }

    public final void r(int i10, List<Long> list, boolean z10) throws IOException {
        B(i10, list, z10);
    }

    /* access modifiers changed from: package-private */
    public abstract void r0(int i10);

    public final void s(int i10, List<Long> list, boolean z10) throws IOException {
        if (list instanceof q1) {
            U0(i10, (q1) list, z10);
        } else {
            V0(i10, list, z10);
        }
    }

    /* access modifiers changed from: package-private */
    public abstract void s0(boolean z10);

    public final Writer.FieldOrder u() {
        return Writer.FieldOrder.DESCENDING;
    }

    public final void v(int i10, List<?> list) throws IOException {
        for (int size = list.size() - 1; size >= 0; size--) {
            w(i10, list.get(size));
        }
    }

    public final void x(int i10, long j10) throws IOException {
        g(i10, j10);
    }

    /* access modifiers changed from: package-private */
    public abstract void x0(int i10);

    public final void z(int i10, int i11) throws IOException {
        c(i10, i11);
    }
}
