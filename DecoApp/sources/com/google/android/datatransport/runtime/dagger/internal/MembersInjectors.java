package com.google.android.datatransport.runtime.dagger.internal;

import q2.b;

public final class MembersInjectors {

    private enum NoOpMembersInjector implements b<Object> {
        INSTANCE;

        public void injectMembers(Object obj) {
            k.c(obj, "Cannot inject members into a null reference");
        }
    }

    private MembersInjectors() {
    }

    public static <T> b<T> a() {
        return NoOpMembersInjector.INSTANCE;
    }
}
