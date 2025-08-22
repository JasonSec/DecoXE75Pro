package com.tplink.security.spake2p.cipher;

import org.bouncycastle.crypto.generators.x;
import org.bouncycastle.crypto.q;

public class i implements n {

    /* renamed from: c  reason: collision with root package name */
    private static final String f57499c = "HKDF";

    /* renamed from: a  reason: collision with root package name */
    private final String f57500a;

    /* renamed from: b  reason: collision with root package name */
    private final String f57501b;

    public i(String str, String str2) {
        this.f57500a = str;
        this.f57501b = str2;
    }

    public q a() {
        if ("HKDF".equalsIgnoreCase(this.f57500a)) {
            return new x(new h(this.f57501b).a());
        }
        throw new UnsupportedOperationException(this.f57500a + "-" + this.f57501b);
    }
}
