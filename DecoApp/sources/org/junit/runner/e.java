package org.junit.runner;

import java.io.PrintStream;
import junit.framework.Test;
import junit.runner.c;
import org.junit.internal.g;
import org.junit.internal.h;
import org.junit.runner.notification.RunListener;
import org.junit.runner.notification.a;

public class e {

    /* renamed from: a  reason: collision with root package name */
    private final a f103405a = new a();

    static a b() {
        return new a();
    }

    public static void d(String... strArr) {
        System.exit(new e().m(new g(), strArr).wasSuccessful() ^ true ? 1 : 0);
    }

    public static Result k(a aVar, Class<?>... clsArr) {
        return new e().g(aVar, clsArr);
    }

    public static Result l(Class<?>... clsArr) {
        return k(b(), clsArr);
    }

    public void a(RunListener runListener) {
        this.f103405a.d(runListener);
    }

    public String c() {
        return c.a();
    }

    public void e(RunListener runListener) {
        this.f103405a.n(runListener);
    }

    public Result f(Test test) {
        return i(new org.junit.internal.runners.c(test));
    }

    public Result g(a aVar, Class<?>... clsArr) {
        return h(f.c(aVar, clsArr));
    }

    public Result h(f fVar) {
        return i(fVar.h());
    }

    public Result i(g gVar) {
        Result result = new Result();
        RunListener createListener = result.createListener();
        this.f103405a.c(createListener);
        try {
            this.f103405a.k(gVar.getDescription());
            gVar.c(this.f103405a);
            this.f103405a.j(result);
            return result;
        } finally {
            e(createListener);
        }
    }

    public Result j(Class<?>... clsArr) {
        return g(b(), clsArr);
    }

    /* access modifiers changed from: package-private */
    public Result m(org.junit.internal.e eVar, String... strArr) {
        PrintStream b10 = eVar.b();
        b10.println("JUnit version " + c.a());
        JUnitCommandLineParseResult g10 = JUnitCommandLineParseResult.g(strArr);
        a(new h(eVar));
        return h(g10.c(b()));
    }
}
