package org.junit.internal;

public final class i {
    private i() {
    }

    private static <T extends Throwable> void a(Throwable th2) throws Throwable {
        throw th2;
    }

    public static Exception b(Throwable th2) throws Exception {
        a(th2);
        return null;
    }
}
