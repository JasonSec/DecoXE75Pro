package org.hamcrest.core;

import org.hamcrest.Factory;
import org.hamcrest.j;

public class q extends r {
    public q(String str) {
        super(str);
    }

    @Factory
    public static j<String> j(String str) {
        return new q(str);
    }

    /* access modifiers changed from: protected */
    public boolean g(String str) {
        return str.startsWith(this.f102875c);
    }

    /* access modifiers changed from: protected */
    public String i() {
        return "starting with";
    }
}
