package org.bouncycastle.jcajce.spec;

import java.security.spec.AlgorithmParameterSpec;
import jn.a;

public class h implements AlgorithmParameterSpec {

    /* renamed from: b  reason: collision with root package name */
    public static final String f99460b = "Ed25519";

    /* renamed from: c  reason: collision with root package name */
    public static final String f99461c = "Ed448";

    /* renamed from: a  reason: collision with root package name */
    private final String f99462a;

    public h(String str) {
        if (!str.equalsIgnoreCase(f99460b)) {
            if (!str.equalsIgnoreCase(f99461c)) {
                if (!str.equals(a.f92162d.d0())) {
                    if (!str.equals(a.f92163e.d0())) {
                        throw new IllegalArgumentException("unrecognized curve name: " + str);
                    }
                }
            }
            this.f99462a = f99461c;
            return;
        }
        this.f99462a = f99460b;
    }

    public String a() {
        return this.f99462a;
    }
}
