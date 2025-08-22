package org.bouncycastle.crypto.agreement;

import java.math.BigInteger;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.e0;
import org.bouncycastle.crypto.params.f0;
import org.bouncycastle.util.b;

public class h {

    /* renamed from: a  reason: collision with root package name */
    private e0 f34065a;

    public byte[] a(k kVar) {
        f0 f0Var = (f0) kVar;
        f fVar = new f();
        f fVar2 = new f();
        fVar.a(this.f34065a.c());
        BigInteger c10 = fVar.c(f0Var.b());
        fVar2.a(this.f34065a.a());
        BigInteger c11 = fVar2.c(f0Var.a());
        int b10 = b();
        byte[] bArr = new byte[(b10 * 2)];
        b.a(c11, bArr, 0, b10);
        b.a(c10, bArr, b10, b10);
        return bArr;
    }

    public int b() {
        return (this.f34065a.c().f().a().v() + 7) / 8;
    }

    public void c(k kVar) {
        this.f34065a = (e0) kVar;
    }
}
