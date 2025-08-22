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
import org.bouncycastle.crypto.digests.c0;
import org.bouncycastle.crypto.digests.d0;
import org.bouncycastle.crypto.digests.e0;
import org.bouncycastle.crypto.digests.f0;
import org.bouncycastle.crypto.digests.h0;
import org.bouncycastle.crypto.digests.q0;
import org.bouncycastle.crypto.digests.u;
import org.bouncycastle.crypto.digests.z;
import org.bouncycastle.crypto.engines.SM2Engine;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.crypto.s;
import org.bouncycastle.jcajce.provider.util.BadBlockException;
import org.bouncycastle.util.Strings;

public class c extends CipherSpi {

    /* renamed from: a  reason: collision with root package name */
    private final org.bouncycastle.jcajce.util.d f98878a = new org.bouncycastle.jcajce.util.b();

    /* renamed from: b  reason: collision with root package name */
    private SM2Engine f98879b;

    /* renamed from: c  reason: collision with root package name */
    private int f98880c = -1;

    /* renamed from: d  reason: collision with root package name */
    private a f98881d = new a();

    /* renamed from: e  reason: collision with root package name */
    private org.bouncycastle.crypto.params.c f98882e;

    /* renamed from: f  reason: collision with root package name */
    private SecureRandom f98883f;

    protected static final class a extends ByteArrayOutputStream {
        public void a() {
            org.bouncycastle.util.a.d0(this.buf, (byte) 0);
            reset();
        }

        public byte[] c() {
            return this.buf;
        }
    }

    public static class b extends c {
        public b() {
            super(new SM2Engine());
        }
    }

    /* renamed from: org.bouncycastle.jcajce.provider.asymmetric.ec.c$c  reason: collision with other inner class name */
    public static class C0625c extends c {
        public C0625c() {
            super(new SM2Engine((s) new org.bouncycastle.crypto.digests.a(512)));
        }
    }

    public static class d extends c {
        public d() {
            super(new SM2Engine((s) new org.bouncycastle.crypto.digests.b(256)));
        }
    }

    public static class e extends c {
        public e() {
            super(new SM2Engine((s) new u()));
        }
    }

    public static class f extends c {
        public f() {
            super(new SM2Engine((s) new z()));
        }
    }

    public static class g extends c {
        public g() {
            super(new SM2Engine((s) new c0()));
        }
    }

    public static class h extends c {
        public h() {
            super(new SM2Engine((s) new d0()));
        }
    }

    public static class i extends c {
        public i() {
            super(new SM2Engine((s) new e0()));
        }
    }

    public static class j extends c {
        public j() {
            super(new SM2Engine((s) new f0()));
        }
    }

    public static class k extends c {
        public k() {
            super(new SM2Engine((s) new h0()));
        }
    }

    public static class l extends c {
        public l() {
            super(new SM2Engine((s) new q0()));
        }
    }

    public c(SM2Engine sM2Engine) {
        this.f98879b = sM2Engine;
    }

    public int engineDoFinal(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws ShortBufferException, IllegalBlockSizeException, BadPaddingException {
        byte[] engineDoFinal = engineDoFinal(bArr, i10, i11);
        System.arraycopy(engineDoFinal, 0, bArr2, i12, engineDoFinal.length);
        return engineDoFinal.length;
    }

    public byte[] engineDoFinal(byte[] bArr, int i10, int i11) throws IllegalBlockSizeException, BadPaddingException {
        byte[] j10;
        if (i11 != 0) {
            this.f98881d.write(bArr, i10, i11);
        }
        try {
            int i12 = this.f98880c;
            if (i12 == 1 || i12 == 3) {
                this.f98879b.f(true, new w1(this.f98882e, this.f98883f));
                j10 = this.f98879b.j(this.f98881d.c(), 0, this.f98881d.size());
            } else if (i12 == 2 || i12 == 4) {
                this.f98879b.f(false, this.f98882e);
                j10 = this.f98879b.j(this.f98881d.c(), 0, this.f98881d.size());
            } else {
                throw new IllegalStateException("cipher not initialised");
            }
            this.f98881d.a();
            return j10;
        } catch (Exception e10) {
            throw new BadBlockException("unable to process block", e10);
        } catch (Exception e11) {
            throw new BadBlockException("unable to process block", e11);
        } catch (Throwable th2) {
            this.f98881d.a();
            throw th2;
        }
    }

    public int engineGetBlockSize() {
        return 0;
    }

    public byte[] engineGetIV() {
        return null;
    }

    public int engineGetKeySize(Key key) {
        if (key instanceof to.b) {
            return ((to.b) key).getParameters().a().v();
        }
        throw new IllegalArgumentException("not an EC key");
    }

    public int engineGetOutputSize(int i10) {
        int i11 = this.f98880c;
        if (i11 == 1 || i11 == 3 || i11 == 2 || i11 == 4) {
            return this.f98879b.e(i10);
        }
        throw new IllegalStateException("cipher not initialised");
    }

    public AlgorithmParameters engineGetParameters() {
        return null;
    }

    public void engineInit(int i10, Key key, AlgorithmParameters algorithmParameters, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        if (algorithmParameters == null) {
            engineInit(i10, key, (AlgorithmParameterSpec) null, secureRandom);
            return;
        }
        throw new InvalidAlgorithmParameterException("cannot recognise parameters: " + algorithmParameters.getClass().getName());
    }

    public void engineInit(int i10, Key key, SecureRandom secureRandom) throws InvalidKeyException {
        try {
            engineInit(i10, key, (AlgorithmParameterSpec) null, secureRandom);
        } catch (InvalidAlgorithmParameterException e10) {
            throw new IllegalArgumentException("cannot handle supplied parameter spec: " + e10.getMessage());
        }
    }

    public void engineInit(int i10, Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException, InvalidKeyException {
        org.bouncycastle.crypto.params.c cVar;
        if (i10 == 1 || i10 == 3) {
            if (key instanceof PublicKey) {
                cVar = b.a((PublicKey) key);
            } else {
                throw new InvalidKeyException("must be passed public EC key for encryption");
            }
        } else if (i10 != 2 && i10 != 4) {
            throw new InvalidKeyException("must be passed EC key");
        } else if (key instanceof PrivateKey) {
            cVar = org.bouncycastle.jcajce.provider.asymmetric.util.i.c((PrivateKey) key);
        } else {
            throw new InvalidKeyException("must be passed private EC key for decryption");
        }
        this.f98882e = cVar;
        if (secureRandom != null) {
            this.f98883f = secureRandom;
        } else {
            this.f98883f = n.f();
        }
        this.f98880c = i10;
        this.f98881d.reset();
    }

    public void engineSetMode(String str) throws NoSuchAlgorithmException {
        if (!Strings.o(str).equals("NONE")) {
            throw new IllegalArgumentException("can't support mode " + str);
        }
    }

    public void engineSetPadding(String str) throws NoSuchPaddingException {
        if (!Strings.o(str).equals("NOPADDING")) {
            throw new NoSuchPaddingException("padding not available with IESCipher");
        }
    }

    public int engineUpdate(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        this.f98881d.write(bArr, i10, i11);
        return 0;
    }

    public byte[] engineUpdate(byte[] bArr, int i10, int i11) {
        this.f98881d.write(bArr, i10, i11);
        return null;
    }
}
