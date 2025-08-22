package androidx.transition;

import android.annotation.SuppressLint;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

@RequiresApi(19)
class f1 extends p1 {

    /* renamed from: h  reason: collision with root package name */
    private static boolean f14527h = true;

    f1() {
    }

    public void a(@NonNull View view) {
    }

    @SuppressLint({"NewApi"})
    public float c(@NonNull View view) {
        if (f14527h) {
            try {
                return view.getTransitionAlpha();
            } catch (NoSuchMethodError unused) {
                f14527h = false;
            }
        }
        return view.getAlpha();
    }

    public void d(@NonNull View view) {
    }

    @SuppressLint({"NewApi"})
    public void g(@NonNull View view, float f10) {
        if (f14527h) {
            try {
                view.setTransitionAlpha(f10);
                return;
            } catch (NoSuchMethodError unused) {
                f14527h = false;
            }
        }
        view.setAlpha(f10);
    }
}
