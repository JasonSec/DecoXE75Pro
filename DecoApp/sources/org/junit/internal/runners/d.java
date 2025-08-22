package org.junit.internal.runners;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.junit.runner.Description;
import org.junit.runner.g;
import org.junit.runner.manipulation.NoTestsRemainException;
import org.junit.runner.manipulation.c;
import org.junit.runner.notification.Failure;

@Deprecated
public class d extends g implements org.junit.runner.manipulation.b, c {

    /* renamed from: a  reason: collision with root package name */
    private final List<Method> f103305a = i();

    /* renamed from: b  reason: collision with root package name */
    private h f103306b;

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ org.junit.runner.notification.a f103307a;

        a(org.junit.runner.notification.a aVar) {
            this.f103307a = aVar;
        }

        public void run() {
            d.this.l(this.f103307a);
        }
    }

    class b implements Comparator<Method> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ org.junit.runner.manipulation.d f103309a;

        b(org.junit.runner.manipulation.d dVar) {
            this.f103309a = dVar;
        }

        /* renamed from: a */
        public int compare(Method method, Method method2) {
            return this.f103309a.compare(d.this.k(method), d.this.k(method2));
        }
    }

    public d(Class<?> cls) throws InitializationError {
        this.f103306b = new h(cls);
        p();
    }

    private void m(org.junit.runner.notification.a aVar, Description description, Throwable th2) {
        aVar.l(description);
        aVar.f(new Failure(description, th2));
        aVar.h(description);
    }

    public void a(org.junit.runner.manipulation.d dVar) {
        Collections.sort(this.f103305a, new b(dVar));
    }

    public void b(org.junit.runner.manipulation.a aVar) throws NoTestsRemainException {
        Iterator<Method> it2 = this.f103305a.iterator();
        while (it2.hasNext()) {
            if (!aVar.e(k(it2.next()))) {
                it2.remove();
            }
        }
        if (this.f103305a.isEmpty()) {
            throw new NoTestsRemainException();
        }
    }

    public void c(org.junit.runner.notification.a aVar) {
        new a(aVar, this.f103306b, getDescription(), new a(aVar)).d();
    }

    /* access modifiers changed from: protected */
    public Annotation[] e() {
        return this.f103306b.e().getAnnotations();
    }

    /* access modifiers changed from: protected */
    public Object f() throws Exception {
        return h().d().newInstance(new Object[0]);
    }

    /* access modifiers changed from: protected */
    public String g() {
        return h().f();
    }

    public Description getDescription() {
        Description createSuiteDescription = Description.createSuiteDescription(g(), e());
        for (Method k10 : this.f103305a) {
            createSuiteDescription.addChild(k(k10));
        }
        return createSuiteDescription;
    }

    /* access modifiers changed from: protected */
    public h h() {
        return this.f103306b;
    }

    /* access modifiers changed from: protected */
    public List<Method> i() {
        return this.f103306b.h();
    }

    /* access modifiers changed from: protected */
    public void j(Method method, org.junit.runner.notification.a aVar) {
        Description k10 = k(method);
        try {
            new e(f(), q(method), aVar, k10).b();
        } catch (InvocationTargetException e10) {
            m(aVar, k10, e10.getCause());
        } catch (Exception e11) {
            m(aVar, k10, e11);
        }
    }

    /* access modifiers changed from: protected */
    public Description k(Method method) {
        return Description.createTestDescription(h().e(), o(method), n(method));
    }

    /* access modifiers changed from: protected */
    public void l(org.junit.runner.notification.a aVar) {
        for (Method j10 : this.f103305a) {
            j(j10, aVar);
        }
    }

    /* access modifiers changed from: protected */
    public Annotation[] n(Method method) {
        return method.getAnnotations();
    }

    /* access modifiers changed from: protected */
    public String o(Method method) {
        return method.getName();
    }

    /* access modifiers changed from: protected */
    public void p() throws InitializationError {
        f fVar = new f(this.f103306b);
        fVar.c();
        fVar.a();
    }

    /* access modifiers changed from: protected */
    public i q(Method method) {
        return new i(method, this.f103306b);
    }
}
