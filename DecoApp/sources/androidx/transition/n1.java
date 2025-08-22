package androidx.transition;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

@RequiresApi(23)
class n1 extends l1 {

    /* renamed from: m  reason: collision with root package name */
    private static boolean f14691m = true;

    n1() {
    }

    @SuppressLint({"NewApi"})
    public void h(@NonNull View view, int i10) {
        if (Build.VERSION.SDK_INT == 28) {
            super.h(view, i10);
        } else if (f14691m) {
            try {
                view.setTransitionVisibility(i10);
            } catch (NoSuchMethodError unused) {
                f14691m = false;
            }
        }
    }
}
