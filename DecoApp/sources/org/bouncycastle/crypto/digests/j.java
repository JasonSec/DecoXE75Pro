package org.bouncycastle.crypto.digests;

import org.bouncycastle.util.m;

public final class j extends i {

    /* renamed from: m  reason: collision with root package name */
    private static final byte[] f34382m = {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1};

    public j() {
        super(f34382m);
    }

    public j(j jVar) {
        super(f34382m);
        i(jVar);
    }

    public String b() {
        return "GOST3411-2012-256";
    }

    public m copy() {
        return new j(this);
    }

    public int doFinal(byte[] bArr, int i10) {
        byte[] bArr2 = new byte[64];
        super.doFinal(bArr2, 0);
        System.arraycopy(bArr2, 32, bArr, i10, 32);
        return 32;
    }

    public int e() {
        return 32;
    }
}
