package v8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;

public final class f1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f52200a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f52201b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f52202c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f52203d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f52204e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f52205f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f52206g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final LinearLayout f52207h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTwoLineItemView f52208i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPConstraintCardView f52209j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f52210k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final b1 f52211l;

    private f1(@NonNull NestedScrollView nestedScrollView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView, @NonNull LinearLayout linearLayout, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TextView textView2, @NonNull b1 b1Var) {
        this.f52200a = nestedScrollView;
        this.f52201b = tPConstraintCardView;
        this.f52202c = tPSingleLineItemView;
        this.f52203d = tPSingleLineItemView2;
        this.f52204e = tPTwoLineItemView;
        this.f52205f = tPConstraintCardView2;
        this.f52206g = textView;
        this.f52207h = linearLayout;
        this.f52208i = tPTwoLineItemView2;
        this.f52209j = tPConstraintCardView3;
        this.f52210k = textView2;
        this.f52211l = b1Var;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x006e, code lost:
        r0 = com.tplink.apps.feature.smart.management.c.e.schedule_work_day_choose;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static v8.f1 a(@androidx.annotation.NonNull android.view.View r15) {
        /*
            int r0 = com.tplink.apps.feature.smart.management.c.e.schedule_action_type_ccv
            android.view.View r1 = t1.d.a(r15, r0)
            r4 = r1
            com.tplink.design.card.TPConstraintCardView r4 = (com.tplink.design.card.TPConstraintCardView) r4
            if (r4 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.smart.management.c.e.schedule_action_type_off
            android.view.View r1 = t1.d.a(r15, r0)
            r5 = r1
            com.tplink.design.list.TPSingleLineItemView r5 = (com.tplink.design.list.TPSingleLineItemView) r5
            if (r5 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.smart.management.c.e.schedule_action_type_on
            android.view.View r1 = t1.d.a(r15, r0)
            r6 = r1
            com.tplink.design.list.TPSingleLineItemView r6 = (com.tplink.design.list.TPSingleLineItemView) r6
            if (r6 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.smart.management.c.e.schedule_custom_light
            android.view.View r1 = t1.d.a(r15, r0)
            r7 = r1
            com.tplink.design.list.TPTwoLineItemView r7 = (com.tplink.design.list.TPTwoLineItemView) r7
            if (r7 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.smart.management.c.e.schedule_custom_light_ccv
            android.view.View r1 = t1.d.a(r15, r0)
            r8 = r1
            com.tplink.design.card.TPConstraintCardView r8 = (com.tplink.design.card.TPConstraintCardView) r8
            if (r8 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.smart.management.c.e.schedule_custom_light_tip
            android.view.View r1 = t1.d.a(r15, r0)
            r9 = r1
            android.widget.TextView r9 = (android.widget.TextView) r9
            if (r9 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.smart.management.c.e.schedule_detail_ll
            android.view.View r1 = t1.d.a(r15, r0)
            r10 = r1
            android.widget.LinearLayout r10 = (android.widget.LinearLayout) r10
            if (r10 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.smart.management.c.e.schedule_effect_time
            android.view.View r1 = t1.d.a(r15, r0)
            r11 = r1
            com.tplink.design.list.TPTwoLineItemView r11 = (com.tplink.design.list.TPTwoLineItemView) r11
            if (r11 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.smart.management.c.e.schedule_effect_time_ccv
            android.view.View r1 = t1.d.a(r15, r0)
            r12 = r1
            com.tplink.design.card.TPConstraintCardView r12 = (com.tplink.design.card.TPConstraintCardView) r12
            if (r12 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.smart.management.c.e.schedule_tv
            android.view.View r1 = t1.d.a(r15, r0)
            r13 = r1
            android.widget.TextView r13 = (android.widget.TextView) r13
            if (r13 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.smart.management.c.e.schedule_work_day_choose
            android.view.View r1 = t1.d.a(r15, r0)
            if (r1 == 0) goto L_0x0084
            v8.b1 r14 = v8.b1.a(r1)
            v8.f1 r0 = new v8.f1
            r3 = r15
            androidx.core.widget.NestedScrollView r3 = (androidx.core.widget.NestedScrollView) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return r0
        L_0x0084:
            android.content.res.Resources r15 = r15.getResources()
            java.lang.String r15 = r15.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r15 = r1.concat(r15)
            r0.<init>(r15)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: v8.f1.a(android.view.View):v8.f1");
    }

    @NonNull
    public static f1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static f1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_sheet_smart_schedule_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f52200a;
    }
}
