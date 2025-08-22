package org.bouncycastle.cms;

import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.asn1.y;
import org.bouncycastle.operator.n;

public class m0 extends p0 {
    private List G = new ArrayList();

    public m0() {
    }

    public m0(n nVar) {
        super(nVar);
    }

    public l0 m(r0 r0Var) throws CMSException {
        return n(r0Var, false);
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x008f  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00c3  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00cb  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00d4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public org.bouncycastle.cms.l0 n(org.bouncycastle.cms.r0 r12, boolean r13) throws org.bouncycastle.cms.CMSException {
        /*
            r11 = this;
            java.util.List r0 = r11.G
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x00fc
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            org.bouncycastle.asn1.i r1 = new org.bouncycastle.asn1.i
            r1.<init>()
            java.util.Map r2 = r11.f22158e
            r2.clear()
            java.util.List r2 = r11.f22156c
            java.util.Iterator r2 = r2.iterator()
        L_0x001d:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0036
            java.lang.Object r3 = r2.next()
            org.bouncycastle.cms.d2 r3 = (org.bouncycastle.cms.d2) r3
            org.bouncycastle.operator.n r4 = r11.f22159f
            org.bouncycastle.cms.t0.a(r0, r3, r4)
            org.bouncycastle.asn1.cms.v0 r3 = r3.v()
            r1.a(r3)
            goto L_0x001d
        L_0x0036:
            org.bouncycastle.asn1.y r2 = r12.getContentType()
            java.lang.Object r3 = r12.a()
            r4 = 0
            if (r3 == 0) goto L_0x0082
            if (r13 == 0) goto L_0x0049
            java.io.ByteArrayOutputStream r3 = new java.io.ByteArrayOutputStream
            r3.<init>()
            goto L_0x004a
        L_0x0049:
            r3 = r4
        L_0x004a:
            java.util.List r5 = r11.f22157d
            java.io.OutputStream r5 = org.bouncycastle.cms.t0.c(r5, r3)
            java.io.OutputStream r5 = org.bouncycastle.cms.t0.l(r5)
            r12.b(r5)     // Catch:{ IOException -> 0x0066 }
            r5.close()     // Catch:{ IOException -> 0x0066 }
            if (r13 == 0) goto L_0x0082
            org.bouncycastle.asn1.e1 r13 = new org.bouncycastle.asn1.e1
            byte[] r3 = r3.toByteArray()
            r13.<init>((byte[]) r3)
            goto L_0x0083
        L_0x0066:
            r12 = move-exception
            org.bouncycastle.cms.CMSException r13 = new org.bouncycastle.cms.CMSException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "data processing exception: "
            r0.append(r1)
            java.lang.String r1 = r12.getMessage()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r13.<init>(r0, r12)
            throw r13
        L_0x0082:
            r13 = r4
        L_0x0083:
            java.util.List r3 = r11.f22157d
            java.util.Iterator r3 = r3.iterator()
        L_0x0089:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L_0x00bb
            java.lang.Object r5 = r3.next()
            org.bouncycastle.cms.b2 r5 = (org.bouncycastle.cms.b2) r5
            org.bouncycastle.asn1.cms.v0 r6 = r5.a(r2)
            org.bouncycastle.asn1.x509.b r7 = r6.K()
            r0.add(r7)
            r1.a(r6)
            byte[] r5 = r5.e()
            if (r5 == 0) goto L_0x0089
            java.util.Map r7 = r11.f22158e
            org.bouncycastle.asn1.x509.b r6 = r6.K()
            org.bouncycastle.asn1.y r6 = r6.J()
            java.lang.String r6 = r6.d0()
            r7.put(r6, r5)
            goto L_0x0089
        L_0x00bb:
            java.util.List r3 = r11.f22154a
            int r3 = r3.size()
            if (r3 == 0) goto L_0x00cb
            java.util.List r3 = r11.f22154a
            org.bouncycastle.asn1.h0 r3 = org.bouncycastle.cms.t0.f(r3)
            r8 = r3
            goto L_0x00cc
        L_0x00cb:
            r8 = r4
        L_0x00cc:
            java.util.List r3 = r11.f22155b
            int r3 = r3.size()
            if (r3 == 0) goto L_0x00da
            java.util.List r3 = r11.f22155b
            org.bouncycastle.asn1.h0 r4 = org.bouncycastle.cms.t0.f(r3)
        L_0x00da:
            r9 = r4
            org.bouncycastle.asn1.cms.n r7 = new org.bouncycastle.asn1.cms.n
            r7.<init>(r2, r13)
            org.bouncycastle.asn1.cms.s0 r13 = new org.bouncycastle.asn1.cms.s0
            org.bouncycastle.asn1.h0 r6 = org.bouncycastle.cms.t0.d(r0)
            org.bouncycastle.asn1.l2 r10 = new org.bouncycastle.asn1.l2
            r10.<init>((org.bouncycastle.asn1.i) r1)
            r5 = r13
            r5.<init>(r6, r7, r8, r9, r10)
            org.bouncycastle.asn1.cms.n r0 = new org.bouncycastle.asn1.cms.n
            org.bouncycastle.asn1.y r1 = org.bouncycastle.asn1.cms.k.f95922u4
            r0.<init>(r1, r13)
            org.bouncycastle.cms.l0 r13 = new org.bouncycastle.cms.l0
            r13.<init>((org.bouncycastle.cms.d0) r12, (org.bouncycastle.asn1.cms.n) r0)
            return r13
        L_0x00fc:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "this method can only be used with SignerInfoGenerator"
            r12.<init>(r13)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cms.m0.n(org.bouncycastle.cms.r0, boolean):org.bouncycastle.cms.l0");
    }

    public e2 o(d2 d2Var) throws CMSException {
        return n(new e0((y) null, d2Var.n()), false).k();
    }
}
