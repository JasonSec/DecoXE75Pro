package com.bumptech.glide.util.pool;

import androidx.annotation.NonNull;

public abstract class c {

    /* renamed from: a  reason: collision with root package name */
    private static final boolean f19864a = false;

    private static class b extends c {

        /* renamed from: b  reason: collision with root package name */
        private volatile RuntimeException f19865b;

        b() {
            super();
        }

        /* access modifiers changed from: package-private */
        public void b(boolean z10) {
            this.f19865b = z10 ? new RuntimeException("Released") : null;
        }

        public void c() {
            if (this.f19865b != null) {
                throw new IllegalStateException("Already released", this.f19865b);
            }
        }
    }

    /* renamed from: com.bumptech.glide.util.pool.c$c  reason: collision with other inner class name */
    private static class C0228c extends c {

        /* renamed from: b  reason: collision with root package name */
        private volatile boolean f19866b;

        C0228c() {
            super();
        }

        public void b(boolean z10) {
            this.f19866b = z10;
        }

        public void c() {
            if (this.f19866b) {
                throw new IllegalStateException("Already released");
            }
        }
    }

    private c() {
    }

    @NonNull
    public static c a() {
        return new C0228c();
    }

    /* access modifiers changed from: package-private */
    public abstract void b(boolean z10);

    public abstract void c();
}
