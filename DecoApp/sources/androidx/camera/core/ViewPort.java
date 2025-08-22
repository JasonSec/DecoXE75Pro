package androidx.camera.core;

import android.util.Rational;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.util.r;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@RequiresApi(21)
public final class ViewPort {

    /* renamed from: e  reason: collision with root package name */
    public static final int f3867e = 0;

    /* renamed from: f  reason: collision with root package name */
    public static final int f3868f = 1;

    /* renamed from: g  reason: collision with root package name */
    public static final int f3869g = 2;

    /* renamed from: h  reason: collision with root package name */
    public static final int f3870h = 3;

    /* renamed from: a  reason: collision with root package name */
    private int f3871a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private Rational f3872b;

    /* renamed from: c  reason: collision with root package name */
    private int f3873c;

    /* renamed from: d  reason: collision with root package name */
    private int f3874d;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface LayoutDirection {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface ScaleType {
    }

    public static final class a {

        /* renamed from: e  reason: collision with root package name */
        private static final int f3875e = 0;

        /* renamed from: f  reason: collision with root package name */
        private static final int f3876f = 1;

        /* renamed from: a  reason: collision with root package name */
        private int f3877a = 1;

        /* renamed from: b  reason: collision with root package name */
        private final Rational f3878b;

        /* renamed from: c  reason: collision with root package name */
        private final int f3879c;

        /* renamed from: d  reason: collision with root package name */
        private int f3880d = 0;

        public a(@NonNull Rational rational, int i10) {
            this.f3878b = rational;
            this.f3879c = i10;
        }

        @NonNull
        public ViewPort a() {
            r.m(this.f3878b, "The crop aspect ratio must be set.");
            return new ViewPort(this.f3877a, this.f3878b, this.f3879c, this.f3880d);
        }

        @NonNull
        public a b(int i10) {
            this.f3880d = i10;
            return this;
        }

        @NonNull
        public a c(int i10) {
            this.f3877a = i10;
            return this;
        }
    }

    ViewPort(int i10, @NonNull Rational rational, int i11, int i12) {
        this.f3871a = i10;
        this.f3872b = rational;
        this.f3873c = i11;
        this.f3874d = i12;
    }

    @NonNull
    public Rational a() {
        return this.f3872b;
    }

    public int b() {
        return this.f3874d;
    }

    public int c() {
        return this.f3873c;
    }

    public int d() {
        return this.f3871a;
    }
}
