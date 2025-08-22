package p9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;

public final class d implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f51380a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f51381b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f51382c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f51383d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f51384e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f51385f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f51386g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final Button f51387h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final LinearLayout f51388i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTwoLineItemView f51389j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPConstraintCardView f51390k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPConstraintCardView f51391l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPSingleLineItemView f51392m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f51393n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final t f51394o;

    private d(@NonNull LinearLayout linearLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView, @NonNull Button button, @NonNull LinearLayout linearLayout2, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull TextView textView2, @NonNull t tVar) {
        this.f51380a = linearLayout;
        this.f51381b = tPConstraintCardView;
        this.f51382c = tPSingleLineItemView;
        this.f51383d = tPSingleLineItemView2;
        this.f51384e = tPTwoLineItemView;
        this.f51385f = tPConstraintCardView2;
        this.f51386g = textView;
        this.f51387h = button;
        this.f51388i = linearLayout2;
        this.f51389j = tPTwoLineItemView2;
        this.f51390k = tPConstraintCardView3;
        this.f51391l = tPConstraintCardView4;
        this.f51392m = tPSingleLineItemView3;
        this.f51393n = textView2;
        this.f51394o = tVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0093, code lost:
        r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.schedule_work_day_choose;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static p9.d a(@androidx.annotation.NonNull android.view.View r19) {
        /*
            r0 = r19
            int r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.schedule_action_type_ccv
            android.view.View r2 = t1.d.a(r0, r1)
            r5 = r2
            com.tplink.design.card.TPConstraintCardView r5 = (com.tplink.design.card.TPConstraintCardView) r5
            if (r5 == 0) goto L_0x00a9
            int r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.schedule_action_type_off
            android.view.View r2 = t1.d.a(r0, r1)
            r6 = r2
            com.tplink.design.list.TPSingleLineItemView r6 = (com.tplink.design.list.TPSingleLineItemView) r6
            if (r6 == 0) goto L_0x00a9
            int r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.schedule_action_type_on
            android.view.View r2 = t1.d.a(r0, r1)
            r7 = r2
            com.tplink.design.list.TPSingleLineItemView r7 = (com.tplink.design.list.TPSingleLineItemView) r7
            if (r7 == 0) goto L_0x00a9
            int r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.schedule_custom_light
            android.view.View r2 = t1.d.a(r0, r1)
            r8 = r2
            com.tplink.design.list.TPTwoLineItemView r8 = (com.tplink.design.list.TPTwoLineItemView) r8
            if (r8 == 0) goto L_0x00a9
            int r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.schedule_custom_light_ccv
            android.view.View r2 = t1.d.a(r0, r1)
            r9 = r2
            com.tplink.design.card.TPConstraintCardView r9 = (com.tplink.design.card.TPConstraintCardView) r9
            if (r9 == 0) goto L_0x00a9
            int r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.schedule_custom_light_tip
            android.view.View r2 = t1.d.a(r0, r1)
            r10 = r2
            android.widget.TextView r10 = (android.widget.TextView) r10
            if (r10 == 0) goto L_0x00a9
            int r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.schedule_delete_btn
            android.view.View r2 = t1.d.a(r0, r1)
            r11 = r2
            android.widget.Button r11 = (android.widget.Button) r11
            if (r11 == 0) goto L_0x00a9
            int r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.schedule_detail_ll
            android.view.View r2 = t1.d.a(r0, r1)
            r12 = r2
            android.widget.LinearLayout r12 = (android.widget.LinearLayout) r12
            if (r12 == 0) goto L_0x00a9
            int r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.schedule_effect_time
            android.view.View r2 = t1.d.a(r0, r1)
            r13 = r2
            com.tplink.design.list.TPTwoLineItemView r13 = (com.tplink.design.list.TPTwoLineItemView) r13
            if (r13 == 0) goto L_0x00a9
            int r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.schedule_effect_time_ccv
            android.view.View r2 = t1.d.a(r0, r1)
            r14 = r2
            com.tplink.design.card.TPConstraintCardView r14 = (com.tplink.design.card.TPConstraintCardView) r14
            if (r14 == 0) goto L_0x00a9
            int r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.schedule_enable_ccv
            android.view.View r2 = t1.d.a(r0, r1)
            r15 = r2
            com.tplink.design.card.TPConstraintCardView r15 = (com.tplink.design.card.TPConstraintCardView) r15
            if (r15 == 0) goto L_0x00a9
            int r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.schedule_enable_item
            android.view.View r2 = t1.d.a(r0, r1)
            r16 = r2
            com.tplink.design.list.TPSingleLineItemView r16 = (com.tplink.design.list.TPSingleLineItemView) r16
            if (r16 == 0) goto L_0x00a9
            int r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.schedule_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r17 = r2
            android.widget.TextView r17 = (android.widget.TextView) r17
            if (r17 == 0) goto L_0x00a9
            int r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.schedule_work_day_choose
            android.view.View r2 = t1.d.a(r0, r1)
            if (r2 == 0) goto L_0x00a9
            p9.t r18 = p9.t.a(r2)
            p9.d r1 = new p9.d
            r4 = r0
            android.widget.LinearLayout r4 = (android.widget.LinearLayout) r4
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            return r1
        L_0x00a9:
            android.content.res.Resources r0 = r19.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p9.d.a(android.view.View):p9.d");
    }

    @NonNull
    public static d c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static d d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_iot_activity_smart_schedule_edit, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f51380a;
    }
}
