package androidx.transition;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

@RequiresApi(18)
class a1 implements b1 {

    /* renamed from: a  reason: collision with root package name */
    private final ViewOverlay f14499a;

    a1(@NonNull View view) {
        this.f14499a = view.getOverlay();
    }

    public void a(@NonNull Drawable drawable) {
        this.f14499a.add(drawable);
    }

    public void b(@NonNull Drawable drawable) {
        this.f14499a.remove(drawable);
    }
}
