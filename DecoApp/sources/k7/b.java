package k7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentContainerView;
import com.tplink.apps.feature.advanced.more.c;
import t1.c;
import t1.d;

public final class b implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f33662a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final FragmentContainerView f33663b;

    private b(@NonNull LinearLayout linearLayout, @NonNull FragmentContainerView fragmentContainerView) {
        this.f33662a = linearLayout;
        this.f33663b = fragmentContainerView;
    }

    @NonNull
    public static b a(@NonNull View view) {
        int i10 = c.C0293c.nav_host_firewall_fragment;
        FragmentContainerView fragmentContainerView = (FragmentContainerView) d.a(view, i10);
        if (fragmentContainerView != null) {
            return new b((LinearLayout) view, fragmentContainerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static b c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static b d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_ad_activity_firewall_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f33662a;
    }
}
