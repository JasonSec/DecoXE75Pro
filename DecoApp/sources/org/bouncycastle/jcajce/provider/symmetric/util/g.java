package org.bouncycastle.jcajce.provider.symmetric.util;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEParameterSpec;
import javax.crypto.spec.RC2ParameterSpec;
import javax.crypto.spec.RC5ParameterSpec;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.k0;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.jcajce.PKCS12Key;
import org.bouncycastle.jcajce.PKCS12KeyWithParameters;
import org.bouncycastle.jcajce.provider.symmetric.util.l;

public class g extends BaseWrapCipher implements l {

    /* renamed from: m  reason: collision with root package name */
    private Class[] f99368m;

    /* renamed from: n  reason: collision with root package name */
    private k0 f99369n;

    /* renamed from: o  reason: collision with root package name */
    private int f99370o;

    /* renamed from: p  reason: collision with root package name */
    private int f99371p;

    /* renamed from: q  reason: collision with root package name */
    private v1 f99372q;

    /* renamed from: r  reason: collision with root package name */
    private int f99373r;

    /* renamed from: s  reason: collision with root package name */
    private PBEParameterSpec f99374s;

    /* renamed from: t  reason: collision with root package name */
    private String f99375t;

    protected g(k0 k0Var, int i10) {
        this(k0Var, i10, -1, -1);
    }

    protected g(k0 k0Var, int i10, int i11) {
        this(k0Var, i10, i11, -1);
    }

    protected g(k0 k0Var, int i10, int i11, int i12) {
        this.f99368m = new Class[]{RC2ParameterSpec.class, RC5ParameterSpec.class, IvParameterSpec.class, PBEParameterSpec.class};
        this.f99374s = null;
        this.f99375t = null;
        this.f99369n = k0Var;
        this.f99373r = i10;
        this.f99370o = i11;
        this.f99371p = i12;
    }

    /* access modifiers changed from: protected */
    public int engineDoFinal(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws ShortBufferException {
        if (i12 + i11 <= bArr2.length) {
            if (i11 != 0) {
                this.f99369n.c(bArr, i10, i11, bArr2, i12);
            }
            this.f99369n.reset();
            return i11;
        }
        throw new ShortBufferException("output buffer too short for input.");
    }

    /* access modifiers changed from: protected */
    public byte[] engineDoFinal(byte[] bArr, int i10, int i11) {
        if (i11 != 0) {
            byte[] engineUpdate = engineUpdate(bArr, i10, i11);
            this.f99369n.reset();
            return engineUpdate;
        }
        this.f99369n.reset();
        return new byte[0];
    }

    /* access modifiers changed from: protected */
    public int engineGetBlockSize() {
        return 0;
    }

    /* access modifiers changed from: protected */
    public byte[] engineGetIV() {
        v1 v1Var = this.f99372q;
        if (v1Var != null) {
            return v1Var.a();
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public int engineGetKeySize(Key key) {
        return key.getEncoded().length * 8;
    }

    /* access modifiers changed from: protected */
    public int engineGetOutputSize(int i10) {
        return i10;
    }

    /* access modifiers changed from: protected */
    public AlgorithmParameters engineGetParameters() {
        if (this.f99327f == null) {
            if (this.f99374s != null) {
                try {
                    AlgorithmParameters a10 = a(this.f99375t);
                    a10.init(this.f99374s);
                    return a10;
                } catch (Exception unused) {
                    return null;
                }
            } else if (this.f99372q != null) {
                String b10 = this.f99369n.b();
                if (b10.indexOf(47) >= 0) {
                    b10 = b10.substring(0, b10.indexOf(47));
                }
                if (b10.startsWith("ChaCha7539")) {
                    b10 = "ChaCha7539";
                } else if (b10.startsWith("Grain")) {
                    b10 = "Grainv1";
                } else if (b10.startsWith("HC")) {
                    int indexOf = b10.indexOf(45);
                    b10 = b10.substring(0, indexOf) + b10.substring(indexOf + 1);
                }
                try {
                    AlgorithmParameters a11 = a(b10);
                    this.f99327f = a11;
                    a11.init(new IvParameterSpec(this.f99372q.a()));
                } catch (Exception e10) {
                    throw new RuntimeException(e10.toString());
                }
            }
        }
        return this.f99327f;
    }

    /* access modifiers changed from: protected */
    public void engineInit(int i10, Key key, AlgorithmParameters algorithmParameters, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        AlgorithmParameterSpec algorithmParameterSpec;
        if (algorithmParameters != null) {
            algorithmParameterSpec = n.a(algorithmParameters, this.f99368m);
            if (algorithmParameterSpec == null) {
                throw new InvalidAlgorithmParameterException("can't handle parameter " + algorithmParameters.toString());
            }
        } else {
            algorithmParameterSpec = null;
        }
        engineInit(i10, key, algorithmParameterSpec, secureRandom);
        this.f99327f = algorithmParameters;
    }

    /* access modifiers changed from: protected */
    public void engineInit(int i10, Key key, SecureRandom secureRandom) throws InvalidKeyException {
        try {
            engineInit(i10, key, (AlgorithmParameterSpec) null, secureRandom);
        } catch (InvalidAlgorithmParameterException e10) {
            throw new InvalidKeyException(e10.getMessage());
        }
    }

    /* access modifiers changed from: protected */
    public void engineInit(int i10, Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        v1 v1Var;
        k kVar;
        this.f99374s = null;
        this.f99375t = null;
        this.f99327f = null;
        if (key instanceof SecretKey) {
            if (key instanceof PKCS12Key) {
                PKCS12Key pKCS12Key = (PKCS12Key) key;
                PBEParameterSpec pBEParameterSpec = (PBEParameterSpec) algorithmParameterSpec;
                this.f99374s = pBEParameterSpec;
                if ((pKCS12Key instanceof PKCS12KeyWithParameters) && pBEParameterSpec == null) {
                    PKCS12KeyWithParameters pKCS12KeyWithParameters = (PKCS12KeyWithParameters) pKCS12Key;
                    this.f99374s = new PBEParameterSpec(pKCS12KeyWithParameters.getSalt(), pKCS12KeyWithParameters.getIterationCount());
                }
                v1Var = l.a.h(pKCS12Key.getEncoded(), 2, this.f99371p, this.f99370o, this.f99373r * 8, this.f99374s, this.f99369n.b());
            } else {
                if (key instanceof BCPBEKey) {
                    BCPBEKey bCPBEKey = (BCPBEKey) key;
                    this.f99375t = bCPBEKey.getOID() != null ? bCPBEKey.getOID().d0() : bCPBEKey.getAlgorithm();
                    if (bCPBEKey.getParam() != null) {
                        kVar = bCPBEKey.getParam();
                        this.f99374s = new PBEParameterSpec(bCPBEKey.getSalt(), bCPBEKey.getIterationCount());
                    } else if (algorithmParameterSpec instanceof PBEParameterSpec) {
                        k g10 = l.a.g(bCPBEKey, algorithmParameterSpec, this.f99369n.b());
                        this.f99374s = (PBEParameterSpec) algorithmParameterSpec;
                        kVar = g10;
                    } else {
                        throw new InvalidAlgorithmParameterException("PBE requires PBE parameters to be set.");
                    }
                    if (bCPBEKey.getIvSize() != 0) {
                        this.f99372q = (v1) kVar;
                    }
                } else if (algorithmParameterSpec == null) {
                    if (this.f99371p <= 0) {
                        kVar = new n1(key.getEncoded());
                    } else {
                        throw new InvalidKeyException("Algorithm requires a PBE key");
                    }
                } else if (algorithmParameterSpec instanceof IvParameterSpec) {
                    v1 v1Var2 = new v1(new n1(key.getEncoded()), ((IvParameterSpec) algorithmParameterSpec).getIV());
                    this.f99372q = v1Var2;
                    v1Var = v1Var2;
                } else {
                    throw new InvalidAlgorithmParameterException("unknown parameter type.");
                }
                v1Var = kVar;
            }
            if (this.f99373r != 0 && !(v1Var instanceof v1)) {
                if (secureRandom == null) {
                    secureRandom = n.f();
                }
                if (i10 == 1 || i10 == 3) {
                    byte[] bArr = new byte[this.f99373r];
                    secureRandom.nextBytes(bArr);
                    v1 v1Var3 = new v1(v1Var, bArr);
                    this.f99372q = v1Var3;
                    v1Var = v1Var3;
                } else {
                    throw new InvalidAlgorithmParameterException("no IV set when one expected");
                }
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            try {
                                throw new InvalidParameterException("unknown opmode " + i10 + " passed");
                            } catch (Exception e10) {
                                throw new InvalidKeyException(e10.getMessage());
                            }
                        }
                    }
                }
                this.f99369n.a(false, v1Var);
                return;
            }
            this.f99369n.a(true, v1Var);
            return;
        }
        throw new InvalidKeyException("Key for algorithm " + key.getAlgorithm() + " not suitable for symmetric enryption.");
    }

    /* access modifiers changed from: protected */
    public void engineSetMode(String str) throws NoSuchAlgorithmException {
        if (!str.equalsIgnoreCase("ECB") && !str.equals("NONE")) {
            throw new NoSuchAlgorithmException("can't support mode " + str);
        }
    }

    /* access modifiers changed from: protected */
    public void engineSetPadding(String str) throws NoSuchPaddingException {
        if (!str.equalsIgnoreCase("NoPadding")) {
            throw new NoSuchPaddingException("Padding " + str + " unknown.");
        }
    }

    /* access modifiers changed from: protected */
    public int engineUpdate(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws ShortBufferException {
        if (i12 + i11 <= bArr2.length) {
            try {
                this.f99369n.c(bArr, i10, i11, bArr2, i12);
                return i11;
            } catch (DataLengthException e10) {
                throw new IllegalStateException(e10.getMessage());
            }
        } else {
            throw new ShortBufferException("output buffer too short for input.");
        }
    }

    /* access modifiers changed from: protected */
    public byte[] engineUpdate(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11];
        this.f99369n.c(bArr, i10, i11, bArr2, 0);
        return bArr2;
    }
}
