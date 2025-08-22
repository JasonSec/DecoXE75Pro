package org.bouncycastle.jcajce.provider.asymmetric.ec;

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
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.engines.h0;
import org.bouncycastle.crypto.engines.t;
import org.bouncycastle.crypto.generators.p;
import org.bouncycastle.crypto.generators.u;
import org.bouncycastle.crypto.generators.z;
import org.bouncycastle.crypto.params.g0;
import org.bouncycastle.crypto.params.h1;
import org.bouncycastle.crypto.params.i0;
import org.bouncycastle.crypto.params.j0;
import org.bouncycastle.crypto.params.m0;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.crypto.s;
import org.bouncycastle.crypto.x;
import org.bouncycastle.jcajce.provider.util.BadBlockException;
import org.bouncycastle.jce.interfaces.IESKey;
import org.bouncycastle.jce.spec.r;
import org.bouncycastle.util.Strings;

public class e extends CipherSpi {

    /* renamed from: a  reason: collision with root package name */
    private final org.bouncycastle.jcajce.util.d f98888a = new org.bouncycastle.jcajce.util.b();

    /* renamed from: b  reason: collision with root package name */
    private int f98889b;

    /* renamed from: c  reason: collision with root package name */
    private h0 f98890c;

    /* renamed from: d  reason: collision with root package name */
    private int f98891d = -1;

    /* renamed from: e  reason: collision with root package name */
    private ByteArrayOutputStream f98892e = new ByteArrayOutputStream();

    /* renamed from: f  reason: collision with root package name */
    private AlgorithmParameters f98893f = null;

    /* renamed from: g  reason: collision with root package name */
    private r f98894g = null;

    /* renamed from: h  reason: collision with root package name */
    private org.bouncycastle.crypto.params.c f98895h;

    /* renamed from: i  reason: collision with root package name */
    private SecureRandom f98896i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f98897j = false;

    /* renamed from: k  reason: collision with root package name */
    private org.bouncycastle.crypto.params.c f98898k = null;

    class a implements x {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f98899a;

        a(boolean z10) {
            this.f98899a = z10;
        }

        public byte[] a(org.bouncycastle.crypto.params.c cVar) {
            return ((m0) cVar).g().l(this.f98899a);
        }
    }

    public static class b extends e {
        public b() {
            this(org.bouncycastle.crypto.util.f.c(), org.bouncycastle.crypto.util.f.c());
        }

        public b(s sVar, s sVar2) {
            super(new h0(new org.bouncycastle.crypto.agreement.e(), new z(sVar), new org.bouncycastle.crypto.macs.k(sVar2)));
        }
    }

    public static class c extends d {
        public c() {
            super(new org.bouncycastle.crypto.modes.c(new org.bouncycastle.crypto.engines.a()), 16);
        }
    }

    public static class d extends e {
        public d(org.bouncycastle.crypto.f fVar, int i10) {
            this(fVar, i10, org.bouncycastle.crypto.util.f.c(), org.bouncycastle.crypto.util.f.c());
        }

        public d(org.bouncycastle.crypto.f fVar, int i10, s sVar, s sVar2) {
            super(new h0(new org.bouncycastle.crypto.agreement.e(), new z(sVar), new org.bouncycastle.crypto.macs.k(sVar2), new org.bouncycastle.crypto.paddings.e(fVar)), i10);
        }
    }

    /* renamed from: org.bouncycastle.jcajce.provider.asymmetric.ec.e$e  reason: collision with other inner class name */
    public static class C0626e extends d {
        public C0626e() {
            super(new org.bouncycastle.crypto.modes.c(new t()), 8);
        }
    }

    public static class f extends b {
        public f() {
            super(org.bouncycastle.crypto.util.f.e(), org.bouncycastle.crypto.util.f.e());
        }
    }

    public static class g extends d {
        public g() {
            super(new org.bouncycastle.crypto.modes.c(new org.bouncycastle.crypto.engines.a()), 16, org.bouncycastle.crypto.util.f.e(), org.bouncycastle.crypto.util.f.e());
        }
    }

    public static class h extends d {
        public h() {
            super(new org.bouncycastle.crypto.modes.c(new t()), 8, org.bouncycastle.crypto.util.f.e(), org.bouncycastle.crypto.util.f.e());
        }
    }

    public static class i extends b {
        public i() {
            super(org.bouncycastle.crypto.util.f.f(), org.bouncycastle.crypto.util.f.f());
        }
    }

    public static class j extends d {
        public j() {
            super(new org.bouncycastle.crypto.modes.c(new org.bouncycastle.crypto.engines.a()), 16, org.bouncycastle.crypto.util.f.f(), org.bouncycastle.crypto.util.f.f());
        }
    }

    public static class k extends d {
        public k() {
            super(new org.bouncycastle.crypto.modes.c(new t()), 8, org.bouncycastle.crypto.util.f.f(), org.bouncycastle.crypto.util.f.f());
        }
    }

    public static class l extends b {
        public l() {
            super(org.bouncycastle.crypto.util.f.k(), org.bouncycastle.crypto.util.f.k());
        }
    }

    public static class m extends d {
        public m() {
            super(new org.bouncycastle.crypto.modes.c(new org.bouncycastle.crypto.engines.a()), 16, org.bouncycastle.crypto.util.f.k(), org.bouncycastle.crypto.util.f.k());
        }
    }

    public static class n extends d {
        public n() {
            super(new org.bouncycastle.crypto.modes.c(new t()), 8, org.bouncycastle.crypto.util.f.k(), org.bouncycastle.crypto.util.f.k());
        }
    }

    public e(h0 h0Var) {
        this.f98890c = h0Var;
        this.f98889b = 0;
    }

    public e(h0 h0Var, int i10) {
        this.f98890c = h0Var;
        this.f98889b = i10;
    }

    public int engineDoFinal(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws ShortBufferException, IllegalBlockSizeException, BadPaddingException {
        byte[] engineDoFinal = engineDoFinal(bArr, i10, i11);
        System.arraycopy(engineDoFinal, 0, bArr2, i12, engineDoFinal.length);
        return engineDoFinal.length;
    }

    public byte[] engineDoFinal(byte[] bArr, int i10, int i11) throws IllegalBlockSizeException, BadPaddingException {
        if (i11 != 0) {
            this.f98892e.write(bArr, i10, i11);
        }
        byte[] byteArray = this.f98892e.toByteArray();
        this.f98892e.reset();
        org.bouncycastle.crypto.k h1Var = new h1(this.f98894g.b(), this.f98894g.c(), this.f98894g.d(), this.f98894g.a());
        if (this.f98894g.e() != null) {
            h1Var = new v1(h1Var, this.f98894g.e());
        }
        g0 f10 = ((j0) this.f98895h).f();
        org.bouncycastle.crypto.params.c cVar = this.f98898k;
        if (cVar != null) {
            try {
                int i12 = this.f98891d;
                if (i12 != 1) {
                    if (i12 != 3) {
                        this.f98890c.i(false, this.f98895h, cVar, h1Var);
                        return this.f98890c.j(byteArray, 0, byteArray.length);
                    }
                }
                this.f98890c.i(true, cVar, this.f98895h, h1Var);
                return this.f98890c.j(byteArray, 0, byteArray.length);
            } catch (Exception e10) {
                throw new BadBlockException("unable to process block", e10);
            }
        } else {
            int i13 = this.f98891d;
            if (i13 == 1 || i13 == 3) {
                p pVar = new p();
                pVar.a(new i0(f10, this.f98896i));
                try {
                    this.f98890c.h(this.f98895h, h1Var, new u(pVar, new a(this.f98894g.f())));
                    return this.f98890c.j(byteArray, 0, byteArray.length);
                } catch (Exception e11) {
                    throw new BadBlockException("unable to process block", e11);
                }
            } else if (i13 == 2 || i13 == 4) {
                try {
                    this.f98890c.g(this.f98895h, h1Var, new go.b(f10));
                    return this.f98890c.j(byteArray, 0, byteArray.length);
                } catch (InvalidCipherTextException e12) {
                    throw new BadBlockException("unable to process block", e12);
                }
            } else {
                throw new IllegalStateException("cipher not initialised");
            }
        }
    }

    public int engineGetBlockSize() {
        if (this.f98890c.d() != null) {
            return this.f98890c.d().b();
        }
        return 0;
    }

    public byte[] engineGetIV() {
        r rVar = this.f98894g;
        if (rVar != null) {
            return rVar.e();
        }
        return null;
    }

    public int engineGetKeySize(Key key) {
        if (key instanceof to.b) {
            return ((to.b) key).getParameters().a().v();
        }
        throw new IllegalArgumentException("not an EC key");
    }

    public int engineGetOutputSize(int i10) {
        org.bouncycastle.crypto.h hVar;
        if (this.f98895h != null) {
            int c10 = this.f98890c.f().c();
            int v10 = this.f98898k == null ? ((((j0) this.f98895h).f().a().v() + 7) / 8) * 2 : 0;
            int size = this.f98892e.size() + i10;
            if (this.f98890c.d() != null) {
                int i11 = this.f98891d;
                if (i11 == 1 || i11 == 3) {
                    hVar = this.f98890c.d();
                } else if (i11 == 2 || i11 == 4) {
                    hVar = this.f98890c.d();
                    size = (size - c10) - v10;
                } else {
                    throw new IllegalStateException("cipher not initialised");
                }
                size = hVar.c(size);
            }
            int i12 = this.f98891d;
            if (i12 == 1 || i12 == 3) {
                return c10 + v10 + size;
            }
            if (i12 == 2 || i12 == 4) {
                return size;
            }
            throw new IllegalStateException("cipher not initialised");
        }
        throw new IllegalStateException("cipher not initialised");
    }

    public AlgorithmParameters engineGetParameters() {
        if (this.f98893f == null && this.f98894g != null) {
            try {
                AlgorithmParameters v10 = this.f98888a.v("IES");
                this.f98893f = v10;
                v10.init(this.f98894g);
            } catch (Exception e10) {
                throw new RuntimeException(e10.toString());
            }
        }
        return this.f98893f;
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
        this.f98893f = algorithmParameters;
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
        byte[] bArr = null;
        this.f98898k = null;
        if (algorithmParameterSpec == null) {
            int i11 = this.f98889b;
            if (i11 != 0 && i10 == 1) {
                bArr = new byte[i11];
                secureRandom.nextBytes(bArr);
            }
            rVar = org.bouncycastle.jcajce.provider.asymmetric.util.k.a(this.f98890c.d(), bArr);
        } else if (algorithmParameterSpec instanceof r) {
            rVar = (r) algorithmParameterSpec;
        } else {
            throw new InvalidAlgorithmParameterException("must be passed IES parameters");
        }
        this.f98894g = rVar;
        byte[] e10 = this.f98894g.e();
        int i12 = this.f98889b;
        if (i12 == 0 || (e10 != null && e10.length == i12)) {
            if (i10 == 1 || i10 == 3) {
                if (key instanceof PublicKey) {
                    cVar = b.a((PublicKey) key);
                } else if (key instanceof IESKey) {
                    IESKey iESKey = (IESKey) key;
                    this.f98895h = b.a(iESKey.getPublic());
                    this.f98898k = org.bouncycastle.jcajce.provider.asymmetric.util.i.c(iESKey.getPrivate());
                    this.f98896i = secureRandom;
                    this.f98891d = i10;
                    this.f98892e.reset();
                    return;
                } else {
                    throw new InvalidKeyException("must be passed recipient's public EC key for encryption");
                }
            } else if (i10 == 2 || i10 == 4) {
                if (key instanceof PrivateKey) {
                    privateKey = (PrivateKey) key;
                } else if (key instanceof IESKey) {
                    IESKey iESKey2 = (IESKey) key;
                    this.f98898k = b.a(iESKey2.getPublic());
                    privateKey = iESKey2.getPrivate();
                } else {
                    throw new InvalidKeyException("must be passed recipient's private EC key for decryption");
                }
                cVar = org.bouncycastle.jcajce.provider.asymmetric.util.i.c(privateKey);
            } else {
                throw new InvalidKeyException("must be passed EC key");
            }
            this.f98895h = cVar;
            this.f98896i = secureRandom;
            this.f98891d = i10;
            this.f98892e.reset();
            return;
        }
        throw new InvalidAlgorithmParameterException("NONCE in IES Parameters needs to be " + this.f98889b + " bytes long");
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
        this.f98897j = z10;
    }

    public void engineSetPadding(String str) throws NoSuchPaddingException {
        String o10 = Strings.o(str);
        if (!o10.equals("NOPADDING") && !o10.equals("PKCS5PADDING") && !o10.equals("PKCS7PADDING")) {
            throw new NoSuchPaddingException("padding not available with IESCipher");
        }
    }

    public int engineUpdate(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        this.f98892e.write(bArr, i10, i11);
        return 0;
    }

    public byte[] engineUpdate(byte[] bArr, int i10, int i11) {
        this.f98892e.write(bArr, i10, i11);
        return null;
    }
}
