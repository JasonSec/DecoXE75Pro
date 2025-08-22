package org.bouncycastle.pqc.crypto.lms;

import java.io.IOException;

public class g extends s implements p {

    /* renamed from: b  reason: collision with root package name */
    private final int f101463b;

    /* renamed from: c  reason: collision with root package name */
    private final v f101464c;

    public g(int i10, v vVar) {
        super(false);
        this.f101463b = i10;
        this.f101464c = vVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x003b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static org.bouncycastle.pqc.crypto.lms.g f(java.lang.Object r3) throws java.io.IOException {
        /*
            boolean r0 = r3 instanceof org.bouncycastle.pqc.crypto.lms.g
            if (r0 == 0) goto L_0x0007
            org.bouncycastle.pqc.crypto.lms.g r3 = (org.bouncycastle.pqc.crypto.lms.g) r3
            return r3
        L_0x0007:
            boolean r0 = r3 instanceof java.io.DataInputStream
            if (r0 == 0) goto L_0x001c
            r0 = r3
            java.io.DataInputStream r0 = (java.io.DataInputStream) r0
            int r0 = r0.readInt()
            org.bouncycastle.pqc.crypto.lms.v r3 = org.bouncycastle.pqc.crypto.lms.v.h(r3)
            org.bouncycastle.pqc.crypto.lms.g r1 = new org.bouncycastle.pqc.crypto.lms.g
            r1.<init>(r0, r3)
            return r1
        L_0x001c:
            boolean r0 = r3 instanceof byte[]
            if (r0 == 0) goto L_0x003f
            r0 = 0
            java.io.DataInputStream r1 = new java.io.DataInputStream     // Catch:{ all -> 0x0038 }
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch:{ all -> 0x0038 }
            byte[] r3 = (byte[]) r3     // Catch:{ all -> 0x0038 }
            r2.<init>(r3)     // Catch:{ all -> 0x0038 }
            r1.<init>(r2)     // Catch:{ all -> 0x0038 }
            org.bouncycastle.pqc.crypto.lms.g r3 = f(r1)     // Catch:{ all -> 0x0035 }
            r1.close()
            return r3
        L_0x0035:
            r3 = move-exception
            r0 = r1
            goto L_0x0039
        L_0x0038:
            r3 = move-exception
        L_0x0039:
            if (r0 == 0) goto L_0x003e
            r0.close()
        L_0x003e:
            throw r3
        L_0x003f:
            boolean r0 = r3 instanceof java.io.InputStream
            if (r0 == 0) goto L_0x004e
            java.io.InputStream r3 = (java.io.InputStream) r3
            byte[] r3 = dp.c.e(r3)
            org.bouncycastle.pqc.crypto.lms.g r3 = f(r3)
            return r3
        L_0x004e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "cannot parse "
            r1.append(r2)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.pqc.crypto.lms.g.f(java.lang.Object):org.bouncycastle.pqc.crypto.lms.g");
    }

    public n c(byte[] bArr) {
        try {
            h a10 = h.a(bArr, g());
            x[] c10 = a10.c();
            return c10[c10.length - 1].a().f(a10.b()).n(c10);
        } catch (IOException e10) {
            throw new IllegalStateException("cannot parse signature: " + e10.getMessage());
        }
    }

    public boolean d(n nVar) {
        x[] m10 = nVar.m();
        if (m10.length != g() - 1) {
            return false;
        }
        v h10 = h();
        boolean z10 = false;
        for (int i10 = 0; i10 < m10.length; i10++) {
            if (!m.e(h10, m10[i10].b(), m10[i10].a().r())) {
                z10 = true;
            }
            h10 = m10[i10].a();
        }
        return h10.d(nVar) & (!z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        g gVar = (g) obj;
        if (this.f101463b != gVar.f101463b) {
            return false;
        }
        return this.f101464c.equals(gVar.f101464c);
    }

    public int g() {
        return this.f101463b;
    }

    public byte[] getEncoded() throws IOException {
        return a.i().m(this.f101463b).d(this.f101464c.getEncoded()).b();
    }

    public v h() {
        return this.f101464c;
    }

    public int hashCode() {
        return (this.f101463b * 31) + this.f101464c.hashCode();
    }
}
