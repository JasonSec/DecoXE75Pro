package u9;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.tabs.TabLayout;
import com.tplink.apps.feature.trafficusage.c;
import t1.c;

public final class a implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f51956a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final AppBarLayout f51957b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final CollapsingToolbarLayout f51958c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TabLayout f51959d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final g f51960e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ViewPager2 f51961f;

    private a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, @NonNull CollapsingToolbarLayout collapsingToolbarLayout, @NonNull TabLayout tabLayout, @NonNull g gVar, @NonNull ViewPager2 viewPager2) {
        this.f51956a = coordinatorLayout;
        this.f51957b = appBarLayout;
        this.f51958c = collapsingToolbarLayout;
        this.f51959d = tabLayout;
        this.f51960e = gVar;
        this.f51961f = viewPager2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0021, code lost:
        r0 = com.tplink.apps.feature.trafficusage.c.C0364c.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static u9.a a(@androidx.annotation.NonNull android.view.View r9) {
        /*
            int r0 = com.tplink.apps.feature.trafficusage.c.C0364c.app_bar
            android.view.View r1 = t1.d.a(r9, r0)
            r4 = r1
            com.google.android.material.appbar.AppBarLayout r4 = (com.google.android.material.appbar.AppBarLayout) r4
            if (r4 == 0) goto L_0x0042
            int r0 = com.tplink.apps.feature.trafficusage.c.C0364c.collapse_tl
            android.view.View r1 = t1.d.a(r9, r0)
            r5 = r1
            com.google.android.material.appbar.CollapsingToolbarLayout r5 = (com.google.android.material.appbar.CollapsingToolbarLayout) r5
            if (r5 == 0) goto L_0x0042
            int r0 = com.tplink.apps.feature.trafficusage.c.C0364c.tab_layout
            android.view.View r1 = t1.d.a(r9, r0)
            r6 = r1
            com.google.android.material.tabs.TabLayout r6 = (com.google.android.material.tabs.TabLayout) r6
            if (r6 == 0) goto L_0x0042
            int r0 = com.tplink.apps.feature.trafficusage.c.C0364c.toolbar
            android.view.View r1 = t1.d.a(r9, r0)
            if (r1 == 0) goto L_0x0042
            a7.g r7 = a7.g.a(r1)
            int r0 = com.tplink.apps.feature.trafficusage.c.C0364c.view_pager
            android.view.View r1 = t1.d.a(r9, r0)
            r8 = r1
            androidx.viewpager2.widget.ViewPager2 r8 = (androidx.viewpager2.widget.ViewPager2) r8
            if (r8 == 0) goto L_0x0042
            u9.a r0 = new u9.a
            r3 = r9
            androidx.coordinatorlayout.widget.CoordinatorLayout r3 = (androidx.coordinatorlayout.widget.CoordinatorLayout) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8)
            return r0
        L_0x0042:
            android.content.res.Resources r9 = r9.getResources()
            java.lang.String r9 = r9.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r9 = r1.concat(r9)
            r0.<init>(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: u9.a.a(android.view.View):u9.a");
    }

    @NonNull
    public static a c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static a d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_gc_activity_traffic_usage, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f51956a;
    }
}
