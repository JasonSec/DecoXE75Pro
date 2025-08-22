package org.junit.runner;

import org.junit.runners.Suite;
import org.junit.runners.model.InitializationError;
import org.junit.runners.model.f;

public class a {

    /* renamed from: org.junit.runner.a$a  reason: collision with other inner class name */
    class C0722a extends f {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ f f103401b;

        C0722a(f fVar) throws Throwable {
            this.f103401b = fVar;
        }

        public g c(Class<?> cls) throws Throwable {
            return a.this.a(this.f103401b, cls);
        }
    }

    public static a c() {
        return new a();
    }

    /* access modifiers changed from: protected */
    public g a(f fVar, Class<?> cls) throws Throwable {
        return fVar.c(cls);
    }

    public g b(f fVar, Class<?>[] clsArr) throws InitializationError {
        return new Suite((f) new C0722a(fVar), clsArr);
    }
}
