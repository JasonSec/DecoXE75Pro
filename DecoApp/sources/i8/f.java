package i8;

import a7.h;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.design.indicator.ViewPager2PageIndicator;
import t1.c;

public final class f implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f48020a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f48021b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final h f48022c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ViewPager2 f48023d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ViewPager2PageIndicator f48024e;

    private f(@NonNull CoordinatorLayout coordinatorLayout, @NonNull Button button, @NonNull h hVar, @NonNull ViewPager2 viewPager2, @NonNull ViewPager2PageIndicator viewPager2PageIndicator) {
        this.f48020a = coordinatorLayout;
        this.f48021b = button;
        this.f48022c = hVar;
        this.f48023d = viewPager2;
        this.f48024e = viewPager2PageIndicator;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000b, code lost:
        r0 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.top_bar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static i8.f a(@androidx.annotation.NonNull android.view.View r8) {
        /*
            int r0 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.btn_install
            android.view.View r1 = t1.d.a(r8, r0)
            r4 = r1
            android.widget.Button r4 = (android.widget.Button) r4
            if (r4 == 0) goto L_0x0037
            int r0 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.top_bar
            android.view.View r1 = t1.d.a(r8, r0)
            if (r1 == 0) goto L_0x0037
            a7.h r5 = a7.h.a(r1)
            int r0 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.view_pager
            android.view.View r1 = t1.d.a(r8, r0)
            r6 = r1
            androidx.viewpager2.widget.ViewPager2 r6 = (androidx.viewpager2.widget.ViewPager2) r6
            if (r6 == 0) goto L_0x0037
            int r0 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.viewpager_indicator
            android.view.View r1 = t1.d.a(r8, r0)
            r7 = r1
            com.tplink.design.indicator.ViewPager2PageIndicator r7 = (com.tplink.design.indicator.ViewPager2PageIndicator) r7
            if (r7 == 0) goto L_0x0037
            i8.f r0 = new i8.f
            r3 = r8
            androidx.coordinatorlayout.widget.CoordinatorLayout r3 = (androidx.coordinatorlayout.widget.CoordinatorLayout) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7)
            return r0
        L_0x0037:
            android.content.res.Resources r8 = r8.getResources()
            java.lang.String r8 = r8.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r8 = r1.concat(r8)
            r0.<init>(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: i8.f.a(android.view.View):i8.f");
    }

    @NonNull
    public static f c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static f d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.fragment_kid_advanced_feature_fragment, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f48020a;
    }
}
