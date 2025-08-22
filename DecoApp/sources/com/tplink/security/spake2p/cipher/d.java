package com.tplink.security.spake2p.cipher;

import org.bouncycastle.math.ec.i;
import org.bouncycastle.util.encoders.h;

public class d extends a {

    /* renamed from: b  reason: collision with root package name */
    private final i f57470b = this.f57464a.K().k(h.b("02886e2f97ace46e55ba9dd7242579f2993b64e16ef3dcab95afd497333d8fa12f"));

    /* renamed from: c  reason: collision with root package name */
    private final i f57471c = this.f57464a.K().k(h.b("03d8bbd6c639c62937b04d997f38c3770719c629d7014d49a24b4f98baa1292b49"));

    public d() {
        super("P-256");
    }

    public i b() {
        return this.f57470b;
    }

    public i c() {
        return this.f57471c;
    }
}
