package org.bouncycastle.pqc.jcajce.provider.rainbow;

import cp.i;
import java.security.PrivateKey;
import java.util.Arrays;
import org.bouncycastle.pqc.crypto.rainbow.a;
import org.bouncycastle.pqc.crypto.rainbow.f;
import org.bouncycastle.pqc.crypto.rainbow.util.c;

public class BCRainbowPrivateKey implements PrivateKey {
    private static final long serialVersionUID = 1;
    private short[][] A1inv;
    private short[][] A2inv;

    /* renamed from: b1  reason: collision with root package name */
    private short[] f102156b1;

    /* renamed from: b2  reason: collision with root package name */
    private short[] f102157b2;
    private a[] layers;

    /* renamed from: vi  reason: collision with root package name */
    private int[] f102158vi;

    public BCRainbowPrivateKey(i iVar) {
        this(iVar.c(), iVar.a(), iVar.d(), iVar.b(), iVar.f(), iVar.e());
    }

    public BCRainbowPrivateKey(f fVar) {
        this(fVar.i(), fVar.g(), fVar.j(), fVar.h(), fVar.l(), fVar.k());
    }

    public BCRainbowPrivateKey(short[][] sArr, short[] sArr2, short[][] sArr3, short[] sArr4, int[] iArr, a[] aVarArr) {
        this.A1inv = sArr;
        this.f102156b1 = sArr2;
        this.A2inv = sArr3;
        this.f102157b2 = sArr4;
        this.f102158vi = iArr;
        this.layers = aVarArr;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof BCRainbowPrivateKey)) {
            return false;
        }
        BCRainbowPrivateKey bCRainbowPrivateKey = (BCRainbowPrivateKey) obj;
        boolean z10 = ((((c.j(this.A1inv, bCRainbowPrivateKey.getInvA1())) && c.j(this.A2inv, bCRainbowPrivateKey.getInvA2())) && c.i(this.f102156b1, bCRainbowPrivateKey.getB1())) && c.i(this.f102157b2, bCRainbowPrivateKey.getB2())) && Arrays.equals(this.f102158vi, bCRainbowPrivateKey.getVi());
        if (this.layers.length != bCRainbowPrivateKey.getLayers().length) {
            return false;
        }
        for (int length = this.layers.length - 1; length >= 0; length--) {
            z10 &= this.layers[length].equals(bCRainbowPrivateKey.getLayers()[length]);
        }
        return z10;
    }

    public final String getAlgorithm() {
        return "Rainbow";
    }

    public short[] getB1() {
        return this.f102156b1;
    }

    public short[] getB2() {
        return this.f102157b2;
    }

    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public byte[] getEncoded() {
        /*
            r8 = this;
            yo.i r7 = new yo.i
            short[][] r1 = r8.A1inv
            short[] r2 = r8.f102156b1
            short[][] r3 = r8.A2inv
            short[] r4 = r8.f102157b2
            int[] r5 = r8.f102158vi
            org.bouncycastle.pqc.crypto.rainbow.a[] r6 = r8.layers
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r0 = 0
            org.bouncycastle.asn1.x509.b r1 = new org.bouncycastle.asn1.x509.b     // Catch:{ IOException -> 0x0025 }
            org.bouncycastle.asn1.y r2 = yo.g.f104506a     // Catch:{ IOException -> 0x0025 }
            org.bouncycastle.asn1.d2 r3 = org.bouncycastle.asn1.d2.f96091b     // Catch:{ IOException -> 0x0025 }
            r1.<init>(r2, r3)     // Catch:{ IOException -> 0x0025 }
            org.bouncycastle.asn1.pkcs.u r2 = new org.bouncycastle.asn1.pkcs.u     // Catch:{ IOException -> 0x0025 }
            r2.<init>(r1, r7)     // Catch:{ IOException -> 0x0025 }
            byte[] r0 = r2.getEncoded()     // Catch:{  }
        L_0x0025:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.pqc.jcajce.provider.rainbow.BCRainbowPrivateKey.getEncoded():byte[]");
    }

    public String getFormat() {
        return "PKCS#8";
    }

    public short[][] getInvA1() {
        return this.A1inv;
    }

    public short[][] getInvA2() {
        return this.A2inv;
    }

    public a[] getLayers() {
        return this.layers;
    }

    public int[] getVi() {
        return this.f102158vi;
    }

    public int hashCode() {
        int length = (((((((((this.layers.length * 37) + org.bouncycastle.util.a.C0(this.A1inv)) * 37) + org.bouncycastle.util.a.A0(this.f102156b1)) * 37) + org.bouncycastle.util.a.C0(this.A2inv)) * 37) + org.bouncycastle.util.a.A0(this.f102157b2)) * 37) + org.bouncycastle.util.a.v0(this.f102158vi);
        for (int length2 = this.layers.length - 1; length2 >= 0; length2--) {
            length = (length * 37) + this.layers[length2].hashCode();
        }
        return length;
    }
}
