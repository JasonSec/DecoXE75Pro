package junit.framework;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import org.junit.internal.f;

public class h implements Test {

    /* renamed from: a  reason: collision with root package name */
    private String f92195a;

    /* renamed from: b  reason: collision with root package name */
    private Vector<Test> f92196b;

    static class a extends TestCase {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f92197a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(String str, String str2) {
            super(str);
            this.f92197a = str2;
        }

        /* access modifiers changed from: protected */
        public void runTest() {
            TestCase.fail(this.f92197a);
        }
    }

    public h() {
        this.f92196b = new Vector<>(10);
    }

    public h(Class<?> cls) {
        this.f92196b = new Vector<>(10);
        d(cls);
    }

    public h(Class<? extends TestCase> cls, String str) {
        this((Class<?>) cls);
        l(str);
    }

    public h(String str) {
        this.f92196b = new Vector<>(10);
        l(str);
    }

    public h(Class<?>... clsArr) {
        this.f92196b = new Vector<>(10);
        for (Class<?> n10 : clsArr) {
            a(n(n10));
        }
    }

    public h(Class<? extends TestCase>[] clsArr, String str) {
        this((Class<?>[]) clsArr);
        l(str);
    }

    private void b(Method method, List<String> list, Class<?> cls) {
        String name = method.getName();
        if (!list.contains(name)) {
            if (i(method)) {
                list.add(name);
                a(e(cls, name));
            } else if (j(method)) {
                a(q("Test method isn't public: " + method.getName() + "(" + cls.getCanonicalName() + ")"));
            }
        }
    }

    private void d(Class<?> cls) {
        StringBuilder sb2;
        String str;
        this.f92195a = cls.getName();
        try {
            h(cls);
            if (!Modifier.isPublic(cls.getModifiers())) {
                sb2 = new StringBuilder();
                sb2.append("Class ");
                sb2.append(cls.getName());
                str = " is not public";
                sb2.append(str);
                a(q(sb2.toString()));
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (Class<?> cls2 = cls; Test.class.isAssignableFrom(cls2); cls2 = cls2.getSuperclass()) {
                for (Method b10 : f.a(cls2)) {
                    b(b10, arrayList, cls);
                }
            }
            if (this.f92196b.size() == 0) {
                a(q("No tests found in " + cls.getName()));
            }
        } catch (NoSuchMethodException unused) {
            sb2 = new StringBuilder();
            sb2.append("Class ");
            sb2.append(cls.getName());
            str = " has no public constructor TestCase(String name) or TestCase()";
        }
    }

    public static Test e(Class<?> cls, String str) {
        String str2;
        StringBuilder sb2;
        String str3;
        Object obj;
        try {
            Constructor<?> h10 = h(cls);
            try {
                if (h10.getParameterTypes().length == 0) {
                    obj = h10.newInstance(new Object[0]);
                    if (obj instanceof TestCase) {
                        ((TestCase) obj).setName(str);
                    }
                } else {
                    obj = h10.newInstance(new Object[]{str});
                }
                return (Test) obj;
            } catch (InstantiationException e10) {
                e = e10;
                sb2 = new StringBuilder();
                str3 = "Cannot instantiate test case: ";
                sb2.append(str3);
                sb2.append(str);
                sb2.append(" (");
                sb2.append(f(e));
                sb2.append(")");
                str2 = sb2.toString();
                return q(str2);
            } catch (InvocationTargetException e11) {
                sb2 = new StringBuilder();
                sb2.append("Exception in constructor: ");
                sb2.append(str);
                sb2.append(" (");
                e = e11.getTargetException();
                sb2.append(f(e));
                sb2.append(")");
                str2 = sb2.toString();
                return q(str2);
            } catch (IllegalAccessException e12) {
                e = e12;
                sb2 = new StringBuilder();
                str3 = "Cannot access test case: ";
                sb2.append(str3);
                sb2.append(str);
                sb2.append(" (");
                sb2.append(f(e));
                sb2.append(")");
                str2 = sb2.toString();
                return q(str2);
            }
        } catch (NoSuchMethodException unused) {
            str2 = "Class " + cls.getName() + " has no public constructor TestCase(String name) or TestCase()";
            return q(str2);
        }
    }

    private static String f(Throwable th2) {
        StringWriter stringWriter = new StringWriter();
        th2.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    public static Constructor<?> h(Class<?> cls) throws NoSuchMethodException {
        try {
            return cls.getConstructor(new Class[]{String.class});
        } catch (NoSuchMethodException unused) {
            return cls.getConstructor(new Class[0]);
        }
    }

    private boolean i(Method method) {
        return j(method) && Modifier.isPublic(method.getModifiers());
    }

    private boolean j(Method method) {
        return method.getParameterTypes().length == 0 && method.getName().startsWith("test") && method.getReturnType().equals(Void.TYPE);
    }

    private Test n(Class<?> cls) {
        Class<TestCase> cls2 = TestCase.class;
        if (cls2.isAssignableFrom(cls)) {
            return new h((Class<?>) cls.asSubclass(cls2));
        }
        return q(cls.getCanonicalName() + " does not extend TestCase");
    }

    public static Test q(String str) {
        return new a("warning", str);
    }

    public void a(Test test) {
        this.f92196b.add(test);
    }

    public void c(Class<? extends TestCase> cls) {
        a(new h((Class<?>) cls));
    }

    public int countTestCases() {
        Iterator<Test> it2 = this.f92196b.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            i10 += it2.next().countTestCases();
        }
        return i10;
    }

    public String g() {
        return this.f92195a;
    }

    public void k(Test test, g gVar) {
        test.run(gVar);
    }

    public void l(String str) {
        this.f92195a = str;
    }

    public Test m(int i10) {
        return this.f92196b.get(i10);
    }

    public int o() {
        return this.f92196b.size();
    }

    public Enumeration<Test> p() {
        return this.f92196b.elements();
    }

    public void run(g gVar) {
        Iterator<Test> it2 = this.f92196b.iterator();
        while (it2.hasNext()) {
            Test next = it2.next();
            if (!gVar.n()) {
                k(next, gVar);
            } else {
                return;
            }
        }
    }

    public String toString() {
        return g() != null ? g() : super.toString();
    }
}
