package cp;

import java.security.spec.AlgorithmParameterSpec;

public class b implements AlgorithmParameterSpec {

    /* renamed from: a  reason: collision with root package name */
    private final d[] f98641a;

    public b(d[] dVarArr) {
        this.f98641a = (d[]) dVarArr.clone();
    }

    public d[] a() {
        return (d[]) this.f98641a.clone();
    }
}
