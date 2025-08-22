package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.y1;
import com.tplink.tpm5.component.more.voip.voicemail.view.VoiceSettingInputFragment;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.n;

public abstract class w {

    /* renamed from: f  reason: collision with root package name */
    private static final int f10810f = 4096;

    /* renamed from: g  reason: collision with root package name */
    private static final int f10811g = 100;

    /* renamed from: h  reason: collision with root package name */
    private static final int f10812h = Integer.MAX_VALUE;

    /* renamed from: a  reason: collision with root package name */
    int f10813a;

    /* renamed from: b  reason: collision with root package name */
    int f10814b;

    /* renamed from: c  reason: collision with root package name */
    int f10815c;

    /* renamed from: d  reason: collision with root package name */
    x f10816d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f10817e;

    private static final class b extends w {

        /* renamed from: i  reason: collision with root package name */
        private final byte[] f10818i;

        /* renamed from: j  reason: collision with root package name */
        private final boolean f10819j;

        /* renamed from: k  reason: collision with root package name */
        private int f10820k;

        /* renamed from: l  reason: collision with root package name */
        private int f10821l;

        /* renamed from: m  reason: collision with root package name */
        private int f10822m;

        /* renamed from: n  reason: collision with root package name */
        private int f10823n;

        /* renamed from: o  reason: collision with root package name */
        private int f10824o;

        /* renamed from: p  reason: collision with root package name */
        private boolean f10825p;

        /* renamed from: q  reason: collision with root package name */
        private int f10826q;

        private b(byte[] bArr, int i10, int i11, boolean z10) {
            super();
            this.f10826q = Integer.MAX_VALUE;
            this.f10818i = bArr;
            this.f10820k = i11 + i10;
            this.f10822m = i10;
            this.f10823n = i10;
            this.f10819j = z10;
        }

        private void m0() {
            int i10 = this.f10820k + this.f10821l;
            this.f10820k = i10;
            int i11 = i10 - this.f10823n;
            int i12 = this.f10826q;
            if (i11 > i12) {
                int i13 = i11 - i12;
                this.f10821l = i13;
                this.f10820k = i10 - i13;
                return;
            }
            this.f10821l = 0;
        }

        private void n0() throws IOException {
            if (this.f10820k - this.f10822m >= 10) {
                o0();
            } else {
                p0();
            }
        }

        private void o0() throws IOException {
            int i10 = 0;
            while (i10 < 10) {
                byte[] bArr = this.f10818i;
                int i11 = this.f10822m;
                this.f10822m = i11 + 1;
                if (bArr[i11] < 0) {
                    i10++;
                } else {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private void p0() throws IOException {
            int i10 = 0;
            while (i10 < 10) {
                if (J() < 0) {
                    i10++;
                } else {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        public int A() throws IOException {
            return L();
        }

        public long B() throws IOException {
            return M();
        }

        public float C() throws IOException {
            return Float.intBitsToFloat(L());
        }

        public <T extends y1> T D(int i10, o2<T> o2Var, o0 o0Var) throws IOException {
            int i11 = this.f10813a;
            if (i11 < this.f10814b) {
                this.f10813a = i11 + 1;
                T t10 = (y1) o2Var.z(this, o0Var);
                a(WireFormat.c(i10, 4));
                this.f10813a--;
                return t10;
            }
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }

        public void E(int i10, y1.a aVar, o0 o0Var) throws IOException {
            int i11 = this.f10813a;
            if (i11 < this.f10814b) {
                this.f10813a = i11 + 1;
                aVar.j4(this, o0Var);
                a(WireFormat.c(i10, 4));
                this.f10813a--;
                return;
            }
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }

        public int F() throws IOException {
            return N();
        }

        public long G() throws IOException {
            return Q();
        }

        public <T extends y1> T H(o2<T> o2Var, o0 o0Var) throws IOException {
            int N = N();
            if (this.f10813a < this.f10814b) {
                int t10 = t(N);
                this.f10813a++;
                T t11 = (y1) o2Var.z(this, o0Var);
                a(0);
                this.f10813a--;
                s(t10);
                return t11;
            }
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }

        public void I(y1.a aVar, o0 o0Var) throws IOException {
            int N = N();
            if (this.f10813a < this.f10814b) {
                int t10 = t(N);
                this.f10813a++;
                aVar.j4(this, o0Var);
                a(0);
                this.f10813a--;
                s(t10);
                return;
            }
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }

        public byte J() throws IOException {
            int i10 = this.f10822m;
            if (i10 != this.f10820k) {
                byte[] bArr = this.f10818i;
                this.f10822m = i10 + 1;
                return bArr[i10];
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        public byte[] K(int i10) throws IOException {
            if (i10 > 0) {
                int i11 = this.f10820k;
                int i12 = this.f10822m;
                if (i10 <= i11 - i12) {
                    int i13 = i10 + i12;
                    this.f10822m = i13;
                    return Arrays.copyOfRange(this.f10818i, i12, i13);
                }
            }
            if (i10 > 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            } else if (i10 == 0) {
                return h1.f10608d;
            } else {
                throw InvalidProtocolBufferException.negativeSize();
            }
        }

        public int L() throws IOException {
            int i10 = this.f10822m;
            if (this.f10820k - i10 >= 4) {
                byte[] bArr = this.f10818i;
                this.f10822m = i10 + 4;
                return ((bArr[i10 + 3] & 255) << BinaryMemcacheOpcodes.FLUSHQ) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        public long M() throws IOException {
            int i10 = this.f10822m;
            if (this.f10820k - i10 >= 8) {
                byte[] bArr = this.f10818i;
                this.f10822m = i10 + 8;
                return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        /* JADX WARNING: Code restructure failed: missing block: B:29:0x0068, code lost:
            if (r2[r3] < 0) goto L_0x006a;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public int N() throws java.io.IOException {
            /*
                r5 = this;
                int r0 = r5.f10822m
                int r1 = r5.f10820k
                if (r1 != r0) goto L_0x0007
                goto L_0x006a
            L_0x0007:
                byte[] r2 = r5.f10818i
                int r3 = r0 + 1
                byte r0 = r2[r0]
                if (r0 < 0) goto L_0x0012
                r5.f10822m = r3
                return r0
            L_0x0012:
                int r1 = r1 - r3
                r4 = 9
                if (r1 >= r4) goto L_0x0018
                goto L_0x006a
            L_0x0018:
                int r1 = r3 + 1
                byte r3 = r2[r3]
                int r3 = r3 << 7
                r0 = r0 ^ r3
                if (r0 >= 0) goto L_0x0024
                r0 = r0 ^ -128(0xffffffffffffff80, float:NaN)
                goto L_0x0070
            L_0x0024:
                int r3 = r1 + 1
                byte r1 = r2[r1]
                int r1 = r1 << 14
                r0 = r0 ^ r1
                if (r0 < 0) goto L_0x0031
                r0 = r0 ^ 16256(0x3f80, float:2.278E-41)
            L_0x002f:
                r1 = r3
                goto L_0x0070
            L_0x0031:
                int r1 = r3 + 1
                byte r3 = r2[r3]
                int r3 = r3 << 21
                r0 = r0 ^ r3
                if (r0 >= 0) goto L_0x003f
                r2 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r2
                goto L_0x0070
            L_0x003f:
                int r3 = r1 + 1
                byte r1 = r2[r1]
                int r4 = r1 << 28
                r0 = r0 ^ r4
                r4 = 266354560(0xfe03f80, float:2.2112565E-29)
                r0 = r0 ^ r4
                if (r1 >= 0) goto L_0x002f
                int r1 = r3 + 1
                byte r3 = r2[r3]
                if (r3 >= 0) goto L_0x0070
                int r3 = r1 + 1
                byte r1 = r2[r1]
                if (r1 >= 0) goto L_0x002f
                int r1 = r3 + 1
                byte r3 = r2[r3]
                if (r3 >= 0) goto L_0x0070
                int r3 = r1 + 1
                byte r1 = r2[r1]
                if (r1 >= 0) goto L_0x002f
                int r1 = r3 + 1
                byte r2 = r2[r3]
                if (r2 >= 0) goto L_0x0070
            L_0x006a:
                long r0 = r5.R()
                int r0 = (int) r0
                return r0
            L_0x0070:
                r5.f10822m = r1
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.w.b.N():int");
        }

        /* JADX WARNING: Code restructure failed: missing block: B:35:0x00b4, code lost:
            if (((long) r2[r0]) < 0) goto L_0x00b6;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public long Q() throws java.io.IOException {
            /*
                r11 = this;
                int r0 = r11.f10822m
                int r1 = r11.f10820k
                if (r1 != r0) goto L_0x0008
                goto L_0x00b6
            L_0x0008:
                byte[] r2 = r11.f10818i
                int r3 = r0 + 1
                byte r0 = r2[r0]
                if (r0 < 0) goto L_0x0014
                r11.f10822m = r3
                long r0 = (long) r0
                return r0
            L_0x0014:
                int r1 = r1 - r3
                r4 = 9
                if (r1 >= r4) goto L_0x001b
                goto L_0x00b6
            L_0x001b:
                int r1 = r3 + 1
                byte r3 = r2[r3]
                int r3 = r3 << 7
                r0 = r0 ^ r3
                if (r0 >= 0) goto L_0x0029
                r0 = r0 ^ -128(0xffffffffffffff80, float:NaN)
            L_0x0026:
                long r2 = (long) r0
                goto L_0x00bd
            L_0x0029:
                int r3 = r1 + 1
                byte r1 = r2[r1]
                int r1 = r1 << 14
                r0 = r0 ^ r1
                if (r0 < 0) goto L_0x003a
                r0 = r0 ^ 16256(0x3f80, float:2.278E-41)
                long r0 = (long) r0
                r9 = r0
                r1 = r3
                r2 = r9
                goto L_0x00bd
            L_0x003a:
                int r1 = r3 + 1
                byte r3 = r2[r3]
                int r3 = r3 << 21
                r0 = r0 ^ r3
                if (r0 >= 0) goto L_0x0048
                r2 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r2
                goto L_0x0026
            L_0x0048:
                long r3 = (long) r0
                int r0 = r1 + 1
                byte r1 = r2[r1]
                long r5 = (long) r1
                r1 = 28
                long r5 = r5 << r1
                long r3 = r3 ^ r5
                r5 = 0
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 < 0) goto L_0x005f
                r1 = 266354560(0xfe03f80, double:1.315966377E-315)
            L_0x005b:
                long r2 = r3 ^ r1
                r1 = r0
                goto L_0x00bd
            L_0x005f:
                int r1 = r0 + 1
                byte r0 = r2[r0]
                long r7 = (long) r0
                r0 = 35
                long r7 = r7 << r0
                long r3 = r3 ^ r7
                int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r0 >= 0) goto L_0x0074
                r5 = -34093383808(0xfffffff80fe03f80, double:NaN)
            L_0x0071:
                long r2 = r3 ^ r5
                goto L_0x00bd
            L_0x0074:
                int r0 = r1 + 1
                byte r1 = r2[r1]
                long r7 = (long) r1
                r1 = 42
                long r7 = r7 << r1
                long r3 = r3 ^ r7
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 < 0) goto L_0x0087
                r1 = 4363953127296(0x3f80fe03f80, double:2.1560793202584E-311)
                goto L_0x005b
            L_0x0087:
                int r1 = r0 + 1
                byte r0 = r2[r0]
                long r7 = (long) r0
                r0 = 49
                long r7 = r7 << r0
                long r3 = r3 ^ r7
                int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r0 >= 0) goto L_0x009a
                r5 = -558586000294016(0xfffe03f80fe03f80, double:NaN)
                goto L_0x0071
            L_0x009a:
                int r0 = r1 + 1
                byte r1 = r2[r1]
                long r7 = (long) r1
                r1 = 56
                long r7 = r7 << r1
                long r3 = r3 ^ r7
                r7 = 71499008037633920(0xfe03f80fe03f80, double:6.838959413692434E-304)
                long r3 = r3 ^ r7
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 >= 0) goto L_0x00bb
                int r1 = r0 + 1
                byte r0 = r2[r0]
                long r7 = (long) r0
                int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
                if (r0 >= 0) goto L_0x00bc
            L_0x00b6:
                long r0 = r11.R()
                return r0
            L_0x00bb:
                r1 = r0
            L_0x00bc:
                r2 = r3
            L_0x00bd:
                r11.f10822m = r1
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.w.b.Q():long");
        }

        /* access modifiers changed from: package-private */
        public long R() throws IOException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte J = J();
                j10 |= ((long) (J & n.f92537c)) << i10;
                if ((J & 128) == 0) {
                    return j10;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        public int S() throws IOException {
            return L();
        }

        public long T() throws IOException {
            return M();
        }

        public int U() throws IOException {
            return w.b(N());
        }

        public long V() throws IOException {
            return w.c(Q());
        }

        public String W() throws IOException {
            int N = N();
            if (N > 0) {
                int i10 = this.f10820k;
                int i11 = this.f10822m;
                if (N <= i10 - i11) {
                    String str = new String(this.f10818i, i11, N, h1.f10605a);
                    this.f10822m += N;
                    return str;
                }
            }
            if (N == 0) {
                return "";
            }
            if (N < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        public String X() throws IOException {
            int N = N();
            if (N > 0) {
                int i10 = this.f10820k;
                int i11 = this.f10822m;
                if (N <= i10 - i11) {
                    String h10 = Utf8.h(this.f10818i, i11, N);
                    this.f10822m += N;
                    return h10;
                }
            }
            if (N == 0) {
                return "";
            }
            if (N <= 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        public int Y() throws IOException {
            if (i()) {
                this.f10824o = 0;
                return 0;
            }
            int N = N();
            this.f10824o = N;
            if (WireFormat.a(N) != 0) {
                return this.f10824o;
            }
            throw InvalidProtocolBufferException.invalidTag();
        }

        public int Z() throws IOException {
            return N();
        }

        public void a(int i10) throws InvalidProtocolBufferException {
            if (this.f10824o != i10) {
                throw InvalidProtocolBufferException.invalidEndTag();
            }
        }

        public long a0() throws IOException {
            return Q();
        }

        @Deprecated
        public void b0(int i10, y1.a aVar) throws IOException {
            E(i10, aVar, o0.d());
        }

        public void c0() {
            this.f10823n = this.f10822m;
        }

        public void e(boolean z10) {
            this.f10825p = z10;
        }

        public int f() {
            int i10 = this.f10826q;
            if (i10 == Integer.MAX_VALUE) {
                return -1;
            }
            return i10 - h();
        }

        public int g() {
            return this.f10824o;
        }

        public boolean g0(int i10) throws IOException {
            int b10 = WireFormat.b(i10);
            if (b10 == 0) {
                n0();
                return true;
            } else if (b10 == 1) {
                k0(8);
                return true;
            } else if (b10 == 2) {
                k0(N());
                return true;
            } else if (b10 == 3) {
                i0();
                a(WireFormat.c(WireFormat.a(i10), 4));
                return true;
            } else if (b10 == 4) {
                return false;
            } else {
                if (b10 == 5) {
                    k0(4);
                    return true;
                }
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }

        public int h() {
            return this.f10822m - this.f10823n;
        }

        public boolean h0(int i10, CodedOutputStream codedOutputStream) throws IOException {
            int b10 = WireFormat.b(i10);
            if (b10 == 0) {
                long G = G();
                codedOutputStream.Z1(i10);
                codedOutputStream.i2(G);
                return true;
            } else if (b10 == 1) {
                long M = M();
                codedOutputStream.Z1(i10);
                codedOutputStream.D1(M);
                return true;
            } else if (b10 == 2) {
                ByteString x10 = x();
                codedOutputStream.Z1(i10);
                codedOutputStream.z1(x10);
                return true;
            } else if (b10 == 3) {
                codedOutputStream.Z1(i10);
                j0(codedOutputStream);
                int c10 = WireFormat.c(WireFormat.a(i10), 4);
                a(c10);
                codedOutputStream.Z1(c10);
                return true;
            } else if (b10 == 4) {
                return false;
            } else {
                if (b10 == 5) {
                    int L = L();
                    codedOutputStream.Z1(i10);
                    codedOutputStream.C1(L);
                    return true;
                }
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }

        public boolean i() throws IOException {
            return this.f10822m == this.f10820k;
        }

        /*  JADX ERROR: StackOverflow in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: 
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
            	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
            */
        public void i0() throws java.io.IOException {
            /*
                r1 = this;
            L_0x0000:
                int r0 = r1.Y()
                if (r0 == 0) goto L_0x000c
                boolean r0 = r1.g0(r0)
                if (r0 != 0) goto L_0x0000
            L_0x000c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.w.b.i0():void");
        }

        /*  JADX ERROR: StackOverflow in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: 
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
            	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
            */
        public void j0(androidx.datastore.preferences.protobuf.CodedOutputStream r2) throws java.io.IOException {
            /*
                r1 = this;
            L_0x0000:
                int r0 = r1.Y()
                if (r0 == 0) goto L_0x000c
                boolean r0 = r1.h0(r0, r2)
                if (r0 != 0) goto L_0x0000
            L_0x000c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.w.b.j0(androidx.datastore.preferences.protobuf.CodedOutputStream):void");
        }

        public void k0(int i10) throws IOException {
            if (i10 >= 0) {
                int i11 = this.f10820k;
                int i12 = this.f10822m;
                if (i10 <= i11 - i12) {
                    this.f10822m = i12 + i10;
                    return;
                }
            }
            if (i10 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        public void s(int i10) {
            this.f10826q = i10;
            m0();
        }

        public int t(int i10) throws InvalidProtocolBufferException {
            if (i10 >= 0) {
                int h10 = i10 + h();
                int i11 = this.f10826q;
                if (h10 <= i11) {
                    this.f10826q = h10;
                    m0();
                    return i11;
                }
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            throw InvalidProtocolBufferException.negativeSize();
        }

        public boolean u() throws IOException {
            return Q() != 0;
        }

        public byte[] v() throws IOException {
            return K(N());
        }

        public ByteBuffer w() throws IOException {
            int N = N();
            if (N > 0) {
                int i10 = this.f10820k;
                int i11 = this.f10822m;
                if (N <= i10 - i11) {
                    ByteBuffer wrap = (this.f10819j || !this.f10825p) ? ByteBuffer.wrap(Arrays.copyOfRange(this.f10818i, i11, i11 + N)) : ByteBuffer.wrap(this.f10818i, i11, N).slice();
                    this.f10822m += N;
                    return wrap;
                }
            }
            if (N == 0) {
                return h1.f10609e;
            }
            if (N < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        public ByteString x() throws IOException {
            int N = N();
            if (N > 0) {
                int i10 = this.f10820k;
                int i11 = this.f10822m;
                if (N <= i10 - i11) {
                    ByteString copyFrom = (!this.f10819j || !this.f10825p) ? ByteString.copyFrom(this.f10818i, i11, N) : ByteString.wrap(this.f10818i, i11, N);
                    this.f10822m += N;
                    return copyFrom;
                }
            }
            return N == 0 ? ByteString.EMPTY : ByteString.wrap(K(N));
        }

        public double y() throws IOException {
            return Double.longBitsToDouble(M());
        }

        public int z() throws IOException {
            return N();
        }
    }

    private static final class c extends w {

        /* renamed from: i  reason: collision with root package name */
        private Iterable<ByteBuffer> f10827i;

        /* renamed from: j  reason: collision with root package name */
        private Iterator<ByteBuffer> f10828j;

        /* renamed from: k  reason: collision with root package name */
        private ByteBuffer f10829k;

        /* renamed from: l  reason: collision with root package name */
        private boolean f10830l;

        /* renamed from: m  reason: collision with root package name */
        private boolean f10831m;

        /* renamed from: n  reason: collision with root package name */
        private int f10832n;

        /* renamed from: o  reason: collision with root package name */
        private int f10833o;

        /* renamed from: p  reason: collision with root package name */
        private int f10834p;

        /* renamed from: q  reason: collision with root package name */
        private int f10835q;

        /* renamed from: r  reason: collision with root package name */
        private int f10836r;

        /* renamed from: s  reason: collision with root package name */
        private int f10837s;

        /* renamed from: t  reason: collision with root package name */
        private long f10838t;

        /* renamed from: u  reason: collision with root package name */
        private long f10839u;

        /* renamed from: v  reason: collision with root package name */
        private long f10840v;

        /* renamed from: w  reason: collision with root package name */
        private long f10841w;

        private c(Iterable<ByteBuffer> iterable, int i10, boolean z10) {
            super();
            this.f10834p = Integer.MAX_VALUE;
            this.f10832n = i10;
            this.f10827i = iterable;
            this.f10828j = iterable.iterator();
            this.f10830l = z10;
            this.f10836r = 0;
            this.f10837s = 0;
            if (i10 == 0) {
                this.f10829k = h1.f10609e;
                this.f10838t = 0;
                this.f10839u = 0;
                this.f10841w = 0;
                this.f10840v = 0;
                return;
            }
            t0();
        }

        private long m0() {
            return this.f10841w - this.f10838t;
        }

        private void n0() throws InvalidProtocolBufferException {
            if (this.f10828j.hasNext()) {
                t0();
                return;
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        private void o0(byte[] bArr, int i10, int i11) throws IOException {
            if (i11 >= 0 && i11 <= q0()) {
                int i12 = i11;
                while (i12 > 0) {
                    if (m0() == 0) {
                        n0();
                    }
                    int min = Math.min(i12, (int) m0());
                    long j10 = (long) min;
                    y3.n(this.f10838t, bArr, (long) ((i11 - i12) + i10), j10);
                    i12 -= min;
                    this.f10838t += j10;
                }
            } else if (i11 > 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            } else if (i11 != 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
        }

        private void p0() {
            int i10 = this.f10832n + this.f10833o;
            this.f10832n = i10;
            int i11 = i10 - this.f10837s;
            int i12 = this.f10834p;
            if (i11 > i12) {
                int i13 = i11 - i12;
                this.f10833o = i13;
                this.f10832n = i10 - i13;
                return;
            }
            this.f10833o = 0;
        }

        private int q0() {
            return (int) ((((long) (this.f10832n - this.f10836r)) - this.f10838t) + this.f10839u);
        }

        private void r0() throws IOException {
            int i10 = 0;
            while (i10 < 10) {
                if (J() < 0) {
                    i10++;
                } else {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        /* JADX WARNING: Can't wrap try/catch for region: R(3:6|7|8) */
        /* JADX WARNING: Code restructure failed: missing block: B:10:0x0038, code lost:
            throw r4;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:5:0x0027, code lost:
            r4 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:8:0x002d, code lost:
            throw androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.truncatedMessage();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:9:0x002e, code lost:
            r3.f10829k.position(r0);
            r3.f10829k.limit(r1);
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:6:0x0029 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private java.nio.ByteBuffer s0(int r4, int r5) throws java.io.IOException {
            /*
                r3 = this;
                java.nio.ByteBuffer r0 = r3.f10829k
                int r0 = r0.position()
                java.nio.ByteBuffer r1 = r3.f10829k
                int r1 = r1.limit()
                java.nio.ByteBuffer r2 = r3.f10829k     // Catch:{ IllegalArgumentException -> 0x0029 }
                r2.position(r4)     // Catch:{ IllegalArgumentException -> 0x0029 }
                java.nio.ByteBuffer r4 = r3.f10829k     // Catch:{ IllegalArgumentException -> 0x0029 }
                r4.limit(r5)     // Catch:{ IllegalArgumentException -> 0x0029 }
                java.nio.ByteBuffer r4 = r3.f10829k     // Catch:{ IllegalArgumentException -> 0x0029 }
                java.nio.ByteBuffer r4 = r4.slice()     // Catch:{ IllegalArgumentException -> 0x0029 }
                java.nio.ByteBuffer r5 = r3.f10829k
                r5.position(r0)
                java.nio.ByteBuffer r5 = r3.f10829k
                r5.limit(r1)
                return r4
            L_0x0027:
                r4 = move-exception
                goto L_0x002e
            L_0x0029:
                androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r4 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.truncatedMessage()     // Catch:{ all -> 0x0027 }
                throw r4     // Catch:{ all -> 0x0027 }
            L_0x002e:
                java.nio.ByteBuffer r5 = r3.f10829k
                r5.position(r0)
                java.nio.ByteBuffer r5 = r3.f10829k
                r5.limit(r1)
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.w.c.s0(int, int):java.nio.ByteBuffer");
        }

        private void t0() {
            ByteBuffer next = this.f10828j.next();
            this.f10829k = next;
            this.f10836r += (int) (this.f10838t - this.f10839u);
            long position = (long) next.position();
            this.f10838t = position;
            this.f10839u = position;
            this.f10841w = (long) this.f10829k.limit();
            long i10 = y3.i(this.f10829k);
            this.f10840v = i10;
            this.f10838t += i10;
            this.f10839u += i10;
            this.f10841w += i10;
        }

        public int A() throws IOException {
            return L();
        }

        public long B() throws IOException {
            return M();
        }

        public float C() throws IOException {
            return Float.intBitsToFloat(L());
        }

        public <T extends y1> T D(int i10, o2<T> o2Var, o0 o0Var) throws IOException {
            int i11 = this.f10813a;
            if (i11 < this.f10814b) {
                this.f10813a = i11 + 1;
                T t10 = (y1) o2Var.z(this, o0Var);
                a(WireFormat.c(i10, 4));
                this.f10813a--;
                return t10;
            }
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }

        public void E(int i10, y1.a aVar, o0 o0Var) throws IOException {
            int i11 = this.f10813a;
            if (i11 < this.f10814b) {
                this.f10813a = i11 + 1;
                aVar.j4(this, o0Var);
                a(WireFormat.c(i10, 4));
                this.f10813a--;
                return;
            }
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }

        public int F() throws IOException {
            return N();
        }

        public long G() throws IOException {
            return Q();
        }

        public <T extends y1> T H(o2<T> o2Var, o0 o0Var) throws IOException {
            int N = N();
            if (this.f10813a < this.f10814b) {
                int t10 = t(N);
                this.f10813a++;
                T t11 = (y1) o2Var.z(this, o0Var);
                a(0);
                this.f10813a--;
                s(t10);
                return t11;
            }
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }

        public void I(y1.a aVar, o0 o0Var) throws IOException {
            int N = N();
            if (this.f10813a < this.f10814b) {
                int t10 = t(N);
                this.f10813a++;
                aVar.j4(this, o0Var);
                a(0);
                this.f10813a--;
                s(t10);
                return;
            }
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }

        public byte J() throws IOException {
            if (m0() == 0) {
                n0();
            }
            long j10 = this.f10838t;
            this.f10838t = 1 + j10;
            return y3.y(j10);
        }

        public byte[] K(int i10) throws IOException {
            if (i10 >= 0) {
                long j10 = (long) i10;
                if (j10 <= m0()) {
                    byte[] bArr = new byte[i10];
                    y3.n(this.f10838t, bArr, 0, j10);
                    this.f10838t += j10;
                    return bArr;
                }
            }
            if (i10 >= 0 && i10 <= q0()) {
                byte[] bArr2 = new byte[i10];
                o0(bArr2, 0, i10);
                return bArr2;
            } else if (i10 > 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            } else if (i10 == 0) {
                return h1.f10608d;
            } else {
                throw InvalidProtocolBufferException.negativeSize();
            }
        }

        public int L() throws IOException {
            if (m0() < 4) {
                return (J() & 255) | ((J() & 255) << 8) | ((J() & 255) << 16) | ((J() & 255) << BinaryMemcacheOpcodes.FLUSHQ);
            }
            long j10 = this.f10838t;
            this.f10838t = 4 + j10;
            return ((y3.y(j10 + 3) & 255) << BinaryMemcacheOpcodes.FLUSHQ) | (y3.y(j10) & 255) | ((y3.y(1 + j10) & 255) << 8) | ((y3.y(2 + j10) & 255) << 16);
        }

        public long M() throws IOException {
            long J;
            byte J2;
            if (m0() >= 8) {
                long j10 = this.f10838t;
                this.f10838t = 8 + j10;
                J = (((long) y3.y(j10)) & 255) | ((((long) y3.y(1 + j10)) & 255) << 8) | ((((long) y3.y(2 + j10)) & 255) << 16) | ((((long) y3.y(3 + j10)) & 255) << 24) | ((((long) y3.y(4 + j10)) & 255) << 32) | ((((long) y3.y(5 + j10)) & 255) << 40) | ((((long) y3.y(6 + j10)) & 255) << 48);
                J2 = y3.y(j10 + 7);
            } else {
                J = (((long) J()) & 255) | ((((long) J()) & 255) << 8) | ((((long) J()) & 255) << 16) | ((((long) J()) & 255) << 24) | ((((long) J()) & 255) << 32) | ((((long) J()) & 255) << 40) | ((((long) J()) & 255) << 48);
                J2 = J();
            }
            return ((((long) J2) & 255) << 56) | J;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:29:0x0088, code lost:
            if (androidx.datastore.preferences.protobuf.y3.y(r4) < 0) goto L_0x008a;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public int N() throws java.io.IOException {
            /*
                r10 = this;
                long r0 = r10.f10838t
                long r2 = r10.f10841w
                int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r2 != 0) goto L_0x000a
                goto L_0x008a
            L_0x000a:
                r2 = 1
                long r4 = r0 + r2
                byte r0 = androidx.datastore.preferences.protobuf.y3.y(r0)
                if (r0 < 0) goto L_0x001a
                long r4 = r10.f10838t
                long r4 = r4 + r2
                r10.f10838t = r4
                return r0
            L_0x001a:
                long r6 = r10.f10841w
                long r8 = r10.f10838t
                long r6 = r6 - r8
                r8 = 10
                int r1 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                if (r1 >= 0) goto L_0x0026
                goto L_0x008a
            L_0x0026:
                long r6 = r4 + r2
                byte r1 = androidx.datastore.preferences.protobuf.y3.y(r4)
                int r1 = r1 << 7
                r0 = r0 ^ r1
                if (r0 >= 0) goto L_0x0034
                r0 = r0 ^ -128(0xffffffffffffff80, float:NaN)
                goto L_0x0090
            L_0x0034:
                long r4 = r6 + r2
                byte r1 = androidx.datastore.preferences.protobuf.y3.y(r6)
                int r1 = r1 << 14
                r0 = r0 ^ r1
                if (r0 < 0) goto L_0x0043
                r0 = r0 ^ 16256(0x3f80, float:2.278E-41)
            L_0x0041:
                r6 = r4
                goto L_0x0090
            L_0x0043:
                long r6 = r4 + r2
                byte r1 = androidx.datastore.preferences.protobuf.y3.y(r4)
                int r1 = r1 << 21
                r0 = r0 ^ r1
                if (r0 >= 0) goto L_0x0053
                r1 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r1
                goto L_0x0090
            L_0x0053:
                long r4 = r6 + r2
                byte r1 = androidx.datastore.preferences.protobuf.y3.y(r6)
                int r6 = r1 << 28
                r0 = r0 ^ r6
                r6 = 266354560(0xfe03f80, float:2.2112565E-29)
                r0 = r0 ^ r6
                if (r1 >= 0) goto L_0x0041
                long r6 = r4 + r2
                byte r1 = androidx.datastore.preferences.protobuf.y3.y(r4)
                if (r1 >= 0) goto L_0x0090
                long r4 = r6 + r2
                byte r1 = androidx.datastore.preferences.protobuf.y3.y(r6)
                if (r1 >= 0) goto L_0x0041
                long r6 = r4 + r2
                byte r1 = androidx.datastore.preferences.protobuf.y3.y(r4)
                if (r1 >= 0) goto L_0x0090
                long r4 = r6 + r2
                byte r1 = androidx.datastore.preferences.protobuf.y3.y(r6)
                if (r1 >= 0) goto L_0x0041
                long r6 = r4 + r2
                byte r1 = androidx.datastore.preferences.protobuf.y3.y(r4)
                if (r1 >= 0) goto L_0x0090
            L_0x008a:
                long r0 = r10.R()
                int r0 = (int) r0
                return r0
            L_0x0090:
                r10.f10838t = r6
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.w.c.N():int");
        }

        public long Q() throws IOException {
            long j10;
            long j11;
            long j12;
            byte b10;
            long j13 = this.f10838t;
            if (this.f10841w != j13) {
                long j14 = j13 + 1;
                byte y10 = y3.y(j13);
                if (y10 >= 0) {
                    this.f10838t++;
                    return (long) y10;
                } else if (this.f10841w - this.f10838t >= 10) {
                    long j15 = j14 + 1;
                    byte y11 = y10 ^ (y3.y(j14) << 7);
                    if (y11 < 0) {
                        b10 = y11 ^ Byte.MIN_VALUE;
                    } else {
                        long j16 = j15 + 1;
                        byte y12 = y11 ^ (y3.y(j15) << BinaryMemcacheOpcodes.APPEND);
                        if (y12 >= 0) {
                            j10 = (long) (y12 ^ 16256);
                        } else {
                            j15 = j16 + 1;
                            byte y13 = y12 ^ (y3.y(j16) << BinaryMemcacheOpcodes.INCREMENTQ);
                            if (y13 < 0) {
                                b10 = y13 ^ -2080896;
                            } else {
                                j16 = j15 + 1;
                                long y14 = ((long) y13) ^ (((long) y3.y(j15)) << 28);
                                if (y14 >= 0) {
                                    j12 = 266354560;
                                } else {
                                    long j17 = j16 + 1;
                                    long y15 = y14 ^ (((long) y3.y(j16)) << 35);
                                    if (y15 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        j16 = j17 + 1;
                                        y14 = y15 ^ (((long) y3.y(j17)) << 42);
                                        if (y14 >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            j17 = j16 + 1;
                                            y15 = y14 ^ (((long) y3.y(j16)) << 49);
                                            if (y15 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                j16 = j17 + 1;
                                                j10 = (y15 ^ (((long) y3.y(j17)) << 56)) ^ 71499008037633920L;
                                                if (j10 < 0) {
                                                    long j18 = 1 + j16;
                                                    if (((long) y3.y(j16)) >= 0) {
                                                        j15 = j18;
                                                        this.f10838t = j15;
                                                        return j10;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    j10 = y15 ^ j11;
                                    j15 = j17;
                                    this.f10838t = j15;
                                    return j10;
                                }
                                j10 = y14 ^ j12;
                            }
                        }
                        j15 = j16;
                        this.f10838t = j15;
                        return j10;
                    }
                    j10 = (long) b10;
                    this.f10838t = j15;
                    return j10;
                }
            }
            return R();
        }

        /* access modifiers changed from: package-private */
        public long R() throws IOException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte J = J();
                j10 |= ((long) (J & n.f92537c)) << i10;
                if ((J & 128) == 0) {
                    return j10;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        public int S() throws IOException {
            return L();
        }

        public long T() throws IOException {
            return M();
        }

        public int U() throws IOException {
            return w.b(N());
        }

        public long V() throws IOException {
            return w.c(Q());
        }

        public String W() throws IOException {
            int N = N();
            if (N > 0) {
                long j10 = (long) N;
                long j11 = this.f10841w;
                long j12 = this.f10838t;
                if (j10 <= j11 - j12) {
                    byte[] bArr = new byte[N];
                    y3.n(j12, bArr, 0, j10);
                    String str = new String(bArr, h1.f10605a);
                    this.f10838t += j10;
                    return str;
                }
            }
            if (N > 0 && N <= q0()) {
                byte[] bArr2 = new byte[N];
                o0(bArr2, 0, N);
                return new String(bArr2, h1.f10605a);
            } else if (N == 0) {
                return "";
            } else {
                if (N < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                throw InvalidProtocolBufferException.truncatedMessage();
            }
        }

        public String X() throws IOException {
            int N = N();
            if (N > 0) {
                long j10 = (long) N;
                long j11 = this.f10841w;
                long j12 = this.f10838t;
                if (j10 <= j11 - j12) {
                    String g10 = Utf8.g(this.f10829k, (int) (j12 - this.f10839u), N);
                    this.f10838t += j10;
                    return g10;
                }
            }
            if (N >= 0 && N <= q0()) {
                byte[] bArr = new byte[N];
                o0(bArr, 0, N);
                return Utf8.h(bArr, 0, N);
            } else if (N == 0) {
                return "";
            } else {
                if (N <= 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                throw InvalidProtocolBufferException.truncatedMessage();
            }
        }

        public int Y() throws IOException {
            if (i()) {
                this.f10835q = 0;
                return 0;
            }
            int N = N();
            this.f10835q = N;
            if (WireFormat.a(N) != 0) {
                return this.f10835q;
            }
            throw InvalidProtocolBufferException.invalidTag();
        }

        public int Z() throws IOException {
            return N();
        }

        public void a(int i10) throws InvalidProtocolBufferException {
            if (this.f10835q != i10) {
                throw InvalidProtocolBufferException.invalidEndTag();
            }
        }

        public long a0() throws IOException {
            return Q();
        }

        @Deprecated
        public void b0(int i10, y1.a aVar) throws IOException {
            E(i10, aVar, o0.d());
        }

        public void c0() {
            this.f10837s = (int) ((((long) this.f10836r) + this.f10838t) - this.f10839u);
        }

        public void e(boolean z10) {
            this.f10831m = z10;
        }

        public int f() {
            int i10 = this.f10834p;
            if (i10 == Integer.MAX_VALUE) {
                return -1;
            }
            return i10 - h();
        }

        public int g() {
            return this.f10835q;
        }

        public boolean g0(int i10) throws IOException {
            int b10 = WireFormat.b(i10);
            if (b10 == 0) {
                r0();
                return true;
            } else if (b10 == 1) {
                k0(8);
                return true;
            } else if (b10 == 2) {
                k0(N());
                return true;
            } else if (b10 == 3) {
                i0();
                a(WireFormat.c(WireFormat.a(i10), 4));
                return true;
            } else if (b10 == 4) {
                return false;
            } else {
                if (b10 == 5) {
                    k0(4);
                    return true;
                }
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }

        public int h() {
            return (int) ((((long) (this.f10836r - this.f10837s)) + this.f10838t) - this.f10839u);
        }

        public boolean h0(int i10, CodedOutputStream codedOutputStream) throws IOException {
            int b10 = WireFormat.b(i10);
            if (b10 == 0) {
                long G = G();
                codedOutputStream.Z1(i10);
                codedOutputStream.i2(G);
                return true;
            } else if (b10 == 1) {
                long M = M();
                codedOutputStream.Z1(i10);
                codedOutputStream.D1(M);
                return true;
            } else if (b10 == 2) {
                ByteString x10 = x();
                codedOutputStream.Z1(i10);
                codedOutputStream.z1(x10);
                return true;
            } else if (b10 == 3) {
                codedOutputStream.Z1(i10);
                j0(codedOutputStream);
                int c10 = WireFormat.c(WireFormat.a(i10), 4);
                a(c10);
                codedOutputStream.Z1(c10);
                return true;
            } else if (b10 == 4) {
                return false;
            } else {
                if (b10 == 5) {
                    int L = L();
                    codedOutputStream.Z1(i10);
                    codedOutputStream.C1(L);
                    return true;
                }
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }

        public boolean i() throws IOException {
            return (((long) this.f10836r) + this.f10838t) - this.f10839u == ((long) this.f10832n);
        }

        /*  JADX ERROR: StackOverflow in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: 
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
            	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
            */
        public void i0() throws java.io.IOException {
            /*
                r1 = this;
            L_0x0000:
                int r0 = r1.Y()
                if (r0 == 0) goto L_0x000c
                boolean r0 = r1.g0(r0)
                if (r0 != 0) goto L_0x0000
            L_0x000c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.w.c.i0():void");
        }

        /*  JADX ERROR: StackOverflow in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: 
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
            	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
            */
        public void j0(androidx.datastore.preferences.protobuf.CodedOutputStream r2) throws java.io.IOException {
            /*
                r1 = this;
            L_0x0000:
                int r0 = r1.Y()
                if (r0 == 0) goto L_0x000c
                boolean r0 = r1.h0(r0, r2)
                if (r0 != 0) goto L_0x0000
            L_0x000c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.w.c.j0(androidx.datastore.preferences.protobuf.CodedOutputStream):void");
        }

        public void k0(int i10) throws IOException {
            if (i10 >= 0 && ((long) i10) <= (((long) (this.f10832n - this.f10836r)) - this.f10838t) + this.f10839u) {
                while (i10 > 0) {
                    if (m0() == 0) {
                        n0();
                    }
                    int min = Math.min(i10, (int) m0());
                    i10 -= min;
                    this.f10838t += (long) min;
                }
            } else if (i10 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            } else {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
        }

        public void s(int i10) {
            this.f10834p = i10;
            p0();
        }

        public int t(int i10) throws InvalidProtocolBufferException {
            if (i10 >= 0) {
                int h10 = i10 + h();
                int i11 = this.f10834p;
                if (h10 <= i11) {
                    this.f10834p = h10;
                    p0();
                    return i11;
                }
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            throw InvalidProtocolBufferException.negativeSize();
        }

        public boolean u() throws IOException {
            return Q() != 0;
        }

        public byte[] v() throws IOException {
            return K(N());
        }

        public ByteBuffer w() throws IOException {
            int N = N();
            if (N > 0) {
                long j10 = (long) N;
                if (j10 <= m0()) {
                    if (this.f10830l || !this.f10831m) {
                        byte[] bArr = new byte[N];
                        y3.n(this.f10838t, bArr, 0, j10);
                        this.f10838t += j10;
                        return ByteBuffer.wrap(bArr);
                    }
                    long j11 = this.f10838t + j10;
                    this.f10838t = j11;
                    long j12 = this.f10840v;
                    return s0((int) ((j11 - j12) - j10), (int) (j11 - j12));
                }
            }
            if (N > 0 && N <= q0()) {
                byte[] bArr2 = new byte[N];
                o0(bArr2, 0, N);
                return ByteBuffer.wrap(bArr2);
            } else if (N == 0) {
                return h1.f10609e;
            } else {
                if (N < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                throw InvalidProtocolBufferException.truncatedMessage();
            }
        }

        public ByteString x() throws IOException {
            int N = N();
            if (N > 0) {
                long j10 = (long) N;
                long j11 = this.f10841w;
                long j12 = this.f10838t;
                if (j10 <= j11 - j12) {
                    if (!this.f10830l || !this.f10831m) {
                        byte[] bArr = new byte[N];
                        y3.n(j12, bArr, 0, j10);
                        this.f10838t += j10;
                        return ByteString.wrap(bArr);
                    }
                    int i10 = (int) (j12 - this.f10840v);
                    ByteString wrap = ByteString.wrap(s0(i10, N + i10));
                    this.f10838t += j10;
                    return wrap;
                }
            }
            if (N > 0 && N <= q0()) {
                byte[] bArr2 = new byte[N];
                o0(bArr2, 0, N);
                return ByteString.wrap(bArr2);
            } else if (N == 0) {
                return ByteString.EMPTY;
            } else {
                if (N < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                throw InvalidProtocolBufferException.truncatedMessage();
            }
        }

        public double y() throws IOException {
            return Double.longBitsToDouble(M());
        }

        public int z() throws IOException {
            return N();
        }
    }

    private static final class d extends w {

        /* renamed from: i  reason: collision with root package name */
        private final InputStream f10842i;
        /* access modifiers changed from: private */

        /* renamed from: j  reason: collision with root package name */
        public final byte[] f10843j;

        /* renamed from: k  reason: collision with root package name */
        private int f10844k;

        /* renamed from: l  reason: collision with root package name */
        private int f10845l;
        /* access modifiers changed from: private */

        /* renamed from: m  reason: collision with root package name */
        public int f10846m;

        /* renamed from: n  reason: collision with root package name */
        private int f10847n;

        /* renamed from: o  reason: collision with root package name */
        private int f10848o;

        /* renamed from: p  reason: collision with root package name */
        private int f10849p;

        /* renamed from: q  reason: collision with root package name */
        private a f10850q;

        private interface a {
            void a();
        }

        private class b implements a {

            /* renamed from: a  reason: collision with root package name */
            private int f10851a;

            /* renamed from: b  reason: collision with root package name */
            private ByteArrayOutputStream f10852b;

            private b() {
                this.f10851a = d.this.f10846m;
            }

            public void a() {
                if (this.f10852b == null) {
                    this.f10852b = new ByteArrayOutputStream();
                }
                this.f10852b.write(d.this.f10843j, this.f10851a, d.this.f10846m - this.f10851a);
                this.f10851a = 0;
            }

            /* access modifiers changed from: package-private */
            public ByteBuffer b() {
                ByteArrayOutputStream byteArrayOutputStream = this.f10852b;
                if (byteArrayOutputStream == null) {
                    return ByteBuffer.wrap(d.this.f10843j, this.f10851a, d.this.f10846m - this.f10851a);
                }
                byteArrayOutputStream.write(d.this.f10843j, this.f10851a, d.this.f10846m);
                return ByteBuffer.wrap(this.f10852b.toByteArray());
            }
        }

        private d(InputStream inputStream, int i10) {
            super();
            this.f10849p = Integer.MAX_VALUE;
            this.f10850q = null;
            h1.e(inputStream, VoiceSettingInputFragment.f69184y2);
            this.f10842i = inputStream;
            this.f10843j = new byte[i10];
            this.f10844k = 0;
            this.f10846m = 0;
            this.f10848o = 0;
        }

        private ByteString o0(int i10) throws IOException {
            byte[] q02 = q0(i10);
            if (q02 != null) {
                return ByteString.copyFrom(q02);
            }
            int i11 = this.f10846m;
            int i12 = this.f10844k;
            int i13 = i12 - i11;
            this.f10848o += i12;
            this.f10846m = 0;
            this.f10844k = 0;
            List<byte[]> r02 = r0(i10 - i13);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f10843j, i11, bArr, 0, i13);
            for (byte[] next : r02) {
                System.arraycopy(next, 0, bArr, i13, next.length);
                i13 += next.length;
            }
            return ByteString.wrap(bArr);
        }

        private byte[] p0(int i10, boolean z10) throws IOException {
            byte[] q02 = q0(i10);
            if (q02 != null) {
                return z10 ? (byte[]) q02.clone() : q02;
            }
            int i11 = this.f10846m;
            int i12 = this.f10844k;
            int i13 = i12 - i11;
            this.f10848o += i12;
            this.f10846m = 0;
            this.f10844k = 0;
            List<byte[]> r02 = r0(i10 - i13);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f10843j, i11, bArr, 0, i13);
            for (byte[] next : r02) {
                System.arraycopy(next, 0, bArr, i13, next.length);
                i13 += next.length;
            }
            return bArr;
        }

        private byte[] q0(int i10) throws IOException {
            if (i10 == 0) {
                return h1.f10608d;
            }
            if (i10 >= 0) {
                int i11 = this.f10848o;
                int i12 = this.f10846m;
                int i13 = i11 + i12 + i10;
                if (i13 - this.f10815c <= 0) {
                    int i14 = this.f10849p;
                    if (i13 <= i14) {
                        int i15 = this.f10844k - i12;
                        int i16 = i10 - i15;
                        if (i16 >= 4096 && i16 > this.f10842i.available()) {
                            return null;
                        }
                        byte[] bArr = new byte[i10];
                        System.arraycopy(this.f10843j, this.f10846m, bArr, 0, i15);
                        this.f10848o += this.f10844k;
                        this.f10846m = 0;
                        this.f10844k = 0;
                        while (i15 < i10) {
                            int read = this.f10842i.read(bArr, i15, i10 - i15);
                            if (read != -1) {
                                this.f10848o += read;
                                i15 += read;
                            } else {
                                throw InvalidProtocolBufferException.truncatedMessage();
                            }
                        }
                        return bArr;
                    }
                    k0((i14 - i11) - i12);
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                throw InvalidProtocolBufferException.sizeLimitExceeded();
            }
            throw InvalidProtocolBufferException.negativeSize();
        }

        private List<byte[]> r0(int i10) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i10 > 0) {
                int min = Math.min(i10, 4096);
                byte[] bArr = new byte[min];
                int i11 = 0;
                while (i11 < min) {
                    int read = this.f10842i.read(bArr, i11, min - i11);
                    if (read != -1) {
                        this.f10848o += read;
                        i11 += read;
                    } else {
                        throw InvalidProtocolBufferException.truncatedMessage();
                    }
                }
                i10 -= min;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        private void s0() {
            int i10 = this.f10844k + this.f10845l;
            this.f10844k = i10;
            int i11 = this.f10848o + i10;
            int i12 = this.f10849p;
            if (i11 > i12) {
                int i13 = i11 - i12;
                this.f10845l = i13;
                this.f10844k = i10 - i13;
                return;
            }
            this.f10845l = 0;
        }

        private void t0(int i10) throws IOException {
            if (y0(i10)) {
                return;
            }
            if (i10 > (this.f10815c - this.f10848o) - this.f10846m) {
                throw InvalidProtocolBufferException.sizeLimitExceeded();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        /* JADX WARNING: Code restructure failed: missing block: B:17:0x005c, code lost:
            throw new java.lang.IllegalStateException(r8.f10842i.getClass() + "#skip returned invalid result: " + r0 + "\nThe InputStream implementation is buggy.");
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private void u0(int r9) throws java.io.IOException {
            /*
                r8 = this;
                if (r9 < 0) goto L_0x0094
                int r0 = r8.f10848o
                int r1 = r8.f10846m
                int r2 = r0 + r1
                int r2 = r2 + r9
                int r3 = r8.f10849p
                if (r2 > r3) goto L_0x008a
                androidx.datastore.preferences.protobuf.w$d$a r2 = r8.f10850q
                r3 = 0
                if (r2 != 0) goto L_0x006f
                int r0 = r0 + r1
                r8.f10848o = r0
                int r0 = r8.f10844k
                int r0 = r0 - r1
                r8.f10844k = r3
                r8.f10846m = r3
                r3 = r0
            L_0x001d:
                if (r3 >= r9) goto L_0x0067
                int r0 = r9 - r3
                java.io.InputStream r1 = r8.f10842i     // Catch:{ all -> 0x005d }
                long r4 = (long) r0     // Catch:{ all -> 0x005d }
                long r0 = r1.skip(r4)     // Catch:{ all -> 0x005d }
                r6 = 0
                int r2 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
                if (r2 < 0) goto L_0x0038
                int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
                if (r4 > 0) goto L_0x0038
                if (r2 != 0) goto L_0x0035
                goto L_0x0067
            L_0x0035:
                int r0 = (int) r0     // Catch:{ all -> 0x005d }
                int r3 = r3 + r0
                goto L_0x001d
            L_0x0038:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException     // Catch:{ all -> 0x005d }
                java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x005d }
                r2.<init>()     // Catch:{ all -> 0x005d }
                java.io.InputStream r4 = r8.f10842i     // Catch:{ all -> 0x005d }
                java.lang.Class r4 = r4.getClass()     // Catch:{ all -> 0x005d }
                r2.append(r4)     // Catch:{ all -> 0x005d }
                java.lang.String r4 = "#skip returned invalid result: "
                r2.append(r4)     // Catch:{ all -> 0x005d }
                r2.append(r0)     // Catch:{ all -> 0x005d }
                java.lang.String r0 = "\nThe InputStream implementation is buggy."
                r2.append(r0)     // Catch:{ all -> 0x005d }
                java.lang.String r0 = r2.toString()     // Catch:{ all -> 0x005d }
                r9.<init>(r0)     // Catch:{ all -> 0x005d }
                throw r9     // Catch:{ all -> 0x005d }
            L_0x005d:
                r9 = move-exception
                int r0 = r8.f10848o
                int r0 = r0 + r3
                r8.f10848o = r0
                r8.s0()
                throw r9
            L_0x0067:
                int r0 = r8.f10848o
                int r0 = r0 + r3
                r8.f10848o = r0
                r8.s0()
            L_0x006f:
                if (r3 >= r9) goto L_0x0089
                int r0 = r8.f10844k
                int r1 = r8.f10846m
                int r1 = r0 - r1
                r8.f10846m = r0
                r0 = 1
            L_0x007a:
                r8.t0(r0)
                int r2 = r9 - r1
                int r3 = r8.f10844k
                if (r2 <= r3) goto L_0x0087
                int r1 = r1 + r3
                r8.f10846m = r3
                goto L_0x007a
            L_0x0087:
                r8.f10846m = r2
            L_0x0089:
                return
            L_0x008a:
                int r3 = r3 - r0
                int r3 = r3 - r1
                r8.k0(r3)
                androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r9 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.truncatedMessage()
                throw r9
            L_0x0094:
                androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r9 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.negativeSize()
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.w.d.u0(int):void");
        }

        private void v0() throws IOException {
            if (this.f10844k - this.f10846m >= 10) {
                w0();
            } else {
                x0();
            }
        }

        private void w0() throws IOException {
            int i10 = 0;
            while (i10 < 10) {
                byte[] bArr = this.f10843j;
                int i11 = this.f10846m;
                this.f10846m = i11 + 1;
                if (bArr[i11] < 0) {
                    i10++;
                } else {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private void x0() throws IOException {
            int i10 = 0;
            while (i10 < 10) {
                if (J() < 0) {
                    i10++;
                } else {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private boolean y0(int i10) throws IOException {
            int i11 = this.f10846m;
            if (i11 + i10 > this.f10844k) {
                int i12 = this.f10815c;
                int i13 = this.f10848o;
                if (i10 > (i12 - i13) - i11 || i13 + i11 + i10 > this.f10849p) {
                    return false;
                }
                a aVar = this.f10850q;
                if (aVar != null) {
                    aVar.a();
                }
                int i14 = this.f10846m;
                if (i14 > 0) {
                    int i15 = this.f10844k;
                    if (i15 > i14) {
                        byte[] bArr = this.f10843j;
                        System.arraycopy(bArr, i14, bArr, 0, i15 - i14);
                    }
                    this.f10848o += i14;
                    this.f10844k -= i14;
                    this.f10846m = 0;
                }
                InputStream inputStream = this.f10842i;
                byte[] bArr2 = this.f10843j;
                int i16 = this.f10844k;
                int read = inputStream.read(bArr2, i16, Math.min(bArr2.length - i16, (this.f10815c - this.f10848o) - i16));
                if (read == 0 || read < -1 || read > this.f10843j.length) {
                    throw new IllegalStateException(this.f10842i.getClass() + "#read(byte[]) returned invalid result: " + read + "\nThe InputStream implementation is buggy.");
                } else if (read <= 0) {
                    return false;
                } else {
                    this.f10844k += read;
                    s0();
                    if (this.f10844k >= i10) {
                        return true;
                    }
                    return y0(i10);
                }
            } else {
                throw new IllegalStateException("refillBuffer() called when " + i10 + " bytes were already available in buffer");
            }
        }

        public int A() throws IOException {
            return L();
        }

        public long B() throws IOException {
            return M();
        }

        public float C() throws IOException {
            return Float.intBitsToFloat(L());
        }

        public <T extends y1> T D(int i10, o2<T> o2Var, o0 o0Var) throws IOException {
            int i11 = this.f10813a;
            if (i11 < this.f10814b) {
                this.f10813a = i11 + 1;
                T t10 = (y1) o2Var.z(this, o0Var);
                a(WireFormat.c(i10, 4));
                this.f10813a--;
                return t10;
            }
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }

        public void E(int i10, y1.a aVar, o0 o0Var) throws IOException {
            int i11 = this.f10813a;
            if (i11 < this.f10814b) {
                this.f10813a = i11 + 1;
                aVar.j4(this, o0Var);
                a(WireFormat.c(i10, 4));
                this.f10813a--;
                return;
            }
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }

        public int F() throws IOException {
            return N();
        }

        public long G() throws IOException {
            return Q();
        }

        public <T extends y1> T H(o2<T> o2Var, o0 o0Var) throws IOException {
            int N = N();
            if (this.f10813a < this.f10814b) {
                int t10 = t(N);
                this.f10813a++;
                T t11 = (y1) o2Var.z(this, o0Var);
                a(0);
                this.f10813a--;
                s(t10);
                return t11;
            }
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }

        public void I(y1.a aVar, o0 o0Var) throws IOException {
            int N = N();
            if (this.f10813a < this.f10814b) {
                int t10 = t(N);
                this.f10813a++;
                aVar.j4(this, o0Var);
                a(0);
                this.f10813a--;
                s(t10);
                return;
            }
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }

        public byte J() throws IOException {
            if (this.f10846m == this.f10844k) {
                t0(1);
            }
            byte[] bArr = this.f10843j;
            int i10 = this.f10846m;
            this.f10846m = i10 + 1;
            return bArr[i10];
        }

        public byte[] K(int i10) throws IOException {
            int i11 = this.f10846m;
            if (i10 > this.f10844k - i11 || i10 <= 0) {
                return p0(i10, false);
            }
            int i12 = i10 + i11;
            this.f10846m = i12;
            return Arrays.copyOfRange(this.f10843j, i11, i12);
        }

        public int L() throws IOException {
            int i10 = this.f10846m;
            if (this.f10844k - i10 < 4) {
                t0(4);
                i10 = this.f10846m;
            }
            byte[] bArr = this.f10843j;
            this.f10846m = i10 + 4;
            return ((bArr[i10 + 3] & 255) << BinaryMemcacheOpcodes.FLUSHQ) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        public long M() throws IOException {
            int i10 = this.f10846m;
            if (this.f10844k - i10 < 8) {
                t0(8);
                i10 = this.f10846m;
            }
            byte[] bArr = this.f10843j;
            this.f10846m = i10 + 8;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:29:0x0068, code lost:
            if (r2[r3] < 0) goto L_0x006a;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public int N() throws java.io.IOException {
            /*
                r5 = this;
                int r0 = r5.f10846m
                int r1 = r5.f10844k
                if (r1 != r0) goto L_0x0007
                goto L_0x006a
            L_0x0007:
                byte[] r2 = r5.f10843j
                int r3 = r0 + 1
                byte r0 = r2[r0]
                if (r0 < 0) goto L_0x0012
                r5.f10846m = r3
                return r0
            L_0x0012:
                int r1 = r1 - r3
                r4 = 9
                if (r1 >= r4) goto L_0x0018
                goto L_0x006a
            L_0x0018:
                int r1 = r3 + 1
                byte r3 = r2[r3]
                int r3 = r3 << 7
                r0 = r0 ^ r3
                if (r0 >= 0) goto L_0x0024
                r0 = r0 ^ -128(0xffffffffffffff80, float:NaN)
                goto L_0x0070
            L_0x0024:
                int r3 = r1 + 1
                byte r1 = r2[r1]
                int r1 = r1 << 14
                r0 = r0 ^ r1
                if (r0 < 0) goto L_0x0031
                r0 = r0 ^ 16256(0x3f80, float:2.278E-41)
            L_0x002f:
                r1 = r3
                goto L_0x0070
            L_0x0031:
                int r1 = r3 + 1
                byte r3 = r2[r3]
                int r3 = r3 << 21
                r0 = r0 ^ r3
                if (r0 >= 0) goto L_0x003f
                r2 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r2
                goto L_0x0070
            L_0x003f:
                int r3 = r1 + 1
                byte r1 = r2[r1]
                int r4 = r1 << 28
                r0 = r0 ^ r4
                r4 = 266354560(0xfe03f80, float:2.2112565E-29)
                r0 = r0 ^ r4
                if (r1 >= 0) goto L_0x002f
                int r1 = r3 + 1
                byte r3 = r2[r3]
                if (r3 >= 0) goto L_0x0070
                int r3 = r1 + 1
                byte r1 = r2[r1]
                if (r1 >= 0) goto L_0x002f
                int r1 = r3 + 1
                byte r3 = r2[r3]
                if (r3 >= 0) goto L_0x0070
                int r3 = r1 + 1
                byte r1 = r2[r1]
                if (r1 >= 0) goto L_0x002f
                int r1 = r3 + 1
                byte r2 = r2[r3]
                if (r2 >= 0) goto L_0x0070
            L_0x006a:
                long r0 = r5.R()
                int r0 = (int) r0
                return r0
            L_0x0070:
                r5.f10846m = r1
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.w.d.N():int");
        }

        /* JADX WARNING: Code restructure failed: missing block: B:35:0x00b4, code lost:
            if (((long) r2[r0]) < 0) goto L_0x00b6;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public long Q() throws java.io.IOException {
            /*
                r11 = this;
                int r0 = r11.f10846m
                int r1 = r11.f10844k
                if (r1 != r0) goto L_0x0008
                goto L_0x00b6
            L_0x0008:
                byte[] r2 = r11.f10843j
                int r3 = r0 + 1
                byte r0 = r2[r0]
                if (r0 < 0) goto L_0x0014
                r11.f10846m = r3
                long r0 = (long) r0
                return r0
            L_0x0014:
                int r1 = r1 - r3
                r4 = 9
                if (r1 >= r4) goto L_0x001b
                goto L_0x00b6
            L_0x001b:
                int r1 = r3 + 1
                byte r3 = r2[r3]
                int r3 = r3 << 7
                r0 = r0 ^ r3
                if (r0 >= 0) goto L_0x0029
                r0 = r0 ^ -128(0xffffffffffffff80, float:NaN)
            L_0x0026:
                long r2 = (long) r0
                goto L_0x00bd
            L_0x0029:
                int r3 = r1 + 1
                byte r1 = r2[r1]
                int r1 = r1 << 14
                r0 = r0 ^ r1
                if (r0 < 0) goto L_0x003a
                r0 = r0 ^ 16256(0x3f80, float:2.278E-41)
                long r0 = (long) r0
                r9 = r0
                r1 = r3
                r2 = r9
                goto L_0x00bd
            L_0x003a:
                int r1 = r3 + 1
                byte r3 = r2[r3]
                int r3 = r3 << 21
                r0 = r0 ^ r3
                if (r0 >= 0) goto L_0x0048
                r2 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r2
                goto L_0x0026
            L_0x0048:
                long r3 = (long) r0
                int r0 = r1 + 1
                byte r1 = r2[r1]
                long r5 = (long) r1
                r1 = 28
                long r5 = r5 << r1
                long r3 = r3 ^ r5
                r5 = 0
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 < 0) goto L_0x005f
                r1 = 266354560(0xfe03f80, double:1.315966377E-315)
            L_0x005b:
                long r2 = r3 ^ r1
                r1 = r0
                goto L_0x00bd
            L_0x005f:
                int r1 = r0 + 1
                byte r0 = r2[r0]
                long r7 = (long) r0
                r0 = 35
                long r7 = r7 << r0
                long r3 = r3 ^ r7
                int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r0 >= 0) goto L_0x0074
                r5 = -34093383808(0xfffffff80fe03f80, double:NaN)
            L_0x0071:
                long r2 = r3 ^ r5
                goto L_0x00bd
            L_0x0074:
                int r0 = r1 + 1
                byte r1 = r2[r1]
                long r7 = (long) r1
                r1 = 42
                long r7 = r7 << r1
                long r3 = r3 ^ r7
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 < 0) goto L_0x0087
                r1 = 4363953127296(0x3f80fe03f80, double:2.1560793202584E-311)
                goto L_0x005b
            L_0x0087:
                int r1 = r0 + 1
                byte r0 = r2[r0]
                long r7 = (long) r0
                r0 = 49
                long r7 = r7 << r0
                long r3 = r3 ^ r7
                int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r0 >= 0) goto L_0x009a
                r5 = -558586000294016(0xfffe03f80fe03f80, double:NaN)
                goto L_0x0071
            L_0x009a:
                int r0 = r1 + 1
                byte r1 = r2[r1]
                long r7 = (long) r1
                r1 = 56
                long r7 = r7 << r1
                long r3 = r3 ^ r7
                r7 = 71499008037633920(0xfe03f80fe03f80, double:6.838959413692434E-304)
                long r3 = r3 ^ r7
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 >= 0) goto L_0x00bb
                int r1 = r0 + 1
                byte r0 = r2[r0]
                long r7 = (long) r0
                int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
                if (r0 >= 0) goto L_0x00bc
            L_0x00b6:
                long r0 = r11.R()
                return r0
            L_0x00bb:
                r1 = r0
            L_0x00bc:
                r2 = r3
            L_0x00bd:
                r11.f10846m = r1
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.w.d.Q():long");
        }

        /* access modifiers changed from: package-private */
        public long R() throws IOException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte J = J();
                j10 |= ((long) (J & n.f92537c)) << i10;
                if ((J & 128) == 0) {
                    return j10;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        public int S() throws IOException {
            return L();
        }

        public long T() throws IOException {
            return M();
        }

        public int U() throws IOException {
            return w.b(N());
        }

        public long V() throws IOException {
            return w.c(Q());
        }

        public String W() throws IOException {
            int N = N();
            if (N > 0) {
                int i10 = this.f10844k;
                int i11 = this.f10846m;
                if (N <= i10 - i11) {
                    String str = new String(this.f10843j, i11, N, h1.f10605a);
                    this.f10846m += N;
                    return str;
                }
            }
            if (N == 0) {
                return "";
            }
            if (N > this.f10844k) {
                return new String(p0(N, false), h1.f10605a);
            }
            t0(N);
            String str2 = new String(this.f10843j, this.f10846m, N, h1.f10605a);
            this.f10846m += N;
            return str2;
        }

        public String X() throws IOException {
            byte[] bArr;
            int i10;
            int N = N();
            int i11 = this.f10846m;
            int i12 = this.f10844k;
            if (N <= i12 - i11 && N > 0) {
                bArr = this.f10843j;
                i10 = i11 + N;
            } else if (N == 0) {
                return "";
            } else {
                i11 = 0;
                if (N <= i12) {
                    t0(N);
                    bArr = this.f10843j;
                    i10 = N + 0;
                } else {
                    bArr = p0(N, false);
                    return Utf8.h(bArr, i11, N);
                }
            }
            this.f10846m = i10;
            return Utf8.h(bArr, i11, N);
        }

        public int Y() throws IOException {
            if (i()) {
                this.f10847n = 0;
                return 0;
            }
            int N = N();
            this.f10847n = N;
            if (WireFormat.a(N) != 0) {
                return this.f10847n;
            }
            throw InvalidProtocolBufferException.invalidTag();
        }

        public int Z() throws IOException {
            return N();
        }

        public void a(int i10) throws InvalidProtocolBufferException {
            if (this.f10847n != i10) {
                throw InvalidProtocolBufferException.invalidEndTag();
            }
        }

        public long a0() throws IOException {
            return Q();
        }

        @Deprecated
        public void b0(int i10, y1.a aVar) throws IOException {
            E(i10, aVar, o0.d());
        }

        public void c0() {
            this.f10848o = -this.f10846m;
        }

        public void e(boolean z10) {
        }

        public int f() {
            int i10 = this.f10849p;
            if (i10 == Integer.MAX_VALUE) {
                return -1;
            }
            return i10 - (this.f10848o + this.f10846m);
        }

        public int g() {
            return this.f10847n;
        }

        public boolean g0(int i10) throws IOException {
            int b10 = WireFormat.b(i10);
            if (b10 == 0) {
                v0();
                return true;
            } else if (b10 == 1) {
                k0(8);
                return true;
            } else if (b10 == 2) {
                k0(N());
                return true;
            } else if (b10 == 3) {
                i0();
                a(WireFormat.c(WireFormat.a(i10), 4));
                return true;
            } else if (b10 == 4) {
                return false;
            } else {
                if (b10 == 5) {
                    k0(4);
                    return true;
                }
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }

        public int h() {
            return this.f10848o + this.f10846m;
        }

        public boolean h0(int i10, CodedOutputStream codedOutputStream) throws IOException {
            int b10 = WireFormat.b(i10);
            if (b10 == 0) {
                long G = G();
                codedOutputStream.Z1(i10);
                codedOutputStream.i2(G);
                return true;
            } else if (b10 == 1) {
                long M = M();
                codedOutputStream.Z1(i10);
                codedOutputStream.D1(M);
                return true;
            } else if (b10 == 2) {
                ByteString x10 = x();
                codedOutputStream.Z1(i10);
                codedOutputStream.z1(x10);
                return true;
            } else if (b10 == 3) {
                codedOutputStream.Z1(i10);
                j0(codedOutputStream);
                int c10 = WireFormat.c(WireFormat.a(i10), 4);
                a(c10);
                codedOutputStream.Z1(c10);
                return true;
            } else if (b10 == 4) {
                return false;
            } else {
                if (b10 == 5) {
                    int L = L();
                    codedOutputStream.Z1(i10);
                    codedOutputStream.C1(L);
                    return true;
                }
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }

        public boolean i() throws IOException {
            return this.f10846m == this.f10844k && !y0(1);
        }

        /*  JADX ERROR: StackOverflow in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: 
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
            	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
            */
        public void i0() throws java.io.IOException {
            /*
                r1 = this;
            L_0x0000:
                int r0 = r1.Y()
                if (r0 == 0) goto L_0x000c
                boolean r0 = r1.g0(r0)
                if (r0 != 0) goto L_0x0000
            L_0x000c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.w.d.i0():void");
        }

        /*  JADX ERROR: StackOverflow in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: 
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
            	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
            */
        public void j0(androidx.datastore.preferences.protobuf.CodedOutputStream r2) throws java.io.IOException {
            /*
                r1 = this;
            L_0x0000:
                int r0 = r1.Y()
                if (r0 == 0) goto L_0x000c
                boolean r0 = r1.h0(r0, r2)
                if (r0 != 0) goto L_0x0000
            L_0x000c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.w.d.j0(androidx.datastore.preferences.protobuf.CodedOutputStream):void");
        }

        public void k0(int i10) throws IOException {
            int i11 = this.f10844k;
            int i12 = this.f10846m;
            if (i10 > i11 - i12 || i10 < 0) {
                u0(i10);
            } else {
                this.f10846m = i12 + i10;
            }
        }

        public void s(int i10) {
            this.f10849p = i10;
            s0();
        }

        public int t(int i10) throws InvalidProtocolBufferException {
            if (i10 >= 0) {
                int i11 = i10 + this.f10848o + this.f10846m;
                int i12 = this.f10849p;
                if (i11 <= i12) {
                    this.f10849p = i11;
                    s0();
                    return i12;
                }
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            throw InvalidProtocolBufferException.negativeSize();
        }

        public boolean u() throws IOException {
            return Q() != 0;
        }

        public byte[] v() throws IOException {
            int N = N();
            int i10 = this.f10844k;
            int i11 = this.f10846m;
            if (N > i10 - i11 || N <= 0) {
                return p0(N, false);
            }
            byte[] copyOfRange = Arrays.copyOfRange(this.f10843j, i11, i11 + N);
            this.f10846m += N;
            return copyOfRange;
        }

        public ByteBuffer w() throws IOException {
            int N = N();
            int i10 = this.f10844k;
            int i11 = this.f10846m;
            if (N > i10 - i11 || N <= 0) {
                return N == 0 ? h1.f10609e : ByteBuffer.wrap(p0(N, true));
            }
            ByteBuffer wrap = ByteBuffer.wrap(Arrays.copyOfRange(this.f10843j, i11, i11 + N));
            this.f10846m += N;
            return wrap;
        }

        public ByteString x() throws IOException {
            int N = N();
            int i10 = this.f10844k;
            int i11 = this.f10846m;
            if (N > i10 - i11 || N <= 0) {
                return N == 0 ? ByteString.EMPTY : o0(N);
            }
            ByteString copyFrom = ByteString.copyFrom(this.f10843j, i11, N);
            this.f10846m += N;
            return copyFrom;
        }

        public double y() throws IOException {
            return Double.longBitsToDouble(M());
        }

        public int z() throws IOException {
            return N();
        }
    }

    private static final class e extends w {

        /* renamed from: i  reason: collision with root package name */
        private final ByteBuffer f10854i;

        /* renamed from: j  reason: collision with root package name */
        private final boolean f10855j;

        /* renamed from: k  reason: collision with root package name */
        private final long f10856k;

        /* renamed from: l  reason: collision with root package name */
        private long f10857l;

        /* renamed from: m  reason: collision with root package name */
        private long f10858m;

        /* renamed from: n  reason: collision with root package name */
        private long f10859n;

        /* renamed from: o  reason: collision with root package name */
        private int f10860o;

        /* renamed from: p  reason: collision with root package name */
        private int f10861p;

        /* renamed from: q  reason: collision with root package name */
        private boolean f10862q;

        /* renamed from: r  reason: collision with root package name */
        private int f10863r;

        private e(ByteBuffer byteBuffer, boolean z10) {
            super();
            this.f10863r = Integer.MAX_VALUE;
            this.f10854i = byteBuffer;
            long i10 = y3.i(byteBuffer);
            this.f10856k = i10;
            this.f10857l = ((long) byteBuffer.limit()) + i10;
            long position = i10 + ((long) byteBuffer.position());
            this.f10858m = position;
            this.f10859n = position;
            this.f10855j = z10;
        }

        private int m0(long j10) {
            return (int) (j10 - this.f10856k);
        }

        static boolean n0() {
            return y3.T();
        }

        private void o0() {
            long j10 = this.f10857l + ((long) this.f10860o);
            this.f10857l = j10;
            int i10 = (int) (j10 - this.f10859n);
            int i11 = this.f10863r;
            if (i10 > i11) {
                int i12 = i10 - i11;
                this.f10860o = i12;
                this.f10857l = j10 - ((long) i12);
                return;
            }
            this.f10860o = 0;
        }

        private int p0() {
            return (int) (this.f10857l - this.f10858m);
        }

        private void q0() throws IOException {
            if (p0() >= 10) {
                r0();
            } else {
                s0();
            }
        }

        private void r0() throws IOException {
            int i10 = 0;
            while (i10 < 10) {
                long j10 = this.f10858m;
                this.f10858m = 1 + j10;
                if (y3.y(j10) < 0) {
                    i10++;
                } else {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private void s0() throws IOException {
            int i10 = 0;
            while (i10 < 10) {
                if (J() < 0) {
                    i10++;
                } else {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        /* JADX WARNING: Code restructure failed: missing block: B:10:0x0040, code lost:
            throw r4;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:5:0x002f, code lost:
            r4 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:8:0x0035, code lost:
            throw androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.truncatedMessage();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:9:0x0036, code lost:
            r3.f10854i.position(r0);
            r3.f10854i.limit(r1);
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:6:0x0031 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private java.nio.ByteBuffer t0(long r4, long r6) throws java.io.IOException {
            /*
                r3 = this;
                java.nio.ByteBuffer r0 = r3.f10854i
                int r0 = r0.position()
                java.nio.ByteBuffer r1 = r3.f10854i
                int r1 = r1.limit()
                java.nio.ByteBuffer r2 = r3.f10854i     // Catch:{ IllegalArgumentException -> 0x0031 }
                int r4 = r3.m0(r4)     // Catch:{ IllegalArgumentException -> 0x0031 }
                r2.position(r4)     // Catch:{ IllegalArgumentException -> 0x0031 }
                java.nio.ByteBuffer r4 = r3.f10854i     // Catch:{ IllegalArgumentException -> 0x0031 }
                int r5 = r3.m0(r6)     // Catch:{ IllegalArgumentException -> 0x0031 }
                r4.limit(r5)     // Catch:{ IllegalArgumentException -> 0x0031 }
                java.nio.ByteBuffer r4 = r3.f10854i     // Catch:{ IllegalArgumentException -> 0x0031 }
                java.nio.ByteBuffer r4 = r4.slice()     // Catch:{ IllegalArgumentException -> 0x0031 }
                java.nio.ByteBuffer r5 = r3.f10854i
                r5.position(r0)
                java.nio.ByteBuffer r5 = r3.f10854i
                r5.limit(r1)
                return r4
            L_0x002f:
                r4 = move-exception
                goto L_0x0036
            L_0x0031:
                androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r4 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.truncatedMessage()     // Catch:{ all -> 0x002f }
                throw r4     // Catch:{ all -> 0x002f }
            L_0x0036:
                java.nio.ByteBuffer r5 = r3.f10854i
                r5.position(r0)
                java.nio.ByteBuffer r5 = r3.f10854i
                r5.limit(r1)
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.w.e.t0(long, long):java.nio.ByteBuffer");
        }

        public int A() throws IOException {
            return L();
        }

        public long B() throws IOException {
            return M();
        }

        public float C() throws IOException {
            return Float.intBitsToFloat(L());
        }

        public <T extends y1> T D(int i10, o2<T> o2Var, o0 o0Var) throws IOException {
            int i11 = this.f10813a;
            if (i11 < this.f10814b) {
                this.f10813a = i11 + 1;
                T t10 = (y1) o2Var.z(this, o0Var);
                a(WireFormat.c(i10, 4));
                this.f10813a--;
                return t10;
            }
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }

        public void E(int i10, y1.a aVar, o0 o0Var) throws IOException {
            int i11 = this.f10813a;
            if (i11 < this.f10814b) {
                this.f10813a = i11 + 1;
                aVar.j4(this, o0Var);
                a(WireFormat.c(i10, 4));
                this.f10813a--;
                return;
            }
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }

        public int F() throws IOException {
            return N();
        }

        public long G() throws IOException {
            return Q();
        }

        public <T extends y1> T H(o2<T> o2Var, o0 o0Var) throws IOException {
            int N = N();
            if (this.f10813a < this.f10814b) {
                int t10 = t(N);
                this.f10813a++;
                T t11 = (y1) o2Var.z(this, o0Var);
                a(0);
                this.f10813a--;
                s(t10);
                return t11;
            }
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }

        public void I(y1.a aVar, o0 o0Var) throws IOException {
            int N = N();
            if (this.f10813a < this.f10814b) {
                int t10 = t(N);
                this.f10813a++;
                aVar.j4(this, o0Var);
                a(0);
                this.f10813a--;
                s(t10);
                return;
            }
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }

        public byte J() throws IOException {
            long j10 = this.f10858m;
            if (j10 != this.f10857l) {
                this.f10858m = 1 + j10;
                return y3.y(j10);
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        public byte[] K(int i10) throws IOException {
            if (i10 >= 0 && i10 <= p0()) {
                byte[] bArr = new byte[i10];
                long j10 = this.f10858m;
                long j11 = (long) i10;
                t0(j10, j10 + j11).get(bArr);
                this.f10858m += j11;
                return bArr;
            } else if (i10 > 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            } else if (i10 == 0) {
                return h1.f10608d;
            } else {
                throw InvalidProtocolBufferException.negativeSize();
            }
        }

        public int L() throws IOException {
            long j10 = this.f10858m;
            if (this.f10857l - j10 >= 4) {
                this.f10858m = 4 + j10;
                return ((y3.y(j10 + 3) & 255) << BinaryMemcacheOpcodes.FLUSHQ) | (y3.y(j10) & 255) | ((y3.y(1 + j10) & 255) << 8) | ((y3.y(2 + j10) & 255) << 16);
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        public long M() throws IOException {
            long j10 = this.f10858m;
            if (this.f10857l - j10 >= 8) {
                this.f10858m = 8 + j10;
                return ((((long) y3.y(j10 + 7)) & 255) << 56) | (((long) y3.y(j10)) & 255) | ((((long) y3.y(1 + j10)) & 255) << 8) | ((((long) y3.y(2 + j10)) & 255) << 16) | ((((long) y3.y(3 + j10)) & 255) << 24) | ((((long) y3.y(4 + j10)) & 255) << 32) | ((((long) y3.y(5 + j10)) & 255) << 40) | ((((long) y3.y(6 + j10)) & 255) << 48);
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        /* JADX WARNING: Code restructure failed: missing block: B:29:0x0083, code lost:
            if (androidx.datastore.preferences.protobuf.y3.y(r4) < 0) goto L_0x0085;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public int N() throws java.io.IOException {
            /*
                r10 = this;
                long r0 = r10.f10858m
                long r2 = r10.f10857l
                int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r2 != 0) goto L_0x000a
                goto L_0x0085
            L_0x000a:
                r2 = 1
                long r4 = r0 + r2
                byte r0 = androidx.datastore.preferences.protobuf.y3.y(r0)
                if (r0 < 0) goto L_0x0017
                r10.f10858m = r4
                return r0
            L_0x0017:
                long r6 = r10.f10857l
                long r6 = r6 - r4
                r8 = 9
                int r1 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                if (r1 >= 0) goto L_0x0021
                goto L_0x0085
            L_0x0021:
                long r6 = r4 + r2
                byte r1 = androidx.datastore.preferences.protobuf.y3.y(r4)
                int r1 = r1 << 7
                r0 = r0 ^ r1
                if (r0 >= 0) goto L_0x002f
                r0 = r0 ^ -128(0xffffffffffffff80, float:NaN)
                goto L_0x008b
            L_0x002f:
                long r4 = r6 + r2
                byte r1 = androidx.datastore.preferences.protobuf.y3.y(r6)
                int r1 = r1 << 14
                r0 = r0 ^ r1
                if (r0 < 0) goto L_0x003e
                r0 = r0 ^ 16256(0x3f80, float:2.278E-41)
            L_0x003c:
                r6 = r4
                goto L_0x008b
            L_0x003e:
                long r6 = r4 + r2
                byte r1 = androidx.datastore.preferences.protobuf.y3.y(r4)
                int r1 = r1 << 21
                r0 = r0 ^ r1
                if (r0 >= 0) goto L_0x004e
                r1 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r1
                goto L_0x008b
            L_0x004e:
                long r4 = r6 + r2
                byte r1 = androidx.datastore.preferences.protobuf.y3.y(r6)
                int r6 = r1 << 28
                r0 = r0 ^ r6
                r6 = 266354560(0xfe03f80, float:2.2112565E-29)
                r0 = r0 ^ r6
                if (r1 >= 0) goto L_0x003c
                long r6 = r4 + r2
                byte r1 = androidx.datastore.preferences.protobuf.y3.y(r4)
                if (r1 >= 0) goto L_0x008b
                long r4 = r6 + r2
                byte r1 = androidx.datastore.preferences.protobuf.y3.y(r6)
                if (r1 >= 0) goto L_0x003c
                long r6 = r4 + r2
                byte r1 = androidx.datastore.preferences.protobuf.y3.y(r4)
                if (r1 >= 0) goto L_0x008b
                long r4 = r6 + r2
                byte r1 = androidx.datastore.preferences.protobuf.y3.y(r6)
                if (r1 >= 0) goto L_0x003c
                long r6 = r4 + r2
                byte r1 = androidx.datastore.preferences.protobuf.y3.y(r4)
                if (r1 >= 0) goto L_0x008b
            L_0x0085:
                long r0 = r10.R()
                int r0 = (int) r0
                return r0
            L_0x008b:
                r10.f10858m = r6
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.w.e.N():int");
        }

        public long Q() throws IOException {
            long j10;
            long j11;
            long j12;
            byte b10;
            long j13 = this.f10858m;
            if (this.f10857l != j13) {
                long j14 = j13 + 1;
                byte y10 = y3.y(j13);
                if (y10 >= 0) {
                    this.f10858m = j14;
                    return (long) y10;
                } else if (this.f10857l - j14 >= 9) {
                    long j15 = j14 + 1;
                    byte y11 = y10 ^ (y3.y(j14) << 7);
                    if (y11 < 0) {
                        b10 = y11 ^ Byte.MIN_VALUE;
                    } else {
                        long j16 = j15 + 1;
                        byte y12 = y11 ^ (y3.y(j15) << BinaryMemcacheOpcodes.APPEND);
                        if (y12 >= 0) {
                            j10 = (long) (y12 ^ 16256);
                        } else {
                            j15 = j16 + 1;
                            byte y13 = y12 ^ (y3.y(j16) << BinaryMemcacheOpcodes.INCREMENTQ);
                            if (y13 < 0) {
                                b10 = y13 ^ -2080896;
                            } else {
                                j16 = j15 + 1;
                                long y14 = ((long) y13) ^ (((long) y3.y(j15)) << 28);
                                if (y14 >= 0) {
                                    j12 = 266354560;
                                } else {
                                    long j17 = j16 + 1;
                                    long y15 = y14 ^ (((long) y3.y(j16)) << 35);
                                    if (y15 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        j16 = j17 + 1;
                                        y14 = y15 ^ (((long) y3.y(j17)) << 42);
                                        if (y14 >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            j17 = j16 + 1;
                                            y15 = y14 ^ (((long) y3.y(j16)) << 49);
                                            if (y15 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                j16 = j17 + 1;
                                                j10 = (y15 ^ (((long) y3.y(j17)) << 56)) ^ 71499008037633920L;
                                                if (j10 < 0) {
                                                    long j18 = 1 + j16;
                                                    if (((long) y3.y(j16)) >= 0) {
                                                        j15 = j18;
                                                        this.f10858m = j15;
                                                        return j10;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    j10 = y15 ^ j11;
                                    j15 = j17;
                                    this.f10858m = j15;
                                    return j10;
                                }
                                j10 = y14 ^ j12;
                            }
                        }
                        j15 = j16;
                        this.f10858m = j15;
                        return j10;
                    }
                    j10 = (long) b10;
                    this.f10858m = j15;
                    return j10;
                }
            }
            return R();
        }

        /* access modifiers changed from: package-private */
        public long R() throws IOException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte J = J();
                j10 |= ((long) (J & n.f92537c)) << i10;
                if ((J & 128) == 0) {
                    return j10;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        public int S() throws IOException {
            return L();
        }

        public long T() throws IOException {
            return M();
        }

        public int U() throws IOException {
            return w.b(N());
        }

        public long V() throws IOException {
            return w.c(Q());
        }

        public String W() throws IOException {
            int N = N();
            if (N > 0 && N <= p0()) {
                byte[] bArr = new byte[N];
                long j10 = (long) N;
                y3.n(this.f10858m, bArr, 0, j10);
                String str = new String(bArr, h1.f10605a);
                this.f10858m += j10;
                return str;
            } else if (N == 0) {
                return "";
            } else {
                if (N < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                throw InvalidProtocolBufferException.truncatedMessage();
            }
        }

        public String X() throws IOException {
            int N = N();
            if (N > 0 && N <= p0()) {
                String g10 = Utf8.g(this.f10854i, m0(this.f10858m), N);
                this.f10858m += (long) N;
                return g10;
            } else if (N == 0) {
                return "";
            } else {
                if (N <= 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                throw InvalidProtocolBufferException.truncatedMessage();
            }
        }

        public int Y() throws IOException {
            if (i()) {
                this.f10861p = 0;
                return 0;
            }
            int N = N();
            this.f10861p = N;
            if (WireFormat.a(N) != 0) {
                return this.f10861p;
            }
            throw InvalidProtocolBufferException.invalidTag();
        }

        public int Z() throws IOException {
            return N();
        }

        public void a(int i10) throws InvalidProtocolBufferException {
            if (this.f10861p != i10) {
                throw InvalidProtocolBufferException.invalidEndTag();
            }
        }

        public long a0() throws IOException {
            return Q();
        }

        @Deprecated
        public void b0(int i10, y1.a aVar) throws IOException {
            E(i10, aVar, o0.d());
        }

        public void c0() {
            this.f10859n = this.f10858m;
        }

        public void e(boolean z10) {
            this.f10862q = z10;
        }

        public int f() {
            int i10 = this.f10863r;
            if (i10 == Integer.MAX_VALUE) {
                return -1;
            }
            return i10 - h();
        }

        public int g() {
            return this.f10861p;
        }

        public boolean g0(int i10) throws IOException {
            int b10 = WireFormat.b(i10);
            if (b10 == 0) {
                q0();
                return true;
            } else if (b10 == 1) {
                k0(8);
                return true;
            } else if (b10 == 2) {
                k0(N());
                return true;
            } else if (b10 == 3) {
                i0();
                a(WireFormat.c(WireFormat.a(i10), 4));
                return true;
            } else if (b10 == 4) {
                return false;
            } else {
                if (b10 == 5) {
                    k0(4);
                    return true;
                }
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }

        public int h() {
            return (int) (this.f10858m - this.f10859n);
        }

        public boolean h0(int i10, CodedOutputStream codedOutputStream) throws IOException {
            int b10 = WireFormat.b(i10);
            if (b10 == 0) {
                long G = G();
                codedOutputStream.Z1(i10);
                codedOutputStream.i2(G);
                return true;
            } else if (b10 == 1) {
                long M = M();
                codedOutputStream.Z1(i10);
                codedOutputStream.D1(M);
                return true;
            } else if (b10 == 2) {
                ByteString x10 = x();
                codedOutputStream.Z1(i10);
                codedOutputStream.z1(x10);
                return true;
            } else if (b10 == 3) {
                codedOutputStream.Z1(i10);
                j0(codedOutputStream);
                int c10 = WireFormat.c(WireFormat.a(i10), 4);
                a(c10);
                codedOutputStream.Z1(c10);
                return true;
            } else if (b10 == 4) {
                return false;
            } else {
                if (b10 == 5) {
                    int L = L();
                    codedOutputStream.Z1(i10);
                    codedOutputStream.C1(L);
                    return true;
                }
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }

        public boolean i() throws IOException {
            return this.f10858m == this.f10857l;
        }

        /*  JADX ERROR: StackOverflow in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: 
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
            	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
            */
        public void i0() throws java.io.IOException {
            /*
                r1 = this;
            L_0x0000:
                int r0 = r1.Y()
                if (r0 == 0) goto L_0x000c
                boolean r0 = r1.g0(r0)
                if (r0 != 0) goto L_0x0000
            L_0x000c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.w.e.i0():void");
        }

        /*  JADX ERROR: StackOverflow in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: 
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
            	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
            */
        public void j0(androidx.datastore.preferences.protobuf.CodedOutputStream r2) throws java.io.IOException {
            /*
                r1 = this;
            L_0x0000:
                int r0 = r1.Y()
                if (r0 == 0) goto L_0x000c
                boolean r0 = r1.h0(r0, r2)
                if (r0 != 0) goto L_0x0000
            L_0x000c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.w.e.j0(androidx.datastore.preferences.protobuf.CodedOutputStream):void");
        }

        public void k0(int i10) throws IOException {
            if (i10 >= 0 && i10 <= p0()) {
                this.f10858m += (long) i10;
            } else if (i10 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            } else {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
        }

        public void s(int i10) {
            this.f10863r = i10;
            o0();
        }

        public int t(int i10) throws InvalidProtocolBufferException {
            if (i10 >= 0) {
                int h10 = i10 + h();
                int i11 = this.f10863r;
                if (h10 <= i11) {
                    this.f10863r = h10;
                    o0();
                    return i11;
                }
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            throw InvalidProtocolBufferException.negativeSize();
        }

        public boolean u() throws IOException {
            return Q() != 0;
        }

        public byte[] v() throws IOException {
            return K(N());
        }

        public ByteBuffer w() throws IOException {
            int N = N();
            if (N <= 0 || N > p0()) {
                if (N == 0) {
                    return h1.f10609e;
                }
                if (N < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                throw InvalidProtocolBufferException.truncatedMessage();
            } else if (this.f10855j || !this.f10862q) {
                byte[] bArr = new byte[N];
                long j10 = (long) N;
                y3.n(this.f10858m, bArr, 0, j10);
                this.f10858m += j10;
                return ByteBuffer.wrap(bArr);
            } else {
                long j11 = this.f10858m;
                long j12 = (long) N;
                ByteBuffer t02 = t0(j11, j11 + j12);
                this.f10858m += j12;
                return t02;
            }
        }

        public ByteString x() throws IOException {
            int N = N();
            if (N <= 0 || N > p0()) {
                if (N == 0) {
                    return ByteString.EMPTY;
                }
                if (N < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                throw InvalidProtocolBufferException.truncatedMessage();
            } else if (!this.f10855j || !this.f10862q) {
                byte[] bArr = new byte[N];
                long j10 = (long) N;
                y3.n(this.f10858m, bArr, 0, j10);
                this.f10858m += j10;
                return ByteString.wrap(bArr);
            } else {
                long j11 = this.f10858m;
                long j12 = (long) N;
                ByteBuffer t02 = t0(j11, j11 + j12);
                this.f10858m += j12;
                return ByteString.wrap(t02);
            }
        }

        public double y() throws IOException {
            return Double.longBitsToDouble(M());
        }

        public int z() throws IOException {
            return N();
        }
    }

    private w() {
        this.f10814b = 100;
        this.f10815c = Integer.MAX_VALUE;
        this.f10817e = false;
    }

    public static int O(int i10, InputStream inputStream) throws IOException {
        if ((i10 & 128) == 0) {
            return i10;
        }
        int i11 = i10 & 127;
        int i12 = 7;
        while (i12 < 32) {
            int read = inputStream.read();
            if (read != -1) {
                i11 |= (read & 127) << i12;
                if ((read & 128) == 0) {
                    return i11;
                }
                i12 += 7;
            } else {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
        }
        while (i12 < 64) {
            int read2 = inputStream.read();
            if (read2 == -1) {
                throw InvalidProtocolBufferException.truncatedMessage();
            } else if ((read2 & 128) == 0) {
                return i11;
            } else {
                i12 += 7;
            }
        }
        throw InvalidProtocolBufferException.malformedVarint();
    }

    static int P(InputStream inputStream) throws IOException {
        int read = inputStream.read();
        if (read != -1) {
            return O(read, inputStream);
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int b(int i10) {
        return (-(i10 & 1)) ^ (i10 >>> 1);
    }

    public static long c(long j10) {
        return (-(j10 & 1)) ^ (j10 >>> 1);
    }

    public static w j(InputStream inputStream) {
        return k(inputStream, 4096);
    }

    public static w k(InputStream inputStream, int i10) {
        if (i10 > 0) {
            return inputStream == null ? p(h1.f10608d) : new d(inputStream, i10);
        }
        throw new IllegalArgumentException("bufferSize must be > 0");
    }

    public static w l(Iterable<ByteBuffer> iterable) {
        return !e.n0() ? j(new i1(iterable)) : m(iterable, false);
    }

    static w m(Iterable<ByteBuffer> iterable, boolean z10) {
        boolean z11 = false;
        int i10 = 0;
        for (ByteBuffer next : iterable) {
            i10 += next.remaining();
            z11 = next.hasArray() ? z11 | true : next.isDirect() ? z11 | true : z11 | true;
        }
        return z11 ? new c(iterable, i10, z10) : j(new i1(iterable));
    }

    public static w n(ByteBuffer byteBuffer) {
        return o(byteBuffer, false);
    }

    static w o(ByteBuffer byteBuffer, boolean z10) {
        if (byteBuffer.hasArray()) {
            return r(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining(), z10);
        }
        if (byteBuffer.isDirect() && e.n0()) {
            return new e(byteBuffer, z10);
        }
        int remaining = byteBuffer.remaining();
        byte[] bArr = new byte[remaining];
        byteBuffer.duplicate().get(bArr);
        return r(bArr, 0, remaining, true);
    }

    public static w p(byte[] bArr) {
        return q(bArr, 0, bArr.length);
    }

    public static w q(byte[] bArr, int i10, int i11) {
        return r(bArr, i10, i11, false);
    }

    static w r(byte[] bArr, int i10, int i11, boolean z10) {
        b bVar = new b(bArr, i10, i11, z10);
        try {
            bVar.t(i11);
            return bVar;
        } catch (InvalidProtocolBufferException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public abstract int A() throws IOException;

    public abstract long B() throws IOException;

    public abstract float C() throws IOException;

    public abstract <T extends y1> T D(int i10, o2<T> o2Var, o0 o0Var) throws IOException;

    public abstract void E(int i10, y1.a aVar, o0 o0Var) throws IOException;

    public abstract int F() throws IOException;

    public abstract long G() throws IOException;

    public abstract <T extends y1> T H(o2<T> o2Var, o0 o0Var) throws IOException;

    public abstract void I(y1.a aVar, o0 o0Var) throws IOException;

    public abstract byte J() throws IOException;

    public abstract byte[] K(int i10) throws IOException;

    public abstract int L() throws IOException;

    public abstract long M() throws IOException;

    public abstract int N() throws IOException;

    public abstract long Q() throws IOException;

    /* access modifiers changed from: package-private */
    public abstract long R() throws IOException;

    public abstract int S() throws IOException;

    public abstract long T() throws IOException;

    public abstract int U() throws IOException;

    public abstract long V() throws IOException;

    public abstract String W() throws IOException;

    public abstract String X() throws IOException;

    public abstract int Y() throws IOException;

    public abstract int Z() throws IOException;

    public abstract void a(int i10) throws InvalidProtocolBufferException;

    public abstract long a0() throws IOException;

    @Deprecated
    public abstract void b0(int i10, y1.a aVar) throws IOException;

    public abstract void c0();

    /* access modifiers changed from: package-private */
    public final void d() {
        this.f10817e = true;
    }

    public final int d0(int i10) {
        if (i10 >= 0) {
            int i11 = this.f10814b;
            this.f10814b = i10;
            return i11;
        }
        throw new IllegalArgumentException("Recursion limit cannot be negative: " + i10);
    }

    public abstract void e(boolean z10);

    public final int e0(int i10) {
        if (i10 >= 0) {
            int i11 = this.f10815c;
            this.f10815c = i10;
            return i11;
        }
        throw new IllegalArgumentException("Size limit cannot be negative: " + i10);
    }

    public abstract int f();

    /* access modifiers changed from: package-private */
    public final boolean f0() {
        return this.f10817e;
    }

    public abstract int g();

    public abstract boolean g0(int i10) throws IOException;

    public abstract int h();

    @Deprecated
    public abstract boolean h0(int i10, CodedOutputStream codedOutputStream) throws IOException;

    public abstract boolean i() throws IOException;

    public abstract void i0() throws IOException;

    public abstract void j0(CodedOutputStream codedOutputStream) throws IOException;

    public abstract void k0(int i10) throws IOException;

    /* access modifiers changed from: package-private */
    public final void l0() {
        this.f10817e = false;
    }

    public abstract void s(int i10);

    public abstract int t(int i10) throws InvalidProtocolBufferException;

    public abstract boolean u() throws IOException;

    public abstract byte[] v() throws IOException;

    public abstract ByteBuffer w() throws IOException;

    public abstract ByteString x() throws IOException;

    public abstract double y() throws IOException;

    public abstract int z() throws IOException;
}
