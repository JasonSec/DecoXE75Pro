package h7;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.account.accessibility.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;

public final class c implements t1.c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f33184a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f33185b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f33186c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f33187d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f33188e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final g f33189f;

    private c(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull g gVar) {
        this.f33184a = constraintLayout;
        this.f33185b = tPConstraintCardView;
        this.f33186c = tPTwoLineItemView;
        this.f33187d = tPConstraintCardView2;
        this.f33188e = tPSingleLineItemView;
        this.f33189f = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x002c, code lost:
        r0 = com.tplink.apps.feature.account.accessibility.c.a.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static h7.c a(@androidx.annotation.NonNull android.view.View r9) {
        /*
            int r0 = com.tplink.apps.feature.account.accessibility.c.a.font_size_cc
            android.view.View r1 = t1.d.a(r9, r0)
            r4 = r1
            com.tplink.design.card.TPConstraintCardView r4 = (com.tplink.design.card.TPConstraintCardView) r4
            if (r4 == 0) goto L_0x0042
            int r0 = com.tplink.apps.feature.account.accessibility.c.a.font_size_slt
            android.view.View r1 = t1.d.a(r9, r0)
            r5 = r1
            com.tplink.design.list.TPTwoLineItemView r5 = (com.tplink.design.list.TPTwoLineItemView) r5
            if (r5 == 0) goto L_0x0042
            int r0 = com.tplink.apps.feature.account.accessibility.c.a.increase_contrast_cc
            android.view.View r1 = t1.d.a(r9, r0)
            r6 = r1
            com.tplink.design.card.TPConstraintCardView r6 = (com.tplink.design.card.TPConstraintCardView) r6
            if (r6 == 0) goto L_0x0042
            int r0 = com.tplink.apps.feature.account.accessibility.c.a.increase_contrast_slt
            android.view.View r1 = t1.d.a(r9, r0)
            r7 = r1
            com.tplink.design.list.TPSingleLineItemView r7 = (com.tplink.design.list.TPSingleLineItemView) r7
            if (r7 == 0) goto L_0x0042
            int r0 = com.tplink.apps.feature.account.accessibility.c.a.toolbar
            android.view.View r1 = t1.d.a(r9, r0)
            if (r1 == 0) goto L_0x0042
            a7.g r8 = a7.g.a(r1)
            h7.c r0 = new h7.c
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
        throw new UnsupportedOperationException("Method not decompiled: h7.c.a(android.view.View):h7.c");
    }

    @NonNull
    public static c c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static c d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.b.mp_ad_activity_app_accessibility_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f33184a;
    }
}
