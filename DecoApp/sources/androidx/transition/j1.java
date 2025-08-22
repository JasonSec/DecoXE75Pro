package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

@RequiresApi(21)
class j1 extends f1 {

    /* renamed from: i  reason: collision with root package name */
    private static boolean f14618i = true;

    /* renamed from: j  reason: collision with root package name */
    private static boolean f14619j = true;

    /* renamed from: k  reason: collision with root package name */
    private static boolean f14620k = true;

    j1() {
    }

    @SuppressLint({"NewApi"})
    public void e(@NonNull View view, @Nullable Matrix matrix) {
        if (f14618i) {
            try {
                view.setAnimationMatrix(matrix);
            } catch (NoSuchMethodError unused) {
                f14618i = false;
            }
        }
    }

    @SuppressLint({"NewApi"})
    public void i(@NonNull View view, @NonNull Matrix matrix) {
        if (f14619j) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                f14619j = false;
            }
        }
    }

    @SuppressLint({"NewApi"})
    public void j(@NonNull View view, @NonNull Matrix matrix) {
        if (f14620k) {
            try {
                view.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                f14620k = false;
            }
        }
    }
}
