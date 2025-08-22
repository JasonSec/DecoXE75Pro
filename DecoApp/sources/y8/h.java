package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.layout.TPImmersiveCoordinatorLayout;
import t1.c;

public final class h implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPImmersiveCoordinatorLayout f52908a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPImmersiveCoordinatorLayout f52909b;

    private h(@NonNull TPImmersiveCoordinatorLayout tPImmersiveCoordinatorLayout, @NonNull TPImmersiveCoordinatorLayout tPImmersiveCoordinatorLayout2) {
        this.f52908a = tPImmersiveCoordinatorLayout;
        this.f52909b = tPImmersiveCoordinatorLayout2;
    }

    @NonNull
    public static h a(@NonNull View view) {
        if (view != null) {
            TPImmersiveCoordinatorLayout tPImmersiveCoordinatorLayout = (TPImmersiveCoordinatorLayout) view;
            return new h(tPImmersiveCoordinatorLayout, tPImmersiveCoordinatorLayout);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static h c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static h d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_activity_placement_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPImmersiveCoordinatorLayout getRoot() {
        return this.f52908a;
    }
}
