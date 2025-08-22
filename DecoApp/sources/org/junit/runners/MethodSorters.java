package org.junit.runners;

import java.lang.reflect.Method;
import java.util.Comparator;
import org.junit.internal.f;

public enum MethodSorters {
    NAME_ASCENDING(f.f103291b),
    JVM((String) null),
    DEFAULT(f.f103290a);
    
    private final Comparator<Method> comparator;

    private MethodSorters(Comparator<Method> comparator2) {
        this.comparator = comparator2;
    }

    public Comparator<Method> getComparator() {
        return this.comparator;
    }
}
