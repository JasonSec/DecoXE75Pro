package s7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentContainerView;
import com.google.android.material.tabs.TabLayout;
import com.tplink.apps.feature.ip.c;
import com.tplink.design.indicator.TPLoadingIndicator;
import t1.c;
import t1.d;

public final class f implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f34853a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final FragmentContainerView f34854b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPLoadingIndicator f34855c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final NestedScrollView f34856d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TabLayout f34857e;

    private f(@NonNull ConstraintLayout constraintLayout, @NonNull FragmentContainerView fragmentContainerView, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull NestedScrollView nestedScrollView, @NonNull TabLayout tabLayout) {
        this.f34853a = constraintLayout;
        this.f34854b = fragmentContainerView;
        this.f34855c = tPLoadingIndicator;
        this.f34856d = nestedScrollView;
        this.f34857e = tabLayout;
    }

    @NonNull
    public static f a(@NonNull View view) {
        int i10 = c.b.lan_ip_fcv;
        FragmentContainerView fragmentContainerView = (FragmentContainerView) d.a(view, i10);
        if (fragmentContainerView != null) {
            i10 = c.b.lan_ip_loading;
            TPLoadingIndicator tPLoadingIndicator = (TPLoadingIndicator) d.a(view, i10);
            if (tPLoadingIndicator != null) {
                i10 = c.b.lan_ip_nsv;
                NestedScrollView nestedScrollView = (NestedScrollView) d.a(view, i10);
                if (nestedScrollView != null) {
                    i10 = c.b.lan_ip_tl;
                    TabLayout tabLayout = (TabLayout) d.a(view, i10);
                    if (tabLayout != null) {
                        return new f((ConstraintLayout) view, fragmentContainerView, tPLoadingIndicator, nestedScrollView, tabLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static f c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static f d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0297c.mp_wl_fragment_lan_ip, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f34853a;
    }
}
