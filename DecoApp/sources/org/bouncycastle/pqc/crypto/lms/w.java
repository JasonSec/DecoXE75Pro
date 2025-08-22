package org.bouncycastle.pqc.crypto.lms;

import java.io.IOException;
import java.util.Arrays;
import org.bouncycastle.util.g;

class w implements g {

    /* renamed from: a  reason: collision with root package name */
    private final int f101512a;

    /* renamed from: b  reason: collision with root package name */
    private final l f101513b;

    /* renamed from: c  reason: collision with root package name */
    private final LMSigParameters f101514c;

    /* renamed from: d  reason: collision with root package name */
    private final byte[][] f101515d;

    public w(int i10, l lVar, LMSigParameters lMSigParameters, byte[][] bArr) {
        this.f101512a = i10;
        this.f101513b = lVar;
        this.f101514c = lMSigParameters;
        this.f101515d = bArr;
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x005a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static org.bouncycastle.pqc.crypto.lms.w a(java.lang.Object r7) throws java.io.IOException {
        /*
            boolean r0 = r7 instanceof org.bouncycastle.pqc.crypto.lms.w
            if (r0 == 0) goto L_0x0007
            org.bouncycastle.pqc.crypto.lms.w r7 = (org.bouncycastle.pqc.crypto.lms.w) r7
            return r7
        L_0x0007:
            boolean r0 = r7 instanceof java.io.DataInputStream
            if (r0 == 0) goto L_0x003b
            r0 = r7
            java.io.DataInputStream r0 = (java.io.DataInputStream) r0
            int r1 = r0.readInt()
            org.bouncycastle.pqc.crypto.lms.l r7 = org.bouncycastle.pqc.crypto.lms.l.b(r7)
            int r2 = r0.readInt()
            org.bouncycastle.pqc.crypto.lms.LMSigParameters r2 = org.bouncycastle.pqc.crypto.lms.LMSigParameters.e(r2)
            int r3 = r2.c()
            byte[][] r4 = new byte[r3][]
            r5 = 0
        L_0x0025:
            if (r5 >= r3) goto L_0x0035
            int r6 = r2.d()
            byte[] r6 = new byte[r6]
            r4[r5] = r6
            r0.readFully(r6)
            int r5 = r5 + 1
            goto L_0x0025
        L_0x0035:
            org.bouncycastle.pqc.crypto.lms.w r0 = new org.bouncycastle.pqc.crypto.lms.w
            r0.<init>(r1, r7, r2, r4)
            return r0
        L_0x003b:
            boolean r0 = r7 instanceof byte[]
            if (r0 == 0) goto L_0x005e
            r0 = 0
            java.io.DataInputStream r1 = new java.io.DataInputStream     // Catch:{ all -> 0x0057 }
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch:{ all -> 0x0057 }
            byte[] r7 = (byte[]) r7     // Catch:{ all -> 0x0057 }
            r2.<init>(r7)     // Catch:{ all -> 0x0057 }
            r1.<init>(r2)     // Catch:{ all -> 0x0057 }
            org.bouncycastle.pqc.crypto.lms.w r7 = a(r1)     // Catch:{ all -> 0x0054 }
            r1.close()
            return r7
        L_0x0054:
            r7 = move-exception
            r0 = r1
            goto L_0x0058
        L_0x0057:
            r7 = move-exception
        L_0x0058:
            if (r0 == 0) goto L_0x005d
            r0.close()
        L_0x005d:
            throw r7
        L_0x005e:
            boolean r0 = r7 instanceof java.io.InputStream
            if (r0 == 0) goto L_0x006d
            java.io.InputStream r7 = (java.io.InputStream) r7
            byte[] r7 = dp.c.e(r7)
            org.bouncycastle.pqc.crypto.lms.w r7 = a(r7)
            return r7
        L_0x006d:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "cannot parse "
            r1.append(r2)
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            r0.<init>(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.pqc.crypto.lms.w.a(java.lang.Object):org.bouncycastle.pqc.crypto.lms.w");
    }

    public l b() {
        return this.f101513b;
    }

    public LMSigParameters c() {
        return this.f101514c;
    }

    public int d() {
        return this.f101512a;
    }

    public byte[][] e() {
        return this.f101515d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        w wVar = (w) obj;
        if (this.f101512a != wVar.f101512a) {
            return false;
        }
        l lVar = this.f101513b;
        if (lVar == null ? wVar.f101513b != null : !lVar.equals(wVar.f101513b)) {
            return false;
        }
        LMSigParameters lMSigParameters = this.f101514c;
        if (lMSigParameters == null ? wVar.f101514c == null : lMSigParameters.equals(wVar.f101514c)) {
            return Arrays.deepEquals(this.f101515d, wVar.f101515d);
        }
        return false;
    }

    public byte[] getEncoded() throws IOException {
        return a.i().m(this.f101512a).d(this.f101513b.getEncoded()).m(this.f101514c.f()).g(this.f101515d).b();
    }

    public int hashCode() {
        int i10 = this.f101512a * 31;
        l lVar = this.f101513b;
        int i11 = 0;
        int hashCode = (i10 + (lVar != null ? lVar.hashCode() : 0)) * 31;
        LMSigParameters lMSigParameters = this.f101514c;
        if (lMSigParameters != null) {
            i11 = lMSigParameters.hashCode();
        }
        return ((hashCode + i11) * 31) + Arrays.deepHashCode(this.f101515d);
    }
}
