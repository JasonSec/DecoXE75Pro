package jcifs.spnego;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Arrays;
import jcifs.util.e;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.s1;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.y;

public class a extends d {

    /* renamed from: e  reason: collision with root package name */
    public static final int f92103e = 128;

    /* renamed from: f  reason: collision with root package name */
    public static final int f92104f = 64;

    /* renamed from: g  reason: collision with root package name */
    public static final int f92105g = 32;

    /* renamed from: h  reason: collision with root package name */
    public static final int f92106h = 16;

    /* renamed from: i  reason: collision with root package name */
    public static final int f92107i = 8;

    /* renamed from: j  reason: collision with root package name */
    public static final int f92108j = 4;

    /* renamed from: k  reason: collision with root package name */
    public static final int f92109k = 2;

    /* renamed from: l  reason: collision with root package name */
    private static final y f92110l = new y(c.f92120a);

    /* renamed from: c  reason: collision with root package name */
    private y[] f92111c;

    /* renamed from: d  reason: collision with root package name */
    private int f92112d;

    public a() {
    }

    public a(byte[] bArr) throws IOException {
        c(bArr);
    }

    public a(y[] yVarArr, int i10, byte[] bArr, byte[] bArr2) {
        l(yVarArr);
        k(i10);
        e(bArr);
        d(bArr2);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00f9, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:?, code lost:
        r2.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00fe, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:?, code lost:
        r8.addSuppressed(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0102, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x0141, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x0146, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x0147, code lost:
        r8.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x014a, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void c(byte[] r8) throws java.io.IOException {
        /*
            r7 = this;
            org.bouncycastle.asn1.s r0 = new org.bouncycastle.asn1.s
            r0.<init>((byte[]) r8)
            org.bouncycastle.asn1.c0 r8 = r0.r()     // Catch:{ all -> 0x013f }
            org.bouncycastle.asn1.a r8 = (org.bouncycastle.asn1.a) r8     // Catch:{ all -> 0x013f }
            java.lang.String r1 = " "
            if (r8 == 0) goto L_0x0103
            boolean r2 = r8.h0()     // Catch:{ all -> 0x013f }
            if (r2 != 0) goto L_0x0017
            goto L_0x0103
        L_0x0017:
            org.bouncycastle.asn1.s r2 = new org.bouncycastle.asn1.s     // Catch:{ all -> 0x013f }
            byte[] r8 = r8.a0()     // Catch:{ all -> 0x013f }
            r2.<init>((byte[]) r8)     // Catch:{ all -> 0x013f }
            org.bouncycastle.asn1.c0 r8 = r2.r()     // Catch:{ all -> 0x00f7 }
            org.bouncycastle.asn1.y r8 = (org.bouncycastle.asn1.y) r8     // Catch:{ all -> 0x00f7 }
            org.bouncycastle.asn1.y r3 = f92110l     // Catch:{ all -> 0x00f7 }
            boolean r3 = r3.equals(r8)     // Catch:{ all -> 0x00f7 }
            if (r3 == 0) goto L_0x00e0
            org.bouncycastle.asn1.c0 r8 = r2.r()     // Catch:{ all -> 0x00f7 }
            org.bouncycastle.asn1.n0 r8 = (org.bouncycastle.asn1.n0) r8     // Catch:{ all -> 0x00f7 }
            int r3 = r8.n()     // Catch:{ all -> 0x00f7 }
            if (r3 != 0) goto L_0x00bf
            r1 = 1
            org.bouncycastle.asn1.f0 r8 = org.bouncycastle.asn1.f0.b0(r8, r1)     // Catch:{ all -> 0x00f7 }
            java.util.Enumeration r8 = r8.d0()     // Catch:{ all -> 0x00f7 }
        L_0x0043:
            boolean r3 = r8.hasMoreElements()     // Catch:{ all -> 0x00f7 }
            if (r3 == 0) goto L_0x00b8
            java.lang.Object r3 = r8.nextElement()     // Catch:{ all -> 0x00f7 }
            org.bouncycastle.asn1.n0 r3 = (org.bouncycastle.asn1.n0) r3     // Catch:{ all -> 0x00f7 }
            int r4 = r3.n()     // Catch:{ all -> 0x00f7 }
            if (r4 == 0) goto L_0x009b
            if (r4 == r1) goto L_0x008a
            r5 = 2
            if (r4 == r5) goto L_0x007e
            r5 = 3
            if (r4 == r5) goto L_0x0069
            r5 = 4
            if (r4 != r5) goto L_0x0061
            goto L_0x0072
        L_0x0061:
            java.io.IOException r8 = new java.io.IOException     // Catch:{ all -> 0x00f7 }
            java.lang.String r1 = "Malformed token field."
            r8.<init>(r1)     // Catch:{ all -> 0x00f7 }
            throw r8     // Catch:{ all -> 0x00f7 }
        L_0x0069:
            org.bouncycastle.asn1.c0 r4 = r3.m0()     // Catch:{ all -> 0x00f7 }
            boolean r4 = r4 instanceof org.bouncycastle.asn1.f2     // Catch:{ all -> 0x00f7 }
            if (r4 != 0) goto L_0x0072
            goto L_0x0043
        L_0x0072:
            org.bouncycastle.asn1.z r3 = org.bouncycastle.asn1.z.a0(r3, r1)     // Catch:{ all -> 0x00f7 }
            byte[] r3 = r3.b0()     // Catch:{ all -> 0x00f7 }
            r7.d(r3)     // Catch:{ all -> 0x00f7 }
            goto L_0x0043
        L_0x007e:
            org.bouncycastle.asn1.z r3 = org.bouncycastle.asn1.z.a0(r3, r1)     // Catch:{ all -> 0x00f7 }
            byte[] r3 = r3.b0()     // Catch:{ all -> 0x00f7 }
            r7.e(r3)     // Catch:{ all -> 0x00f7 }
            goto L_0x0043
        L_0x008a:
            org.bouncycastle.asn1.u1 r3 = org.bouncycastle.asn1.u1.k0(r3, r1)     // Catch:{ all -> 0x00f7 }
            byte[] r3 = r3.Z()     // Catch:{ all -> 0x00f7 }
            r4 = 0
            byte r3 = r3[r4]     // Catch:{ all -> 0x00f7 }
            r3 = r3 & 255(0xff, float:3.57E-43)
            r7.k(r3)     // Catch:{ all -> 0x00f7 }
            goto L_0x0043
        L_0x009b:
            org.bouncycastle.asn1.f0 r3 = org.bouncycastle.asn1.f0.b0(r3, r1)     // Catch:{ all -> 0x00f7 }
            int r4 = r3.size()     // Catch:{ all -> 0x00f7 }
            org.bouncycastle.asn1.y[] r5 = new org.bouncycastle.asn1.y[r4]     // Catch:{ all -> 0x00f7 }
            int r4 = r4 + -1
        L_0x00a7:
            if (r4 < 0) goto L_0x00b4
            org.bouncycastle.asn1.h r6 = r3.c0(r4)     // Catch:{ all -> 0x00f7 }
            org.bouncycastle.asn1.y r6 = (org.bouncycastle.asn1.y) r6     // Catch:{ all -> 0x00f7 }
            r5[r4] = r6     // Catch:{ all -> 0x00f7 }
            int r4 = r4 + -1
            goto L_0x00a7
        L_0x00b4:
            r7.l(r5)     // Catch:{ all -> 0x00f7 }
            goto L_0x0043
        L_0x00b8:
            r2.close()     // Catch:{ all -> 0x013f }
            r0.close()
            return
        L_0x00bf:
            java.io.IOException r3 = new java.io.IOException     // Catch:{ all -> 0x00f7 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x00f7 }
            r4.<init>()     // Catch:{ all -> 0x00f7 }
            java.lang.String r5 = "Malformed SPNEGO token: tag "
            r4.append(r5)     // Catch:{ all -> 0x00f7 }
            int r5 = r8.n()     // Catch:{ all -> 0x00f7 }
            r4.append(r5)     // Catch:{ all -> 0x00f7 }
            r4.append(r1)     // Catch:{ all -> 0x00f7 }
            r4.append(r8)     // Catch:{ all -> 0x00f7 }
            java.lang.String r8 = r4.toString()     // Catch:{ all -> 0x00f7 }
            r3.<init>(r8)     // Catch:{ all -> 0x00f7 }
            throw r3     // Catch:{ all -> 0x00f7 }
        L_0x00e0:
            java.io.IOException r1 = new java.io.IOException     // Catch:{ all -> 0x00f7 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x00f7 }
            r3.<init>()     // Catch:{ all -> 0x00f7 }
            java.lang.String r4 = "Malformed SPNEGO token, OID "
            r3.append(r4)     // Catch:{ all -> 0x00f7 }
            r3.append(r8)     // Catch:{ all -> 0x00f7 }
            java.lang.String r8 = r3.toString()     // Catch:{ all -> 0x00f7 }
            r1.<init>(r8)     // Catch:{ all -> 0x00f7 }
            throw r1     // Catch:{ all -> 0x00f7 }
        L_0x00f7:
            r8 = move-exception
            throw r8     // Catch:{ all -> 0x00f9 }
        L_0x00f9:
            r1 = move-exception
            r2.close()     // Catch:{ all -> 0x00fe }
            goto L_0x0102
        L_0x00fe:
            r2 = move-exception
            r8.addSuppressed(r2)     // Catch:{ all -> 0x013f }
        L_0x0102:
            throw r1     // Catch:{ all -> 0x013f }
        L_0x0103:
            java.io.IOException r2 = new java.io.IOException     // Catch:{ all -> 0x013f }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x013f }
            r3.<init>()     // Catch:{ all -> 0x013f }
            java.lang.String r4 = "Malformed SPNEGO token "
            r3.append(r4)     // Catch:{ all -> 0x013f }
            r3.append(r8)     // Catch:{ all -> 0x013f }
            if (r8 == 0) goto L_0x0132
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x013f }
            r4.<init>()     // Catch:{ all -> 0x013f }
            r4.append(r1)     // Catch:{ all -> 0x013f }
            boolean r5 = r8.h0()     // Catch:{ all -> 0x013f }
            r4.append(r5)     // Catch:{ all -> 0x013f }
            r4.append(r1)     // Catch:{ all -> 0x013f }
            int r8 = r8.Z()     // Catch:{ all -> 0x013f }
            r4.append(r8)     // Catch:{ all -> 0x013f }
            java.lang.String r8 = r4.toString()     // Catch:{ all -> 0x013f }
            goto L_0x0134
        L_0x0132:
            java.lang.String r8 = ""
        L_0x0134:
            r3.append(r8)     // Catch:{ all -> 0x013f }
            java.lang.String r8 = r3.toString()     // Catch:{ all -> 0x013f }
            r2.<init>(r8)     // Catch:{ all -> 0x013f }
            throw r2     // Catch:{ all -> 0x013f }
        L_0x013f:
            r8 = move-exception
            throw r8     // Catch:{ all -> 0x0141 }
        L_0x0141:
            r1 = move-exception
            r0.close()     // Catch:{ all -> 0x0146 }
            goto L_0x014a
        L_0x0146:
            r0 = move-exception
            r8.addSuppressed(r0)
        L_0x014a:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.spnego.a.c(byte[]):void");
    }

    public byte[] f() {
        try {
            i iVar = new i();
            y[] i10 = i();
            if (i10 != null) {
                i iVar2 = new i();
                for (y a10 : i10) {
                    iVar2.a(a10);
                }
                iVar.a(new n2(true, 0, (h) new j2(iVar2)));
            }
            int h10 = h();
            if (h10 != 0) {
                iVar.a(new n2(true, 1, (h) new u1(h10)));
            }
            byte[] b10 = b();
            if (b10 != null) {
                iVar.a(new n2(true, 2, (h) new f2(b10)));
            }
            byte[] a11 = a();
            if (a11 != null) {
                iVar.a(new n2(true, 3, (h) new f2(a11)));
            }
            i iVar3 = new i();
            iVar3.a(f92110l);
            iVar3.a(new n2(true, 0, (h) new j2(iVar)));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            new h2(byteArrayOutputStream).x(new s1(0, iVar3));
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            throw new IllegalStateException(e10.getMessage());
        }
    }

    public boolean g(int i10) {
        return (h() & i10) == i10;
    }

    public int h() {
        return this.f92112d;
    }

    public y[] i() {
        return this.f92111c;
    }

    public void j(int i10, boolean z10) {
        int i11;
        if (z10) {
            i11 = i10 | h();
        } else {
            i11 = (i10 ^ -1) & h();
        }
        k(i11);
    }

    public void k(int i10) {
        this.f92112d = i10;
    }

    public void l(y[] yVarArr) {
        this.f92111c = yVarArr;
    }

    public String toString() {
        return String.format("NegTokenInit[flags=%d,mechs=%s,mic=%s]", new Object[]{Integer.valueOf(h()), Arrays.toString(i()), a() != null ? e.f(a(), 0, a().length) : null});
    }
}
