package org.bouncycastle.tsp;

import java.io.IOException;
import java.math.BigInteger;
import org.bouncycastle.asn1.f;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.tsp.k;
import org.bouncycastle.asn1.x509.a0;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.z;
import org.bouncycastle.asn1.y;
import org.bouncycastle.operator.j;

public class e {

    /* renamed from: d  reason: collision with root package name */
    private static final j f102309d = new j();

    /* renamed from: a  reason: collision with root package name */
    private y f102310a;

    /* renamed from: b  reason: collision with root package name */
    private f f102311b;

    /* renamed from: c  reason: collision with root package name */
    private a0 f102312c = new a0();

    public void a(String str, boolean z10, h hVar) throws IOException {
        b(str, z10, hVar.o().getEncoded());
    }

    public void b(String str, boolean z10, byte[] bArr) {
        this.f102312c.b(new y(str), z10, bArr);
    }

    public void c(y yVar, boolean z10, h hVar) throws TSPIOException {
        c.a(this.f102312c, yVar, z10, hVar);
    }

    public void d(y yVar, boolean z10, byte[] bArr) {
        this.f102312c.b(yVar, z10, bArr);
    }

    public d e(String str, byte[] bArr) {
        return f(str, bArr, (BigInteger) null);
    }

    public d f(String str, byte[] bArr, BigInteger bigInteger) {
        d dVar;
        k kVar;
        if (str != null) {
            org.bouncycastle.asn1.tsp.h hVar = new org.bouncycastle.asn1.tsp.h(f102309d.b(new y(str)), bArr);
            z e10 = !this.f102312c.h() ? this.f102312c.e() : null;
            y yVar = this.f102310a;
            if (bigInteger != null) {
                t tVar = new t(bigInteger);
                f fVar = this.f102311b;
                return dVar;
            }
            new k(hVar, yVar, (t) null, this.f102311b, e10);
            dVar = new d(kVar);
            return dVar;
        }
        throw new IllegalArgumentException("No digest algorithm specified");
    }

    public d g(y yVar, byte[] bArr) {
        return i(f102309d.b(yVar), bArr);
    }

    public d h(y yVar, byte[] bArr, BigInteger bigInteger) {
        return j(f102309d.b(yVar), bArr, bigInteger);
    }

    public d i(b bVar, byte[] bArr) {
        return j(bVar, bArr, (BigInteger) null);
    }

    public d j(b bVar, byte[] bArr, BigInteger bigInteger) {
        d dVar;
        k kVar;
        if (bVar != null) {
            org.bouncycastle.asn1.tsp.h hVar = new org.bouncycastle.asn1.tsp.h(bVar, bArr);
            z e10 = !this.f102312c.h() ? this.f102312c.e() : null;
            y yVar = this.f102310a;
            if (bigInteger != null) {
                t tVar = new t(bigInteger);
                f fVar = this.f102311b;
                return dVar;
            }
            new k(hVar, yVar, (t) null, this.f102311b, e10);
            dVar = new d(kVar);
            return dVar;
        }
        throw new IllegalArgumentException("digest algorithm not specified");
    }

    public void k(boolean z10) {
        this.f102311b = f.c0(z10);
    }

    public void l(String str) {
        this.f102310a = new y(str);
    }

    public void m(y yVar) {
        this.f102310a = yVar;
    }
}
