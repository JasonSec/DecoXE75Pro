package org.bouncycastle.pkcs;

import java.io.IOException;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.pkcs.g;
import org.bouncycastle.asn1.pkcs.n;
import org.bouncycastle.asn1.pkcs.r;
import org.bouncycastle.asn1.pkcs.t;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.z;
import org.bouncycastle.util.a;

public class f {

    /* renamed from: a  reason: collision with root package name */
    private t f101193a;

    public f(t tVar) {
        this.f101193a = tVar;
    }

    public f(byte[] bArr) throws IOException {
        this(g(bArr));
    }

    private static t g(byte[] bArr) throws IOException {
        try {
            return t.K(c0.V(bArr));
        } catch (ClassCastException e10) {
            throw new PKCSIOException("malformed data: " + e10.getMessage(), e10);
        } catch (IllegalArgumentException e11) {
            throw new PKCSIOException("malformed data: " + e11.getMessage(), e11);
        }
    }

    public g[] a() {
        f0 a02 = f0.a0(z.Z(this.f101193a.J().J()).b0());
        g[] gVarArr = new g[a02.size()];
        for (int i10 = 0; i10 != a02.size(); i10++) {
            gVarArr[i10] = g.L(a02.c0(i10));
        }
        return gVarArr;
    }

    public byte[] b() throws IOException {
        return h().getEncoded();
    }

    public byte[] c(String str) throws IOException {
        return h().G(str);
    }

    public b d() {
        n L = this.f101193a.L();
        if (L != null) {
            return L.L().J();
        }
        return null;
    }

    public boolean e() {
        return this.f101193a.L() != null;
    }

    public boolean f(e eVar, char[] cArr) throws PKCSException {
        if (e()) {
            n L = this.f101193a.L();
            try {
                return a.I(new a(eVar.a(new b(L.L().J().J(), new r(L.Q(), L.K().intValue())))).a(cArr, z.Z(this.f101193a.J().J()).b0()).getEncoded(), this.f101193a.L().getEncoded());
            } catch (IOException e10) {
                throw new PKCSException("unable to process AuthSafe: " + e10.getMessage());
            }
        } else {
            throw new IllegalStateException("no MAC present on PFX");
        }
    }

    public t h() {
        return this.f101193a;
    }
}
