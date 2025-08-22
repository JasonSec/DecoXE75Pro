package com.google.gson.stream;

import com.google.gson.internal.e;
import io.netty.util.internal.StringUtil;
import java.io.Closeable;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;

public class a implements Closeable {
    private static final int A = 9;
    private static final int B = 10;
    private static final int C = 11;
    private static final int D = 12;
    private static final int E = 13;
    private static final int F = 14;
    private static final int G = 15;
    private static final int H = 16;
    private static final int I = 17;
    private static final int J = 0;
    private static final int K = 1;
    private static final int L = 2;
    private static final int M = 3;
    private static final int P = 4;
    private static final int Q = 5;
    private static final int S = 6;
    private static final int W = 7;

    /* renamed from: p  reason: collision with root package name */
    private static final char[] f26255p = ")]}'\n".toCharArray();

    /* renamed from: q  reason: collision with root package name */
    private static final long f26256q = -922337203685477580L;

    /* renamed from: r  reason: collision with root package name */
    private static final int f26257r = 0;

    /* renamed from: s  reason: collision with root package name */
    private static final int f26258s = 1;

    /* renamed from: t  reason: collision with root package name */
    private static final int f26259t = 2;

    /* renamed from: u  reason: collision with root package name */
    private static final int f26260u = 3;

    /* renamed from: v  reason: collision with root package name */
    private static final int f26261v = 4;

    /* renamed from: w  reason: collision with root package name */
    private static final int f26262w = 5;

    /* renamed from: x  reason: collision with root package name */
    private static final int f26263x = 6;

    /* renamed from: y  reason: collision with root package name */
    private static final int f26264y = 7;

    /* renamed from: z  reason: collision with root package name */
    private static final int f26265z = 8;

    /* renamed from: a  reason: collision with root package name */
    private final Reader f26266a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f26267b = false;

    /* renamed from: c  reason: collision with root package name */
    private final char[] f26268c = new char[1024];

    /* renamed from: d  reason: collision with root package name */
    private int f26269d = 0;

    /* renamed from: e  reason: collision with root package name */
    private int f26270e = 0;

    /* renamed from: f  reason: collision with root package name */
    private int f26271f = 0;

    /* renamed from: g  reason: collision with root package name */
    private int f26272g = 0;

    /* renamed from: h  reason: collision with root package name */
    int f26273h = 0;

    /* renamed from: i  reason: collision with root package name */
    private long f26274i;

    /* renamed from: j  reason: collision with root package name */
    private int f26275j;

    /* renamed from: k  reason: collision with root package name */
    private String f26276k;

    /* renamed from: l  reason: collision with root package name */
    private int[] f26277l;

    /* renamed from: m  reason: collision with root package name */
    private int f26278m;

    /* renamed from: n  reason: collision with root package name */
    private String[] f26279n;

    /* renamed from: o  reason: collision with root package name */
    private int[] f26280o;

    /* renamed from: com.google.gson.stream.a$a  reason: collision with other inner class name */
    class C0274a extends e {
        C0274a() {
        }

        public void a(a aVar) throws IOException {
            int i10;
            if (aVar instanceof com.google.gson.internal.bind.a) {
                ((com.google.gson.internal.bind.a) aVar).H1();
                return;
            }
            int i11 = aVar.f26273h;
            if (i11 == 0) {
                i11 = aVar.h();
            }
            if (i11 == 13) {
                i10 = 9;
            } else if (i11 == 12) {
                i10 = 8;
            } else if (i11 == 14) {
                i10 = 10;
            } else {
                throw new IllegalStateException("Expected a name but was " + aVar.P() + aVar.y());
            }
            aVar.f26273h = i10;
        }
    }

    static {
        e.f26237a = new C0274a();
    }

    public a(Reader reader) {
        int[] iArr = new int[32];
        this.f26277l = iArr;
        this.f26278m = 0 + 1;
        iArr[0] = 6;
        this.f26279n = new String[32];
        this.f26280o = new int[32];
        if (reader != null) {
            this.f26266a = reader;
            return;
        }
        throw new NullPointerException("in == null");
    }

    private boolean D0(String str) throws IOException {
        int length = str.length();
        while (true) {
            int i10 = 0;
            if (this.f26269d + length > this.f26270e && !m(length)) {
                return false;
            }
            char[] cArr = this.f26268c;
            int i11 = this.f26269d;
            if (cArr[i11] == 10) {
                this.f26271f++;
                this.f26272g = i11 + 1;
            } else {
                while (i10 < length) {
                    if (this.f26268c[this.f26269d + i10] == str.charAt(i10)) {
                        i10++;
                    }
                }
                return true;
            }
            this.f26269d++;
        }
    }

    private void E0() throws IOException {
        char c10;
        do {
            if (this.f26269d < this.f26270e || m(1)) {
                char[] cArr = this.f26268c;
                int i10 = this.f26269d;
                int i11 = i10 + 1;
                this.f26269d = i11;
                c10 = cArr[i10];
                if (c10 == 10) {
                    this.f26271f++;
                    this.f26272g = i11;
                    return;
                }
            } else {
                return;
            }
        } while (c10 != 13);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0053, code lost:
        if (r1 != '/') goto L_0x0098;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0055, code lost:
        r7.f26269d = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0058, code lost:
        if (r4 != r2) goto L_0x006a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x005a, code lost:
        r7.f26269d = r4 - 1;
        r2 = m(2);
        r7.f26269d++;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0067, code lost:
        if (r2 != false) goto L_0x006a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0069, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x006a, code lost:
        e();
        r2 = r7.f26269d;
        r3 = r0[r2];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0073, code lost:
        if (r3 == '*') goto L_0x0080;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0075, code lost:
        if (r3 == '/') goto L_0x0078;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0077, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0078, code lost:
        r7.f26269d = r2 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0080, code lost:
        r7.f26269d = r2 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x008a, code lost:
        if (D0("*/") == false) goto L_0x0091;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0097, code lost:
        throw g1("Unterminated comment");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0098, code lost:
        r7.f26269d = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x009c, code lost:
        if (r1 != '#') goto L_0x00a2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x009e, code lost:
        e();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00a2, code lost:
        return r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int F(boolean r8) throws java.io.IOException {
        /*
            r7 = this;
            char[] r0 = r7.f26268c
        L_0x0002:
            int r1 = r7.f26269d
        L_0x0004:
            int r2 = r7.f26270e
        L_0x0006:
            r3 = 1
            if (r1 != r2) goto L_0x0034
            r7.f26269d = r1
            boolean r1 = r7.m(r3)
            if (r1 != 0) goto L_0x0030
            if (r8 != 0) goto L_0x0015
            r8 = -1
            return r8
        L_0x0015:
            java.io.EOFException r8 = new java.io.EOFException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "End of input"
            r0.append(r1)
            java.lang.String r1 = r7.y()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r8.<init>(r0)
            throw r8
        L_0x0030:
            int r1 = r7.f26269d
            int r2 = r7.f26270e
        L_0x0034:
            int r4 = r1 + 1
            char r1 = r0[r1]
            r5 = 10
            if (r1 != r5) goto L_0x0044
            int r1 = r7.f26271f
            int r1 = r1 + r3
            r7.f26271f = r1
            r7.f26272g = r4
            goto L_0x00a3
        L_0x0044:
            r5 = 32
            if (r1 == r5) goto L_0x00a3
            r5 = 13
            if (r1 == r5) goto L_0x00a3
            r5 = 9
            if (r1 != r5) goto L_0x0051
            goto L_0x00a3
        L_0x0051:
            r5 = 47
            if (r1 != r5) goto L_0x0098
            r7.f26269d = r4
            r6 = 2
            if (r4 != r2) goto L_0x006a
            int r4 = r4 + -1
            r7.f26269d = r4
            boolean r2 = r7.m(r6)
            int r4 = r7.f26269d
            int r4 = r4 + r3
            r7.f26269d = r4
            if (r2 != 0) goto L_0x006a
            return r1
        L_0x006a:
            r7.e()
            int r2 = r7.f26269d
            char r3 = r0[r2]
            r4 = 42
            if (r3 == r4) goto L_0x0080
            if (r3 == r5) goto L_0x0078
            return r1
        L_0x0078:
            int r2 = r2 + 1
            r7.f26269d = r2
        L_0x007c:
            r7.E0()
            goto L_0x0002
        L_0x0080:
            int r2 = r2 + 1
            r7.f26269d = r2
            java.lang.String r1 = "*/"
            boolean r1 = r7.D0(r1)
            if (r1 == 0) goto L_0x0091
            int r1 = r7.f26269d
            int r1 = r1 + r6
            goto L_0x0004
        L_0x0091:
            java.lang.String r8 = "Unterminated comment"
            java.io.IOException r8 = r7.g1(r8)
            throw r8
        L_0x0098:
            r2 = 35
            r7.f26269d = r4
            if (r1 != r2) goto L_0x00a2
            r7.e()
            goto L_0x007c
        L_0x00a2:
            return r1
        L_0x00a3:
            r1 = r4
            goto L_0x0006
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.stream.a.F(boolean):int");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0048, code lost:
        e();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void L0() throws java.io.IOException {
        /*
            r4 = this;
        L_0x0000:
            r0 = 0
        L_0x0001:
            int r1 = r4.f26269d
            int r2 = r1 + r0
            int r3 = r4.f26270e
            if (r2 >= r3) goto L_0x0051
            char[] r2 = r4.f26268c
            int r1 = r1 + r0
            char r1 = r2[r1]
            r2 = 9
            if (r1 == r2) goto L_0x004b
            r2 = 10
            if (r1 == r2) goto L_0x004b
            r2 = 12
            if (r1 == r2) goto L_0x004b
            r2 = 13
            if (r1 == r2) goto L_0x004b
            r2 = 32
            if (r1 == r2) goto L_0x004b
            r2 = 35
            if (r1 == r2) goto L_0x0048
            r2 = 44
            if (r1 == r2) goto L_0x004b
            r2 = 47
            if (r1 == r2) goto L_0x0048
            r2 = 61
            if (r1 == r2) goto L_0x0048
            r2 = 123(0x7b, float:1.72E-43)
            if (r1 == r2) goto L_0x004b
            r2 = 125(0x7d, float:1.75E-43)
            if (r1 == r2) goto L_0x004b
            r2 = 58
            if (r1 == r2) goto L_0x004b
            r2 = 59
            if (r1 == r2) goto L_0x0048
            switch(r1) {
                case 91: goto L_0x004b;
                case 92: goto L_0x0048;
                case 93: goto L_0x004b;
                default: goto L_0x0045;
            }
        L_0x0045:
            int r0 = r0 + 1
            goto L_0x0001
        L_0x0048:
            r4.e()
        L_0x004b:
            int r1 = r4.f26269d
            int r1 = r1 + r0
            r4.f26269d = r1
            return
        L_0x0051:
            int r1 = r1 + r0
            r4.f26269d = r1
            r0 = 1
            boolean r0 = r4.m(r0)
            if (r0 != 0) goto L_0x0000
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.stream.a.L0():void");
    }

    private String M(char c10) throws IOException {
        char[] cArr = this.f26268c;
        StringBuilder sb2 = null;
        while (true) {
            int i10 = this.f26269d;
            int i11 = this.f26270e;
            int i12 = i10;
            while (true) {
                if (i10 < i11) {
                    int i13 = i10 + 1;
                    char c11 = cArr[i10];
                    if (c11 == c10) {
                        this.f26269d = i13;
                        int i14 = (i13 - i12) - 1;
                        if (sb2 == null) {
                            return new String(cArr, i12, i14);
                        }
                        sb2.append(cArr, i12, i14);
                        return sb2.toString();
                    } else if (c11 == '\\') {
                        this.f26269d = i13;
                        int i15 = (i13 - i12) - 1;
                        if (sb2 == null) {
                            sb2 = new StringBuilder(Math.max((i15 + 1) * 2, 16));
                        }
                        sb2.append(cArr, i12, i15);
                        sb2.append(d0());
                    } else {
                        if (c11 == 10) {
                            this.f26271f++;
                            this.f26272g = i13;
                        }
                        i10 = i13;
                    }
                } else {
                    if (sb2 == null) {
                        sb2 = new StringBuilder(Math.max((i10 - i12) * 2, 16));
                    }
                    sb2.append(cArr, i12, i10 - i12);
                    this.f26269d = i10;
                    if (!m(1)) {
                        throw g1("Unterminated string");
                    }
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:32:0x004a, code lost:
        e();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.String O() throws java.io.IOException {
        /*
            r6 = this;
            r0 = 0
            r1 = 0
        L_0x0002:
            r2 = r1
        L_0x0003:
            int r3 = r6.f26269d
            int r4 = r3 + r2
            int r5 = r6.f26270e
            if (r4 >= r5) goto L_0x004e
            char[] r4 = r6.f26268c
            int r3 = r3 + r2
            char r3 = r4[r3]
            r4 = 9
            if (r3 == r4) goto L_0x005c
            r4 = 10
            if (r3 == r4) goto L_0x005c
            r4 = 12
            if (r3 == r4) goto L_0x005c
            r4 = 13
            if (r3 == r4) goto L_0x005c
            r4 = 32
            if (r3 == r4) goto L_0x005c
            r4 = 35
            if (r3 == r4) goto L_0x004a
            r4 = 44
            if (r3 == r4) goto L_0x005c
            r4 = 47
            if (r3 == r4) goto L_0x004a
            r4 = 61
            if (r3 == r4) goto L_0x004a
            r4 = 123(0x7b, float:1.72E-43)
            if (r3 == r4) goto L_0x005c
            r4 = 125(0x7d, float:1.75E-43)
            if (r3 == r4) goto L_0x005c
            r4 = 58
            if (r3 == r4) goto L_0x005c
            r4 = 59
            if (r3 == r4) goto L_0x004a
            switch(r3) {
                case 91: goto L_0x005c;
                case 92: goto L_0x004a;
                case 93: goto L_0x005c;
                default: goto L_0x0047;
            }
        L_0x0047:
            int r2 = r2 + 1
            goto L_0x0003
        L_0x004a:
            r6.e()
            goto L_0x005c
        L_0x004e:
            char[] r3 = r6.f26268c
            int r3 = r3.length
            if (r2 >= r3) goto L_0x005e
            int r3 = r2 + 1
            boolean r3 = r6.m(r3)
            if (r3 == 0) goto L_0x005c
            goto L_0x0003
        L_0x005c:
            r1 = r2
            goto L_0x007e
        L_0x005e:
            if (r0 != 0) goto L_0x006b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r3 = 16
            int r3 = java.lang.Math.max(r2, r3)
            r0.<init>(r3)
        L_0x006b:
            char[] r3 = r6.f26268c
            int r4 = r6.f26269d
            r0.append(r3, r4, r2)
            int r3 = r6.f26269d
            int r3 = r3 + r2
            r6.f26269d = r3
            r2 = 1
            boolean r2 = r6.m(r2)
            if (r2 != 0) goto L_0x0002
        L_0x007e:
            if (r0 != 0) goto L_0x008a
            java.lang.String r0 = new java.lang.String
            char[] r2 = r6.f26268c
            int r3 = r6.f26269d
            r0.<init>(r2, r3, r1)
            goto L_0x0095
        L_0x008a:
            char[] r2 = r6.f26268c
            int r3 = r6.f26269d
            r0.append(r2, r3, r1)
            java.lang.String r0 = r0.toString()
        L_0x0095:
            int r2 = r6.f26269d
            int r2 = r2 + r1
            r6.f26269d = r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.stream.a.O():java.lang.String");
    }

    private int R() throws IOException {
        int i10;
        String str;
        String str2;
        char c10 = this.f26268c[this.f26269d];
        if (c10 == 't' || c10 == 'T') {
            str2 = ok.a.f87262g;
            str = "TRUE";
            i10 = 5;
        } else if (c10 == 'f' || c10 == 'F') {
            str2 = ok.a.f87261f;
            str = "FALSE";
            i10 = 6;
        } else if (c10 != 'n' && c10 != 'N') {
            return 0;
        } else {
            str2 = "null";
            str = "NULL";
            i10 = 7;
        }
        int length = str2.length();
        for (int i11 = 1; i11 < length; i11++) {
            if (this.f26269d + i11 >= this.f26270e && !m(i11 + 1)) {
                return 0;
            }
            char c11 = this.f26268c[this.f26269d + i11];
            if (c11 != str2.charAt(i11) && c11 != str.charAt(i11)) {
                return 0;
            }
        }
        if ((this.f26269d + length < this.f26270e || m(length + 1)) && x(this.f26268c[this.f26269d + length])) {
            return 0;
        }
        this.f26269d += length;
        this.f26273h = i10;
        return i10;
    }

    private int U() throws IOException {
        int i10;
        char c10;
        char c11;
        char[] cArr = this.f26268c;
        int i11 = this.f26269d;
        int i12 = this.f26270e;
        int i13 = 0;
        int i14 = 0;
        char c12 = 0;
        boolean z10 = false;
        boolean z11 = true;
        long j10 = 0;
        while (true) {
            if (i11 + i14 == i12) {
                if (i14 == cArr.length) {
                    return i13;
                }
                if (!m(i14 + 1)) {
                    break;
                }
                i11 = this.f26269d;
                i12 = this.f26270e;
            }
            c10 = cArr[i11 + i14];
            if (c10 == '+') {
                c11 = 6;
                i13 = 0;
                if (c12 != 5) {
                    return 0;
                }
            } else if (c10 == 'E' || c10 == 'e') {
                i13 = 0;
                if (c12 != 2 && c12 != 4) {
                    return 0;
                }
                c12 = 5;
                i14++;
            } else if (c10 != '-') {
                c11 = 3;
                if (c10 == '.') {
                    i13 = 0;
                    if (c12 != 2) {
                        return 0;
                    }
                } else if (c10 >= '0' && c10 <= '9') {
                    if (c12 == 1 || c12 == 0) {
                        j10 = (long) (-(c10 - '0'));
                        c12 = 2;
                    } else if (c12 != 2) {
                        if (c12 == 3) {
                            i13 = 0;
                            c12 = 4;
                        } else if (c12 == 5 || c12 == 6) {
                            i13 = 0;
                            c12 = 7;
                        }
                        i14++;
                    } else if (j10 == 0) {
                        return 0;
                    } else {
                        long j11 = (10 * j10) - ((long) (c10 - '0'));
                        int i15 = (j10 > f26256q ? 1 : (j10 == f26256q ? 0 : -1));
                        z11 &= i15 > 0 || (i15 == 0 && j11 < j10);
                        j10 = j11;
                    }
                    i13 = 0;
                    i14++;
                }
            } else {
                c11 = 6;
                i13 = 0;
                if (c12 == 0) {
                    c12 = 1;
                    z10 = true;
                    i14++;
                } else if (c12 != 5) {
                    return 0;
                }
            }
            c12 = c11;
            i14++;
        }
        if (x(c10)) {
            return 0;
        }
        if (c12 == 2 && z11 && ((j10 != Long.MIN_VALUE || z10) && (j10 != 0 || !z10))) {
            if (!z10) {
                j10 = -j10;
            }
            this.f26274i = j10;
            this.f26269d += i14;
            i10 = 15;
        } else if (c12 != 2 && c12 != 4 && c12 != 7) {
            return 0;
        } else {
            this.f26275j = i14;
            i10 = 16;
        }
        this.f26273h = i10;
        return i10;
    }

    private void b0(int i10) {
        int i11 = this.f26278m;
        int[] iArr = this.f26277l;
        if (i11 == iArr.length) {
            int i12 = i11 * 2;
            this.f26277l = Arrays.copyOf(iArr, i12);
            this.f26280o = Arrays.copyOf(this.f26280o, i12);
            this.f26279n = (String[]) Arrays.copyOf(this.f26279n, i12);
        }
        int[] iArr2 = this.f26277l;
        int i13 = this.f26278m;
        this.f26278m = i13 + 1;
        iArr2[i13] = i10;
    }

    private char d0() throws IOException {
        int i10;
        int i11;
        if (this.f26269d != this.f26270e || m(1)) {
            char[] cArr = this.f26268c;
            int i12 = this.f26269d;
            int i13 = i12 + 1;
            this.f26269d = i13;
            char c10 = cArr[i12];
            if (c10 == 10) {
                this.f26271f++;
                this.f26272g = i13;
            } else if (!(c10 == '\"' || c10 == '\'' || c10 == '/' || c10 == '\\')) {
                if (c10 == 'b') {
                    return 8;
                }
                if (c10 == 'f') {
                    return 12;
                }
                if (c10 == 'n') {
                    return 10;
                }
                if (c10 == 'r') {
                    return StringUtil.CARRIAGE_RETURN;
                }
                if (c10 == 't') {
                    return 9;
                }
                if (c10 != 'u') {
                    throw g1("Invalid escape sequence");
                } else if (i13 + 4 <= this.f26270e || m(4)) {
                    int i14 = this.f26269d;
                    int i15 = i14 + 4;
                    char c11 = 0;
                    while (i14 < i15) {
                        char c12 = this.f26268c[i14];
                        char c13 = (char) (c11 << 4);
                        if (c12 < '0' || c12 > '9') {
                            if (c12 >= 'a' && c12 <= 'f') {
                                i10 = c12 - 'a';
                            } else if (c12 < 'A' || c12 > 'F') {
                                throw new NumberFormatException("\\u" + new String(this.f26268c, this.f26269d, 4));
                            } else {
                                i10 = c12 - 'A';
                            }
                            i11 = i10 + 10;
                        } else {
                            i11 = c12 - '0';
                        }
                        c11 = (char) (c13 + i11);
                        i14++;
                    }
                    this.f26269d += 4;
                    return c11;
                } else {
                    throw g1("Unterminated escape sequence");
                }
            }
            return c10;
        }
        throw g1("Unterminated escape sequence");
    }

    private void e() throws IOException {
        if (!this.f26267b) {
            throw g1("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    private void g() throws IOException {
        F(true);
        int i10 = this.f26269d - 1;
        this.f26269d = i10;
        char[] cArr = f26255p;
        if (i10 + cArr.length <= this.f26270e || m(cArr.length)) {
            int i11 = 0;
            while (true) {
                char[] cArr2 = f26255p;
                if (i11 >= cArr2.length) {
                    this.f26269d += cArr2.length;
                    return;
                } else if (this.f26268c[this.f26269d + i11] == cArr2[i11]) {
                    i11++;
                } else {
                    return;
                }
            }
        }
    }

    private IOException g1(String str) throws IOException {
        throw new MalformedJsonException(str + y());
    }

    private boolean m(int i10) throws IOException {
        int i11;
        int i12;
        char[] cArr = this.f26268c;
        int i13 = this.f26272g;
        int i14 = this.f26269d;
        this.f26272g = i13 - i14;
        int i15 = this.f26270e;
        if (i15 != i14) {
            int i16 = i15 - i14;
            this.f26270e = i16;
            System.arraycopy(cArr, i14, cArr, 0, i16);
        } else {
            this.f26270e = 0;
        }
        this.f26269d = 0;
        do {
            Reader reader = this.f26266a;
            int i17 = this.f26270e;
            int read = reader.read(cArr, i17, cArr.length - i17);
            if (read == -1) {
                return false;
            }
            i11 = this.f26270e + read;
            this.f26270e = i11;
            if (this.f26271f == 0 && (i12 = this.f26272g) == 0 && i11 > 0 && cArr[0] == 65279) {
                this.f26269d++;
                this.f26272g = i12 + 1;
                i10++;
                continue;
            }
        } while (i11 < i10);
        return true;
    }

    private boolean x(char c10) throws IOException {
        if (c10 == 9 || c10 == 10 || c10 == 12 || c10 == 13 || c10 == ' ') {
            return false;
        }
        if (c10 != '#') {
            if (c10 == ',') {
                return false;
            }
            if (!(c10 == '/' || c10 == '=')) {
                if (c10 == '{' || c10 == '}' || c10 == ':') {
                    return false;
                }
                if (c10 != ';') {
                    switch (c10) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        e();
        return false;
    }

    private void x0(char c10) throws IOException {
        char[] cArr = this.f26268c;
        while (true) {
            int i10 = this.f26269d;
            int i11 = this.f26270e;
            while (true) {
                if (i10 < i11) {
                    int i12 = i10 + 1;
                    char c11 = cArr[i10];
                    if (c11 == c10) {
                        this.f26269d = i12;
                        return;
                    } else if (c11 == '\\') {
                        this.f26269d = i12;
                        d0();
                        break;
                    } else {
                        if (c11 == 10) {
                            this.f26271f++;
                            this.f26272g = i12;
                        }
                        i10 = i12;
                    }
                } else {
                    this.f26269d = i10;
                    if (!m(1)) {
                        throw g1("Unterminated string");
                    }
                }
            }
        }
    }

    public double A() throws IOException {
        String str;
        int i10 = this.f26273h;
        if (i10 == 0) {
            i10 = h();
        }
        if (i10 == 15) {
            this.f26273h = 0;
            int[] iArr = this.f26280o;
            int i11 = this.f26278m - 1;
            iArr[i11] = iArr[i11] + 1;
            return (double) this.f26274i;
        }
        if (i10 == 16) {
            this.f26276k = new String(this.f26268c, this.f26269d, this.f26275j);
            this.f26269d += this.f26275j;
        } else {
            if (i10 == 8 || i10 == 9) {
                str = M(i10 == 8 ? '\'' : '\"');
            } else if (i10 == 10) {
                str = O();
            } else if (i10 != 11) {
                throw new IllegalStateException("Expected a double but was " + P() + y());
            }
            this.f26276k = str;
        }
        this.f26273h = 11;
        double parseDouble = Double.parseDouble(this.f26276k);
        if (this.f26267b || (!Double.isNaN(parseDouble) && !Double.isInfinite(parseDouble))) {
            this.f26276k = null;
            this.f26273h = 0;
            int[] iArr2 = this.f26280o;
            int i12 = this.f26278m - 1;
            iArr2[i12] = iArr2[i12] + 1;
            return parseDouble;
        }
        throw new MalformedJsonException("JSON forbids NaN and infinities: " + parseDouble + y());
    }

    public int B() throws IOException {
        String M2;
        int i10 = this.f26273h;
        if (i10 == 0) {
            i10 = h();
        }
        if (i10 == 15) {
            long j10 = this.f26274i;
            int i11 = (int) j10;
            if (j10 == ((long) i11)) {
                this.f26273h = 0;
                int[] iArr = this.f26280o;
                int i12 = this.f26278m - 1;
                iArr[i12] = iArr[i12] + 1;
                return i11;
            }
            throw new NumberFormatException("Expected an int but was " + this.f26274i + y());
        }
        if (i10 == 16) {
            this.f26276k = new String(this.f26268c, this.f26269d, this.f26275j);
            this.f26269d += this.f26275j;
        } else if (i10 == 8 || i10 == 9 || i10 == 10) {
            if (i10 == 10) {
                M2 = O();
            } else {
                M2 = M(i10 == 8 ? '\'' : '\"');
            }
            this.f26276k = M2;
            try {
                int parseInt = Integer.parseInt(this.f26276k);
                this.f26273h = 0;
                int[] iArr2 = this.f26280o;
                int i13 = this.f26278m - 1;
                iArr2[i13] = iArr2[i13] + 1;
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        } else {
            throw new IllegalStateException("Expected an int but was " + P() + y());
        }
        this.f26273h = 11;
        double parseDouble = Double.parseDouble(this.f26276k);
        int i14 = (int) parseDouble;
        if (((double) i14) == parseDouble) {
            this.f26276k = null;
            this.f26273h = 0;
            int[] iArr3 = this.f26280o;
            int i15 = this.f26278m - 1;
            iArr3[i15] = iArr3[i15] + 1;
            return i14;
        }
        throw new NumberFormatException("Expected an int but was " + this.f26276k + y());
    }

    public long C() throws IOException {
        String M2;
        int i10 = this.f26273h;
        if (i10 == 0) {
            i10 = h();
        }
        if (i10 == 15) {
            this.f26273h = 0;
            int[] iArr = this.f26280o;
            int i11 = this.f26278m - 1;
            iArr[i11] = iArr[i11] + 1;
            return this.f26274i;
        }
        if (i10 == 16) {
            this.f26276k = new String(this.f26268c, this.f26269d, this.f26275j);
            this.f26269d += this.f26275j;
        } else if (i10 == 8 || i10 == 9 || i10 == 10) {
            if (i10 == 10) {
                M2 = O();
            } else {
                M2 = M(i10 == 8 ? '\'' : '\"');
            }
            this.f26276k = M2;
            try {
                long parseLong = Long.parseLong(this.f26276k);
                this.f26273h = 0;
                int[] iArr2 = this.f26280o;
                int i12 = this.f26278m - 1;
                iArr2[i12] = iArr2[i12] + 1;
                return parseLong;
            } catch (NumberFormatException unused) {
            }
        } else {
            throw new IllegalStateException("Expected a long but was " + P() + y());
        }
        this.f26273h = 11;
        double parseDouble = Double.parseDouble(this.f26276k);
        long j10 = (long) parseDouble;
        if (((double) j10) == parseDouble) {
            this.f26276k = null;
            this.f26273h = 0;
            int[] iArr3 = this.f26280o;
            int i13 = this.f26278m - 1;
            iArr3[i13] = iArr3[i13] + 1;
            return j10;
        }
        throw new NumberFormatException("Expected a long but was " + this.f26276k + y());
    }

    public String D() throws IOException {
        String str;
        char c10;
        int i10 = this.f26273h;
        if (i10 == 0) {
            i10 = h();
        }
        if (i10 == 14) {
            str = O();
        } else {
            if (i10 == 12) {
                c10 = '\'';
            } else if (i10 == 13) {
                c10 = '\"';
            } else {
                throw new IllegalStateException("Expected a name but was " + P() + y());
            }
            str = M(c10);
        }
        this.f26273h = 0;
        this.f26279n[this.f26278m - 1] = str;
        return str;
    }

    public void I() throws IOException {
        int i10 = this.f26273h;
        if (i10 == 0) {
            i10 = h();
        }
        if (i10 == 7) {
            this.f26273h = 0;
            int[] iArr = this.f26280o;
            int i11 = this.f26278m - 1;
            iArr[i11] = iArr[i11] + 1;
            return;
        }
        throw new IllegalStateException("Expected null but was " + P() + y());
    }

    public String N() throws IOException {
        String str;
        char c10;
        int i10 = this.f26273h;
        if (i10 == 0) {
            i10 = h();
        }
        if (i10 == 10) {
            str = O();
        } else {
            if (i10 == 8) {
                c10 = '\'';
            } else if (i10 == 9) {
                c10 = '\"';
            } else if (i10 == 11) {
                str = this.f26276k;
                this.f26276k = null;
            } else if (i10 == 15) {
                str = Long.toString(this.f26274i);
            } else if (i10 == 16) {
                str = new String(this.f26268c, this.f26269d, this.f26275j);
                this.f26269d += this.f26275j;
            } else {
                throw new IllegalStateException("Expected a string but was " + P() + y());
            }
            str = M(c10);
        }
        this.f26273h = 0;
        int[] iArr = this.f26280o;
        int i11 = this.f26278m - 1;
        iArr[i11] = iArr[i11] + 1;
        return str;
    }

    public JsonToken P() throws IOException {
        int i10 = this.f26273h;
        if (i10 == 0) {
            i10 = h();
        }
        switch (i10) {
            case 1:
                return JsonToken.BEGIN_OBJECT;
            case 2:
                return JsonToken.END_OBJECT;
            case 3:
                return JsonToken.BEGIN_ARRAY;
            case 4:
                return JsonToken.END_ARRAY;
            case 5:
            case 6:
                return JsonToken.BOOLEAN;
            case 7:
                return JsonToken.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return JsonToken.STRING;
            case 12:
            case 13:
            case 14:
                return JsonToken.NAME;
            case 15:
            case 16:
                return JsonToken.NUMBER;
            case 17:
                return JsonToken.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    public void a() throws IOException {
        int i10 = this.f26273h;
        if (i10 == 0) {
            i10 = h();
        }
        if (i10 == 3) {
            b0(1);
            this.f26280o[this.f26278m - 1] = 0;
            this.f26273h = 0;
            return;
        }
        throw new IllegalStateException("Expected BEGIN_ARRAY but was " + P() + y());
    }

    public void a1() throws IOException {
        char c10;
        int i10 = 0;
        do {
            int i11 = this.f26273h;
            if (i11 == 0) {
                i11 = h();
            }
            if (i11 == 3) {
                b0(1);
            } else if (i11 == 1) {
                b0(3);
            } else if (i11 == 4 || i11 == 2) {
                this.f26278m--;
                i10--;
                this.f26273h = 0;
            } else if (i11 == 14 || i11 == 10) {
                L0();
                this.f26273h = 0;
            } else {
                if (i11 == 8 || i11 == 12) {
                    c10 = '\'';
                } else if (i11 == 9 || i11 == 13) {
                    c10 = '\"';
                } else {
                    if (i11 == 16) {
                        this.f26269d += this.f26275j;
                    }
                    this.f26273h = 0;
                }
                x0(c10);
                this.f26273h = 0;
            }
            i10++;
            this.f26273h = 0;
        } while (i10 != 0);
        int[] iArr = this.f26280o;
        int i12 = this.f26278m;
        int i13 = i12 - 1;
        iArr[i13] = iArr[i13] + 1;
        this.f26279n[i12 - 1] = "null";
    }

    public void c() throws IOException {
        int i10 = this.f26273h;
        if (i10 == 0) {
            i10 = h();
        }
        if (i10 == 1) {
            b0(3);
            this.f26273h = 0;
            return;
        }
        throw new IllegalStateException("Expected BEGIN_OBJECT but was " + P() + y());
    }

    public void close() throws IOException {
        this.f26273h = 0;
        this.f26277l[0] = 8;
        this.f26278m = 1;
        this.f26266a.close();
    }

    public String getPath() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('$');
        int i10 = this.f26278m;
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = this.f26277l[i11];
            if (i12 == 1 || i12 == 2) {
                sb2.append('[');
                sb2.append(this.f26280o[i11]);
                sb2.append(']');
            } else if (i12 == 3 || i12 == 4 || i12 == 5) {
                sb2.append('.');
                String str = this.f26279n[i11];
                if (str != null) {
                    sb2.append(str);
                }
            }
        }
        return sb2.toString();
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00a8  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x010c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int h() throws java.io.IOException {
        /*
            r15 = this;
            int[] r0 = r15.f26277l
            int r1 = r15.f26278m
            int r2 = r1 + -1
            r2 = r0[r2]
            r3 = 8
            r4 = 39
            r5 = 34
            r6 = 93
            r7 = 3
            r8 = 7
            r9 = 59
            r10 = 44
            r11 = 4
            r12 = 2
            r13 = 1
            if (r2 != r13) goto L_0x0020
            int r1 = r1 - r13
            r0[r1] = r12
            goto L_0x00a2
        L_0x0020:
            if (r2 != r12) goto L_0x003a
            int r0 = r15.F(r13)
            if (r0 == r10) goto L_0x00a2
            if (r0 == r9) goto L_0x0036
            if (r0 != r6) goto L_0x002f
            r15.f26273h = r11
            return r11
        L_0x002f:
            java.lang.String r0 = "Unterminated array"
            java.io.IOException r0 = r15.g1(r0)
            throw r0
        L_0x0036:
            r15.e()
            goto L_0x00a2
        L_0x003a:
            r14 = 5
            if (r2 == r7) goto L_0x0117
            if (r2 != r14) goto L_0x0041
            goto L_0x0117
        L_0x0041:
            if (r2 != r11) goto L_0x0076
            int r1 = r1 - r13
            r0[r1] = r14
            int r0 = r15.F(r13)
            r1 = 58
            if (r0 == r1) goto L_0x00a2
            r1 = 61
            if (r0 != r1) goto L_0x006f
            r15.e()
            int r0 = r15.f26269d
            int r1 = r15.f26270e
            if (r0 < r1) goto L_0x0061
            boolean r0 = r15.m(r13)
            if (r0 == 0) goto L_0x00a2
        L_0x0061:
            char[] r0 = r15.f26268c
            int r1 = r15.f26269d
            char r0 = r0[r1]
            r14 = 62
            if (r0 != r14) goto L_0x00a2
            int r1 = r1 + r13
            r15.f26269d = r1
            goto L_0x00a2
        L_0x006f:
            java.lang.String r0 = "Expected ':'"
            java.io.IOException r0 = r15.g1(r0)
            throw r0
        L_0x0076:
            r0 = 6
            if (r2 != r0) goto L_0x0088
            boolean r0 = r15.f26267b
            if (r0 == 0) goto L_0x0080
            r15.g()
        L_0x0080:
            int[] r0 = r15.f26277l
            int r1 = r15.f26278m
            int r1 = r1 - r13
            r0[r1] = r8
            goto L_0x00a2
        L_0x0088:
            if (r2 != r8) goto L_0x00a0
            r0 = 0
            int r0 = r15.F(r0)
            r1 = -1
            if (r0 != r1) goto L_0x0097
            r0 = 17
        L_0x0094:
            r15.f26273h = r0
            return r0
        L_0x0097:
            r15.e()
            int r0 = r15.f26269d
            int r0 = r0 - r13
            r15.f26269d = r0
            goto L_0x00a2
        L_0x00a0:
            if (r2 == r3) goto L_0x010f
        L_0x00a2:
            int r0 = r15.F(r13)
            if (r0 == r5) goto L_0x010c
            if (r0 == r4) goto L_0x0106
            if (r0 == r10) goto L_0x00ef
            if (r0 == r9) goto L_0x00ef
            r1 = 91
            if (r0 == r1) goto L_0x00ec
            if (r0 == r6) goto L_0x00e7
            r1 = 123(0x7b, float:1.72E-43)
            if (r0 == r1) goto L_0x00e4
            int r0 = r15.f26269d
            int r0 = r0 - r13
            r15.f26269d = r0
            int r0 = r15.R()
            if (r0 == 0) goto L_0x00c4
            return r0
        L_0x00c4:
            int r0 = r15.U()
            if (r0 == 0) goto L_0x00cb
            return r0
        L_0x00cb:
            char[] r0 = r15.f26268c
            int r1 = r15.f26269d
            char r0 = r0[r1]
            boolean r0 = r15.x(r0)
            if (r0 == 0) goto L_0x00dd
            r15.e()
            r0 = 10
            goto L_0x0094
        L_0x00dd:
            java.lang.String r0 = "Expected value"
            java.io.IOException r0 = r15.g1(r0)
            throw r0
        L_0x00e4:
            r15.f26273h = r13
            return r13
        L_0x00e7:
            if (r2 != r13) goto L_0x00ef
            r15.f26273h = r11
            return r11
        L_0x00ec:
            r15.f26273h = r7
            return r7
        L_0x00ef:
            if (r2 == r13) goto L_0x00fb
            if (r2 != r12) goto L_0x00f4
            goto L_0x00fb
        L_0x00f4:
            java.lang.String r0 = "Unexpected value"
            java.io.IOException r0 = r15.g1(r0)
            throw r0
        L_0x00fb:
            r15.e()
            int r0 = r15.f26269d
            int r0 = r0 - r13
            r15.f26269d = r0
            r15.f26273h = r8
            return r8
        L_0x0106:
            r15.e()
            r15.f26273h = r3
            return r3
        L_0x010c:
            r0 = 9
            goto L_0x0094
        L_0x010f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "JsonReader is closed"
            r0.<init>(r1)
            throw r0
        L_0x0117:
            int r1 = r1 - r13
            r0[r1] = r11
            r0 = 125(0x7d, float:1.75E-43)
            if (r2 != r14) goto L_0x0135
            int r1 = r15.F(r13)
            if (r1 == r10) goto L_0x0135
            if (r1 == r9) goto L_0x0132
            if (r1 != r0) goto L_0x012b
            r15.f26273h = r12
            return r12
        L_0x012b:
            java.lang.String r0 = "Unterminated object"
            java.io.IOException r0 = r15.g1(r0)
            throw r0
        L_0x0132:
            r15.e()
        L_0x0135:
            int r1 = r15.F(r13)
            if (r1 == r5) goto L_0x016a
            if (r1 == r4) goto L_0x0163
            java.lang.String r3 = "Expected name"
            if (r1 == r0) goto L_0x0159
            r15.e()
            int r0 = r15.f26269d
            int r0 = r0 - r13
            r15.f26269d = r0
            char r0 = (char) r1
            boolean r0 = r15.x(r0)
            if (r0 == 0) goto L_0x0154
            r0 = 14
            goto L_0x0094
        L_0x0154:
            java.io.IOException r0 = r15.g1(r3)
            throw r0
        L_0x0159:
            if (r2 == r14) goto L_0x015e
            r15.f26273h = r12
            return r12
        L_0x015e:
            java.io.IOException r0 = r15.g1(r3)
            throw r0
        L_0x0163:
            r15.e()
            r0 = 12
            goto L_0x0094
        L_0x016a:
            r0 = 13
            goto L_0x0094
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.stream.a.h():int");
    }

    public void j() throws IOException {
        int i10 = this.f26273h;
        if (i10 == 0) {
            i10 = h();
        }
        if (i10 == 4) {
            int i11 = this.f26278m - 1;
            this.f26278m = i11;
            int[] iArr = this.f26280o;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
            this.f26273h = 0;
            return;
        }
        throw new IllegalStateException("Expected END_ARRAY but was " + P() + y());
    }

    public void l() throws IOException {
        int i10 = this.f26273h;
        if (i10 == 0) {
            i10 = h();
        }
        if (i10 == 2) {
            int i11 = this.f26278m - 1;
            this.f26278m = i11;
            this.f26279n[i11] = null;
            int[] iArr = this.f26280o;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
            this.f26273h = 0;
            return;
        }
        throw new IllegalStateException("Expected END_OBJECT but was " + P() + y());
    }

    public final void l0(boolean z10) {
        this.f26267b = z10;
    }

    public boolean q() throws IOException {
        int i10 = this.f26273h;
        if (i10 == 0) {
            i10 = h();
        }
        return (i10 == 2 || i10 == 4) ? false : true;
    }

    public final boolean r() {
        return this.f26267b;
    }

    public String toString() {
        return getClass().getSimpleName() + y();
    }

    /* access modifiers changed from: package-private */
    public String y() {
        return " at line " + (this.f26271f + 1) + " column " + ((this.f26269d - this.f26272g) + 1) + " path " + getPath();
    }

    public boolean z() throws IOException {
        int i10 = this.f26273h;
        if (i10 == 0) {
            i10 = h();
        }
        if (i10 == 5) {
            this.f26273h = 0;
            int[] iArr = this.f26280o;
            int i11 = this.f26278m - 1;
            iArr[i11] = iArr[i11] + 1;
            return true;
        } else if (i10 == 6) {
            this.f26273h = 0;
            int[] iArr2 = this.f26280o;
            int i12 = this.f26278m - 1;
            iArr2[i12] = iArr2[i12] + 1;
            return false;
        } else {
            throw new IllegalStateException("Expected a boolean but was " + P() + y());
        }
    }
}
