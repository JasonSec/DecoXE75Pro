package androidx.transition;

import android.annotation.SuppressLint;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

@RequiresApi(22)
class l1 extends j1 {

    /* renamed from: l  reason: collision with root package name */
    private static boolean f14665l = true;

    l1() {
    }

    @SuppressLint({"NewApi"})
    public void f(@NonNull View view, int i10, int i11, int i12, int i13) {
        if (f14665l) {
            try {
                view.setLeftTopRightBottom(i10, i11, i12, i13);
            } catch (NoSuchMethodError unused) {
                f14665l = false;
            }
        }
    }
}
