package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.design.chart.BarChart;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.topbar.TPTopBar;
import t1.c;

public final class s implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f47567a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialDivider f47568b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPBlankView f47569c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final LinearLayout f47570d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ConstraintLayout f47571e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f47572f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final RecyclerView f47573g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final MaterialDivider f47574h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final Guideline f47575i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final MaterialDivider f47576j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final BarChart f47577k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f47578l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final ConstraintLayout f47579m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPUnderlineButton f47580n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final ConstraintLayout f47581o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPTopBar f47582p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TPTwoLineItemView f47583q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TextView f47584r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final f1 f47585s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final NestedScrollView f47586t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TPUnderlineButton f47587u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TextView f47588v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final ImageView f47589w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final TextView f47590x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final RecyclerView f47591y;

    private s(@NonNull LinearLayout linearLayout, @NonNull MaterialDivider materialDivider, @NonNull TPBlankView tPBlankView, @NonNull LinearLayout linearLayout2, @NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull RecyclerView recyclerView, @NonNull MaterialDivider materialDivider2, @NonNull Guideline guideline, @NonNull MaterialDivider materialDivider3, @NonNull BarChart barChart, @NonNull TextView textView2, @NonNull ConstraintLayout constraintLayout2, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull ConstraintLayout constraintLayout3, @NonNull TPTopBar tPTopBar, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TextView textView3, @NonNull f1 f1Var, @NonNull NestedScrollView nestedScrollView, @NonNull TPUnderlineButton tPUnderlineButton2, @NonNull TextView textView4, @NonNull ImageView imageView, @NonNull TextView textView5, @NonNull RecyclerView recyclerView2) {
        this.f47567a = linearLayout;
        this.f47568b = materialDivider;
        this.f47569c = tPBlankView;
        this.f47570d = linearLayout2;
        this.f47571e = constraintLayout;
        this.f47572f = textView;
        this.f47573g = recyclerView;
        this.f47574h = materialDivider2;
        this.f47575i = guideline;
        this.f47576j = materialDivider3;
        this.f47577k = barChart;
        this.f47578l = textView2;
        this.f47579m = constraintLayout2;
        this.f47580n = tPUnderlineButton;
        this.f47581o = constraintLayout3;
        this.f47582p = tPTopBar;
        this.f47583q = tPTwoLineItemView;
        this.f47584r = textView3;
        this.f47585s = f1Var;
        this.f47586t = nestedScrollView;
        this.f47587u = tPUnderlineButton2;
        this.f47588v = textView4;
        this.f47589w = imageView;
        this.f47590x = textView5;
        this.f47591y = recyclerView2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00c3, code lost:
        r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.usage_single_layout;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static g8.s a(@androidx.annotation.NonNull android.view.View r29) {
        /*
            r0 = r29
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.blank_divider
            android.view.View r2 = t1.d.a(r0, r1)
            r5 = r2
            com.tplink.design.divider.MaterialDivider r5 = (com.tplink.design.divider.MaterialDivider) r5
            if (r5 == 0) goto L_0x0121
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.blank_view
            android.view.View r2 = t1.d.a(r0, r1)
            r6 = r2
            com.tplink.design.blank.TPBlankView r6 = (com.tplink.design.blank.TPBlankView) r6
            if (r6 == 0) goto L_0x0121
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.chart_layout
            android.view.View r2 = t1.d.a(r0, r1)
            r7 = r2
            android.widget.LinearLayout r7 = (android.widget.LinearLayout) r7
            if (r7 == 0) goto L_0x0121
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.device_layout
            android.view.View r2 = t1.d.a(r0, r1)
            r8 = r2
            androidx.constraintlayout.widget.ConstraintLayout r8 = (androidx.constraintlayout.widget.ConstraintLayout) r8
            if (r8 == 0) goto L_0x0121
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.device_note_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r9 = r2
            android.widget.TextView r9 = (android.widget.TextView) r9
            if (r9 == 0) goto L_0x0121
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.device_rv
            android.view.View r2 = t1.d.a(r0, r1)
            r10 = r2
            androidx.recyclerview.widget.RecyclerView r10 = (androidx.recyclerview.widget.RecyclerView) r10
            if (r10 == 0) goto L_0x0121
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.divider
            android.view.View r2 = t1.d.a(r0, r1)
            r11 = r2
            com.tplink.design.divider.MaterialDivider r11 = (com.tplink.design.divider.MaterialDivider) r11
            if (r11 == 0) goto L_0x0121
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.guide_line
            android.view.View r2 = t1.d.a(r0, r1)
            r12 = r2
            androidx.constraintlayout.widget.Guideline r12 = (androidx.constraintlayout.widget.Guideline) r12
            if (r12 == 0) goto L_0x0121
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.online_divider
            android.view.View r2 = t1.d.a(r0, r1)
            r13 = r2
            com.tplink.design.divider.MaterialDivider r13 = (com.tplink.design.divider.MaterialDivider) r13
            if (r13 == 0) goto L_0x0121
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.online_time_chart
            android.view.View r2 = t1.d.a(r0, r1)
            r14 = r2
            com.tplink.apps.design.chart.BarChart r14 = (com.tplink.apps.design.chart.BarChart) r14
            if (r14 == 0) goto L_0x0121
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.online_time_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r15 = r2
            android.widget.TextView r15 = (android.widget.TextView) r15
            if (r15 == 0) goto L_0x0121
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.online_view
            android.view.View r2 = t1.d.a(r0, r1)
            r16 = r2
            androidx.constraintlayout.widget.ConstraintLayout r16 = (androidx.constraintlayout.widget.ConstraintLayout) r16
            if (r16 == 0) goto L_0x0121
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.show_all_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r17 = r2
            com.tplink.design.button.TPUnderlineButton r17 = (com.tplink.design.button.TPUnderlineButton) r17
            if (r17 == 0) goto L_0x0121
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.switch_layout
            android.view.View r2 = t1.d.a(r0, r1)
            r18 = r2
            androidx.constraintlayout.widget.ConstraintLayout r18 = (androidx.constraintlayout.widget.ConstraintLayout) r18
            if (r18 == 0) goto L_0x0121
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.top_bar
            android.view.View r2 = t1.d.a(r0, r1)
            r19 = r2
            com.tplink.design.topbar.TPTopBar r19 = (com.tplink.design.topbar.TPTopBar) r19
            if (r19 == 0) goto L_0x0121
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.total_online_time_item
            android.view.View r2 = t1.d.a(r0, r1)
            r20 = r2
            com.tplink.design.list.TPTwoLineItemView r20 = (com.tplink.design.list.TPTwoLineItemView) r20
            if (r20 == 0) goto L_0x0121
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.upgrade_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r21 = r2
            android.widget.TextView r21 = (android.widget.TextView) r21
            if (r21 == 0) goto L_0x0121
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.usage_single_layout
            android.view.View r2 = t1.d.a(r0, r1)
            if (r2 == 0) goto L_0x0121
            g8.f1 r22 = g8.f1.a(r2)
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.usage_single_view
            android.view.View r2 = t1.d.a(r0, r1)
            r23 = r2
            androidx.core.widget.NestedScrollView r23 = (androidx.core.widget.NestedScrollView) r23
            if (r23 == 0) goto L_0x0121
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.usage_switch_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r24 = r2
            com.tplink.design.button.TPUnderlineButton r24 = (com.tplink.design.button.TPUnderlineButton) r24
            if (r24 == 0) goto L_0x0121
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.usage_tips_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r25 = r2
            android.widget.TextView r25 = (android.widget.TextView) r25
            if (r25 == 0) goto L_0x0121
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.variation_iv
            android.view.View r2 = t1.d.a(r0, r1)
            r26 = r2
            android.widget.ImageView r26 = (android.widget.ImageView) r26
            if (r26 == 0) goto L_0x0121
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.variation_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r27 = r2
            android.widget.TextView r27 = (android.widget.TextView) r27
            if (r27 == 0) goto L_0x0121
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.website_rv
            android.view.View r2 = t1.d.a(r0, r1)
            r28 = r2
            androidx.recyclerview.widget.RecyclerView r28 = (androidx.recyclerview.widget.RecyclerView) r28
            if (r28 == 0) goto L_0x0121
            g8.s r1 = new g8.s
            r3 = r1
            r4 = r0
            android.widget.LinearLayout r4 = (android.widget.LinearLayout) r4
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            return r1
        L_0x0121:
            android.content.res.Resources r0 = r29.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: g8.s.a(android.view.View):g8.s");
    }

    @NonNull
    public static s c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static s d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.fragment_parent_control_insight_websites, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f47567a;
    }
}
