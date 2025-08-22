package t7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentContainerView;
import com.tplink.apps.feature.iptv.c;
import t1.c;

public final class b implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final FragmentContainerView f34965a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final FragmentContainerView f34966b;

    private b(@NonNull FragmentContainerView fragmentContainerView, @NonNull FragmentContainerView fragmentContainerView2) {
        this.f34965a = fragmentContainerView;
        this.f34966b = fragmentContainerView2;
    }

    @NonNull
    public static b a(@NonNull View view) {
        if (view != null) {
            FragmentContainerView fragmentContainerView = (FragmentContainerView) view;
            return new b(fragmentContainerView, fragmentContainerView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static b c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static b d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.b.mp_wl_activity_iptv_wan, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public FragmentContainerView getRoot() {
        return this.f34965a;
    }
}
