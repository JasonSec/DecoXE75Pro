package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.annotation.DoNotInline;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

public final class t3 {

    /* renamed from: a  reason: collision with root package name */
    public static final int f9993a = 8;

    /* renamed from: b  reason: collision with root package name */
    public static final int f9994b = 9;

    /* renamed from: c  reason: collision with root package name */
    public static final int f9995c = 10;

    @RequiresApi(16)
    static class a {
        private a() {
        }

        @DoNotInline
        static void a(@NonNull Window window, boolean z10) {
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z10 ? systemUiVisibility & -1793 : systemUiVisibility | 1792);
        }
    }

    @RequiresApi(28)
    static class b {
        private b() {
        }

        @DoNotInline
        static <T> T a(Window window, int i10) {
            return window.requireViewById(i10);
        }
    }

    @RequiresApi(30)
    static class c {
        private c() {
        }

        @DoNotInline
        static void a(@NonNull Window window, boolean z10) {
            window.setDecorFitsSystemWindows(z10);
        }
    }

    private t3() {
    }

    @NonNull
    public static u5 a(@NonNull Window window, @NonNull View view) {
        return new u5(window, view);
    }

    @NonNull
    public static <T extends View> T b(@NonNull Window window, @IdRes int i10) {
        if (Build.VERSION.SDK_INT >= 28) {
            return (View) b.a(window, i10);
        }
        T findViewById = window.findViewById(i10);
        if (findViewById != null) {
            return findViewById;
        }
        throw new IllegalArgumentException("ID does not reference a View inside this Window");
    }

    public static void c(@NonNull Window window, boolean z10) {
        if (Build.VERSION.SDK_INT >= 30) {
            c.a(window, z10);
        } else {
            a.a(window, z10);
        }
    }
}
