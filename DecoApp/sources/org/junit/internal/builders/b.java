package org.junit.internal.builders;

import java.lang.reflect.Modifier;
import org.junit.runner.RunWith;
import org.junit.runner.g;
import org.junit.runners.model.InitializationError;
import org.junit.runners.model.f;

public class b extends f {

    /* renamed from: c  reason: collision with root package name */
    private static final String f103286c = "Custom runner class %s should have a public constructor with signature %s(Class testClass)";

    /* renamed from: b  reason: collision with root package name */
    private final f f103287b;

    public b(f fVar) {
        this.f103287b = fVar;
    }

    private Class<?> i(Class<?> cls) {
        if (!cls.isMemberClass() || Modifier.isStatic(cls.getModifiers())) {
            return null;
        }
        return cls.getEnclosingClass();
    }

    public g c(Class<?> cls) throws Exception {
        Class<?> cls2 = cls;
        while (cls2 != null) {
            RunWith runWith = (RunWith) cls2.getAnnotation(RunWith.class);
            if (runWith != null) {
                return h(runWith.value(), cls);
            }
            cls2 = i(cls2);
        }
        return null;
    }

    public g h(Class<? extends g> cls, Class<?> cls2) throws Exception {
        Class<Class> cls3 = Class.class;
        try {
            return (g) cls.getConstructor(new Class[]{cls3}).newInstance(new Object[]{cls2});
        } catch (NoSuchMethodException unused) {
            try {
                return (g) cls.getConstructor(new Class[]{cls3, f.class}).newInstance(new Object[]{cls2, this.f103287b});
            } catch (NoSuchMethodException unused2) {
                String simpleName = cls.getSimpleName();
                throw new InitializationError(String.format(f103286c, new Object[]{simpleName, simpleName}));
            }
        }
    }
}
