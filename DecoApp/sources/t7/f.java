package t7;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.tplink.apps.feature.iptv.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.layout.TPRefreshLayout;
import com.tplink.design.list.TPSingleLineItemView;
import t1.c;

public final class f implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f35025a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TabLayout f35026b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ViewPager2 f35027c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f35028d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f35029e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPLoadingIndicator f35030f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPRefreshLayout f35031g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final g f35032h;

    private f(@NonNull LinearLayout linearLayout, @NonNull TabLayout tabLayout, @NonNull ViewPager2 viewPager2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull TPRefreshLayout tPRefreshLayout, @NonNull g gVar) {
        this.f35025a = linearLayout;
        this.f35026b = tabLayout;
        this.f35027c = viewPager2;
        this.f35028d = tPConstraintCardView;
        this.f35029e = tPSingleLineItemView;
        this.f35030f = tPLoadingIndicator;
        this.f35031g = tPRefreshLayout;
        this.f35032h = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0042, code lost:
        r0 = com.tplink.apps.feature.iptv.c.a.mp_toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static t7.f a(@androidx.annotation.NonNull android.view.View r11) {
        /*
            int r0 = com.tplink.apps.feature.iptv.c.a.iptv_connection_tab_layout
            android.view.View r1 = t1.d.a(r11, r0)
            r4 = r1
            com.google.android.material.tabs.TabLayout r4 = (com.google.android.material.tabs.TabLayout) r4
            if (r4 == 0) goto L_0x0058
            int r0 = com.tplink.apps.feature.iptv.c.a.iptv_connection_viewpager
            android.view.View r1 = t1.d.a(r11, r0)
            r5 = r1
            androidx.viewpager2.widget.ViewPager2 r5 = (androidx.viewpager2.widget.ViewPager2) r5
            if (r5 == 0) goto L_0x0058
            int r0 = com.tplink.apps.feature.iptv.c.a.mp_iptv_enable_cv
            android.view.View r1 = t1.d.a(r11, r0)
            r6 = r1
            com.tplink.design.card.TPConstraintCardView r6 = (com.tplink.design.card.TPConstraintCardView) r6
            if (r6 == 0) goto L_0x0058
            int r0 = com.tplink.apps.feature.iptv.c.a.mp_iptv_enable_switch
            android.view.View r1 = t1.d.a(r11, r0)
            r7 = r1
            com.tplink.design.list.TPSingleLineItemView r7 = (com.tplink.design.list.TPSingleLineItemView) r7
            if (r7 == 0) goto L_0x0058
            int r0 = com.tplink.apps.feature.iptv.c.a.mp_loading_indicator
            android.view.View r1 = t1.d.a(r11, r0)
            r8 = r1
            com.tplink.design.indicator.TPLoadingIndicator r8 = (com.tplink.design.indicator.TPLoadingIndicator) r8
            if (r8 == 0) goto L_0x0058
            int r0 = com.tplink.apps.feature.iptv.c.a.mp_refresh_layout
            android.view.View r1 = t1.d.a(r11, r0)
            r9 = r1
            com.tplink.design.layout.TPRefreshLayout r9 = (com.tplink.design.layout.TPRefreshLayout) r9
            if (r9 == 0) goto L_0x0058
            int r0 = com.tplink.apps.feature.iptv.c.a.mp_toolbar
            android.view.View r1 = t1.d.a(r11, r0)
            if (r1 == 0) goto L_0x0058
            a7.g r10 = a7.g.a(r1)
            t7.f r0 = new t7.f
            r3 = r11
            android.widget.LinearLayout r3 = (android.widget.LinearLayout) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
        L_0x0058:
            android.content.res.Resources r11 = r11.getResources()
            java.lang.String r11 = r11.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r11 = r1.concat(r11)
            r0.<init>(r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: t7.f.a(android.view.View):t7.f");
    }

    @NonNull
    public static f c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static f d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.b.mp_wl_fragment_iptv_multiwan_connection, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f35025a;
    }
}
