package org.junit.internal.builders;

import org.junit.Ignore;
import org.junit.runner.g;
import org.junit.runners.model.f;

public class c extends f {
    public g c(Class<?> cls) {
        if (cls.getAnnotation(Ignore.class) != null) {
            return new d(cls);
        }
        return null;
    }
}
