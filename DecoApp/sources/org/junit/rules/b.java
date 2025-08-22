package org.junit.rules;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import org.hamcrest.j;
import org.junit.runners.model.MultipleFailureException;

public class b extends p {

    /* renamed from: a  reason: collision with root package name */
    private List<Throwable> f103359a = new ArrayList();

    class a implements Callable<Object> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f103360a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Object f103361b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ j f103362c;

        a(String str, Object obj, j jVar) {
            this.f103360a = str;
            this.f103361b = obj;
            this.f103362c = jVar;
        }

        public Object call() throws Exception {
            org.junit.a.X(this.f103360a, this.f103361b, this.f103362c);
            return this.f103361b;
        }
    }

    /* access modifiers changed from: protected */
    public void b() throws Throwable {
        MultipleFailureException.assertEmpty(this.f103359a);
    }

    public void c(Throwable th2) {
        this.f103359a.add(th2);
    }

    public <T> T d(Callable<T> callable) {
        try {
            return callable.call();
        } catch (Throwable th2) {
            c(th2);
            return null;
        }
    }

    public <T> void e(T t10, j<T> jVar) {
        f("", t10, jVar);
    }

    public <T> void f(String str, T t10, j<T> jVar) {
        d(new a(str, t10, jVar));
    }
}
