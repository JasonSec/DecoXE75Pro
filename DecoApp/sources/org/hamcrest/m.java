package org.hamcrest;

import java.io.IOException;

public class m extends a {

    /* renamed from: b  reason: collision with root package name */
    private final Appendable f102890b;

    public m() {
        this(new StringBuilder());
    }

    public m(Appendable appendable) {
        this.f102890b = appendable;
    }

    public static String n(l lVar) {
        return o(lVar);
    }

    public static String o(l lVar) {
        return new m().b(lVar).toString();
    }

    /* access modifiers changed from: protected */
    public void g(char c10) {
        try {
            this.f102890b.append(c10);
        } catch (IOException e10) {
            throw new RuntimeException("Could not write description", e10);
        }
    }

    /* access modifiers changed from: protected */
    public void h(String str) {
        try {
            this.f102890b.append(str);
        } catch (IOException e10) {
            throw new RuntimeException("Could not write description", e10);
        }
    }

    public String toString() {
        return this.f102890b.toString();
    }
}
