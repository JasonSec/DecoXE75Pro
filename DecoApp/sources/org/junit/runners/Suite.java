package org.junit.runners;

import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collections;
import java.util.List;
import org.junit.internal.builders.a;
import org.junit.runner.Description;
import org.junit.runner.g;
import org.junit.runners.model.InitializationError;
import org.junit.runners.model.f;

public class Suite extends d<g> {

    /* renamed from: f  reason: collision with root package name */
    private final List<g> f103437f;

    @Inherited
    @Target({ElementType.TYPE})
    @Retention(RetentionPolicy.RUNTIME)
    public @interface SuiteClasses {
        Class<?>[] value();
    }

    protected Suite(Class<?> cls, List<g> list) throws InitializationError {
        super(cls);
        this.f103437f = Collections.unmodifiableList(list);
    }

    public Suite(Class<?> cls, f fVar) throws InitializationError {
        this(fVar, cls, H(cls));
    }

    protected Suite(Class<?> cls, Class<?>[] clsArr) throws InitializationError {
        this(new a(true), cls, clsArr);
    }

    protected Suite(f fVar, Class<?> cls, Class<?>[] clsArr) throws InitializationError {
        this(cls, fVar.e(cls, clsArr));
    }

    public Suite(f fVar, Class<?>[] clsArr) throws InitializationError {
        this((Class<?>) null, fVar.e((Class<?>) null, clsArr));
    }

    public static g G() {
        try {
            return new Suite((Class<?>) null, (Class<?>[]) new Class[0]);
        } catch (InitializationError unused) {
            throw new RuntimeException("This shouldn't be possible");
        }
    }

    private static Class<?>[] H(Class<?> cls) throws InitializationError {
        SuiteClasses suiteClasses = (SuiteClasses) cls.getAnnotation(SuiteClasses.class);
        if (suiteClasses != null) {
            return suiteClasses.value();
        }
        throw new InitializationError(String.format("class '%s' must have a SuiteClasses annotation", new Object[]{cls.getName()}));
    }

    /* access modifiers changed from: protected */
    /* renamed from: F */
    public Description n(g gVar) {
        return gVar.getDescription();
    }

    /* access modifiers changed from: protected */
    /* renamed from: I */
    public void u(g gVar, org.junit.runner.notification.a aVar) {
        gVar.c(aVar);
    }

    /* access modifiers changed from: protected */
    public List<g> o() {
        return this.f103437f;
    }
}
