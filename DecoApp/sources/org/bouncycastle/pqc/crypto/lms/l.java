package org.bouncycastle.pqc.crypto.lms;

import java.io.IOException;
import java.util.Arrays;
import org.bouncycastle.util.g;

class l implements g {

    /* renamed from: a  reason: collision with root package name */
    private final LMOtsParameters f101478a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f101479b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f101480c;

    public l(LMOtsParameters lMOtsParameters, byte[] bArr, byte[] bArr2) {
        this.f101478a = lMOtsParameters;
        this.f101479b = bArr;
        this.f101480c = bArr2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0051  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static org.bouncycastle.pqc.crypto.lms.l b(java.lang.Object r4) throws java.io.IOException {
        /*
            boolean r0 = r4 instanceof org.bouncycastle.pqc.crypto.lms.l
            if (r0 == 0) goto L_0x0007
            org.bouncycastle.pqc.crypto.lms.l r4 = (org.bouncycastle.pqc.crypto.lms.l) r4
            return r4
        L_0x0007:
            boolean r0 = r4 instanceof java.io.DataInputStream
            if (r0 == 0) goto L_0x0032
            java.io.DataInputStream r4 = (java.io.DataInputStream) r4
            int r0 = r4.readInt()
            org.bouncycastle.pqc.crypto.lms.LMOtsParameters r0 = org.bouncycastle.pqc.crypto.lms.LMOtsParameters.f(r0)
            int r1 = r0.d()
            byte[] r1 = new byte[r1]
            r4.readFully(r1)
            int r2 = r0.e()
            int r3 = r0.d()
            int r2 = r2 * r3
            byte[] r2 = new byte[r2]
            r4.readFully(r2)
            org.bouncycastle.pqc.crypto.lms.l r4 = new org.bouncycastle.pqc.crypto.lms.l
            r4.<init>(r0, r1, r2)
            return r4
        L_0x0032:
            boolean r0 = r4 instanceof byte[]
            if (r0 == 0) goto L_0x0055
            r0 = 0
            java.io.DataInputStream r1 = new java.io.DataInputStream     // Catch:{ all -> 0x004e }
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch:{ all -> 0x004e }
            byte[] r4 = (byte[]) r4     // Catch:{ all -> 0x004e }
            r2.<init>(r4)     // Catch:{ all -> 0x004e }
            r1.<init>(r2)     // Catch:{ all -> 0x004e }
            org.bouncycastle.pqc.crypto.lms.l r4 = b(r1)     // Catch:{ all -> 0x004b }
            r1.close()
            return r4
        L_0x004b:
            r4 = move-exception
            r0 = r1
            goto L_0x004f
        L_0x004e:
            r4 = move-exception
        L_0x004f:
            if (r0 == 0) goto L_0x0054
            r0.close()
        L_0x0054:
            throw r4
        L_0x0055:
            boolean r0 = r4 instanceof java.io.InputStream
            if (r0 == 0) goto L_0x0064
            java.io.InputStream r4 = (java.io.InputStream) r4
            byte[] r4 = dp.c.e(r4)
            org.bouncycastle.pqc.crypto.lms.l r4 = b(r4)
            return r4
        L_0x0064:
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
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.pqc.crypto.lms.l.b(java.lang.Object):org.bouncycastle.pqc.crypto.lms.l");
    }

    public byte[] a() {
        return this.f101479b;
    }

    public LMOtsParameters c() {
        return this.f101478a;
    }

    public byte[] d() {
        return this.f101480c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        l lVar = (l) obj;
        LMOtsParameters lMOtsParameters = this.f101478a;
        if (lMOtsParameters == null ? lVar.f101478a != null : !lMOtsParameters.equals(lVar.f101478a)) {
            return false;
        }
        if (!Arrays.equals(this.f101479b, lVar.f101479b)) {
            return false;
        }
        return Arrays.equals(this.f101480c, lVar.f101480c);
    }

    public byte[] getEncoded() throws IOException {
        return a.i().m(this.f101478a.h()).d(this.f101479b).d(this.f101480c).b();
    }

    public int hashCode() {
        LMOtsParameters lMOtsParameters = this.f101478a;
        return ((((lMOtsParameters != null ? lMOtsParameters.hashCode() : 0) * 31) + Arrays.hashCode(this.f101479b)) * 31) + Arrays.hashCode(this.f101480c);
    }
}
