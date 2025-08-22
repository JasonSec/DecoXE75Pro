package org.junit.runners;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.ClassRule;
import org.junit.internal.AssumptionViolatedException;
import org.junit.internal.runners.statements.f;
import org.junit.rules.l;
import org.junit.runner.Description;
import org.junit.runner.g;
import org.junit.runner.notification.StoppedByUserException;
import org.junit.runners.model.InitializationError;
import org.junit.runners.model.h;
import org.junit.runners.model.i;
import org.junit.validator.e;

public abstract class d<T> extends g implements org.junit.runner.manipulation.b, org.junit.runner.manipulation.c {

    /* renamed from: e  reason: collision with root package name */
    private static final List<e> f103440e = Arrays.asList(new e[]{new org.junit.validator.c(), new org.junit.validator.d()});

    /* renamed from: a  reason: collision with root package name */
    private final Object f103441a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private final i f103442b;

    /* renamed from: c  reason: collision with root package name */
    private volatile Collection<T> f103443c = null;

    /* renamed from: d  reason: collision with root package name */
    private volatile org.junit.runners.model.g f103444d = new a();

    class a implements org.junit.runners.model.g {
        a() {
        }

        public void a(Runnable runnable) {
            runnable.run();
        }

        public void b() {
        }
    }

    class b extends h {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ org.junit.runner.notification.a f103446a;

        b(org.junit.runner.notification.a aVar) {
            this.f103446a = aVar;
        }

        public void a() {
            d.this.v(this.f103446a);
        }
    }

    class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Object f103448a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ org.junit.runner.notification.a f103449b;

        c(Object obj, org.junit.runner.notification.a aVar) {
            this.f103448a = obj;
            this.f103449b = aVar;
        }

        public void run() {
            d.this.u(this.f103448a, this.f103449b);
        }
    }

    /* renamed from: org.junit.runners.d$d  reason: collision with other inner class name */
    class C0725d implements Comparator<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ org.junit.runner.manipulation.d f103451a;

        C0725d(org.junit.runner.manipulation.d dVar) {
            this.f103451a = dVar;
        }

        public int compare(T t10, T t11) {
            return this.f103451a.compare(d.this.n(t10), d.this.n(t11));
        }
    }

    protected d(Class<?> cls) throws InitializationError {
        this.f103442b = m(cls);
        z();
    }

    private void A(List<Throwable> list) {
        org.junit.internal.runners.rules.a.f103326d.i(s(), list);
        org.junit.internal.runners.rules.a.f103328f.i(s(), list);
    }

    private h E(h hVar) {
        List<l> j10 = j();
        return j10.isEmpty() ? hVar : new org.junit.rules.h(hVar, j10, getDescription());
    }

    private void f(List<Throwable> list) {
        if (s().j() != null) {
            for (e a10 : f103440e) {
                list.addAll(a10.a(s()));
            }
        }
    }

    private boolean g() {
        for (Object t10 : p()) {
            if (!t(t10)) {
                return false;
            }
        }
        return true;
    }

    private Comparator<? super T> l(org.junit.runner.manipulation.d dVar) {
        return new C0725d(dVar);
    }

    private Collection<T> p() {
        if (this.f103443c == null) {
            synchronized (this.f103441a) {
                if (this.f103443c == null) {
                    this.f103443c = Collections.unmodifiableCollection(o());
                }
            }
        }
        return this.f103443c;
    }

    /* access modifiers changed from: private */
    public void v(org.junit.runner.notification.a aVar) {
        org.junit.runners.model.g gVar = this.f103444d;
        try {
            for (Object cVar : p()) {
                gVar.a(new c(cVar, aVar));
            }
        } finally {
            gVar.b();
        }
    }

    private boolean y(org.junit.runner.manipulation.a aVar, T t10) {
        return aVar.e(n(t10));
    }

    private void z() throws InitializationError {
        ArrayList arrayList = new ArrayList();
        k(arrayList);
        if (!arrayList.isEmpty()) {
            throw new InitializationError((List<Throwable>) arrayList);
        }
    }

    /* access modifiers changed from: protected */
    public void B(Class<? extends Annotation> cls, boolean z10, List<Throwable> list) {
        for (org.junit.runners.model.d r10 : s().i(cls)) {
            r10.r(z10, list);
        }
    }

    /* access modifiers changed from: protected */
    public h C(h hVar) {
        List<org.junit.runners.model.d> i10 = this.f103442b.i(AfterClass.class);
        return i10.isEmpty() ? hVar : new org.junit.internal.runners.statements.e(hVar, i10, (Object) null);
    }

    /* access modifiers changed from: protected */
    public h D(h hVar) {
        List<org.junit.runners.model.d> i10 = this.f103442b.i(BeforeClass.class);
        return i10.isEmpty() ? hVar : new f(hVar, i10, (Object) null);
    }

    public void a(org.junit.runner.manipulation.d dVar) {
        synchronized (this.f103441a) {
            for (Object a10 : p()) {
                dVar.a(a10);
            }
            ArrayList arrayList = new ArrayList(p());
            Collections.sort(arrayList, l(dVar));
            this.f103443c = Collections.unmodifiableCollection(arrayList);
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(7:6|(2:8|9)|10|11|24|21|4) */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0010, code lost:
        continue;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:10:0x0024 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void b(org.junit.runner.manipulation.a r6) throws org.junit.runner.manipulation.NoTestsRemainException {
        /*
            r5 = this;
            java.lang.Object r0 = r5.f103441a
            monitor-enter(r0)
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch:{ all -> 0x003e }
            java.util.Collection r2 = r5.p()     // Catch:{ all -> 0x003e }
            r1.<init>(r2)     // Catch:{ all -> 0x003e }
            java.util.Iterator r2 = r1.iterator()     // Catch:{ all -> 0x003e }
        L_0x0010:
            boolean r3 = r2.hasNext()     // Catch:{ all -> 0x003e }
            if (r3 == 0) goto L_0x0028
            java.lang.Object r3 = r2.next()     // Catch:{ all -> 0x003e }
            boolean r4 = r5.y(r6, r3)     // Catch:{ all -> 0x003e }
            if (r4 == 0) goto L_0x0024
            r6.a(r3)     // Catch:{ NoTestsRemainException -> 0x0024 }
            goto L_0x0010
        L_0x0024:
            r2.remove()     // Catch:{ all -> 0x003e }
            goto L_0x0010
        L_0x0028:
            java.util.Collection r6 = java.util.Collections.unmodifiableCollection(r1)     // Catch:{ all -> 0x003e }
            r5.f103443c = r6     // Catch:{ all -> 0x003e }
            java.util.Collection<T> r6 = r5.f103443c     // Catch:{ all -> 0x003e }
            boolean r6 = r6.isEmpty()     // Catch:{ all -> 0x003e }
            if (r6 != 0) goto L_0x0038
            monitor-exit(r0)     // Catch:{ all -> 0x003e }
            return
        L_0x0038:
            org.junit.runner.manipulation.NoTestsRemainException r6 = new org.junit.runner.manipulation.NoTestsRemainException     // Catch:{ all -> 0x003e }
            r6.<init>()     // Catch:{ all -> 0x003e }
            throw r6     // Catch:{ all -> 0x003e }
        L_0x003e:
            r6 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x003e }
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.junit.runners.d.b(org.junit.runner.manipulation.a):void");
    }

    public void c(org.junit.runner.notification.a aVar) {
        org.junit.internal.runners.model.a aVar2 = new org.junit.internal.runners.model.a(aVar, getDescription());
        try {
            i(aVar).a();
        } catch (AssumptionViolatedException e10) {
            aVar2.a(e10);
        } catch (StoppedByUserException e11) {
            throw e11;
        } catch (Throwable th2) {
            aVar2.b(th2);
        }
    }

    public Description getDescription() {
        Description createSuiteDescription = Description.createSuiteDescription(q(), r());
        for (Object n10 : p()) {
            createSuiteDescription.addChild(n(n10));
        }
        return createSuiteDescription;
    }

    /* access modifiers changed from: protected */
    public h h(org.junit.runner.notification.a aVar) {
        return new b(aVar);
    }

    /* access modifiers changed from: protected */
    public h i(org.junit.runner.notification.a aVar) {
        h h10 = h(aVar);
        return !g() ? E(C(D(h10))) : h10;
    }

    /* access modifiers changed from: protected */
    public List<l> j() {
        Class<ClassRule> cls = ClassRule.class;
        Class<l> cls2 = l.class;
        List<l> g10 = this.f103442b.g((Object) null, cls, cls2);
        g10.addAll(this.f103442b.c((Object) null, cls, cls2));
        return g10;
    }

    /* access modifiers changed from: protected */
    public void k(List<Throwable> list) {
        B(BeforeClass.class, true, list);
        B(AfterClass.class, true, list);
        A(list);
        f(list);
    }

    /* access modifiers changed from: protected */
    public i m(Class<?> cls) {
        return new i(cls);
    }

    /* access modifiers changed from: protected */
    public abstract Description n(T t10);

    /* access modifiers changed from: protected */
    public abstract List<T> o();

    /* access modifiers changed from: protected */
    public String q() {
        return this.f103442b.k();
    }

    /* access modifiers changed from: protected */
    public Annotation[] r() {
        return this.f103442b.getAnnotations();
    }

    public final i s() {
        return this.f103442b;
    }

    /* access modifiers changed from: protected */
    public boolean t(T t10) {
        return false;
    }

    /* access modifiers changed from: protected */
    public abstract void u(T t10, org.junit.runner.notification.a aVar);

    /* access modifiers changed from: protected */
    public final void w(h hVar, Description description, org.junit.runner.notification.a aVar) {
        org.junit.internal.runners.model.a aVar2 = new org.junit.internal.runners.model.a(aVar, description);
        aVar2.f();
        try {
            hVar.a();
        } catch (AssumptionViolatedException e10) {
            aVar2.a(e10);
        } catch (Throwable th2) {
            aVar2.d();
            throw th2;
        }
        aVar2.d();
    }

    public void x(org.junit.runners.model.g gVar) {
        this.f103444d = gVar;
    }
}
