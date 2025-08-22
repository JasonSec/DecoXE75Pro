package org.junit.runner;

public final class d {

    /* renamed from: a  reason: collision with root package name */
    private final Description f103403a;

    /* renamed from: b  reason: collision with root package name */
    private final String f103404b;

    public d(Description description, String str) {
        if (str == null || description == null) {
            throw null;
        }
        this.f103403a = description;
        this.f103404b = str;
    }

    public String a() {
        return this.f103404b;
    }

    public Description b() {
        return this.f103403a;
    }
}
