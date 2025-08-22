package org.hamcrest;

public class k {
    public static <T> void a(T t10, j<? super T> jVar) {
        b("", t10, jVar);
    }

    public static <T> void b(String str, T t10, j<? super T> jVar) {
        if (!jVar.c(t10)) {
            m mVar = new m();
            mVar.c(str).c("\nExpected: ").b(jVar).c("\n     but: ");
            jVar.a(t10, mVar);
            throw new AssertionError(mVar.toString());
        }
    }

    public static void c(String str, boolean z10) {
        if (!z10) {
            throw new AssertionError(str);
        }
    }
}
