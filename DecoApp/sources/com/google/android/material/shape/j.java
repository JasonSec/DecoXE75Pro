package com.google.android.material.shape;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.material.internal.j0;

public class j {
    private j() {
    }

    @NonNull
    static e a(int i10) {
        return i10 != 0 ? i10 != 1 ? b() : new f() : new m();
    }

    @NonNull
    static e b() {
        return new m();
    }

    @NonNull
    static g c() {
        return new g();
    }

    public static void d(@NonNull View view, float f10) {
        Drawable background = view.getBackground();
        if (background instanceof MaterialShapeDrawable) {
            ((MaterialShapeDrawable) background).n0(f10);
        }
    }

    public static void e(@NonNull View view) {
        Drawable background = view.getBackground();
        if (background instanceof MaterialShapeDrawable) {
            f(view, (MaterialShapeDrawable) background);
        }
    }

    public static void f(@NonNull View view, @NonNull MaterialShapeDrawable materialShapeDrawable) {
        if (materialShapeDrawable.b0()) {
            materialShapeDrawable.s0(j0.n(view));
        }
    }
}
