package org.bouncycastle.crypto.util;

import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.z;
import org.bouncycastle.crypto.params.c;

public class l {
    public static c a(InputStream inputStream) throws IOException {
        return b(u.K(new s(inputStream).r()));
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [org.bouncycastle.crypto.params.g0] */
    /* JADX WARNING: type inference failed for: r1v3 */
    /* JADX WARNING: type inference failed for: r3v4, types: [org.bouncycastle.crypto.params.h0] */
    /* JADX WARNING: type inference failed for: r3v5, types: [org.bouncycastle.crypto.params.h0] */
    /* JADX WARNING: type inference failed for: r1v7, types: [org.bouncycastle.crypto.params.h0] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static org.bouncycastle.crypto.params.c b(org.bouncycastle.asn1.pkcs.u r10) throws java.io.IOException {
        /*
            org.bouncycastle.asn1.x509.b r0 = r10.S()
            org.bouncycastle.asn1.y r1 = r0.J()
            org.bouncycastle.asn1.y r2 = org.bouncycastle.asn1.pkcs.s.Z4
            boolean r2 = r1.T(r2)
            if (r2 != 0) goto L_0x02a1
            org.bouncycastle.asn1.y r2 = org.bouncycastle.asn1.pkcs.s.f96816i5
            boolean r2 = r1.T(r2)
            if (r2 != 0) goto L_0x02a1
            org.bouncycastle.asn1.y r2 = org.bouncycastle.asn1.x509.z1.f97690m8
            boolean r2 = r1.T(r2)
            if (r2 == 0) goto L_0x0022
            goto L_0x02a1
        L_0x0022:
            org.bouncycastle.asn1.y r2 = org.bouncycastle.asn1.pkcs.s.f96840q5
            boolean r2 = r1.T(r2)
            r3 = 0
            if (r2 == 0) goto L_0x005c
            org.bouncycastle.asn1.h r0 = r0.Q()
            org.bouncycastle.asn1.pkcs.h r0 = org.bouncycastle.asn1.pkcs.h.K(r0)
            org.bouncycastle.asn1.h r10 = r10.Y()
            org.bouncycastle.asn1.t r10 = (org.bouncycastle.asn1.t) r10
            java.math.BigInteger r1 = r0.L()
            if (r1 != 0) goto L_0x0041
            r1 = 0
            goto L_0x0045
        L_0x0041:
            int r1 = r1.intValue()
        L_0x0045:
            org.bouncycastle.crypto.params.q r2 = new org.bouncycastle.crypto.params.q
            java.math.BigInteger r4 = r0.Q()
            java.math.BigInteger r0 = r0.J()
            r2.<init>(r4, r0, r3, r1)
            org.bouncycastle.crypto.params.r r0 = new org.bouncycastle.crypto.params.r
            java.math.BigInteger r10 = r10.c0()
            r0.<init>(r10, r2)
            return r0
        L_0x005c:
            org.bouncycastle.asn1.y r2 = org.bouncycastle.asn1.oiw.b.f96703l
            boolean r2 = r1.T(r2)
            if (r2 == 0) goto L_0x0089
            org.bouncycastle.asn1.h r0 = r0.Q()
            org.bouncycastle.asn1.oiw.a r0 = org.bouncycastle.asn1.oiw.a.K(r0)
            org.bouncycastle.asn1.h r10 = r10.Y()
            org.bouncycastle.asn1.t r10 = (org.bouncycastle.asn1.t) r10
            org.bouncycastle.crypto.params.w0 r1 = new org.bouncycastle.crypto.params.w0
            java.math.BigInteger r10 = r10.c0()
            org.bouncycastle.crypto.params.v0 r2 = new org.bouncycastle.crypto.params.v0
            java.math.BigInteger r3 = r0.L()
            java.math.BigInteger r0 = r0.J()
            r2.<init>(r3, r0)
            r1.<init>(r10, r2)
            return r1
        L_0x0089:
            org.bouncycastle.asn1.y r2 = org.bouncycastle.asn1.x9.r.E9
            boolean r2 = r1.T(r2)
            if (r2 == 0) goto L_0x00c0
            org.bouncycastle.asn1.h r10 = r10.Y()
            org.bouncycastle.asn1.t r10 = (org.bouncycastle.asn1.t) r10
            org.bouncycastle.asn1.h r0 = r0.Q()
            if (r0 == 0) goto L_0x00b6
            org.bouncycastle.asn1.c0 r0 = r0.o()
            org.bouncycastle.asn1.x509.s r0 = org.bouncycastle.asn1.x509.s.K(r0)
            org.bouncycastle.crypto.params.z r3 = new org.bouncycastle.crypto.params.z
            java.math.BigInteger r1 = r0.Q()
            java.math.BigInteger r2 = r0.S()
            java.math.BigInteger r0 = r0.J()
            r3.<init>(r1, r2, r0)
        L_0x00b6:
            org.bouncycastle.crypto.params.a0 r0 = new org.bouncycastle.crypto.params.a0
            java.math.BigInteger r10 = r10.c0()
            r0.<init>(r10, r3)
            return r0
        L_0x00c0:
            org.bouncycastle.asn1.y r2 = org.bouncycastle.asn1.x9.r.U8
            boolean r2 = r1.T(r2)
            if (r2 == 0) goto L_0x011d
            org.bouncycastle.asn1.h r0 = r0.Q()
            org.bouncycastle.asn1.x9.j r0 = org.bouncycastle.asn1.x9.j.J(r0)
            boolean r1 = r0.S()
            org.bouncycastle.asn1.c0 r0 = r0.L()
            if (r1 == 0) goto L_0x00ec
            org.bouncycastle.asn1.y r0 = (org.bouncycastle.asn1.y) r0
            org.bouncycastle.asn1.x9.l r1 = org.bouncycastle.crypto.ec.a.k(r0)
            if (r1 != 0) goto L_0x00e6
            org.bouncycastle.asn1.x9.l r1 = org.bouncycastle.asn1.x9.e.c(r0)
        L_0x00e6:
            org.bouncycastle.crypto.params.k0 r2 = new org.bouncycastle.crypto.params.k0
            r2.<init>((org.bouncycastle.asn1.y) r0, (org.bouncycastle.asn1.x9.l) r1)
            goto L_0x010b
        L_0x00ec:
            org.bouncycastle.asn1.x9.l r0 = org.bouncycastle.asn1.x9.l.V(r0)
            org.bouncycastle.crypto.params.g0 r7 = new org.bouncycastle.crypto.params.g0
            org.bouncycastle.math.ec.e r2 = r0.K()
            org.bouncycastle.math.ec.i r3 = r0.S()
            java.math.BigInteger r4 = r0.W()
            java.math.BigInteger r5 = r0.T()
            byte[] r6 = r0.X()
            r1 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            r2 = r7
        L_0x010b:
            org.bouncycastle.asn1.h r10 = r10.Y()
            org.bouncycastle.asn1.sec.a r10 = org.bouncycastle.asn1.sec.a.J(r10)
            java.math.BigInteger r10 = r10.K()
            org.bouncycastle.crypto.params.l0 r0 = new org.bouncycastle.crypto.params.l0
            r0.<init>(r10, r2)
            return r0
        L_0x011d:
            org.bouncycastle.asn1.y r2 = jn.a.f92160b
            boolean r2 = r1.T(r2)
            if (r2 == 0) goto L_0x012f
            org.bouncycastle.crypto.params.m2 r0 = new org.bouncycastle.crypto.params.m2
            byte[] r10 = d(r10)
            r0.<init>((byte[]) r10)
            return r0
        L_0x012f:
            org.bouncycastle.asn1.y r2 = jn.a.f92161c
            boolean r2 = r1.T(r2)
            if (r2 == 0) goto L_0x0141
            org.bouncycastle.crypto.params.p2 r0 = new org.bouncycastle.crypto.params.p2
            byte[] r10 = d(r10)
            r0.<init>((byte[]) r10)
            return r0
        L_0x0141:
            org.bouncycastle.asn1.y r2 = jn.a.f92162d
            boolean r2 = r1.T(r2)
            if (r2 == 0) goto L_0x0153
            org.bouncycastle.crypto.params.o0 r0 = new org.bouncycastle.crypto.params.o0
            byte[] r10 = d(r10)
            r0.<init>((byte[]) r10)
            return r0
        L_0x0153:
            org.bouncycastle.asn1.y r2 = jn.a.f92163e
            boolean r2 = r1.T(r2)
            if (r2 == 0) goto L_0x0165
            org.bouncycastle.crypto.params.r0 r0 = new org.bouncycastle.crypto.params.r0
            byte[] r10 = d(r10)
            r0.<init>((byte[]) r10)
            return r0
        L_0x0165:
            org.bouncycastle.asn1.y r2 = org.bouncycastle.asn1.cryptopro.a.f96035m
            boolean r2 = r1.T(r2)
            if (r2 != 0) goto L_0x0186
            org.bouncycastle.asn1.y r2 = vn.a.f98439h
            boolean r2 = r1.T(r2)
            if (r2 != 0) goto L_0x0186
            org.bouncycastle.asn1.y r2 = vn.a.f98438g
            boolean r2 = r1.T(r2)
            if (r2 == 0) goto L_0x017e
            goto L_0x0186
        L_0x017e:
            java.lang.RuntimeException r10 = new java.lang.RuntimeException
            java.lang.String r0 = "algorithm identifier in private key not recognised"
            r10.<init>(r0)
            throw r10
        L_0x0186:
            org.bouncycastle.asn1.h r2 = r0.Q()
            org.bouncycastle.asn1.cryptopro.g r4 = org.bouncycastle.asn1.cryptopro.g.L(r2)
            org.bouncycastle.asn1.c0 r2 = r2.o()
            boolean r5 = r2 instanceof org.bouncycastle.asn1.f0
            if (r5 == 0) goto L_0x021a
            org.bouncycastle.asn1.f0 r5 = org.bouncycastle.asn1.f0.a0(r2)
            int r5 = r5.size()
            r6 = 2
            if (r5 == r6) goto L_0x01ac
            org.bouncycastle.asn1.f0 r2 = org.bouncycastle.asn1.f0.a0(r2)
            int r2 = r2.size()
            r5 = 3
            if (r2 != r5) goto L_0x021a
        L_0x01ac:
            org.bouncycastle.asn1.y r0 = r4.S()
            org.bouncycastle.asn1.x9.l r0 = org.bouncycastle.asn1.cryptopro.b.g(r0)
            org.bouncycastle.crypto.params.h0 r1 = new org.bouncycastle.crypto.params.h0
            org.bouncycastle.crypto.params.k0 r2 = new org.bouncycastle.crypto.params.k0
            org.bouncycastle.asn1.y r3 = r4.S()
            r2.<init>((org.bouncycastle.asn1.y) r3, (org.bouncycastle.asn1.x9.l) r0)
            org.bouncycastle.asn1.y r0 = r4.S()
            org.bouncycastle.asn1.y r3 = r4.J()
            org.bouncycastle.asn1.y r5 = r4.K()
            r1.<init>(r2, r0, r3, r5)
            org.bouncycastle.asn1.z r0 = r10.Q()
            byte[] r2 = r0.b0()
            int r2 = r2.length
            r3 = 32
            r5 = 1
            if (r2 == r3) goto L_0x020c
            byte[] r2 = r0.b0()
            int r2 = r2.length
            r3 = 64
            if (r2 != r3) goto L_0x01e6
            goto L_0x020c
        L_0x01e6:
            org.bouncycastle.asn1.h r10 = r10.Y()
            boolean r0 = r10 instanceof org.bouncycastle.asn1.t
            if (r0 == 0) goto L_0x01f8
            org.bouncycastle.asn1.t r10 = org.bouncycastle.asn1.t.Z(r10)
            java.math.BigInteger r10 = r10.b0()
            goto L_0x028a
        L_0x01f8:
            org.bouncycastle.asn1.z r10 = org.bouncycastle.asn1.z.Z(r10)
            byte[] r10 = r10.b0()
            byte[] r10 = org.bouncycastle.util.a.L0(r10)
            java.math.BigInteger r0 = new java.math.BigInteger
            r0.<init>(r5, r10)
            r10 = r0
            goto L_0x028a
        L_0x020c:
            java.math.BigInteger r10 = new java.math.BigInteger
            byte[] r0 = r0.b0()
            byte[] r0 = org.bouncycastle.util.a.L0(r0)
            r10.<init>(r5, r0)
            goto L_0x028a
        L_0x021a:
            org.bouncycastle.asn1.h r0 = r0.Q()
            org.bouncycastle.asn1.x9.j r0 = org.bouncycastle.asn1.x9.j.J(r0)
            boolean r2 = r0.S()
            if (r2 == 0) goto L_0x024b
            org.bouncycastle.asn1.c0 r0 = r0.L()
            org.bouncycastle.asn1.y r0 = org.bouncycastle.asn1.y.e0(r0)
            org.bouncycastle.asn1.x9.l r1 = org.bouncycastle.asn1.x9.e.c(r0)
            org.bouncycastle.crypto.params.h0 r3 = new org.bouncycastle.crypto.params.h0
            org.bouncycastle.crypto.params.k0 r2 = new org.bouncycastle.crypto.params.k0
            r2.<init>((org.bouncycastle.asn1.y) r0, (org.bouncycastle.asn1.x9.l) r1)
            org.bouncycastle.asn1.y r0 = r4.S()
            org.bouncycastle.asn1.y r1 = r4.J()
            org.bouncycastle.asn1.y r5 = r4.K()
            r3.<init>(r2, r0, r1, r5)
            goto L_0x0270
        L_0x024b:
            boolean r2 = r0.Q()
            if (r2 == 0) goto L_0x0252
            goto L_0x0270
        L_0x0252:
            org.bouncycastle.asn1.c0 r0 = r0.L()
            org.bouncycastle.asn1.x9.l r0 = org.bouncycastle.asn1.x9.l.V(r0)
            org.bouncycastle.crypto.params.h0 r3 = new org.bouncycastle.crypto.params.h0
            org.bouncycastle.crypto.params.k0 r2 = new org.bouncycastle.crypto.params.k0
            r2.<init>((org.bouncycastle.asn1.y) r1, (org.bouncycastle.asn1.x9.l) r0)
            org.bouncycastle.asn1.y r0 = r4.S()
            org.bouncycastle.asn1.y r1 = r4.J()
            org.bouncycastle.asn1.y r5 = r4.K()
            r3.<init>(r2, r0, r1, r5)
        L_0x0270:
            org.bouncycastle.asn1.h r10 = r10.Y()
            boolean r0 = r10 instanceof org.bouncycastle.asn1.t
            if (r0 == 0) goto L_0x0281
            org.bouncycastle.asn1.t r10 = org.bouncycastle.asn1.t.Z(r10)
            java.math.BigInteger r10 = r10.c0()
            goto L_0x0289
        L_0x0281:
            org.bouncycastle.asn1.sec.a r10 = org.bouncycastle.asn1.sec.a.J(r10)
            java.math.BigInteger r10 = r10.K()
        L_0x0289:
            r1 = r3
        L_0x028a:
            org.bouncycastle.crypto.params.l0 r0 = new org.bouncycastle.crypto.params.l0
            org.bouncycastle.crypto.params.h0 r2 = new org.bouncycastle.crypto.params.h0
            org.bouncycastle.asn1.y r3 = r4.S()
            org.bouncycastle.asn1.y r5 = r4.J()
            org.bouncycastle.asn1.y r4 = r4.K()
            r2.<init>(r1, r3, r5, r4)
            r0.<init>(r10, r2)
            return r0
        L_0x02a1:
            org.bouncycastle.asn1.h r10 = r10.Y()
            org.bouncycastle.asn1.pkcs.x r10 = org.bouncycastle.asn1.pkcs.x.Q(r10)
            org.bouncycastle.crypto.params.f2 r9 = new org.bouncycastle.crypto.params.f2
            java.math.BigInteger r1 = r10.T()
            java.math.BigInteger r2 = r10.Y()
            java.math.BigInteger r3 = r10.X()
            java.math.BigInteger r4 = r10.V()
            java.math.BigInteger r5 = r10.W()
            java.math.BigInteger r6 = r10.K()
            java.math.BigInteger r7 = r10.L()
            java.math.BigInteger r8 = r10.J()
            r0 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.util.l.b(org.bouncycastle.asn1.pkcs.u):org.bouncycastle.crypto.params.c");
    }

    public static c c(byte[] bArr) throws IOException {
        return b(u.K(c0.V(bArr)));
    }

    private static byte[] d(u uVar) throws IOException {
        return z.Z(uVar.Y()).b0();
    }
}
