package org.bouncycastle.eac.operator.jcajce;

import java.io.IOException;
import java.io.OutputStream;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import org.bouncycastle.asn1.eac.g;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.y;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.OperatorStreamException;
import org.bouncycastle.operator.RuntimeOperatorException;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private b f98081a = new a();

    class a implements io.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ y f98082a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ b f98083b;

        a(y yVar, b bVar) {
            this.f98082a = yVar;
            this.f98083b = bVar;
        }

        public y a() {
            return this.f98082a;
        }

        public OutputStream getOutputStream() {
            return this.f98083b;
        }

        public boolean verify(byte[] bArr) {
            try {
                if (!this.f98082a.i0(g.f96167r)) {
                    return this.f98083b.a(bArr);
                }
                try {
                    return this.f98083b.a(d.c(bArr));
                } catch (Exception unused) {
                    return false;
                }
            } catch (SignatureException e10) {
                throw new RuntimeOperatorException("exception obtaining signature: " + e10.getMessage(), e10);
            }
        }
    }

    private class b extends OutputStream {

        /* renamed from: a  reason: collision with root package name */
        private Signature f98085a;

        b(Signature signature) {
            this.f98085a = signature;
        }

        /* access modifiers changed from: package-private */
        public boolean a(byte[] bArr) throws SignatureException {
            return this.f98085a.verify(bArr);
        }

        public void write(int i10) throws IOException {
            try {
                this.f98085a.update((byte) i10);
            } catch (SignatureException e10) {
                throw new OperatorStreamException("exception in content signer: " + e10.getMessage(), e10);
            }
        }

        public void write(byte[] bArr) throws IOException {
            try {
                this.f98085a.update(bArr);
            } catch (SignatureException e10) {
                throw new OperatorStreamException("exception in content signer: " + e10.getMessage(), e10);
            }
        }

        public void write(byte[] bArr, int i10, int i11) throws IOException {
            try {
                this.f98085a.update(bArr, i10, i11);
            } catch (SignatureException e10) {
                throw new OperatorStreamException("exception in content signer: " + e10.getMessage(), e10);
            }
        }
    }

    /* access modifiers changed from: private */
    public static byte[] c(byte[] bArr) throws IOException {
        int length = bArr.length / 2;
        byte[] bArr2 = new byte[length];
        byte[] bArr3 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        System.arraycopy(bArr, length, bArr3, 0, length);
        i iVar = new i();
        iVar.a(new t(new BigInteger(1, bArr2)));
        iVar.a(new t(new BigInteger(1, bArr3)));
        return new j2(iVar).getEncoded();
    }

    public io.a b(y yVar, PublicKey publicKey) throws OperatorCreationException {
        try {
            Signature b10 = this.f98081a.b(yVar);
            b10.initVerify(publicKey);
            return new a(yVar, new b(b10));
        } catch (NoSuchAlgorithmException e10) {
            throw new OperatorCreationException("unable to find algorithm: " + e10.getMessage(), e10);
        } catch (NoSuchProviderException e11) {
            throw new OperatorCreationException("unable to find provider: " + e11.getMessage(), e11);
        } catch (InvalidKeyException e12) {
            throw new OperatorCreationException("invalid key: " + e12.getMessage(), e12);
        }
    }

    public d d(String str) {
        this.f98081a = new f(str);
        return this;
    }

    public d e(Provider provider) {
        this.f98081a = new g(provider);
        return this;
    }
}
