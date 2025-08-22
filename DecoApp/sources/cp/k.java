package cp;

import java.security.spec.AlgorithmParameterSpec;

public class k implements AlgorithmParameterSpec {

    /* renamed from: b  reason: collision with root package name */
    public static final String f98679b = "SHA512-256";

    /* renamed from: c  reason: collision with root package name */
    public static final String f98680c = "SHA3-256";

    /* renamed from: a  reason: collision with root package name */
    private final String f98681a;

    public k() {
        this(f98679b);
    }

    public k(String str) {
        this.f98681a = str;
    }

    public String a() {
        return this.f98681a;
    }
}
