package org.bouncycastle.jcajce.spec;

import java.security.spec.ECParameterSpec;
import org.bouncycastle.asn1.ua.d;
import org.bouncycastle.crypto.params.g0;
import org.bouncycastle.jcajce.provider.asymmetric.util.h;
import org.bouncycastle.util.a;

public class g extends ECParameterSpec {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f99458a;

    /* renamed from: b  reason: collision with root package name */
    private final g0 f99459b;

    public g(g0 g0Var) {
        this(g0Var, h.k(g0Var), d.K());
    }

    private g(g0 g0Var, ECParameterSpec eCParameterSpec, byte[] bArr) {
        super(eCParameterSpec.getCurve(), eCParameterSpec.getGenerator(), eCParameterSpec.getOrder(), eCParameterSpec.getCofactor());
        this.f99459b = g0Var;
        this.f99458a = a.p(bArr);
    }

    public byte[] a() {
        return a.p(this.f99458a);
    }

    public boolean equals(Object obj) {
        if (obj instanceof g) {
            return this.f99459b.equals(((g) obj).f99459b);
        }
        return false;
    }

    public int hashCode() {
        return this.f99459b.hashCode();
    }
}
