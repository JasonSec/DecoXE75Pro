package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.appbar.AppBarLayout;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.tablayout.TPTabLayout;
import com.tplink.design.topbar.TPMaterialToolBar;
import t1.c;
import t1.d;

public final class f implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f47249a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final AppBarLayout f47250b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTabLayout f47251c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final LinearLayout f47252d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPMaterialToolBar f47253e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ViewPager2 f47254f;

    private f(@NonNull CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, @NonNull TPTabLayout tPTabLayout, @NonNull LinearLayout linearLayout, @NonNull TPMaterialToolBar tPMaterialToolBar, @NonNull ViewPager2 viewPager2) {
        this.f47249a = coordinatorLayout;
        this.f47250b = appBarLayout;
        this.f47251c = tPTabLayout;
        this.f47252d = linearLayout;
        this.f47253e = tPMaterialToolBar;
        this.f47254f = viewPager2;
    }

    @NonNull
    public static f a(@NonNull View view) {
        int i10 = c.d.app_bar;
        AppBarLayout appBarLayout = (AppBarLayout) d.a(view, i10);
        if (appBarLayout != null) {
            i10 = c.d.tab_layout;
            TPTabLayout tPTabLayout = (TPTabLayout) d.a(view, i10);
            if (tPTabLayout != null) {
                i10 = c.d.tab_ll;
                LinearLayout linearLayout = (LinearLayout) d.a(view, i10);
                if (linearLayout != null) {
                    i10 = c.d.toolbar;
                    TPMaterialToolBar tPMaterialToolBar = (TPMaterialToolBar) d.a(view, i10);
                    if (tPMaterialToolBar != null) {
                        i10 = c.d.view_pager;
                        ViewPager2 viewPager2 = (ViewPager2) d.a(view, i10);
                        if (viewPager2 != null) {
                            return new f((CoordinatorLayout) view, appBarLayout, tPTabLayout, linearLayout, tPMaterialToolBar, viewPager2);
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
        View inflate = layoutInflater.inflate(c.e.activity_parent_control_insight_websites, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f47249a;
    }
}
