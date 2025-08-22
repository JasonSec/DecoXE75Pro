package org.bouncycastle.jcajce.spec;

import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.util.a;

public class s implements AlgorithmParameterSpec {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f99494a;

    public s(byte[] bArr) {
        if (bArr != null) {
            this.f99494a = a.p(bArr);
            return;
        }
        throw new NullPointerException("id string cannot be null");
    }

    public byte[] a() {
        return a.p(this.f99494a);
    }
}
