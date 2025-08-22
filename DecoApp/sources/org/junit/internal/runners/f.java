package org.junit.internal.runners;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

@Deprecated
public class f {

    /* renamed from: a  reason: collision with root package name */
    private final List<Throwable> f103319a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private h f103320b;

    public f(h hVar) {
        this.f103320b = hVar;
    }

    private void f(Class<? extends Annotation> cls, boolean z10) {
        for (Method next : this.f103320b.b(cls)) {
            if (Modifier.isStatic(next.getModifiers()) != z10) {
                String str = z10 ? "should" : "should not";
                List<Throwable> list = this.f103319a;
                list.add(new Exception("Method " + next.getName() + "() " + str + " be static"));
            }
            if (!Modifier.isPublic(next.getDeclaringClass().getModifiers())) {
                List<Throwable> list2 = this.f103319a;
                list2.add(new Exception("Class " + next.getDeclaringClass().getName() + " should be public"));
            }
            if (!Modifier.isPublic(next.getModifiers())) {
                List<Throwable> list3 = this.f103319a;
                list3.add(new Exception("Method " + next.getName() + " should be public"));
            }
            if (next.getReturnType() != Void.TYPE) {
                List<Throwable> list4 = this.f103319a;
                list4.add(new Exception("Method " + next.getName() + " should be void"));
            }
            if (next.getParameterTypes().length != 0) {
                List<Throwable> list5 = this.f103319a;
                list5.add(new Exception("Method " + next.getName() + " should have no parameters"));
            }
        }
    }

    public void a() throws InitializationError {
        if (!this.f103319a.isEmpty()) {
            throw new InitializationError(this.f103319a);
        }
    }

    public void b() {
        f(After.class, false);
        f(Before.class, false);
        Class<Test> cls = Test.class;
        f(cls, false);
        if (this.f103320b.b(cls).size() == 0) {
            this.f103319a.add(new Exception("No runnable methods"));
        }
    }

    public List<Throwable> c() {
        d();
        e();
        b();
        return this.f103319a;
    }

    public void d() {
        try {
            this.f103320b.d();
        } catch (Exception e10) {
            this.f103319a.add(new Exception("Test class should have public zero-argument constructor", e10));
        }
    }

    public void e() {
        f(BeforeClass.class, true);
        f(AfterClass.class, true);
    }
}
