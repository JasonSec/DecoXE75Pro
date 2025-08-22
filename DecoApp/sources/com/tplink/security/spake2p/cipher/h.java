package com.tplink.security.spake2p.cipher;

import org.bouncycastle.crypto.s;
import org.bouncycastle.crypto.util.f;

public class h implements m {

    /* renamed from: b  reason: collision with root package name */
    private static final String f57496b = "SHA256";

    /* renamed from: c  reason: collision with root package name */
    private static final String f57497c = "SHA512";

    /* renamed from: a  reason: collision with root package name */
    private final String f57498a;

    public h(String str) {
        this.f57498a = str;
    }

    public s a() {
        if ("SHA256".equalsIgnoreCase(this.f57498a)) {
            return f.e();
        }
        if ("SHA512".equalsIgnoreCase(this.f57498a)) {
            return f.k();
        }
        throw new UnsupportedOperationException(this.f57498a);
    }
}
