package o7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.tplink.apps.feature.internet.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.topbar.TPTopBar;
import t1.c;
import t1.d;

public final class f implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f33895a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TabLayout f33896b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ViewPager2 f33897c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f33898d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f33899e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTopBar f33900f;

    private f(@NonNull LinearLayout linearLayout, @NonNull TabLayout tabLayout, @NonNull ViewPager2 viewPager2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTopBar tPTopBar) {
        this.f33895a = linearLayout;
        this.f33896b = tabLayout;
        this.f33897c = viewPager2;
        this.f33898d = tPConstraintCardView;
        this.f33899e = tPTwoLineItemView;
        this.f33900f = tPTopBar;
    }

    @NonNull
    public static f a(@NonNull View view) {
        int i10 = c.b.mp_iptv_setting_tab_layout;
        TabLayout tabLayout = (TabLayout) d.a(view, i10);
        if (tabLayout != null) {
            i10 = c.b.mp_iptv_setting_viewpager;
            ViewPager2 viewPager2 = (ViewPager2) d.a(view, i10);
            if (viewPager2 != null) {
                i10 = c.b.mp_profile_name_cv;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
                if (tPConstraintCardView != null) {
                    i10 = c.b.mp_profile_name_item;
                    TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, i10);
                    if (tPTwoLineItemView != null) {
                        i10 = c.b.mp_top_bar;
                        TPTopBar tPTopBar = (TPTopBar) d.a(view, i10);
                        if (tPTopBar != null) {
                            return new f((LinearLayout) view, tabLayout, viewPager2, tPConstraintCardView, tPTwoLineItemView, tPTopBar);
                        }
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
        View inflate = layoutInflater.inflate(c.C0296c.mp_wl_fragment_multiwan_dial_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f33895a;
    }
}
