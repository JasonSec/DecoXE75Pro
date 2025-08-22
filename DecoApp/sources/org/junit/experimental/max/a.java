package org.junit.experimental.max;

import java.io.File;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import junit.framework.Test;
import junit.framework.h;
import org.junit.internal.runners.b;
import org.junit.internal.runners.c;
import org.junit.runner.Description;
import org.junit.runner.Result;
import org.junit.runner.e;
import org.junit.runner.f;
import org.junit.runner.g;
import org.junit.runners.Suite;
import org.junit.runners.model.InitializationError;

public class a {

    /* renamed from: b  reason: collision with root package name */
    private static final String f103252b = "malformed JUnit 3 test class: ";

    /* renamed from: a  reason: collision with root package name */
    private final MaxHistory f103253a;

    /* renamed from: org.junit.experimental.max.a$a  reason: collision with other inner class name */
    class C0713a extends f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f103254a;

        /* renamed from: org.junit.experimental.max.a$a$a  reason: collision with other inner class name */
        class C0714a extends Suite {
            C0714a(Class cls, List list) throws InitializationError {
                super((Class<?>) cls, (List<g>) list);
            }
        }

        C0713a(List list) {
            this.f103254a = list;
        }

        public g h() {
            try {
                return new C0714a((Class) null, this.f103254a);
            } catch (InitializationError e10) {
                return new b((Class<?>) null, e10);
            }
        }
    }

    private a(File file) {
        this.f103253a = MaxHistory.forFolder(file);
    }

    private g a(Description description) {
        if (description.toString().equals("TestSuite with 0 tests")) {
            return Suite.G();
        }
        if (description.toString().startsWith(f103252b)) {
            return new c((Test) new h(f(description)));
        }
        Class<?> testClass = description.getTestClass();
        if (testClass != null) {
            String methodName = description.getMethodName();
            return (methodName == null ? f.a(testClass) : f.i(testClass, methodName)).h();
        }
        throw new RuntimeException("Can't build a runner from description [" + description + "]");
    }

    private f b(List<Description> list) {
        ArrayList arrayList = new ArrayList();
        for (Description a10 : list) {
            arrayList.add(a(a10));
        }
        return new C0713a(arrayList);
    }

    private List<Description> c(f fVar) {
        ArrayList arrayList = new ArrayList();
        d((Description) null, fVar.h().getDescription(), arrayList);
        return arrayList;
    }

    private void d(Description description, Description description2, List<Description> list) {
        if (!description2.getChildren().isEmpty()) {
            Iterator<Description> it2 = description2.getChildren().iterator();
            while (it2.hasNext()) {
                d(description2, it2.next(), list);
            }
        } else if (description2.toString().equals("warning(junit.framework.TestSuite$1)")) {
            list.add(Description.createSuiteDescription(f103252b + description, new Annotation[0]));
        } else {
            list.add(description2);
        }
    }

    @Deprecated
    public static a e(String str) {
        return l(new File(str));
    }

    private Class<?> f(Description description) {
        try {
            return Class.forName(description.toString().replace(f103252b, ""));
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static a l(File file) {
        return new a(file);
    }

    public Result g(Class<?> cls) {
        return h(f.a(cls));
    }

    public Result h(f fVar) {
        return i(fVar, new e());
    }

    public Result i(f fVar, e eVar) {
        eVar.a(this.f103253a.listener());
        return eVar.i(j(fVar).h());
    }

    public f j(f fVar) {
        if (fVar instanceof lp.c) {
            return fVar;
        }
        List<Description> c10 = c(fVar);
        Collections.sort(c10, this.f103253a.testComparator());
        return b(c10);
    }

    public List<Description> k(f fVar) {
        return c(j(fVar));
    }
}
