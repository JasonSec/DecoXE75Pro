package com.tplink.tpm5.component.antivirus;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.tplink.libtputility.platform.a;
import org.jetbrains.annotations.NotNull;

public class AntivirusCardBehavior extends AppBarLayout.ScrollingViewBehavior {

    /* renamed from: m  reason: collision with root package name */
    private float f59696m = 0.0f;

    public AntivirusCardBehavior() {
    }

    public AntivirusCardBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public boolean i(@NotNull CoordinatorLayout coordinatorLayout, @NotNull View view, @NotNull View view2) {
        return view2 instanceof AppBarLayout;
    }

    public boolean l(@NotNull CoordinatorLayout coordinatorLayout, @NotNull View view, @NotNull View view2) {
        if (this.f59696m == 0.0f) {
            this.f59696m = (float) a.b(coordinatorLayout.getContext(), 42.0f);
        }
        float y10 = view2.getY() / ((float) (view2.getHeight() - a.b(coordinatorLayout.getContext(), 120.0f)));
        float b10 = (1.0f + y10) * ((float) a.b(coordinatorLayout.getContext(), 42.0f));
        this.f59696m = b10;
        view.setTranslationY(y10 * b10);
        if (!view.isNestedScrollingEnabled()) {
            view.setTranslationY(-this.f59696m);
        }
        return super.l(coordinatorLayout, view, view2);
    }
}
