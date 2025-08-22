package g8;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentContainerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextView;
import t1.c;

public final class t implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f47608a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final FragmentContainerView f47609b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final d1 f47610c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final MaterialCardView f47611d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f47612e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final LinearLayout f47613f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPSingleLineItemView f47614g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f47615h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPSingleLineItemView f47616i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPConstraintCardView f47617j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPSingleLineItemView f47618k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPSingleLineItemView f47619l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final g f47620m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f47621n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPTextView f47622o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final e1 f47623p;

    private t(@NonNull LinearLayout linearLayout, @NonNull FragmentContainerView fragmentContainerView, @NonNull d1 d1Var, @NonNull MaterialCardView materialCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull LinearLayout linearLayout2, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TextView textView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull TPSingleLineItemView tPSingleLineItemView4, @NonNull g gVar, @NonNull TextView textView2, @NonNull TPTextView tPTextView, @NonNull e1 e1Var) {
        this.f47608a = linearLayout;
        this.f47609b = fragmentContainerView;
        this.f47610c = d1Var;
        this.f47611d = materialCardView;
        this.f47612e = tPTwoLineItemView;
        this.f47613f = linearLayout2;
        this.f47614g = tPSingleLineItemView;
        this.f47615h = textView;
        this.f47616i = tPSingleLineItemView2;
        this.f47617j = tPConstraintCardView;
        this.f47618k = tPSingleLineItemView3;
        this.f47619l = tPSingleLineItemView4;
        this.f47620m = gVar;
        this.f47621n = textView2;
        this.f47622o = tPTextView;
        this.f47623p = e1Var;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x007c, code lost:
        r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.toolbar;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00a0, code lost:
        r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.weekday_layout;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000d, code lost:
        r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.custom_layout;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static g8.t a(@androidx.annotation.NonNull android.view.View r20) {
        /*
            r0 = r20
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.advanced_ll
            android.view.View r2 = t1.d.a(r0, r1)
            r5 = r2
            androidx.fragment.app.FragmentContainerView r5 = (androidx.fragment.app.FragmentContainerView) r5
            if (r5 == 0) goto L_0x00b6
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.custom_layout
            android.view.View r2 = t1.d.a(r0, r1)
            if (r2 == 0) goto L_0x00b6
            g8.d1 r6 = g8.d1.a(r2)
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.every_day_content_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r7 = r2
            com.google.android.material.card.MaterialCardView r7 = (com.google.android.material.card.MaterialCardView) r7
            if (r7 == 0) goto L_0x00b6
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.every_day_content_item
            android.view.View r2 = t1.d.a(r0, r1)
            r8 = r2
            com.tplink.design.list.TPTwoLineItemView r8 = (com.tplink.design.list.TPTwoLineItemView) r8
            if (r8 == 0) goto L_0x00b6
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.mode_layout
            android.view.View r2 = t1.d.a(r0, r1)
            r9 = r2
            android.widget.LinearLayout r9 = (android.widget.LinearLayout) r9
            if (r9 == 0) goto L_0x00b6
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.time_custom_item
            android.view.View r2 = t1.d.a(r0, r1)
            r10 = r2
            com.tplink.design.list.TPSingleLineItemView r10 = (com.tplink.design.list.TPSingleLineItemView) r10
            if (r10 == 0) goto L_0x00b6
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.time_description_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r11 = r2
            android.widget.TextView r11 = (android.widget.TextView) r11
            if (r11 == 0) goto L_0x00b6
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.time_every_day_item
            android.view.View r2 = t1.d.a(r0, r1)
            r12 = r2
            com.tplink.design.list.TPSingleLineItemView r12 = (com.tplink.design.list.TPSingleLineItemView) r12
            if (r12 == 0) goto L_0x00b6
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.time_mode_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r13 = r2
            com.tplink.design.card.TPConstraintCardView r13 = (com.tplink.design.card.TPConstraintCardView) r13
            if (r13 == 0) goto L_0x00b6
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.time_off_item
            android.view.View r2 = t1.d.a(r0, r1)
            r14 = r2
            com.tplink.design.list.TPSingleLineItemView r14 = (com.tplink.design.list.TPSingleLineItemView) r14
            if (r14 == 0) goto L_0x00b6
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.time_weekday_item
            android.view.View r2 = t1.d.a(r0, r1)
            r15 = r2
            com.tplink.design.list.TPSingleLineItemView r15 = (com.tplink.design.list.TPSingleLineItemView) r15
            if (r15 == 0) goto L_0x00b6
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.toolbar
            android.view.View r2 = t1.d.a(r0, r1)
            if (r2 == 0) goto L_0x00b6
            a7.g r16 = a7.g.a(r2)
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.upgrade_content_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r17 = r2
            android.widget.TextView r17 = (android.widget.TextView) r17
            if (r17 == 0) goto L_0x00b6
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.upgrade_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r18 = r2
            com.tplink.design.text.TPTextView r18 = (com.tplink.design.text.TPTextView) r18
            if (r18 == 0) goto L_0x00b6
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.weekday_layout
            android.view.View r2 = t1.d.a(r0, r1)
            if (r2 == 0) goto L_0x00b6
            g8.e1 r19 = g8.e1.a(r2)
            g8.t r1 = new g8.t
            r3 = r1
            r4 = r0
            android.widget.LinearLayout r4 = (android.widget.LinearLayout) r4
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return r1
        L_0x00b6:
            android.content.res.Resources r0 = r20.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: g8.t.a(android.view.View):g8.t");
    }

    @NonNull
    public static t c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static t d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.fragment_parent_control_offtime, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f47608a;
    }
}
