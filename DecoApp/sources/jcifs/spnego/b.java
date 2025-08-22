package jcifs.spnego;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.k;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.y;

public class b extends d {

    /* renamed from: e  reason: collision with root package name */
    public static final int f92113e = -1;

    /* renamed from: f  reason: collision with root package name */
    public static final int f92114f = 0;

    /* renamed from: g  reason: collision with root package name */
    public static final int f92115g = 1;

    /* renamed from: h  reason: collision with root package name */
    public static final int f92116h = 2;

    /* renamed from: i  reason: collision with root package name */
    public static final int f92117i = 3;

    /* renamed from: c  reason: collision with root package name */
    private y f92118c;

    /* renamed from: d  reason: collision with root package name */
    private int f92119d = -1;

    public b() {
    }

    public b(int i10, y yVar, byte[] bArr, byte[] bArr2) {
        j(i10);
        i(yVar);
        e(bArr);
        d(bArr2);
    }

    public b(byte[] bArr) throws IOException {
        c(bArr);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x006c, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0071, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0072, code lost:
        r6.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0075, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void c(byte[] r6) throws java.io.IOException {
        /*
            r5 = this;
            org.bouncycastle.asn1.s r0 = new org.bouncycastle.asn1.s
            r0.<init>((byte[]) r6)
            org.bouncycastle.asn1.c0 r6 = r0.r()     // Catch:{ all -> 0x006a }
            org.bouncycastle.asn1.n0 r6 = (org.bouncycastle.asn1.n0) r6     // Catch:{ all -> 0x006a }
            r1 = 1
            org.bouncycastle.asn1.f0 r6 = org.bouncycastle.asn1.f0.b0(r6, r1)     // Catch:{ all -> 0x006a }
            java.util.Enumeration r6 = r6.d0()     // Catch:{ all -> 0x006a }
        L_0x0014:
            boolean r2 = r6.hasMoreElements()     // Catch:{ all -> 0x006a }
            if (r2 == 0) goto L_0x0066
            java.lang.Object r2 = r6.nextElement()     // Catch:{ all -> 0x006a }
            org.bouncycastle.asn1.n0 r2 = (org.bouncycastle.asn1.n0) r2     // Catch:{ all -> 0x006a }
            int r3 = r2.n()     // Catch:{ all -> 0x006a }
            if (r3 == 0) goto L_0x0056
            if (r3 == r1) goto L_0x004e
            r4 = 2
            if (r3 == r4) goto L_0x0042
            r4 = 3
            if (r3 != r4) goto L_0x003a
            org.bouncycastle.asn1.z r2 = org.bouncycastle.asn1.z.a0(r2, r1)     // Catch:{ all -> 0x006a }
            byte[] r2 = r2.b0()     // Catch:{ all -> 0x006a }
            r5.d(r2)     // Catch:{ all -> 0x006a }
            goto L_0x0014
        L_0x003a:
            java.io.IOException r6 = new java.io.IOException     // Catch:{ all -> 0x006a }
            java.lang.String r1 = "Malformed token field."
            r6.<init>(r1)     // Catch:{ all -> 0x006a }
            throw r6     // Catch:{ all -> 0x006a }
        L_0x0042:
            org.bouncycastle.asn1.z r2 = org.bouncycastle.asn1.z.a0(r2, r1)     // Catch:{ all -> 0x006a }
            byte[] r2 = r2.b0()     // Catch:{ all -> 0x006a }
            r5.e(r2)     // Catch:{ all -> 0x006a }
            goto L_0x0014
        L_0x004e:
            org.bouncycastle.asn1.y r2 = org.bouncycastle.asn1.y.f0(r2, r1)     // Catch:{ all -> 0x006a }
            r5.i(r2)     // Catch:{ all -> 0x006a }
            goto L_0x0014
        L_0x0056:
            org.bouncycastle.asn1.k r2 = org.bouncycastle.asn1.k.a0(r2, r1)     // Catch:{ all -> 0x006a }
            java.math.BigInteger r2 = r2.b0()     // Catch:{ all -> 0x006a }
            int r2 = r2.intValue()     // Catch:{ all -> 0x006a }
            r5.j(r2)     // Catch:{ all -> 0x006a }
            goto L_0x0014
        L_0x0066:
            r0.close()
            return
        L_0x006a:
            r6 = move-exception
            throw r6     // Catch:{ all -> 0x006c }
        L_0x006c:
            r1 = move-exception
            r0.close()     // Catch:{ all -> 0x0071 }
            goto L_0x0075
        L_0x0071:
            r0 = move-exception
            r6.addSuppressed(r0)
        L_0x0075:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.spnego.b.c(byte[]):void");
    }

    public byte[] f() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            h2 h2Var = new h2(byteArrayOutputStream);
            i iVar = new i();
            int h10 = h();
            if (h10 != -1) {
                iVar.a(new n2(true, 0, (h) new k(h10)));
            }
            y g10 = g();
            if (g10 != null) {
                iVar.a(new n2(true, 1, (h) g10));
            }
            byte[] b10 = b();
            if (b10 != null) {
                iVar.a(new n2(true, 2, (h) new f2(b10)));
            }
            byte[] a10 = a();
            if (a10 != null) {
                iVar.a(new n2(true, 3, (h) new f2(a10)));
            }
            h2Var.x(new n2(true, 1, (h) new j2(iVar)));
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            throw new IllegalStateException(e10.getMessage());
        }
    }

    public y g() {
        return this.f92118c;
    }

    public int h() {
        return this.f92119d;
    }

    public void i(y yVar) {
        this.f92118c = yVar;
    }

    public void j(int i10) {
        this.f92119d = i10;
    }
}
