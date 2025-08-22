package org.bouncycastle.jcajce.spec;

import java.security.spec.AlgorithmParameterSpec;
import jn.a;

public class x implements AlgorithmParameterSpec {

    /* renamed from: b  reason: collision with root package name */
    public static final String f99518b = "X25519";

    /* renamed from: c  reason: collision with root package name */
    public static final String f99519c = "X448";

    /* renamed from: a  reason: collision with root package name */
    private final String f99520a;

    public x(String str) {
        if (!str.equalsIgnoreCase(f99518b)) {
            if (!str.equalsIgnoreCase(f99519c)) {
                if (!str.equals(a.f92160b.d0())) {
                    if (!str.equals(a.f92161c.d0())) {
                        throw new IllegalArgumentException("unrecognized curve name: " + str);
                    }
                }
            }
            this.f99520a = f99519c;
            return;
        }
        this.f99520a = f99518b;
    }

    public String a() {
        return this.f99520a;
    }
}
