package com.tplink.security.spake2p.cipher;

import org.bouncycastle.math.ec.i;
import org.bouncycastle.util.encoders.h;

public class b extends a {

    /* renamed from: b  reason: collision with root package name */
    private final i f57465b = this.f57464a.K().k(h.b("d048032c6ea0b6d697ddc2e86bda85a33adac920f1bf18e1b0c6d166a5cecdaf"));

    /* renamed from: c  reason: collision with root package name */
    private final i f57466c = this.f57464a.K().k(h.b("d3bfb518f44f3430f29d0c92af503865a1ed3281dc69b35dd868ba85f886c4ab"));

    public b() {
        super("curve25519");
    }

    public i b() {
        return this.f57465b;
    }

    public i c() {
        return this.f57466c;
    }
}
