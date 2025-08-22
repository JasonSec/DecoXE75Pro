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
import t1.c;

public final class e implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52012a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ConstraintLayout f52013b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f52014c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f52015d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f52016e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final BarChart f52017f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f52018g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f52019h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ImageView f52020i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f52021j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ImageView f52022k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPConstraintCardView f52023l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f52024m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final Layer f52025n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPBlankView f52026o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPLoadingIndicator f52027p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TPLoadingIndicator f52028q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final Barrier f52029r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TextView f52030s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TPLoadingIndicator f52031t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final j f52032u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final ConstraintLayout f52033v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final TPRefreshLayout f52034w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final ConstraintLayout f52035x;

    private e(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView, @NonNull RecyclerView recyclerView, @NonNull TextView textView2, @NonNull BarChart barChart, @NonNull ImageView imageView, @NonNull TextView textView3, @NonNull ImageView imageView2, @NonNull TextView textView4, @NonNull ImageView imageView3, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView5, @NonNull Layer layer, @NonNull TPBlankView tPBlankView, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull TPLoadingIndicator tPLoadingIndicator2, @NonNull Barrier barrier, @NonNull TextView textView6, @NonNull TPLoadingIndicator tPLoadingIndicator3, @NonNull j jVar, @NonNull ConstraintLayout constraintLayout3, @NonNull TPRefreshLayout tPRefreshLayout, @NonNull ConstraintLayout constraintLayout4) {
        this.f52012a = constraintLayout;
        this.f52013b = constraintLayout2;
        this.f52014c = textView;
        this.f52015d = recyclerView;
        this.f52016e = textView2;
        this.f52017f = barChart;
        this.f52018g = imageView;
        this.f52019h = textView3;
        this.f52020i = imageView2;
        this.f52021j = textView4;
        this.f52022k = imageView3;
        this.f52023l = tPConstraintCardView;
        this.f52024m = textView5;
        this.f52025n = layer;
        this.f52026o = tPBlankView;
        this.f52027p = tPLoadingIndicator;
        this.f52028q = tPLoadingIndicator2;
        this.f52029r = barrier;
        this.f52030s = textView6;
        this.f52031t = tPLoadingIndicator3;
        this.f52032u = jVar;
        this.f52033v = constraintLayout3;
        this.f52034w = tPRefreshLayout;
        this.f52035x = constraintLayout4;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00db, code lost:
        r1 = com.tplink.apps.feature.trafficusage.c.C0364c.top_bar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static u9.e a(@androidx.annotation.NonNull android.view.View r28) {
        /*
            r0 = r28
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.barchart_cl
            android.view.View r2 = t1.d.a(r0, r1)
            r5 = r2
            androidx.constraintlayout.widget.ConstraintLayout r5 = (androidx.constraintlayout.widget.ConstraintLayout) r5
            if (r5 == 0) goto L_0x0115
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.btn_show_all
            android.view.View r2 = t1.d.a(r0, r1)
            r6 = r2
            android.widget.TextView r6 = (android.widget.TextView) r6
            if (r6 == 0) goto L_0x0115
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.client_list_rv
            android.view.View r2 = t1.d.a(r0, r1)
            r7 = r2
            androidx.recyclerview.widget.RecyclerView r7 = (androidx.recyclerview.widget.RecyclerView) r7
            if (r7 == 0) goto L_0x0115
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.client_name_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r8 = r2
            android.widget.TextView r8 = (android.widget.TextView) r8
            if (r8 == 0) goto L_0x0115
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.client_usage_barchart
            android.view.View r2 = t1.d.a(r0, r1)
            r9 = r2
            com.tplink.apps.design.chart.BarChart r9 = (com.tplink.apps.design.chart.BarChart) r9
            if (r9 == 0) goto L_0x0115
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.client_usage_download_iv
            android.view.View r2 = t1.d.a(r0, r1)
            r10 = r2
            android.widget.ImageView r10 = (android.widget.ImageView) r10
            if (r10 == 0) goto L_0x0115
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.client_usage_download_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r11 = r2
            android.widget.TextView r11 = (android.widget.TextView) r11
            if (r11 == 0) goto L_0x0115
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.client_usage_upload_iv
            android.view.View r2 = t1.d.a(r0, r1)
            r12 = r2
            android.widget.ImageView r12 = (android.widget.ImageView) r12
            if (r12 == 0) goto L_0x0115
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.client_usage_upload_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r13 = r2
            android.widget.TextView r13 = (android.widget.TextView) r13
            if (r13 == 0) goto L_0x0115
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.enable_detial_tip_close_iv
            android.view.View r2 = t1.d.a(r0, r1)
            r14 = r2
            android.widget.ImageView r14 = (android.widget.ImageView) r14
            if (r14 == 0) goto L_0x0115
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.enable_detial_tip_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r15 = r2
            com.tplink.design.card.TPConstraintCardView r15 = (com.tplink.design.card.TPConstraintCardView) r15
            if (r15 == 0) goto L_0x0115
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.enable_detial_tip_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r16 = r2
            android.widget.TextView r16 = (android.widget.TextView) r16
            if (r16 == 0) goto L_0x0115
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.layer_total_traffic
            android.view.View r2 = t1.d.a(r0, r1)
            r17 = r2
            androidx.constraintlayout.helper.widget.Layer r17 = (androidx.constraintlayout.helper.widget.Layer) r17
            if (r17 == 0) goto L_0x0115
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.list_empty_cl
            android.view.View r2 = t1.d.a(r0, r1)
            r18 = r2
            com.tplink.design.blank.TPBlankView r18 = (com.tplink.design.blank.TPBlankView) r18
            if (r18 == 0) goto L_0x0115
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.loading_indicator
            android.view.View r2 = t1.d.a(r0, r1)
            r19 = r2
            com.tplink.design.indicator.TPLoadingIndicator r19 = (com.tplink.design.indicator.TPLoadingIndicator) r19
            if (r19 == 0) goto L_0x0115
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.ranking_loading
            android.view.View r2 = t1.d.a(r0, r1)
            r20 = r2
            com.tplink.design.indicator.TPLoadingIndicator r20 = (com.tplink.design.indicator.TPLoadingIndicator) r20
            if (r20 == 0) goto L_0x0115
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.subtitle_barrier
            android.view.View r2 = t1.d.a(r0, r1)
            r21 = r2
            androidx.constraintlayout.widget.Barrier r21 = (androidx.constraintlayout.widget.Barrier) r21
            if (r21 == 0) goto L_0x0115
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.subtitle_ranking
            android.view.View r2 = t1.d.a(r0, r1)
            r22 = r2
            android.widget.TextView r22 = (android.widget.TextView) r22
            if (r22 == 0) goto L_0x0115
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.title_loading
            android.view.View r2 = t1.d.a(r0, r1)
            r23 = r2
            com.tplink.design.indicator.TPLoadingIndicator r23 = (com.tplink.design.indicator.TPLoadingIndicator) r23
            if (r23 == 0) goto L_0x0115
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.top_bar
            android.view.View r2 = t1.d.a(r0, r1)
            if (r2 == 0) goto L_0x0115
            u9.j r24 = u9.j.a(r2)
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.traffic_content_cl
            android.view.View r2 = t1.d.a(r0, r1)
            r25 = r2
            androidx.constraintlayout.widget.ConstraintLayout r25 = (androidx.constraintlayout.widget.ConstraintLayout) r25
            if (r25 == 0) goto L_0x0115
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.traffic_refresh_layout
            android.view.View r2 = t1.d.a(r0, r1)
            r26 = r2
            com.tplink.design.layout.TPRefreshLayout r26 = (com.tplink.design.layout.TPRefreshLayout) r26
            if (r26 == 0) goto L_0x0115
            int r1 = com.tplink.apps.feature.trafficusage.c.C0364c.usage_text_cl
            android.view.View r2 = t1.d.a(r0, r1)
            r27 = r2
            androidx.constraintlayout.widget.ConstraintLayout r27 = (androidx.constraintlayout.widget.ConstraintLayout) r27
            if (r27 == 0) goto L_0x0115
            u9.e r1 = new u9.e
            r3 = r1
            r4 = r0
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            return r1
        L_0x0115:
            android.content.res.Resources r0 = r28.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: u9.e.a(android.view.View):u9.e");
    }

    @NonNull
    public static e c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static e d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_gc_fragment_traffic_usage_info, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52012a;
    }
}
