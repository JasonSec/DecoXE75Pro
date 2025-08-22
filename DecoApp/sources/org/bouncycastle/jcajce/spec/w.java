package org.bouncycastle.jcajce.spec;

import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.util.a;

public class w implements AlgorithmParameterSpec {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f99517a;

    public w(byte[] bArr) {
        this.f99517a = a.p(bArr);
    }

    public byte[] a() {
        return a.p(this.f99517a);
    }
}
