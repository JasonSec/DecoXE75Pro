package androidx.camera.core;

import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.util.r;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;

@RequiresApi(21)
public final class FocusMeteringAction {

    /* renamed from: e  reason: collision with root package name */
    public static final int f3639e = 1;

    /* renamed from: f  reason: collision with root package name */
    public static final int f3640f = 2;

    /* renamed from: g  reason: collision with root package name */
    public static final int f3641g = 4;

    /* renamed from: h  reason: collision with root package name */
    static final int f3642h = 7;

    /* renamed from: i  reason: collision with root package name */
    static final long f3643i = 5000;

    /* renamed from: a  reason: collision with root package name */
    private final List<c2> f3644a;

    /* renamed from: b  reason: collision with root package name */
    private final List<c2> f3645b;

    /* renamed from: c  reason: collision with root package name */
    private final List<c2> f3646c;

    /* renamed from: d  reason: collision with root package name */
    private final long f3647d;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface MeteringMode {
    }

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        final List<c2> f3648a;

        /* renamed from: b  reason: collision with root package name */
        final List<c2> f3649b;

        /* renamed from: c  reason: collision with root package name */
        final List<c2> f3650c;

        /* renamed from: d  reason: collision with root package name */
        long f3651d;

        public a(@NonNull c2 c2Var) {
            this(c2Var, 7);
        }

        public a(@NonNull c2 c2Var, int i10) {
            this.f3648a = new ArrayList();
            this.f3649b = new ArrayList();
            this.f3650c = new ArrayList();
            this.f3651d = 5000;
            b(c2Var, i10);
        }

        @NonNull
        public a a(@NonNull c2 c2Var) {
            return b(c2Var, 7);
        }

        @NonNull
        public a b(@NonNull c2 c2Var, int i10) {
            boolean z10 = false;
            r.b(c2Var != null, "Point cannot be null.");
            if (i10 >= 1 && i10 <= 7) {
                z10 = true;
            }
            r.b(z10, "Invalid metering mode " + i10);
            if ((i10 & 1) != 0) {
                this.f3648a.add(c2Var);
            }
            if ((i10 & 2) != 0) {
                this.f3649b.add(c2Var);
            }
            if ((i10 & 4) != 0) {
                this.f3650c.add(c2Var);
            }
            return this;
        }

        @NonNull
        public FocusMeteringAction c() {
            return new FocusMeteringAction(this);
        }

        @NonNull
        public a d() {
            this.f3651d = 0;
            return this;
        }

        @NonNull
        public a e(@IntRange(from = 1) long j10, @NonNull TimeUnit timeUnit) {
            r.b(j10 >= 1, "autoCancelDuration must be at least 1");
            this.f3651d = timeUnit.toMillis(j10);
            return this;
        }
    }

    FocusMeteringAction(a aVar) {
        this.f3644a = Collections.unmodifiableList(aVar.f3648a);
        this.f3645b = Collections.unmodifiableList(aVar.f3649b);
        this.f3646c = Collections.unmodifiableList(aVar.f3650c);
        this.f3647d = aVar.f3651d;
    }

    public long a() {
        return this.f3647d;
    }

    @NonNull
    public List<c2> b() {
        return this.f3645b;
    }

    @NonNull
    public List<c2> c() {
        return this.f3644a;
    }

    @NonNull
    public List<c2> d() {
        return this.f3646c;
    }

    public boolean e() {
        return this.f3647d > 0;
    }
}
