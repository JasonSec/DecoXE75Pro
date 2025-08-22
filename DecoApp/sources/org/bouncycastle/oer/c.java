package org.bouncycastle.oer;

import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.math.BigInteger;
import org.bouncycastle.asn1.h;
import org.bouncycastle.oer.OERDefinition;

public class c extends FilterInputStream {
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static final int[] f100537c = {1, 2, 4, 8, 16, 32, 64, 128};

    /* renamed from: a  reason: collision with root package name */
    private int f100538a;

    /* renamed from: b  reason: collision with root package name */
    protected PrintWriter f100539b;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f100540a;

        /* JADX WARNING: Can't wrap try/catch for region: R(20:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|(3:19|20|22)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(22:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|22) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x006c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                org.bouncycastle.oer.OERDefinition$BaseType[] r0 = org.bouncycastle.oer.OERDefinition.BaseType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f100540a = r0
                org.bouncycastle.oer.OERDefinition$BaseType r1 = org.bouncycastle.oer.OERDefinition.BaseType.SEQ_OF     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f100540a     // Catch:{ NoSuchFieldError -> 0x001d }
                org.bouncycastle.oer.OERDefinition$BaseType r1 = org.bouncycastle.oer.OERDefinition.BaseType.SEQ     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f100540a     // Catch:{ NoSuchFieldError -> 0x0028 }
                org.bouncycastle.oer.OERDefinition$BaseType r1 = org.bouncycastle.oer.OERDefinition.BaseType.CHOICE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f100540a     // Catch:{ NoSuchFieldError -> 0x0033 }
                org.bouncycastle.oer.OERDefinition$BaseType r1 = org.bouncycastle.oer.OERDefinition.BaseType.ENUM     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f100540a     // Catch:{ NoSuchFieldError -> 0x003e }
                org.bouncycastle.oer.OERDefinition$BaseType r1 = org.bouncycastle.oer.OERDefinition.BaseType.INT     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f100540a     // Catch:{ NoSuchFieldError -> 0x0049 }
                org.bouncycastle.oer.OERDefinition$BaseType r1 = org.bouncycastle.oer.OERDefinition.BaseType.OCTET_STRING     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f100540a     // Catch:{ NoSuchFieldError -> 0x0054 }
                org.bouncycastle.oer.OERDefinition$BaseType r1 = org.bouncycastle.oer.OERDefinition.BaseType.UTF8_STRING     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f100540a     // Catch:{ NoSuchFieldError -> 0x0060 }
                org.bouncycastle.oer.OERDefinition$BaseType r1 = org.bouncycastle.oer.OERDefinition.BaseType.BIT_STRING     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f100540a     // Catch:{ NoSuchFieldError -> 0x006c }
                org.bouncycastle.oer.OERDefinition$BaseType r1 = org.bouncycastle.oer.OERDefinition.BaseType.NULL     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f100540a     // Catch:{ NoSuchFieldError -> 0x0078 }
                org.bouncycastle.oer.OERDefinition$BaseType r1 = org.bouncycastle.oer.OERDefinition.BaseType.EXTENSION     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.oer.c.a.<clinit>():void");
        }
    }

    public static class b extends c {

        /* renamed from: d  reason: collision with root package name */
        final int f100541d;

        /* renamed from: e  reason: collision with root package name */
        final int f100542e;

        /* renamed from: f  reason: collision with root package name */
        final int f100543f;

        public b(InputStream inputStream) throws Exception {
            super(inputStream);
            int read;
            int read2 = read();
            this.f100541d = read2;
            if (read2 >= 0) {
                this.f100543f = read2 & 192;
                int i10 = read2 & 63;
                if (i10 >= 63) {
                    i10 = 0;
                    do {
                        read = inputStream.read();
                        if (read >= 0) {
                            i10 = (i10 << 7) | (read & 127);
                        } else {
                            throw new EOFException("expecting further tag bytes");
                        }
                    } while ((read & 128) != 0);
                }
                this.f100542e = i10;
                return;
            }
            throw new EOFException("expecting preamble byte of choice");
        }

        public int M() {
            return this.f100542e;
        }

        public int N() {
            return this.f100543f;
        }

        public boolean O() {
            return this.f100543f == 64;
        }

        public boolean P() {
            return this.f100543f == 128;
        }

        public boolean R() {
            return this.f100543f == 192;
        }

        public boolean U() {
            return this.f100543f == 0;
        }

        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("CHOICE(");
            int i10 = this.f100543f;
            if (i10 == 0) {
                str = "Universal ";
            } else if (i10 == 64) {
                str = "Application ";
            } else if (i10 != 128) {
                if (i10 == 192) {
                    str = "Private ";
                }
                sb2.append("Tag = " + this.f100542e);
                sb2.append(")");
                return sb2.toString();
            } else {
                str = "ContextSpecific ";
            }
            sb2.append(str);
            sb2.append("Tag = " + this.f100542e);
            sb2.append(")");
            return sb2.toString();
        }
    }

    /* renamed from: org.bouncycastle.oer.c$c  reason: collision with other inner class name */
    private final class C0673c {

        /* renamed from: a  reason: collision with root package name */
        private final BigInteger f100544a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f100545b;

        public C0673c(BigInteger bigInteger, boolean z10) {
            this.f100544a = bigInteger;
            this.f100545b = z10;
        }

        /* access modifiers changed from: private */
        public int b() {
            return this.f100544a.intValue();
        }
    }

    public static class d extends c {

        /* renamed from: d  reason: collision with root package name */
        final int f100547d;

        /* renamed from: e  reason: collision with root package name */
        private final boolean[] f100548e;

        /* renamed from: f  reason: collision with root package name */
        private final boolean f100549f;

        public d(InputStream inputStream, int i10, boolean z10, boolean z11) throws IOException {
            super(inputStream);
            if (i10 != 0 || z11 || z10) {
                int read = inputStream.read();
                this.f100547d = read;
                if (read >= 0) {
                    this.f100549f = z11 && (read & 128) == 128;
                    int i11 = z11 ? 6 : 7;
                    this.f100548e = new boolean[i10];
                    for (int i12 = 0; i12 < this.f100548e.length; i12++) {
                        if (i11 < 0) {
                            read = inputStream.read();
                            if (read >= 0) {
                                i11 = 7;
                            } else {
                                throw new EOFException("expecting mask byte sequence");
                            }
                        }
                        this.f100548e[i12] = (c.f100537c[i11] & read) > 0;
                        i11--;
                    }
                    return;
                }
                throw new EOFException("expecting preamble byte of sequence");
            }
            this.f100547d = 0;
            this.f100548e = new boolean[0];
            this.f100549f = false;
        }

        public boolean M() {
            return this.f100549f;
        }

        public boolean N(int i10) {
            return this.f100548e[i10];
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("SEQ(");
            sb2.append(M() ? "Ext " : "");
            int i10 = 0;
            while (true) {
                boolean[] zArr = this.f100548e;
                if (i10 < zArr.length) {
                    sb2.append(zArr[i10] ? TerminalMeta.ANDROID : "0");
                    i10++;
                } else {
                    sb2.append(")");
                    return sb2.toString();
                }
            }
        }
    }

    public c(InputStream inputStream) {
        super(inputStream);
        this.f100538a = 1048576;
        this.f100539b = null;
    }

    public c(InputStream inputStream, int i10) {
        super(inputStream);
        this.f100539b = null;
        this.f100538a = i10;
    }

    private h a(OERDefinition.b bVar) {
        j(bVar.a("Absent"));
        return d.f100550c;
    }

    private byte[] e(int i10) {
        if (i10 <= this.f100538a) {
            return new byte[i10];
        }
        throw new IllegalArgumentException("required byte array size " + i10 + " was greater than " + this.f100538a);
    }

    private int h(OERDefinition.b bVar) {
        int i10 = 0;
        for (OERDefinition.b bVar2 : bVar.f100524b) {
            i10 += bVar2.f100525c ^ true ? 1 : 0;
        }
        return i10;
    }

    public C0673c A() throws Exception {
        int read = read();
        if (read == -1) {
            throw new EOFException("expecting length");
        } else if ((read & 128) == 0) {
            return new C0673c(BigInteger.valueOf((long) (read & 127)), true);
        } else {
            int i10 = read & 127;
            byte[] bArr = new byte[i10];
            if (dp.c.g(this, bArr) == i10) {
                org.bouncycastle.util.encoders.h.j(bArr);
                return new C0673c(org.bouncycastle.util.b.i(bArr), false);
            }
            throw new EOFException("did not read all bytes of length definition");
        }
    }

    public d B(int i10, boolean z10, boolean z11) throws Exception {
        return new d(this, i10, z10, z11);
    }

    public BigInteger C() throws Exception {
        return z(true, 2);
    }

    public BigInteger D() throws Exception {
        return z(true, 4);
    }

    public BigInteger F() throws Exception {
        return z(false, 8);
    }

    public BigInteger I() throws Exception {
        return z(true, 1);
    }

    public b g() throws Exception {
        return new b(this);
    }

    /* access modifiers changed from: protected */
    public void j(String str) {
        if (this.f100539b != null) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            int i10 = -1;
            for (int i11 = 0; i11 != stackTrace.length; i11++) {
                StackTraceElement stackTraceElement = stackTrace[i11];
                if (stackTraceElement.getMethodName().equals("debugPrint")) {
                    i10 = 0;
                } else if (stackTraceElement.getClassName().contains("OERInput")) {
                    i10++;
                }
            }
            while (true) {
                PrintWriter printWriter = this.f100539b;
                if (i10 > 0) {
                    printWriter.append("    ");
                    i10--;
                } else {
                    printWriter.append(str).append("\n");
                    this.f100539b.flush();
                    return;
                }
            }
        }
    }

    public BigInteger l() throws Exception {
        int read = read();
        if (read == -1) {
            throw new EOFException("expecting prefix of enumeration");
        } else if ((read & 128) != 128) {
            return BigInteger.valueOf((long) read);
        } else {
            int i10 = read & 127;
            if (i10 == 0) {
                return BigInteger.ZERO;
            }
            byte[] bArr = new byte[i10];
            if (dp.c.g(this, bArr) == i10) {
                return new BigInteger(1, bArr);
            }
            throw new EOFException("unable to fully read integer component of enumeration");
        }
    }

    public BigInteger m() throws Exception {
        return z(false, 2);
    }

    public BigInteger q() throws Exception {
        return z(false, 4);
    }

    public BigInteger r() throws Exception {
        return z(false, 8);
    }

    public BigInteger x() throws Exception {
        return z(false, 1);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v22, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v25, resolved type: short} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v36, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v37, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v38, resolved type: byte} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public org.bouncycastle.asn1.w y(org.bouncycastle.oer.OERDefinition.b r9) throws java.lang.Exception {
        /*
            r8 = this;
            int[] r0 = org.bouncycastle.oer.c.a.f100540a
            org.bouncycastle.oer.OERDefinition$BaseType r1 = r9.f100523a
            int r1 = r1.ordinal()
            r0 = r0[r1]
            java.lang.String r1 = " "
            java.lang.String r2 = ")"
            java.lang.String r3 = ") = "
            r4 = 8
            r5 = 0
            switch(r0) {
                case 1: goto L_0x0369;
                case 2: goto L_0x02f9;
                case 3: goto L_0x0261;
                case 4: goto L_0x02b1;
                case 5: goto L_0x01bb;
                case 6: goto L_0x0149;
                case 7: goto L_0x0101;
                case 8: goto L_0x007f;
                case 9: goto L_0x0073;
                case 10: goto L_0x002f;
                default: goto L_0x0016;
            }
        L_0x0016:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Unhandled type "
            r1.append(r2)
            org.bouncycastle.oer.OERDefinition$BaseType r9 = r9.f100523a
            r1.append(r9)
            java.lang.String r9 = r1.toString()
            r0.<init>(r9)
            throw r0
        L_0x002f:
            org.bouncycastle.oer.c$c r9 = r8.A()
            int r0 = r9.b()
            byte[] r0 = new byte[r0]
            int r2 = dp.c.g(r8, r0)
            int r3 = r9.b()
            if (r2 != r3) goto L_0x006b
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "ext "
            r2.append(r3)
            int r9 = r9.b()
            r2.append(r9)
            r2.append(r1)
            java.lang.String r9 = org.bouncycastle.util.encoders.h.j(r0)
            r2.append(r9)
            java.lang.String r9 = r2.toString()
            r8.j(r9)
            org.bouncycastle.asn1.f2 r9 = new org.bouncycastle.asn1.f2
            r9.<init>((byte[]) r0)
            return r9
        L_0x006b:
            java.io.IOException r9 = new java.io.IOException
            java.lang.String r0 = "could not read all of count of open value in choice (...) "
            r9.<init>(r0)
            throw r9
        L_0x0073:
            java.lang.String r0 = "NULL"
            java.lang.String r9 = r9.a(r0)
            r8.j(r9)
            org.bouncycastle.asn1.d2 r9 = org.bouncycastle.asn1.d2.f96091b
            return r9
        L_0x007f:
            boolean r0 = r9.h()
            if (r0 == 0) goto L_0x008f
            java.math.BigInteger r0 = r9.f100528f
            int r0 = r0.intValue()
            int r0 = r0 / r4
            byte[] r0 = new byte[r0]
            goto L_0x00ad
        L_0x008f:
            java.math.BigInteger r0 = java.math.BigInteger.ZERO
            java.math.BigInteger r1 = r9.f100529g
            int r0 = r0.compareTo(r1)
            if (r0 <= 0) goto L_0x00a0
            java.math.BigInteger r0 = r9.f100529g
            int r0 = r0.intValue()
            goto L_0x00a8
        L_0x00a0:
            org.bouncycastle.oer.c$c r0 = r8.A()
            int r0 = r0.b()
        L_0x00a8:
            int r0 = r0 / r4
            byte[] r0 = r8.e(r0)
        L_0x00ad:
            dp.c.g(r8, r0)
            java.io.PrintWriter r1 = r8.f100539b
            if (r1 == 0) goto L_0x00fb
            java.lang.StringBuffer r1 = new java.lang.StringBuffer
            r1.<init>()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r6 = "BIT STRING("
            r2.append(r6)
            int r6 = r0.length
            int r6 = r6 * r4
            r2.append(r6)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.append(r2)
            r2 = r5
        L_0x00d3:
            int r3 = r0.length
            if (r2 == r3) goto L_0x00f0
            byte r3 = r0[r2]
            r6 = r5
        L_0x00d9:
            if (r6 >= r4) goto L_0x00ed
            r7 = r3 & 128(0x80, float:1.794E-43)
            if (r7 <= 0) goto L_0x00e2
            java.lang.String r7 = "1"
            goto L_0x00e4
        L_0x00e2:
            java.lang.String r7 = "0"
        L_0x00e4:
            r1.append(r7)
            int r3 = r3 << 1
            byte r3 = (byte) r3
            int r6 = r6 + 1
            goto L_0x00d9
        L_0x00ed:
            int r2 = r2 + 1
            goto L_0x00d3
        L_0x00f0:
            java.lang.String r1 = r1.toString()
            java.lang.String r9 = r9.a(r1)
            r8.j(r9)
        L_0x00fb:
            org.bouncycastle.asn1.u1 r9 = new org.bouncycastle.asn1.u1
            r9.<init>((byte[]) r0)
            return r9
        L_0x0101:
            org.bouncycastle.oer.c$c r0 = r8.A()
            int r0 = r0.b()
            byte[] r0 = r8.e(r0)
            int r1 = dp.c.g(r8, r0)
            int r2 = r0.length
            if (r1 != r2) goto L_0x0141
            java.lang.String r1 = org.bouncycastle.util.Strings.d(r0)
            java.io.PrintWriter r2 = r8.f100539b
            if (r2 == 0) goto L_0x013b
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "UTF8 String ("
            r2.append(r4)
            int r0 = r0.length
            r2.append(r0)
            r2.append(r3)
            r2.append(r1)
            java.lang.String r0 = r2.toString()
            java.lang.String r9 = r9.a(r0)
            r8.j(r9)
        L_0x013b:
            org.bouncycastle.asn1.p2 r9 = new org.bouncycastle.asn1.p2
            r9.<init>(r1)
            return r9
        L_0x0141:
            java.io.IOException r9 = new java.io.IOException
            java.lang.String r0 = "could not read all of utf 8 string"
            r9.<init>(r0)
            throw r9
        L_0x0149:
            java.math.BigInteger r0 = r9.f100529g
            if (r0 == 0) goto L_0x015c
            java.math.BigInteger r1 = r9.f100528f
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x015c
            java.math.BigInteger r0 = r9.f100529g
            int r0 = r0.intValue()
            goto L_0x0164
        L_0x015c:
            org.bouncycastle.oer.c$c r0 = r8.A()
            int r0 = r0.b()
        L_0x0164:
            byte[] r1 = r8.e(r0)
            int r2 = dp.c.g(r8, r1)
            if (r2 != r0) goto L_0x01a2
            java.io.PrintWriter r0 = r8.f100539b
            if (r0 == 0) goto L_0x019c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "OCTET STRING ("
            r0.append(r2)
            int r2 = r1.length
            r0.append(r2)
            r0.append(r3)
            int r2 = r1.length
            r3 = 32
            int r2 = java.lang.Math.min(r2, r3)
            java.lang.String r2 = org.bouncycastle.util.encoders.h.k(r1, r5, r2)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r9 = r9.a(r0)
            r8.j(r9)
        L_0x019c:
            org.bouncycastle.asn1.f2 r9 = new org.bouncycastle.asn1.f2
            r9.<init>((byte[]) r1)
            return r9
        L_0x01a2:
            java.io.IOException r0 = new java.io.IOException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "did not read all of "
            r1.append(r2)
            java.lang.String r9 = r9.f100526d
            r1.append(r9)
            java.lang.String r9 = r1.toString()
            r0.<init>(r9)
            throw r0
        L_0x01bb:
            int r0 = r9.g()
            if (r0 == 0) goto L_0x01f7
            int r0 = java.lang.Math.abs(r0)
            byte[] r0 = r8.e(r0)
            dp.c.g(r8, r0)
            int r3 = r0.length
            r6 = 1
            if (r3 == r6) goto L_0x01ef
            r6 = 2
            if (r3 == r6) goto L_0x01ea
            r6 = 4
            if (r3 == r6) goto L_0x01e5
            if (r3 != r4) goto L_0x01dd
            long r3 = org.bouncycastle.util.o.d(r0, r5)
            goto L_0x01f2
        L_0x01dd:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "Unknown size"
            r9.<init>(r0)
            throw r9
        L_0x01e5:
            int r3 = org.bouncycastle.util.o.a(r0, r5)
            goto L_0x01f1
        L_0x01ea:
            short r3 = org.bouncycastle.util.o.g(r0, r5)
            goto L_0x01f1
        L_0x01ef:
            byte r3 = r0[r5]
        L_0x01f1:
            long r3 = (long) r3
        L_0x01f2:
            java.math.BigInteger r3 = java.math.BigInteger.valueOf(r3)
            goto L_0x022f
        L_0x01f7:
            boolean r0 = r9.i()
            if (r0 == 0) goto L_0x0215
            org.bouncycastle.oer.c$c r0 = r8.A()
            int r0 = r0.b()
            byte[] r0 = r8.e(r0)
            dp.c.g(r8, r0)
            int r3 = r0.length
            if (r3 != 0) goto L_0x0210
            goto L_0x0227
        L_0x0210:
            java.math.BigInteger r3 = org.bouncycastle.util.b.i(r0)
            goto L_0x022f
        L_0x0215:
            org.bouncycastle.oer.c$c r0 = r8.A()
            int r0 = r0.b()
            byte[] r0 = r8.e(r0)
            dp.c.g(r8, r0)
            int r3 = r0.length
            if (r3 != 0) goto L_0x022a
        L_0x0227:
            java.math.BigInteger r3 = java.math.BigInteger.ZERO
            goto L_0x022f
        L_0x022a:
            java.math.BigInteger r3 = new java.math.BigInteger
            r3.<init>(r0)
        L_0x022f:
            java.io.PrintWriter r4 = r8.f100539b
            if (r4 == 0) goto L_0x025b
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "INTEGER("
            r4.append(r5)
            int r0 = r0.length
            r4.append(r0)
            r4.append(r1)
            r0 = 16
            java.lang.String r0 = r3.toString(r0)
            r4.append(r0)
            r4.append(r2)
            java.lang.String r0 = r4.toString()
            java.lang.String r9 = r9.a(r0)
            r8.j(r9)
        L_0x025b:
            org.bouncycastle.asn1.t r9 = new org.bouncycastle.asn1.t
            r9.<init>((java.math.BigInteger) r3)
            return r9
        L_0x0261:
            org.bouncycastle.oer.c$b r0 = r8.g()
            java.lang.String r1 = r0.toString()
            java.lang.String r1 = r9.a(r1)
            r8.j(r1)
            boolean r1 = r0.P()
            if (r1 == 0) goto L_0x029a
            java.util.List<org.bouncycastle.oer.OERDefinition$b> r1 = r9.f100524b
            int r2 = r0.M()
            java.lang.Object r1 = r1.get(r2)
            org.bouncycastle.oer.OERDefinition$b r1 = (org.bouncycastle.oer.OERDefinition.b) r1
            org.bouncycastle.asn1.n2 r1 = new org.bouncycastle.asn1.n2
            int r2 = r0.f100542e
            java.util.List<org.bouncycastle.oer.OERDefinition$b> r9 = r9.f100524b
            int r0 = r0.M()
            java.lang.Object r9 = r9.get(r0)
            org.bouncycastle.oer.OERDefinition$b r9 = (org.bouncycastle.oer.OERDefinition.b) r9
            org.bouncycastle.asn1.w r9 = r8.y(r9)
            r1.<init>(r2, r9)
            return r1
        L_0x029a:
            boolean r1 = r0.O()
            java.lang.String r2 = "Unimplemented tag type"
            if (r1 != 0) goto L_0x02f3
            boolean r1 = r0.R()
            if (r1 != 0) goto L_0x02ed
            boolean r1 = r0.U()
            if (r1 == 0) goto L_0x02e7
            r0.M()
        L_0x02b1:
            java.math.BigInteger r0 = r8.l()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "ENUM("
            r1.append(r2)
            r1.append(r0)
            r1.append(r3)
            java.util.List<org.bouncycastle.oer.OERDefinition$b> r2 = r9.f100524b
            int r3 = r0.intValue()
            java.lang.Object r2 = r2.get(r3)
            org.bouncycastle.oer.OERDefinition$b r2 = (org.bouncycastle.oer.OERDefinition.b) r2
            java.lang.String r2 = r2.f100526d
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r9 = r9.a(r1)
            r8.j(r9)
            org.bouncycastle.asn1.k r9 = new org.bouncycastle.asn1.k
            r9.<init>((java.math.BigInteger) r0)
            return r9
        L_0x02e7:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            r9.<init>(r2)
            throw r9
        L_0x02ed:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            r9.<init>(r2)
            throw r9
        L_0x02f3:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            r9.<init>(r2)
            throw r9
        L_0x02f9:
            int r0 = r8.h(r9)
            boolean r1 = r9.e()
            boolean r2 = r9.f100530h
            org.bouncycastle.oer.c$d r0 = r8.B(r0, r1, r2)
            java.lang.String r1 = r0.toString()
            java.lang.String r1 = r9.a(r1)
            r8.j(r1)
            org.bouncycastle.asn1.i r1 = new org.bouncycastle.asn1.i
            r1.<init>()
        L_0x0317:
            java.util.List<org.bouncycastle.oer.OERDefinition$b> r2 = r9.f100524b
            int r2 = r2.size()
            if (r5 >= r2) goto L_0x0363
            java.util.List<org.bouncycastle.oer.OERDefinition$b> r2 = r9.f100524b
            java.lang.Object r2 = r2.get(r5)
            org.bouncycastle.oer.OERDefinition$b r2 = (org.bouncycastle.oer.OERDefinition.b) r2
            boolean r3 = r2.f100525c
            if (r3 == 0) goto L_0x0333
            org.bouncycastle.asn1.w r2 = r8.y(r2)
        L_0x032f:
            r1.a(r2)
            goto L_0x0360
        L_0x0333:
            java.util.List r3 = r9.l()
            int r3 = r3.indexOf(r2)
            boolean r3 = r0.N(r3)
            if (r3 == 0) goto L_0x034a
            org.bouncycastle.asn1.w r2 = r8.y(r2)
            org.bouncycastle.oer.d r2 = org.bouncycastle.oer.d.L(r2)
            goto L_0x032f
        L_0x034a:
            org.bouncycastle.asn1.h r3 = r2.c()
            if (r3 == 0) goto L_0x035b
            org.bouncycastle.asn1.h r2 = r2.f100532j
            r1.a(r2)
            java.lang.String r2 = "Using default."
            r8.j(r2)
            goto L_0x0360
        L_0x035b:
            org.bouncycastle.asn1.h r2 = r8.a(r2)
            goto L_0x032f
        L_0x0360:
            int r5 = r5 + 1
            goto L_0x0317
        L_0x0363:
            org.bouncycastle.asn1.j2 r9 = new org.bouncycastle.asn1.j2
            r9.<init>((org.bouncycastle.asn1.i) r1)
            return r9
        L_0x0369:
            org.bouncycastle.oer.c$c r0 = r8.A()
            int r0 = r0.b()
            byte[] r0 = r8.e(r0)
            int r1 = dp.c.g(r8, r0)
            int r3 = r0.length
            if (r1 != r3) goto L_0x03bf
            java.math.BigInteger r0 = org.bouncycastle.util.b.i(r0)
            int r0 = r0.intValue()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "(len = "
            r1.append(r3)
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = r9.a(r1)
            r8.j(r1)
            org.bouncycastle.asn1.i r1 = new org.bouncycastle.asn1.i
            r1.<init>()
            r2 = r5
        L_0x03a5:
            if (r2 >= r0) goto L_0x03b9
            java.util.List<org.bouncycastle.oer.OERDefinition$b> r3 = r9.f100524b
            java.lang.Object r3 = r3.get(r5)
            org.bouncycastle.oer.OERDefinition$b r3 = (org.bouncycastle.oer.OERDefinition.b) r3
            org.bouncycastle.asn1.w r3 = r8.y(r3)
            r1.a(r3)
            int r2 = r2 + 1
            goto L_0x03a5
        L_0x03b9:
            org.bouncycastle.asn1.j2 r9 = new org.bouncycastle.asn1.j2
            r9.<init>((org.bouncycastle.asn1.i) r1)
            return r9
        L_0x03bf:
            java.io.IOException r9 = new java.io.IOException
            java.lang.String r0 = "could not read all of count of seq-of values"
            r9.<init>(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.oer.c.y(org.bouncycastle.oer.OERDefinition$b):org.bouncycastle.asn1.w");
    }

    public BigInteger z(boolean z10, int i10) throws Exception {
        byte[] bArr = new byte[i10];
        if (dp.c.g(this, bArr) == i10) {
            return z10 ? new BigInteger(1, bArr) : new BigInteger(bArr);
        }
        throw new IllegalStateException("integer not fully read");
    }
}
