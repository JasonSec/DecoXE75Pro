package org.junit.internal.runners;

import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
import org.junit.runner.Description;
import org.junit.runner.g;
import org.junit.runner.notification.Failure;
import org.junit.runner.notification.a;
import org.junit.runners.model.InitializationError;

public class b extends g {

    /* renamed from: a  reason: collision with root package name */
    private final List<Throwable> f103301a;

    /* renamed from: b  reason: collision with root package name */
    private final Class<?> f103302b;

    public b(Class<?> cls, Throwable th2) {
        if (cls != null) {
            this.f103302b = cls;
            this.f103301a = f(th2);
            return;
        }
        throw new NullPointerException("Test class cannot be null");
    }

    private Description e(Throwable th2) {
        return Description.createTestDescription(this.f103302b, "initializationError");
    }

    private List<Throwable> f(Throwable th2) {
        if (th2 instanceof InvocationTargetException) {
            return f(th2.getCause());
        }
        if (th2 instanceof InitializationError) {
            return ((InitializationError) th2).getCauses();
        }
        if (th2 instanceof InitializationError) {
            return ((InitializationError) th2).getCauses();
        }
        return Arrays.asList(new Throwable[]{th2});
    }

    private void g(Throwable th2, a aVar) {
        Description e10 = e(th2);
        aVar.l(e10);
        aVar.f(new Failure(e10, th2));
        aVar.h(e10);
    }

    public void c(a aVar) {
        for (Throwable g10 : this.f103301a) {
            g(g10, aVar);
        }
    }

    public Description getDescription() {
        Description createSuiteDescription = Description.createSuiteDescription(this.f103302b);
        for (Throwable e10 : this.f103301a) {
            createSuiteDescription.addChild(e(e10));
        }
        return createSuiteDescription;
    }
}
