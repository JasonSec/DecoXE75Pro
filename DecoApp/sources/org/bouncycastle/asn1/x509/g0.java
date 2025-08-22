package org.bouncycastle.asn1.x509;

import java.util.Enumeration;
import java.util.Vector;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.r0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;

public class g0 extends w {

    /* renamed from: d  reason: collision with root package name */
    public static final int f97298d = 1;

    /* renamed from: e  reason: collision with root package name */
    public static final int f97299e = 2;

    /* renamed from: f  reason: collision with root package name */
    public static final int f97300f = 3;

    /* renamed from: a  reason: collision with root package name */
    c0 f97301a = null;

    /* renamed from: b  reason: collision with root package name */
    Vector f97302b = new Vector();

    /* renamed from: c  reason: collision with root package name */
    int f97303c = -1;

    /* JADX WARNING: Removed duplicated region for block: B:32:0x0088  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0040  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private g0(org.bouncycastle.asn1.f0 r6) {
        /*
            r5 = this;
            r5.<init>()
            r0 = 0
            r5.f97301a = r0
            java.util.Vector r0 = new java.util.Vector
            r0.<init>()
            r5.f97302b = r0
            r0 = -1
            r5.f97303c = r0
            r0 = 0
            org.bouncycastle.asn1.h r1 = r6.c0(r0)
            boolean r1 = r1 instanceof org.bouncycastle.asn1.n0
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x0029
            org.bouncycastle.asn1.h r1 = r6.c0(r0)
            org.bouncycastle.asn1.n0 r1 = (org.bouncycastle.asn1.n0) r1
            org.bouncycastle.asn1.x509.c0 r0 = org.bouncycastle.asn1.x509.c0.Q(r1, r0)
        L_0x0025:
            r5.f97301a = r0
            r0 = r3
            goto L_0x0038
        L_0x0029:
            int r1 = r6.size()
            if (r1 != r2) goto L_0x0038
            org.bouncycastle.asn1.h r0 = r6.c0(r0)
            org.bouncycastle.asn1.x509.c0 r0 = org.bouncycastle.asn1.x509.c0.L(r0)
            goto L_0x0025
        L_0x0038:
            org.bouncycastle.asn1.h r1 = r6.c0(r0)
            boolean r1 = r1 instanceof org.bouncycastle.asn1.f0
            if (r1 == 0) goto L_0x0088
            org.bouncycastle.asn1.h r6 = r6.c0(r0)
            org.bouncycastle.asn1.f0 r6 = (org.bouncycastle.asn1.f0) r6
            java.util.Enumeration r6 = r6.d0()
        L_0x004a:
            boolean r0 = r6.hasMoreElements()
            if (r0 == 0) goto L_0x0087
            java.lang.Object r0 = r6.nextElement()
            org.bouncycastle.asn1.c0 r0 = (org.bouncycastle.asn1.c0) r0
            boolean r1 = r0 instanceof org.bouncycastle.asn1.y
            if (r1 == 0) goto L_0x005c
            r1 = r2
            goto L_0x0067
        L_0x005c:
            boolean r1 = r0 instanceof org.bouncycastle.asn1.r0
            if (r1 == 0) goto L_0x0062
            r1 = 3
            goto L_0x0067
        L_0x0062:
            boolean r1 = r0 instanceof org.bouncycastle.asn1.f2
            if (r1 == 0) goto L_0x007f
            r1 = r3
        L_0x0067:
            int r4 = r5.f97303c
            if (r4 >= 0) goto L_0x006d
            r5.f97303c = r1
        L_0x006d:
            int r4 = r5.f97303c
            if (r1 != r4) goto L_0x0077
            java.util.Vector r1 = r5.f97302b
            r1.addElement(r0)
            goto L_0x004a
        L_0x0077:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Mix of value types in IetfAttrSyntax"
            r6.<init>(r0)
            throw r6
        L_0x007f:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Bad value type encoding IetfAttrSyntax"
            r6.<init>(r0)
            throw r6
        L_0x0087:
            return
        L_0x0088:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Non-IetfAttrSyntax encoding"
            r6.<init>(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.asn1.x509.g0.<init>(org.bouncycastle.asn1.f0):void");
    }

    public static g0 J(Object obj) {
        if (obj instanceof g0) {
            return (g0) obj;
        }
        if (obj != null) {
            return new g0(f0.a0(obj));
        }
        return null;
    }

    public c0 K() {
        return this.f97301a;
    }

    public int L() {
        return this.f97303c;
    }

    public Object[] Q() {
        int i10 = 0;
        if (L() == 1) {
            int size = this.f97302b.size();
            z[] zVarArr = new z[size];
            while (i10 != size) {
                zVarArr[i10] = (z) this.f97302b.elementAt(i10);
                i10++;
            }
            return zVarArr;
        } else if (L() == 2) {
            int size2 = this.f97302b.size();
            y[] yVarArr = new y[size2];
            while (i10 != size2) {
                yVarArr[i10] = (y) this.f97302b.elementAt(i10);
                i10++;
            }
            return yVarArr;
        } else {
            int size3 = this.f97302b.size();
            r0[] r0VarArr = new r0[size3];
            while (i10 != size3) {
                r0VarArr[i10] = (r0) this.f97302b.elementAt(i10);
                i10++;
            }
            return r0VarArr;
        }
    }

    public c0 o() {
        i iVar = new i(2);
        c0 c0Var = this.f97301a;
        if (c0Var != null) {
            iVar.a(new n2(0, c0Var));
        }
        i iVar2 = new i(this.f97302b.size());
        Enumeration elements = this.f97302b.elements();
        while (elements.hasMoreElements()) {
            iVar2.a((h) elements.nextElement());
        }
        iVar.a(new j2(iVar2));
        return new j2(iVar);
    }
}
