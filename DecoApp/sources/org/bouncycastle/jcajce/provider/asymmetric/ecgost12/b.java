package org.bouncycastle.jcajce.provider.asymmetric.ecgost12;

import java.math.BigInteger;
import java.security.AlgorithmParameters;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.x509.z1;
import org.bouncycastle.crypto.digests.k;
import org.bouncycastle.crypto.p;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.crypto.params.j0;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.crypto.signers.h;
import org.bouncycastle.jcajce.provider.asymmetric.util.i;
import org.bouncycastle.jce.interfaces.ECPublicKey;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

public class b extends SignatureSpi implements s, z1 {

    /* renamed from: a  reason: collision with root package name */
    private org.bouncycastle.crypto.s f98937a = new k();

    /* renamed from: b  reason: collision with root package name */
    private p f98938b = new h();

    /* renamed from: c  reason: collision with root package name */
    private int f98939c = 128;

    /* renamed from: d  reason: collision with root package name */
    private int f98940d = 64;

    static c a(PublicKey publicKey) throws InvalidKeyException {
        return publicKey instanceof BCECGOST3410_2012PublicKey ? ((BCECGOST3410_2012PublicKey) publicKey).engineGetKeyParameters() : i.d(publicKey);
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
    public void engineInitSign(PrivateKey privateKey) throws InvalidKeyException {
        if (privateKey instanceof to.b) {
            j0 j0Var = (j0) i.c(privateKey);
            if (j0Var.f().e().bitLength() >= 505) {
                this.f98937a.reset();
                SecureRandom secureRandom = this.appRandom;
                if (secureRandom != null) {
                    this.f98938b.a(true, new w1(j0Var, secureRandom));
                } else {
                    this.f98938b.a(true, j0Var);
                }
            } else {
                throw new InvalidKeyException("key too weak for ECGOST-2012-512");
            }
        } else {
            throw new InvalidKeyException("cannot recognise key type in ECGOST-2012-512 signer");
        }
    }

    /* access modifiers changed from: protected */
    public void engineInitVerify(PublicKey publicKey) throws InvalidKeyException {
        j0 j0Var;
        if (publicKey instanceof ECPublicKey) {
            j0Var = (j0) a(publicKey);
        } else {
            try {
                j0Var = (j0) i.d(BouncyCastleProvider.getPublicKey(c1.L(publicKey.getEncoded())));
            } catch (Exception unused) {
                throw new InvalidKeyException("cannot recognise key type in ECGOST-2012-512 signer");
            }
        }
        if (j0Var.f().e().bitLength() >= 505) {
            this.f98937a.reset();
            this.f98938b.a(false, j0Var);
            return;
        }
        throw new InvalidKeyException("key too weak for ECGOST-2012-512");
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
        byte[] bArr = new byte[this.f98937a.e()];
        this.f98937a.doFinal(bArr, 0);
        try {
            byte[] bArr2 = new byte[this.f98939c];
            BigInteger[] b10 = this.f98938b.b(bArr);
            byte[] byteArray = b10[0].toByteArray();
            byte[] byteArray2 = b10[1].toByteArray();
            if (byteArray2[0] != 0) {
                System.arraycopy(byteArray2, 0, bArr2, this.f98940d - byteArray2.length, byteArray2.length);
            } else {
                System.arraycopy(byteArray2, 1, bArr2, this.f98940d - (byteArray2.length - 1), byteArray2.length - 1);
            }
            if (byteArray[0] != 0) {
                System.arraycopy(byteArray, 0, bArr2, this.f98939c - byteArray.length, byteArray.length);
            } else {
                System.arraycopy(byteArray, 1, bArr2, this.f98939c - (byteArray.length - 1), byteArray.length - 1);
            }
            return bArr2;
        } catch (Exception e10) {
            throw new SignatureException(e10.toString());
        }
    }

    /* access modifiers changed from: protected */
    public void engineUpdate(byte b10) throws SignatureException {
        this.f98937a.update(b10);
    }

    /* access modifiers changed from: protected */
    public void engineUpdate(byte[] bArr, int i10, int i11) throws SignatureException {
        this.f98937a.update(bArr, i10, i11);
    }

    /* access modifiers changed from: protected */
    public boolean engineVerify(byte[] bArr) throws SignatureException {
        byte[] bArr2 = new byte[this.f98937a.e()];
        this.f98937a.doFinal(bArr2, 0);
        try {
            int i10 = this.f98940d;
            byte[] bArr3 = new byte[i10];
            byte[] bArr4 = new byte[i10];
            System.arraycopy(bArr, 0, bArr4, 0, i10);
            int i11 = this.f98940d;
            System.arraycopy(bArr, i11, bArr3, 0, i11);
            BigInteger bigInteger = new BigInteger(1, bArr4);
            return this.f98938b.c(bArr2, new BigInteger[]{new BigInteger(1, bArr3), bigInteger}[0], bigInteger);
        } catch (Exception unused) {
            throw new SignatureException("error decoding signature bytes.");
        }
    }
}
