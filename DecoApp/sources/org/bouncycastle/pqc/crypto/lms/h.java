package org.bouncycastle.pqc.crypto.lms;

import java.io.IOException;
import java.util.Arrays;
import org.bouncycastle.util.g;

public class h implements g {

    /* renamed from: a  reason: collision with root package name */
    private final int f101465a;

    /* renamed from: b  reason: collision with root package name */
    private final x[] f101466b;

    /* renamed from: c  reason: collision with root package name */
    private final w f101467c;

    public h(int i10, x[] xVarArr, w wVar) {
        this.f101465a = i10;
        this.f101466b = xVarArr;
        this.f101467c = wVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x0060  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static org.bouncycastle.pqc.crypto.lms.h a(java.lang.Object r5, int r6) throws java.io.IOException {
        /*
            boolean r0 = r5 instanceof org.bouncycastle.pqc.crypto.lms.h
            if (r0 == 0) goto L_0x0007
            org.bouncycastle.pqc.crypto.lms.h r5 = (org.bouncycastle.pqc.crypto.lms.h) r5
            return r5
        L_0x0007:
            boolean r0 = r5 instanceof java.io.DataInputStream
            if (r0 == 0) goto L_0x0041
            r0 = r5
            java.io.DataInputStream r0 = (java.io.DataInputStream) r0
            int r0 = r0.readInt()
            int r6 = r6 + -1
            if (r0 != r6) goto L_0x0039
            org.bouncycastle.pqc.crypto.lms.x[] r6 = new org.bouncycastle.pqc.crypto.lms.x[r0]
            if (r0 == 0) goto L_0x002f
            r1 = 0
        L_0x001b:
            if (r1 >= r0) goto L_0x002f
            org.bouncycastle.pqc.crypto.lms.x r2 = new org.bouncycastle.pqc.crypto.lms.x
            org.bouncycastle.pqc.crypto.lms.w r3 = org.bouncycastle.pqc.crypto.lms.w.a(r5)
            org.bouncycastle.pqc.crypto.lms.v r4 = org.bouncycastle.pqc.crypto.lms.v.h(r5)
            r2.<init>(r3, r4)
            r6[r1] = r2
            int r1 = r1 + 1
            goto L_0x001b
        L_0x002f:
            org.bouncycastle.pqc.crypto.lms.w r5 = org.bouncycastle.pqc.crypto.lms.w.a(r5)
            org.bouncycastle.pqc.crypto.lms.h r1 = new org.bouncycastle.pqc.crypto.lms.h
            r1.<init>(r0, r6, r5)
            return r1
        L_0x0039:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "nspk exceeded maxNspk"
            r5.<init>(r6)
            throw r5
        L_0x0041:
            boolean r0 = r5 instanceof byte[]
            if (r0 == 0) goto L_0x0064
            r0 = 0
            java.io.DataInputStream r1 = new java.io.DataInputStream     // Catch:{ all -> 0x005d }
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch:{ all -> 0x005d }
            byte[] r5 = (byte[]) r5     // Catch:{ all -> 0x005d }
            r2.<init>(r5)     // Catch:{ all -> 0x005d }
            r1.<init>(r2)     // Catch:{ all -> 0x005d }
            org.bouncycastle.pqc.crypto.lms.h r5 = a(r1, r6)     // Catch:{ all -> 0x005a }
            r1.close()
            return r5
        L_0x005a:
            r5 = move-exception
            r0 = r1
            goto L_0x005e
        L_0x005d:
            r5 = move-exception
        L_0x005e:
            if (r0 == 0) goto L_0x0063
            r0.close()
        L_0x0063:
            throw r5
        L_0x0064:
            boolean r0 = r5 instanceof java.io.InputStream
            if (r0 == 0) goto L_0x0073
            java.io.InputStream r5 = (java.io.InputStream) r5
            byte[] r5 = dp.c.e(r5)
            org.bouncycastle.pqc.crypto.lms.h r5 = a(r5, r6)
            return r5
        L_0x0073:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "cannot parse "
            r0.append(r1)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r6.<init>(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.pqc.crypto.lms.h.a(java.lang.Object, int):org.bouncycastle.pqc.crypto.lms.h");
    }

    public w b() {
        return this.f101467c;
    }

    public x[] c() {
        return this.f101466b;
    }

    public int d() {
        return this.f101465a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f101465a != hVar.f101465a || this.f101466b.length != hVar.f101466b.length) {
            return false;
        }
        int i10 = 0;
        while (true) {
            x[] xVarArr = this.f101466b;
            if (i10 >= xVarArr.length) {
                w wVar = this.f101467c;
                w wVar2 = hVar.f101467c;
                return wVar != null ? wVar.equals(wVar2) : wVar2 == null;
            } else if (!xVarArr[i10].equals(hVar.f101466b[i10])) {
                return false;
            } else {
                i10++;
            }
        }
    }

    public byte[] getEncoded() throws IOException {
        a i10 = a.i();
        i10.m(this.f101465a);
        x[] xVarArr = this.f101466b;
        if (xVarArr != null) {
            for (x c10 : xVarArr) {
                i10.c(c10);
            }
        }
        i10.c(this.f101467c);
        return i10.b();
    }

    public int hashCode() {
        int hashCode = ((this.f101465a * 31) + Arrays.hashCode(this.f101466b)) * 31;
        w wVar = this.f101467c;
        return hashCode + (wVar != null ? wVar.hashCode() : 0);
    }
}
