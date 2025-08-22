package org.junit.runner.manipulation;

import java.util.Iterator;
import org.junit.runner.Description;

public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public static final a f103407a = new C0723a();

    /* renamed from: org.junit.runner.manipulation.a$a  reason: collision with other inner class name */
    static class C0723a extends a {
        C0723a() {
        }

        public void a(Object obj) throws NoTestsRemainException {
        }

        public String b() {
            return "all tests";
        }

        public a c(a aVar) {
            return aVar;
        }

        public boolean e(Description description) {
            return true;
        }
    }

    static class b extends a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Description f103408b;

        b(Description description) {
            this.f103408b = description;
        }

        public String b() {
            return String.format("Method %s", new Object[]{this.f103408b.getDisplayName()});
        }

        public boolean e(Description description) {
            if (description.isTest()) {
                return this.f103408b.equals(description);
            }
            Iterator<Description> it2 = description.getChildren().iterator();
            while (it2.hasNext()) {
                if (e(it2.next())) {
                    return true;
                }
            }
            return false;
        }
    }

    class c extends a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ a f103409b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ a f103410c;

        c(a aVar, a aVar2) {
            this.f103409b = aVar;
            this.f103410c = aVar2;
        }

        public String b() {
            return this.f103409b.b() + " and " + this.f103410c.b();
        }

        public boolean e(Description description) {
            return this.f103409b.e(description) && this.f103410c.e(description);
        }
    }

    public static a d(Description description) {
        return new b(description);
    }

    public void a(Object obj) throws NoTestsRemainException {
        if (obj instanceof b) {
            ((b) obj).b(this);
        }
    }

    public abstract String b();

    public a c(a aVar) {
        return (aVar == this || aVar == f103407a) ? this : new c(this, aVar);
    }

    public abstract boolean e(Description description);
}
