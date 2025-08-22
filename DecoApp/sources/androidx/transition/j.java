package androidx.transition;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class j extends Transition {

    /* renamed from: i1  reason: collision with root package name */
    private static final String f14615i1 = "android:changeScroll:x";

    /* renamed from: v1  reason: collision with root package name */
    private static final String f14616v1 = "android:changeScroll:y";

    /* renamed from: x1  reason: collision with root package name */
    private static final String[] f14617x1 = {f14615i1, f14616v1};

    public j() {
    }

    public j(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void E0(p0 p0Var) {
        p0Var.f14718a.put(f14615i1, Integer.valueOf(p0Var.f14719b.getScrollX()));
        p0Var.f14718a.put(f14616v1, Integer.valueOf(p0Var.f14719b.getScrollY()));
    }

    @Nullable
    public String[] V() {
        return f14617x1;
    }

    public void k(@NonNull p0 p0Var) {
        E0(p0Var);
    }

    public void o(@NonNull p0 p0Var) {
        E0(p0Var);
    }

    @Nullable
    public Animator s(@NonNull ViewGroup viewGroup, @Nullable p0 p0Var, @Nullable p0 p0Var2) {
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2 = null;
        if (p0Var == null || p0Var2 == null) {
            return null;
        }
        View view = p0Var2.f14719b;
        int intValue = ((Integer) p0Var.f14718a.get(f14615i1)).intValue();
        int intValue2 = ((Integer) p0Var2.f14718a.get(f14615i1)).intValue();
        int intValue3 = ((Integer) p0Var.f14718a.get(f14616v1)).intValue();
        int intValue4 = ((Integer) p0Var2.f14718a.get(f14616v1)).intValue();
        if (intValue != intValue2) {
            view.setScrollX(intValue);
            objectAnimator = ObjectAnimator.ofInt(view, "scrollX", new int[]{intValue, intValue2});
        } else {
            objectAnimator = null;
        }
        if (intValue3 != intValue4) {
            view.setScrollY(intValue3);
            objectAnimator2 = ObjectAnimator.ofInt(view, "scrollY", new int[]{intValue3, intValue4});
        }
        return o0.c(objectAnimator, objectAnimator2);
    }
}
