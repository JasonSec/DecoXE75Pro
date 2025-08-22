package com.bumptech.glide.util;

public final class h {

    class a implements b<T> {

        /* renamed from: a  reason: collision with root package name */
        private volatile T f19832a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ b f19833b;

        a(b bVar) {
            this.f19833b = bVar;
        }

        public T get() {
            if (this.f19832a == null) {
                synchronized (this) {
                    if (this.f19832a == null) {
                        this.f19832a = m.d(this.f19833b.get());
                    }
                }
            }
            return this.f19832a;
        }
    }

    public interface b<T> {
        T get();
    }

    private h() {
    }

    public static <T> b<T> a(b<T> bVar) {
        return new a(bVar);
    }
}
