package org.bouncycastle.eac.operator.jcajce;

import java.io.IOException;
import java.io.OutputStream;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.Signature;
import java.security.SignatureException;
import java.util.Arrays;
import java.util.Hashtable;
import org.bouncycastle.asn1.eac.g;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.y;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.OperatorStreamException;
import org.bouncycastle.operator.RuntimeOperatorException;

public class e {

    /* renamed from: b  reason: collision with root package name */
    private static final Hashtable f98087b;

    /* renamed from: a  reason: collision with root package name */
    private b f98088a = new a();

    class a implements io.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ y f98089a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ b f98090b;

        a(y yVar, b bVar) {
            this.f98089a = yVar;
            this.f98090b = bVar;
        }

        public y a() {
            return this.f98089a;
        }

        public OutputStream getOutputStream() {
            return this.f98090b;
        }

        public byte[] getSignature() {
            try {
                byte[] a10 = this.f98090b.a();
                return this.f98089a.i0(g.f96167r) ? e.f(a10) : a10;
            } catch (SignatureException e10) {
                throw new RuntimeOperatorException("exception obtaining signature: " + e10.getMessage(), e10);
            }
        }
    }

    private class b extends OutputStream {

        /* renamed from: a  reason: collision with root package name */
        private Signature f98092a;

        b(Signature signature) {
            this.f98092a = signature;
        }

        /* access modifiers changed from: package-private */
        public byte[] a() throws SignatureException {
            return this.f98092a.sign();
        }

        public void write(int i10) throws IOException {
            try {
                this.f98092a.update((byte) i10);
            } catch (SignatureException e10) {
                throw new OperatorStreamException("exception in content signer: " + e10.getMessage(), e10);
            }
        }

        public void write(byte[] bArr) throws IOException {
            try {
                this.f98092a.update(bArr);
            } catch (SignatureException e10) {
                throw new OperatorStreamException("exception in content signer: " + e10.getMessage(), e10);
            }
        }

        public void write(byte[] bArr, int i10, int i11) throws IOException {
            try {
                this.f98092a.update(bArr, i10, i11);
            } catch (SignatureException e10) {
                throw new OperatorStreamException("exception in content signer: " + e10.getMessage(), e10);
            }
        }
    }

    static {
        Hashtable hashtable = new Hashtable();
        f98087b = hashtable;
        hashtable.put("SHA1withRSA", g.f96161l);
        hashtable.put("SHA256withRSA", g.f96162m);
        hashtable.put("SHA1withRSAandMGF1", g.f96163n);
        hashtable.put("SHA256withRSAandMGF1", g.f96164o);
        hashtable.put("SHA512withRSA", g.f96165p);
        hashtable.put("SHA512withRSAandMGF1", g.f96166q);
        hashtable.put("SHA1withECDSA", g.f96168s);
        hashtable.put("SHA224withECDSA", g.f96169t);
        hashtable.put("SHA256withECDSA", g.f96170u);
        hashtable.put("SHA384withECDSA", g.f96171v);
        hashtable.put("SHA512withECDSA", g.f96172w);
    }

    private static void d(byte[] bArr, byte[] bArr2, int i10) {
        int length = bArr.length;
        int i11 = 0;
        if (bArr[0] == 0) {
            length--;
            i11 = 1;
        }
        System.arraycopy(bArr, i11, bArr2, i10, length);
    }

    public static int e(int i10, int i11) {
        return i10 > i11 ? i10 : i11;
    }

    /* access modifiers changed from: private */
    public static byte[] f(byte[] bArr) {
        f0 a02 = f0.a0(bArr);
        BigInteger c02 = t.Z(a02.c0(0)).c0();
        BigInteger c03 = t.Z(a02.c0(1)).c0();
        byte[] byteArray = c02.toByteArray();
        byte[] byteArray2 = c03.toByteArray();
        int i10 = i(byteArray);
        int i11 = i(byteArray2);
        int e10 = e(i10, i11);
        int i12 = e10 * 2;
        byte[] bArr2 = new byte[i12];
        Arrays.fill(bArr2, (byte) 0);
        d(byteArray, bArr2, e10 - i10);
        d(byteArray2, bArr2, i12 - i11);
        return bArr2;
    }

    private static int i(byte[] bArr) {
        int length = bArr.length;
        return bArr[0] == 0 ? length - 1 : length;
    }

    public io.b b(String str, PrivateKey privateKey) throws OperatorCreationException {
        return c((y) f98087b.get(str), privateKey);
    }

    public io.b c(y yVar, PrivateKey privateKey) throws OperatorCreationException {
        try {
            Signature b10 = this.f98088a.b(yVar);
            b10.initSign(privateKey);
            return new a(yVar, new b(b10));
        } catch (NoSuchAlgorithmException e10) {
            throw new OperatorCreationException("unable to find algorithm: " + e10.getMessage(), e10);
        } catch (NoSuchProviderException e11) {
            throw new OperatorCreationException("unable to find provider: " + e11.getMessage(), e11);
        } catch (InvalidKeyException e12) {
            throw new OperatorCreationException("invalid key: " + e12.getMessage(), e12);
        }
    }

    public e g(String str) {
        this.f98088a = new f(str);
        return this;
    }

    public e h(Provider provider) {
        this.f98088a = new g(provider);
        return this;
    }
}
