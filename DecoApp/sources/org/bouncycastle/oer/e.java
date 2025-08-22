package org.bouncycastle.oer;

import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.math.BigInteger;
import org.bouncycastle.util.b;

public class e {

    /* renamed from: c  reason: collision with root package name */
    private static final int[] f100555c = {1, 2, 4, 8, 16, 32, 64, 128};

    /* renamed from: a  reason: collision with root package name */
    private final OutputStream f100556a;

    /* renamed from: b  reason: collision with root package name */
    protected PrintWriter f100557b = null;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f100558a;

        /* JADX WARNING: Can't wrap try/catch for region: R(26:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|26) */
        /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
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
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                org.bouncycastle.oer.OERDefinition$BaseType[] r0 = org.bouncycastle.oer.OERDefinition.BaseType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f100558a = r0
                org.bouncycastle.oer.OERDefinition$BaseType r1 = org.bouncycastle.oer.OERDefinition.BaseType.SEQ     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f100558a     // Catch:{ NoSuchFieldError -> 0x001d }
                org.bouncycastle.oer.OERDefinition$BaseType r1 = org.bouncycastle.oer.OERDefinition.BaseType.SEQ_OF     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f100558a     // Catch:{ NoSuchFieldError -> 0x0028 }
                org.bouncycastle.oer.OERDefinition$BaseType r1 = org.bouncycastle.oer.OERDefinition.BaseType.CHOICE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f100558a     // Catch:{ NoSuchFieldError -> 0x0033 }
                org.bouncycastle.oer.OERDefinition$BaseType r1 = org.bouncycastle.oer.OERDefinition.BaseType.ENUM     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f100558a     // Catch:{ NoSuchFieldError -> 0x003e }
                org.bouncycastle.oer.OERDefinition$BaseType r1 = org.bouncycastle.oer.OERDefinition.BaseType.INT     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f100558a     // Catch:{ NoSuchFieldError -> 0x0049 }
                org.bouncycastle.oer.OERDefinition$BaseType r1 = org.bouncycastle.oer.OERDefinition.BaseType.OCTET_STRING     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f100558a     // Catch:{ NoSuchFieldError -> 0x0054 }
                org.bouncycastle.oer.OERDefinition$BaseType r1 = org.bouncycastle.oer.OERDefinition.BaseType.UTF8_STRING     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f100558a     // Catch:{ NoSuchFieldError -> 0x0060 }
                org.bouncycastle.oer.OERDefinition$BaseType r1 = org.bouncycastle.oer.OERDefinition.BaseType.BIT_STRING     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f100558a     // Catch:{ NoSuchFieldError -> 0x006c }
                org.bouncycastle.oer.OERDefinition$BaseType r1 = org.bouncycastle.oer.OERDefinition.BaseType.NULL     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f100558a     // Catch:{ NoSuchFieldError -> 0x0078 }
                org.bouncycastle.oer.OERDefinition$BaseType r1 = org.bouncycastle.oer.OERDefinition.BaseType.EXTENSION     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f100558a     // Catch:{ NoSuchFieldError -> 0x0084 }
                org.bouncycastle.oer.OERDefinition$BaseType r1 = org.bouncycastle.oer.OERDefinition.BaseType.ENUM_ITEM     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r0 = f100558a     // Catch:{ NoSuchFieldError -> 0x0090 }
                org.bouncycastle.oer.OERDefinition$BaseType r1 = org.bouncycastle.oer.OERDefinition.BaseType.BOOLEAN     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.oer.e.a.<clinit>():void");
        }
    }

    e(OutputStream outputStream) {
        this.f100556a = outputStream;
    }

    public static int a(long j10) {
        int i10 = 8;
        while (i10 > 0 && (-72057594037927936L & j10) == 0) {
            j10 <<= 8;
            i10--;
        }
        return i10;
    }

    public static e b(OutputStream outputStream) {
        return new e(outputStream);
    }

    private void d(long j10) throws IOException {
        if (j10 <= 127) {
            this.f100556a.write((int) j10);
            return;
        }
        byte[] c10 = b.c(BigInteger.valueOf(j10));
        this.f100556a.write(c10.length | 128);
        this.f100556a.write(c10);
    }

    private void e(long j10) throws IOException {
        byte[] c10 = b.c(BigInteger.valueOf(j10));
        this.f100556a.write(c10.length);
        this.f100556a.write(c10);
    }

    /* access modifiers changed from: protected */
    public void c(String str) {
        if (this.f100557b != null) {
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
                PrintWriter printWriter = this.f100557b;
                if (i10 > 0) {
                    printWriter.append("    ");
                    i10--;
                } else {
                    printWriter.append(str).append("\n");
                    this.f100557b.flush();
                    return;
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:112:0x02c3, code lost:
        r10.f100556a.flush();
        c(r12.a(""));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:174:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:175:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x00a8, code lost:
        c(r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x00ab, code lost:
        r10.f100556a.flush();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00cb, code lost:
        r11 = r12.a(r12.m());
     */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x02f9  */
    /* JADX WARNING: Removed duplicated region for block: B:154:0x0367  */
    /* JADX WARNING: Removed duplicated region for block: B:157:0x0374  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void f(org.bouncycastle.asn1.h r11, org.bouncycastle.oer.OERDefinition.b r12) throws java.io.IOException {
        /*
            r10 = this;
            org.bouncycastle.oer.d r0 = org.bouncycastle.oer.d.f100550c
            if (r11 != r0) goto L_0x0005
            return
        L_0x0005:
            boolean r0 = r11 instanceof org.bouncycastle.oer.d
            if (r0 == 0) goto L_0x0013
            org.bouncycastle.oer.d r11 = (org.bouncycastle.oer.d) r11
            org.bouncycastle.asn1.h r11 = r11.K()
            r10.f(r11, r12)
            return
        L_0x0013:
            org.bouncycastle.asn1.c0 r11 = r11.o()
            int[] r0 = org.bouncycastle.oer.e.a.f100558a
            org.bouncycastle.oer.OERDefinition$BaseType r1 = r12.f100523a
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 255(0xff, float:3.57E-43)
            r2 = 6
            java.lang.String r3 = ""
            r4 = 1
            r5 = 0
            switch(r0) {
                case 1: goto L_0x02d9;
                case 2: goto L_0x028d;
                case 3: goto L_0x0209;
                case 4: goto L_0x0173;
                case 5: goto L_0x00d4;
                case 6: goto L_0x00b2;
                case 7: goto L_0x008e;
                case 8: goto L_0x0062;
                case 9: goto L_0x002b;
                case 10: goto L_0x0048;
                case 11: goto L_0x002b;
                case 12: goto L_0x002d;
                default: goto L_0x002b;
            }
        L_0x002b:
            goto L_0x0397
        L_0x002d:
            java.lang.String r12 = r12.f100526d
            r10.c(r12)
            org.bouncycastle.asn1.f r11 = org.bouncycastle.asn1.f.a0(r11)
            boolean r11 = r11.d0()
            if (r11 == 0) goto L_0x0042
            java.io.OutputStream r11 = r10.f100556a
            r11.write(r1)
            goto L_0x00ab
        L_0x0042:
            java.io.OutputStream r11 = r10.f100556a
            r11.write(r5)
            goto L_0x00ab
        L_0x0048:
            org.bouncycastle.asn1.z r11 = org.bouncycastle.asn1.z.Z(r11)
            byte[] r11 = r11.b0()
            boolean r0 = r12.h()
            if (r0 == 0) goto L_0x0057
            goto L_0x005c
        L_0x0057:
            int r0 = r11.length
            long r0 = (long) r0
            r10.d(r0)
        L_0x005c:
            java.io.OutputStream r0 = r10.f100556a
            r0.write(r11)
            goto L_0x00cb
        L_0x0062:
            org.bouncycastle.asn1.u1 r11 = org.bouncycastle.asn1.u1.j0(r11)
            byte[] r0 = r11.Z()
            boolean r1 = r12.h()
            if (r1 == 0) goto L_0x0071
            goto L_0x0080
        L_0x0071:
            int r11 = r11.i()
            int r1 = r0.length
            int r1 = r1 + r4
            long r1 = (long) r1
            r10.d(r1)
            java.io.OutputStream r1 = r10.f100556a
            r1.write(r11)
        L_0x0080:
            java.io.OutputStream r11 = r10.f100556a
            r11.write(r0)
            java.lang.String r11 = r12.m()
            java.lang.String r11 = r12.a(r11)
            goto L_0x00a8
        L_0x008e:
            org.bouncycastle.asn1.r0 r11 = org.bouncycastle.asn1.r0.Z(r11)
            java.lang.String r11 = r11.getString()
            byte[] r11 = org.bouncycastle.util.Strings.m(r11)
            int r0 = r11.length
            long r0 = (long) r0
            r10.d(r0)
            java.io.OutputStream r0 = r10.f100556a
            r0.write(r11)
            java.lang.String r11 = r12.a(r3)
        L_0x00a8:
            r10.c(r11)
        L_0x00ab:
            java.io.OutputStream r11 = r10.f100556a
            r11.flush()
            goto L_0x0397
        L_0x00b2:
            org.bouncycastle.asn1.z r11 = org.bouncycastle.asn1.z.Z(r11)
            byte[] r11 = r11.b0()
            boolean r0 = r12.h()
            if (r0 == 0) goto L_0x00c1
            goto L_0x00c6
        L_0x00c1:
            int r0 = r11.length
            long r0 = (long) r0
            r10.d(r0)
        L_0x00c6:
            java.io.OutputStream r0 = r10.f100556a
            r0.write(r11)
        L_0x00cb:
            java.lang.String r11 = r12.m()
            java.lang.String r11 = r12.a(r11)
            goto L_0x00a8
        L_0x00d4:
            org.bouncycastle.asn1.t r11 = org.bouncycastle.asn1.t.Z(r11)
            int r0 = r12.g()
            if (r0 <= 0) goto L_0x0110
            java.math.BigInteger r11 = r11.c0()
            byte[] r11 = org.bouncycastle.util.b.b(r0, r11)
            if (r0 == r4) goto L_0x010a
            r1 = 2
            if (r0 == r1) goto L_0x010a
            r1 = 4
            if (r0 == r1) goto L_0x010a
            r1 = 8
            if (r0 != r1) goto L_0x00f3
            goto L_0x010a
        L_0x00f3:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r1 = "unknown uint length "
            r12.append(r1)
            r12.append(r0)
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
        L_0x010a:
            java.io.OutputStream r0 = r10.f100556a
            r0.write(r11)
            goto L_0x00cb
        L_0x0110:
            if (r0 >= 0) goto L_0x0154
            java.math.BigInteger r11 = r11.c0()
            r1 = -8
            if (r0 == r1) goto L_0x0145
            r1 = -4
            if (r0 == r1) goto L_0x013c
            r1 = -2
            if (r0 == r1) goto L_0x0133
            r1 = -1
            if (r0 != r1) goto L_0x012b
            byte[] r0 = new byte[r4]
            byte r11 = org.bouncycastle.util.b.d(r11)
            r0[r5] = r11
            goto L_0x014d
        L_0x012b:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "unknown twos compliment length"
            r11.<init>(r12)
            throw r11
        L_0x0133:
            short r11 = org.bouncycastle.util.b.p(r11)
            byte[] r0 = org.bouncycastle.util.o.L(r11)
            goto L_0x014d
        L_0x013c:
            int r11 = org.bouncycastle.util.b.l(r11)
            byte[] r0 = org.bouncycastle.util.o.k(r11)
            goto L_0x014d
        L_0x0145:
            long r0 = org.bouncycastle.util.b.m(r11)
            byte[] r0 = org.bouncycastle.util.o.D(r0)
        L_0x014d:
            java.io.OutputStream r11 = r10.f100556a
            r11.write(r0)
            goto L_0x00cb
        L_0x0154:
            boolean r0 = r12.i()
            java.math.BigInteger r11 = r11.c0()
            if (r0 == 0) goto L_0x0163
            byte[] r11 = org.bouncycastle.util.b.c(r11)
            goto L_0x0167
        L_0x0163:
            byte[] r11 = r11.toByteArray()
        L_0x0167:
            int r0 = r11.length
            long r0 = (long) r0
            r10.d(r0)
            java.io.OutputStream r0 = r10.f100556a
            r0.write(r11)
            goto L_0x00cb
        L_0x0173:
            boolean r0 = r11 instanceof org.bouncycastle.asn1.t
            if (r0 == 0) goto L_0x0180
            org.bouncycastle.asn1.t r11 = org.bouncycastle.asn1.t.Z(r11)
            java.math.BigInteger r11 = r11.c0()
            goto L_0x0188
        L_0x0180:
            org.bouncycastle.asn1.k r11 = org.bouncycastle.asn1.k.Z(r11)
            java.math.BigInteger r11 = r11.b0()
        L_0x0188:
            java.util.List<org.bouncycastle.oer.OERDefinition$b> r0 = r12.f100524b
            java.util.Iterator r0 = r0.iterator()
        L_0x018e:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x01dd
            java.lang.Object r2 = r0.next()
            org.bouncycastle.oer.OERDefinition$b r2 = (org.bouncycastle.oer.OERDefinition.b) r2
            java.math.BigInteger r2 = r2.f100531i
            boolean r2 = r2.equals(r11)
            if (r2 == 0) goto L_0x018e
            r2 = 127(0x7f, double:6.27E-322)
            java.math.BigInteger r0 = java.math.BigInteger.valueOf(r2)
            int r0 = r11.compareTo(r0)
            if (r0 <= 0) goto L_0x01c1
            byte[] r11 = r11.toByteArray()
            int r0 = r11.length
            r0 = r0 & r1
            r0 = r0 | 128(0x80, float:1.794E-43)
            java.io.OutputStream r1 = r10.f100556a
            r1.write(r0)
            java.io.OutputStream r0 = r10.f100556a
            r0.write(r11)
            goto L_0x01cc
        L_0x01c1:
            java.io.OutputStream r0 = r10.f100556a
            int r11 = r11.intValue()
            r11 = r11 & 127(0x7f, float:1.78E-43)
            r0.write(r11)
        L_0x01cc:
            java.io.OutputStream r11 = r10.f100556a
            r11.flush()
            java.lang.String r11 = r12.m()
            java.lang.String r11 = r12.a(r11)
            r10.c(r11)
            return
        L_0x01dd:
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "enum value "
            r0.append(r1)
            r0.append(r11)
            java.lang.String r1 = " "
            r0.append(r1)
            byte[] r11 = r11.toByteArray()
            java.lang.String r11 = org.bouncycastle.util.encoders.h.j(r11)
            r0.append(r11)
            java.lang.String r11 = " no in defined child list"
            r0.append(r11)
            java.lang.String r11 = r0.toString()
            r12.<init>(r11)
            throw r12
        L_0x0209:
            org.bouncycastle.asn1.c0 r11 = r11.o()
            org.bouncycastle.oer.a r0 = new org.bouncycastle.oer.a
            r0.<init>()
            boolean r1 = r11 instanceof org.bouncycastle.asn1.a
            if (r1 == 0) goto L_0x0228
            org.bouncycastle.asn1.a r11 = (org.bouncycastle.asn1.a) r11
            int r1 = r11.Z()
            org.bouncycastle.oer.a r3 = r0.f(r5)
            r3.f(r4)
            org.bouncycastle.asn1.c0 r11 = r11.b0()
            goto L_0x0249
        L_0x0228:
            boolean r1 = r11 instanceof org.bouncycastle.asn1.n0
            if (r1 == 0) goto L_0x0285
            org.bouncycastle.asn1.n0 r11 = (org.bouncycastle.asn1.n0) r11
            int r1 = r11.u()
            r3 = r1 & 128(0x80, float:1.794E-43)
            org.bouncycastle.oer.a r3 = r0.f(r3)
            r1 = r1 & 64
            r3.f(r1)
            int r1 = r11.n()
            org.bouncycastle.asn1.w r11 = r11.d0()
            org.bouncycastle.asn1.c0 r11 = r11.o()
        L_0x0249:
            r3 = 63
            if (r1 > r3) goto L_0x0252
            long r3 = (long) r1
            r0.g(r3, r2)
            goto L_0x025a
        L_0x0252:
            r3 = 255(0xff, double:1.26E-321)
            r0.g(r3, r2)
            r0.c(r1)
        L_0x025a:
            java.io.PrintWriter r2 = r10.f100557b
            if (r2 == 0) goto L_0x0273
            boolean r2 = r11 instanceof org.bouncycastle.asn1.a
            if (r2 == 0) goto L_0x026c
            java.lang.String r2 = "AS"
        L_0x0264:
            java.lang.String r2 = r12.a(r2)
            r10.c(r2)
            goto L_0x0273
        L_0x026c:
            boolean r2 = r11 instanceof org.bouncycastle.asn1.n0
            if (r2 == 0) goto L_0x0273
            java.lang.String r2 = "CS"
            goto L_0x0264
        L_0x0273:
            java.io.OutputStream r2 = r10.f100556a
            r0.e(r2)
            java.util.List<org.bouncycastle.oer.OERDefinition$b> r12 = r12.f100524b
            java.lang.Object r12 = r12.get(r1)
            org.bouncycastle.oer.OERDefinition$b r12 = (org.bouncycastle.oer.OERDefinition.b) r12
            r10.f(r11, r12)
            goto L_0x00ab
        L_0x0285:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "only support tagged objects"
            r11.<init>(r12)
            throw r11
        L_0x028d:
            boolean r0 = r11 instanceof org.bouncycastle.asn1.h0
            if (r0 == 0) goto L_0x02a0
            org.bouncycastle.asn1.h0 r11 = (org.bouncycastle.asn1.h0) r11
            java.util.Enumeration r0 = r11.c0()
            int r11 = r11.size()
        L_0x029b:
            long r1 = (long) r11
            r10.e(r1)
            goto L_0x02af
        L_0x02a0:
            boolean r0 = r11 instanceof org.bouncycastle.asn1.f0
            if (r0 == 0) goto L_0x02d1
            org.bouncycastle.asn1.f0 r11 = (org.bouncycastle.asn1.f0) r11
            java.util.Enumeration r0 = r11.d0()
            int r11 = r11.size()
            goto L_0x029b
        L_0x02af:
            boolean r11 = r0.hasMoreElements()
            if (r11 == 0) goto L_0x02c3
            java.lang.Object r11 = r0.nextElement()
            org.bouncycastle.asn1.h r11 = (org.bouncycastle.asn1.h) r11
            org.bouncycastle.oer.OERDefinition$b r1 = r12.d()
            r10.f(r11, r1)
            goto L_0x02af
        L_0x02c3:
            java.io.OutputStream r11 = r10.f100556a
            r11.flush()
            java.lang.String r11 = r12.a(r3)
            r10.c(r11)
            goto L_0x0397
        L_0x02d1:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "encodable at for SEQ_OF is not a container"
            r11.<init>(r12)
            throw r11
        L_0x02d9:
            org.bouncycastle.asn1.f0 r11 = org.bouncycastle.asn1.f0.a0(r11)
            boolean r0 = r12.f100530h
            r1 = 7
            if (r0 == 0) goto L_0x02ee
            boolean r0 = r12.f()
            if (r0 == 0) goto L_0x02ef
            int[] r0 = f100555c
            r0 = r0[r1]
            r0 = r0 | r5
            goto L_0x02f0
        L_0x02ee:
            r2 = r1
        L_0x02ef:
            r0 = r5
        L_0x02f0:
            r4 = r5
        L_0x02f1:
            java.util.List<org.bouncycastle.oer.OERDefinition$b> r6 = r12.f100524b
            int r6 = r6.size()
            if (r4 >= r6) goto L_0x0365
            java.util.List<org.bouncycastle.oer.OERDefinition$b> r6 = r12.f100524b
            java.lang.Object r6 = r6.get(r4)
            org.bouncycastle.oer.OERDefinition$b r6 = (org.bouncycastle.oer.OERDefinition.b) r6
            if (r2 >= 0) goto L_0x030a
            java.io.OutputStream r2 = r10.f100556a
            r2.write(r0)
            r2 = r1
            r0 = r5
        L_0x030a:
            org.bouncycastle.asn1.h r7 = r11.c0(r4)
            boolean r8 = r6.f100525c
            if (r8 == 0) goto L_0x031f
            boolean r9 = r7 instanceof org.bouncycastle.oer.d
            if (r9 != 0) goto L_0x0317
            goto L_0x031f
        L_0x0317:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "absent sequence element that is required by oer definition"
            r11.<init>(r12)
            throw r11
        L_0x031f:
            if (r8 != 0) goto L_0x0362
            org.bouncycastle.asn1.h r8 = r11.c0(r4)
            org.bouncycastle.asn1.h r9 = r6.c()
            if (r9 == 0) goto L_0x0357
            boolean r7 = r8 instanceof org.bouncycastle.oer.d
            if (r7 == 0) goto L_0x0348
            org.bouncycastle.oer.d r8 = (org.bouncycastle.oer.d) r8
            boolean r7 = r8.T()
            if (r7 == 0) goto L_0x0360
            org.bouncycastle.asn1.h r7 = r8.K()
            org.bouncycastle.asn1.h r6 = r6.f100532j
            boolean r6 = r7.equals(r6)
            if (r6 != 0) goto L_0x0360
            int[] r6 = f100555c
            r6 = r6[r2]
            goto L_0x035f
        L_0x0348:
            org.bouncycastle.asn1.h r6 = r6.c()
            boolean r6 = r6.equals(r8)
            if (r6 != 0) goto L_0x0360
            int[] r6 = f100555c
            r6 = r6[r2]
            goto L_0x035f
        L_0x0357:
            org.bouncycastle.oer.d r6 = org.bouncycastle.oer.d.f100550c
            if (r7 == r6) goto L_0x0360
            int[] r6 = f100555c
            r6 = r6[r2]
        L_0x035f:
            r0 = r0 | r6
        L_0x0360:
            int r2 = r2 + -1
        L_0x0362:
            int r4 = r4 + 1
            goto L_0x02f1
        L_0x0365:
            if (r2 == r1) goto L_0x036c
            java.io.OutputStream r1 = r10.f100556a
            r1.write(r0)
        L_0x036c:
            java.util.List<org.bouncycastle.oer.OERDefinition$b> r0 = r12.f100524b
            int r0 = r0.size()
            if (r5 >= r0) goto L_0x02c3
            org.bouncycastle.asn1.h r0 = r11.c0(r5)
            java.util.List<org.bouncycastle.oer.OERDefinition$b> r1 = r12.f100524b
            java.lang.Object r1 = r1.get(r5)
            org.bouncycastle.oer.OERDefinition$b r1 = (org.bouncycastle.oer.OERDefinition.b) r1
            org.bouncycastle.asn1.h r2 = r1.c()
            if (r2 == 0) goto L_0x0391
            org.bouncycastle.asn1.h r2 = r1.c()
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x0391
            goto L_0x0394
        L_0x0391:
            r10.f(r0, r1)
        L_0x0394:
            int r5 = r5 + 1
            goto L_0x036c
        L_0x0397:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.oer.e.f(org.bouncycastle.asn1.h, org.bouncycastle.oer.OERDefinition$b):void");
    }
}
