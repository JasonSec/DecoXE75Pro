package org.bouncycastle.jcajce.spec;

import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.util.a;

public class i implements AlgorithmParameterSpec {

    /* renamed from: a  reason: collision with root package name */
    private final int f99463a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f99464b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f99465c;

    public i(int i10, byte[] bArr) {
        this(i10, bArr, false);
    }

    public i(int i10, byte[] bArr, boolean z10) {
        this.f99463a = i10;
        this.f99464b = a.p(bArr);
        this.f99465c = z10;
    }

    public int a() {
        return this.f99463a;
    }

    public byte[] b() {
        return a.p(this.f99464b);
    }

    public boolean c() {
        return this.f99465c;
    }
}
