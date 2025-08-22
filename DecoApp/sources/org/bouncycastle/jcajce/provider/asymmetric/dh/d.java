package org.bouncycastle.jcajce.provider.asymmetric.dh;

import java.io.ByteArrayOutputStream;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.CipherSpi;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;
import javax.crypto.interfaces.DHKey;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.interfaces.DHPublicKey;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.engines.h0;
import org.bouncycastle.crypto.engines.t;
import org.bouncycastle.crypto.generators.j;
import org.bouncycastle.crypto.generators.u;
import org.bouncycastle.crypto.generators.z;
import org.bouncycastle.crypto.h;
import org.bouncycastle.crypto.macs.k;
import org.bouncycastle.crypto.paddings.e;
import org.bouncycastle.crypto.params.h1;
import org.bouncycastle.crypto.params.m;
import org.bouncycastle.crypto.params.n;
import org.bouncycastle.crypto.params.q;
import org.bouncycastle.crypto.params.s;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.crypto.util.f;
import org.bouncycastle.crypto.x;
import org.bouncycastle.jcajce.provider.util.BadBlockException;
import org.bouncycastle.jce.interfaces.IESKey;
import org.bouncycastle.jce.spec.r;
import org.bouncycastle.util.Strings;

public class d extends CipherSpi {

    /* renamed from: a  reason: collision with root package name */
    private final org.bouncycastle.jcajce.util.d f98810a = new org.bouncycastle.jcajce.util.b();

    /* renamed from: b  reason: collision with root package name */
    private final int f98811b;

    /* renamed from: c  reason: collision with root package name */
    private h0 f98812c;

    /* renamed from: d  reason: collision with root package name */
    private int f98813d = -1;

    /* renamed from: e  reason: collision with root package name */
    private ByteArrayOutputStream f98814e = new ByteArrayOutputStream();

    /* renamed from: f  reason: collision with root package name */
    private AlgorithmParameters f98815f = null;

    /* renamed from: g  reason: collision with root package name */
    private r f98816g = null;

    /* renamed from: h  reason: collision with root package name */
    private org.bouncycastle.crypto.params.c f98817h;

    /* renamed from: i  reason: collision with root package name */
    private SecureRandom f98818i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f98819j = false;

    /* renamed from: k  reason: collision with root package name */
    private org.bouncycastle.crypto.params.c f98820k = null;

    class a implements x {
        a() {
        }

        public byte[] a(org.bouncycastle.crypto.params.c cVar) {
            int bitLength = (((n) cVar).f().f().bitLength() + 7) / 8;
            byte[] bArr = new byte[bitLength];
            byte[] c10 = org.bouncycastle.util.b.c(((s) cVar).g());
            if (c10.length <= bitLength) {
                System.arraycopy(c10, 0, bArr, bitLength - c10.length, c10.length);
                return bArr;
            }
            throw new IllegalArgumentException("Senders's public key longer than expected.");
        }
    }

    public static class b extends d {
        public b() {
            super(new h0(new org.bouncycastle.crypto.agreement.b(), new z(f.c()), new k(f.c())));
        }
    }

    public static class c extends d {
        public c() {
            super(new h0(new org.bouncycastle.crypto.agreement.b(), new z(f.c()), new k(f.c()), new e(new org.bouncycastle.crypto.modes.c(new org.bouncycastle.crypto.engines.a()))), 16);
        }
    }

    /* renamed from: org.bouncycastle.jcajce.provider.asymmetric.dh.d$d  reason: collision with other inner class name */
    public static class C0622d extends d {
        public C0622d() {
            super(new h0(new org.bouncycastle.crypto.agreement.b(), new z(f.c()), new k(f.c()), new e(new org.bouncycastle.crypto.modes.c(new t()))), 8);
        }
    }

    public d(h0 h0Var) {
        this.f98812c = h0Var;
        this.f98811b = 0;
    }

    public d(h0 h0Var, int i10) {
        this.f98812c = h0Var;
        this.f98811b = i10;
    }

    public int engineDoFinal(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws ShortBufferException, IllegalBlockSizeException, BadPaddingException {
        byte[] engineDoFinal = engineDoFinal(bArr, i10, i11);
        System.arraycopy(engineDoFinal, 0, bArr2, i12, engineDoFinal.length);
        return engineDoFinal.length;
    }

    public byte[] engineDoFinal(byte[] bArr, int i10, int i11) throws IllegalBlockSizeException, BadPaddingException {
        if (i11 != 0) {
            this.f98814e.write(bArr, i10, i11);
        }
        byte[] byteArray = this.f98814e.toByteArray();
        this.f98814e.reset();
        org.bouncycastle.crypto.k h1Var = new h1(this.f98816g.b(), this.f98816g.c(), this.f98816g.d(), this.f98816g.a());
        if (this.f98816g.e() != null) {
            h1Var = new v1(h1Var, this.f98816g.e());
        }
        q f10 = ((n) this.f98817h).f();
        org.bouncycastle.crypto.params.c cVar = this.f98820k;
        if (cVar != null) {
            try {
                int i12 = this.f98813d;
                if (i12 != 1) {
                    if (i12 != 3) {
                        this.f98812c.i(false, this.f98817h, cVar, h1Var);
                        return this.f98812c.j(byteArray, 0, byteArray.length);
                    }
                }
                this.f98812c.i(true, cVar, this.f98817h, h1Var);
                return this.f98812c.j(byteArray, 0, byteArray.length);
            } catch (Exception e10) {
                throw new BadBlockException("unable to process block", e10);
            }
        } else {
            int i13 = this.f98813d;
            if (i13 == 1 || i13 == 3) {
                j jVar = new j();
                jVar.a(new m(this.f98818i, f10));
                try {
                    this.f98812c.h(this.f98817h, h1Var, new u(jVar, new a()));
                    return this.f98812c.j(byteArray, 0, byteArray.length);
                } catch (Exception e11) {
                    throw new BadBlockException("unable to process block", e11);
                }
            } else if (i13 == 2 || i13 == 4) {
                try {
                    h0 h0Var = this.f98812c;
                    org.bouncycastle.crypto.params.c cVar2 = this.f98817h;
                    h0Var.g(cVar2, h1Var, new go.a(((n) cVar2).f()));
                    return this.f98812c.j(byteArray, 0, byteArray.length);
                } catch (InvalidCipherTextException e12) {
                    throw new BadBlockException("unable to process block", e12);
                }
            } else {
                throw new IllegalStateException("IESCipher not initialised");
            }
        }
    }

    public int engineGetBlockSize() {
        if (this.f98812c.d() != null) {
            return this.f98812c.d().b();
        }
        return 0;
    }

    public byte[] engineGetIV() {
        r rVar = this.f98816g;
        if (rVar != null) {
            return rVar.e();
        }
        return null;
    }

    public int engineGetKeySize(Key key) {
        if (key instanceof DHKey) {
            return ((DHKey) key).getParams().getP().bitLength();
        }
        throw new IllegalArgumentException("not a DH key");
    }

    public int engineGetOutputSize(int i10) {
        int size;
        h hVar;
        if (this.f98817h != null) {
            int c10 = this.f98812c.f().c();
            int bitLength = this.f98820k == null ? (((((n) this.f98817h).f().f().bitLength() + 7) * 2) / 8) + 1 : 0;
            if (this.f98812c.d() != null) {
                int i11 = this.f98813d;
                if (i11 == 1 || i11 == 3) {
                    hVar = this.f98812c.d();
                } else if (i11 == 2 || i11 == 4) {
                    hVar = this.f98812c.d();
                    i10 = (i10 - c10) - bitLength;
                } else {
                    throw new IllegalStateException("cipher not initialised");
                }
                i10 = hVar.c(i10);
            }
            int i12 = this.f98813d;
            if (i12 == 1 || i12 == 3) {
                size = this.f98814e.size() + c10 + bitLength;
            } else if (i12 == 2 || i12 == 4) {
                size = (this.f98814e.size() - c10) - bitLength;
            } else {
                throw new IllegalStateException("IESCipher not initialised");
            }
            return size + i10;
        }
        throw new IllegalStateException("cipher not initialised");
    }

    public AlgorithmParameters engineGetParameters() {
        if (this.f98815f == null && this.f98816g != null) {
            try {
                AlgorithmParameters v10 = this.f98810a.v("IES");
                this.f98815f = v10;
                v10.init(this.f98816g);
            } catch (Exception e10) {
                throw new RuntimeException(e10.toString());
            }
        }
        return this.f98815f;
    }

    public void engineInit(int i10, Key key, AlgorithmParameters algorithmParameters, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        AlgorithmParameterSpec algorithmParameterSpec;
        if (algorithmParameters != null) {
            try {
                algorithmParameterSpec = algorithmParameters.getParameterSpec(r.class);
            } catch (Exception e10) {
                throw new InvalidAlgorithmParameterException("cannot recognise parameters: " + e10.toString());
            }
        } else {
            algorithmParameterSpec = null;
        }
        this.f98815f = algorithmParameters;
        engineInit(i10, key, algorithmParameterSpec, secureRandom);
    }

    public void engineInit(int i10, Key key, SecureRandom secureRandom) throws InvalidKeyException {
        try {
            engineInit(i10, key, (AlgorithmParameterSpec) null, secureRandom);
        } catch (InvalidAlgorithmParameterException e10) {
            throw new IllegalArgumentException("cannot handle supplied parameter spec: " + e10.getMessage());
        }
    }

    public void engineInit(int i10, Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException, InvalidKeyException {
        r rVar;
        org.bouncycastle.crypto.params.c cVar;
        PrivateKey privateKey;
        byte[] bArr;
        if (algorithmParameterSpec == null) {
            int i11 = this.f98811b;
            if (i11 == 0 || i10 != 1) {
                bArr = null;
            } else {
                bArr = new byte[i11];
                secureRandom.nextBytes(bArr);
            }
            rVar = org.bouncycastle.jcajce.provider.asymmetric.util.k.a(this.f98812c.d(), bArr);
        } else if (algorithmParameterSpec instanceof r) {
            rVar = (r) algorithmParameterSpec;
        } else {
            throw new InvalidAlgorithmParameterException("must be passed IES parameters");
        }
        this.f98816g = rVar;
        byte[] e10 = this.f98816g.e();
        int i12 = this.f98811b;
        if (i12 == 0 || (e10 != null && e10.length == i12)) {
            if (i10 == 1 || i10 == 3) {
                if (key instanceof DHPublicKey) {
                    cVar = org.bouncycastle.jcajce.provider.asymmetric.util.e.b((PublicKey) key);
                } else if (key instanceof IESKey) {
                    IESKey iESKey = (IESKey) key;
                    this.f98817h = org.bouncycastle.jcajce.provider.asymmetric.util.e.b(iESKey.getPublic());
                    this.f98820k = org.bouncycastle.jcajce.provider.asymmetric.util.e.a(iESKey.getPrivate());
                    this.f98818i = secureRandom;
                    this.f98813d = i10;
                    this.f98814e.reset();
                    return;
                } else {
                    throw new InvalidKeyException("must be passed recipient's public DH key for encryption");
                }
            } else if (i10 == 2 || i10 == 4) {
                if (key instanceof DHPrivateKey) {
                    privateKey = (PrivateKey) key;
                } else if (key instanceof IESKey) {
                    IESKey iESKey2 = (IESKey) key;
                    this.f98820k = org.bouncycastle.jcajce.provider.asymmetric.util.e.b(iESKey2.getPublic());
                    privateKey = iESKey2.getPrivate();
                } else {
                    throw new InvalidKeyException("must be passed recipient's private DH key for decryption");
                }
                cVar = org.bouncycastle.jcajce.provider.asymmetric.util.e.a(privateKey);
            } else {
                throw new InvalidKeyException("must be passed EC key");
            }
            this.f98817h = cVar;
            this.f98818i = secureRandom;
            this.f98813d = i10;
            this.f98814e.reset();
            return;
        }
        throw new InvalidAlgorithmParameterException("NONCE in IES Parameters needs to be " + this.f98811b + " bytes long");
    }

    public void engineSetMode(String str) throws NoSuchAlgorithmException {
        boolean z10;
        String o10 = Strings.o(str);
        if (o10.equals("NONE")) {
            z10 = false;
        } else if (o10.equals("DHAES")) {
            z10 = true;
        } else {
            throw new IllegalArgumentException("can't support mode " + str);
        }
        this.f98819j = z10;
    }

    public void engineSetPadding(String str) throws NoSuchPaddingException {
        String o10 = Strings.o(str);
        if (!o10.equals("NOPADDING") && !o10.equals("PKCS5PADDING") && !o10.equals("PKCS7PADDING")) {
            throw new NoSuchPaddingException("padding not available with IESCipher");
        }
    }

    public int engineUpdate(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        this.f98814e.write(bArr, i10, i11);
        return 0;
    }

    public byte[] engineUpdate(byte[] bArr, int i10, int i11) {
        this.f98814e.write(bArr, i10, i11);
        return null;
    }
}
