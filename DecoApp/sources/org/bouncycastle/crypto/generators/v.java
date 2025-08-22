package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.c;
import org.bouncycastle.crypto.d;
import org.bouncycastle.crypto.params.b1;
import org.bouncycastle.crypto.params.c1;
import org.bouncycastle.crypto.params.d1;
import org.bouncycastle.crypto.params.z0;
import org.bouncycastle.crypto.y;
import org.bouncycastle.math.ec.b0;
import org.bouncycastle.util.b;

public class v implements d {

    /* renamed from: g  reason: collision with root package name */
    private z0 f50454g;

    public void a(y yVar) {
        this.f50454g = (z0) yVar;
    }

    public c b() {
        b1 c10 = this.f50454g.c();
        SecureRandom a10 = this.f50454g.a();
        BigInteger c11 = c10.c();
        BigInteger b10 = c10.b();
        BigInteger a11 = c10.a();
        while (true) {
            BigInteger f10 = b.f(256, a10);
            if (f10.signum() >= 1 && f10.compareTo(c11) < 0 && b0.i(f10) >= 64) {
                return new c((org.bouncycastle.crypto.params.c) new d1(a11.modPow(f10, b10), c10), (org.bouncycastle.crypto.params.c) new c1(f10, c10));
            }
        }
    }
}
