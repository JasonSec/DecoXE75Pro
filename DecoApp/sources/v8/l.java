package v8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;

public final class l implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f52354a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f52355b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f52356c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f52357d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f52358e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f52359f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f52360g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final Button f52361h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final LinearLayout f52362i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTwoLineItemView f52363j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPConstraintCardView f52364k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPConstraintCardView f52365l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPSingleLineItemView f52366m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f52367n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final b1 f52368o;

    private l(@NonNull LinearLayout linearLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView, @NonNull Button button, @NonNull LinearLayout linearLayout2, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull TextView textView2, @NonNull b1 b1Var) {
        this.f52354a = linearLayout;
        this.f52355b = tPConstraintCardView;
        this.f52356c = tPSingleLineItemView;
        this.f52357d = tPSingleLineItemView2;
        this.f52358e = tPTwoLineItemView;
        this.f52359f = tPConstraintCardView2;
        this.f52360g = textView;
        this.f52361h = button;
        this.f52362i = linearLayout2;
        this.f52363j = tPTwoLineItemView2;
        this.f52364k = tPConstraintCardView3;
        this.f52365l = tPConstraintCardView4;
        this.f52366m = tPSingleLineItemView3;
        this.f52367n = textView2;
        this.f52368o = b1Var;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0093, code lost:
        r1 = com.tplink.apps.feature.smart.management.c.e.schedule_work_day_choose;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static v8.l a(@androidx.annotation.NonNull android.view.View r19) {
        /*
            r0 = r19
            int r1 = com.tplink.apps.feature.smart.management.c.e.schedule_action_type_ccv
            android.view.View r2 = t1.d.a(r0, r1)
            r5 = r2
            com.tplink.design.card.TPConstraintCardView r5 = (com.tplink.design.card.TPConstraintCardView) r5
            if (r5 == 0) goto L_0x00a9
            int r1 = com.tplink.apps.feature.smart.management.c.e.schedule_action_type_off
            android.view.View r2 = t1.d.a(r0, r1)
            r6 = r2
            com.tplink.design.list.TPSingleLineItemView r6 = (com.tplink.design.list.TPSingleLineItemView) r6
            if (r6 == 0) goto L_0x00a9
            int r1 = com.tplink.apps.feature.smart.management.c.e.schedule_action_type_on
            android.view.View r2 = t1.d.a(r0, r1)
            r7 = r2
            com.tplink.design.list.TPSingleLineItemView r7 = (com.tplink.design.list.TPSingleLineItemView) r7
            if (r7 == 0) goto L_0x00a9
            int r1 = com.tplink.apps.feature.smart.management.c.e.schedule_custom_light
            android.view.View r2 = t1.d.a(r0, r1)
            r8 = r2
            com.tplink.design.list.TPTwoLineItemView r8 = (com.tplink.design.list.TPTwoLineItemView) r8
            if (r8 == 0) goto L_0x00a9
            int r1 = com.tplink.apps.feature.smart.management.c.e.schedule_custom_light_ccv
            android.view.View r2 = t1.d.a(r0, r1)
            r9 = r2
            com.tplink.design.card.TPConstraintCardView r9 = (com.tplink.design.card.TPConstraintCardView) r9
            if (r9 == 0) goto L_0x00a9
            int r1 = com.tplink.apps.feature.smart.management.c.e.schedule_custom_light_tip
            android.view.View r2 = t1.d.a(r0, r1)
            r10 = r2
            android.widget.TextView r10 = (android.widget.TextView) r10
            if (r10 == 0) goto L_0x00a9
            int r1 = com.tplink.apps.feature.smart.management.c.e.schedule_delete_btn
            android.view.View r2 = t1.d.a(r0, r1)
            r11 = r2
            android.widget.Button r11 = (android.widget.Button) r11
            if (r11 == 0) goto L_0x00a9
            int r1 = com.tplink.apps.feature.smart.management.c.e.schedule_detail_ll
            android.view.View r2 = t1.d.a(r0, r1)
            r12 = r2
            android.widget.LinearLayout r12 = (android.widget.LinearLayout) r12
            if (r12 == 0) goto L_0x00a9
            int r1 = com.tplink.apps.feature.smart.management.c.e.schedule_effect_time
            android.view.View r2 = t1.d.a(r0, r1)
            r13 = r2
            com.tplink.design.list.TPTwoLineItemView r13 = (com.tplink.design.list.TPTwoLineItemView) r13
            if (r13 == 0) goto L_0x00a9
            int r1 = com.tplink.apps.feature.smart.management.c.e.schedule_effect_time_ccv
            android.view.View r2 = t1.d.a(r0, r1)
            r14 = r2
            com.tplink.design.card.TPConstraintCardView r14 = (com.tplink.design.card.TPConstraintCardView) r14
            if (r14 == 0) goto L_0x00a9
            int r1 = com.tplink.apps.feature.smart.management.c.e.schedule_enable_ccv
            android.view.View r2 = t1.d.a(r0, r1)
            r15 = r2
            com.tplink.design.card.TPConstraintCardView r15 = (com.tplink.design.card.TPConstraintCardView) r15
            if (r15 == 0) goto L_0x00a9
            int r1 = com.tplink.apps.feature.smart.management.c.e.schedule_enable_item
            android.view.View r2 = t1.d.a(r0, r1)
            r16 = r2
            com.tplink.design.list.TPSingleLineItemView r16 = (com.tplink.design.list.TPSingleLineItemView) r16
            if (r16 == 0) goto L_0x00a9
            int r1 = com.tplink.apps.feature.smart.management.c.e.schedule_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r17 = r2
            android.widget.TextView r17 = (android.widget.TextView) r17
            if (r17 == 0) goto L_0x00a9
            int r1 = com.tplink.apps.feature.smart.management.c.e.schedule_work_day_choose
            android.view.View r2 = t1.d.a(r0, r1)
            if (r2 == 0) goto L_0x00a9
            v8.b1 r18 = v8.b1.a(r2)
            v8.l r1 = new v8.l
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
        throw new UnsupportedOperationException("Method not decompiled: v8.l.a(android.view.View):v8.l");
    }

    @NonNull
    public static l c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static l d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_activity_smart_schedule_edit, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f52354a;
    }
}
