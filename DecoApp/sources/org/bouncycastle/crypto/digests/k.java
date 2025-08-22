package org.bouncycastle.crypto.digests;

import org.bouncycastle.util.m;

public class k extends i {

    /* renamed from: m  reason: collision with root package name */
    private static final byte[] f34383m = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};

    public k() {
        super(f34383m);
    }

    public k(k kVar) {
        super(f34383m);
        i(kVar);
    }

    public String b() {
        return "GOST3411-2012-512";
    }

    public m copy() {
        return new k(this);
    }

    public int e() {
        return 64;
    }
}
