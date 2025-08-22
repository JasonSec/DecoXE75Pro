package j7;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextView;
import t1.c;

public final class o implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f33463a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f33464b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f33465c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final a0 f33466d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final MaterialCardView f33467e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f33468f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPSingleLineItemView f33469g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f33470h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTextView f33471i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f33472j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final g f33473k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPSingleLineItemView f33474l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final b0 f33475m;

    private o(@NonNull LinearLayout linearLayout, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull a0 a0Var, @NonNull MaterialCardView materialCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull TextView textView, @NonNull TPTextView tPTextView, @NonNull TextView textView2, @NonNull g gVar, @NonNull TPSingleLineItemView tPSingleLineItemView4, @NonNull b0 b0Var) {
        this.f33463a = linearLayout;
        this.f33464b = tPSingleLineItemView;
        this.f33465c = tPSingleLineItemView2;
        this.f33466d = a0Var;
        this.f33467e = materialCardView;
        this.f33468f = tPTwoLineItemView;
        this.f33469g = tPSingleLineItemView3;
        this.f33470h = textView;
        this.f33471i = tPTextView;
        this.f33472j = textView2;
        this.f33473k = gVar;
        this.f33474l = tPSingleLineItemView4;
        this.f33475m = b0Var;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0066, code lost:
        r1 = com.tplink.apps.feature.advanced.ecomode.c.e.toolbar;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x007d, code lost:
        r1 = com.tplink.apps.feature.advanced.ecomode.c.e.weekday_layout;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0018, code lost:
        r1 = com.tplink.apps.feature.advanced.ecomode.c.e.custom_layout;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static j7.o a(@androidx.annotation.NonNull android.view.View r17) {
        /*
            r0 = r17
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.always_on_item
            android.view.View r2 = t1.d.a(r0, r1)
            r5 = r2
            com.tplink.design.list.TPSingleLineItemView r5 = (com.tplink.design.list.TPSingleLineItemView) r5
            if (r5 == 0) goto L_0x0093
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.custom_item
            android.view.View r2 = t1.d.a(r0, r1)
            r6 = r2
            com.tplink.design.list.TPSingleLineItemView r6 = (com.tplink.design.list.TPSingleLineItemView) r6
            if (r6 == 0) goto L_0x0093
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.custom_layout
            android.view.View r2 = t1.d.a(r0, r1)
            if (r2 == 0) goto L_0x0093
            j7.a0 r7 = j7.a0.a(r2)
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.every_day_content_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r8 = r2
            com.google.android.material.card.MaterialCardView r8 = (com.google.android.material.card.MaterialCardView) r8
            if (r8 == 0) goto L_0x0093
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.every_day_content_item
            android.view.View r2 = t1.d.a(r0, r1)
            r9 = r2
            com.tplink.design.list.TPTwoLineItemView r9 = (com.tplink.design.list.TPTwoLineItemView) r9
            if (r9 == 0) goto L_0x0093
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.every_day_item
            android.view.View r2 = t1.d.a(r0, r1)
            r10 = r2
            com.tplink.design.list.TPSingleLineItemView r10 = (com.tplink.design.list.TPSingleLineItemView) r10
            if (r10 == 0) goto L_0x0093
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.network_unsteady_tip
            android.view.View r2 = t1.d.a(r0, r1)
            r11 = r2
            android.widget.TextView r11 = (android.widget.TextView) r11
            if (r11 == 0) goto L_0x0093
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.time_description_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r12 = r2
            com.tplink.design.text.TPTextView r12 = (com.tplink.design.text.TPTextView) r12
            if (r12 == 0) goto L_0x0093
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.timezone_note
            android.view.View r2 = t1.d.a(r0, r1)
            r13 = r2
            android.widget.TextView r13 = (android.widget.TextView) r13
            if (r13 == 0) goto L_0x0093
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.toolbar
            android.view.View r2 = t1.d.a(r0, r1)
            if (r2 == 0) goto L_0x0093
            a7.g r14 = a7.g.a(r2)
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.weekday_item
            android.view.View r2 = t1.d.a(r0, r1)
            r15 = r2
            com.tplink.design.list.TPSingleLineItemView r15 = (com.tplink.design.list.TPSingleLineItemView) r15
            if (r15 == 0) goto L_0x0093
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.weekday_layout
            android.view.View r2 = t1.d.a(r0, r1)
            if (r2 == 0) goto L_0x0093
            j7.b0 r16 = j7.b0.a(r2)
            j7.o r1 = new j7.o
            r4 = r0
            android.widget.LinearLayout r4 = (android.widget.LinearLayout) r4
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return r1
        L_0x0093:
            android.content.res.Resources r0 = r17.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: j7.o.a(android.view.View):j7.o");
    }

    @NonNull
    public static o c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static o d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_ad_fragment_eco_mode_effective_time_select, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f33463a;
    }
}
