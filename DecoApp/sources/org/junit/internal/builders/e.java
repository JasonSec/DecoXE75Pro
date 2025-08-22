package org.junit.internal.builders;

import junit.framework.TestCase;
import org.junit.internal.runners.c;
import org.junit.runner.g;
import org.junit.runners.model.f;

public class e extends f {
    public g c(Class<?> cls) throws Throwable {
        if (h(cls)) {
            return new c(cls);
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public boolean h(Class<?> cls) {
        return TestCase.class.isAssignableFrom(cls);
    }
}
