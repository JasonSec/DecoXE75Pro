package a3;

import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

public final class c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final View f22351a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f22352b = false;
    @IdRes

    /* renamed from: c  reason: collision with root package name */
    private int f22353c = 0;

    public c(b bVar) {
        this.f22351a = (View) bVar;
    }

    private void a() {
        ViewParent parent = this.f22351a.getParent();
        if (parent instanceof CoordinatorLayout) {
            ((CoordinatorLayout) parent).j(this.f22351a);
        }
    }

    @IdRes
    public int b() {
        return this.f22353c;
    }

    public boolean c() {
        return this.f22352b;
    }

    public void d(@NonNull Bundle bundle) {
        this.f22352b = bundle.getBoolean("expanded", false);
        this.f22353c = bundle.getInt("expandedComponentIdHint", 0);
        if (this.f22352b) {
            a();
        }
    }

    @NonNull
    public Bundle e() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", this.f22352b);
        bundle.putInt("expandedComponentIdHint", this.f22353c);
        return bundle;
    }

    public boolean f(boolean z10) {
        if (this.f22352b == z10) {
            return false;
        }
        this.f22352b = z10;
        a();
        return true;
    }

    public void g(@IdRes int i10) {
        this.f22353c = i10;
    }
}
