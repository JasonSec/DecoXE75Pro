package org.junit.experimental.categories;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.experimental.categories.Categories;

public final class d extends a {

    private static class a extends Categories.a {
        public a(List<Class<?>> list) {
            this((Set<Class<?>>) new HashSet(list));
        }

        public a(Set<Class<?>> set) {
            super(true, set, true, (Set<Class<?>>) null);
        }

        public String b() {
            return "includes " + super.b();
        }
    }

    /* access modifiers changed from: protected */
    public org.junit.runner.manipulation.a b(List<Class<?>> list) {
        return new a(list);
    }
}
