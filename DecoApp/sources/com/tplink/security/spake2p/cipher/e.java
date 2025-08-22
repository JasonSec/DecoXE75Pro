package com.tplink.security.spake2p.cipher;

import org.bouncycastle.math.ec.i;
import org.bouncycastle.util.encoders.h;

public class e extends a {

    /* renamed from: b  reason: collision with root package name */
    private final i f57472b = this.f57464a.K().k(h.b("030ff0895ae5ebf6187080a82d82b42e2765e3b2f8749c7e05eba366434b363d3dc36f15314739074d2eb8613fceec2853"));

    /* renamed from: c  reason: collision with root package name */
    private final i f57473c = this.f57464a.K().k(h.b("02c72cf2e390853a1c1c4ad816a62fd15824f56078918f43f922ca21518f9c543bb252c5490214cf9aa3f0baab4b665c10"));

    public e() {
        super("P-384");
    }

    public i b() {
        return this.f57472b;
    }

    public i c() {
        return this.f57473c;
    }
}
