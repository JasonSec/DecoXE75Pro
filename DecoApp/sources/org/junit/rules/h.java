package org.junit.rules;

import org.junit.runner.Description;

public class h extends org.junit.runners.model.h {

    /* renamed from: a  reason: collision with root package name */
    private final org.junit.runners.model.h f103373a;

    public h(org.junit.runners.model.h hVar, Iterable<l> iterable, Description description) {
        this.f103373a = b(hVar, iterable, description);
    }

    private static org.junit.runners.model.h b(org.junit.runners.model.h hVar, Iterable<l> iterable, Description description) {
        for (l a10 : iterable) {
            hVar = a10.a(hVar, description);
        }
        return hVar;
    }

    public void a() throws Throwable {
        this.f103373a.a();
    }
}
