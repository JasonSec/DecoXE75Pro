package org.bouncycastle.jcajce.provider.asymmetric.util;

import java.io.ByteArrayOutputStream;
import java.security.AlgorithmParameters;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.BadPaddingException;
import javax.crypto.CipherSpi;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEParameterSpec;
import javax.crypto.spec.RC2ParameterSpec;
import javax.crypto.spec.RC5ParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.l0;
import org.bouncycastle.jcajce.util.b;
import org.bouncycastle.jcajce.util.d;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

public abstract class BaseCipherSpi extends CipherSpi {

    /* renamed from: a  reason: collision with root package name */
    private Class[] f99057a = {IvParameterSpec.class, PBEParameterSpec.class, RC2ParameterSpec.class, RC5ParameterSpec.class};

    /* renamed from: b  reason: collision with root package name */
    private final d f99058b = new b();

    /* renamed from: c  reason: collision with root package name */
    protected AlgorithmParameters f99059c = null;

    /* renamed from: d  reason: collision with root package name */
    protected l0 f99060d = null;

    /* renamed from: e  reason: collision with root package name */
    private int f99061e;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f99062f;

    protected static final class a extends ByteArrayOutputStream {
        public void a() {
            org.bouncycastle.util.a.d0(this.buf, (byte) 0);
            reset();
        }

        public byte[] c() {
            return this.buf;
        }
    }

    protected BaseCipherSpi() {
    }

    /* access modifiers changed from: protected */
    public final AlgorithmParameters a(String str) throws NoSuchAlgorithmException, NoSuchProviderException {
        return this.f99058b.v(str);
    }

    /* access modifiers changed from: protected */
    public int engineGetBlockSize() {
        return 0;
    }

    /* access modifiers changed from: protected */
    public byte[] engineGetIV() {
        return null;
    }

    /* access modifiers changed from: protected */
    public int engineGetKeySize(Key key) {
        return key.getEncoded().length;
    }

    /* access modifiers changed from: protected */
    public int engineGetOutputSize(int i10) {
        return -1;
    }

    /* access modifiers changed from: protected */
    public AlgorithmParameters engineGetParameters() {
        return null;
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
    public Key engineUnwrap(byte[] bArr, String str, int i10) throws InvalidKeyException {
        try {
            l0 l0Var = this.f99060d;
            byte[] engineDoFinal = l0Var == null ? engineDoFinal(bArr, 0, bArr.length) : l0Var.d(bArr, 0, bArr.length);
            if (i10 == 3) {
                return new SecretKeySpec(engineDoFinal, str);
            }
            if (!str.equals("") || i10 != 2) {
                try {
                    KeyFactory b10 = this.f99058b.b(str);
                    if (i10 == 1) {
                        return b10.generatePublic(new X509EncodedKeySpec(engineDoFinal));
                    }
                    if (i10 == 2) {
                        return b10.generatePrivate(new PKCS8EncodedKeySpec(engineDoFinal));
                    }
                    throw new InvalidKeyException("Unknown key type " + i10);
                } catch (NoSuchAlgorithmException e10) {
                    throw new InvalidKeyException("Unknown key type " + e10.getMessage());
                } catch (InvalidKeySpecException e11) {
                    throw new InvalidKeyException("Unknown key type " + e11.getMessage());
                } catch (NoSuchProviderException e12) {
                    throw new InvalidKeyException("Unknown key type " + e12.getMessage());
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
        } catch (InvalidCipherTextException e13) {
            throw new InvalidKeyException(e13.getMessage());
        } catch (BadPaddingException e14) {
            throw new InvalidKeyException("unable to unwrap") {
                public synchronized Throwable getCause() {
                    return e14;
                }
            };
        } catch (IllegalBlockSizeException e15) {
            throw new InvalidKeyException(e15.getMessage());
        }
    }

    /* access modifiers changed from: protected */
    public byte[] engineWrap(Key key) throws IllegalBlockSizeException, InvalidKeyException {
        byte[] encoded = key.getEncoded();
        if (encoded != null) {
            try {
                l0 l0Var = this.f99060d;
                return l0Var == null ? engineDoFinal(encoded, 0, encoded.length) : l0Var.c(encoded, 0, encoded.length);
            } catch (BadPaddingException e10) {
                throw new IllegalBlockSizeException(e10.getMessage());
            }
        } else {
            throw new InvalidKeyException("Cannot wrap key, null encoding.");
        }
    }
}
