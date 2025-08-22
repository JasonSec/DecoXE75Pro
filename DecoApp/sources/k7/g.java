package k7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import com.google.android.material.appbar.AppBarLayout;
import com.tplink.apps.feature.advanced.more.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.topbar.TPMaterialToolBar;
import t1.c;

public final class g implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f33696a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final AppBarLayout f33697b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final View f33698c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final NestedScrollView f33699d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ConstraintLayout f33700e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f33701f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f33702g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f33703h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f33704i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTwoLineItemView f33705j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPMaterialToolBar f33706k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f33707l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f33708m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f33709n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPTwoLineItemView f33710o;

    private g(@NonNull CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, @NonNull View view, @NonNull NestedScrollView nestedScrollView, @NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPMaterialToolBar tPMaterialToolBar, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TPTwoLineItemView tPTwoLineItemView3) {
        this.f33696a = coordinatorLayout;
        this.f33697b = appBarLayout;
        this.f33698c = view;
        this.f33699d = nestedScrollView;
        this.f33700e = constraintLayout;
        this.f33701f = imageView;
        this.f33702g = textView;
        this.f33703h = tPTwoLineItemView;
        this.f33704i = tPConstraintCardView;
        this.f33705j = tPTwoLineItemView2;
        this.f33706k = tPMaterialToolBar;
        this.f33707l = textView2;
        this.f33708m = textView3;
        this.f33709n = textView4;
        this.f33710o = tPTwoLineItemView3;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000d, code lost:
        r1 = com.tplink.apps.feature.advanced.more.c.C0293c.firewall_bg_iv;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static k7.g a(@androidx.annotation.NonNull android.view.View r19) {
        /*
            r0 = r19
            int r1 = com.tplink.apps.feature.advanced.more.c.C0293c.firewall_appBar
            android.view.View r2 = t1.d.a(r0, r1)
            r5 = r2
            com.google.android.material.appbar.AppBarLayout r5 = (com.google.android.material.appbar.AppBarLayout) r5
            if (r5 == 0) goto L_0x00a6
            int r1 = com.tplink.apps.feature.advanced.more.c.C0293c.firewall_bg_iv
            android.view.View r6 = t1.d.a(r0, r1)
            if (r6 == 0) goto L_0x00a6
            int r1 = com.tplink.apps.feature.advanced.more.c.C0293c.firewall_operation_items
            android.view.View r2 = t1.d.a(r0, r1)
            r7 = r2
            androidx.core.widget.NestedScrollView r7 = (androidx.core.widget.NestedScrollView) r7
            if (r7 == 0) goto L_0x00a6
            int r1 = com.tplink.apps.feature.advanced.more.c.C0293c.firewall_status
            android.view.View r2 = t1.d.a(r0, r1)
            r8 = r2
            androidx.constraintlayout.widget.ConstraintLayout r8 = (androidx.constraintlayout.widget.ConstraintLayout) r8
            if (r8 == 0) goto L_0x00a6
            int r1 = com.tplink.apps.feature.advanced.more.c.C0293c.firewall_status_icon
            android.view.View r2 = t1.d.a(r0, r1)
            r9 = r2
            android.widget.ImageView r9 = (android.widget.ImageView) r9
            if (r9 == 0) goto L_0x00a6
            int r1 = com.tplink.apps.feature.advanced.more.c.C0293c.firewall_status_tip
            android.view.View r2 = t1.d.a(r0, r1)
            r10 = r2
            android.widget.TextView r10 = (android.widget.TextView) r10
            if (r10 == 0) goto L_0x00a6
            int r1 = com.tplink.apps.feature.advanced.more.c.C0293c.lan_item
            android.view.View r2 = t1.d.a(r0, r1)
            r11 = r2
            com.tplink.design.list.TPTwoLineItemView r11 = (com.tplink.design.list.TPTwoLineItemView) r11
            if (r11 == 0) goto L_0x00a6
            int r1 = com.tplink.apps.feature.advanced.more.c.C0293c.spi_firewall_card
            android.view.View r2 = t1.d.a(r0, r1)
            r12 = r2
            com.tplink.design.card.TPConstraintCardView r12 = (com.tplink.design.card.TPConstraintCardView) r12
            if (r12 == 0) goto L_0x00a6
            int r1 = com.tplink.apps.feature.advanced.more.c.C0293c.spi_firewall_item
            android.view.View r2 = t1.d.a(r0, r1)
            r13 = r2
            com.tplink.design.list.TPTwoLineItemView r13 = (com.tplink.design.list.TPTwoLineItemView) r13
            if (r13 == 0) goto L_0x00a6
            int r1 = com.tplink.apps.feature.advanced.more.c.C0293c.toolbar
            android.view.View r2 = t1.d.a(r0, r1)
            r14 = r2
            com.tplink.design.topbar.TPMaterialToolBar r14 = (com.tplink.design.topbar.TPMaterialToolBar) r14
            if (r14 == 0) goto L_0x00a6
            int r1 = com.tplink.apps.feature.advanced.more.c.C0293c.tv_additional_settings
            android.view.View r2 = t1.d.a(r0, r1)
            r15 = r2
            android.widget.TextView r15 = (android.widget.TextView) r15
            if (r15 == 0) goto L_0x00a6
            int r1 = com.tplink.apps.feature.advanced.more.c.C0293c.tv_bottom_tips
            android.view.View r2 = t1.d.a(r0, r1)
            r16 = r2
            android.widget.TextView r16 = (android.widget.TextView) r16
            if (r16 == 0) goto L_0x00a6
            int r1 = com.tplink.apps.feature.advanced.more.c.C0293c.tv_protection_type
            android.view.View r2 = t1.d.a(r0, r1)
            r17 = r2
            android.widget.TextView r17 = (android.widget.TextView) r17
            if (r17 == 0) goto L_0x00a6
            int r1 = com.tplink.apps.feature.advanced.more.c.C0293c.wan_item
            android.view.View r2 = t1.d.a(r0, r1)
            r18 = r2
            com.tplink.design.list.TPTwoLineItemView r18 = (com.tplink.design.list.TPTwoLineItemView) r18
            if (r18 == 0) goto L_0x00a6
            k7.g r1 = new k7.g
            r4 = r0
            androidx.coordinatorlayout.widget.CoordinatorLayout r4 = (androidx.coordinatorlayout.widget.CoordinatorLayout) r4
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            return r1
        L_0x00a6:
            android.content.res.Resources r0 = r19.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: k7.g.a(android.view.View):k7.g");
    }

    @NonNull
    public static g c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static g d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_ad_fragment_firewall_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f33696a;
    }
}
