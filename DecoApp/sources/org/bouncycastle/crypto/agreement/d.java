package org.bouncycastle.crypto.agreement;

import java.math.BigInteger;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.t;
import org.bouncycastle.crypto.params.u;
import org.bouncycastle.util.b;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private t f34061a;

    public byte[] a(k kVar) {
        u uVar = (u) kVar;
        b bVar = new b();
        b bVar2 = new b();
        bVar.a(this.f34061a.c());
        BigInteger c10 = bVar.c(uVar.b());
        bVar2.a(this.f34061a.a());
        BigInteger c11 = bVar2.c(uVar.a());
        int b10 = b();
        byte[] bArr = new byte[(b10 * 2)];
        b.a(c11, bArr, 0, b10);
        b.a(c10, bArr, b10, b10);
        return bArr;
    }

    public int b() {
        return (this.f34061a.c().f().f().bitLength() + 7) / 8;
    }

    public void c(k kVar) {
        this.f34061a = (t) kVar;
    }
}
