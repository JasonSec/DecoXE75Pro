package j7;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.chip.Chip;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.indicator.ViewPager2PageIndicator;
import com.tplink.design.text.TPTextView;
import t1.c;

public final class v implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f33569a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPIndeterminateProgressButton f33570b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Chip f33571c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Chip f33572d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ViewPager2PageIndicator f33573e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final LinearLayout f33574f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextView f33575g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ViewPager2 f33576h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final Chip f33577i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final g f33578j;

    private v(@NonNull ConstraintLayout constraintLayout, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull Chip chip2, @NonNull Chip chip3, @NonNull ViewPager2PageIndicator viewPager2PageIndicator, @NonNull LinearLayout linearLayout, @NonNull TPTextView tPTextView, @NonNull ViewPager2 viewPager2, @NonNull Chip chip4, @NonNull g gVar) {
        this.f33569a = constraintLayout;
        this.f33570b = tPIndeterminateProgressButton;
        this.f33571c = chip2;
        this.f33572d = chip3;
        this.f33573e = viewPager2PageIndicator;
        this.f33574f = linearLayout;
        this.f33575g = tPTextView;
        this.f33576h = viewPager2;
        this.f33577i = chip4;
        this.f33578j = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0058, code lost:
        r0 = com.tplink.apps.feature.advanced.ecomode.c.e.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static j7.v a(@androidx.annotation.NonNull android.view.View r13) {
        /*
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.activate_btn
            android.view.View r1 = t1.d.a(r13, r0)
            r4 = r1
            com.tplink.design.button.TPIndeterminateProgressButton r4 = (com.tplink.design.button.TPIndeterminateProgressButton) r4
            if (r4 == 0) goto L_0x006e
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.balanced_chip
            android.view.View r1 = t1.d.a(r13, r0)
            r5 = r1
            com.google.android.material.chip.Chip r5 = (com.google.android.material.chip.Chip) r5
            if (r5 == 0) goto L_0x006e
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.efficient_chip
            android.view.View r1 = t1.d.a(r13, r0)
            r6 = r1
            com.google.android.material.chip.Chip r6 = (com.google.android.material.chip.Chip) r6
            if (r6 == 0) goto L_0x006e
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.indicator
            android.view.View r1 = t1.d.a(r13, r0)
            r7 = r1
            com.tplink.design.indicator.ViewPager2PageIndicator r7 = (com.tplink.design.indicator.ViewPager2PageIndicator) r7
            if (r7 == 0) goto L_0x006e
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.mode_cl
            android.view.View r1 = t1.d.a(r13, r0)
            r8 = r1
            android.widget.LinearLayout r8 = (android.widget.LinearLayout) r8
            if (r8 == 0) goto L_0x006e
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.power_mode_title
            android.view.View r1 = t1.d.a(r13, r0)
            r9 = r1
            com.tplink.design.text.TPTextView r9 = (com.tplink.design.text.TPTextView) r9
            if (r9 == 0) goto L_0x006e
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.power_mode_view_pager
            android.view.View r1 = t1.d.a(r13, r0)
            r10 = r1
            androidx.viewpager2.widget.ViewPager2 r10 = (androidx.viewpager2.widget.ViewPager2) r10
            if (r10 == 0) goto L_0x006e
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.standby_chip
            android.view.View r1 = t1.d.a(r13, r0)
            r11 = r1
            com.google.android.material.chip.Chip r11 = (com.google.android.material.chip.Chip) r11
            if (r11 == 0) goto L_0x006e
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.toolbar
            android.view.View r1 = t1.d.a(r13, r0)
            if (r1 == 0) goto L_0x006e
            a7.g r12 = a7.g.a(r1)
            j7.v r0 = new j7.v
            r3 = r13
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r0
        L_0x006e:
            android.content.res.Resources r13 = r13.getResources()
            java.lang.String r13 = r13.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r13 = r1.concat(r13)
            r0.<init>(r13)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j7.v.a(android.view.View):j7.v");
    }

    @NonNull
    public static v c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static v d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_ad_fragment_guide_power_mode_choose, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f33569a;
    }
}
