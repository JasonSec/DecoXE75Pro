package org.bouncycastle.asn1.esf;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.e;
import org.bouncycastle.asn1.x509.f;

public class x extends w {

    /* renamed from: a  reason: collision with root package name */
    private Object[] f96320a;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private x(org.bouncycastle.asn1.f0 r8) {
        /*
            r7 = this;
            r7.<init>()
            int r0 = r8.size()
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r7.f96320a = r0
            java.util.Enumeration r8 = r8.d0()
            r0 = 0
            r1 = r0
        L_0x0011:
            boolean r2 = r8.hasMoreElements()
            if (r2 == 0) goto L_0x0075
            java.lang.Object r2 = r8.nextElement()
            org.bouncycastle.asn1.n0 r2 = org.bouncycastle.asn1.n0.k0(r2)
            int r3 = r2.n()
            r4 = 1
            if (r3 != 0) goto L_0x0045
            org.bouncycastle.asn1.f0 r2 = org.bouncycastle.asn1.f0.b0(r2, r4)
            int r3 = r2.size()
            org.bouncycastle.asn1.x509.e[] r4 = new org.bouncycastle.asn1.x509.e[r3]
            r5 = r0
        L_0x0031:
            if (r5 == r3) goto L_0x0040
            org.bouncycastle.asn1.h r6 = r2.c0(r5)
            org.bouncycastle.asn1.x509.e r6 = org.bouncycastle.asn1.x509.e.Q(r6)
            r4[r5] = r6
            int r5 = r5 + 1
            goto L_0x0031
        L_0x0040:
            java.lang.Object[] r2 = r7.f96320a
            r2[r1] = r4
            goto L_0x0057
        L_0x0045:
            int r3 = r2.n()
            if (r3 != r4) goto L_0x005a
            java.lang.Object[] r3 = r7.f96320a
            org.bouncycastle.asn1.f0 r2 = org.bouncycastle.asn1.f0.b0(r2, r4)
            org.bouncycastle.asn1.x509.f r2 = org.bouncycastle.asn1.x509.f.K(r2)
            r3[r1] = r2
        L_0x0057:
            int r1 = r1 + 1
            goto L_0x0011
        L_0x005a:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "illegal tag: "
            r0.append(r1)
            int r1 = r2.n()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r8.<init>(r0)
            throw r8
        L_0x0075:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.asn1.esf.x.<init>(org.bouncycastle.asn1.f0):void");
    }

    public x(f fVar) {
        Object[] objArr = new Object[1];
        this.f96320a = objArr;
        objArr[0] = fVar;
    }

    public x(e[] eVarArr) {
        Object[] objArr = new Object[1];
        this.f96320a = objArr;
        objArr[0] = eVarArr;
    }

    public static x J(Object obj) {
        if (obj instanceof x) {
            return (x) obj;
        }
        if (obj != null) {
            return new x(f0.a0(obj));
        }
        return null;
    }

    public Object[] K() {
        Object[] objArr = this.f96320a;
        int length = objArr.length;
        Object[] objArr2 = new Object[length];
        System.arraycopy(objArr, 0, objArr2, 0, length);
        return objArr2;
    }

    public c0 o() {
        i iVar = new i(this.f96320a.length);
        int i10 = 0;
        while (true) {
            Object[] objArr = this.f96320a;
            if (i10 == objArr.length) {
                return new j2(iVar);
            }
            Object obj = objArr[i10];
            if (obj instanceof e[]) {
                iVar.a(new n2(0, new j2((h[]) (e[]) this.f96320a[i10])));
            } else {
                iVar.a(new n2(1, (f) obj));
            }
            i10++;
        }
    }
}
