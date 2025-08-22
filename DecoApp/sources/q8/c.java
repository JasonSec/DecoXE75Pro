package q8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.tplink.apps.feature.security.norton.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.layout.TPImmersiveCoordinatorLayout;
import com.tplink.design.list.TPSingleLineItemView;
import org.libpag.PAGView;

public final class c implements t1.c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPImmersiveCoordinatorLayout f51621a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final AppBarLayout f51622b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final CollapsingToolbarLayout f51623c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final NestedScrollView f51624d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f51625e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f51626f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ConstraintLayout f51627g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f51628h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPSingleLineItemView f51629i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final PAGView f51630j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPSingleLineItemView f51631k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPSingleLineItemView f51632l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f51633m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final View f51634n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final ConstraintLayout f51635o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final Button f51636p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final ImageView f51637q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final ImageView f51638r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TextView f51639s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final RecyclerView f51640t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final MaterialToolbar f51641u;

    private c(@NonNull TPImmersiveCoordinatorLayout tPImmersiveCoordinatorLayout, @NonNull AppBarLayout appBarLayout, @NonNull CollapsingToolbarLayout collapsingToolbarLayout, @NonNull NestedScrollView nestedScrollView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull PAGView pAGView, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull TPSingleLineItemView tPSingleLineItemView4, @NonNull TextView textView2, @NonNull View view, @NonNull ConstraintLayout constraintLayout2, @NonNull Button button, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull TextView textView3, @NonNull RecyclerView recyclerView, @NonNull MaterialToolbar materialToolbar) {
        this.f51621a = tPImmersiveCoordinatorLayout;
        this.f51622b = appBarLayout;
        this.f51623c = collapsingToolbarLayout;
        this.f51624d = nestedScrollView;
        this.f51625e = tPSingleLineItemView;
        this.f51626f = tPConstraintCardView;
        this.f51627g = constraintLayout;
        this.f51628h = textView;
        this.f51629i = tPSingleLineItemView2;
        this.f51630j = pAGView;
        this.f51631k = tPSingleLineItemView3;
        this.f51632l = tPSingleLineItemView4;
        this.f51633m = textView2;
        this.f51634n = view;
        this.f51635o = constraintLayout2;
        this.f51636p = button;
        this.f51637q = imageView;
        this.f51638r = imageView2;
        this.f51639s = textView3;
        this.f51640t = recyclerView;
        this.f51641u = materialToolbar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0087, code lost:
        r1 = com.tplink.apps.feature.security.norton.c.C0342c.norton_security_bg_iv;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static q8.c a(@androidx.annotation.NonNull android.view.View r25) {
        /*
            r0 = r25
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.appbar
            android.view.View r2 = t1.d.a(r0, r1)
            r5 = r2
            com.google.android.material.appbar.AppBarLayout r5 = (com.google.android.material.appbar.AppBarLayout) r5
            if (r5 == 0) goto L_0x00ed
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.collapsing_toolbar
            android.view.View r2 = t1.d.a(r0, r1)
            r6 = r2
            com.google.android.material.appbar.CollapsingToolbarLayout r6 = (com.google.android.material.appbar.CollapsingToolbarLayout) r6
            if (r6 == 0) goto L_0x00ed
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.content_nsv
            android.view.View r2 = t1.d.a(r0, r1)
            r7 = r2
            androidx.core.widget.NestedScrollView r7 = (androidx.core.widget.NestedScrollView) r7
            if (r7 == 0) goto L_0x00ed
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.loading_2fa_sv
            android.view.View r2 = t1.d.a(r0, r1)
            r8 = r2
            com.tplink.design.list.TPSingleLineItemView r8 = (com.tplink.design.list.TPSingleLineItemView) r8
            if (r8 == 0) goto L_0x00ed
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.loading_ccv
            android.view.View r2 = t1.d.a(r0, r1)
            r9 = r2
            com.tplink.design.card.TPConstraintCardView r9 = (com.tplink.design.card.TPConstraintCardView) r9
            if (r9 == 0) goto L_0x00ed
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.loading_cl
            android.view.View r2 = t1.d.a(r0, r1)
            r10 = r2
            androidx.constraintlayout.widget.ConstraintLayout r10 = (androidx.constraintlayout.widget.ConstraintLayout) r10
            if (r10 == 0) goto L_0x00ed
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.loading_content_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r11 = r2
            android.widget.TextView r11 = (android.widget.TextView) r11
            if (r11 == 0) goto L_0x00ed
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.loading_encryption_sv
            android.view.View r2 = t1.d.a(r0, r1)
            r12 = r2
            com.tplink.design.list.TPSingleLineItemView r12 = (com.tplink.design.list.TPSingleLineItemView) r12
            if (r12 == 0) goto L_0x00ed
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.loading_pag
            android.view.View r2 = t1.d.a(r0, r1)
            r13 = r2
            org.libpag.PAGView r13 = (org.libpag.PAGView) r13
            if (r13 == 0) goto L_0x00ed
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.loading_psw_sv
            android.view.View r2 = t1.d.a(r0, r1)
            r14 = r2
            com.tplink.design.list.TPSingleLineItemView r14 = (com.tplink.design.list.TPSingleLineItemView) r14
            if (r14 == 0) goto L_0x00ed
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.loading_tplink_id_sv
            android.view.View r2 = t1.d.a(r0, r1)
            r15 = r2
            com.tplink.design.list.TPSingleLineItemView r15 = (com.tplink.design.list.TPSingleLineItemView) r15
            if (r15 == 0) goto L_0x00ed
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.loading_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r16 = r2
            android.widget.TextView r16 = (android.widget.TextView) r16
            if (r16 == 0) goto L_0x00ed
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.norton_security_bg_iv
            android.view.View r17 = t1.d.a(r0, r1)
            if (r17 == 0) goto L_0x00ed
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.norton_security_cl
            android.view.View r2 = t1.d.a(r0, r1)
            r18 = r2
            androidx.constraintlayout.widget.ConstraintLayout r18 = (androidx.constraintlayout.widget.ConstraintLayout) r18
            if (r18 == 0) goto L_0x00ed
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.scan_again_btn
            android.view.View r2 = t1.d.a(r0, r1)
            r19 = r2
            android.widget.Button r19 = (android.widget.Button) r19
            if (r19 == 0) goto L_0x00ed
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.scan_result_iv
            android.view.View r2 = t1.d.a(r0, r1)
            r20 = r2
            android.widget.ImageView r20 = (android.widget.ImageView) r20
            if (r20 == 0) goto L_0x00ed
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.scan_status_bg_iv
            android.view.View r2 = t1.d.a(r0, r1)
            r21 = r2
            android.widget.ImageView r21 = (android.widget.ImageView) r21
            if (r21 == 0) goto L_0x00ed
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.scan_subscription_tip_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r22 = r2
            android.widget.TextView r22 = (android.widget.TextView) r22
            if (r22 == 0) goto L_0x00ed
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.security_rv
            android.view.View r2 = t1.d.a(r0, r1)
            r23 = r2
            androidx.recyclerview.widget.RecyclerView r23 = (androidx.recyclerview.widget.RecyclerView) r23
            if (r23 == 0) goto L_0x00ed
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.toolbar
            android.view.View r2 = t1.d.a(r0, r1)
            r24 = r2
            com.google.android.material.appbar.MaterialToolbar r24 = (com.google.android.material.appbar.MaterialToolbar) r24
            if (r24 == 0) goto L_0x00ed
            q8.c r1 = new q8.c
            r3 = r1
            r4 = r0
            com.tplink.design.layout.TPImmersiveCoordinatorLayout r4 = (com.tplink.design.layout.TPImmersiveCoordinatorLayout) r4
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            return r1
        L_0x00ed:
            android.content.res.Resources r0 = r25.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: q8.c.a(android.view.View):q8.c");
    }

    @NonNull
    public static c c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static c d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_hs_security_norton_activity_norton_security, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPImmersiveCoordinatorLayout getRoot() {
        return this.f51621a;
    }
}
