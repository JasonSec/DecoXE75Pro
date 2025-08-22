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
import androidx.recyclerview.widget.RecyclerView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.apps.feature.ecomode.advanced.widget.EcoModePowerSavedView;
import com.tplink.apps.feature.ecomode.advanced.widget.EcoScheduleStatusView;
import com.tplink.apps.feature.ecomode.advanced.widget.ScheduleProgressView;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;

public final class t implements c {
    @NonNull
    public final TextView A;
    @NonNull
    public final TPUnderlineButton B;
    @NonNull
    public final TPConstraintCardView C;
    @NonNull
    public final TPSingleLineItemView D;
    @NonNull
    public final g E;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f33529a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f33530b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f33531c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f33532d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f33533e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f33534f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f33535g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final EcoModePowerSavedView f33536h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f33537i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPConstraintCardView f33538j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f33539k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final SmartRefreshLayout f33540l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final Group f33541m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final Group f33542n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final EcoScheduleStatusView f33543o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPListSectionView f33544p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TPConstraintCardView f33545q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TPConstraintCardView f33546r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TPTwoLineItemView f33547s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TPLoadingIndicator f33548t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TPLoadingIndicator f33549u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TextView f33550v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final ScheduleProgressView f33551w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final TPConstraintCardView f33552x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final TPTwoLineItemView f33553y;
    @NonNull

    /* renamed from: z  reason: collision with root package name */
    public final TextView f33554z;

    private t(@NonNull ConstraintLayout constraintLayout, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull RecyclerView recyclerView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TextView textView, @NonNull TextView textView2, @NonNull EcoModePowerSavedView ecoModePowerSavedView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView3, @NonNull SmartRefreshLayout smartRefreshLayout, @NonNull Group group, @NonNull Group group2, @NonNull EcoScheduleStatusView ecoScheduleStatusView, @NonNull TPListSectionView tPListSectionView, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull TPLoadingIndicator tPLoadingIndicator2, @NonNull TextView textView4, @NonNull ScheduleProgressView scheduleProgressView, @NonNull TPConstraintCardView tPConstraintCardView5, @NonNull TPTwoLineItemView tPTwoLineItemView5, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TPConstraintCardView tPConstraintCardView6, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull g gVar) {
        this.f33529a = constraintLayout;
        this.f33530b = tPTwoLineItemView;
        this.f33531c = recyclerView;
        this.f33532d = tPTwoLineItemView2;
        this.f33533e = tPTwoLineItemView3;
        this.f33534f = textView;
        this.f33535g = textView2;
        this.f33536h = ecoModePowerSavedView;
        this.f33537i = tPConstraintCardView;
        this.f33538j = tPConstraintCardView2;
        this.f33539k = textView3;
        this.f33540l = smartRefreshLayout;
        this.f33541m = group;
        this.f33542n = group2;
        this.f33543o = ecoScheduleStatusView;
        this.f33544p = tPListSectionView;
        this.f33545q = tPConstraintCardView3;
        this.f33546r = tPConstraintCardView4;
        this.f33547s = tPTwoLineItemView4;
        this.f33548t = tPLoadingIndicator;
        this.f33549u = tPLoadingIndicator2;
        this.f33550v = textView4;
        this.f33551w = scheduleProgressView;
        this.f33552x = tPConstraintCardView5;
        this.f33553y = tPTwoLineItemView5;
        this.f33554z = textView5;
        this.A = textView6;
        this.B = tPUnderlineButton;
        this.C = tPConstraintCardView6;
        this.D = tPSingleLineItemView;
        this.E = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0153, code lost:
        r1 = com.tplink.apps.feature.advanced.ecomode.c.e.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static j7.t a(@androidx.annotation.NonNull android.view.View r35) {
        /*
            r0 = r35
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.auto_eco_control_item
            android.view.View r2 = t1.d.a(r0, r1)
            r5 = r2
            com.tplink.design.list.TPTwoLineItemView r5 = (com.tplink.design.list.TPTwoLineItemView) r5
            if (r5 == 0) goto L_0x0169
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.auto_eco_item_config_rv
            android.view.View r2 = t1.d.a(r0, r1)
            r6 = r2
            androidx.recyclerview.widget.RecyclerView r6 = (androidx.recyclerview.widget.RecyclerView) r6
            if (r6 == 0) goto L_0x0169
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.auto_effective_item
            android.view.View r2 = t1.d.a(r0, r1)
            r7 = r2
            com.tplink.design.list.TPTwoLineItemView r7 = (com.tplink.design.list.TPTwoLineItemView) r7
            if (r7 == 0) goto L_0x0169
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.auto_power_save_item
            android.view.View r2 = t1.d.a(r0, r1)
            r8 = r2
            com.tplink.design.list.TPTwoLineItemView r8 = (com.tplink.design.list.TPTwoLineItemView) r8
            if (r8 == 0) goto L_0x0169
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.current_mode_description
            android.view.View r2 = t1.d.a(r0, r1)
            r9 = r2
            android.widget.TextView r9 = (android.widget.TextView) r9
            if (r9 == 0) goto L_0x0169
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.current_mode_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r10 = r2
            android.widget.TextView r10 = (android.widget.TextView) r10
            if (r10 == 0) goto L_0x0169
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.eco_advanced_period
            android.view.View r2 = t1.d.a(r0, r1)
            r11 = r2
            com.tplink.apps.feature.ecomode.advanced.widget.EcoModePowerSavedView r11 = (com.tplink.apps.feature.ecomode.advanced.widget.EcoModePowerSavedView) r11
            if (r11 == 0) goto L_0x0169
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.eco_auto_config_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r12 = r2
            com.tplink.design.card.TPConstraintCardView r12 = (com.tplink.design.card.TPConstraintCardView) r12
            if (r12 == 0) goto L_0x0169
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.eco_auto_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r13 = r2
            com.tplink.design.card.TPConstraintCardView r13 = (com.tplink.design.card.TPConstraintCardView) r13
            if (r13 == 0) goto L_0x0169
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.eco_auto_settings
            android.view.View r2 = t1.d.a(r0, r1)
            r14 = r2
            android.widget.TextView r14 = (android.widget.TextView) r14
            if (r14 == 0) goto L_0x0169
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.eco_mode_refresh
            android.view.View r2 = t1.d.a(r0, r1)
            r15 = r2
            com.scwang.smart.refresh.layout.SmartRefreshLayout r15 = (com.scwang.smart.refresh.layout.SmartRefreshLayout) r15
            if (r15 == 0) goto L_0x0169
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.eco_mode_settings_group
            android.view.View r2 = t1.d.a(r0, r1)
            r16 = r2
            androidx.constraintlayout.widget.Group r16 = (androidx.constraintlayout.widget.Group) r16
            if (r16 == 0) goto L_0x0169
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.eco_mode_status_group
            android.view.View r2 = t1.d.a(r0, r1)
            r17 = r2
            androidx.constraintlayout.widget.Group r17 = (androidx.constraintlayout.widget.Group) r17
            if (r17 == 0) goto L_0x0169
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.eco_schedule_view
            android.view.View r2 = t1.d.a(r0, r1)
            r18 = r2
            com.tplink.apps.feature.ecomode.advanced.widget.EcoScheduleStatusView r18 = (com.tplink.apps.feature.ecomode.advanced.widget.EcoScheduleStatusView) r18
            if (r18 == 0) goto L_0x0169
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.eco_setting_note
            android.view.View r2 = t1.d.a(r0, r1)
            r19 = r2
            com.tplink.design.list.TPListSectionView r19 = (com.tplink.design.list.TPListSectionView) r19
            if (r19 == 0) goto L_0x0169
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.eco_v2_saved_power_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r20 = r2
            com.tplink.design.card.TPConstraintCardView r20 = (com.tplink.design.card.TPConstraintCardView) r20
            if (r20 == 0) goto L_0x0169
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.eco_v2_state_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r21 = r2
            com.tplink.design.card.TPConstraintCardView r21 = (com.tplink.design.card.TPConstraintCardView) r21
            if (r21 == 0) goto L_0x0169
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.effective_time_item
            android.view.View r2 = t1.d.a(r0, r1)
            r22 = r2
            com.tplink.design.list.TPTwoLineItemView r22 = (com.tplink.design.list.TPTwoLineItemView) r22
            if (r22 == 0) goto L_0x0169
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.loading_indicator
            android.view.View r2 = t1.d.a(r0, r1)
            r23 = r2
            com.tplink.design.indicator.TPLoadingIndicator r23 = (com.tplink.design.indicator.TPLoadingIndicator) r23
            if (r23 == 0) goto L_0x0169
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.loading_info_indicator
            android.view.View r2 = t1.d.a(r0, r1)
            r24 = r2
            com.tplink.design.indicator.TPLoadingIndicator r24 = (com.tplink.design.indicator.TPLoadingIndicator) r24
            if (r24 == 0) goto L_0x0169
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.manager_tip_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r25 = r2
            android.widget.TextView r25 = (android.widget.TextView) r25
            if (r25 == 0) goto L_0x0169
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.now_progress
            android.view.View r2 = t1.d.a(r0, r1)
            r26 = r2
            com.tplink.apps.feature.ecomode.advanced.widget.ScheduleProgressView r26 = (com.tplink.apps.feature.ecomode.advanced.widget.ScheduleProgressView) r26
            if (r26 == 0) goto L_0x0169
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.on_item_v2_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r27 = r2
            com.tplink.design.card.TPConstraintCardView r27 = (com.tplink.design.card.TPConstraintCardView) r27
            if (r27 == 0) goto L_0x0169
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.power_saving_mode_item
            android.view.View r2 = t1.d.a(r0, r1)
            r28 = r2
            com.tplink.design.list.TPTwoLineItemView r28 = (com.tplink.design.list.TPTwoLineItemView) r28
            if (r28 == 0) goto L_0x0169
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.save_energy_time
            android.view.View r2 = t1.d.a(r0, r1)
            r29 = r2
            android.widget.TextView r29 = (android.widget.TextView) r29
            if (r29 == 0) goto L_0x0169
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.save_energy_v2
            android.view.View r2 = t1.d.a(r0, r1)
            r30 = r2
            android.widget.TextView r30 = (android.widget.TextView) r30
            if (r30 == 0) goto L_0x0169
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.skip_btn
            android.view.View r2 = t1.d.a(r0, r1)
            r31 = r2
            com.tplink.design.button.TPUnderlineButton r31 = (com.tplink.design.button.TPUnderlineButton) r31
            if (r31 == 0) goto L_0x0169
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.switch_eco_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r32 = r2
            com.tplink.design.card.TPConstraintCardView r32 = (com.tplink.design.card.TPConstraintCardView) r32
            if (r32 == 0) goto L_0x0169
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.switch_eco_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r33 = r2
            com.tplink.design.list.TPSingleLineItemView r33 = (com.tplink.design.list.TPSingleLineItemView) r33
            if (r33 == 0) goto L_0x0169
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.toolbar
            android.view.View r2 = t1.d.a(r0, r1)
            if (r2 == 0) goto L_0x0169
            a7.g r34 = a7.g.a(r2)
            j7.t r1 = new j7.t
            r3 = r1
            r4 = r0
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            return r1
        L_0x0169:
            android.content.res.Resources r0 = r35.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: j7.t.a(android.view.View):j7.t");
    }

    @NonNull
    public static t c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static t d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_ad_fragment_eco_mode_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f33529a;
    }
}
