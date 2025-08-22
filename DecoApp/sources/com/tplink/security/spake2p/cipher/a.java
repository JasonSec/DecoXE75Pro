package com.tplink.security.spake2p.cipher;

import org.bouncycastle.asn1.x9.l;
import org.bouncycastle.math.ec.i;

public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    protected final l f57464a;

    protected a(String str) {
        this.f57464a = org.bouncycastle.crypto.ec.a.j(str);
    }

    public l a() {
        return this.f57464a;
    }

    public abstract i b();

    public abstract i c();
}
