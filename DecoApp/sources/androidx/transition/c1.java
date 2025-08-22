package androidx.transition;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;

class c1 {

    /* renamed from: a  reason: collision with root package name */
    private static final p1 f14512a = (Build.VERSION.SDK_INT >= 29 ? new o1() : new n1());

    /* renamed from: b  reason: collision with root package name */
    private static final String f14513b = "ViewUtils";

    /* renamed from: c  reason: collision with root package name */
    static final Property<View, Float> f14514c = new a(Float.class, "translationAlpha");

    /* renamed from: d  reason: collision with root package name */
    static final Property<View, Rect> f14515d = new b(Rect.class, "clipBounds");

    class a extends Property<View, Float> {
        a(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public Float get(View view) {
            return Float.valueOf(c1.c(view));
        }

        /* renamed from: b */
        public void set(View view, Float f10) {
            c1.h(view, f10.floatValue());
        }
    }

    class b extends Property<View, Rect> {
        b(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public Rect get(View view) {
            return ViewCompat.P(view);
        }

        /* renamed from: b */
        public void set(View view, Rect rect) {
            ViewCompat.M1(view, rect);
        }
    }

    private c1() {
    }

    static void a(@NonNull View view) {
        f14512a.a(view);
    }

    static b1 b(@NonNull View view) {
        return new a1(view);
    }

    static float c(@NonNull View view) {
        return f14512a.c(view);
    }

    static t1 d(@NonNull View view) {
        return new s1(view);
    }

    static void e(@NonNull View view) {
        f14512a.d(view);
    }

    static void f(@NonNull View view, @Nullable Matrix matrix) {
        f14512a.e(view, matrix);
    }

    static void g(@NonNull View view, int i10, int i11, int i12, int i13) {
        f14512a.f(view, i10, i11, i12, i13);
    }

    static void h(@NonNull View view, float f10) {
        f14512a.g(view, f10);
    }

    static void i(@NonNull View view, int i10) {
        f14512a.h(view, i10);
    }

    static void j(@NonNull View view, @NonNull Matrix matrix) {
        f14512a.i(view, matrix);
    }

    static void k(@NonNull View view, @NonNull Matrix matrix) {
        f14512a.j(view, matrix);
    }
}
