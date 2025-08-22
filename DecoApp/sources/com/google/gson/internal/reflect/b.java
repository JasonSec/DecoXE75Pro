package com.google.gson.internal.reflect;

import com.google.gson.internal.d;
import java.lang.reflect.AccessibleObject;

public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    private static final b f26246a = (d.c() < 9 ? new a() : new c());

    public static b a() {
        return f26246a;
    }

    public abstract void b(AccessibleObject accessibleObject);
}
