package h7;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.slider.Slider;
import com.tplink.apps.feature.account.accessibility.c;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;

public final class a implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f33161a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f33162b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f33163c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f33164d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f33165e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f33166f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ConstraintLayout f33167g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final Slider f33168h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final g f33169i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f33170j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f33171k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f33172l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPUnderlineButton f33173m;

    private a(@NonNull ConstraintLayout constraintLayout, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull ConstraintLayout constraintLayout2, @NonNull Slider slider, @NonNull g gVar, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TPUnderlineButton tPUnderlineButton) {
        this.f33161a = constraintLayout;
        this.f33162b = tPSingleLineItemView;
        this.f33163c = tPConstraintCardView;
        this.f33164d = tPConstraintCardView2;
        this.f33165e = textView;
        this.f33166f = tPTwoLineItemView;
        this.f33167g = constraintLayout2;
        this.f33168h = slider;
        this.f33169i = gVar;
        this.f33170j = textView2;
        this.f33171k = textView3;
        this.f33172l = textView4;
        this.f33173m = tPUnderlineButton;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x004f, code lost:
        r1 = com.tplink.apps.feature.account.accessibility.c.a.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static h7.a a(@androidx.annotation.NonNull android.view.View r17) {
        /*
            r0 = r17
            int r1 = com.tplink.apps.feature.account.accessibility.c.a.custom_sliv
            android.view.View r2 = t1.d.a(r0, r1)
            r5 = r2
            com.tplink.design.list.TPSingleLineItemView r5 = (com.tplink.design.list.TPSingleLineItemView) r5
            if (r5 == 0) goto L_0x0092
            int r1 = com.tplink.apps.feature.account.accessibility.c.a.cv_feature
            android.view.View r2 = t1.d.a(r0, r1)
            r6 = r2
            com.tplink.design.card.TPConstraintCardView r6 = (com.tplink.design.card.TPConstraintCardView) r6
            if (r6 == 0) goto L_0x0092
            int r1 = com.tplink.apps.feature.account.accessibility.c.a.cv_font_size_adjust_slider
            android.view.View r2 = t1.d.a(r0, r1)
            r7 = r2
            com.tplink.design.card.TPConstraintCardView r7 = (com.tplink.design.card.TPConstraintCardView) r7
            if (r7 == 0) goto L_0x0092
            int r1 = com.tplink.apps.feature.account.accessibility.c.a.enlarge_hint
            android.view.View r2 = t1.d.a(r0, r1)
            r8 = r2
            android.widget.TextView r8 = (android.widget.TextView) r8
            if (r8 == 0) goto L_0x0092
            int r1 = com.tplink.apps.feature.account.accessibility.c.a.follow_system_tliv
            android.view.View r2 = t1.d.a(r0, r1)
            r9 = r2
            com.tplink.design.list.TPTwoLineItemView r9 = (com.tplink.design.list.TPTwoLineItemView) r9
            if (r9 == 0) goto L_0x0092
            int r1 = com.tplink.apps.feature.account.accessibility.c.a.ll_register_container
            android.view.View r2 = t1.d.a(r0, r1)
            r10 = r2
            androidx.constraintlayout.widget.ConstraintLayout r10 = (androidx.constraintlayout.widget.ConstraintLayout) r10
            if (r10 == 0) goto L_0x0092
            int r1 = com.tplink.apps.feature.account.accessibility.c.a.slider
            android.view.View r2 = t1.d.a(r0, r1)
            r11 = r2
            com.google.android.material.slider.Slider r11 = (com.google.android.material.slider.Slider) r11
            if (r11 == 0) goto L_0x0092
            int r1 = com.tplink.apps.feature.account.accessibility.c.a.toolbar
            android.view.View r2 = t1.d.a(r0, r1)
            if (r2 == 0) goto L_0x0092
            a7.g r12 = a7.g.a(r2)
            int r1 = com.tplink.apps.feature.account.accessibility.c.a.tv_default
            android.view.View r2 = t1.d.a(r0, r1)
            r13 = r2
            android.widget.TextView r13 = (android.widget.TextView) r13
            if (r13 == 0) goto L_0x0092
            int r1 = com.tplink.apps.feature.account.accessibility.c.a.tv_max_font_size
            android.view.View r2 = t1.d.a(r0, r1)
            r14 = r2
            android.widget.TextView r14 = (android.widget.TextView) r14
            if (r14 == 0) goto L_0x0092
            int r1 = com.tplink.apps.feature.account.accessibility.c.a.tv_min_font_size
            android.view.View r2 = t1.d.a(r0, r1)
            r15 = r2
            android.widget.TextView r15 = (android.widget.TextView) r15
            if (r15 == 0) goto L_0x0092
            int r1 = com.tplink.apps.feature.account.accessibility.c.a.tv_tip
            android.view.View r2 = t1.d.a(r0, r1)
            r16 = r2
            com.tplink.design.button.TPUnderlineButton r16 = (com.tplink.design.button.TPUnderlineButton) r16
            if (r16 == 0) goto L_0x0092
            h7.a r1 = new h7.a
            r4 = r0
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return r1
        L_0x0092:
            android.content.res.Resources r0 = r17.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: h7.a.a(android.view.View):h7.a");
    }

    @NonNull
    public static a c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static a d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.b.md_ad_activity_app_dynamic_font_size_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f33161a;
    }
}
