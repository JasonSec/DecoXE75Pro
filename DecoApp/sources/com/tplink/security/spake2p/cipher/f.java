package com.tplink.security.spake2p.cipher;

import org.bouncycastle.math.ec.i;
import org.bouncycastle.util.encoders.h;

public class f extends a {

    /* renamed from: b  reason: collision with root package name */
    private final i f57488b = this.f57464a.K().k(h.b("02003f06f38131b2ba2600791e82488e8d20ab889af753a41806c5db18d37d85608cfae06b82e4a72cd744c719193562a653ea1f119eef9356907edc9b56979962d7aa"));

    /* renamed from: c  reason: collision with root package name */
    private final i f57489c = this.f57464a.K().k(h.b("0200c7924b9ec017f3094562894336a53c50167ba8c5963876880542bc669e494b2532d76c5b53dfb349fdf69154b9e0048c58a42e8ed04cef052a3bc349d95575cd25"));

    public f() {
        super("P-521");
    }

    public i b() {
        return this.f57488b;
    }

    public i c() {
        return this.f57489c;
    }
}
