package j7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextView;
import t1.c;

public final class l implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f33422a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPIndeterminateProgressButton f33423b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final a0 f33424c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final MaterialCardView f33425d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f33426e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPSingleLineItemView f33427f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f33428g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPSingleLineItemView f33429h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f33430i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPSingleLineItemView f33431j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTextView f33432k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final b0 f33433l;

    private l(@NonNull ConstraintLayout constraintLayout, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull a0 a0Var, @NonNull MaterialCardView materialCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TextView textView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull TPTextView tPTextView, @NonNull b0 b0Var) {
        this.f33422a = constraintLayout;
        this.f33423b = tPIndeterminateProgressButton;
        this.f33424c = a0Var;
        this.f33425d = materialCardView;
        this.f33426e = tPTwoLineItemView;
        this.f33427f = tPSingleLineItemView;
        this.f33428g = textView;
        this.f33429h = tPSingleLineItemView2;
        this.f33430i = tPConstraintCardView;
        this.f33431j = tPSingleLineItemView3;
        this.f33432k = tPTextView;
        this.f33433l = b0Var;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x006f, code lost:
        r0 = com.tplink.apps.feature.advanced.ecomode.c.e.weekday_layout;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000b, code lost:
        r0 = com.tplink.apps.feature.advanced.ecomode.c.e.custom_layout;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static j7.l a(@androidx.annotation.NonNull android.view.View r15) {
        /*
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.confirm_btn
            android.view.View r1 = t1.d.a(r15, r0)
            r4 = r1
            com.tplink.design.button.TPIndeterminateProgressButton r4 = (com.tplink.design.button.TPIndeterminateProgressButton) r4
            if (r4 == 0) goto L_0x0085
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.custom_layout
            android.view.View r1 = t1.d.a(r15, r0)
            if (r1 == 0) goto L_0x0085
            j7.a0 r5 = j7.a0.a(r1)
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.every_day_content_cv
            android.view.View r1 = t1.d.a(r15, r0)
            r6 = r1
            com.google.android.material.card.MaterialCardView r6 = (com.google.android.material.card.MaterialCardView) r6
            if (r6 == 0) goto L_0x0085
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.every_day_content_item
            android.view.View r1 = t1.d.a(r15, r0)
            r7 = r1
            com.tplink.design.list.TPTwoLineItemView r7 = (com.tplink.design.list.TPTwoLineItemView) r7
            if (r7 == 0) goto L_0x0085
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.time_custom_item
            android.view.View r1 = t1.d.a(r15, r0)
            r8 = r1
            com.tplink.design.list.TPSingleLineItemView r8 = (com.tplink.design.list.TPSingleLineItemView) r8
            if (r8 == 0) goto L_0x0085
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.time_description_tv
            android.view.View r1 = t1.d.a(r15, r0)
            r9 = r1
            android.widget.TextView r9 = (android.widget.TextView) r9
            if (r9 == 0) goto L_0x0085
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.time_every_day_item
            android.view.View r1 = t1.d.a(r15, r0)
            r10 = r1
            com.tplink.design.list.TPSingleLineItemView r10 = (com.tplink.design.list.TPSingleLineItemView) r10
            if (r10 == 0) goto L_0x0085
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.time_mode_cv
            android.view.View r1 = t1.d.a(r15, r0)
            r11 = r1
            com.tplink.design.card.TPConstraintCardView r11 = (com.tplink.design.card.TPConstraintCardView) r11
            if (r11 == 0) goto L_0x0085
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.time_weekday_item
            android.view.View r1 = t1.d.a(r15, r0)
            r12 = r1
            com.tplink.design.list.TPSingleLineItemView r12 = (com.tplink.design.list.TPSingleLineItemView) r12
            if (r12 == 0) goto L_0x0085
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.timetable_title
            android.view.View r1 = t1.d.a(r15, r0)
            r13 = r1
            com.tplink.design.text.TPTextView r13 = (com.tplink.design.text.TPTextView) r13
            if (r13 == 0) goto L_0x0085
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.weekday_layout
            android.view.View r1 = t1.d.a(r15, r0)
            if (r1 == 0) goto L_0x0085
            j7.b0 r14 = j7.b0.a(r1)
            j7.l r0 = new j7.l
            r3 = r15
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return r0
        L_0x0085:
            android.content.res.Resources r15 = r15.getResources()
            java.lang.String r15 = r15.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r15 = r1.concat(r15)
            r0.<init>(r15)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j7.l.a(android.view.View):j7.l");
    }

    @NonNull
    public static l c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static l d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_ad_fragment_eco_guide_schedule_time, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f33422a;
    }
}
