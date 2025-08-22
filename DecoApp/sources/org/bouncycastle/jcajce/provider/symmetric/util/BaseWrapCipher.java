package org.bouncycastle.jcajce.provider.symmetric.util;

import java.io.ByteArrayOutputStream;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.BadPaddingException;
import javax.crypto.CipherSpi;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEParameterSpec;
import javax.crypto.spec.RC2ParameterSpec;
import javax.crypto.spec.RC5ParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.l0;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.crypto.params.x1;
import org.bouncycastle.crypto.params.z1;
import org.bouncycastle.jcajce.provider.symmetric.util.l;
import org.bouncycastle.jcajce.spec.k;
import org.bouncycastle.jcajce.util.b;
import org.bouncycastle.jcajce.util.d;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

public abstract class BaseWrapCipher extends CipherSpi implements l {

    /* renamed from: a  reason: collision with root package name */
    private Class[] f99322a;

    /* renamed from: b  reason: collision with root package name */
    protected int f99323b;

    /* renamed from: c  reason: collision with root package name */
    protected int f99324c;

    /* renamed from: d  reason: collision with root package name */
    protected int f99325d;

    /* renamed from: e  reason: collision with root package name */
    protected int f99326e;

    /* renamed from: f  reason: collision with root package name */
    protected AlgorithmParameters f99327f;

    /* renamed from: g  reason: collision with root package name */
    protected l0 f99328g;

    /* renamed from: h  reason: collision with root package name */
    private int f99329h;

    /* renamed from: i  reason: collision with root package name */
    private byte[] f99330i;

    /* renamed from: j  reason: collision with root package name */
    private a f99331j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f99332k;

    /* renamed from: l  reason: collision with root package name */
    private final d f99333l;

    protected static class InvalidKeyOrParametersException extends InvalidKeyException {
        private final Throwable cause;

        InvalidKeyOrParametersException(String str, Throwable th2) {
            super(str);
            this.cause = th2;
        }

        public Throwable getCause() {
            return this.cause;
        }
    }

    protected static final class a extends ByteArrayOutputStream {
        public void a() {
            org.bouncycastle.util.a.d0(this.buf, (byte) 0);
            reset();
        }

        public byte[] c() {
            return this.buf;
        }
    }

    protected BaseWrapCipher() {
        this.f99322a = new Class[]{k.class, PBEParameterSpec.class, RC2ParameterSpec.class, RC5ParameterSpec.class, IvParameterSpec.class};
        this.f99323b = 2;
        this.f99324c = 1;
        this.f99327f = null;
        this.f99328g = null;
        this.f99331j = null;
        this.f99333l = new b();
    }

    protected BaseWrapCipher(l0 l0Var) {
        this(l0Var, 0);
    }

    protected BaseWrapCipher(l0 l0Var, int i10) {
        this.f99322a = new Class[]{k.class, PBEParameterSpec.class, RC2ParameterSpec.class, RC5ParameterSpec.class, IvParameterSpec.class};
        this.f99323b = 2;
        this.f99324c = 1;
        this.f99327f = null;
        this.f99328g = null;
        this.f99331j = null;
        this.f99333l = new b();
        this.f99328g = l0Var;
        this.f99329h = i10;
    }

    /* access modifiers changed from: protected */
    public final AlgorithmParameters a(String str) throws NoSuchAlgorithmException, NoSuchProviderException {
        return this.f99333l.v(str);
    }

    /* access modifiers changed from: protected */
    public int engineDoFinal(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws IllegalBlockSizeException, BadPaddingException, ShortBufferException {
        a aVar = this.f99331j;
        if (aVar != null) {
            aVar.write(bArr, i10, i11);
            try {
                byte[] c10 = this.f99332k ? this.f99328g.c(this.f99331j.c(), 0, this.f99331j.size()) : this.f99328g.d(this.f99331j.c(), 0, this.f99331j.size());
                if (c10.length + i12 <= bArr2.length) {
                    System.arraycopy(c10, 0, bArr2, i12, c10.length);
                    int length = c10.length;
                    this.f99331j.a();
                    return length;
                }
                throw new ShortBufferException("output buffer too short for input.");
            } catch (InvalidCipherTextException e10) {
                throw new BadPaddingException(e10.getMessage());
            } catch (Exception e11) {
                throw new IllegalBlockSizeException(e11.getMessage());
            } catch (Throwable th2) {
                this.f99331j.a();
                throw th2;
            }
        } else {
            throw new IllegalStateException("not supported in a wrapping mode");
        }
    }

    /* access modifiers changed from: protected */
    public byte[] engineDoFinal(byte[] bArr, int i10, int i11) throws IllegalBlockSizeException, BadPaddingException {
        a aVar = this.f99331j;
        if (aVar != null) {
            if (bArr != null) {
                aVar.write(bArr, i10, i11);
            }
            try {
                byte[] c10 = this.f99332k ? this.f99328g.c(this.f99331j.c(), 0, this.f99331j.size()) : this.f99328g.d(this.f99331j.c(), 0, this.f99331j.size());
                this.f99331j.a();
                return c10;
            } catch (InvalidCipherTextException e10) {
                throw new BadPaddingException(e10.getMessage());
            } catch (Exception e11) {
                throw new IllegalBlockSizeException(e11.getMessage());
            } catch (Throwable th2) {
                this.f99331j.a();
                throw th2;
            }
        } else {
            throw new IllegalStateException("not supported in a wrapping mode");
        }
    }

    /* access modifiers changed from: protected */
    public int engineGetBlockSize() {
        return 0;
    }

    /* access modifiers changed from: protected */
    public byte[] engineGetIV() {
        return org.bouncycastle.util.a.p(this.f99330i);
    }

    /* access modifiers changed from: protected */
    public int engineGetKeySize(Key key) {
        return key.getEncoded().length * 8;
    }

    /* access modifiers changed from: protected */
    public int engineGetOutputSize(int i10) {
        return -1;
    }

    /* access modifiers changed from: protected */
    public AlgorithmParameters engineGetParameters() {
        if (this.f99327f == null && this.f99330i != null) {
            String b10 = this.f99328g.b();
            if (b10.indexOf(47) >= 0) {
                b10 = b10.substring(0, b10.indexOf(47));
            }
            try {
                AlgorithmParameters a10 = a(b10);
                this.f99327f = a10;
                a10.init(new IvParameterSpec(this.f99330i));
            } catch (Exception e10) {
                throw new RuntimeException(e10.toString());
            }
        }
        return this.f99327f;
    }

    /* access modifiers changed from: protected */
    public void engineInit(int i10, Key key, AlgorithmParameters algorithmParameters, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        AlgorithmParameterSpec algorithmParameterSpec;
        if (algorithmParameters != null) {
            algorithmParameterSpec = n.a(algorithmParameters, this.f99322a);
            if (algorithmParameterSpec == null) {
                throw new InvalidAlgorithmParameterException("can't handle parameter " + algorithmParameters.toString());
            }
        } else {
            algorithmParameterSpec = null;
        }
        this.f99327f = algorithmParameters;
        engineInit(i10, key, algorithmParameterSpec, secureRandom);
    }

    /* access modifiers changed from: protected */
    public void engineInit(int i10, Key key, SecureRandom secureRandom) throws InvalidKeyException {
        try {
            engineInit(i10, key, (AlgorithmParameterSpec) null, secureRandom);
        } catch (InvalidAlgorithmParameterException e10) {
            throw new InvalidKeyOrParametersException(e10.getMessage(), e10);
        }
    }

    /* access modifiers changed from: protected */
    public void engineInit(int i10, Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        v1 v1Var;
        int i11;
        if (key instanceof BCPBEKey) {
            BCPBEKey bCPBEKey = (BCPBEKey) key;
            if (algorithmParameterSpec instanceof PBEParameterSpec) {
                v1Var = l.a.g(bCPBEKey, algorithmParameterSpec, this.f99328g.b());
            } else if (bCPBEKey.getParam() != null) {
                v1Var = bCPBEKey.getParam();
            } else {
                throw new InvalidAlgorithmParameterException("PBE requires PBE parameters to be set.");
            }
        } else {
            v1Var = new n1(key.getEncoded());
        }
        if (algorithmParameterSpec instanceof IvParameterSpec) {
            byte[] iv = ((IvParameterSpec) algorithmParameterSpec).getIV();
            this.f99330i = iv;
            v1Var = new v1(v1Var, iv);
        }
        if (algorithmParameterSpec instanceof k) {
            k kVar = (k) algorithmParameterSpec;
            byte[] b10 = kVar.b();
            if (b10 != null) {
                v1Var = new x1(v1Var, b10);
            }
            v1Var = new z1(v1Var, kVar.c());
        }
        if ((v1Var instanceof n1) && (i11 = this.f99329h) != 0 && (i10 == 3 || i10 == 1)) {
            byte[] bArr = new byte[i11];
            this.f99330i = bArr;
            secureRandom.nextBytes(bArr);
            v1Var = new v1(v1Var, this.f99330i);
        }
        if (secureRandom != null) {
            v1Var = new w1(v1Var, secureRandom);
        }
        if (i10 != 1) {
            if (i10 == 2) {
                this.f99328g.a(false, v1Var);
                this.f99331j = new a();
            } else if (i10 == 3) {
                this.f99328g.a(true, v1Var);
                this.f99331j = null;
            } else if (i10 == 4) {
                try {
                    this.f99328g.a(false, v1Var);
                    this.f99331j = null;
                } catch (Exception e10) {
                    throw new InvalidKeyOrParametersException(e10.getMessage(), e10);
                }
            } else {
                throw new InvalidParameterException("Unknown mode parameter passed to init.");
            }
            this.f99332k = false;
            return;
        }
        this.f99328g.a(true, v1Var);
        this.f99331j = new a();
        this.f99332k = true;
    }

    /* access modifiers changed from: protected */
    public void engineSetMode(String str) throws NoSuchAlgorithmException {
        throw new NoSuchAlgorithmException("can't support mode " + str);
    }

    /* access modifiers changed from: protected */
    public void engineSetPadding(String str) throws NoSuchPaddingException {
        throw new NoSuchPaddingException("Padding " + str + " unknown.");
    }

    /* access modifiers changed from: protected */
    public Key engineUnwrap(byte[] bArr, String str, int i10) throws InvalidKeyException, NoSuchAlgorithmException {
        try {
            l0 l0Var = this.f99328g;
            byte[] engineDoFinal = l0Var == null ? engineDoFinal(bArr, 0, bArr.length) : l0Var.d(bArr, 0, bArr.length);
            if (i10 == 3) {
                return new SecretKeySpec(engineDoFinal, str);
            }
            if (!str.equals("") || i10 != 2) {
                try {
                    KeyFactory b10 = this.f99333l.b(str);
                    if (i10 == 1) {
                        return b10.generatePublic(new X509EncodedKeySpec(engineDoFinal));
                    }
                    if (i10 == 2) {
                        return b10.generatePrivate(new PKCS8EncodedKeySpec(engineDoFinal));
                    }
                    throw new InvalidKeyException("Unknown key type " + i10);
                } catch (NoSuchProviderException e10) {
                    throw new InvalidKeyException("Unknown key type " + e10.getMessage());
                } catch (InvalidKeySpecException e11) {
                    throw new InvalidKeyException("Unknown key type " + e11.getMessage());
                }
            } else {
                try {
                    u K = u.K(engineDoFinal);
                    PrivateKey privateKey = BouncyCastleProvider.getPrivateKey(K);
                    if (privateKey != null) {
                        return privateKey;
                    }
                    throw new InvalidKeyException("algorithm " + K.S().J() + " not supported");
                } catch (Exception unused) {
                    throw new InvalidKeyException("Invalid key encoding.");
                }
            }
        } catch (InvalidCipherTextException e12) {
            throw new InvalidKeyException(e12.getMessage());
        } catch (BadPaddingException e13) {
            throw new InvalidKeyException(e13.getMessage());
        } catch (IllegalBlockSizeException e14) {
            throw new InvalidKeyException(e14.getMessage());
        }
    }

    /* access modifiers changed from: protected */
    public int engineUpdate(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws ShortBufferException {
        a aVar = this.f99331j;
        if (aVar != null) {
            aVar.write(bArr, i10, i11);
            return 0;
        }
        throw new IllegalStateException("not supported in a wrapping mode");
    }

    /* access modifiers changed from: protected */
    public byte[] engineUpdate(byte[] bArr, int i10, int i11) {
        a aVar = this.f99331j;
        if (aVar != null) {
            aVar.write(bArr, i10, i11);
            return null;
        }
        throw new IllegalStateException("not supported in a wrapping mode");
    }

    /* access modifiers changed from: protected */
    public byte[] engineWrap(Key key) throws IllegalBlockSizeException, InvalidKeyException {
        byte[] encoded = key.getEncoded();
        if (encoded != null) {
            try {
                l0 l0Var = this.f99328g;
                return l0Var == null ? engineDoFinal(encoded, 0, encoded.length) : l0Var.c(encoded, 0, encoded.length);
            } catch (BadPaddingException e10) {
                throw new IllegalBlockSizeException(e10.getMessage());
            }
        } else {
            throw new InvalidKeyException("Cannot wrap key, null encoding.");
        }
    }
}
