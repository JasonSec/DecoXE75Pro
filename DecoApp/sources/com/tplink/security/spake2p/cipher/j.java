package com.tplink.security.spake2p.cipher;

import org.bouncycastle.crypto.a0;
import org.bouncycastle.crypto.engines.a;
import org.bouncycastle.crypto.macs.e;
import org.bouncycastle.crypto.macs.k;

public class j implements o {

    /* renamed from: c  reason: collision with root package name */
    private static final String f57502c = "HMAC";

    /* renamed from: d  reason: collision with root package name */
    private static final String f57503d = "CMAC";

    /* renamed from: e  reason: collision with root package name */
    private static final String f57504e = "AES-128";

    /* renamed from: a  reason: collision with root package name */
    private final String f57505a;

    /* renamed from: b  reason: collision with root package name */
    private final String f57506b;

    public j(String str, String str2) {
        this.f57505a = str;
        this.f57506b = str2;
    }

    public a0 a() {
        if ("HMAC".equalsIgnoreCase(this.f57505a)) {
            return new k(new h(this.f57506b).a());
        }
        if ("CMAC".equalsIgnoreCase(this.f57505a) && "AES-128".equalsIgnoreCase(this.f57506b)) {
            return new e(new a());
        }
        throw new UnsupportedOperationException(this.f57505a);
    }
}
