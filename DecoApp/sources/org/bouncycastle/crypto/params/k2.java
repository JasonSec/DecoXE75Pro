package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.k;
import org.bouncycastle.util.a;

public class k2 implements k {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f51078a;

    /* renamed from: b  reason: collision with root package name */
    private final n1 f51079b;

    public k2(n1 n1Var, byte[] bArr) {
        this.f51079b = n1Var;
        this.f51078a = a.p(bArr);
    }

    public n1 a() {
        return this.f51079b;
    }

    public byte[] b() {
        return this.f51078a;
    }
}
