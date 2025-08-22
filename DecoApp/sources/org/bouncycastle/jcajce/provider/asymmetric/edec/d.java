package org.bouncycastle.jcajce.provider.asymmetric.edec;

import java.security.AlgorithmParameters;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SignatureException;
import java.security.SignatureSpi;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.e0;
import org.bouncycastle.crypto.params.o0;
import org.bouncycastle.crypto.params.p0;
import org.bouncycastle.crypto.params.r0;
import org.bouncycastle.crypto.params.s0;
import org.bouncycastle.crypto.signers.j;
import org.bouncycastle.crypto.signers.m;
import org.bouncycastle.jcajce.spec.h;

public class d extends SignatureSpi {

    /* renamed from: c  reason: collision with root package name */
    private static final byte[] f98972c = new byte[0];

    /* renamed from: a  reason: collision with root package name */
    private final String f98973a;

    /* renamed from: b  reason: collision with root package name */
    private e0 f98974b;

    public static final class a extends d {
        public a() {
            super(h.f99460b);
        }
    }

    public static final class b extends d {
        public b() {
            super(h.f99461c);
        }
    }

    public static final class c extends d {
        public c() {
            super((String) null);
        }
    }

    d(String str) {
        this.f98973a = str;
    }

    private static org.bouncycastle.crypto.params.c a(Key key) throws InvalidKeyException {
        if (key instanceof BCEdDSAPrivateKey) {
            return ((BCEdDSAPrivateKey) key).engineGetKeyParameters();
        }
        throw new InvalidKeyException("cannot identify EdDSA private key");
    }

    private static org.bouncycastle.crypto.params.c b(Key key) throws InvalidKeyException {
        if (key instanceof BCEdDSAPublicKey) {
            return ((BCEdDSAPublicKey) key).engineGetKeyParameters();
        }
        throw new InvalidKeyException("cannot identify EdDSA public key");
    }

    private e0 c(String str) throws InvalidKeyException {
        String str2 = this.f98973a;
        if (str2 == null || str.equals(str2)) {
            return str.equals(h.f99461c) ? new m(f98972c) : new j();
        }
        throw new InvalidKeyException("inappropriate key for " + this.f98973a);
    }

    /* access modifiers changed from: protected */
    public Object engineGetParameter(String str) throws InvalidParameterException {
        throw new UnsupportedOperationException("engineGetParameter unsupported");
    }

    /* access modifiers changed from: protected */
    public AlgorithmParameters engineGetParameters() {
        return null;
    }

    /* access modifiers changed from: protected */
    public void engineInitSign(PrivateKey privateKey) throws InvalidKeyException {
        String str;
        org.bouncycastle.crypto.params.c a10 = a(privateKey);
        if (a10 instanceof o0) {
            str = h.f99460b;
        } else if (a10 instanceof r0) {
            str = h.f99461c;
        } else {
            throw new IllegalStateException("unsupported private key type");
        }
        this.f98974b = c(str);
        this.f98974b.a(true, a10);
    }

    /* access modifiers changed from: protected */
    public void engineInitVerify(PublicKey publicKey) throws InvalidKeyException {
        String str;
        org.bouncycastle.crypto.params.c b10 = b(publicKey);
        if (b10 instanceof p0) {
            str = h.f99460b;
        } else if (b10 instanceof s0) {
            str = h.f99461c;
        } else {
            throw new IllegalStateException("unsupported public key type");
        }
        this.f98974b = c(str);
        this.f98974b.a(false, b10);
    }

    /* access modifiers changed from: protected */
    public void engineSetParameter(String str, Object obj) throws InvalidParameterException {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    /* access modifiers changed from: protected */
    public byte[] engineSign() throws SignatureException {
        try {
            return this.f98974b.c();
        } catch (CryptoException e10) {
            throw new SignatureException(e10.getMessage());
        }
    }

    /* access modifiers changed from: protected */
    public void engineUpdate(byte b10) throws SignatureException {
        this.f98974b.update(b10);
    }

    /* access modifiers changed from: protected */
    public void engineUpdate(byte[] bArr, int i10, int i11) throws SignatureException {
        this.f98974b.update(bArr, i10, i11);
    }

    /* access modifiers changed from: protected */
    public boolean engineVerify(byte[] bArr) throws SignatureException {
        return this.f98974b.b(bArr);
    }
}
