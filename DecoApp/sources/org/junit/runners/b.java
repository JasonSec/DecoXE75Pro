package org.junit.runners;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import org.junit.After;
import org.junit.Before;
import org.junit.Ignore;
import org.junit.Rule;
import org.junit.Test;
import org.junit.internal.runners.statements.c;
import org.junit.internal.runners.statements.e;
import org.junit.rules.f;
import org.junit.rules.l;
import org.junit.runner.Description;
import org.junit.runners.model.InitializationError;
import org.junit.runners.model.d;
import org.junit.runners.model.h;

public class b extends d<d> {

    /* renamed from: f  reason: collision with root package name */
    private final ConcurrentHashMap<d, Description> f103438f = new ConcurrentHashMap<>();

    class a extends org.junit.internal.runners.model.b {
        a() throws Exception {
        }

        /* access modifiers changed from: protected */
        public Object b() throws Throwable {
            return b.this.G();
        }
    }

    public b(Class<?> cls) throws InitializationError {
        super(cls);
    }

    private boolean I(Test test) {
        return J(test) != null;
    }

    private Class<? extends Throwable> J(Test test) {
        if (test == null || test.expected() == Test.None.class) {
            return null;
        }
        return test.expected();
    }

    private List<f> K(Object obj) {
        return S(obj);
    }

    private long M(Test test) {
        if (test == null) {
            return 0;
        }
        return test.timeout();
    }

    private boolean N() {
        return s().j().getConstructors().length == 1;
    }

    private void Y(List<Throwable> list) {
        org.junit.internal.runners.rules.a.f103329g.i(s(), list);
    }

    private h f0(d dVar, List<l> list, Object obj, h hVar) {
        for (f next : K(obj)) {
            if (!list.contains(next)) {
                hVar = next.a(hVar, dVar, obj);
            }
        }
        return hVar;
    }

    private h h0(d dVar, Object obj, h hVar) {
        List<l> L = L(obj);
        return i0(dVar, L, f0(dVar, L, obj, hVar));
    }

    private h i0(d dVar, List<l> list, h hVar) {
        return list.isEmpty() ? hVar : new org.junit.rules.h(hVar, list, n(dVar));
    }

    /* access modifiers changed from: protected */
    public List<d> F() {
        return s().i(Test.class);
    }

    /* access modifiers changed from: protected */
    public Object G() throws Exception {
        return s().l().newInstance(new Object[0]);
    }

    /* access modifiers changed from: protected */
    /* renamed from: H */
    public Description n(d dVar) {
        Description description = this.f103438f.get(dVar);
        if (description != null) {
            return description;
        }
        Description createTestDescription = Description.createTestDescription(s().j(), U(dVar), dVar.getAnnotations());
        this.f103438f.putIfAbsent(dVar, createTestDescription);
        return createTestDescription;
    }

    /* access modifiers changed from: protected */
    public List<l> L(Object obj) {
        Class<Rule> cls = Rule.class;
        Class<l> cls2 = l.class;
        List<l> g10 = s().g(obj, cls, cls2);
        g10.addAll(s().c(obj, cls, cls2));
        return g10;
    }

    /* access modifiers changed from: protected */
    /* renamed from: O */
    public boolean t(d dVar) {
        return dVar.getAnnotation(Ignore.class) != null;
    }

    /* access modifiers changed from: protected */
    public h P(d dVar) {
        try {
            Object a10 = new a().a();
            return h0(dVar, a10, d0(dVar, a10, e0(dVar, a10, g0(dVar, a10, R(dVar, a10, Q(dVar, a10))))));
        } catch (Throwable th2) {
            return new org.junit.internal.runners.statements.b(th2);
        }
    }

    /* access modifiers changed from: protected */
    public h Q(d dVar, Object obj) {
        return new org.junit.internal.runners.statements.d(dVar, obj);
    }

    /* access modifiers changed from: protected */
    public h R(d dVar, Object obj, h hVar) {
        Test test = (Test) dVar.getAnnotation(Test.class);
        return I(test) ? new org.junit.internal.runners.statements.a(hVar, J(test)) : hVar;
    }

    /* access modifiers changed from: protected */
    public List<f> S(Object obj) {
        Class<Rule> cls = Rule.class;
        Class<f> cls2 = f.class;
        List<f> g10 = s().g(obj, cls, cls2);
        g10.addAll(s().c(obj, cls, cls2));
        return g10;
    }

    /* access modifiers changed from: protected */
    /* renamed from: T */
    public void u(d dVar, org.junit.runner.notification.a aVar) {
        Description H = n(dVar);
        if (t(dVar)) {
            aVar.i(H);
        } else {
            w(P(dVar), H, aVar);
        }
    }

    /* access modifiers changed from: protected */
    public String U(d dVar) {
        return dVar.c();
    }

    /* access modifiers changed from: protected */
    public void V(List<Throwable> list) {
        a0(list);
        c0(list);
    }

    /* access modifiers changed from: protected */
    public void W(List<Throwable> list) {
        org.junit.internal.runners.rules.a.f103327e.i(s(), list);
    }

    /* access modifiers changed from: protected */
    @Deprecated
    public void X(List<Throwable> list) {
        B(After.class, false, list);
        B(Before.class, false, list);
        b0(list);
        if (F().size() == 0) {
            list.add(new Exception("No runnable methods"));
        }
    }

    /* access modifiers changed from: protected */
    public void Z(List<Throwable> list) {
        if (s().o()) {
            list.add(new Exception("The inner class " + s().k() + " is not static."));
        }
    }

    /* access modifiers changed from: protected */
    public void a0(List<Throwable> list) {
        if (!N()) {
            list.add(new Exception("Test class should have exactly one public constructor"));
        }
    }

    /* access modifiers changed from: protected */
    public void b0(List<Throwable> list) {
        B(Test.class, false, list);
    }

    /* access modifiers changed from: protected */
    public void c0(List<Throwable> list) {
        if (!s().o() && N() && s().l().getParameterTypes().length != 0) {
            list.add(new Exception("Test class should have exactly one public zero-argument constructor"));
        }
    }

    /* access modifiers changed from: protected */
    public h d0(d dVar, Object obj, h hVar) {
        List<d> i10 = s().i(After.class);
        return i10.isEmpty() ? hVar : new e(hVar, i10, obj);
    }

    /* access modifiers changed from: protected */
    public h e0(d dVar, Object obj, h hVar) {
        List<d> i10 = s().i(Before.class);
        return i10.isEmpty() ? hVar : new org.junit.internal.runners.statements.f(hVar, i10, obj);
    }

    /* access modifiers changed from: protected */
    @Deprecated
    public h g0(d dVar, Object obj, h hVar) {
        long M = M((Test) dVar.getAnnotation(Test.class));
        return M <= 0 ? hVar : c.c().f(M, TimeUnit.MILLISECONDS).d(hVar);
    }

    /* access modifiers changed from: protected */
    public void k(List<Throwable> list) {
        super.k(list);
        Z(list);
        V(list);
        X(list);
        W(list);
        Y(list);
    }

    /* access modifiers changed from: protected */
    public List<d> o() {
        return F();
    }
}
