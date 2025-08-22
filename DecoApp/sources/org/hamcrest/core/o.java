package org.hamcrest.core;

import org.hamcrest.Factory;
import org.hamcrest.j;

public class o extends r {
    public o(String str) {
        super(str);
    }

    @Factory
    public static j<String> j(String str) {
        return new o(str);
    }

    /* access modifiers changed from: protected */
    public boolean g(String str) {
        return str.indexOf(this.f102875c) >= 0;
    }

    /* access modifiers changed from: protected */
    public String i() {
        return "containing";
    }
}
