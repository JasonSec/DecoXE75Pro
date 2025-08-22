package org.hamcrest;

public abstract class c<T> {

    /* renamed from: a  reason: collision with root package name */
    public static final C0701c<Object> f102854a = new C0701c<>();

    private static final class b<T> extends c<T> {

        /* renamed from: b  reason: collision with root package name */
        private final T f102855b;

        /* renamed from: c  reason: collision with root package name */
        private final g f102856c;

        private b(T t10, g gVar) {
            super();
            this.f102855b = t10;
            this.f102856c = gVar;
        }

        public <U> c<U> a(d<? super T, U> dVar) {
            return dVar.a(this.f102855b, this.f102856c);
        }

        public boolean d(j<T> jVar, String str) {
            if (jVar.c(this.f102855b)) {
                return true;
            }
            this.f102856c.c(str);
            jVar.a(this.f102855b, this.f102856c);
            return false;
        }
    }

    /* renamed from: org.hamcrest.c$c  reason: collision with other inner class name */
    private static final class C0701c<T> extends c<T> {
        private C0701c() {
            super();
        }

        public <U> c<U> a(d<? super T, U> dVar) {
            return c.e();
        }

        public boolean d(j<T> jVar, String str) {
            return false;
        }
    }

    public interface d<I, O> {
        c<O> a(I i10, g gVar);
    }

    private c() {
    }

    public static <T> c<T> b(T t10, g gVar) {
        return new b(t10, gVar);
    }

    public static <T> c<T> e() {
        return f102854a;
    }

    public abstract <U> c<U> a(d<? super T, U> dVar);

    public final boolean c(j<T> jVar) {
        return d(jVar, "");
    }

    public abstract boolean d(j<T> jVar, String str);

    public final <U> c<U> f(d<? super T, U> dVar) {
        return a(dVar);
    }
}
