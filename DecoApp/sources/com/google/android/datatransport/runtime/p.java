package com.google.android.datatransport.runtime;

import java.util.concurrent.Executor;

class p implements Executor {

    /* renamed from: a  reason: collision with root package name */
    private final Executor f21215a;

    static class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final Runnable f21216a;

        a(Runnable runnable) {
            this.f21216a = runnable;
        }

        public void run() {
            try {
                this.f21216a.run();
            } catch (Exception e10) {
                r2.a.f("Executor", "Background execution failure.", e10);
            }
        }
    }

    p(Executor executor) {
        this.f21215a = executor;
    }

    public void execute(Runnable runnable) {
        this.f21215a.execute(new a(runnable));
    }
}
