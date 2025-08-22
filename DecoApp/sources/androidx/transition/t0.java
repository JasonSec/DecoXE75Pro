package androidx.transition;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

@RequiresApi(18)
class t0 implements u0 {

    /* renamed from: a  reason: collision with root package name */
    private final ViewGroupOverlay f14763a;

    t0(@NonNull ViewGroup viewGroup) {
        this.f14763a = viewGroup.getOverlay();
    }

    public void a(@NonNull Drawable drawable) {
        this.f14763a.add(drawable);
    }

    public void b(@NonNull Drawable drawable) {
        this.f14763a.remove(drawable);
    }

    public void c(@NonNull View view) {
        this.f14763a.add(view);
    }

    public void d(@NonNull View view) {
        this.f14763a.remove(view);
    }
}
