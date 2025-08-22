package org.bouncycastle.pqc.crypto.lms;

import java.io.IOException;
import java.util.Arrays;
import org.bouncycastle.crypto.s;
import org.bouncycastle.util.g;

class k implements g {

    /* renamed from: a  reason: collision with root package name */
    private final LMOtsParameters f101474a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f101475b;

    /* renamed from: c  reason: collision with root package name */
    private final int f101476c;

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f101477d;

    public k(LMOtsParameters lMOtsParameters, byte[] bArr, int i10, byte[] bArr2) {
        this.f101474a = lMOtsParameters;
        this.f101475b = bArr;
        this.f101476c = i10;
        this.f101477d = bArr2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x004e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static org.bouncycastle.pqc.crypto.lms.k d(java.lang.Object r4) throws java.lang.Exception {
        /*
            boolean r0 = r4 instanceof org.bouncycastle.pqc.crypto.lms.k
            if (r0 == 0) goto L_0x0007
            org.bouncycastle.pqc.crypto.lms.k r4 = (org.bouncycastle.pqc.crypto.lms.k) r4
            return r4
        L_0x0007:
            boolean r0 = r4 instanceof java.io.DataInputStream
            if (r0 == 0) goto L_0x002f
            java.io.DataInputStream r4 = (java.io.DataInputStream) r4
            int r0 = r4.readInt()
            org.bouncycastle.pqc.crypto.lms.LMOtsParameters r0 = org.bouncycastle.pqc.crypto.lms.LMOtsParameters.f(r0)
            r1 = 16
            byte[] r1 = new byte[r1]
            r4.readFully(r1)
            int r2 = r4.readInt()
            int r3 = r0.d()
            byte[] r3 = new byte[r3]
            r4.readFully(r3)
            org.bouncycastle.pqc.crypto.lms.k r4 = new org.bouncycastle.pqc.crypto.lms.k
            r4.<init>(r0, r1, r2, r3)
            return r4
        L_0x002f:
            boolean r0 = r4 instanceof byte[]
            if (r0 == 0) goto L_0x0052
            r0 = 0
            java.io.DataInputStream r1 = new java.io.DataInputStream     // Catch:{ all -> 0x004b }
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch:{ all -> 0x004b }
            byte[] r4 = (byte[]) r4     // Catch:{ all -> 0x004b }
            r2.<init>(r4)     // Catch:{ all -> 0x004b }
            r1.<init>(r2)     // Catch:{ all -> 0x004b }
            org.bouncycastle.pqc.crypto.lms.k r4 = d(r1)     // Catch:{ all -> 0x0048 }
            r1.close()
            return r4
        L_0x0048:
            r4 = move-exception
            r0 = r1
            goto L_0x004c
        L_0x004b:
            r4 = move-exception
        L_0x004c:
            if (r0 == 0) goto L_0x0051
            r0.close()
        L_0x0051:
            throw r4
        L_0x0052:
            boolean r0 = r4 instanceof java.io.InputStream
            if (r0 == 0) goto L_0x0061
            java.io.InputStream r4 = (java.io.InputStream) r4
            byte[] r4 = dp.c.e(r4)
            org.bouncycastle.pqc.crypto.lms.k r4 = d(r4)
            return r4
        L_0x0061:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "cannot parse "
            r1.append(r2)
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.pqc.crypto.lms.k.d(java.lang.Object):org.bouncycastle.pqc.crypto.lms.k");
    }

    /* access modifiers changed from: package-private */
    public n a(l lVar) {
        s a10 = b.a(this.f101474a.b());
        a0.b(this.f101475b, a10);
        a0.e(this.f101476c, a10);
        a0.d(-32383, a10);
        a0.b(lVar.a(), a10);
        return new n(this, lVar, a10);
    }

    /* access modifiers changed from: package-private */
    public n b(w wVar) {
        s a10 = b.a(this.f101474a.b());
        a0.b(this.f101475b, a10);
        a0.e(this.f101476c, a10);
        a0.d(-32383, a10);
        a0.b(wVar.b().a(), a10);
        return new n(this, wVar, a10);
    }

    public byte[] c() {
        return this.f101475b;
    }

    public byte[] e() {
        return this.f101477d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        k kVar = (k) obj;
        if (this.f101476c != kVar.f101476c) {
            return false;
        }
        LMOtsParameters lMOtsParameters = this.f101474a;
        if (lMOtsParameters == null ? kVar.f101474a != null : !lMOtsParameters.equals(kVar.f101474a)) {
            return false;
        }
        if (!Arrays.equals(this.f101475b, kVar.f101475b)) {
            return false;
        }
        return Arrays.equals(this.f101477d, kVar.f101477d);
    }

    public LMOtsParameters f() {
        return this.f101474a;
    }

    public int g() {
        return this.f101476c;
    }

    public byte[] getEncoded() throws IOException {
        return a.i().m(this.f101474a.h()).d(this.f101475b).m(this.f101476c).d(this.f101477d).b();
    }

    public int hashCode() {
        LMOtsParameters lMOtsParameters = this.f101474a;
        return ((((((lMOtsParameters != null ? lMOtsParameters.hashCode() : 0) * 31) + Arrays.hashCode(this.f101475b)) * 31) + this.f101476c) * 31) + Arrays.hashCode(this.f101477d);
    }
}
