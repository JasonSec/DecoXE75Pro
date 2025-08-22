package j7;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextView;

public final class c implements t1.c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f33274a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f33275b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f33276c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f33277d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f33278e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Group f33279f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f33280g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextView f33281h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPSingleLineItemView f33282i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPSingleLineItemView f33283j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final g f33284k;

    private c(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull Group group, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTextView tPTextView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull g gVar) {
        this.f33274a = constraintLayout;
        this.f33275b = tPConstraintCardView;
        this.f33276c = textView;
        this.f33277d = tPSingleLineItemView;
        this.f33278e = tPConstraintCardView2;
        this.f33279f = group;
        this.f33280g = tPTwoLineItemView;
        this.f33281h = tPTextView;
        this.f33282i = tPSingleLineItemView2;
        this.f33283j = tPSingleLineItemView3;
        this.f33284k = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0063, code lost:
        r0 = com.tplink.apps.feature.advanced.ecomode.c.e.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static j7.c a(@androidx.annotation.NonNull android.view.View r14) {
        /*
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.mode_cv
            android.view.View r1 = t1.d.a(r14, r0)
            r4 = r1
            com.tplink.design.card.TPConstraintCardView r4 = (com.tplink.design.card.TPConstraintCardView) r4
            if (r4 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.mode_tv
            android.view.View r1 = t1.d.a(r14, r0)
            r5 = r1
            android.widget.TextView r5 = (android.widget.TextView) r5
            if (r5 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.normal_tw
            android.view.View r1 = t1.d.a(r14, r0)
            r6 = r1
            com.tplink.design.list.TPSingleLineItemView r6 = (com.tplink.design.list.TPSingleLineItemView) r6
            if (r6 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.power_mode_time_cv
            android.view.View r1 = t1.d.a(r14, r0)
            r7 = r1
            com.tplink.design.card.TPConstraintCardView r7 = (com.tplink.design.card.TPConstraintCardView) r7
            if (r7 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.power_mode_time_group
            android.view.View r1 = t1.d.a(r14, r0)
            r8 = r1
            androidx.constraintlayout.widget.Group r8 = (androidx.constraintlayout.widget.Group) r8
            if (r8 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.power_mode_time_tw
            android.view.View r1 = t1.d.a(r14, r0)
            r9 = r1
            com.tplink.design.list.TPTwoLineItemView r9 = (com.tplink.design.list.TPTwoLineItemView) r9
            if (r9 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.power_mode_tv
            android.view.View r1 = t1.d.a(r14, r0)
            r10 = r1
            com.tplink.design.text.TPTextView r10 = (com.tplink.design.text.TPTextView) r10
            if (r10 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.power_tw
            android.view.View r1 = t1.d.a(r14, r0)
            r11 = r1
            com.tplink.design.list.TPSingleLineItemView r11 = (com.tplink.design.list.TPSingleLineItemView) r11
            if (r11 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.super_power_tw
            android.view.View r1 = t1.d.a(r14, r0)
            r12 = r1
            com.tplink.design.list.TPSingleLineItemView r12 = (com.tplink.design.list.TPSingleLineItemView) r12
            if (r12 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.toolbar
            android.view.View r1 = t1.d.a(r14, r0)
            if (r1 == 0) goto L_0x0079
            a7.g r13 = a7.g.a(r1)
            j7.c r0 = new j7.c
            r3 = r14
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return r0
        L_0x0079:
            android.content.res.Resources r14 = r14.getResources()
            java.lang.String r14 = r14.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r14 = r1.concat(r14)
            r0.<init>(r14)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j7.c.a(android.view.View):j7.c");
    }

    @NonNull
    public static c c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static c d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_ad_activity_eco_mode_select_mode, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f33274a;
    }
}
