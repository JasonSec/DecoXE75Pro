package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.lib.networktoolsbox.c;
import t1.c;

public final class h0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final FrameLayout f66436a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final FrameLayout f66437b;

    private h0(@NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2) {
        this.f66436a = frameLayout;
        this.f66437b = frameLayout2;
    }

    @NonNull
    public static h0 a(@NonNull View view) {
        if (view != null) {
            FrameLayout frameLayout = (FrameLayout) view;
            return new h0(frameLayout, frameLayout);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static h0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static h0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_fragment_modal_base, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public FrameLayout getRoot() {
        return this.f66436a;
    }
}
