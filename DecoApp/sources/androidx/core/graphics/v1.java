package androidx.core.graphics;

import android.graphics.Insets;
import android.graphics.Rect;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;

public final class v1 {
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public static final v1 f8995e = new v1(0, 0, 0, 0);

    /* renamed from: a  reason: collision with root package name */
    public final int f8996a;

    /* renamed from: b  reason: collision with root package name */
    public final int f8997b;

    /* renamed from: c  reason: collision with root package name */
    public final int f8998c;

    /* renamed from: d  reason: collision with root package name */
    public final int f8999d;

    @RequiresApi(29)
    static class a {
        private a() {
        }

        @DoNotInline
        static Insets a(int i10, int i11, int i12, int i13) {
            return Insets.of(i10, i11, i12, i13);
        }
    }

    private v1(int i10, int i11, int i12, int i13) {
        this.f8996a = i10;
        this.f8997b = i11;
        this.f8998c = i12;
        this.f8999d = i13;
    }

    @NonNull
    public static v1 a(@NonNull v1 v1Var, @NonNull v1 v1Var2) {
        return d(v1Var.f8996a + v1Var2.f8996a, v1Var.f8997b + v1Var2.f8997b, v1Var.f8998c + v1Var2.f8998c, v1Var.f8999d + v1Var2.f8999d);
    }

    @NonNull
    public static v1 b(@NonNull v1 v1Var, @NonNull v1 v1Var2) {
        return d(Math.max(v1Var.f8996a, v1Var2.f8996a), Math.max(v1Var.f8997b, v1Var2.f8997b), Math.max(v1Var.f8998c, v1Var2.f8998c), Math.max(v1Var.f8999d, v1Var2.f8999d));
    }

    @NonNull
    public static v1 c(@NonNull v1 v1Var, @NonNull v1 v1Var2) {
        return d(Math.min(v1Var.f8996a, v1Var2.f8996a), Math.min(v1Var.f8997b, v1Var2.f8997b), Math.min(v1Var.f8998c, v1Var2.f8998c), Math.min(v1Var.f8999d, v1Var2.f8999d));
    }

    @NonNull
    public static v1 d(int i10, int i11, int i12, int i13) {
        return (i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) ? f8995e : new v1(i10, i11, i12, i13);
    }

    @NonNull
    public static v1 e(@NonNull Rect rect) {
        return d(rect.left, rect.top, rect.right, rect.bottom);
    }

    @NonNull
    public static v1 f(@NonNull v1 v1Var, @NonNull v1 v1Var2) {
        return d(v1Var.f8996a - v1Var2.f8996a, v1Var.f8997b - v1Var2.f8997b, v1Var.f8998c - v1Var2.f8998c, v1Var.f8999d - v1Var2.f8999d);
    }

    @RequiresApi(api = 29)
    @NonNull
    public static v1 g(@NonNull Insets insets) {
        return d(insets.left, insets.top, insets.right, insets.bottom);
    }

    @RequiresApi(api = 29)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @NonNull
    @Deprecated
    public static v1 i(@NonNull Insets insets) {
        return g(insets);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || v1.class != obj.getClass()) {
            return false;
        }
        v1 v1Var = (v1) obj;
        return this.f8999d == v1Var.f8999d && this.f8996a == v1Var.f8996a && this.f8998c == v1Var.f8998c && this.f8997b == v1Var.f8997b;
    }

    @RequiresApi(29)
    @NonNull
    public Insets h() {
        return a.a(this.f8996a, this.f8997b, this.f8998c, this.f8999d);
    }

    public int hashCode() {
        return (((((this.f8996a * 31) + this.f8997b) * 31) + this.f8998c) * 31) + this.f8999d;
    }

    @NonNull
    public String toString() {
        return "Insets{left=" + this.f8996a + ", top=" + this.f8997b + ", right=" + this.f8998c + ", bottom=" + this.f8999d + '}';
    }
}
