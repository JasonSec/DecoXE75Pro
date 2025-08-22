package org.bouncycastle.crypto.signers;

import co.c;
import java.io.IOException;
import java.util.Hashtable;
import org.apache.commons.codec.digest.f;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.x509.t;
import org.bouncycastle.asn1.x509.z1;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.b;
import org.bouncycastle.crypto.e0;
import org.bouncycastle.crypto.engines.x0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.crypto.s;
import org.bouncycastle.util.a;

public class w implements e0 {

    /* renamed from: k  reason: collision with root package name */
    private static final Hashtable f67671k;

    /* renamed from: g  reason: collision with root package name */
    private final b f67672g;

    /* renamed from: h  reason: collision with root package name */
    private final org.bouncycastle.asn1.x509.b f67673h;

    /* renamed from: i  reason: collision with root package name */
    private final s f67674i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f67675j;

    static {
        Hashtable hashtable = new Hashtable();
        f67671k = hashtable;
        hashtable.put("RIPEMD128", org.bouncycastle.asn1.teletrust.b.f97009c);
        hashtable.put("RIPEMD160", org.bouncycastle.asn1.teletrust.b.f97008b);
        hashtable.put("RIPEMD256", org.bouncycastle.asn1.teletrust.b.f97010d);
        hashtable.put("SHA-1", z1.f97687j8);
        hashtable.put("SHA-224", d.f96592f);
        hashtable.put("SHA-256", d.f96586c);
        hashtable.put("SHA-384", d.f96588d);
        hashtable.put("SHA-512", d.f96590e);
        hashtable.put(f.f94473h, d.f96594g);
        hashtable.put("SHA-512/256", d.f96596h);
        hashtable.put(f.f94475j, d.f96598i);
        hashtable.put("SHA3-256", d.f96600j);
        hashtable.put(f.f94477l, d.f96602k);
        hashtable.put(f.f94478m, d.f96604l);
        hashtable.put(f.f94466a, org.bouncycastle.asn1.pkcs.s.F5);
        hashtable.put("MD4", org.bouncycastle.asn1.pkcs.s.H5);
        hashtable.put("MD5", org.bouncycastle.asn1.pkcs.s.I5);
    }

    public w(s sVar) {
        this(sVar, (y) f67671k.get(sVar.b()));
    }

    public w(s sVar, y yVar) {
        this.f67672g = new c(new x0());
        this.f67674i = sVar;
        this.f67673h = yVar != null ? new org.bouncycastle.asn1.x509.b(yVar, d2.f96091b) : null;
    }

    private byte[] g(byte[] bArr) throws IOException {
        org.bouncycastle.asn1.x509.b bVar = this.f67673h;
        if (bVar != null) {
            return new t(bVar, bArr).G(j.f96487a);
        }
        try {
            t.L(bArr);
            return bArr;
        } catch (IllegalArgumentException e10) {
            throw new IOException("malformed DigestInfo for NONEwithRSA hash: " + e10.getMessage());
        }
    }

    public void a(boolean z10, k kVar) {
        this.f67675j = z10;
        org.bouncycastle.crypto.params.c cVar = kVar instanceof w1 ? (org.bouncycastle.crypto.params.c) ((w1) kVar).a() : (org.bouncycastle.crypto.params.c) kVar;
        if (z10 && !cVar.e()) {
            throw new IllegalArgumentException("signing requires private key");
        } else if (z10 || !cVar.e()) {
            reset();
            this.f67672g.a(z10, kVar);
        } else {
            throw new IllegalArgumentException("verification requires public key");
        }
    }

    public boolean b(byte[] bArr) {
        if (!this.f67675j) {
            int e10 = this.f67674i.e();
            byte[] bArr2 = new byte[e10];
            this.f67674i.doFinal(bArr2, 0);
            try {
                byte[] d10 = this.f67672g.d(bArr, 0, bArr.length);
                byte[] g10 = g(bArr2);
                if (d10.length == g10.length) {
                    return a.I(d10, g10);
                }
                if (d10.length == g10.length - 2) {
                    int length = (d10.length - e10) - 2;
                    int length2 = (g10.length - e10) - 2;
                    g10[1] = (byte) (g10[1] - 2);
                    g10[3] = (byte) (g10[3] - 2);
                    byte b10 = 0;
                    for (int i10 = 0; i10 < e10; i10++) {
                        b10 |= d10[length + i10] ^ g10[length2 + i10];
                    }
                    for (int i11 = 0; i11 < length; i11++) {
                        b10 |= d10[i11] ^ g10[i11];
                    }
                    return b10 == 0;
                }
                a.I(g10, g10);
                return false;
            } catch (Exception unused) {
            }
        } else {
            throw new IllegalStateException("RSADigestSigner not initialised for verification");
        }
    }

    public byte[] c() throws CryptoException, DataLengthException {
        if (this.f67675j) {
            byte[] bArr = new byte[this.f67674i.e()];
            this.f67674i.doFinal(bArr, 0);
            try {
                byte[] g10 = g(bArr);
                return this.f67672g.d(g10, 0, g10.length);
            } catch (IOException e10) {
                throw new CryptoException("unable to encode signature: " + e10.getMessage(), e10);
            }
        } else {
            throw new IllegalStateException("RSADigestSigner not initialised for signature generation.");
        }
    }

    public String h() {
        return this.f67674i.b() + "withRSA";
    }

    public void reset() {
        this.f67674i.reset();
    }

    public void update(byte b10) {
        this.f67674i.update(b10);
    }

    public void update(byte[] bArr, int i10, int i11) {
        this.f67674i.update(bArr, i10, i11);
    }
}
