package org.bouncycastle.est;

import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.est.a;
import org.bouncycastle.asn1.y;
import org.bouncycastle.util.g;

public class b implements g {

    /* renamed from: a  reason: collision with root package name */
    private final org.bouncycastle.asn1.est.b f98104a;

    /* renamed from: b  reason: collision with root package name */
    private final HashMap<y, a> f98105b;

    public b(org.bouncycastle.asn1.est.b bVar) throws ESTException {
        y yVar;
        HashMap<y, a> hashMap;
        this.f98104a = bVar;
        this.f98105b = new HashMap<>(bVar.size());
        a[] J = bVar.J();
        for (int i10 = 0; i10 != J.length; i10++) {
            a aVar = J[i10];
            if (aVar.Q()) {
                hashMap = this.f98105b;
                yVar = aVar.L();
            } else {
                hashMap = this.f98105b;
                yVar = aVar.J().J();
            }
            hashMap.put(yVar, aVar);
        }
    }

    public b(byte[] bArr) throws ESTException {
        this(e(bArr));
    }

    private static org.bouncycastle.asn1.est.b e(byte[] bArr) throws ESTException {
        try {
            return org.bouncycastle.asn1.est.b.K(c0.V(bArr));
        } catch (Exception e10) {
            throw new ESTException("malformed data: " + e10.getMessage(), e10);
        }
    }

    public Collection<y> a() {
        return this.f98105b.keySet();
    }

    public boolean b(y yVar) {
        return this.f98105b.containsKey(yVar);
    }

    public boolean c(y yVar) {
        if (this.f98105b.containsKey(yVar)) {
            return !this.f98105b.get(yVar).Q();
        }
        return false;
    }

    public boolean d() {
        return this.f98104a.size() == 0;
    }

    public byte[] getEncoded() throws IOException {
        return this.f98104a.getEncoded();
    }
}
