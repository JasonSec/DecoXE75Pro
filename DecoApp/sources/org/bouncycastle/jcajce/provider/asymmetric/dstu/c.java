package org.bouncycastle.jcajce.provider.asymmetric.dstu;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.math.BigInteger;
import java.security.AlgorithmParameters;
import java.security.InvalidKeyException;
import java.security.PublicKey;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.ua.d;
import org.bouncycastle.asn1.x509.z1;
import org.bouncycastle.asn1.z;
import org.bouncycastle.crypto.digests.h;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.p;
import org.bouncycastle.crypto.signers.e;
import org.bouncycastle.jcajce.provider.asymmetric.util.i;

public class c extends SignatureSpi implements s, z1 {

    /* renamed from: a  reason: collision with root package name */
    private org.bouncycastle.crypto.s f98864a;

    /* renamed from: b  reason: collision with root package name */
    private p f98865b = new e();

    /* access modifiers changed from: package-private */
    public byte[] a(byte[] bArr) {
        byte[] bArr2 = new byte[128];
        for (int i10 = 0; i10 < bArr.length; i10++) {
            int i11 = i10 * 2;
            bArr2[i11] = (byte) ((bArr[i10] >> 4) & 15);
            bArr2[i11 + 1] = (byte) (bArr[i10] & BinaryMemcacheOpcodes.PREPEND);
        }
        return bArr2;
    }

    /* access modifiers changed from: protected */
    public Object engineGetParameter(String str) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    /* access modifiers changed from: protected */
    public AlgorithmParameters engineGetParameters() {
        return null;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x003f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void engineInitSign(java.security.PrivateKey r5) throws java.security.InvalidKeyException {
        /*
            r4 = this;
            boolean r0 = r5 instanceof org.bouncycastle.jcajce.provider.asymmetric.dstu.BCDSTU4145PrivateKey
            if (r0 == 0) goto L_0x0018
            org.bouncycastle.crypto.params.c r5 = org.bouncycastle.jcajce.provider.asymmetric.util.i.c(r5)
            org.bouncycastle.crypto.digests.h r0 = new org.bouncycastle.crypto.digests.h
            byte[] r1 = org.bouncycastle.asn1.ua.d.K()
            byte[] r1 = r4.a(r1)
            r0.<init>((byte[]) r1)
        L_0x0015:
            r4.f98864a = r0
            goto L_0x002f
        L_0x0018:
            boolean r0 = r5 instanceof to.b
            if (r0 == 0) goto L_0x002e
            org.bouncycastle.crypto.params.c r5 = org.bouncycastle.jcajce.provider.asymmetric.util.i.c(r5)
            org.bouncycastle.crypto.digests.h r0 = new org.bouncycastle.crypto.digests.h
            byte[] r1 = org.bouncycastle.asn1.ua.d.K()
            byte[] r1 = r4.a(r1)
            r0.<init>((byte[]) r1)
            goto L_0x0015
        L_0x002e:
            r5 = 0
        L_0x002f:
            java.security.SecureRandom r0 = r4.appRandom
            r1 = 1
            if (r0 == 0) goto L_0x003f
            org.bouncycastle.crypto.p r2 = r4.f98865b
            org.bouncycastle.crypto.params.w1 r3 = new org.bouncycastle.crypto.params.w1
            r3.<init>(r5, r0)
            r2.a(r1, r3)
            goto L_0x0044
        L_0x003f:
            org.bouncycastle.crypto.p r0 = r4.f98865b
            r0.a(r1, r5)
        L_0x0044:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.dstu.c.engineInitSign(java.security.PrivateKey):void");
    }

    /* access modifiers changed from: protected */
    public void engineInitVerify(PublicKey publicKey) throws InvalidKeyException {
        k kVar;
        if (publicKey instanceof BCDSTU4145PublicKey) {
            BCDSTU4145PublicKey bCDSTU4145PublicKey = (BCDSTU4145PublicKey) publicKey;
            kVar = bCDSTU4145PublicKey.engineGetKeyParameters();
            this.f98864a = new h(a(bCDSTU4145PublicKey.getSbox()));
        } else {
            kVar = i.d(publicKey);
            this.f98864a = new h(a(d.K()));
        }
        this.f98865b.a(false, kVar);
    }

    /* access modifiers changed from: protected */
    public void engineSetParameter(String str, Object obj) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    /* access modifiers changed from: protected */
    public void engineSetParameter(AlgorithmParameterSpec algorithmParameterSpec) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    /* access modifiers changed from: protected */
    public byte[] engineSign() throws SignatureException {
        byte[] bArr = new byte[this.f98864a.e()];
        this.f98864a.doFinal(bArr, 0);
        try {
            BigInteger[] b10 = this.f98865b.b(bArr);
            byte[] byteArray = b10[0].toByteArray();
            byte[] byteArray2 = b10[1].toByteArray();
            int length = (byteArray.length > byteArray2.length ? byteArray.length : byteArray2.length) * 2;
            byte[] bArr2 = new byte[length];
            System.arraycopy(byteArray2, 0, bArr2, (length / 2) - byteArray2.length, byteArray2.length);
            System.arraycopy(byteArray, 0, bArr2, length - byteArray.length, byteArray.length);
            return new f2(bArr2).getEncoded();
        } catch (Exception e10) {
            throw new SignatureException(e10.toString());
        }
    }

    /* access modifiers changed from: protected */
    public void engineUpdate(byte b10) throws SignatureException {
        this.f98864a.update(b10);
    }

    /* access modifiers changed from: protected */
    public void engineUpdate(byte[] bArr, int i10, int i11) throws SignatureException {
        this.f98864a.update(bArr, i10, i11);
    }

    /* access modifiers changed from: protected */
    public boolean engineVerify(byte[] bArr) throws SignatureException {
        byte[] bArr2 = new byte[this.f98864a.e()];
        this.f98864a.doFinal(bArr2, 0);
        try {
            byte[] b02 = ((z) c0.V(bArr)).b0();
            byte[] bArr3 = new byte[(b02.length / 2)];
            byte[] bArr4 = new byte[(b02.length / 2)];
            System.arraycopy(b02, 0, bArr4, 0, b02.length / 2);
            System.arraycopy(b02, b02.length / 2, bArr3, 0, b02.length / 2);
            BigInteger bigInteger = new BigInteger(1, bArr4);
            return this.f98865b.c(bArr2, new BigInteger[]{new BigInteger(1, bArr3), bigInteger}[0], bigInteger);
        } catch (Exception unused) {
            throw new SignatureException("error decoding signature bytes.");
        }
    }
}
