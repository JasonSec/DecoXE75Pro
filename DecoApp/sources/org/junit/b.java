package org.junit;

import java.util.Arrays;
import org.hamcrest.d;
import org.hamcrest.j;

public class b {
    public static void a(String str, boolean z10) {
        h(str, !z10);
    }

    public static void b(boolean z10) {
        i(!z10);
    }

    public static void c(String str, Throwable th2) {
        g(str, th2, d.L());
    }

    public static void d(Throwable th2) {
        f(th2, d.L());
    }

    public static void e(Object... objArr) {
        f(Arrays.asList(objArr), d.x(d.J()));
    }

    public static <T> void f(T t10, j<T> jVar) {
        if (!jVar.c(t10)) {
            throw new AssumptionViolatedException(t10, jVar);
        }
    }

    public static <T> void g(String str, T t10, j<T> jVar) {
        if (!jVar.c(t10)) {
            throw new AssumptionViolatedException(str, t10, jVar);
        }
    }

    public static void h(String str, boolean z10) {
        if (!z10) {
            throw new AssumptionViolatedException(str);
        }
    }

    public static void i(boolean z10) {
        f(Boolean.valueOf(z10), d.E(Boolean.TRUE));
    }
}
