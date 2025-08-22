package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.imageview.ShapeableImageView;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.layout.TPImmersiveCoordinatorLayout;
import com.tplink.design.tablayout.TPTabLayout;
import com.tplink.design.text.TPTextView;
import t1.c;

public final class i implements c {
    @NonNull
    public final ProgressBar A;
    @NonNull
    public final TextView B;
    @NonNull
    public final TextView C;
    @NonNull
    public final TextView D;
    @NonNull
    public final MaterialToolbar E;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPImmersiveCoordinatorLayout f47301a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPIndeterminateProgressButton f47302b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final AppBarLayout f47303c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Barrier f47304d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Barrier f47305e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPIndeterminateProgressButton f47306f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final CollapsingToolbarLayout f47307g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ImageButton f47308h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPLoadingIndicator f47309i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ConstraintLayout f47310j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPConstraintCardView f47311k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final FragmentContainerView f47312l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPTabLayout f47313m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final ViewPager2 f47314n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f47315o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final View f47316p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final ConstraintLayout f47317q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final ShapeableImageView f47318r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final ProgressBar f47319s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TPTextView f47320t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final ImageView f47321u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final ImageView f47322v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final TPTextView f47323w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final ConstraintLayout f47324x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final TPConstraintCardView f47325y;
    @NonNull

    /* renamed from: z  reason: collision with root package name */
    public final TextView f47326z;

    private i(@NonNull TPImmersiveCoordinatorLayout tPImmersiveCoordinatorLayout, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull AppBarLayout appBarLayout, @NonNull Barrier barrier, @NonNull Barrier barrier2, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton2, @NonNull CollapsingToolbarLayout collapsingToolbarLayout, @NonNull ImageButton imageButton, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull FragmentContainerView fragmentContainerView, @NonNull TPTabLayout tPTabLayout, @NonNull ViewPager2 viewPager2, @NonNull TextView textView, @NonNull View view, @NonNull ConstraintLayout constraintLayout2, @NonNull ShapeableImageView shapeableImageView, @NonNull ProgressBar progressBar, @NonNull TPTextView tPTextView, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull TPTextView tPTextView2, @NonNull ConstraintLayout constraintLayout3, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView2, @NonNull ProgressBar progressBar2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull MaterialToolbar materialToolbar) {
        this.f47301a = tPImmersiveCoordinatorLayout;
        this.f47302b = tPIndeterminateProgressButton;
        this.f47303c = appBarLayout;
        this.f47304d = barrier;
        this.f47305e = barrier2;
        this.f47306f = tPIndeterminateProgressButton2;
        this.f47307g = collapsingToolbarLayout;
        this.f47308h = imageButton;
        this.f47309i = tPLoadingIndicator;
        this.f47310j = constraintLayout;
        this.f47311k = tPConstraintCardView;
        this.f47312l = fragmentContainerView;
        this.f47313m = tPTabLayout;
        this.f47314n = viewPager2;
        this.f47315o = textView;
        this.f47316p = view;
        this.f47317q = constraintLayout2;
        this.f47318r = shapeableImageView;
        this.f47319s = progressBar;
        this.f47320t = tPTextView;
        this.f47321u = imageView;
        this.f47322v = imageView2;
        this.f47323w = tPTextView2;
        this.f47324x = constraintLayout3;
        this.f47325y = tPConstraintCardView2;
        this.f47326z = textView2;
        this.A = progressBar2;
        this.B = textView3;
        this.C = textView4;
        this.D = textView5;
        this.E = materialToolbar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x009f, code lost:
        r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.profile_bg_iv;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static g8.i a(@androidx.annotation.NonNull android.view.View r35) {
        /*
            r0 = r35
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.adjust_btn
            android.view.View r2 = t1.d.a(r0, r1)
            r5 = r2
            com.tplink.design.button.TPIndeterminateProgressButton r5 = (com.tplink.design.button.TPIndeterminateProgressButton) r5
            if (r5 == 0) goto L_0x0165
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.app_bar
            android.view.View r2 = t1.d.a(r0, r1)
            r6 = r2
            com.google.android.material.appbar.AppBarLayout r6 = (com.google.android.material.appbar.AppBarLayout) r6
            if (r6 == 0) goto L_0x0165
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.barrier
            android.view.View r2 = t1.d.a(r0, r1)
            r7 = r2
            androidx.constraintlayout.widget.Barrier r7 = (androidx.constraintlayout.widget.Barrier) r7
            if (r7 == 0) goto L_0x0165
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.barrier_progress
            android.view.View r2 = t1.d.a(r0, r1)
            r8 = r2
            androidx.constraintlayout.widget.Barrier r8 = (androidx.constraintlayout.widget.Barrier) r8
            if (r8 == 0) goto L_0x0165
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.block_btn
            android.view.View r2 = t1.d.a(r0, r1)
            r9 = r2
            com.tplink.design.button.TPIndeterminateProgressButton r9 = (com.tplink.design.button.TPIndeterminateProgressButton) r9
            if (r9 == 0) goto L_0x0165
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.collapse_tl
            android.view.View r2 = t1.d.a(r0, r1)
            r10 = r2
            com.google.android.material.appbar.CollapsingToolbarLayout r10 = (com.google.android.material.appbar.CollapsingToolbarLayout) r10
            if (r10 == 0) goto L_0x0165
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.edit_btn
            android.view.View r2 = t1.d.a(r0, r1)
            r11 = r2
            android.widget.ImageButton r11 = (android.widget.ImageButton) r11
            if (r11 == 0) goto L_0x0165
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.indicator
            android.view.View r2 = t1.d.a(r0, r1)
            r12 = r2
            com.tplink.design.indicator.TPLoadingIndicator r12 = (com.tplink.design.indicator.TPLoadingIndicator) r12
            if (r12 == 0) goto L_0x0165
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.insight_top_view
            android.view.View r2 = t1.d.a(r0, r1)
            r13 = r2
            androidx.constraintlayout.widget.ConstraintLayout r13 = (androidx.constraintlayout.widget.ConstraintLayout) r13
            if (r13 == 0) goto L_0x0165
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.insights_location_card
            android.view.View r2 = t1.d.a(r0, r1)
            r14 = r2
            com.tplink.design.card.TPConstraintCardView r14 = (com.tplink.design.card.TPConstraintCardView) r14
            if (r14 == 0) goto L_0x0165
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.insights_location_frame_ly
            android.view.View r2 = t1.d.a(r0, r1)
            r15 = r2
            androidx.fragment.app.FragmentContainerView r15 = (androidx.fragment.app.FragmentContainerView) r15
            if (r15 == 0) goto L_0x0165
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.insights_mode_tab_layout
            android.view.View r2 = t1.d.a(r0, r1)
            r16 = r2
            com.tplink.design.tablayout.TPTabLayout r16 = (com.tplink.design.tablayout.TPTabLayout) r16
            if (r16 == 0) goto L_0x0165
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.insights_mode_viewpager
            android.view.View r2 = t1.d.a(r0, r1)
            r17 = r2
            androidx.viewpager2.widget.ViewPager2 r17 = (androidx.viewpager2.widget.ViewPager2) r17
            if (r17 == 0) goto L_0x0165
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.name_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r18 = r2
            android.widget.TextView r18 = (android.widget.TextView) r18
            if (r18 == 0) goto L_0x0165
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.profile_bg_iv
            android.view.View r19 = t1.d.a(r0, r1)
            if (r19 == 0) goto L_0x0165
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.profile_cl
            android.view.View r2 = t1.d.a(r0, r1)
            r20 = r2
            androidx.constraintlayout.widget.ConstraintLayout r20 = (androidx.constraintlayout.widget.ConstraintLayout) r20
            if (r20 == 0) goto L_0x0165
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.profile_iv
            android.view.View r2 = t1.d.a(r0, r1)
            r21 = r2
            com.google.android.material.imageview.ShapeableImageView r21 = (com.google.android.material.imageview.ShapeableImageView) r21
            if (r21 == 0) goto L_0x0165
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.profile_time_usage_bar
            android.view.View r2 = t1.d.a(r0, r1)
            r22 = r2
            android.widget.ProgressBar r22 = (android.widget.ProgressBar) r22
            if (r22 == 0) goto L_0x0165
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.profile_title_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r23 = r2
            com.tplink.design.text.TPTextView r23 = (com.tplink.design.text.TPTextView) r23
            if (r23 == 0) goto L_0x0165
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.same_name_iv
            android.view.View r2 = t1.d.a(r0, r1)
            r24 = r2
            android.widget.ImageView r24 = (android.widget.ImageView) r24
            if (r24 == 0) goto L_0x0165
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.status_iv
            android.view.View r2 = t1.d.a(r0, r1)
            r25 = r2
            android.widget.ImageView r25 = (android.widget.ImageView) r25
            if (r25 == 0) goto L_0x0165
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.status_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r26 = r2
            com.tplink.design.text.TPTextView r26 = (com.tplink.design.text.TPTextView) r26
            if (r26 == 0) goto L_0x0165
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.tab_ll
            android.view.View r2 = t1.d.a(r0, r1)
            r27 = r2
            androidx.constraintlayout.widget.ConstraintLayout r27 = (androidx.constraintlayout.widget.ConstraintLayout) r27
            if (r27 == 0) goto L_0x0165
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.time_usage_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r28 = r2
            com.tplink.design.card.TPConstraintCardView r28 = (com.tplink.design.card.TPConstraintCardView) r28
            if (r28 == 0) goto L_0x0165
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.time_usage_limit_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r29 = r2
            android.widget.TextView r29 = (android.widget.TextView) r29
            if (r29 == 0) goto L_0x0165
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.time_usage_progress_bar
            android.view.View r2 = t1.d.a(r0, r1)
            r30 = r2
            android.widget.ProgressBar r30 = (android.widget.ProgressBar) r30
            if (r30 == 0) goto L_0x0165
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.time_usage_time_limit_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r31 = r2
            android.widget.TextView r31 = (android.widget.TextView) r31
            if (r31 == 0) goto L_0x0165
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.time_usage_time_used_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r32 = r2
            android.widget.TextView r32 = (android.widget.TextView) r32
            if (r32 == 0) goto L_0x0165
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.time_usage_used_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r33 = r2
            android.widget.TextView r33 = (android.widget.TextView) r33
            if (r33 == 0) goto L_0x0165
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.toolbar
            android.view.View r2 = t1.d.a(r0, r1)
            r34 = r2
            com.google.android.material.appbar.MaterialToolbar r34 = (com.google.android.material.appbar.MaterialToolbar) r34
            if (r34 == 0) goto L_0x0165
            g8.i r1 = new g8.i
            r3 = r1
            r4 = r0
            com.tplink.design.layout.TPImmersiveCoordinatorLayout r4 = (com.tplink.design.layout.TPImmersiveCoordinatorLayout) r4
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            return r1
        L_0x0165:
            android.content.res.Resources r0 = r35.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: g8.i.a(android.view.View):g8.i");
    }

    @NonNull
    public static i c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static i d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.activity_parental_control_insights, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPImmersiveCoordinatorLayout getRoot() {
        return this.f47301a;
    }
}
