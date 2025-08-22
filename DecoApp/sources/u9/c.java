package u9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.design.chart.BarChart;
import com.tplink.apps.feature.trafficusage.c;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.layout.TPRefreshLayout;

public final class c implements t1.c {
    @NonNull
    public final TextView A;
    @NonNull
    public final TextView B;
    @NonNull
    public final Barrier C;
    @NonNull
    public final TextView D;
    @NonNull
    public final TPLoadingIndicator E;
    @NonNull
    public final TPLoadingIndicator F;
    @NonNull
    public final TPLoadingIndicator G;
    @NonNull
    public final j H;
    @NonNull
    public final ConstraintLayout I;
    @NonNull
    public final ConstraintLayout J;
    @NonNull
    public final TPRefreshLayout K;
    @NonNull
    public final ConstraintLayout L;
    @NonNull
    public final ConstraintLayout M;
    @NonNull
    public final ConstraintLayout P;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f51967a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ConstraintLayout f51968b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f51969c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f51970d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f51971e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f51972f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final BarChart f51973g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final BarChart f51974h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final BarChart f51975i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ImageView f51976j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f51977k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final ImageView f51978l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f51979m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final ImageView f51980n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f51981o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final ImageView f51982p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f51983q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TPRefreshLayout f51984r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final ImageView f51985s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TPConstraintCardView f51986t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TextView f51987u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TextView f51988v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final Layer f51989w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final TPBlankView f51990x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final TPLoadingIndicator f51991y;
    @NonNull

    /* renamed from: z  reason: collision with root package name */
    public final TPConstraintCardView f51992z;

    private c(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull BarChart barChart, @NonNull BarChart barChart2, @NonNull BarChart barChart3, @NonNull ImageView imageView, @NonNull TextView textView4, @NonNull ImageView imageView2, @NonNull TextView textView5, @NonNull ImageView imageView3, @NonNull TextView textView6, @NonNull ImageView imageView4, @NonNull TextView textView7, @NonNull TPRefreshLayout tPRefreshLayout, @NonNull ImageView imageView5, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView8, @NonNull TextView textView9, @NonNull Layer layer, @NonNull TPBlankView tPBlankView, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView10, @NonNull TextView textView11, @NonNull Barrier barrier, @NonNull TextView textView12, @NonNull TPLoadingIndicator tPLoadingIndicator2, @NonNull TPLoadingIndicator tPLoadingIndicator3, @NonNull TPLoadingIndicator tPLoadingIndicator4, @NonNull j jVar, @NonNull ConstraintLayout constraintLayout3, @NonNull ConstraintLayout constraintLayout4, @NonNull TPRefreshLayout tPRefreshLayout2, @NonNull ConstraintLayout constraintLayout5, @NonNull ConstraintLayout constraintLayout6, @NonNull ConstraintLayout constraintLayout7) {
        this.f51967a = constraintLayout;
        this.f51968b = constraintLayout2;
        this.f51969c = recyclerView;
        this.f51970d = textView;
        this.f51971e = textView2;
        this.f51972f = textView3;
        this.f51973g = barChart;
        this.f51974h = barChart2;
        this.f51975i = barChart3;
        this.f51976j = imageView;
        this.f51977k = textView4;
        this.f51978l = imageView2;
        this.f51979m = textView5;
        this.f51980n = imageView3;
        this.f51981o = textView6;
        this.f51982p = imageView4;
        this.f51983q = textView7;
        this.f51984r = tPRefreshLayout;
        this.f51985s = imageView5;
        this.f51986t = tPConstraintCardView;
        this.f51987u = textView8;
        this.f51988v = textView9;
        this.f51989w = layer;
        this.f51990x = tPBlankView;
        this.f51991y = tPLoadingIndicator;
        this.f51992z = tPConstraintCardView2;
        this.A = textView10;
        this.B = textView11;
        this.C = barrier;
        this.D = textView12;
        this.E = tPLoadingIndicator2;
        this.F = tPLoadingIndicator3;
        this.G = tPLoadingIndicator4;
        this.H = jVar;
        this.I = constraintLayout3;
        this.J = constraintLayout4;
        this.K = tPRefreshLayout2;
        this.L = constraintLayout5;
        this.M = constraintLayout6;
        this.P = constraintLayout7;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:64:0x0177, code lost:
        r1 = com.tplink.apps.feature.trafficusage.c.C0364c.top_bar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static u9.c a(@androidx.annotation.NonNull android.view.View r44) {
        /*
            r0 = r44
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.barchart_cl
            android.view.View r2 = t1.d.a(r0, r1)
            r5 = r2
            androidx.constraintlayout.widget.ConstraintLayout r5 = (androidx.constraintlayout.widget.ConstraintLayout) r5
            if (r5 == 0) goto L_0x01d5
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.client_list_rv
            android.view.View r2 = t1.d.a(r0, r1)
            r6 = r2
            androidx.recyclerview.widget.RecyclerView r6 = (androidx.recyclerview.widget.RecyclerView) r6
            if (r6 == 0) goto L_0x01d5
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.client_name_download_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r7 = r2
            android.widget.TextView r7 = (android.widget.TextView) r7
            if (r7 == 0) goto L_0x01d5
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.client_name_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r8 = r2
            android.widget.TextView r8 = (android.widget.TextView) r8
            if (r8 == 0) goto L_0x01d5
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.client_name_upload_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r9 = r2
            android.widget.TextView r9 = (android.widget.TextView) r9
            if (r9 == 0) goto L_0x01d5
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.client_usage_barchart
            android.view.View r2 = t1.d.a(r0, r1)
            r10 = r2
            com.tplink.apps.design.chart.BarChart r10 = (com.tplink.apps.design.chart.BarChart) r10
            if (r10 == 0) goto L_0x01d5
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.client_usage_barchart_download
            android.view.View r2 = t1.d.a(r0, r1)
            r11 = r2
            com.tplink.apps.design.chart.BarChart r11 = (com.tplink.apps.design.chart.BarChart) r11
            if (r11 == 0) goto L_0x01d5
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.client_usage_barchart_upload
            android.view.View r2 = t1.d.a(r0, r1)
            r12 = r2
            com.tplink.apps.design.chart.BarChart r12 = (com.tplink.apps.design.chart.BarChart) r12
            if (r12 == 0) goto L_0x01d5
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.client_usage_download_detail_iv
            android.view.View r2 = t1.d.a(r0, r1)
            r13 = r2
            android.widget.ImageView r13 = (android.widget.ImageView) r13
            if (r13 == 0) goto L_0x01d5
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.client_usage_download_detail_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r14 = r2
            android.widget.TextView r14 = (android.widget.TextView) r14
            if (r14 == 0) goto L_0x01d5
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.client_usage_download_iv
            android.view.View r2 = t1.d.a(r0, r1)
            r15 = r2
            android.widget.ImageView r15 = (android.widget.ImageView) r15
            if (r15 == 0) goto L_0x01d5
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.client_usage_download_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r16 = r2
            android.widget.TextView r16 = (android.widget.TextView) r16
            if (r16 == 0) goto L_0x01d5
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.client_usage_upload_detail_iv
            android.view.View r2 = t1.d.a(r0, r1)
            r17 = r2
            android.widget.ImageView r17 = (android.widget.ImageView) r17
            if (r17 == 0) goto L_0x01d5
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.client_usage_upload_detail_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r18 = r2
            android.widget.TextView r18 = (android.widget.TextView) r18
            if (r18 == 0) goto L_0x01d5
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.client_usage_upload_iv
            android.view.View r2 = t1.d.a(r0, r1)
            r19 = r2
            android.widget.ImageView r19 = (android.widget.ImageView) r19
            if (r19 == 0) goto L_0x01d5
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.client_usage_upload_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r20 = r2
            android.widget.TextView r20 = (android.widget.TextView) r20
            if (r20 == 0) goto L_0x01d5
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.detail_traffic_refresh_layout
            android.view.View r2 = t1.d.a(r0, r1)
            r21 = r2
            com.tplink.design.layout.TPRefreshLayout r21 = (com.tplink.design.layout.TPRefreshLayout) r21
            if (r21 == 0) goto L_0x01d5
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.enable_detial_tip_close_iv
            android.view.View r2 = t1.d.a(r0, r1)
            r22 = r2
            android.widget.ImageView r22 = (android.widget.ImageView) r22
            if (r22 == 0) goto L_0x01d5
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.enable_detial_tip_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r23 = r2
            com.tplink.design.card.TPConstraintCardView r23 = (com.tplink.design.card.TPConstraintCardView) r23
            if (r23 == 0) goto L_0x01d5
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.enable_detial_tip_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r24 = r2
            android.widget.TextView r24 = (android.widget.TextView) r24
            if (r24 == 0) goto L_0x01d5
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.filter_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r25 = r2
            android.widget.TextView r25 = (android.widget.TextView) r25
            if (r25 == 0) goto L_0x01d5
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.layer_total_traffic
            android.view.View r2 = t1.d.a(r0, r1)
            r26 = r2
            androidx.constraintlayout.helper.widget.Layer r26 = (androidx.constraintlayout.helper.widget.Layer) r26
            if (r26 == 0) goto L_0x01d5
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.list_empty_cl
            android.view.View r2 = t1.d.a(r0, r1)
            r27 = r2
            com.tplink.design.blank.TPBlankView r27 = (com.tplink.design.blank.TPBlankView) r27
            if (r27 == 0) goto L_0x01d5
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.ranking_loading
            android.view.View r2 = t1.d.a(r0, r1)
            r28 = r2
            com.tplink.design.indicator.TPLoadingIndicator r28 = (com.tplink.design.indicator.TPLoadingIndicator) r28
            if (r28 == 0) goto L_0x01d5
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.selected_app_category_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r29 = r2
            com.tplink.design.card.TPConstraintCardView r29 = (com.tplink.design.card.TPConstraintCardView) r29
            if (r29 == 0) goto L_0x01d5
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.selected_app_category_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r30 = r2
            android.widget.TextView r30 = (android.widget.TextView) r30
            if (r30 == 0) goto L_0x01d5
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.show_all_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r31 = r2
            android.widget.TextView r31 = (android.widget.TextView) r31
            if (r31 == 0) goto L_0x01d5
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.subtitle_barrier
            android.view.View r2 = t1.d.a(r0, r1)
            r32 = r2
            androidx.constraintlayout.widget.Barrier r32 = (androidx.constraintlayout.widget.Barrier) r32
            if (r32 == 0) goto L_0x01d5
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.subtitle_ranking
            android.view.View r2 = t1.d.a(r0, r1)
            r33 = r2
            android.widget.TextView r33 = (android.widget.TextView) r33
            if (r33 == 0) goto L_0x01d5
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.title_loading
            android.view.View r2 = t1.d.a(r0, r1)
            r34 = r2
            com.tplink.design.indicator.TPLoadingIndicator r34 = (com.tplink.design.indicator.TPLoadingIndicator) r34
            if (r34 == 0) goto L_0x01d5
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.title_loading_download
            android.view.View r2 = t1.d.a(r0, r1)
            r35 = r2
            com.tplink.design.indicator.TPLoadingIndicator r35 = (com.tplink.design.indicator.TPLoadingIndicator) r35
            if (r35 == 0) goto L_0x01d5
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.title_loading_upload
            android.view.View r2 = t1.d.a(r0, r1)
            r36 = r2
            com.tplink.design.indicator.TPLoadingIndicator r36 = (com.tplink.design.indicator.TPLoadingIndicator) r36
            if (r36 == 0) goto L_0x01d5
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.top_bar
            android.view.View r2 = t1.d.a(r0, r1)
            if (r2 == 0) goto L_0x01d5
            u9.j r37 = u9.j.a(r2)
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.traffic_content_cl
            android.view.View r2 = t1.d.a(r0, r1)
            r38 = r2
            androidx.constraintlayout.widget.ConstraintLayout r38 = (androidx.constraintlayout.widget.ConstraintLayout) r38
            if (r38 == 0) goto L_0x01d5
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.traffic_content_detail_cl
            android.view.View r2 = t1.d.a(r0, r1)
            r39 = r2
            androidx.constraintlayout.widget.ConstraintLayout r39 = (androidx.constraintlayout.widget.ConstraintLayout) r39
            if (r39 == 0) goto L_0x01d5
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.traffic_refresh_layout
            android.view.View r2 = t1.d.a(r0, r1)
            r40 = r2
            com.tplink.design.layout.TPRefreshLayout r40 = (com.tplink.design.layout.TPRefreshLayout) r40
            if (r40 == 0) goto L_0x01d5
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.usage_text_cl
            android.view.View r2 = t1.d.a(r0, r1)
            r41 = r2
            androidx.constraintlayout.widget.ConstraintLayout r41 = (androidx.constraintlayout.widget.ConstraintLayout) r41
            if (r41 == 0) goto L_0x01d5
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.usage_text_download_cl
            android.view.View r2 = t1.d.a(r0, r1)
            r42 = r2
            androidx.constraintlayout.widget.ConstraintLayout r42 = (androidx.constraintlayout.widget.ConstraintLayout) r42
            if (r42 == 0) goto L_0x01d5
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.usage_text_upload_cl
            android.view.View r2 = t1.d.a(r0, r1)
            r43 = r2
            androidx.constraintlayout.widget.ConstraintLayout r43 = (androidx.constraintlayout.widget.ConstraintLayout) r43
            if (r43 == 0) goto L_0x01d5
            u9.c r1 = new u9.c
            r3 = r1
            r4 = r0
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43)
            return r1
        L_0x01d5:
            android.content.res.Resources r0 = r44.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: u9.c.a(android.view.View):u9.c");
    }

    @NonNull
    public static c c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static c d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_gc_fragment_traffic_usage_client_info, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f51967a;
    }
}
