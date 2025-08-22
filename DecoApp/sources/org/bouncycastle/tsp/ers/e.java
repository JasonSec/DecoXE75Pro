package org.bouncycastle.tsp.ers;

import org.bouncycastle.operator.o;

public class e extends f {

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f102320b;

    public e(byte[] bArr) {
        this.f102320b = bArr;
    }

    /* access modifiers changed from: protected */
    public byte[] b(o oVar) {
        return o.g(oVar, this.f102320b);
    }
}
