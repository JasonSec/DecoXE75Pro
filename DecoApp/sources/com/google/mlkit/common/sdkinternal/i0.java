package com.google.mlkit.common.sdkinternal;

public final /* synthetic */ class i0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p f26377a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f26378b;

    public /* synthetic */ i0(p pVar, Runnable runnable) {
        this.f26377a = pVar;
        this.f26378b = runnable;
    }

    public final void run() {
        Class<Throwable> cls = Throwable.class;
        p pVar = this.f26377a;
        Runnable runnable = this.f26378b;
        m0 m0Var = new m0(pVar, (l0) null);
        try {
            runnable.run();
            m0Var.close();
            return;
        } catch (Throwable th2) {
            try {
                cls.getDeclaredMethod("addSuppressed", new Class[]{cls}).invoke(th, new Object[]{th2});
            } catch (Exception unused) {
            }
        }
        throw th;
    }
}
