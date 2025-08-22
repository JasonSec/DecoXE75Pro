package org.junit.experimental.theories;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.junit.experimental.theories.internal.ParameterizedAssertionError;
import org.junit.internal.AssumptionViolatedException;
import org.junit.runners.b;
import org.junit.runners.model.InitializationError;
import org.junit.runners.model.d;
import org.junit.runners.model.h;
import org.junit.runners.model.i;

public class c extends b {

    public static class a extends h {

        /* renamed from: a  reason: collision with root package name */
        private int f103267a = 0;

        /* renamed from: b  reason: collision with root package name */
        private final d f103268b;

        /* renamed from: c  reason: collision with root package name */
        private final i f103269c;

        /* renamed from: d  reason: collision with root package name */
        private List<AssumptionViolatedException> f103270d = new ArrayList();

        /* renamed from: org.junit.experimental.theories.c$a$a  reason: collision with other inner class name */
        class C0716a extends org.junit.runners.b {

            /* renamed from: g  reason: collision with root package name */
            final /* synthetic */ org.junit.experimental.theories.internal.b f103271g;

            /* renamed from: org.junit.experimental.theories.c$a$a$a  reason: collision with other inner class name */
            class C0717a extends h {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ h f103273a;

                C0717a(h hVar) throws Throwable {
                    this.f103273a = hVar;
                }

                public void a() throws Throwable {
                    try {
                        this.f103273a.a();
                        a.this.f();
                    } catch (AssumptionViolatedException e10) {
                        a.this.e(e10);
                    } catch (Throwable th2) {
                        C0716a aVar = C0716a.this;
                        a aVar2 = a.this;
                        aVar2.i(th2, aVar.f103271g.g(aVar2.h()));
                    }
                }
            }

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0716a(Class cls, org.junit.experimental.theories.internal.b bVar) throws Throwable {
                super(cls);
                this.f103271g = bVar;
            }

            public Object G() throws Exception {
                Object[] h10 = this.f103271g.h();
                if (!a.this.h()) {
                    org.junit.b.e(h10);
                }
                return s().l().newInstance(h10);
            }

            public h P(d dVar) {
                return new C0717a(super.P(dVar));
            }

            /* access modifiers changed from: protected */
            public h Q(d dVar, Object obj) {
                return a.this.g(dVar, this.f103271g, obj);
            }

            /* access modifiers changed from: protected */
            public void k(List<Throwable> list) {
            }
        }

        class b extends h {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ org.junit.experimental.theories.internal.b f103275a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ d f103276b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ Object f103277c;

            b(org.junit.experimental.theories.internal.b bVar, d dVar, Object obj) throws Throwable {
                this.f103275a = bVar;
                this.f103276b = dVar;
                this.f103277c = obj;
            }

            public void a() throws Throwable {
                Object[] j10 = this.f103275a.j();
                if (!a.this.h()) {
                    org.junit.b.e(j10);
                }
                this.f103276b.m(this.f103277c, j10);
            }
        }

        public a(d dVar, i iVar) {
            this.f103268b = dVar;
            this.f103269c = iVar;
        }

        private i d() {
            return this.f103269c;
        }

        /* access modifiers changed from: private */
        public h g(d dVar, org.junit.experimental.theories.internal.b bVar, Object obj) {
            return new b(bVar, dVar, obj);
        }

        /* access modifiers changed from: private */
        public boolean h() {
            Theory theory = (Theory) this.f103268b.j().getAnnotation(Theory.class);
            if (theory == null) {
                return false;
            }
            return theory.nullsAccepted();
        }

        public void a() throws Throwable {
            j(org.junit.experimental.theories.internal.b.a(this.f103268b.j(), d()));
            boolean z10 = this.f103268b.getAnnotation(Theory.class) != null;
            if (this.f103267a == 0 && z10) {
                org.junit.a.d0("Never found parameters that satisfied method assumptions.  Violated assumptions: " + this.f103270d);
            }
        }

        /* access modifiers changed from: protected */
        public void e(AssumptionViolatedException assumptionViolatedException) {
            this.f103270d.add(assumptionViolatedException);
        }

        /* access modifiers changed from: protected */
        public void f() {
            this.f103267a++;
        }

        /* access modifiers changed from: protected */
        public void i(Throwable th2, Object... objArr) throws Throwable {
            if (objArr.length == 0) {
                throw th2;
            }
            throw new ParameterizedAssertionError(th2, this.f103268b.c(), objArr);
        }

        /* access modifiers changed from: protected */
        public void j(org.junit.experimental.theories.internal.b bVar) throws Throwable {
            if (!bVar.l()) {
                l(bVar);
            } else {
                k(bVar);
            }
        }

        /* access modifiers changed from: protected */
        public void k(org.junit.experimental.theories.internal.b bVar) throws Throwable {
            new C0716a(d().j(), bVar).P(this.f103268b).a();
        }

        /* access modifiers changed from: protected */
        public void l(org.junit.experimental.theories.internal.b bVar) throws Throwable {
            for (PotentialAssignment b10 : bVar.n()) {
                j(bVar.b(b10));
            }
        }
    }

    public c(Class<?> cls) throws InitializationError {
        super(cls);
    }

    private void j0(List<Throwable> list) {
        for (Field field : s().j().getDeclaredFields()) {
            if (field.getAnnotation(DataPoint.class) != null || field.getAnnotation(DataPoints.class) != null) {
                if (!Modifier.isStatic(field.getModifiers())) {
                    list.add(new Error("DataPoint field " + field.getName() + " must be static"));
                }
                if (!Modifier.isPublic(field.getModifiers())) {
                    list.add(new Error("DataPoint field " + field.getName() + " must be public"));
                }
            }
        }
    }

    private void k0(List<Throwable> list) {
        for (Method method : s().j().getDeclaredMethods()) {
            if (method.getAnnotation(DataPoint.class) != null || method.getAnnotation(DataPoints.class) != null) {
                if (!Modifier.isStatic(method.getModifiers())) {
                    list.add(new Error("DataPoint method " + method.getName() + " must be static"));
                }
                if (!Modifier.isPublic(method.getModifiers())) {
                    list.add(new Error("DataPoint method " + method.getName() + " must be public"));
                }
            }
        }
    }

    private void l0(Class<? extends b> cls, List<Throwable> list) {
        Error error;
        Constructor[] constructors = cls.getConstructors();
        if (constructors.length != 1) {
            error = new Error("ParameterSupplier " + cls.getName() + " must have only one constructor (either empty or taking only a TestClass)");
        } else {
            Class[] parameterTypes = constructors[0].getParameterTypes();
            if (parameterTypes.length != 0 && !parameterTypes[0].equals(i.class)) {
                error = new Error("ParameterSupplier " + cls.getName() + " constructor must take either nothing or a single TestClass instance");
            } else {
                return;
            }
        }
        list.add(error);
    }

    /* access modifiers changed from: protected */
    public List<d> F() {
        ArrayList arrayList = new ArrayList(super.F());
        List<d> i10 = s().i(Theory.class);
        arrayList.removeAll(i10);
        arrayList.addAll(i10);
        return arrayList;
    }

    public h P(d dVar) {
        return new a(dVar, s());
    }

    /* access modifiers changed from: protected */
    public void V(List<Throwable> list) {
        a0(list);
    }

    /* access modifiers changed from: protected */
    public void b0(List<Throwable> list) {
        for (d next : F()) {
            if (next.getAnnotation(Theory.class) != null) {
                next.q(false, list);
                next.p(list);
            } else {
                next.r(false, list);
            }
            Iterator<a> it2 = a.m(next.j()).iterator();
            while (it2.hasNext()) {
                ParametersSuppliedBy parametersSuppliedBy = (ParametersSuppliedBy) it2.next().e(ParametersSuppliedBy.class);
                if (parametersSuppliedBy != null) {
                    l0(parametersSuppliedBy.value(), list);
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void k(List<Throwable> list) {
        super.k(list);
        j0(list);
        k0(list);
    }
}
