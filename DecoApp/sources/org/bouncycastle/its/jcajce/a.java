package org.bouncycastle.its.jcajce;

import java.io.OutputStream;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.ECPrivateKey;
import org.bouncycastle.asn1.y;
import org.bouncycastle.jcajce.util.c;
import org.bouncycastle.jcajce.util.d;
import org.bouncycastle.jcajce.util.g;
import org.bouncycastle.jcajce.util.i;
import org.bouncycastle.operator.o;

public class a implements oo.b {

    /* renamed from: a  reason: collision with root package name */
    private final ECPrivateKey f16388a;

    /* renamed from: b  reason: collision with root package name */
    private final org.bouncycastle.its.a f16389b;

    /* renamed from: c  reason: collision with root package name */
    private final org.bouncycastle.asn1.x509.b f16390c;

    /* renamed from: d  reason: collision with root package name */
    private final o f16391d;

    /* renamed from: e  reason: collision with root package name */
    private final byte[] f16392e;

    /* renamed from: f  reason: collision with root package name */
    private final y f16393f;

    /* renamed from: g  reason: collision with root package name */
    private final byte[] f16394g;

    /* renamed from: h  reason: collision with root package name */
    private final String f16395h;

    /* renamed from: i  reason: collision with root package name */
    private final d f16396i;

    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private d f16397a = new c();

        public a a(PrivateKey privateKey) {
            return new a((ECPrivateKey) privateKey, (org.bouncycastle.its.a) null, this.f16397a);
        }

        public a b(PrivateKey privateKey, org.bouncycastle.its.a aVar) {
            return new a((ECPrivateKey) privateKey, aVar, this.f16397a);
        }

        public b c(String str) {
            this.f16397a = new g(str);
            return this;
        }

        public b d(Provider provider) {
            this.f16397a = new i(provider);
            return this;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0071 A[SYNTHETIC, Splitter:B:15:0x0071] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x00a3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private a(java.security.interfaces.ECPrivateKey r3, org.bouncycastle.its.a r4, org.bouncycastle.jcajce.util.d r5) {
        /*
            r2 = this;
            r2.<init>()
            r2.f16388a = r3
            r2.f16389b = r4
            r2.f16396i = r5
            byte[] r3 = r3.getEncoded()
            org.bouncycastle.asn1.pkcs.u r3 = org.bouncycastle.asn1.pkcs.u.K(r3)
            org.bouncycastle.asn1.x509.b r3 = r3.S()
            org.bouncycastle.asn1.h r3 = r3.Q()
            org.bouncycastle.asn1.y r3 = org.bouncycastle.asn1.y.e0(r3)
            r2.f16393f = r3
            org.bouncycastle.asn1.y r0 = org.bouncycastle.asn1.sec.d.H
            boolean r0 = r3.T(r0)
            java.lang.String r1 = "SHA256withECDSA"
            if (r0 == 0) goto L_0x0035
            org.bouncycastle.asn1.x509.b r3 = new org.bouncycastle.asn1.x509.b
            org.bouncycastle.asn1.y r0 = org.bouncycastle.asn1.nist.d.f96586c
            r3.<init>((org.bouncycastle.asn1.y) r0)
        L_0x0030:
            r2.f16390c = r3
            r2.f16395h = r1
            goto L_0x005a
        L_0x0035:
            org.bouncycastle.asn1.y r0 = org.bouncycastle.asn1.teletrust.b.f97027u
            boolean r0 = r3.T(r0)
            if (r0 == 0) goto L_0x0045
            org.bouncycastle.asn1.x509.b r3 = new org.bouncycastle.asn1.x509.b
            org.bouncycastle.asn1.y r0 = org.bouncycastle.asn1.nist.d.f96586c
            r3.<init>((org.bouncycastle.asn1.y) r0)
            goto L_0x0030
        L_0x0045:
            org.bouncycastle.asn1.y r0 = org.bouncycastle.asn1.teletrust.b.f97031y
            boolean r3 = r3.T(r0)
            if (r3 == 0) goto L_0x00d6
            org.bouncycastle.asn1.x509.b r3 = new org.bouncycastle.asn1.x509.b
            org.bouncycastle.asn1.y r0 = org.bouncycastle.asn1.nist.d.f96588d
            r3.<init>((org.bouncycastle.asn1.y) r0)
            r2.f16390c = r3
            java.lang.String r3 = "SHA384withECDSA"
            r2.f16395h = r3
        L_0x005a:
            org.bouncycastle.operator.jcajce.d r3 = new org.bouncycastle.operator.jcajce.d     // Catch:{ Exception -> 0x00cb }
            r3.<init>()     // Catch:{ Exception -> 0x00cb }
            org.bouncycastle.operator.jcajce.d r3 = r3.c(r5)     // Catch:{ Exception -> 0x00cb }
            org.bouncycastle.operator.p r3 = r3.b()     // Catch:{ Exception -> 0x00cb }
            org.bouncycastle.asn1.x509.b r5 = r2.f16390c     // Catch:{ OperatorCreationException -> 0x00ad }
            org.bouncycastle.operator.o r3 = r3.a(r5)     // Catch:{ OperatorCreationException -> 0x00ad }
            r2.f16391d = r3     // Catch:{ OperatorCreationException -> 0x00ad }
            if (r4 == 0) goto L_0x00a3
            byte[] r4 = r4.getEncoded()     // Catch:{ IOException -> 0x0087 }
            r2.f16392e = r4     // Catch:{ IOException -> 0x0087 }
            java.io.OutputStream r5 = r3.getOutputStream()     // Catch:{ IOException -> 0x0087 }
            int r0 = r4.length     // Catch:{ IOException -> 0x0087 }
            r1 = 0
            r5.write(r4, r1, r0)     // Catch:{ IOException -> 0x0087 }
            byte[] r3 = r3.c()     // Catch:{ IOException -> 0x0087 }
            r2.f16394g = r3     // Catch:{ IOException -> 0x0087 }
            goto L_0x00ac
        L_0x0087:
            r3 = move-exception
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r0 = "signer certificate encoding failed: "
            r5.append(r0)
            java.lang.String r3 = r3.getMessage()
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            r4.<init>(r3)
            throw r4
        L_0x00a3:
            r4 = 0
            r2.f16392e = r4
            byte[] r3 = r3.c()
            r2.f16394g = r3
        L_0x00ac:
            return
        L_0x00ad:
            r3 = move-exception
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r0 = "cannot recognise digest type: "
            r5.append(r0)
            org.bouncycastle.asn1.x509.b r0 = r2.f16390c
            org.bouncycastle.asn1.y r0 = r0.J()
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            r4.<init>(r5, r3)
            throw r4
        L_0x00cb:
            r3 = move-exception
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = r3.getMessage()
            r4.<init>(r5, r3)
            throw r4
        L_0x00d6:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "unknown key type"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.its.jcajce.a.<init>(java.security.interfaces.ECPrivateKey, org.bouncycastle.its.a, org.bouncycastle.jcajce.util.d):void");
    }

    public org.bouncycastle.its.a b() {
        return this.f16389b;
    }

    public org.bouncycastle.asn1.x509.b c() {
        return this.f16390c;
    }

    public byte[] d() {
        return org.bouncycastle.util.a.p(this.f16394g);
    }

    public boolean e() {
        return this.f16392e == null;
    }

    public OutputStream getOutputStream() {
        return this.f16391d.getOutputStream();
    }

    public byte[] getSignature() {
        byte[] c10 = this.f16391d.c();
        try {
            Signature a10 = this.f16396i.a(this.f16395h);
            a10.initSign(this.f16388a);
            a10.update(c10, 0, c10.length);
            a10.update(this.f16391d.c());
            return a10.sign();
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage(), e10);
        }
    }
}
