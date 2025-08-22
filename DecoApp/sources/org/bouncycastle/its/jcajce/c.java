package org.bouncycastle.its.jcajce;

import java.security.Provider;
import java.security.PublicKey;
import java.security.interfaces.ECPublicKey;
import oo.b;
import org.bouncycastle.its.a;
import org.bouncycastle.jcajce.util.d;
import org.bouncycastle.jcajce.util.i;
import org.bouncycastle.oer.its.d2;
import org.bouncycastle.oer.its.g;

public class c extends org.bouncycastle.its.c {

    /* renamed from: g  reason: collision with root package name */
    private d f16411g;

    public c(b bVar, d2.a aVar) {
        this(bVar, aVar, new org.bouncycastle.jcajce.util.c());
    }

    private c(b bVar, d2.a aVar, d dVar) {
        super(bVar, aVar);
        this.f16411g = dVar;
    }

    public a j(g gVar, ECPublicKey eCPublicKey) {
        return k(gVar, eCPublicKey, (ECPublicKey) null);
    }

    public a k(g gVar, ECPublicKey eCPublicKey, ECPublicKey eCPublicKey2) {
        return super.i(gVar, new e((PublicKey) eCPublicKey, this.f16411g), eCPublicKey2 != null ? new f((PublicKey) eCPublicKey2, this.f16411g) : null);
    }

    public c l(String str) {
        this.f16411g = new org.bouncycastle.jcajce.util.g(str);
        return this;
    }

    public c m(Provider provider) {
        this.f16411g = new i(provider);
        return this;
    }
}
