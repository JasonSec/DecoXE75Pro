package cp;

import java.security.spec.AlgorithmParameterSpec;

public class a implements AlgorithmParameterSpec {

    /* renamed from: a  reason: collision with root package name */
    private final c[] f98640a;

    public a(c... cVarArr) {
        if (cVarArr.length != 0) {
            this.f98640a = (c[]) cVarArr.clone();
            return;
        }
        throw new IllegalArgumentException("at least one LMSKeyGenParameterSpec required");
    }

    public c[] a() {
        return (c[]) this.f98640a.clone();
    }
}
