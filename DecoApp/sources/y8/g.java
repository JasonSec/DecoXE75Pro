package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.layout.TPImmersiveCoordinatorLayout;
import t1.c;

public final class g implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPImmersiveCoordinatorLayout f52880a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPImmersiveCoordinatorLayout f52881b;

    private g(@NonNull TPImmersiveCoordinatorLayout tPImmersiveCoordinatorLayout, @NonNull TPImmersiveCoordinatorLayout tPImmersiveCoordinatorLayout2) {
        this.f52880a = tPImmersiveCoordinatorLayout;
        this.f52881b = tPImmersiveCoordinatorLayout2;
    }

    @NonNull
    public static g a(@NonNull View view) {
        if (view != null) {
            TPImmersiveCoordinatorLayout tPImmersiveCoordinatorLayout = (TPImmersiveCoordinatorLayout) view;
            return new g(tPImmersiveCoordinatorLayout, tPImmersiveCoordinatorLayout);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static g c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static g d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_activity_onboarding_base, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPImmersiveCoordinatorLayout getRoot() {
        return this.f52880a;
    }
}
