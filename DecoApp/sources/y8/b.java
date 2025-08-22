package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.smart.onboarding.c;
import t1.c;

public final class b implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final FrameLayout f52739a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final FrameLayout f52740b;

    private b(@NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2) {
        this.f52739a = frameLayout;
        this.f52740b = frameLayout2;
    }

    @NonNull
    public static b a(@NonNull View view) {
        if (view != null) {
            FrameLayout frameLayout = (FrameLayout) view;
            return new b(frameLayout, frameLayout);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static b c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static b d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_activity_iot_base_layout, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public FrameLayout getRoot() {
        return this.f52739a;
    }
}
