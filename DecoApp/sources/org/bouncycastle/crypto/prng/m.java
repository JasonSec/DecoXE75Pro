package org.bouncycastle.crypto.prng;

import java.security.SecureRandom;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.util.a;
import org.bouncycastle.util.o;

public class m {

    /* renamed from: a  reason: collision with root package name */
    private SecureRandom f51308a;

    /* renamed from: b  reason: collision with root package name */
    private e f51309b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f51310c;

    public m() {
        this(n.f(), false);
    }

    public m(SecureRandom secureRandom, boolean z10) {
        this.f51308a = secureRandom;
        this.f51309b = new a(secureRandom, z10);
    }

    public m(e eVar) {
        this.f51308a = null;
        this.f51309b = eVar;
    }

    public X931SecureRandom a(f fVar, n1 n1Var, boolean z10) {
        if (this.f51310c == null) {
            this.f51310c = new byte[fVar.getBlockSize()];
            o.z(System.currentTimeMillis(), this.f51310c, 0);
        }
        fVar.a(true, n1Var);
        return new X931SecureRandom(this.f51308a, new l(fVar, this.f51310c, this.f51309b.get(fVar.getBlockSize() * 8)), z10);
    }

    public m b(byte[] bArr) {
        this.f51310c = a.p(bArr);
        return this;
    }
}
