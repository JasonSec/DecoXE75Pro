package org.bouncycastle.cert.dane;

import org.bouncycastle.util.q;

public class f implements q {

    /* renamed from: a  reason: collision with root package name */
    private final String f97933a;

    f(String str) {
        this.f97933a = str;
    }

    public String a() {
        return this.f97933a;
    }

    public Object clone() {
        return this;
    }

    public boolean h8(Object obj) {
        return ((b) obj).b().equals(this.f97933a);
    }
}
