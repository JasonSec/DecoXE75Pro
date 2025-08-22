package com.google.mlkit.common.sdkinternal.model;

public final /* synthetic */ class q {
    public static /* synthetic */ void a(Throwable th2, Throwable th3) {
        Class<Throwable> cls = Throwable.class;
        try {
            cls.getDeclaredMethod("addSuppressed", new Class[]{cls}).invoke(th2, new Object[]{th3});
        } catch (Exception unused) {
        }
    }
}
