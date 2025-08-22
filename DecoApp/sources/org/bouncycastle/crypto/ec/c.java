package org.bouncycastle.crypto.ec;

import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.l0;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.i;

public class c implements b {

    /* renamed from: a  reason: collision with root package name */
    private l0 f34631a;

    public void a(k kVar) {
        if (kVar instanceof l0) {
            this.f34631a = (l0) kVar;
            return;
        }
        throw new IllegalArgumentException("ECPrivateKeyParameters are required for decryption.");
    }

    public i b(i iVar) {
        l0 l0Var = this.f34631a;
        if (l0Var != null) {
            e a10 = l0Var.f().a();
            return org.bouncycastle.math.ec.c.a(a10, iVar.c()).J(org.bouncycastle.math.ec.c.a(a10, iVar.b()).z(this.f34631a.g())).B();
        }
        throw new IllegalStateException("ECElGamalDecryptor not initialised");
    }
}
