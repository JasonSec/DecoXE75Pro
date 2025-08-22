package p9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;

public final class g0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f51426a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialCardView f51427b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f51428c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f51429d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f51430e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f51431f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f51432g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f51433h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPListSectionView f51434i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPSingleLineItemView f51435j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPSingleLineItemView f51436k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPConstraintCardView f51437l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPListSectionView f51438m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final t f51439n;

    private g0(@NonNull LinearLayout linearLayout, @NonNull MaterialCardView materialCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPListSectionView tPListSectionView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPListSectionView tPListSectionView2, @NonNull t tVar) {
        this.f51426a = linearLayout;
        this.f51427b = materialCardView;
        this.f51428c = tPTwoLineItemView;
        this.f51429d = textView;
        this.f51430e = textView2;
        this.f51431f = tPConstraintCardView;
        this.f51432g = tPTwoLineItemView2;
        this.f51433h = tPTwoLineItemView3;
        this.f51434i = tPListSectionView;
        this.f51435j = tPSingleLineItemView;
        this.f51436k = tPSingleLineItemView2;
        this.f51437l = tPConstraintCardView2;
        this.f51438m = tPListSectionView2;
        this.f51439n = tVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0087, code lost:
        r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.week_select_layout;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static p9.g0 a(@androidx.annotation.NonNull android.view.View r18) {
        /*
            r0 = r18
            int r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.certain_time_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r5 = r2
            com.google.android.material.card.MaterialCardView r5 = (com.google.android.material.card.MaterialCardView) r5
            if (r5 == 0) goto L_0x009d
            int r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.certain_time_item_view
            android.view.View r2 = t1.d.a(r0, r1)
            r6 = r2
            com.tplink.design.list.TPTwoLineItemView r6 = (com.tplink.design.list.TPTwoLineItemView) r6
            if (r6 == 0) goto L_0x009d
            int r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.every_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r7 = r2
            android.widget.TextView r7 = (android.widget.TextView) r7
            if (r7 == 0) goto L_0x009d
            int r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.manager_tip_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r8 = r2
            android.widget.TextView r8 = (android.widget.TextView) r8
            if (r8 == 0) goto L_0x009d
            int r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.period_time_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r9 = r2
            com.tplink.design.card.TPConstraintCardView r9 = (com.tplink.design.card.TPConstraintCardView) r9
            if (r9 == 0) goto L_0x009d
            int r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.period_time_from_item_view
            android.view.View r2 = t1.d.a(r0, r1)
            r10 = r2
            com.tplink.design.list.TPTwoLineItemView r10 = (com.tplink.design.list.TPTwoLineItemView) r10
            if (r10 == 0) goto L_0x009d
            int r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.period_time_to_item_view
            android.view.View r2 = t1.d.a(r0, r1)
            r11 = r2
            com.tplink.design.list.TPTwoLineItemView r11 = (com.tplink.design.list.TPTwoLineItemView) r11
            if (r11 == 0) goto L_0x009d
            int r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.repeat_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r12 = r2
            com.tplink.design.list.TPListSectionView r12 = (com.tplink.design.list.TPListSectionView) r12
            if (r12 == 0) goto L_0x009d
            int r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.select_certain_time_item_view
            android.view.View r2 = t1.d.a(r0, r1)
            r13 = r2
            com.tplink.design.list.TPSingleLineItemView r13 = (com.tplink.design.list.TPSingleLineItemView) r13
            if (r13 == 0) goto L_0x009d
            int r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.select_period_time_item_view
            android.view.View r2 = t1.d.a(r0, r1)
            r14 = r2
            com.tplink.design.list.TPSingleLineItemView r14 = (com.tplink.design.list.TPSingleLineItemView) r14
            if (r14 == 0) goto L_0x009d
            int r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.select_time_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r15 = r2
            com.tplink.design.card.TPConstraintCardView r15 = (com.tplink.design.card.TPConstraintCardView) r15
            if (r15 == 0) goto L_0x009d
            int r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.time_trigger_title_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r16 = r2
            com.tplink.design.list.TPListSectionView r16 = (com.tplink.design.list.TPListSectionView) r16
            if (r16 == 0) goto L_0x009d
            int r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.week_select_layout
            android.view.View r2 = t1.d.a(r0, r1)
            if (r2 == 0) goto L_0x009d
            p9.t r17 = p9.t.a(r2)
            p9.g0 r1 = new p9.g0
            r4 = r0
            android.widget.LinearLayout r4 = (android.widget.LinearLayout) r4
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            return r1
        L_0x009d:
            android.content.res.Resources r0 = r18.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p9.g0.a(android.view.View):p9.g0");
    }

    @NonNull
    public static g0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static g0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_iot_sheet_smart_trigger_time_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f51426a;
    }
}
