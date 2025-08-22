package org.junit.internal.runners;

import java.lang.annotation.Annotation;
import junit.framework.AssertionFailedError;
import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.f;
import junit.framework.h;
import org.junit.runner.Description;
import org.junit.runner.g;
import org.junit.runner.manipulation.NoTestsRemainException;
import org.junit.runner.manipulation.d;
import org.junit.runner.notification.Failure;

public class c extends g implements org.junit.runner.manipulation.b, org.junit.runner.manipulation.c {

    /* renamed from: a  reason: collision with root package name */
    private volatile Test f103303a;

    private static final class b implements f {

        /* renamed from: a  reason: collision with root package name */
        private final org.junit.runner.notification.a f103304a;

        private b(org.junit.runner.notification.a aVar) {
            this.f103304a = aVar;
        }

        private Description e(Test test) {
            return test instanceof org.junit.runner.b ? ((org.junit.runner.b) test).getDescription() : Description.createTestDescription(f(test), g(test));
        }

        private Class<? extends Test> f(Test test) {
            return test.getClass();
        }

        private String g(Test test) {
            return test instanceof TestCase ? ((TestCase) test).getName() : test.toString();
        }

        public void a(Test test, Throwable th2) {
            this.f103304a.f(new Failure(e(test), th2));
        }

        public void b(Test test, AssertionFailedError assertionFailedError) {
            a(test, assertionFailedError);
        }

        public void c(Test test) {
            this.f103304a.h(e(test));
        }

        public void d(Test test) {
            this.f103304a.l(e(test));
        }
    }

    public c(Class<?> cls) {
        this((Test) new h((Class<?>) cls.asSubclass(TestCase.class)));
    }

    public c(Test test) {
        j(test);
    }

    private static String f(h hVar) {
        String str;
        int countTestCases = hVar.countTestCases();
        if (countTestCases == 0) {
            str = "";
        } else {
            str = String.format(" [example: %s]", new Object[]{hVar.m(0)});
        }
        return String.format("TestSuite with %s tests%s", new Object[]{Integer.valueOf(countTestCases), str});
    }

    private static Annotation[] g(TestCase testCase) {
        try {
            return testCase.getClass().getMethod(testCase.getName(), new Class[0]).getDeclaredAnnotations();
        } catch (NoSuchMethodException | SecurityException unused) {
            return new Annotation[0];
        }
    }

    private Test h() {
        return this.f103303a;
    }

    private static Description i(Test test) {
        if (test instanceof TestCase) {
            TestCase testCase = (TestCase) test;
            return Description.createTestDescription(testCase.getClass(), testCase.getName(), g(testCase));
        } else if (!(test instanceof h)) {
            return test instanceof org.junit.runner.b ? ((org.junit.runner.b) test).getDescription() : test instanceof junit.extensions.c ? i(((junit.extensions.c) test).b()) : Description.createSuiteDescription(test.getClass());
        } else {
            h hVar = (h) test;
            Description createSuiteDescription = Description.createSuiteDescription(hVar.g() == null ? f(hVar) : hVar.g(), new Annotation[0]);
            int o10 = hVar.o();
            for (int i10 = 0; i10 < o10; i10++) {
                createSuiteDescription.addChild(i(hVar.m(i10)));
            }
            return createSuiteDescription;
        }
    }

    private void j(Test test) {
        this.f103303a = test;
    }

    public void a(d dVar) {
        if (h() instanceof org.junit.runner.manipulation.c) {
            ((org.junit.runner.manipulation.c) h()).a(dVar);
        }
    }

    public void b(org.junit.runner.manipulation.a aVar) throws NoTestsRemainException {
        if (h() instanceof org.junit.runner.manipulation.b) {
            ((org.junit.runner.manipulation.b) h()).b(aVar);
        } else if (h() instanceof h) {
            h hVar = (h) h();
            h hVar2 = new h(hVar.g());
            int o10 = hVar.o();
            for (int i10 = 0; i10 < o10; i10++) {
                Test m10 = hVar.m(i10);
                if (aVar.e(i(m10))) {
                    hVar2.a(m10);
                }
            }
            j(hVar2);
            if (hVar2.o() == 0) {
                throw new NoTestsRemainException();
            }
        }
    }

    public void c(org.junit.runner.notification.a aVar) {
        junit.framework.g gVar = new junit.framework.g();
        gVar.c(e(aVar));
        h().run(gVar);
    }

    public f e(org.junit.runner.notification.a aVar) {
        return new b(aVar);
    }

    public Description getDescription() {
        return i(h());
    }
}
