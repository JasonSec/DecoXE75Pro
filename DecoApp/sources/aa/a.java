package aa;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.tplink.apps.feature.voip.c;
import t1.c;
import t1.d;

public final class a implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f35519a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final g f35520b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TabLayout f35521c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ViewPager2 f35522d;

    private a(@NonNull ConstraintLayout constraintLayout, @NonNull g gVar, @NonNull TabLayout tabLayout, @NonNull ViewPager2 viewPager2) {
        this.f35519a = constraintLayout;
        this.f35520b = gVar;
        this.f35521c = tabLayout;
        this.f35522d = viewPager2;
    }

    @NonNull
    public static a a(@NonNull View view) {
        int i10 = c.a.toolbar;
        View a10 = d.a(view, i10);
        if (a10 != null) {
            g a11 = g.a(a10);
            int i11 = c.a.voip_connection_tab_layout;
            TabLayout tabLayout = (TabLayout) d.a(view, i11);
            if (tabLayout != null) {
                i11 = c.a.voip_connection_viewpager;
                ViewPager2 viewPager2 = (ViewPager2) d.a(view, i11);
                if (viewPager2 != null) {
                    return new a((ConstraintLayout) view, a11, tabLayout, viewPager2);
                }
            }
            i10 = i11;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static a d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.b.mp_wl_activity_voip_connection_info, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f35519a;
    }
}
