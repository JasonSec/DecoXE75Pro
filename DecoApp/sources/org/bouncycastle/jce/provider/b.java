package org.bouncycastle.jce.provider;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEParameterSpec;
import javax.crypto.spec.RC2ParameterSpec;
import javax.crypto.spec.RC5ParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.engines.n1;
import org.bouncycastle.crypto.engines.s;
import org.bouncycastle.crypto.engines.t;
import org.bouncycastle.crypto.h;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.modes.x;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.params.a2;
import org.bouncycastle.crypto.params.b2;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.jcajce.provider.symmetric.util.BCPBEKey;
import org.bouncycastle.jce.provider.d;
import org.bouncycastle.util.Strings;

public class b implements d {

    /* renamed from: h  reason: collision with root package name */
    private Class[] f99629h = {IvParameterSpec.class, PBEParameterSpec.class, RC2ParameterSpec.class, RC5ParameterSpec.class};

    /* renamed from: i  reason: collision with root package name */
    private h f99630i;

    /* renamed from: j  reason: collision with root package name */
    private v1 f99631j;

    /* renamed from: k  reason: collision with root package name */
    private int f99632k = 2;

    /* renamed from: l  reason: collision with root package name */
    private int f99633l = 1;

    /* renamed from: m  reason: collision with root package name */
    private int f99634m;

    /* renamed from: n  reason: collision with root package name */
    private int f99635n;

    /* renamed from: o  reason: collision with root package name */
    private int f99636o = 0;

    /* renamed from: p  reason: collision with root package name */
    private AlgorithmParameters f99637p = null;

    public static class a extends b {
        public a() {
            super(new org.bouncycastle.crypto.modes.c(new s()), 0, 0, 64, 64);
        }
    }

    /* renamed from: org.bouncycastle.jce.provider.b$b  reason: collision with other inner class name */
    public static class C0662b extends b {
        public C0662b() {
            super(new org.bouncycastle.crypto.modes.c(new s()), 0, 1, 64, 64);
        }
    }

    public static class c extends b {
        public c() {
            super(new org.bouncycastle.crypto.modes.c(new t()), 2, 1, 128, 64);
        }
    }

    public static class d extends b {
        public d() {
            super(new org.bouncycastle.crypto.modes.c(new t()), 2, 1, 192, 64);
        }
    }

    public static class e extends b {
        public e() {
            super(new org.bouncycastle.crypto.modes.c(new t()), 3, 1, 192, 64);
        }
    }

    public static class f extends b {
        public f() {
            super(new org.bouncycastle.crypto.modes.c(new n1()), 3, 1, 256, 128);
        }
    }

    protected b(org.bouncycastle.crypto.f fVar) {
        this.f99630i = new org.bouncycastle.crypto.paddings.e(fVar);
    }

    protected b(org.bouncycastle.crypto.f fVar, int i10, int i11, int i12, int i13) {
        this.f99630i = new org.bouncycastle.crypto.paddings.e(fVar);
        this.f99632k = i10;
        this.f99633l = i11;
        this.f99634m = i12;
        this.f99635n = i13;
    }

    /* access modifiers changed from: protected */
    public int a(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws IllegalBlockSizeException, BadPaddingException {
        int h10 = i11 != 0 ? this.f99630i.h(bArr, i10, i11, bArr2, i12) : 0;
        try {
            return h10 + this.f99630i.a(bArr2, i12 + h10);
        } catch (DataLengthException e10) {
            throw new IllegalBlockSizeException(e10.getMessage());
        } catch (InvalidCipherTextException e11) {
            throw new BadPaddingException(e11.getMessage());
        }
    }

    /* access modifiers changed from: protected */
    public byte[] b(byte[] bArr, int i10, int i11) throws IllegalBlockSizeException, BadPaddingException {
        byte[] bArr2 = new byte[f(i11)];
        int h10 = i11 != 0 ? this.f99630i.h(bArr, i10, i11, bArr2, 0) : 0;
        try {
            int a10 = h10 + this.f99630i.a(bArr2, h10);
            byte[] bArr3 = new byte[a10];
            System.arraycopy(bArr2, 0, bArr3, 0, a10);
            return bArr3;
        } catch (DataLengthException e10) {
            throw new IllegalBlockSizeException(e10.getMessage());
        } catch (InvalidCipherTextException e11) {
            throw new BadPaddingException(e11.getMessage());
        }
    }

    /* access modifiers changed from: protected */
    public int c() {
        return this.f99630i.b();
    }

    /* access modifiers changed from: protected */
    public byte[] d() {
        v1 v1Var = this.f99631j;
        if (v1Var != null) {
            return v1Var.a();
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public int e(Key key) {
        return key.getEncoded().length;
    }

    /* access modifiers changed from: protected */
    public int f(int i10) {
        return this.f99630i.c(i10);
    }

    /* access modifiers changed from: protected */
    public AlgorithmParameters g() {
        if (this.f99637p == null && this.f99631j != null) {
            String b10 = this.f99630i.d().b();
            if (b10.indexOf(47) >= 0) {
                b10 = b10.substring(0, b10.indexOf(47));
            }
            try {
                AlgorithmParameters instance = AlgorithmParameters.getInstance(b10, BouncyCastleProvider.PROVIDER_NAME);
                this.f99637p = instance;
                instance.init(this.f99631j.a());
            } catch (Exception e10) {
                throw new RuntimeException(e10.toString());
            }
        }
        return this.f99637p;
    }

    /* access modifiers changed from: protected */
    public void h(int i10, Key key, AlgorithmParameters algorithmParameters, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        AlgorithmParameterSpec algorithmParameterSpec = null;
        if (algorithmParameters != null) {
            int i11 = 0;
            while (true) {
                Class[] clsArr = this.f99629h;
                if (i11 == clsArr.length) {
                    break;
                }
                try {
                    algorithmParameterSpec = algorithmParameters.getParameterSpec(clsArr[i11]);
                    break;
                } catch (Exception unused) {
                    i11++;
                }
            }
            if (algorithmParameterSpec == null) {
                throw new InvalidAlgorithmParameterException("can't handle parameter " + algorithmParameters.toString());
            }
        }
        this.f99637p = algorithmParameters;
        j(i10, key, algorithmParameterSpec, secureRandom);
    }

    /* access modifiers changed from: protected */
    public void i(int i10, Key key, SecureRandom secureRandom) throws InvalidKeyException {
        try {
            j(i10, key, (AlgorithmParameterSpec) null, secureRandom);
        } catch (InvalidAlgorithmParameterException e10) {
            throw new IllegalArgumentException(e10.getMessage());
        }
    }

    /* access modifiers changed from: protected */
    public void j(int i10, Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        org.bouncycastle.crypto.params.n1 n1Var;
        v1 v1Var;
        v1 v1Var2;
        org.bouncycastle.crypto.params.n1 n1Var2;
        if (key instanceof BCPBEKey) {
            k c10 = d.a.c((BCPBEKey) key, algorithmParameterSpec, this.f99632k, this.f99633l, this.f99630i.d().b(), this.f99634m, this.f99635n);
            n1Var = c10;
            if (this.f99635n != 0) {
                this.f99631j = (v1) c10;
                n1Var = c10;
            }
        } else {
            if (algorithmParameterSpec == null) {
                n1Var2 = new org.bouncycastle.crypto.params.n1(key.getEncoded());
            } else {
                if (!(algorithmParameterSpec instanceof IvParameterSpec)) {
                    if (algorithmParameterSpec instanceof RC2ParameterSpec) {
                        RC2ParameterSpec rC2ParameterSpec = (RC2ParameterSpec) algorithmParameterSpec;
                        a2 a2Var = new a2(key.getEncoded(), rC2ParameterSpec.getEffectiveKeyBits());
                        v1Var2 = a2Var;
                        if (rC2ParameterSpec.getIV() != null) {
                            v1Var2 = a2Var;
                            if (this.f99636o != 0) {
                                v1Var = new v1(a2Var, rC2ParameterSpec.getIV());
                            }
                        }
                    } else if (algorithmParameterSpec instanceof RC5ParameterSpec) {
                        RC5ParameterSpec rC5ParameterSpec = (RC5ParameterSpec) algorithmParameterSpec;
                        b2 b2Var = new b2(key.getEncoded(), rC5ParameterSpec.getRounds());
                        if (rC5ParameterSpec.getWordSize() == 32) {
                            v1Var2 = b2Var;
                            if (rC5ParameterSpec.getIV() != null) {
                                v1Var2 = b2Var;
                                if (this.f99636o != 0) {
                                    v1Var = new v1(b2Var, rC5ParameterSpec.getIV());
                                }
                            }
                        } else {
                            throw new IllegalArgumentException("can only accept RC5 word size 32 (at the moment...)");
                        }
                    } else {
                        throw new InvalidAlgorithmParameterException("unknown parameter type.");
                    }
                    this.f99631j = v1Var;
                    n1Var = v1Var;
                } else if (this.f99636o != 0) {
                    v1 v1Var3 = new v1(new org.bouncycastle.crypto.params.n1(key.getEncoded()), ((IvParameterSpec) algorithmParameterSpec).getIV());
                    this.f99631j = v1Var3;
                    v1Var2 = v1Var3;
                } else {
                    n1Var2 = new org.bouncycastle.crypto.params.n1(key.getEncoded());
                }
                n1Var = v1Var2;
            }
            n1Var = n1Var2;
        }
        v1 v1Var4 = n1Var;
        if (this.f99636o != 0) {
            boolean z10 = n1Var instanceof v1;
            v1Var4 = n1Var;
            if (!z10) {
                if (secureRandom == null) {
                    secureRandom = n.f();
                }
                if (i10 == 1 || i10 == 3) {
                    byte[] bArr = new byte[this.f99636o];
                    secureRandom.nextBytes(bArr);
                    v1 v1Var5 = new v1(n1Var, bArr);
                    this.f99631j = v1Var5;
                    v1Var4 = v1Var5;
                } else {
                    throw new InvalidAlgorithmParameterException("no IV set when one expected");
                }
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        System.out.println("eeek!");
                        return;
                    }
                }
            }
            this.f99630i.f(false, v1Var4);
            return;
        }
        this.f99630i.f(true, v1Var4);
    }

    /* access modifiers changed from: protected */
    public void k(String str) {
        org.bouncycastle.crypto.paddings.e eVar;
        org.bouncycastle.crypto.paddings.e eVar2;
        String o10 = Strings.o(str);
        if (o10.equals("ECB")) {
            this.f99636o = 0;
            eVar = new org.bouncycastle.crypto.paddings.e(this.f99630i.d());
        } else if (o10.equals("CBC")) {
            this.f99636o = this.f99630i.d().getBlockSize();
            eVar = new org.bouncycastle.crypto.paddings.e(new org.bouncycastle.crypto.modes.c(this.f99630i.d()));
        } else {
            if (o10.startsWith("OFB")) {
                this.f99636o = this.f99630i.d().getBlockSize();
                if (o10.length() != 3) {
                    eVar2 = new org.bouncycastle.crypto.paddings.e(new x(this.f99630i.d(), Integer.parseInt(o10.substring(3))));
                } else {
                    eVar = new org.bouncycastle.crypto.paddings.e(new x(this.f99630i.d(), this.f99630i.b() * 8));
                }
            } else if (o10.startsWith("CFB")) {
                this.f99636o = this.f99630i.d().getBlockSize();
                if (o10.length() != 3) {
                    eVar2 = new org.bouncycastle.crypto.paddings.e(new org.bouncycastle.crypto.modes.e(this.f99630i.d(), Integer.parseInt(o10.substring(3))));
                } else {
                    eVar = new org.bouncycastle.crypto.paddings.e(new org.bouncycastle.crypto.modes.e(this.f99630i.d(), this.f99630i.b() * 8));
                }
            } else {
                throw new IllegalArgumentException("can't support mode " + str);
            }
            this.f99630i = eVar2;
            return;
        }
        this.f99630i = eVar;
    }

    /* access modifiers changed from: protected */
    public void l(String str) throws NoSuchPaddingException {
        h eVar;
        String o10 = Strings.o(str);
        if (o10.equals("NOPADDING")) {
            eVar = new h(this.f99630i.d());
        } else if (o10.equals("PKCS5PADDING") || o10.equals("PKCS7PADDING") || o10.equals("ISO10126PADDING")) {
            eVar = new org.bouncycastle.crypto.paddings.e(this.f99630i.d());
        } else if (o10.equals("WITHCTS")) {
            eVar = new org.bouncycastle.crypto.modes.f(this.f99630i.d());
        } else {
            throw new NoSuchPaddingException("Padding " + str + " unknown.");
        }
        this.f99630i = eVar;
    }

    /* access modifiers changed from: protected */
    public Key m(byte[] bArr, String str, int i10) throws InvalidKeyException {
        try {
            byte[] b10 = b(bArr, 0, bArr.length);
            if (i10 == 3) {
                return new SecretKeySpec(b10, str);
            }
            try {
                KeyFactory instance = KeyFactory.getInstance(str, BouncyCastleProvider.PROVIDER_NAME);
                if (i10 == 1) {
                    return instance.generatePublic(new X509EncodedKeySpec(b10));
                }
                if (i10 == 2) {
                    return instance.generatePrivate(new PKCS8EncodedKeySpec(b10));
                }
                throw new InvalidKeyException("Unknown key type " + i10);
            } catch (NoSuchProviderException e10) {
                throw new InvalidKeyException("Unknown key type " + e10.getMessage());
            } catch (NoSuchAlgorithmException e11) {
                throw new InvalidKeyException("Unknown key type " + e11.getMessage());
            } catch (InvalidKeySpecException e12) {
                throw new InvalidKeyException("Unknown key type " + e12.getMessage());
            }
        } catch (BadPaddingException e13) {
            throw new InvalidKeyException(e13.getMessage());
        } catch (IllegalBlockSizeException e14) {
            throw new InvalidKeyException(e14.getMessage());
        }
    }

    /* access modifiers changed from: protected */
    public int n(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        return this.f99630i.h(bArr, i10, i11, bArr2, i12);
    }

    /* access modifiers changed from: protected */
    public byte[] o(byte[] bArr, int i10, int i11) {
        int e10 = this.f99630i.e(i11);
        if (e10 > 0) {
            byte[] bArr2 = new byte[e10];
            this.f99630i.h(bArr, i10, i11, bArr2, 0);
            return bArr2;
        }
        this.f99630i.h(bArr, i10, i11, (byte[]) null, 0);
        return null;
    }

    /* access modifiers changed from: protected */
    public byte[] p(Key key) throws IllegalBlockSizeException, InvalidKeyException {
        byte[] encoded = key.getEncoded();
        if (encoded != null) {
            try {
                return b(encoded, 0, encoded.length);
            } catch (BadPaddingException e10) {
                throw new IllegalBlockSizeException(e10.getMessage());
            }
        } else {
            throw new InvalidKeyException("Cannot wrap key, null encoding.");
        }
    }
}
