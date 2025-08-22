package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.recyclerview.widget.j;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public final class c<T> {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final Executor f13338a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final Executor f13339b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final j.f<T> f13340c;

    public static final class a<T> {

        /* renamed from: d  reason: collision with root package name */
        private static final Object f13341d = new Object();

        /* renamed from: e  reason: collision with root package name */
        private static Executor f13342e;
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private Executor f13343a;

        /* renamed from: b  reason: collision with root package name */
        private Executor f13344b;

        /* renamed from: c  reason: collision with root package name */
        private final j.f<T> f13345c;

        public a(@NonNull j.f<T> fVar) {
            this.f13345c = fVar;
        }

        @NonNull
        public c<T> a() {
            if (this.f13344b == null) {
                synchronized (f13341d) {
                    if (f13342e == null) {
                        f13342e = Executors.newFixedThreadPool(2);
                    }
                }
                this.f13344b = f13342e;
            }
            return new c<>(this.f13343a, this.f13344b, this.f13345c);
        }

        @NonNull
        public a<T> b(Executor executor) {
            this.f13344b = executor;
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public a<T> c(Executor executor) {
            this.f13343a = executor;
            return this;
        }
    }

    c(@Nullable Executor executor, @NonNull Executor executor2, @NonNull j.f<T> fVar) {
        this.f13338a = executor;
        this.f13339b = executor2;
        this.f13340c = fVar;
    }

    @NonNull
    public Executor a() {
        return this.f13339b;
    }

    @NonNull
    public j.f<T> b() {
        return this.f13340c;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public Executor c() {
        return this.f13338a;
    }
}
