package org.bouncycastle.jcajce.provider.asymmetric.elgamal;

import java.math.BigInteger;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.MGF1ParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;
import javax.crypto.interfaces.DHKey;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import org.apache.commons.codec.digest.f;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.engines.x;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.crypto.s;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi;
import org.bouncycastle.jcajce.provider.util.BadBlockException;
import org.bouncycastle.jcajce.provider.util.d;
import org.bouncycastle.util.Strings;

public class c extends BaseCipherSpi {

    /* renamed from: g  reason: collision with root package name */
    private org.bouncycastle.crypto.b f98981g;

    /* renamed from: h  reason: collision with root package name */
    private AlgorithmParameterSpec f98982h;

    /* renamed from: i  reason: collision with root package name */
    private AlgorithmParameters f98983i;

    /* renamed from: j  reason: collision with root package name */
    private BaseCipherSpi.a f98984j = new BaseCipherSpi.a();

    public static class a extends c {
        public a() {
            super(new x());
        }
    }

    public static class b extends c {
        public b() {
            super(new co.c(new x()));
        }
    }

    public c(org.bouncycastle.crypto.b bVar) {
        this.f98981g = bVar;
    }

    private byte[] b() throws BadPaddingException {
        try {
            byte[] d10 = this.f98981g.d(this.f98984j.c(), 0, this.f98984j.size());
            this.f98984j.a();
            return d10;
        } catch (InvalidCipherTextException e10) {
            throw new BadBlockException("unable to decrypt block", e10);
        } catch (ArrayIndexOutOfBoundsException e11) {
            throw new BadBlockException("unable to decrypt block", e11);
        } catch (Throwable th2) {
            this.f98984j.a();
            throw th2;
        }
    }

    private void c(OAEPParameterSpec oAEPParameterSpec) throws NoSuchPaddingException {
        MGF1ParameterSpec mGF1ParameterSpec = (MGF1ParameterSpec) oAEPParameterSpec.getMGFParameters();
        s a10 = d.a(mGF1ParameterSpec.getDigestAlgorithm());
        if (a10 != null) {
            this.f98981g = new co.b(new x(), a10, ((PSource.PSpecified) oAEPParameterSpec.getPSource()).getValue());
            this.f98982h = oAEPParameterSpec;
            return;
        }
        throw new NoSuchPaddingException("no match on OAEP constructor for digest algorithm: " + mGF1ParameterSpec.getDigestAlgorithm());
    }

    /* access modifiers changed from: protected */
    public int engineDoFinal(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws IllegalBlockSizeException, BadPaddingException, ShortBufferException {
        if (engineGetOutputSize(i11) + i12 <= bArr2.length) {
            if (bArr != null) {
                this.f98984j.write(bArr, i10, i11);
            }
            if (this.f98981g instanceof x) {
                if (this.f98984j.size() > this.f98981g.c() + 1) {
                    throw new ArrayIndexOutOfBoundsException("too much data for ElGamal block");
                }
            } else if (this.f98984j.size() > this.f98981g.c()) {
                throw new ArrayIndexOutOfBoundsException("too much data for ElGamal block");
            }
            byte[] b10 = b();
            for (int i13 = 0; i13 != b10.length; i13++) {
                bArr2[i12 + i13] = b10[i13];
            }
            return b10.length;
        }
        throw new ShortBufferException("output buffer too short for input.");
    }

    /* access modifiers changed from: protected */
    public byte[] engineDoFinal(byte[] bArr, int i10, int i11) throws IllegalBlockSizeException, BadPaddingException {
        if (bArr != null) {
            this.f98984j.write(bArr, i10, i11);
        }
        if (this.f98981g instanceof x) {
            if (this.f98984j.size() > this.f98981g.c() + 1) {
                throw new ArrayIndexOutOfBoundsException("too much data for ElGamal block");
            }
        } else if (this.f98984j.size() > this.f98981g.c()) {
            throw new ArrayIndexOutOfBoundsException("too much data for ElGamal block");
        }
        return b();
    }

    /* access modifiers changed from: protected */
    public int engineGetBlockSize() {
        return this.f98981g.c();
    }

    /* access modifiers changed from: protected */
    public int engineGetKeySize(Key key) {
        BigInteger p10;
        if (key instanceof to.d) {
            p10 = ((to.d) key).getParameters().b();
        } else if (key instanceof DHKey) {
            p10 = ((DHKey) key).getParams().getP();
        } else {
            throw new IllegalArgumentException("not an ElGamal key!");
        }
        return p10.bitLength();
    }

    /* access modifiers changed from: protected */
    public int engineGetOutputSize(int i10) {
        return this.f98981g.b();
    }

    /* access modifiers changed from: protected */
    public AlgorithmParameters engineGetParameters() {
        if (this.f98983i == null && this.f98982h != null) {
            try {
                AlgorithmParameters a10 = a("OAEP");
                this.f98983i = a10;
                a10.init(this.f98982h);
            } catch (Exception e10) {
                throw new RuntimeException(e10.toString());
            }
        }
        return this.f98983i;
    }

    /* access modifiers changed from: protected */
    public void engineInit(int i10, Key key, AlgorithmParameters algorithmParameters, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        throw new InvalidAlgorithmParameterException("can't handle parameters in ElGamal");
    }

    /* access modifiers changed from: protected */
    public void engineInit(int i10, Key key, SecureRandom secureRandom) throws InvalidKeyException {
        try {
            engineInit(i10, key, (AlgorithmParameterSpec) null, secureRandom);
        } catch (InvalidAlgorithmParameterException e10) {
            throw new InvalidKeyException("Eeeek! " + e10.toString(), e10);
        }
    }

    /* access modifiers changed from: protected */
    public void engineInit(int i10, Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        w1 w1Var;
        org.bouncycastle.crypto.b bVar;
        if (key instanceof DHPublicKey) {
            w1Var = d.b((PublicKey) key);
        } else if (key instanceof DHPrivateKey) {
            w1Var = d.a((PrivateKey) key);
        } else {
            throw new InvalidKeyException("unknown key type passed to ElGamal");
        }
        if (algorithmParameterSpec instanceof OAEPParameterSpec) {
            OAEPParameterSpec oAEPParameterSpec = (OAEPParameterSpec) algorithmParameterSpec;
            this.f98982h = algorithmParameterSpec;
            if (!oAEPParameterSpec.getMGFAlgorithm().equalsIgnoreCase("MGF1") && !oAEPParameterSpec.getMGFAlgorithm().equals(org.bouncycastle.asn1.pkcs.s.f96810g5.d0())) {
                throw new InvalidAlgorithmParameterException("unknown mask generation function specified");
            } else if (oAEPParameterSpec.getMGFParameters() instanceof MGF1ParameterSpec) {
                s a10 = d.a(oAEPParameterSpec.getDigestAlgorithm());
                if (a10 != null) {
                    MGF1ParameterSpec mGF1ParameterSpec = (MGF1ParameterSpec) oAEPParameterSpec.getMGFParameters();
                    s a11 = d.a(mGF1ParameterSpec.getDigestAlgorithm());
                    if (a11 != null) {
                        this.f98981g = new co.b(new x(), a10, a11, ((PSource.PSpecified) oAEPParameterSpec.getPSource()).getValue());
                    } else {
                        throw new InvalidAlgorithmParameterException("no match on MGF digest algorithm: " + mGF1ParameterSpec.getDigestAlgorithm());
                    }
                } else {
                    throw new InvalidAlgorithmParameterException("no match on digest algorithm: " + oAEPParameterSpec.getDigestAlgorithm());
                }
            } else {
                throw new InvalidAlgorithmParameterException("unkown MGF parameters");
            }
        } else if (algorithmParameterSpec != null) {
            throw new InvalidAlgorithmParameterException("unknown parameter type.");
        }
        if (secureRandom != null) {
            w1Var = new w1(w1Var, secureRandom);
        }
        boolean z10 = true;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        throw new InvalidParameterException("unknown opmode " + i10 + " passed to ElGamal");
                    }
                }
            }
            bVar = this.f98981g;
            z10 = false;
            bVar.a(z10, w1Var);
        }
        bVar = this.f98981g;
        bVar.a(z10, w1Var);
    }

    /* access modifiers changed from: protected */
    public void engineSetMode(String str) throws NoSuchAlgorithmException {
        String o10 = Strings.o(str);
        if (!o10.equals("NONE") && !o10.equals("ECB")) {
            throw new NoSuchAlgorithmException("can't support mode " + str);
        }
    }

    /* access modifiers changed from: protected */
    public void engineSetPadding(String str) throws NoSuchPaddingException {
        OAEPParameterSpec oAEPParameterSpec;
        org.bouncycastle.crypto.b aVar;
        String o10 = Strings.o(str);
        if (o10.equals("NOPADDING")) {
            aVar = new x();
        } else if (o10.equals("PKCS1PADDING")) {
            aVar = new co.c(new x());
        } else if (o10.equals("ISO9796-1PADDING")) {
            aVar = new co.a(new x());
        } else {
            if (!o10.equals("OAEPPADDING")) {
                if (o10.equals("OAEPWITHMD5ANDMGF1PADDING")) {
                    oAEPParameterSpec = new OAEPParameterSpec("MD5", "MGF1", new MGF1ParameterSpec("MD5"), PSource.PSpecified.DEFAULT);
                } else if (!o10.equals("OAEPWITHSHA1ANDMGF1PADDING")) {
                    if (o10.equals("OAEPWITHSHA224ANDMGF1PADDING")) {
                        oAEPParameterSpec = new OAEPParameterSpec("SHA-224", "MGF1", new MGF1ParameterSpec("SHA-224"), PSource.PSpecified.DEFAULT);
                    } else if (o10.equals("OAEPWITHSHA256ANDMGF1PADDING")) {
                        oAEPParameterSpec = new OAEPParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, PSource.PSpecified.DEFAULT);
                    } else if (o10.equals("OAEPWITHSHA384ANDMGF1PADDING")) {
                        oAEPParameterSpec = new OAEPParameterSpec("SHA-384", "MGF1", MGF1ParameterSpec.SHA384, PSource.PSpecified.DEFAULT);
                    } else if (o10.equals("OAEPWITHSHA512ANDMGF1PADDING")) {
                        oAEPParameterSpec = new OAEPParameterSpec("SHA-512", "MGF1", MGF1ParameterSpec.SHA512, PSource.PSpecified.DEFAULT);
                    } else if (o10.equals("OAEPWITHSHA3-224ANDMGF1PADDING")) {
                        oAEPParameterSpec = new OAEPParameterSpec(f.f94475j, "MGF1", new MGF1ParameterSpec(f.f94475j), PSource.PSpecified.DEFAULT);
                    } else if (o10.equals("OAEPWITHSHA3-256ANDMGF1PADDING")) {
                        oAEPParameterSpec = new OAEPParameterSpec("SHA3-256", "MGF1", new MGF1ParameterSpec("SHA3-256"), PSource.PSpecified.DEFAULT);
                    } else if (o10.equals("OAEPWITHSHA3-384ANDMGF1PADDING")) {
                        oAEPParameterSpec = new OAEPParameterSpec(f.f94477l, "MGF1", new MGF1ParameterSpec(f.f94477l), PSource.PSpecified.DEFAULT);
                    } else if (o10.equals("OAEPWITHSHA3-512ANDMGF1PADDING")) {
                        oAEPParameterSpec = new OAEPParameterSpec(f.f94478m, "MGF1", new MGF1ParameterSpec(f.f94478m), PSource.PSpecified.DEFAULT);
                    } else {
                        throw new NoSuchPaddingException(str + " unavailable with ElGamal.");
                    }
                }
                c(oAEPParameterSpec);
                return;
            }
            oAEPParameterSpec = OAEPParameterSpec.DEFAULT;
            c(oAEPParameterSpec);
            return;
        }
        this.f98981g = aVar;
    }

    /* access modifiers changed from: protected */
    public int engineUpdate(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        this.f98984j.write(bArr, i10, i11);
        return 0;
    }

    /* access modifiers changed from: protected */
    public byte[] engineUpdate(byte[] bArr, int i10, int i11) {
        this.f98984j.write(bArr, i10, i11);
        return null;
    }
}
