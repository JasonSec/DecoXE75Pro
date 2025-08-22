package org.hamcrest.core;

import org.hamcrest.Factory;
import org.hamcrest.j;

public class p extends r {
    public p(String str) {
        super(str);
    }

    @Factory
    public static j<String> j(String str) {
        return new p(str);
    }

    /* access modifiers changed from: protected */
    public boolean g(String str) {
        return str.endsWith(this.f102875c);
    }

    /* access modifiers changed from: protected */
    public String i() {
        return "ending with";
    }
}
