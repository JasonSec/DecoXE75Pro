package org.jsoup.parser;

import kl.a;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private int f103121a;

    /* renamed from: b  reason: collision with root package name */
    private String f103122b;

    c(int i10, String str) {
        this.f103121a = i10;
        this.f103122b = str;
    }

    c(int i10, String str, Object... objArr) {
        this.f103122b = String.format(str, objArr);
        this.f103121a = i10;
    }

    public String a() {
        return this.f103122b;
    }

    public int b() {
        return this.f103121a;
    }

    public String toString() {
        return this.f103121a + a.f87086c + this.f103122b;
    }
}
