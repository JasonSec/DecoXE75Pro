package org.junit.rules;

import java.util.ArrayList;
import java.util.List;
import org.junit.internal.AssumptionViolatedException;
import org.junit.runner.Description;
import org.junit.runners.model.MultipleFailureException;
import org.junit.runners.model.h;

public abstract class m implements l {

    class a extends h {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Description f103381a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ h f103382b;

        a(Description description, h hVar) throws Exception {
            this.f103381a = description;
            this.f103382b = hVar;
        }

        public void a() throws Throwable {
            ArrayList arrayList = new ArrayList();
            m.this.o(this.f103381a, arrayList);
            try {
                this.f103382b.a();
                m.this.q(this.f103381a, arrayList);
            } catch (AssumptionViolatedException e10) {
                arrayList.add(e10);
                m.this.m(e10, this.f103381a, arrayList);
            } catch (Throwable th2) {
                m.this.j(this.f103381a, arrayList);
                throw th2;
            }
            m.this.j(this.f103381a, arrayList);
            MultipleFailureException.assertEmpty(arrayList);
        }
    }

    /* access modifiers changed from: private */
    public void h(Throwable th2, Description description, List<Throwable> list) {
        try {
            g(th2, description);
        } catch (Throwable th3) {
            list.add(th3);
        }
    }

    /* access modifiers changed from: private */
    public void j(Description description, List<Throwable> list) {
        try {
            i(description);
        } catch (Throwable th2) {
            list.add(th2);
        }
    }

    /* access modifiers changed from: private */
    public void m(AssumptionViolatedException assumptionViolatedException, Description description, List<Throwable> list) {
        try {
            if (assumptionViolatedException instanceof org.junit.AssumptionViolatedException) {
                k((org.junit.AssumptionViolatedException) assumptionViolatedException, description);
            } else {
                l(assumptionViolatedException, description);
            }
        } catch (Throwable th2) {
            list.add(th2);
        }
    }

    /* access modifiers changed from: private */
    public void o(Description description, List<Throwable> list) {
        try {
            n(description);
        } catch (Throwable th2) {
            list.add(th2);
        }
    }

    /* access modifiers changed from: private */
    public void q(Description description, List<Throwable> list) {
        try {
            p(description);
        } catch (Throwable th2) {
            list.add(th2);
        }
    }

    public h a(h hVar, Description description) {
        return new a(description, hVar);
    }

    /* access modifiers changed from: protected */
    public void g(Throwable th2, Description description) {
    }

    /* access modifiers changed from: protected */
    public void i(Description description) {
    }

    /* access modifiers changed from: protected */
    public void k(org.junit.AssumptionViolatedException assumptionViolatedException, Description description) {
        l(assumptionViolatedException, description);
    }

    /* access modifiers changed from: protected */
    @Deprecated
    public void l(AssumptionViolatedException assumptionViolatedException, Description description) {
    }

    /* access modifiers changed from: protected */
    public void n(Description description) {
    }

    /* access modifiers changed from: protected */
    public void p(Description description) {
    }
}
