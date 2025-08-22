package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.tabs.TabLayout;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class h implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f47288a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TabLayout f47289b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ViewPager2 f47290c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextView f47291d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final MaterialToolbar f47292e;

    private h(@NonNull ConstraintLayout constraintLayout, @NonNull TabLayout tabLayout, @NonNull ViewPager2 viewPager2, @NonNull TPTextView tPTextView, @NonNull MaterialToolbar materialToolbar) {
        this.f47288a = constraintLayout;
        this.f47289b = tabLayout;
        this.f47290c = viewPager2;
        this.f47291d = tPTextView;
        this.f47292e = materialToolbar;
    }

    @NonNull
    public static h a(@NonNull View view) {
        int i10 = c.d.random_mac_tab_layout;
        TabLayout tabLayout = (TabLayout) d.a(view, i10);
        if (tabLayout != null) {
            i10 = c.d.random_mac_tab_viewpager;
            ViewPager2 viewPager2 = (ViewPager2) d.a(view, i10);
            if (viewPager2 != null) {
                i10 = c.d.random_mac_tittle;
                TPTextView tPTextView = (TPTextView) d.a(view, i10);
                if (tPTextView != null) {
                    i10 = c.d.toolbar;
                    MaterialToolbar materialToolbar = (MaterialToolbar) d.a(view, i10);
                    if (materialToolbar != null) {
                        return new h((ConstraintLayout) view, tabLayout, viewPager2, tPTextView, materialToolbar);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static h c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static h d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.activity_parent_control_random_mac, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f47288a;
    }
}
