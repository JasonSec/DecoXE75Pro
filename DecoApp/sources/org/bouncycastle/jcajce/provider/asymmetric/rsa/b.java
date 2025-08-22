package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.interfaces.RSAKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import java.security.spec.MGF1ParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.engines.x0;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.crypto.s;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi;
import org.bouncycastle.jcajce.provider.util.BadBlockException;
import org.bouncycastle.util.Strings;

public class b extends BaseCipherSpi {

    /* renamed from: g  reason: collision with root package name */
    private final org.bouncycastle.jcajce.util.d f99020g = new org.bouncycastle.jcajce.util.b();

    /* renamed from: h  reason: collision with root package name */
    private org.bouncycastle.crypto.b f99021h;

    /* renamed from: i  reason: collision with root package name */
    private AlgorithmParameterSpec f99022i;

    /* renamed from: j  reason: collision with root package name */
    private AlgorithmParameters f99023j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f99024k = false;

    /* renamed from: l  reason: collision with root package name */
    private boolean f99025l = false;

    /* renamed from: m  reason: collision with root package name */
    private BaseCipherSpi.a f99026m = new BaseCipherSpi.a();

    public static class a extends b {
        public a() {
            super((org.bouncycastle.crypto.b) new co.a(new x0()));
        }
    }

    /* renamed from: org.bouncycastle.jcajce.provider.asymmetric.rsa.b$b  reason: collision with other inner class name */
    public static class C0633b extends b {
        public C0633b() {
            super((org.bouncycastle.crypto.b) new x0());
        }
    }

    public static class c extends b {
        public c() {
            super(OAEPParameterSpec.DEFAULT);
        }
    }

    public static class d extends b {
        public d() {
            super((org.bouncycastle.crypto.b) new co.c(new x0()));
        }
    }

    public static class e extends b {
        public e() {
            super(false, true, new co.c(new x0()));
        }
    }

    public static class f extends b {
        public f() {
            super(true, false, new co.c(new x0()));
        }
    }

    public b(OAEPParameterSpec oAEPParameterSpec) {
        try {
            c(oAEPParameterSpec);
        } catch (NoSuchPaddingException e10) {
            throw new IllegalArgumentException(e10.getMessage());
        }
    }

    public b(org.bouncycastle.crypto.b bVar) {
        this.f99021h = bVar;
    }

    public b(boolean z10, boolean z11, org.bouncycastle.crypto.b bVar) {
        this.f99024k = z10;
        this.f99025l = z11;
        this.f99021h = bVar;
    }

    private byte[] b() throws BadPaddingException {
        try {
            byte[] d10 = this.f99021h.d(this.f99026m.c(), 0, this.f99026m.size());
            this.f99026m.a();
            return d10;
        } catch (InvalidCipherTextException e10) {
            throw new BadBlockException("unable to decrypt block", e10);
        } catch (ArrayIndexOutOfBoundsException e11) {
            throw new BadBlockException("unable to decrypt block", e11);
        } catch (Throwable th2) {
            this.f99026m.a();
            throw th2;
        }
    }

    private void c(OAEPParameterSpec oAEPParameterSpec) throws NoSuchPaddingException {
        MGF1ParameterSpec mGF1ParameterSpec = (MGF1ParameterSpec) oAEPParameterSpec.getMGFParameters();
        s a10 = org.bouncycastle.jcajce.provider.util.d.a(mGF1ParameterSpec.getDigestAlgorithm());
        if (a10 != null) {
            this.f99021h = new co.b(new x0(), a10, ((PSource.PSpecified) oAEPParameterSpec.getPSource()).getValue());
            this.f99022i = oAEPParameterSpec;
            return;
        }
        throw new NoSuchPaddingException("no match on OAEP constructor for digest algorithm: " + mGF1ParameterSpec.getDigestAlgorithm());
    }

    /* access modifiers changed from: protected */
    public int engineDoFinal(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws IllegalBlockSizeException, BadPaddingException, ShortBufferException {
        if (engineGetOutputSize(i11) + i12 <= bArr2.length) {
            if (bArr != null) {
                this.f99026m.write(bArr, i10, i11);
            }
            if (this.f99021h instanceof x0) {
                if (this.f99026m.size() > this.f99021h.c() + 1) {
                    throw new ArrayIndexOutOfBoundsException("too much data for RSA block");
                }
            } else if (this.f99026m.size() > this.f99021h.c()) {
                throw new ArrayIndexOutOfBoundsException("too much data for RSA block");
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
            this.f99026m.write(bArr, i10, i11);
        }
        if (this.f99021h instanceof x0) {
            if (this.f99026m.size() > this.f99021h.c() + 1) {
                throw new ArrayIndexOutOfBoundsException("too much data for RSA block");
            }
        } else if (this.f99026m.size() > this.f99021h.c()) {
            throw new ArrayIndexOutOfBoundsException("too much data for RSA block");
        }
        return b();
    }

    /* access modifiers changed from: protected */
    public int engineGetBlockSize() {
        try {
            return this.f99021h.c();
        } catch (NullPointerException unused) {
            throw new IllegalStateException("RSA Cipher not initialised");
        }
    }

    /* access modifiers changed from: protected */
    public int engineGetKeySize(Key key) {
        RSAKey rSAKey;
        if (key instanceof RSAPrivateKey) {
            rSAKey = (RSAPrivateKey) key;
        } else if (key instanceof RSAPublicKey) {
            rSAKey = (RSAPublicKey) key;
        } else {
            throw new IllegalArgumentException("not an RSA key!");
        }
        return rSAKey.getModulus().bitLength();
    }

    /* access modifiers changed from: protected */
    public int engineGetOutputSize(int i10) {
        try {
            return this.f99021h.b();
        } catch (NullPointerException unused) {
            throw new IllegalStateException("RSA Cipher not initialised");
        }
    }

    /* access modifiers changed from: protected */
    public AlgorithmParameters engineGetParameters() {
        if (this.f99023j == null && this.f99022i != null) {
            try {
                AlgorithmParameters v10 = this.f99020g.v("OAEP");
                this.f99023j = v10;
                v10.init(this.f99022i);
            } catch (Exception e10) {
                throw new RuntimeException(e10.toString());
            }
        }
        return this.f99023j;
    }

    /* access modifiers changed from: protected */
    public void engineInit(int i10, Key key, AlgorithmParameters algorithmParameters, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        AlgorithmParameterSpec algorithmParameterSpec;
        if (algorithmParameters != null) {
            try {
                algorithmParameterSpec = algorithmParameters.getParameterSpec(OAEPParameterSpec.class);
            } catch (InvalidParameterSpecException e10) {
                throw new InvalidAlgorithmParameterException("cannot recognise parameters: " + e10.toString(), e10);
            }
        } else {
            algorithmParameterSpec = null;
        }
        this.f99023j = algorithmParameters;
        engineInit(i10, key, algorithmParameterSpec, secureRandom);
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
        w1 w1Var2;
        if (algorithmParameterSpec == null || (algorithmParameterSpec instanceof OAEPParameterSpec)) {
            if (key instanceof RSAPublicKey) {
                if (!this.f99025l || i10 != 1) {
                    w1Var = h.d((RSAPublicKey) key);
                } else {
                    throw new InvalidKeyException("mode 1 requires RSAPrivateKey");
                }
            } else if (!(key instanceof RSAPrivateKey)) {
                throw new InvalidKeyException("unknown key type passed to RSA");
            } else if (!this.f99024k || i10 != 1) {
                w1Var = h.c((RSAPrivateKey) key);
            } else {
                throw new InvalidKeyException("mode 2 requires RSAPublicKey");
            }
            if (algorithmParameterSpec != null) {
                OAEPParameterSpec oAEPParameterSpec = (OAEPParameterSpec) algorithmParameterSpec;
                this.f99022i = algorithmParameterSpec;
                if (!oAEPParameterSpec.getMGFAlgorithm().equalsIgnoreCase("MGF1") && !oAEPParameterSpec.getMGFAlgorithm().equals(org.bouncycastle.asn1.pkcs.s.f96810g5.d0())) {
                    throw new InvalidAlgorithmParameterException("unknown mask generation function specified");
                } else if (oAEPParameterSpec.getMGFParameters() instanceof MGF1ParameterSpec) {
                    s a10 = org.bouncycastle.jcajce.provider.util.d.a(oAEPParameterSpec.getDigestAlgorithm());
                    if (a10 != null) {
                        MGF1ParameterSpec mGF1ParameterSpec = (MGF1ParameterSpec) oAEPParameterSpec.getMGFParameters();
                        s a11 = org.bouncycastle.jcajce.provider.util.d.a(mGF1ParameterSpec.getDigestAlgorithm());
                        if (a11 != null) {
                            this.f99021h = new co.b(new x0(), a10, a11, ((PSource.PSpecified) oAEPParameterSpec.getPSource()).getValue());
                        } else {
                            throw new InvalidAlgorithmParameterException("no match on MGF digest algorithm: " + mGF1ParameterSpec.getDigestAlgorithm());
                        }
                    } else {
                        throw new InvalidAlgorithmParameterException("no match on digest algorithm: " + oAEPParameterSpec.getDigestAlgorithm());
                    }
                } else {
                    throw new InvalidAlgorithmParameterException("unkown MGF parameters");
                }
            }
            if (!(this.f99021h instanceof x0)) {
                if (secureRandom == null) {
                    w1Var2 = new w1(w1Var, n.f());
                }
                w1Var = w1Var2;
            }
            this.f99026m.reset();
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            throw new InvalidParameterException("unknown opmode " + i10 + " passed to RSA");
                        }
                    }
                }
                this.f99021h.a(false, w1Var);
                return;
            }
            this.f99021h.a(true, w1Var);
            return;
        }
        throw new InvalidAlgorithmParameterException("unknown parameter type: " + algorithmParameterSpec.getClass().getName());
    }

    /* access modifiers changed from: protected */
    public void engineSetMode(String str) throws NoSuchAlgorithmException {
        String o10 = Strings.o(str);
        if (!o10.equals("NONE") && !o10.equals("ECB")) {
            if (o10.equals(TerminalMeta.ANDROID)) {
                this.f99025l = true;
                this.f99024k = false;
            } else if (o10.equals("2")) {
                this.f99025l = false;
                this.f99024k = true;
            } else {
                throw new NoSuchAlgorithmException("can't support mode " + str);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void engineSetPadding(String str) throws NoSuchPaddingException {
        OAEPParameterSpec oAEPParameterSpec;
        org.bouncycastle.crypto.b aVar;
        String o10 = Strings.o(str);
        if (o10.equals("NOPADDING")) {
            aVar = new x0();
        } else if (o10.equals("PKCS1PADDING")) {
            aVar = new co.c(new x0());
        } else if (o10.equals("ISO9796-1PADDING")) {
            aVar = new co.a(new x0());
        } else {
            if (o10.equals("OAEPWITHMD5ANDMGF1PADDING")) {
                oAEPParameterSpec = new OAEPParameterSpec("MD5", "MGF1", new MGF1ParameterSpec("MD5"), PSource.PSpecified.DEFAULT);
            } else if (o10.equals("OAEPPADDING") || o10.equals("OAEPWITHSHA1ANDMGF1PADDING") || o10.equals("OAEPWITHSHA-1ANDMGF1PADDING")) {
                oAEPParameterSpec = OAEPParameterSpec.DEFAULT;
            } else if (o10.equals("OAEPWITHSHA224ANDMGF1PADDING") || o10.equals("OAEPWITHSHA-224ANDMGF1PADDING")) {
                oAEPParameterSpec = new OAEPParameterSpec("SHA-224", "MGF1", new MGF1ParameterSpec("SHA-224"), PSource.PSpecified.DEFAULT);
            } else if (o10.equals("OAEPWITHSHA256ANDMGF1PADDING") || o10.equals("OAEPWITHSHA-256ANDMGF1PADDING")) {
                oAEPParameterSpec = new OAEPParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, PSource.PSpecified.DEFAULT);
            } else if (o10.equals("OAEPWITHSHA384ANDMGF1PADDING") || o10.equals("OAEPWITHSHA-384ANDMGF1PADDING")) {
                oAEPParameterSpec = new OAEPParameterSpec("SHA-384", "MGF1", MGF1ParameterSpec.SHA384, PSource.PSpecified.DEFAULT);
            } else if (o10.equals("OAEPWITHSHA512ANDMGF1PADDING") || o10.equals("OAEPWITHSHA-512ANDMGF1PADDING")) {
                oAEPParameterSpec = new OAEPParameterSpec("SHA-512", "MGF1", MGF1ParameterSpec.SHA512, PSource.PSpecified.DEFAULT);
            } else if (o10.equals("OAEPWITHSHA3-224ANDMGF1PADDING")) {
                oAEPParameterSpec = new OAEPParameterSpec(org.apache.commons.codec.digest.f.f94475j, "MGF1", new MGF1ParameterSpec(org.apache.commons.codec.digest.f.f94475j), PSource.PSpecified.DEFAULT);
            } else if (o10.equals("OAEPWITHSHA3-256ANDMGF1PADDING")) {
                oAEPParameterSpec = new OAEPParameterSpec("SHA3-256", "MGF1", new MGF1ParameterSpec("SHA3-256"), PSource.PSpecified.DEFAULT);
            } else if (o10.equals("OAEPWITHSHA3-384ANDMGF1PADDING")) {
                oAEPParameterSpec = new OAEPParameterSpec(org.apache.commons.codec.digest.f.f94477l, "MGF1", new MGF1ParameterSpec(org.apache.commons.codec.digest.f.f94477l), PSource.PSpecified.DEFAULT);
            } else if (o10.equals("OAEPWITHSHA3-512ANDMGF1PADDING")) {
                oAEPParameterSpec = new OAEPParameterSpec(org.apache.commons.codec.digest.f.f94478m, "MGF1", new MGF1ParameterSpec(org.apache.commons.codec.digest.f.f94478m), PSource.PSpecified.DEFAULT);
            } else {
                throw new NoSuchPaddingException(str + " unavailable with RSA.");
            }
            c(oAEPParameterSpec);
            return;
        }
        this.f99021h = aVar;
    }

    /* access modifiers changed from: protected */
    public int engineUpdate(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        this.f99026m.write(bArr, i10, i11);
        if (this.f99021h instanceof x0) {
            if (this.f99026m.size() <= this.f99021h.c() + 1) {
                return 0;
            }
            throw new ArrayIndexOutOfBoundsException("too much data for RSA block");
        } else if (this.f99026m.size() <= this.f99021h.c()) {
            return 0;
        } else {
            throw new ArrayIndexOutOfBoundsException("too much data for RSA block");
        }
    }

    /* access modifiers changed from: protected */
    public byte[] engineUpdate(byte[] bArr, int i10, int i11) {
        this.f99026m.write(bArr, i10, i11);
        if (this.f99021h instanceof x0) {
            if (this.f99026m.size() <= this.f99021h.c() + 1) {
                return null;
            }
            throw new ArrayIndexOutOfBoundsException("too much data for RSA block");
        } else if (this.f99026m.size() <= this.f99021h.c()) {
            return null;
        } else {
            throw new ArrayIndexOutOfBoundsException("too much data for RSA block");
        }
    }
}
