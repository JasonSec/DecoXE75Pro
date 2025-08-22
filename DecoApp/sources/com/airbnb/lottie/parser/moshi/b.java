package com.airbnb.lottie.parser.moshi;

import androidx.annotation.Nullable;
import com.airbnb.lottie.parser.moshi.JsonReader;
import io.netty.util.internal.StringUtil;
import java.io.EOFException;
import java.io.IOException;
import ok.a;
import okio.ByteString;
import okio.c;
import okio.e;

final class b extends JsonReader {
    private static final int A = 7;
    private static final int B = 8;
    private static final int C = 9;
    private static final int D = 10;
    private static final int E = 11;
    private static final int F = 12;
    private static final int G = 13;
    private static final int H = 14;
    private static final int I = 15;
    private static final int J = 16;
    private static final int K = 17;
    private static final int L = 18;
    private static final int M = 0;
    private static final int P = 1;
    private static final int Q = 2;
    private static final int S = 3;
    private static final int W = 4;
    private static final int X = 5;
    private static final int Y = 6;
    private static final int Z = 7;

    /* renamed from: n  reason: collision with root package name */
    private static final long f17157n = -922337203685477580L;

    /* renamed from: o  reason: collision with root package name */
    private static final ByteString f17158o = ByteString.encodeUtf8("'\\");

    /* renamed from: p  reason: collision with root package name */
    private static final ByteString f17159p = ByteString.encodeUtf8("\"\\");

    /* renamed from: q  reason: collision with root package name */
    private static final ByteString f17160q = ByteString.encodeUtf8("{}[]:, \n\t\r\f/\\;#=");

    /* renamed from: r  reason: collision with root package name */
    private static final ByteString f17161r = ByteString.encodeUtf8("\n\r");

    /* renamed from: s  reason: collision with root package name */
    private static final ByteString f17162s = ByteString.encodeUtf8("*/");

    /* renamed from: t  reason: collision with root package name */
    private static final int f17163t = 0;

    /* renamed from: u  reason: collision with root package name */
    private static final int f17164u = 1;

    /* renamed from: v  reason: collision with root package name */
    private static final int f17165v = 2;

    /* renamed from: w  reason: collision with root package name */
    private static final int f17166w = 3;

    /* renamed from: x  reason: collision with root package name */
    private static final int f17167x = 4;

    /* renamed from: y  reason: collision with root package name */
    private static final int f17168y = 5;

    /* renamed from: z  reason: collision with root package name */
    private static final int f17169z = 6;

    /* renamed from: h  reason: collision with root package name */
    private final e f17170h;

    /* renamed from: i  reason: collision with root package name */
    private final c f17171i;

    /* renamed from: j  reason: collision with root package name */
    private int f17172j = 0;

    /* renamed from: k  reason: collision with root package name */
    private long f17173k;

    /* renamed from: l  reason: collision with root package name */
    private int f17174l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private String f17175m;

    b(e eVar) {
        if (eVar != null) {
            this.f17170h = eVar;
            this.f17171i = eVar.f();
            A(6);
            return;
        }
        throw new NullPointerException("source == null");
    }

    private char D0() throws IOException {
        int i10;
        int i11;
        if (this.f17170h.request(1)) {
            byte readByte = this.f17171i.readByte();
            if (readByte == 10 || readByte == 34 || readByte == 39 || readByte == 47 || readByte == 92) {
                return (char) readByte;
            }
            if (readByte == 98) {
                return 8;
            }
            if (readByte == 102) {
                return 12;
            }
            if (readByte == 110) {
                return 10;
            }
            if (readByte == 114) {
                return StringUtil.CARRIAGE_RETURN;
            }
            if (readByte == 116) {
                return 9;
            }
            if (readByte != 117) {
                if (this.f17121e) {
                    return (char) readByte;
                }
                throw I("Invalid escape sequence: \\" + ((char) readByte));
            } else if (this.f17170h.request(4)) {
                char c10 = 0;
                for (int i12 = 0; i12 < 4; i12++) {
                    byte x10 = this.f17171i.x((long) i12);
                    char c11 = (char) (c10 << 4);
                    if (x10 < 48 || x10 > 57) {
                        if (x10 >= 97 && x10 <= 102) {
                            i10 = x10 - 97;
                        } else if (x10 < 65 || x10 > 70) {
                            throw I("\\u" + this.f17171i.T1(4));
                        } else {
                            i10 = x10 - 65;
                        }
                        i11 = i10 + 10;
                    } else {
                        i11 = x10 - 48;
                    }
                    c10 = (char) (c11 + i11);
                }
                this.f17171i.skip(4);
                return c10;
            } else {
                throw new EOFException("Unterminated escape sequence at path " + getPath());
            }
        } else {
            throw I("Unterminated escape sequence");
        }
    }

    private void E0(ByteString byteString) throws IOException {
        while (true) {
            long w02 = this.f17170h.w0(byteString);
            if (w02 == -1) {
                throw I("Unterminated string");
            } else if (this.f17171i.x(w02) == 92) {
                this.f17171i.skip(w02 + 1);
                D0();
            } else {
                this.f17171i.skip(w02 + 1);
                return;
            }
        }
    }

    private boolean L0() throws IOException {
        e eVar = this.f17170h;
        ByteString byteString = f17162s;
        long o02 = eVar.o0(byteString);
        boolean z10 = o02 != -1;
        c cVar = this.f17171i;
        cVar.skip(z10 ? o02 + ((long) byteString.size()) : cVar.x1());
        return z10;
    }

    private void M() throws IOException {
        if (!this.f17121e) {
            throw I("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:40:0x00a0  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x0110  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int N() throws java.io.IOException {
        /*
            r16 = this;
            r0 = r16
            int[] r1 = r0.f17118b
            int r2 = r0.f17117a
            int r3 = r2 + -1
            r3 = r1[r3]
            r4 = 0
            r6 = 8
            r8 = 34
            r9 = 93
            r10 = 3
            r11 = 7
            r12 = 59
            r13 = 44
            r14 = 4
            r15 = 2
            r7 = 1
            if (r3 != r7) goto L_0x0022
            int r2 = r2 - r7
            r1[r2] = r15
            goto L_0x009a
        L_0x0022:
            if (r3 != r15) goto L_0x003d
            int r1 = r0.U(r7)
            okio.c r2 = r0.f17171i
            r2.readByte()
            if (r1 == r13) goto L_0x009a
            if (r1 == r12) goto L_0x0094
            if (r1 != r9) goto L_0x0036
            r0.f17172j = r14
            return r14
        L_0x0036:
            java.lang.String r1 = "Unterminated array"
            com.airbnb.lottie.parser.moshi.JsonEncodingException r1 = r0.I(r1)
            throw r1
        L_0x003d:
            r15 = 5
            if (r3 == r10) goto L_0x0121
            if (r3 != r15) goto L_0x0044
            goto L_0x0121
        L_0x0044:
            if (r3 != r14) goto L_0x007e
            int r2 = r2 - r7
            r1[r2] = r15
            int r1 = r0.U(r7)
            okio.c r2 = r0.f17171i
            r2.readByte()
            r2 = 58
            if (r1 == r2) goto L_0x009a
            r2 = 61
            if (r1 != r2) goto L_0x0077
            r16.M()
            okio.e r1 = r0.f17170h
            r14 = 1
            boolean r1 = r1.request(r14)
            if (r1 == 0) goto L_0x009a
            okio.c r1 = r0.f17171i
            byte r1 = r1.x(r4)
            r2 = 62
            if (r1 != r2) goto L_0x009a
            okio.c r1 = r0.f17171i
            r1.readByte()
            goto L_0x009a
        L_0x0077:
            java.lang.String r1 = "Expected ':'"
            com.airbnb.lottie.parser.moshi.JsonEncodingException r1 = r0.I(r1)
            throw r1
        L_0x007e:
            r14 = 6
            if (r3 != r14) goto L_0x0085
            int r2 = r2 - r7
            r1[r2] = r11
            goto L_0x009a
        L_0x0085:
            if (r3 != r11) goto L_0x0098
            r1 = 0
            int r1 = r0.U(r1)
            r2 = -1
            if (r1 != r2) goto L_0x0094
            r1 = 18
        L_0x0091:
            r0.f17172j = r1
            return r1
        L_0x0094:
            r16.M()
            goto L_0x009a
        L_0x0098:
            if (r3 == r6) goto L_0x0119
        L_0x009a:
            int r1 = r0.U(r7)
            if (r1 == r8) goto L_0x0110
            r2 = 39
            if (r1 == r2) goto L_0x0105
            if (r1 == r13) goto L_0x00f2
            if (r1 == r12) goto L_0x00f2
            r2 = 91
            if (r1 == r2) goto L_0x00ea
            if (r1 == r9) goto L_0x00e1
            r2 = 123(0x7b, float:1.72E-43)
            if (r1 == r2) goto L_0x00d9
            int r1 = r16.l0()
            if (r1 == 0) goto L_0x00b9
            return r1
        L_0x00b9:
            int r1 = r16.x0()
            if (r1 == 0) goto L_0x00c0
            return r1
        L_0x00c0:
            okio.c r1 = r0.f17171i
            byte r1 = r1.x(r4)
            boolean r1 = r0.R(r1)
            if (r1 == 0) goto L_0x00d2
            r16.M()
            r1 = 10
            goto L_0x0091
        L_0x00d2:
            java.lang.String r1 = "Expected value"
            com.airbnb.lottie.parser.moshi.JsonEncodingException r1 = r0.I(r1)
            throw r1
        L_0x00d9:
            okio.c r1 = r0.f17171i
            r1.readByte()
            r0.f17172j = r7
            return r7
        L_0x00e1:
            if (r3 != r7) goto L_0x00f2
            okio.c r1 = r0.f17171i
            r1.readByte()
            r1 = 4
            goto L_0x0091
        L_0x00ea:
            okio.c r1 = r0.f17171i
            r1.readByte()
            r0.f17172j = r10
            return r10
        L_0x00f2:
            if (r3 == r7) goto L_0x00ff
            r1 = 2
            if (r3 != r1) goto L_0x00f8
            goto L_0x00ff
        L_0x00f8:
            java.lang.String r1 = "Unexpected value"
            com.airbnb.lottie.parser.moshi.JsonEncodingException r1 = r0.I(r1)
            throw r1
        L_0x00ff:
            r16.M()
            r0.f17172j = r11
            return r11
        L_0x0105:
            r16.M()
            okio.c r1 = r0.f17171i
            r1.readByte()
            r0.f17172j = r6
            return r6
        L_0x0110:
            okio.c r1 = r0.f17171i
            r1.readByte()
            r1 = 9
            goto L_0x0091
        L_0x0119:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "JsonReader is closed"
            r1.<init>(r2)
            throw r1
        L_0x0121:
            int r2 = r2 - r7
            r4 = 4
            r1[r2] = r4
            r1 = 125(0x7d, float:1.75E-43)
            if (r3 != r15) goto L_0x0145
            int r2 = r0.U(r7)
            okio.c r4 = r0.f17171i
            r4.readByte()
            if (r2 == r13) goto L_0x0145
            if (r2 == r12) goto L_0x0142
            if (r2 != r1) goto L_0x013b
        L_0x0138:
            r1 = 2
            goto L_0x0091
        L_0x013b:
            java.lang.String r1 = "Unterminated object"
            com.airbnb.lottie.parser.moshi.JsonEncodingException r1 = r0.I(r1)
            throw r1
        L_0x0142:
            r16.M()
        L_0x0145:
            int r2 = r0.U(r7)
            if (r2 == r8) goto L_0x017f
            r4 = 39
            if (r2 == r4) goto L_0x0173
            java.lang.String r4 = "Expected name"
            if (r2 == r1) goto L_0x0166
            r16.M()
            char r1 = (char) r2
            boolean r1 = r0.R(r1)
            if (r1 == 0) goto L_0x0161
            r1 = 14
            goto L_0x0091
        L_0x0161:
            com.airbnb.lottie.parser.moshi.JsonEncodingException r1 = r0.I(r4)
            throw r1
        L_0x0166:
            if (r3 == r15) goto L_0x016e
            okio.c r1 = r0.f17171i
            r1.readByte()
            goto L_0x0138
        L_0x016e:
            com.airbnb.lottie.parser.moshi.JsonEncodingException r1 = r0.I(r4)
            throw r1
        L_0x0173:
            okio.c r1 = r0.f17171i
            r1.readByte()
            r16.M()
            r1 = 12
            goto L_0x0091
        L_0x017f:
            okio.c r1 = r0.f17171i
            r1.readByte()
            r1 = 13
            goto L_0x0091
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.moshi.b.N():int");
    }

    private int O(String str, JsonReader.a aVar) {
        int length = aVar.f17123a.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (str.equals(aVar.f17123a[i10])) {
                this.f17172j = 0;
                this.f17119c[this.f17117a - 1] = str;
                return i10;
            }
        }
        return -1;
    }

    private int P(String str, JsonReader.a aVar) {
        int length = aVar.f17123a.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (str.equals(aVar.f17123a[i10])) {
                this.f17172j = 0;
                int[] iArr = this.f17120d;
                int i11 = this.f17117a - 1;
                iArr[i11] = iArr[i11] + 1;
                return i10;
            }
        }
        return -1;
    }

    private boolean R(int i10) throws IOException {
        if (i10 == 9 || i10 == 10 || i10 == 12 || i10 == 13 || i10 == 32) {
            return false;
        }
        if (i10 != 35) {
            if (i10 == 44) {
                return false;
            }
            if (!(i10 == 47 || i10 == 61)) {
                if (i10 == 123 || i10 == 125 || i10 == 58) {
                    return false;
                }
                if (i10 != 59) {
                    switch (i10) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        M();
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0025, code lost:
        r6.f17171i.skip((long) (r3 - 1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002f, code lost:
        if (r1 != 47) goto L_0x0074;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0039, code lost:
        if (r6.f17170h.request(2) != false) goto L_0x003c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x003b, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x003c, code lost:
        M();
        r3 = r6.f17171i.x(1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0049, code lost:
        if (r3 == 42) goto L_0x005c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x004b, code lost:
        if (r3 == 47) goto L_0x004e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x004d, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x004e, code lost:
        r6.f17171i.readByte();
        r6.f17171i.readByte();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0058, code lost:
        a1();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x005c, code lost:
        r6.f17171i.readByte();
        r6.f17171i.readByte();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x006a, code lost:
        if (L0() == false) goto L_0x006d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0073, code lost:
        throw I("Unterminated comment");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0076, code lost:
        if (r1 != 35) goto L_0x007c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0078, code lost:
        M();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x007c, code lost:
        return r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int U(boolean r7) throws java.io.IOException {
        /*
            r6 = this;
            r0 = 0
        L_0x0001:
            r1 = r0
        L_0x0002:
            okio.e r2 = r6.f17170h
            int r3 = r1 + 1
            long r4 = (long) r3
            boolean r2 = r2.request(r4)
            if (r2 == 0) goto L_0x007f
            okio.c r2 = r6.f17171i
            long r4 = (long) r1
            byte r1 = r2.x(r4)
            r2 = 10
            if (r1 == r2) goto L_0x007d
            r2 = 32
            if (r1 == r2) goto L_0x007d
            r2 = 13
            if (r1 == r2) goto L_0x007d
            r2 = 9
            if (r1 != r2) goto L_0x0025
            goto L_0x007d
        L_0x0025:
            okio.c r2 = r6.f17171i
            int r3 = r3 + -1
            long r3 = (long) r3
            r2.skip(r3)
            r2 = 47
            if (r1 != r2) goto L_0x0074
            okio.e r3 = r6.f17170h
            r4 = 2
            boolean r3 = r3.request(r4)
            if (r3 != 0) goto L_0x003c
            return r1
        L_0x003c:
            r6.M()
            okio.c r3 = r6.f17171i
            r4 = 1
            byte r3 = r3.x(r4)
            r4 = 42
            if (r3 == r4) goto L_0x005c
            if (r3 == r2) goto L_0x004e
            return r1
        L_0x004e:
            okio.c r1 = r6.f17171i
            r1.readByte()
            okio.c r1 = r6.f17171i
            r1.readByte()
        L_0x0058:
            r6.a1()
            goto L_0x0001
        L_0x005c:
            okio.c r1 = r6.f17171i
            r1.readByte()
            okio.c r1 = r6.f17171i
            r1.readByte()
            boolean r1 = r6.L0()
            if (r1 == 0) goto L_0x006d
            goto L_0x0001
        L_0x006d:
            java.lang.String r7 = "Unterminated comment"
            com.airbnb.lottie.parser.moshi.JsonEncodingException r7 = r6.I(r7)
            throw r7
        L_0x0074:
            r2 = 35
            if (r1 != r2) goto L_0x007c
            r6.M()
            goto L_0x0058
        L_0x007c:
            return r1
        L_0x007d:
            r1 = r3
            goto L_0x0002
        L_0x007f:
            if (r7 != 0) goto L_0x0083
            r7 = -1
            return r7
        L_0x0083:
            java.io.EOFException r7 = new java.io.EOFException
            java.lang.String r0 = "End of input"
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.moshi.b.U(boolean):int");
    }

    private void a1() throws IOException {
        long w02 = this.f17170h.w0(f17161r);
        c cVar = this.f17171i;
        cVar.skip(w02 != -1 ? w02 + 1 : cVar.x1());
    }

    private String b0(ByteString byteString) throws IOException {
        StringBuilder sb2 = null;
        while (true) {
            long w02 = this.f17170h.w0(byteString);
            if (w02 == -1) {
                throw I("Unterminated string");
            } else if (this.f17171i.x(w02) == 92) {
                if (sb2 == null) {
                    sb2 = new StringBuilder();
                }
                sb2.append(this.f17171i.T1(w02));
                this.f17171i.readByte();
                sb2.append(D0());
            } else {
                String T1 = this.f17171i.T1(w02);
                if (sb2 == null) {
                    this.f17171i.readByte();
                    return T1;
                }
                sb2.append(T1);
                this.f17171i.readByte();
                return sb2.toString();
            }
        }
    }

    private String d0() throws IOException {
        long w02 = this.f17170h.w0(f17160q);
        return w02 != -1 ? this.f17171i.T1(w02) : this.f17171i.x3();
    }

    private void g1() throws IOException {
        long w02 = this.f17170h.w0(f17160q);
        c cVar = this.f17171i;
        if (w02 == -1) {
            w02 = cVar.x1();
        }
        cVar.skip(w02);
    }

    private int l0() throws IOException {
        int i10;
        String str;
        String str2;
        byte x10 = this.f17171i.x(0);
        if (x10 == 116 || x10 == 84) {
            str2 = a.f87262g;
            str = "TRUE";
            i10 = 5;
        } else if (x10 == 102 || x10 == 70) {
            str2 = a.f87261f;
            str = "FALSE";
            i10 = 6;
        } else if (x10 != 110 && x10 != 78) {
            return 0;
        } else {
            str2 = "null";
            str = "NULL";
            i10 = 7;
        }
        int length = str2.length();
        int i11 = 1;
        while (i11 < length) {
            int i12 = i11 + 1;
            if (!this.f17170h.request((long) i12)) {
                return 0;
            }
            byte x11 = this.f17171i.x((long) i11);
            if (x11 != str2.charAt(i11) && x11 != str.charAt(i11)) {
                return 0;
            }
            i11 = i12;
        }
        if (this.f17170h.request((long) (length + 1)) && R(this.f17171i.x((long) length))) {
            return 0;
        }
        this.f17171i.skip((long) length);
        this.f17172j = i10;
        return i10;
    }

    private int x0() throws IOException {
        int i10;
        byte x10;
        char c10;
        boolean z10 = true;
        long j10 = 0;
        int i11 = 0;
        char c11 = 0;
        boolean z11 = false;
        boolean z12 = true;
        while (true) {
            int i12 = i11 + 1;
            if (!this.f17170h.request((long) i12)) {
                break;
            }
            x10 = this.f17171i.x((long) i11);
            if (x10 == 43) {
                c10 = 6;
                if (c11 != 5) {
                    return 0;
                }
            } else if (x10 != 69 && x10 != 101) {
                if (x10 == 45) {
                    c10 = 6;
                    if (c11 == 0) {
                        c11 = 1;
                        z11 = true;
                    } else if (c11 != 5) {
                        return 0;
                    }
                } else if (x10 != 46) {
                    if (x10 >= 48 && x10 <= 57) {
                        if (c11 == z10 || c11 == 0) {
                            j10 = (long) (-(x10 - 48));
                            c11 = 2;
                        } else if (c11 == 2) {
                            if (j10 == 0) {
                                return 0;
                            }
                            long j11 = (10 * j10) - ((long) (x10 - 48));
                            int i13 = (j10 > f17157n ? 1 : (j10 == f17157n ? 0 : -1));
                            z12 &= i13 > 0 || (i13 == 0 && j11 < j10);
                            j10 = j11;
                        } else if (c11 == 3) {
                            c11 = 4;
                        } else if (c11 == 5 || c11 == 6) {
                            c11 = 7;
                        }
                    }
                } else if (c11 != 2) {
                    return 0;
                } else {
                    c11 = 3;
                }
                i11 = i12;
                z10 = true;
            } else if (c11 != 2 && c11 != 4) {
                return 0;
            } else {
                c11 = 5;
                i11 = i12;
                z10 = true;
            }
            c11 = c10;
            i11 = i12;
            z10 = true;
        }
        if (R(x10)) {
            return 0;
        }
        if (c11 == 2 && z12 && ((j10 != Long.MIN_VALUE || z11) && (j10 != 0 || !z11))) {
            if (!z11) {
                j10 = -j10;
            }
            this.f17173k = j10;
            this.f17171i.skip((long) i11);
            i10 = 16;
        } else if (c11 != 2 && c11 != 4 && c11 != 7) {
            return 0;
        } else {
            this.f17174l = i11;
            i10 = 17;
        }
        this.f17172j = i10;
        return i10;
    }

    public int B(JsonReader.a aVar) throws IOException {
        int i10 = this.f17172j;
        if (i10 == 0) {
            i10 = N();
        }
        if (i10 < 12 || i10 > 15) {
            return -1;
        }
        if (i10 == 15) {
            return O(this.f17175m, aVar);
        }
        int V3 = this.f17170h.V3(aVar.f17124b);
        if (V3 != -1) {
            this.f17172j = 0;
            this.f17119c[this.f17117a - 1] = aVar.f17123a[V3];
            return V3;
        }
        String str = this.f17119c[this.f17117a - 1];
        String r10 = r();
        int O = O(r10, aVar);
        if (O == -1) {
            this.f17172j = 15;
            this.f17175m = r10;
            this.f17119c[this.f17117a - 1] = str;
        }
        return O;
    }

    public void C() throws IOException {
        ByteString byteString;
        if (!this.f17122f) {
            int i10 = this.f17172j;
            if (i10 == 0) {
                i10 = N();
            }
            if (i10 == 14) {
                g1();
            } else {
                if (i10 == 13) {
                    byteString = f17159p;
                } else if (i10 == 12) {
                    byteString = f17158o;
                } else if (i10 != 15) {
                    throw new JsonDataException("Expected a name but was " + z() + " at path " + getPath());
                }
                E0(byteString);
            }
            this.f17172j = 0;
            this.f17119c[this.f17117a - 1] = "null";
            return;
        }
        throw new JsonDataException("Cannot skip unexpected " + z() + " at " + getPath());
    }

    public void D() throws IOException {
        ByteString byteString;
        if (!this.f17122f) {
            int i10 = 0;
            do {
                int i11 = this.f17172j;
                if (i11 == 0) {
                    i11 = N();
                }
                if (i11 == 3) {
                    A(1);
                } else if (i11 == 1) {
                    A(3);
                } else {
                    if (i11 == 4) {
                        i10--;
                        if (i10 < 0) {
                            throw new JsonDataException("Expected a value but was " + z() + " at path " + getPath());
                        }
                    } else if (i11 == 2) {
                        i10--;
                        if (i10 < 0) {
                            throw new JsonDataException("Expected a value but was " + z() + " at path " + getPath());
                        }
                    } else if (i11 == 14 || i11 == 10) {
                        g1();
                        this.f17172j = 0;
                    } else {
                        if (i11 == 9 || i11 == 13) {
                            byteString = f17159p;
                        } else if (i11 == 8 || i11 == 12) {
                            byteString = f17158o;
                        } else {
                            if (i11 == 17) {
                                this.f17171i.skip((long) this.f17174l);
                            } else if (i11 == 18) {
                                throw new JsonDataException("Expected a value but was " + z() + " at path " + getPath());
                            }
                            this.f17172j = 0;
                        }
                        E0(byteString);
                        this.f17172j = 0;
                    }
                    this.f17117a--;
                    this.f17172j = 0;
                }
                i10++;
                this.f17172j = 0;
            } while (i10 != 0);
            int[] iArr = this.f17120d;
            int i12 = this.f17117a;
            int i13 = i12 - 1;
            iArr[i13] = iArr[i13] + 1;
            this.f17119c[i12 - 1] = "null";
            return;
        }
        throw new JsonDataException("Cannot skip unexpected " + z() + " at " + getPath());
    }

    public void c() throws IOException {
        int i10 = this.f17172j;
        if (i10 == 0) {
            i10 = N();
        }
        if (i10 == 3) {
            A(1);
            this.f17120d[this.f17117a - 1] = 0;
            this.f17172j = 0;
            return;
        }
        throw new JsonDataException("Expected BEGIN_ARRAY but was " + z() + " at path " + getPath());
    }

    public void close() throws IOException {
        this.f17172j = 0;
        this.f17118b[0] = 8;
        this.f17117a = 1;
        this.f17171i.a();
        this.f17170h.close();
    }

    public void e() throws IOException {
        int i10 = this.f17172j;
        if (i10 == 0) {
            i10 = N();
        }
        if (i10 == 1) {
            A(3);
            this.f17172j = 0;
            return;
        }
        throw new JsonDataException("Expected BEGIN_OBJECT but was " + z() + " at path " + getPath());
    }

    public void g() throws IOException {
        int i10 = this.f17172j;
        if (i10 == 0) {
            i10 = N();
        }
        if (i10 == 4) {
            int i11 = this.f17117a - 1;
            this.f17117a = i11;
            int[] iArr = this.f17120d;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
            this.f17172j = 0;
            return;
        }
        throw new JsonDataException("Expected END_ARRAY but was " + z() + " at path " + getPath());
    }

    public void h() throws IOException {
        int i10 = this.f17172j;
        if (i10 == 0) {
            i10 = N();
        }
        if (i10 == 2) {
            int i11 = this.f17117a - 1;
            this.f17117a = i11;
            this.f17119c[i11] = null;
            int[] iArr = this.f17120d;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
            this.f17172j = 0;
            return;
        }
        throw new JsonDataException("Expected END_OBJECT but was " + z() + " at path " + getPath());
    }

    public boolean j() throws IOException {
        int i10 = this.f17172j;
        if (i10 == 0) {
            i10 = N();
        }
        return (i10 == 2 || i10 == 4 || i10 == 18) ? false : true;
    }

    public boolean l() throws IOException {
        int i10 = this.f17172j;
        if (i10 == 0) {
            i10 = N();
        }
        if (i10 == 5) {
            this.f17172j = 0;
            int[] iArr = this.f17120d;
            int i11 = this.f17117a - 1;
            iArr[i11] = iArr[i11] + 1;
            return true;
        } else if (i10 == 6) {
            this.f17172j = 0;
            int[] iArr2 = this.f17120d;
            int i12 = this.f17117a - 1;
            iArr2[i12] = iArr2[i12] + 1;
            return false;
        } else {
            throw new JsonDataException("Expected a boolean but was " + z() + " at path " + getPath());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x008c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public double m() throws java.io.IOException {
        /*
            r8 = this;
            int r0 = r8.f17172j
            if (r0 != 0) goto L_0x0008
            int r0 = r8.N()
        L_0x0008:
            r1 = 16
            r2 = 0
            if (r0 != r1) goto L_0x001f
            r8.f17172j = r2
            int[] r0 = r8.f17120d
            int r1 = r8.f17117a
            int r1 = r1 + -1
            r2 = r0[r1]
            int r2 = r2 + 1
            r0[r1] = r2
            long r0 = r8.f17173k
            double r0 = (double) r0
            return r0
        L_0x001f:
            r1 = 17
            java.lang.String r3 = "Expected a double but was "
            r4 = 11
            java.lang.String r5 = " at path "
            if (r0 != r1) goto L_0x0035
            okio.c r0 = r8.f17171i
            int r1 = r8.f17174l
            long r6 = (long) r1
            java.lang.String r0 = r0.T1(r6)
        L_0x0032:
            r8.f17175m = r0
            goto L_0x0052
        L_0x0035:
            r1 = 9
            if (r0 != r1) goto L_0x0040
            okio.ByteString r0 = f17159p
        L_0x003b:
            java.lang.String r0 = r8.b0(r0)
            goto L_0x0032
        L_0x0040:
            r1 = 8
            if (r0 != r1) goto L_0x0047
            okio.ByteString r0 = f17158o
            goto L_0x003b
        L_0x0047:
            r1 = 10
            if (r0 != r1) goto L_0x0050
            java.lang.String r0 = r8.d0()
            goto L_0x0032
        L_0x0050:
            if (r0 != r4) goto L_0x00bf
        L_0x0052:
            r8.f17172j = r4
            java.lang.String r0 = r8.f17175m     // Catch:{ NumberFormatException -> 0x009e }
            double r0 = java.lang.Double.parseDouble(r0)     // Catch:{ NumberFormatException -> 0x009e }
            boolean r3 = r8.f17121e
            if (r3 != 0) goto L_0x008c
            boolean r3 = java.lang.Double.isNaN(r0)
            if (r3 != 0) goto L_0x006b
            boolean r3 = java.lang.Double.isInfinite(r0)
            if (r3 != 0) goto L_0x006b
            goto L_0x008c
        L_0x006b:
            com.airbnb.lottie.parser.moshi.JsonEncodingException r2 = new com.airbnb.lottie.parser.moshi.JsonEncodingException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "JSON forbids NaN and infinities: "
            r3.append(r4)
            r3.append(r0)
            r3.append(r5)
            java.lang.String r0 = r8.getPath()
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r2.<init>(r0)
            throw r2
        L_0x008c:
            r3 = 0
            r8.f17175m = r3
            r8.f17172j = r2
            int[] r2 = r8.f17120d
            int r3 = r8.f17117a
            int r3 = r3 + -1
            r4 = r2[r3]
            int r4 = r4 + 1
            r2[r3] = r4
            return r0
        L_0x009e:
            com.airbnb.lottie.parser.moshi.JsonDataException r0 = new com.airbnb.lottie.parser.moshi.JsonDataException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r3)
            java.lang.String r2 = r8.f17175m
            r1.append(r2)
            r1.append(r5)
            java.lang.String r2 = r8.getPath()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x00bf:
            com.airbnb.lottie.parser.moshi.JsonDataException r0 = new com.airbnb.lottie.parser.moshi.JsonDataException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r3)
            com.airbnb.lottie.parser.moshi.JsonReader$Token r2 = r8.z()
            r1.append(r2)
            r1.append(r5)
            java.lang.String r2 = r8.getPath()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.moshi.b.m():double");
    }

    public int q() throws IOException {
        int i10 = this.f17172j;
        if (i10 == 0) {
            i10 = N();
        }
        if (i10 == 16) {
            long j10 = this.f17173k;
            int i11 = (int) j10;
            if (j10 == ((long) i11)) {
                this.f17172j = 0;
                int[] iArr = this.f17120d;
                int i12 = this.f17117a - 1;
                iArr[i12] = iArr[i12] + 1;
                return i11;
            }
            throw new JsonDataException("Expected an int but was " + this.f17173k + " at path " + getPath());
        }
        if (i10 == 17) {
            this.f17175m = this.f17171i.T1((long) this.f17174l);
        } else if (i10 == 9 || i10 == 8) {
            String b02 = b0(i10 == 9 ? f17159p : f17158o);
            this.f17175m = b02;
            try {
                int parseInt = Integer.parseInt(b02);
                this.f17172j = 0;
                int[] iArr2 = this.f17120d;
                int i13 = this.f17117a - 1;
                iArr2[i13] = iArr2[i13] + 1;
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        } else if (i10 != 11) {
            throw new JsonDataException("Expected an int but was " + z() + " at path " + getPath());
        }
        this.f17172j = 11;
        try {
            double parseDouble = Double.parseDouble(this.f17175m);
            int i14 = (int) parseDouble;
            if (((double) i14) == parseDouble) {
                this.f17175m = null;
                this.f17172j = 0;
                int[] iArr3 = this.f17120d;
                int i15 = this.f17117a - 1;
                iArr3[i15] = iArr3[i15] + 1;
                return i14;
            }
            throw new JsonDataException("Expected an int but was " + this.f17175m + " at path " + getPath());
        } catch (NumberFormatException unused2) {
            throw new JsonDataException("Expected an int but was " + this.f17175m + " at path " + getPath());
        }
    }

    public String r() throws IOException {
        String str;
        ByteString byteString;
        int i10 = this.f17172j;
        if (i10 == 0) {
            i10 = N();
        }
        if (i10 == 14) {
            str = d0();
        } else {
            if (i10 == 13) {
                byteString = f17159p;
            } else if (i10 == 12) {
                byteString = f17158o;
            } else if (i10 == 15) {
                str = this.f17175m;
            } else {
                throw new JsonDataException("Expected a name but was " + z() + " at path " + getPath());
            }
            str = b0(byteString);
        }
        this.f17172j = 0;
        this.f17119c[this.f17117a - 1] = str;
        return str;
    }

    public String toString() {
        return "JsonReader(" + this.f17170h + ")";
    }

    public String x() throws IOException {
        String str;
        ByteString byteString;
        int i10 = this.f17172j;
        if (i10 == 0) {
            i10 = N();
        }
        if (i10 == 10) {
            str = d0();
        } else {
            if (i10 == 9) {
                byteString = f17159p;
            } else if (i10 == 8) {
                byteString = f17158o;
            } else if (i10 == 11) {
                str = this.f17175m;
                this.f17175m = null;
            } else if (i10 == 16) {
                str = Long.toString(this.f17173k);
            } else if (i10 == 17) {
                str = this.f17171i.T1((long) this.f17174l);
            } else {
                throw new JsonDataException("Expected a string but was " + z() + " at path " + getPath());
            }
            str = b0(byteString);
        }
        this.f17172j = 0;
        int[] iArr = this.f17120d;
        int i11 = this.f17117a - 1;
        iArr[i11] = iArr[i11] + 1;
        return str;
    }

    public JsonReader.Token z() throws IOException {
        int i10 = this.f17172j;
        if (i10 == 0) {
            i10 = N();
        }
        switch (i10) {
            case 1:
                return JsonReader.Token.BEGIN_OBJECT;
            case 2:
                return JsonReader.Token.END_OBJECT;
            case 3:
                return JsonReader.Token.BEGIN_ARRAY;
            case 4:
                return JsonReader.Token.END_ARRAY;
            case 5:
            case 6:
                return JsonReader.Token.BOOLEAN;
            case 7:
                return JsonReader.Token.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return JsonReader.Token.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
                return JsonReader.Token.NAME;
            case 16:
            case 17:
                return JsonReader.Token.NUMBER;
            case 18:
                return JsonReader.Token.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }
}
