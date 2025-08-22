package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.parentalcontrols.athome.c;

public final class c implements t1.c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final FrameLayout f47183a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final FrameLayout f47184b;

    private c(@NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2) {
        this.f47183a = frameLayout;
        this.f47184b = frameLayout2;
    }

    @NonNull
    public static c a(@NonNull View view) {
        if (view != null) {
            FrameLayout frameLayout = (FrameLayout) view;
            return new c(frameLayout, frameLayout);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static c c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static c d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.activity_parent_control_container, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public FrameLayout getRoot() {
        return this.f47183a;
    }
}
