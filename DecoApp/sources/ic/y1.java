package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.github.mikephil.charting.charts.LineChart;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextView;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.utils.ui.TpGradientView;
import t1.c;

public final class y1 implements c {
    @NonNull
    public final Layer A;
    @NonNull
    public final Layer B;
    @NonNull
    public final TPConstraintCardView C;
    @NonNull
    public final RecyclerView D;
    @NonNull
    public final View E;
    @NonNull
    public final TpGradientView F;
    @NonNull
    public final Guideline G;
    @NonNull
    public final LineChart H;
    @NonNull
    public final LinearLayout I;
    @NonNull
    public final TextView J;
    @NonNull
    public final LottieAnimationView K;
    @NonNull
    public final Group L;
    @NonNull
    public final Group M;
    @NonNull
    public final ScrollView P;
    @NonNull
    public final ConstraintLayout Q;
    @NonNull
    public final TPTextView S;
    @NonNull
    public final TPTopBar W;
    @NonNull
    public final TextView X;
    @NonNull
    public final TextView Y;
    @NonNull
    public final TextView Z;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f66928a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f66929b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f66930c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f66931d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f66932e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f66933f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f66934g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f66935h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f66936i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f66937j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f66938k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f66939l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f66940m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f66941n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f66942o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPTextView f66943p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final Barrier f66944q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final Barrier f66945r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final Barrier f66946s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final Barrier f66947t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final Barrier f66948u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final ImageView f66949v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final Layer f66950w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final Layer f66951x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final Layer f66952y;
    @NonNull

    /* renamed from: z  reason: collision with root package name */
    public final Layer f66953z;

    private y1(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TextView textView8, @NonNull TextView textView9, @NonNull TextView textView10, @NonNull TextView textView11, @NonNull TextView textView12, @NonNull TextView textView13, @NonNull TextView textView14, @NonNull TPTextView tPTextView, @NonNull Barrier barrier, @NonNull Barrier barrier2, @NonNull Barrier barrier3, @NonNull Barrier barrier4, @NonNull Barrier barrier5, @NonNull ImageView imageView, @NonNull Layer layer, @NonNull Layer layer2, @NonNull Layer layer3, @NonNull Layer layer4, @NonNull Layer layer5, @NonNull Layer layer6, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView, @NonNull View view, @NonNull TpGradientView tpGradientView, @NonNull Guideline guideline, @NonNull LineChart lineChart, @NonNull LinearLayout linearLayout, @NonNull TextView textView15, @NonNull LottieAnimationView lottieAnimationView, @NonNull Group group, @NonNull Group group2, @NonNull ScrollView scrollView, @NonNull ConstraintLayout constraintLayout2, @NonNull TPTextView tPTextView2, @NonNull TPTopBar tPTopBar, @NonNull TextView textView16, @NonNull TextView textView17, @NonNull TextView textView18) {
        this.f66928a = constraintLayout;
        this.f66929b = textView;
        this.f66930c = textView2;
        this.f66931d = textView3;
        this.f66932e = textView4;
        this.f66933f = textView5;
        this.f66934g = textView6;
        this.f66935h = textView7;
        this.f66936i = textView8;
        this.f66937j = textView9;
        this.f66938k = textView10;
        this.f66939l = textView11;
        this.f66940m = textView12;
        this.f66941n = textView13;
        this.f66942o = textView14;
        this.f66943p = tPTextView;
        this.f66944q = barrier;
        this.f66945r = barrier2;
        this.f66946s = barrier3;
        this.f66947t = barrier4;
        this.f66948u = barrier5;
        this.f66949v = imageView;
        this.f66950w = layer;
        this.f66951x = layer2;
        this.f66952y = layer3;
        this.f66953z = layer4;
        this.A = layer5;
        this.B = layer6;
        this.C = tPConstraintCardView;
        this.D = recyclerView;
        this.E = view;
        this.F = tpGradientView;
        this.G = guideline;
        this.H = lineChart;
        this.I = linearLayout;
        this.J = textView15;
        this.K = lottieAnimationView;
        this.L = group;
        this.M = group2;
        this.P = scrollView;
        this.Q = constraintLayout2;
        this.S = tPTextView2;
        this.W = tPTopBar;
        this.X = textView16;
        this.Y = textView17;
        this.Z = textView18;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0153, code lost:
        r1 = com.tplink.lib.networktoolsbox.c.i.divider;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static ic.y1 a(@androidx.annotation.NonNull android.view.View r50) {
        /*
            r0 = r50
            int r1 = com.tplink.lib.networktoolsbox.c.i.anim_text
            android.view.View r2 = t1.d.a(r0, r1)
            r5 = r2
            android.widget.TextView r5 = (android.widget.TextView) r5
            if (r5 == 0) goto L_0x0210
            int r1 = com.tplink.lib.networktoolsbox.c.i.ap_info_adj_channel
            android.view.View r2 = t1.d.a(r0, r1)
            r6 = r2
            android.widget.TextView r6 = (android.widget.TextView) r6
            if (r6 == 0) goto L_0x0210
            int r1 = com.tplink.lib.networktoolsbox.c.i.ap_info_adj_channel_title
            android.view.View r2 = t1.d.a(r0, r1)
            r7 = r2
            android.widget.TextView r7 = (android.widget.TextView) r7
            if (r7 == 0) goto L_0x0210
            int r1 = com.tplink.lib.networktoolsbox.c.i.ap_info_bssid
            android.view.View r2 = t1.d.a(r0, r1)
            r8 = r2
            android.widget.TextView r8 = (android.widget.TextView) r8
            if (r8 == 0) goto L_0x0210
            int r1 = com.tplink.lib.networktoolsbox.c.i.ap_info_bssid_title
            android.view.View r2 = t1.d.a(r0, r1)
            r9 = r2
            android.widget.TextView r9 = (android.widget.TextView) r9
            if (r9 == 0) goto L_0x0210
            int r1 = com.tplink.lib.networktoolsbox.c.i.ap_info_co_channel
            android.view.View r2 = t1.d.a(r0, r1)
            r10 = r2
            android.widget.TextView r10 = (android.widget.TextView) r10
            if (r10 == 0) goto L_0x0210
            int r1 = com.tplink.lib.networktoolsbox.c.i.ap_info_co_channel_title
            android.view.View r2 = t1.d.a(r0, r1)
            r11 = r2
            android.widget.TextView r11 = (android.widget.TextView) r11
            if (r11 == 0) goto L_0x0210
            int r1 = com.tplink.lib.networktoolsbox.c.i.ap_info_signal
            android.view.View r2 = t1.d.a(r0, r1)
            r12 = r2
            android.widget.TextView r12 = (android.widget.TextView) r12
            if (r12 == 0) goto L_0x0210
            int r1 = com.tplink.lib.networktoolsbox.c.i.ap_info_signal_title
            android.view.View r2 = t1.d.a(r0, r1)
            r13 = r2
            android.widget.TextView r13 = (android.widget.TextView) r13
            if (r13 == 0) goto L_0x0210
            int r1 = com.tplink.lib.networktoolsbox.c.i.ap_info_ssid
            android.view.View r2 = t1.d.a(r0, r1)
            r14 = r2
            android.widget.TextView r14 = (android.widget.TextView) r14
            if (r14 == 0) goto L_0x0210
            int r1 = com.tplink.lib.networktoolsbox.c.i.ap_info_ssid_title
            android.view.View r2 = t1.d.a(r0, r1)
            r15 = r2
            android.widget.TextView r15 = (android.widget.TextView) r15
            if (r15 == 0) goto L_0x0210
            int r1 = com.tplink.lib.networktoolsbox.c.i.ap_info_test_time
            android.view.View r2 = t1.d.a(r0, r1)
            r16 = r2
            android.widget.TextView r16 = (android.widget.TextView) r16
            if (r16 == 0) goto L_0x0210
            int r1 = com.tplink.lib.networktoolsbox.c.i.ap_info_test_time_title
            android.view.View r2 = t1.d.a(r0, r1)
            r17 = r2
            android.widget.TextView r17 = (android.widget.TextView) r17
            if (r17 == 0) goto L_0x0210
            int r1 = com.tplink.lib.networktoolsbox.c.i.ap_test_result_content_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r18 = r2
            android.widget.TextView r18 = (android.widget.TextView) r18
            if (r18 == 0) goto L_0x0210
            int r1 = com.tplink.lib.networktoolsbox.c.i.ap_test_result_title_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r19 = r2
            com.tplink.design.text.TPTextView r19 = (com.tplink.design.text.TPTextView) r19
            if (r19 == 0) goto L_0x0210
            int r1 = com.tplink.lib.networktoolsbox.c.i.barrier_bssid
            android.view.View r2 = t1.d.a(r0, r1)
            r20 = r2
            androidx.constraintlayout.widget.Barrier r20 = (androidx.constraintlayout.widget.Barrier) r20
            if (r20 == 0) goto L_0x0210
            int r1 = com.tplink.lib.networktoolsbox.c.i.barrier_co_channel
            android.view.View r2 = t1.d.a(r0, r1)
            r21 = r2
            androidx.constraintlayout.widget.Barrier r21 = (androidx.constraintlayout.widget.Barrier) r21
            if (r21 == 0) goto L_0x0210
            int r1 = com.tplink.lib.networktoolsbox.c.i.barrier_signal
            android.view.View r2 = t1.d.a(r0, r1)
            r22 = r2
            androidx.constraintlayout.widget.Barrier r22 = (androidx.constraintlayout.widget.Barrier) r22
            if (r22 == 0) goto L_0x0210
            int r1 = com.tplink.lib.networktoolsbox.c.i.barrier_ssid
            android.view.View r2 = t1.d.a(r0, r1)
            r23 = r2
            androidx.constraintlayout.widget.Barrier r23 = (androidx.constraintlayout.widget.Barrier) r23
            if (r23 == 0) goto L_0x0210
            int r1 = com.tplink.lib.networktoolsbox.c.i.barrier_test_time
            android.view.View r2 = t1.d.a(r0, r1)
            r24 = r2
            androidx.constraintlayout.widget.Barrier r24 = (androidx.constraintlayout.widget.Barrier) r24
            if (r24 == 0) goto L_0x0210
            int r1 = com.tplink.lib.networktoolsbox.c.i.cancel_img
            android.view.View r2 = t1.d.a(r0, r1)
            r25 = r2
            android.widget.ImageView r25 = (android.widget.ImageView) r25
            if (r25 == 0) goto L_0x0210
            int r1 = com.tplink.lib.networktoolsbox.c.i.cl_adj_channel
            android.view.View r2 = t1.d.a(r0, r1)
            r26 = r2
            androidx.constraintlayout.helper.widget.Layer r26 = (androidx.constraintlayout.helper.widget.Layer) r26
            if (r26 == 0) goto L_0x0210
            int r1 = com.tplink.lib.networktoolsbox.c.i.cl_bssid
            android.view.View r2 = t1.d.a(r0, r1)
            r27 = r2
            androidx.constraintlayout.helper.widget.Layer r27 = (androidx.constraintlayout.helper.widget.Layer) r27
            if (r27 == 0) goto L_0x0210
            int r1 = com.tplink.lib.networktoolsbox.c.i.cl_co_channel
            android.view.View r2 = t1.d.a(r0, r1)
            r28 = r2
            androidx.constraintlayout.helper.widget.Layer r28 = (androidx.constraintlayout.helper.widget.Layer) r28
            if (r28 == 0) goto L_0x0210
            int r1 = com.tplink.lib.networktoolsbox.c.i.cl_signal_strength
            android.view.View r2 = t1.d.a(r0, r1)
            r29 = r2
            androidx.constraintlayout.helper.widget.Layer r29 = (androidx.constraintlayout.helper.widget.Layer) r29
            if (r29 == 0) goto L_0x0210
            int r1 = com.tplink.lib.networktoolsbox.c.i.cl_ssid
            android.view.View r2 = t1.d.a(r0, r1)
            r30 = r2
            androidx.constraintlayout.helper.widget.Layer r30 = (androidx.constraintlayout.helper.widget.Layer) r30
            if (r30 == 0) goto L_0x0210
            int r1 = com.tplink.lib.networktoolsbox.c.i.cl_test_time
            android.view.View r2 = t1.d.a(r0, r1)
            r31 = r2
            androidx.constraintlayout.helper.widget.Layer r31 = (androidx.constraintlayout.helper.widget.Layer) r31
            if (r31 == 0) goto L_0x0210
            int r1 = com.tplink.lib.networktoolsbox.c.i.current_ap_info_ly
            android.view.View r2 = t1.d.a(r0, r1)
            r32 = r2
            com.tplink.design.card.TPConstraintCardView r32 = (com.tplink.design.card.TPConstraintCardView) r32
            if (r32 == 0) goto L_0x0210
            int r1 = com.tplink.lib.networktoolsbox.c.i.dirty_level_ryl
            android.view.View r2 = t1.d.a(r0, r1)
            r33 = r2
            androidx.recyclerview.widget.RecyclerView r33 = (androidx.recyclerview.widget.RecyclerView) r33
            if (r33 == 0) goto L_0x0210
            int r1 = com.tplink.lib.networktoolsbox.c.i.divider
            android.view.View r34 = t1.d.a(r0, r1)
            if (r34 == 0) goto L_0x0210
            int r1 = com.tplink.lib.networktoolsbox.c.i.gradient_view
            android.view.View r2 = t1.d.a(r0, r1)
            r35 = r2
            com.tplink.lib.networktoolsbox.common.utils.ui.TpGradientView r35 = (com.tplink.lib.networktoolsbox.common.utils.ui.TpGradientView) r35
            if (r35 == 0) goto L_0x0210
            int r1 = com.tplink.lib.networktoolsbox.c.i.guide_line_center
            android.view.View r2 = t1.d.a(r0, r1)
            r36 = r2
            androidx.constraintlayout.widget.Guideline r36 = (androidx.constraintlayout.widget.Guideline) r36
            if (r36 == 0) goto L_0x0210
            int r1 = com.tplink.lib.networktoolsbox.c.i.interfer_chart
            android.view.View r2 = t1.d.a(r0, r1)
            r37 = r2
            com.github.mikephil.charting.charts.LineChart r37 = (com.github.mikephil.charting.charts.LineChart) r37
            if (r37 == 0) goto L_0x0210
            int r1 = com.tplink.lib.networktoolsbox.c.i.legend_ly
            android.view.View r2 = t1.d.a(r0, r1)
            r38 = r2
            android.widget.LinearLayout r38 = (android.widget.LinearLayout) r38
            if (r38 == 0) goto L_0x0210
            int r1 = com.tplink.lib.networktoolsbox.c.i.legend_title_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r39 = r2
            android.widget.TextView r39 = (android.widget.TextView) r39
            if (r39 == 0) goto L_0x0210
            int r1 = com.tplink.lib.networktoolsbox.c.i.loading_anim
            android.view.View r2 = t1.d.a(r0, r1)
            r40 = r2
            com.airbnb.lottie.LottieAnimationView r40 = (com.airbnb.lottie.LottieAnimationView) r40
            if (r40 == 0) goto L_0x0210
            int r1 = com.tplink.lib.networktoolsbox.c.i.loading_group
            android.view.View r2 = t1.d.a(r0, r1)
            r41 = r2
            androidx.constraintlayout.widget.Group r41 = (androidx.constraintlayout.widget.Group) r41
            if (r41 == 0) goto L_0x0210
            int r1 = com.tplink.lib.networktoolsbox.c.i.result_group
            android.view.View r2 = t1.d.a(r0, r1)
            r42 = r2
            androidx.constraintlayout.widget.Group r42 = (androidx.constraintlayout.widget.Group) r42
            if (r42 == 0) goto L_0x0210
            int r1 = com.tplink.lib.networktoolsbox.c.i.result_scroll_view
            android.view.View r2 = t1.d.a(r0, r1)
            r43 = r2
            android.widget.ScrollView r43 = (android.widget.ScrollView) r43
            if (r43 == 0) goto L_0x0210
            r44 = r0
            androidx.constraintlayout.widget.ConstraintLayout r44 = (androidx.constraintlayout.widget.ConstraintLayout) r44
            int r1 = com.tplink.lib.networktoolsbox.c.i.signal_tip
            android.view.View r2 = t1.d.a(r0, r1)
            r45 = r2
            com.tplink.design.text.TPTextView r45 = (com.tplink.design.text.TPTextView) r45
            if (r45 == 0) goto L_0x0210
            int r1 = com.tplink.lib.networktoolsbox.c.i.tp_top_bar
            android.view.View r2 = t1.d.a(r0, r1)
            r46 = r2
            com.tplink.design.topbar.TPTopBar r46 = (com.tplink.design.topbar.TPTopBar) r46
            if (r46 == 0) goto L_0x0210
            int r1 = com.tplink.lib.networktoolsbox.c.i.tv_high
            android.view.View r2 = t1.d.a(r0, r1)
            r47 = r2
            android.widget.TextView r47 = (android.widget.TextView) r47
            if (r47 == 0) goto L_0x0210
            int r1 = com.tplink.lib.networktoolsbox.c.i.tv_low
            android.view.View r2 = t1.d.a(r0, r1)
            r48 = r2
            android.widget.TextView r48 = (android.widget.TextView) r48
            if (r48 == 0) goto L_0x0210
            int r1 = com.tplink.lib.networktoolsbox.c.i.tv_medium
            android.view.View r2 = t1.d.a(r0, r1)
            r49 = r2
            android.widget.TextView r49 = (android.widget.TextView) r49
            if (r49 == 0) goto L_0x0210
            ic.y1 r0 = new ic.y1
            r3 = r0
            r4 = r44
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49)
            return r0
        L_0x0210:
            android.content.res.Resources r0 = r50.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ic.y1.a(android.view.View):ic.y1");
    }

    @NonNull
    public static y1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static y1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_wifi_interfer_ap_test_fragment, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f66928a;
    }
}
