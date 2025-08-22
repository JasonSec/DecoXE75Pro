package org.junit.runner;

import java.util.Comparator;
import lp.c;
import org.junit.internal.runners.b;
import org.junit.runners.model.InitializationError;

public abstract class f {

    static class a extends f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ g f103406a;

        a(g gVar) {
            this.f103406a = gVar;
        }

        public g h() {
            return this.f103406a;
        }
    }

    public static f a(Class<?> cls) {
        return new lp.a(cls);
    }

    public static f b(Class<?> cls) {
        return new lp.a(cls, false);
    }

    public static f c(a aVar, Class<?>... clsArr) {
        try {
            return j(aVar.b(new org.junit.internal.builders.a(true), clsArr));
        } catch (InitializationError unused) {
            throw new RuntimeException("Bug in saff's brain: Suite constructor, called as above, should always complete");
        }
    }

    public static f d(Class<?>... clsArr) {
        return c(e.b(), clsArr);
    }

    public static f e(Class<?> cls, Throwable th2) {
        return j(new b(cls, th2));
    }

    public static f i(Class<?> cls, String str) {
        return a(cls).f(Description.createTestDescription(cls, str));
    }

    public static f j(g gVar) {
        return new a(gVar);
    }

    public f f(Description description) {
        return g(org.junit.runner.manipulation.a.d(description));
    }

    public f g(org.junit.runner.manipulation.a aVar) {
        return new lp.b(this, aVar);
    }

    public abstract g h();

    public f k(Comparator<Description> comparator) {
        return new c(this, comparator);
    }
}
