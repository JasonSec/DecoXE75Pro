package v8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.appbar.AppBarLayout;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.topbar.TPMaterialToolBar;
import t1.c;

public final class g implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f52212a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final AppBarLayout f52213b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f52214c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final FrameLayout f52215d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final View f52216e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ConstraintLayout f52217f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f52218g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final LottieAnimationView f52219h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final c0 f52220i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final d0 f52221j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final e0 f52222k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPMaterialToolBar f52223l;

    private g(@NonNull CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull FrameLayout frameLayout, @NonNull View view, @NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull LottieAnimationView lottieAnimationView, @NonNull c0 c0Var, @NonNull d0 d0Var, @NonNull e0 e0Var, @NonNull TPMaterialToolBar tPMaterialToolBar) {
        this.f52212a = coordinatorLayout;
        this.f52213b = appBarLayout;
        this.f52214c = tPSingleLineItemView;
        this.f52215d = frameLayout;
        this.f52216e = view;
        this.f52217f = constraintLayout;
        this.f52218g = textView;
        this.f52219h = lottieAnimationView;
        this.f52220i = c0Var;
        this.f52221j = d0Var;
        this.f52222k = e0Var;
        this.f52223l = tPMaterialToolBar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x004a, code lost:
        r0 = com.tplink.apps.feature.smart.management.c.e.smart_device_emergency_layout;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0021, code lost:
        r0 = com.tplink.apps.feature.smart.management.c.e.light_bulb_mask_view;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static v8.g a(@androidx.annotation.NonNull android.view.View r15) {
        /*
            int r0 = com.tplink.apps.feature.smart.management.c.e.appbar
            android.view.View r1 = t1.d.a(r15, r0)
            r4 = r1
            com.google.android.material.appbar.AppBarLayout r4 = (com.google.android.material.appbar.AppBarLayout) r4
            if (r4 == 0) goto L_0x0083
            int r0 = com.tplink.apps.feature.smart.management.c.e.camera_blocked_item
            android.view.View r1 = t1.d.a(r15, r0)
            r5 = r1
            com.tplink.design.list.TPSingleLineItemView r5 = (com.tplink.design.list.TPSingleLineItemView) r5
            if (r5 == 0) goto L_0x0083
            int r0 = com.tplink.apps.feature.smart.management.c.e.complete_content_view
            android.view.View r1 = t1.d.a(r15, r0)
            r6 = r1
            android.widget.FrameLayout r6 = (android.widget.FrameLayout) r6
            if (r6 == 0) goto L_0x0083
            int r0 = com.tplink.apps.feature.smart.management.c.e.light_bulb_mask_view
            android.view.View r7 = t1.d.a(r15, r0)
            if (r7 == 0) goto L_0x0083
            int r0 = com.tplink.apps.feature.smart.management.c.e.ll_content
            android.view.View r1 = t1.d.a(r15, r0)
            r8 = r1
            androidx.constraintlayout.widget.ConstraintLayout r8 = (androidx.constraintlayout.widget.ConstraintLayout) r8
            if (r8 == 0) goto L_0x0083
            int r0 = com.tplink.apps.feature.smart.management.c.e.location_tv
            android.view.View r1 = t1.d.a(r15, r0)
            r9 = r1
            android.widget.TextView r9 = (android.widget.TextView) r9
            if (r9 == 0) goto L_0x0083
            int r0 = com.tplink.apps.feature.smart.management.c.e.meteor_animation
            android.view.View r1 = t1.d.a(r15, r0)
            r10 = r1
            com.airbnb.lottie.LottieAnimationView r10 = (com.airbnb.lottie.LottieAnimationView) r10
            if (r10 == 0) goto L_0x0083
            int r0 = com.tplink.apps.feature.smart.management.c.e.smart_device_emergency_layout
            android.view.View r1 = t1.d.a(r15, r0)
            if (r1 == 0) goto L_0x0083
            v8.c0 r11 = v8.c0.a(r1)
            int r0 = com.tplink.apps.feature.smart.management.c.e.smart_device_offline_layout
            android.view.View r1 = t1.d.a(r15, r0)
            if (r1 == 0) goto L_0x0083
            v8.d0 r12 = v8.d0.a(r1)
            int r0 = com.tplink.apps.feature.smart.management.c.e.smart_device_warning_layout
            android.view.View r1 = t1.d.a(r15, r0)
            if (r1 == 0) goto L_0x0083
            v8.e0 r13 = v8.e0.a(r1)
            int r0 = com.tplink.apps.feature.smart.management.c.e.toolbar
            android.view.View r1 = t1.d.a(r15, r0)
            r14 = r1
            com.tplink.design.topbar.TPMaterialToolBar r14 = (com.tplink.design.topbar.TPMaterialToolBar) r14
            if (r14 == 0) goto L_0x0083
            v8.g r0 = new v8.g
            r3 = r15
            androidx.coordinatorlayout.widget.CoordinatorLayout r3 = (androidx.coordinatorlayout.widget.CoordinatorLayout) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return r0
        L_0x0083:
            android.content.res.Resources r15 = r15.getResources()
            java.lang.String r15 = r15.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r15 = r1.concat(r15)
            r0.<init>(r15)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: v8.g.a(android.view.View):v8.g");
    }

    @NonNull
    public static g c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static g d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_activity_smart_client_base, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f52212a;
    }
}
