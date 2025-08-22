package androidx.camera.core;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.util.r;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.Executor;

@RequiresApi(api = 21)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class CameraEffect {

    /* renamed from: e  reason: collision with root package name */
    public static final int f3590e = 1;

    /* renamed from: f  reason: collision with root package name */
    public static final int f3591f = 2;

    /* renamed from: g  reason: collision with root package name */
    public static final int f3592g = 4;

    /* renamed from: a  reason: collision with root package name */
    private final int f3593a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final Executor f3594b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final c3 f3595c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final p1 f3596d;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface Targets {
    }

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final int f3597a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private Executor f3598b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private c3 f3599c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private p1 f3600d;

        public a(int i10) {
            this.f3597a = i10;
        }

        @NonNull
        public CameraEffect a() {
            boolean z10 = true;
            r.o(this.f3598b != null, "Must have a executor");
            boolean z11 = this.f3600d != null;
            if (this.f3599c == null) {
                z10 = false;
            }
            r.o(z11 ^ z10, "Must have one and only one processor");
            c3 c3Var = this.f3599c;
            return c3Var != null ? new CameraEffect(this.f3597a, this.f3598b, c3Var) : new CameraEffect(this.f3597a, this.f3598b, this.f3600d);
        }

        @NonNull
        public a b(@NonNull Executor executor, @NonNull p1 p1Var) {
            this.f3598b = executor;
            this.f3600d = p1Var;
            return this;
        }

        @NonNull
        public a c(@NonNull Executor executor, @NonNull c3 c3Var) {
            this.f3598b = executor;
            this.f3599c = c3Var;
            return this;
        }
    }

    protected CameraEffect(int i10, @NonNull Executor executor, @NonNull c3 c3Var) {
        this.f3593a = i10;
        this.f3594b = executor;
        this.f3595c = c3Var;
        this.f3596d = null;
    }

    protected CameraEffect(int i10, @NonNull Executor executor, @NonNull p1 p1Var) {
        this.f3593a = i10;
        this.f3594b = executor;
        this.f3595c = null;
        this.f3596d = p1Var;
    }

    @Nullable
    public p1 a() {
        return this.f3596d;
    }

    @NonNull
    public Executor b() {
        return this.f3594b;
    }

    @Nullable
    public c3 c() {
        return this.f3595c;
    }

    public int d() {
        return this.f3593a;
    }
}
