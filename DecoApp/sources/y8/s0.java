package y8;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.indicator.ViewPager2PageIndicator;
import t1.c;

public final class s0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f53209a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f53210b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ViewPager2PageIndicator f53211c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ViewPager2 f53212d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final g f53213e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final NestedScrollView f53214f;

    private s0(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull ViewPager2PageIndicator viewPager2PageIndicator, @NonNull ViewPager2 viewPager2, @NonNull g gVar, @NonNull NestedScrollView nestedScrollView) {
        this.f53209a = constraintLayout;
        this.f53210b = button;
        this.f53211c = viewPager2PageIndicator;
        this.f53212d = viewPager2;
        this.f53213e = gVar;
        this.f53214f = nestedScrollView;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0021, code lost:
        r0 = com.tplink.apps.feature.smart.onboarding.c.d.top_toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static y8.s0 a(@androidx.annotation.NonNull android.view.View r9) {
        /*
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.done_btn
            android.view.View r1 = t1.d.a(r9, r0)
            r4 = r1
            android.widget.Button r4 = (android.widget.Button) r4
            if (r4 == 0) goto L_0x0042
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.indicator
            android.view.View r1 = t1.d.a(r9, r0)
            r5 = r1
            com.tplink.design.indicator.ViewPager2PageIndicator r5 = (com.tplink.design.indicator.ViewPager2PageIndicator) r5
            if (r5 == 0) goto L_0x0042
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.placement_guide_view_page
            android.view.View r1 = t1.d.a(r9, r0)
            r6 = r1
            androidx.viewpager2.widget.ViewPager2 r6 = (androidx.viewpager2.widget.ViewPager2) r6
            if (r6 == 0) goto L_0x0042
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.top_toolbar
            android.view.View r1 = t1.d.a(r9, r0)
            if (r1 == 0) goto L_0x0042
            a7.g r7 = a7.g.a(r1)
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.view_page_nv
            android.view.View r1 = t1.d.a(r9, r0)
            r8 = r1
            androidx.core.widget.NestedScrollView r8 = (androidx.core.widget.NestedScrollView) r8
            if (r8 == 0) goto L_0x0042
            y8.s0 r0 = new y8.s0
            r3 = r9
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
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
        throw new UnsupportedOperationException("Method not decompiled: y8.s0.a(android.view.View):y8.s0");
    }

    @NonNull
    public static s0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static s0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_fragment_smart_placement_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f53209a;
    }
}
