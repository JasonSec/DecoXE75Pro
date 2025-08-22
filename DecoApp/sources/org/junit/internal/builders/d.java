package org.junit.internal.builders;

import org.junit.runner.Description;
import org.junit.runner.g;
import org.junit.runner.notification.a;

public class d extends g {

    /* renamed from: a  reason: collision with root package name */
    private final Class<?> f103288a;

    public d(Class<?> cls) {
        this.f103288a = cls;
    }

    public void c(a aVar) {
        aVar.i(getDescription());
    }

    public Description getDescription() {
        return Description.createSuiteDescription(this.f103288a);
    }
}
