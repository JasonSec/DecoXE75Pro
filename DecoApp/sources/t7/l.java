package t7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentContainerView;
import com.tplink.apps.feature.iptv.c;
import t1.c;

public final class l implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final FragmentContainerView f35053a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final FragmentContainerView f35054b;

    private l(@NonNull FragmentContainerView fragmentContainerView, @NonNull FragmentContainerView fragmentContainerView2) {
        this.f35053a = fragmentContainerView;
        this.f35054b = fragmentContainerView2;
    }

    @NonNull
    public static l a(@NonNull View view) {
        if (view != null) {
            FragmentContainerView fragmentContainerView = (FragmentContainerView) view;
            return new l(fragmentContainerView, fragmentContainerView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static l c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static l d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.b.mp_wl_sheet_iptv_multiwan_container, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public FragmentContainerView getRoot() {
        return this.f35053a;
    }
}
