package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.tpm5.R;
import com.tplink.tpm5.widget.ImmersiveCoordinatorLayout;
import t1.c;

public final class w4 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ImmersiveCoordinatorLayout f86095a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImmersiveCoordinatorLayout f86096b;

    private w4(@NonNull ImmersiveCoordinatorLayout immersiveCoordinatorLayout, @NonNull ImmersiveCoordinatorLayout immersiveCoordinatorLayout2) {
        this.f86095a = immersiveCoordinatorLayout;
        this.f86096b = immersiveCoordinatorLayout2;
    }

    @NonNull
    public static w4 a(@NonNull View view) {
        if (view != null) {
            ImmersiveCoordinatorLayout immersiveCoordinatorLayout = (ImmersiveCoordinatorLayout) view;
            return new w4(immersiveCoordinatorLayout, immersiveCoordinatorLayout);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static w4 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static w4 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_onboarding_base, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ImmersiveCoordinatorLayout getRoot() {
        return this.f86095a;
    }
}
