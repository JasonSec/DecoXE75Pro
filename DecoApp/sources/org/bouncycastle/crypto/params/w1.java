package org.bouncycastle.crypto.params;

import java.security.SecureRandom;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.n;

public class w1 implements k {

    /* renamed from: a  reason: collision with root package name */
    private SecureRandom f51170a;

    /* renamed from: b  reason: collision with root package name */
    private k f51171b;

    public w1(k kVar) {
        this(kVar, (SecureRandom) null);
    }

    public w1(k kVar, SecureRandom secureRandom) {
        this.f51170a = n.g(secureRandom);
        this.f51171b = kVar;
    }

    public k a() {
        return this.f51171b;
    }

    public SecureRandom b() {
        return this.f51170a;
    }
}
