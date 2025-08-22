package org.bouncycastle.crypto;

import java.security.SecureRandom;

public class y {

    /* renamed from: a  reason: collision with root package name */
    private SecureRandom f34673a;

    /* renamed from: b  reason: collision with root package name */
    private int f34674b;

    public y(SecureRandom secureRandom, int i10) {
        this.f34673a = n.g(secureRandom);
        this.f34674b = i10;
    }

    public SecureRandom a() {
        return this.f34673a;
    }

    public int b() {
        return this.f34674b;
    }
}
