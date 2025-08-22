package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.k;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.formatter.h;
import com.tplink.apps.architecture.lifecycle.a;
import com.tplink.apps.data.parentalcontrols.athome.model.i;
import com.tplink.apps.data.parentalcontrols.athome.model.l;
import com.tplink.apps.design.c;
import com.tplink.apps.design.chart.BarChart;
import com.tplink.apps.design.chart.f;
import com.tplink.apps.design.chart.j;
import com.tplink.apps.feature.parentalcontrols.athome.bean.g;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.text.TPTextView;
import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import g8.m0;
import g8.n0;
import java.io.File;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import pb.b;

public class q3 extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: o  reason: collision with root package name */
    protected static final int f35984o = 0;

    /* renamed from: p  reason: collision with root package name */
    protected static final int f35985p = 1;

    /* renamed from: a  reason: collision with root package name */
    protected boolean f35986a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f35987b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f35988c;

    /* renamed from: d  reason: collision with root package name */
    private final List<com.tplink.apps.data.parentalcontrols.athome.model.a> f35989d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    private final Map<String, Integer> f35990e = new HashMap();

    /* renamed from: f  reason: collision with root package name */
    protected final HashSet<String> f35991f = new HashSet<>();

    /* renamed from: g  reason: collision with root package name */
    private final HashSet<String> f35992g = new HashSet<>();

    /* renamed from: h  reason: collision with root package name */
    private final List<String> f35993h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    protected e f35994i;

    /* renamed from: j  reason: collision with root package name */
    protected final Map<String, List<Integer>> f35995j = new HashMap();

    /* renamed from: k  reason: collision with root package name */
    private final Map<String, g.a> f35996k = new HashMap();

    /* renamed from: l  reason: collision with root package name */
    private final a.e f35997l;

    /* renamed from: m  reason: collision with root package name */
    private com.tplink.apps.feature.parentalcontrols.athome.widget.chart.b f35998m = new com.tplink.apps.feature.parentalcontrols.athome.widget.chart.b();

    /* renamed from: n  reason: collision with root package name */
    private sb.c f35999n;

    class a extends h {
        a() {
        }

        public String h(float f10) {
            return f10 != 24.0f ? b7.b.w((int) (f10 * 60.0f)) : "";
        }
    }

    class b extends h {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ float f36001c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Context f36002d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ float f36003e;

        b(float f10, Context context, float f11) {
            this.f36001c = f10;
            this.f36002d = context;
            this.f36003e = f11;
        }

        public String h(float f10) {
            StringBuilder sb2;
            String str;
            if (f10 >= this.f36001c) {
                sb2 = new StringBuilder();
                str = "60";
            } else if (f10 >= this.f36003e) {
                sb2 = new StringBuilder();
                str = "30";
            } else {
                sb2 = new StringBuilder();
                str = "0";
            }
            sb2.append(str);
            sb2.append(this.f36002d.getString(c.k.smart_time_picker_min));
            return sb2.toString();
        }
    }

    protected static class c extends RecyclerView.a0 {
        public final m0 I;

        public c(m0 m0Var) {
            super(m0Var.getRoot());
            this.I = m0Var;
        }
    }

    protected static class d extends RecyclerView.a0 {
        public final n0 I;

        public d(n0 n0Var) {
            super(n0Var.getRoot());
            this.I = n0Var;
        }
    }

    public interface e {
        void a(View view);

        void b(View view);

        void c(View view);

        void d();
    }

    public q3(a.e eVar) {
        this.f35997l = eVar;
    }

    private void E(d dVar, List<Integer> list, Context context) {
        BarChart barChart = dVar.I.f47437f;
        if (list == null) {
            list = new ArrayList<>(Collections.nCopies(24, 0));
        }
        int R = b7.b.R(new Timestamp(System.currentTimeMillis()));
        n(list, R);
        z(context, barChart.getAxisLeft(), list);
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            int intValue = list.get(i10).intValue();
            if (i10 > R && intValue != 0) {
                intValue = 0;
            }
            arrayList.add(new BarEntry(((float) i10) + 0.5f, (float) intValue));
        }
        com.github.mikephil.charting.data.b bVar = new com.github.mikephil.charting.data.b(arrayList, TerminalMeta.ANDROID);
        bVar.a2(0);
        f.c(context, bVar, c.i.Widget_MP_BarDataSet_OverAverage, this.f35997l);
        com.github.mikephil.charting.data.a aVar = new com.github.mikephil.charting.data.a(bVar);
        aVar.J(false);
        f.e(context, aVar, c.i.Widget_MP_BarData);
        aVar.K(true);
        aVar.T(0.7f);
        this.f35998m.l(arrayList);
        this.f35998m.i(context, barChart);
        barChart.setData(aVar);
        barChart.invalidate();
    }

    private void j(d dVar, Context context) {
        androidx.constraintlayout.widget.c cVar;
        TPIndeterminateProgressButton tPIndeterminateProgressButton;
        if (dVar.I.f47436e.getVisibility() == 0 && dVar.I.f47444m.getVisibility() == 0) {
            cVar = new androidx.constraintlayout.widget.c();
            cVar.H(dVar.I.f47441j);
            cVar.K(dVar.I.f47436e.getId(), 3, dVar.I.f47447p.getId(), 4);
            cVar.L(dVar.I.f47436e.getId(), 4, dVar.I.f47444m.getId(), 3, 0);
            int id2 = dVar.I.f47436e.getId();
            int id3 = dVar.I.f47441j.getId();
            Resources resources = context.getResources();
            int i10 = b.f.tpds_all_dp_16;
            cVar.L(id2, 7, id3, 7, (int) resources.getDimension(i10));
            androidx.constraintlayout.widget.c cVar2 = cVar;
            cVar2.L(dVar.I.f47436e.getId(), 6, dVar.I.f47441j.getId(), 6, (int) context.getResources().getDimension(i10));
            cVar2.L(dVar.I.f47444m.getId(), 6, dVar.I.f47436e.getId(), 6, 0);
            cVar.K(dVar.I.f47444m.getId(), 3, dVar.I.f47436e.getId(), 4);
            cVar.L(dVar.I.f47444m.getId(), 7, dVar.I.f47436e.getId(), 7, 0);
        } else {
            if (dVar.I.f47436e.getVisibility() == 0 && dVar.I.f47444m.getVisibility() == 8) {
                cVar = new androidx.constraintlayout.widget.c();
                cVar.H(dVar.I.f47441j);
                cVar.F(dVar.I.f47436e.getId(), 4);
                int id4 = dVar.I.f47436e.getId();
                int id5 = dVar.I.f47441j.getId();
                Resources resources2 = context.getResources();
                int i11 = b.f.tpds_all_dp_16;
                androidx.constraintlayout.widget.c cVar3 = cVar;
                cVar3.L(id4, 7, id5, 7, (int) resources2.getDimension(i11));
                cVar3.L(dVar.I.f47436e.getId(), 6, dVar.I.f47441j.getId(), 6, (int) context.getResources().getDimension(i11));
                cVar.K(dVar.I.f47436e.getId(), 3, dVar.I.f47447p.getId(), 4);
                tPIndeterminateProgressButton = dVar.I.f47444m;
            } else if (dVar.I.f47436e.getVisibility() == 8 && dVar.I.f47444m.getVisibility() == 0) {
                cVar = new androidx.constraintlayout.widget.c();
                cVar.H(dVar.I.f47441j);
                cVar.F(dVar.I.f47444m.getId(), 4);
                int id6 = dVar.I.f47444m.getId();
                int id7 = dVar.I.f47441j.getId();
                Resources resources3 = context.getResources();
                int i12 = b.f.tpds_all_dp_16;
                cVar.L(id6, 7, id7, 7, (int) resources3.getDimension(i12));
                cVar.L(dVar.I.f47444m.getId(), 6, dVar.I.f47441j.getId(), 6, (int) context.getResources().getDimension(i12));
                cVar.K(dVar.I.f47444m.getId(), 3, dVar.I.f47447p.getId(), 4);
                tPIndeterminateProgressButton = dVar.I.f47436e;
            } else {
                return;
            }
            cVar.E(tPIndeterminateProgressButton.getId());
        }
        cVar.r(dVar.I.f47441j);
    }

    private void n(List<Integer> list, int i10) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (list.get(i11).intValue() < 0 || i11 > i10) {
                list.set(i11, 0);
            }
        }
    }

    private boolean p(List<Integer> list) {
        if (list != null && !list.isEmpty()) {
            for (Integer intValue : list) {
                if (intValue.intValue() > 0) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean q(com.tplink.apps.data.parentalcontrols.athome.model.a aVar) {
        if (aVar == null) {
            return false;
        }
        com.tplink.apps.data.parentalcontrols.athome.model.d L = aVar.L();
        l i02 = aVar.i0();
        i V = aVar.V();
        return ((L == null || L.l() == null || !L.l().booleanValue()) && (i02 == null || i02.o() == null || !i02.o().booleanValue()) && (V == null || V.o() == null || !V.o().booleanValue())) ? false : true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(View view) {
        if (this.f35999n == null) {
            this.f35999n = new sb.c();
        }
        if (!this.f35999n.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/adapter/ParentalControlAviraAdapter", "lambda$onBindViewHolder$1", new Object[]{view}))) {
            this.f35994i.a(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(View view) {
        if (this.f35999n == null) {
            this.f35999n = new sb.c();
        }
        if (!this.f35999n.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/adapter/ParentalControlAviraAdapter", "lambda$onBindViewHolder$2", new Object[]{view}))) {
            this.f35994i.b(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u(d dVar, View view) {
        if (this.f35999n == null) {
            this.f35999n = new sb.c();
        }
        if (!this.f35999n.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/adapter/ParentalControlAviraAdapter", "lambda$onBindViewHolder$3", new Object[]{view}))) {
            dVar.I.f47444m.O();
            this.f35994i.c(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v(View view) {
        if (this.f35999n == null) {
            this.f35999n = new sb.c();
        }
        if (!this.f35999n.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/adapter/ParentalControlAviraAdapter", "lambda$onBindViewHolder$4", new Object[]{view}))) {
            this.f35994i.d();
        }
    }

    private void w(Context context, d dVar, g.a aVar) {
        k<Drawable> K;
        if (aVar != null) {
            if (!TextUtils.isEmpty(aVar.b())) {
                K = com.bumptech.glide.c.E(context).e(Base64.decode(aVar.b(), 2));
            } else if (!TextUtils.isEmpty(aVar.c())) {
                K = com.bumptech.glide.c.E(context).f(new File(aVar.c()));
            } else if (!TextUtils.isEmpty(aVar.a())) {
                K = com.bumptech.glide.c.E(context).p(Integer.valueOf(com.tplink.apps.feature.parentalcontrols.athome.utils.a.i(aVar.a())));
            }
            int i10 = c.g.ic_avatar_default;
            ((k) ((k) ((k) ((k) K.B0(i10)).z(i10)).z0(com.tplink.libtputility.platform.a.b(context, 48.0f))).k()).u1(dVar.I.f47434c);
        }
        K = com.bumptech.glide.c.E(context).p(Integer.valueOf(com.tplink.apps.feature.parentalcontrols.athome.utils.a.i("default")));
        int i102 = c.g.ic_avatar_default;
        ((k) ((k) ((k) ((k) K.B0(i102)).z(i102)).z0(com.tplink.libtputility.platform.a.b(context, 48.0f))).k()).u1(dVar.I.f47434c);
    }

    private void x(Context context, boolean z10, TPTextView tPTextView) {
        tPTextView.setTextColor(e.a.a(context, z10 ? c.b.parent_control_blocked_text_color : b.e.tpds_text_color_secondary));
        tPTextView.setBackground(e.a.b(context, z10 ? c.C0330c.shape_rect_rounded_color_on_background_orange_16 : c.C0330c.shape_rect_rounded_color_on_background_alpha_10));
        tPTextView.setTextColorResourceHighContrast(z10 ? ColorStateList.valueOf(ContextCompat.getColor(context, e7.c.c(context, b.c.colorSecondaryVariant))) : e.a.a(context, b.e.tpds_text_color_secondary));
    }

    private void z(Context context, YAxis yAxis, List<Integer> list) {
        float f10;
        yAxis.r0(3, true);
        float f11 = 1.0f;
        yAxis.c0(1.0f);
        if (!p(list)) {
            f11 = 60.0f;
            yAxis.c0(60.0f);
            f10 = 30.0f;
        } else {
            f10 = 0.5f;
        }
        yAxis.u0(new b(f11, context, f10));
    }

    public void A(com.tplink.apps.data.parentalcontrols.athome.model.f fVar) {
        if (fVar == null || fVar.d() == null || fVar.d().isEmpty()) {
            this.f35995j.clear();
        } else {
            for (com.tplink.apps.data.parentalcontrols.athome.model.k next : fVar.d()) {
                this.f35995j.put(next.f(), next.e());
            }
        }
        notifyDataSetChanged();
    }

    public void B(e eVar) {
        this.f35994i = eVar;
    }

    public void C(Set<String> set) {
        this.f35991f.clear();
        this.f35991f.addAll(set);
        notifyDataSetChanged();
    }

    public void D(Set<String> set) {
        this.f35992g.clear();
        this.f35992g.addAll(set);
        notifyDataSetChanged();
    }

    public int getItemCount() {
        if (this.f35989d.isEmpty()) {
            return 1;
        }
        return this.f35989d.size();
    }

    public int getItemViewType(int i10) {
        return this.f35989d.isEmpty() ^ true ? 1 : 0;
    }

    /* access modifiers changed from: protected */
    public SpannableStringBuilder k(Context context, int i10, int i11) {
        return com.tplink.apps.extensions.spannable.a.H().y(context, context.getString(i10), i11, e7.c.c(context, b.c.colorPrimary), true);
    }

    /* access modifiers changed from: protected */
    public String l(Context context, int i10, int i11) {
        int i12;
        if (i10 >= 1440) {
            i12 = c.h.parent_control_insights_no_limit_for_today;
        } else if (i11 < i10) {
            return b7.b.b0(context, i10);
        } else {
            i12 = c.h.parent_control_insights_block_for_today;
        }
        return context.getString(i12);
    }

    /* access modifiers changed from: protected */
    public String m(Context context, int i10, int i11) {
        int i12;
        if (i10 >= 1440) {
            i12 = c.h.parent_control_insights_no_limit_for_today;
        } else if (i11 >= i10) {
            i12 = c.h.parent_control_insights_block_for_today;
        } else {
            return context.getString(c.h.mp_hs_parent_control_today_limit, new Object[]{b7.b.c0(context, i10)});
        }
        return context.getString(i12);
    }

    /* access modifiers changed from: protected */
    public void o(d dVar, List<Integer> list, Context context) {
        BarChart barChart = dVar.I.f47437f;
        barChart.getLegend().g(false);
        barChart.setTouchEnabled(true);
        barChart.setDragEnabled(true);
        barChart.setScaleEnabled(false);
        barChart.getDescription().g(false);
        barChart.setViewPortOffsets(com.tplink.apps.design.chart.g.e(100.0f), com.tplink.apps.design.chart.g.e(50.0f), com.tplink.apps.design.chart.g.e(50.0f), com.tplink.apps.design.chart.g.e(55.0f));
        YAxis axisLeft = barChart.getAxisLeft();
        axisLeft.P0(0.1f);
        axisLeft.h0(true);
        axisLeft.e0(0.0f);
        axisLeft.g0(false);
        int i10 = c.b.parental_control_barchart_text_color;
        axisLeft.h(ContextCompat.getColor(context, i10));
        int i11 = c.b.parental_control_barchart_y_grid_color;
        axisLeft.n0(ContextCompat.getColor(context, i11));
        axisLeft.l0(1.0f);
        YAxis axisRight = barChart.getAxisRight();
        axisRight.h0(false);
        axisRight.e0(0.0f);
        axisRight.g(false);
        XAxis xAxis = barChart.getXAxis();
        xAxis.A0(XAxis.XAxisPosition.BOTTOM);
        xAxis.r(com.tplink.apps.design.chart.g.e(4.0f), com.tplink.apps.design.chart.g.e(4.0f), 0.0f);
        xAxis.p0(1.0f);
        xAxis.l0(50.0f);
        xAxis.m0(true);
        xAxis.a0(1.0f);
        xAxis.r0(5, true);
        xAxis.h(ContextCompat.getColor(context, i10));
        xAxis.n0(ContextCompat.getColor(context, c.b.parental_control_barchart_x_grid_color));
        xAxis.Y(ContextCompat.getColor(context, i11));
        xAxis.u0(new a());
        barChart.clearAnimation();
        j jVar = new j(barChart, barChart.getAnimator(), barChart.getViewPortHandler());
        jVar.r(com.github.mikephil.charting.utils.k.e(2.0f));
        barChart.setRenderer(jVar);
        E(dVar, list, context);
    }

    /* JADX WARNING: Removed duplicated region for block: B:104:0x0384  */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x03f1  */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x0467  */
    /* JADX WARNING: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x018b  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x018d  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x019a  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x019c  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x01a6  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x01b7  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x01e5  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x01ed  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0204  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0207  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x021a  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x021d  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0228  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x024b  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x025d  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x027b  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x0298  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onBindViewHolder(@androidx.annotation.NonNull androidx.recyclerview.widget.RecyclerView.a0 r20, int r21) {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            boolean r2 = r1 instanceof com.tplink.apps.feature.parentalcontrols.athome.adapter.q3.d
            if (r2 == 0) goto L_0x046b
            com.tplink.apps.feature.parentalcontrols.athome.adapter.q3$d r1 = (com.tplink.apps.feature.parentalcontrols.athome.adapter.q3.d) r1
            g8.n0 r2 = r1.I
            com.tplink.design.card.TPConstraintCardView r2 = r2.getRoot()
            android.content.Context r2 = r2.getContext()
            java.util.List<com.tplink.apps.data.parentalcontrols.athome.model.a> r3 = r0.f35989d
            r4 = r21
            java.lang.Object r3 = r3.get(r4)
            com.tplink.apps.data.parentalcontrols.athome.model.a r3 = (com.tplink.apps.data.parentalcontrols.athome.model.a) r3
            g8.n0 r4 = r1.I
            android.widget.ImageView r4 = r4.f47445n
            java.util.List<java.lang.String> r5 = r0.f35993h
            java.lang.String r6 = r3.g0()
            boolean r5 = r5.contains(r6)
            r6 = 8
            r7 = 0
            if (r5 == 0) goto L_0x0033
            r5 = r7
            goto L_0x0034
        L_0x0033:
            r5 = r6
        L_0x0034:
            r4.setVisibility(r5)
            boolean r4 = r0.f35986a
            if (r4 == 0) goto L_0x007d
            g8.n0 r4 = r1.I
            android.widget.TextView r4 = r4.f47448q
            r4.setVisibility(r6)
            g8.n0 r4 = r1.I
            com.tplink.apps.design.chart.BarChart r4 = r4.f47437f
            r4.setVisibility(r7)
            java.util.Map<java.lang.String, java.util.List<java.lang.Integer>> r4 = r0.f35995j
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L_0x006a
            java.util.Map<java.lang.String, java.util.List<java.lang.Integer>> r4 = r0.f35995j
            java.lang.String r5 = r3.g0()
            boolean r4 = r4.containsKey(r5)
            if (r4 == 0) goto L_0x006a
            java.util.Map<java.lang.String, java.util.List<java.lang.Integer>> r4 = r0.f35995j
            java.lang.String r5 = r3.g0()
            java.lang.Object r4 = r4.get(r5)
            java.util.List r4 = (java.util.List) r4
            goto L_0x0079
        L_0x006a:
            java.util.ArrayList r4 = new java.util.ArrayList
            r5 = 24
            java.lang.Integer r8 = java.lang.Integer.valueOf(r7)
            java.util.List r5 = java.util.Collections.nCopies(r5, r8)
            r4.<init>(r5)
        L_0x0079:
            r0.o(r1, r4, r2)
            goto L_0x008b
        L_0x007d:
            g8.n0 r4 = r1.I
            android.widget.TextView r4 = r4.f47448q
            r4.setVisibility(r7)
            g8.n0 r4 = r1.I
            com.tplink.apps.design.chart.BarChart r4 = r4.f47437f
            r4.setVisibility(r6)
        L_0x008b:
            java.util.Map<java.lang.String, com.tplink.apps.feature.parentalcontrols.athome.bean.g$a> r4 = r0.f35996k
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L_0x00a2
            java.util.Map<java.lang.String, com.tplink.apps.feature.parentalcontrols.athome.bean.g$a> r4 = r0.f35996k
            java.lang.String r5 = r3.g0()
            java.lang.Object r4 = r4.get(r5)
            com.tplink.apps.feature.parentalcontrols.athome.bean.g$a r4 = (com.tplink.apps.feature.parentalcontrols.athome.bean.g.a) r4
            r0.w(r2, r1, r4)
        L_0x00a2:
            g8.n0 r4 = r1.I
            android.widget.TextView r4 = r4.f47440i
            java.lang.String r5 = r3.getName()
            r4.setText(r5)
            java.util.Map<java.lang.String, java.lang.Integer> r4 = r0.f35990e
            java.lang.String r5 = r3.g0()
            java.lang.Object r4 = r4.get(r5)
            java.lang.Integer r4 = (java.lang.Integer) r4
            boolean r5 = r3.U()
            r8 = 1
            if (r5 != 0) goto L_0x00c9
            int r5 = r3.u0()
            if (r5 > 0) goto L_0x00c7
            goto L_0x00c9
        L_0x00c7:
            r5 = r7
            goto L_0x00ca
        L_0x00c9:
            r5 = r8
        L_0x00ca:
            g8.n0 r9 = r1.I
            com.tplink.design.text.TPTextView r9 = r9.f47447p
            r0.x(r2, r5, r9)
            if (r5 == 0) goto L_0x00e6
            g8.n0 r4 = r1.I
            com.tplink.design.text.TPTextView r4 = r4.f47447p
            int r5 = com.tplink.apps.feature.parentalcontrols.athome.c.h.family_care_owner_blocked
            r4.setText(r5)
            g8.n0 r4 = r1.I
            android.widget.ImageView r4 = r4.f47446o
            int r5 = com.tplink.apps.feature.parentalcontrols.athome.c.C0330c.svg_network_blocked
        L_0x00e2:
            r4.setImageResource(r5)
            goto L_0x0146
        L_0x00e6:
            java.util.List r5 = r3.P()
            if (r5 == 0) goto L_0x0136
            java.util.List r5 = r3.P()
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L_0x0136
            if (r4 == 0) goto L_0x0136
            int r5 = r4.intValue()
            if (r5 != 0) goto L_0x00ff
            goto L_0x0136
        L_0x00ff:
            g8.n0 r5 = r1.I
            android.widget.ImageView r5 = r5.f47446o
            int r9 = com.tplink.apps.feature.parentalcontrols.athome.c.C0330c.svg_network_online
            r5.setImageResource(r9)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r8)
            boolean r5 = r4.equals(r5)
            if (r5 == 0) goto L_0x011c
            g8.n0 r4 = r1.I
            com.tplink.design.text.TPTextView r4 = r4.f47447p
            int r5 = com.tplink.apps.feature.parentalcontrols.athome.c.h.family_care_insight_device_online
            r4.setText(r5)
            goto L_0x0146
        L_0x011c:
            g8.n0 r5 = r1.I
            com.tplink.design.text.TPTextView r9 = r5.f47447p
            com.tplink.design.card.TPConstraintCardView r5 = r5.getRoot()
            android.content.Context r5 = r5.getContext()
            int r10 = com.tplink.apps.feature.parentalcontrols.athome.c.h.family_care_insight_devices_online
            java.lang.Object[] r11 = new java.lang.Object[r8]
            r11[r7] = r4
            java.lang.String r4 = r5.getString(r10, r11)
            r9.setText(r4)
            goto L_0x0146
        L_0x0136:
            g8.n0 r4 = r1.I
            com.tplink.design.text.TPTextView r4 = r4.f47447p
            int r5 = com.tplink.apps.design.c.k.common_offline
            r4.setText(r5)
            g8.n0 r4 = r1.I
            android.widget.ImageView r4 = r4.f47446o
            int r5 = com.tplink.apps.feature.parentalcontrols.athome.c.C0330c.svg_network_offline
            goto L_0x00e2
        L_0x0146:
            g8.n0 r4 = r1.I
            androidx.constraintlayout.helper.widget.Layer r4 = r4.f47443l
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r9 = r3.getName()
            r5.append(r9)
            java.lang.String r9 = ", "
            r5.append(r9)
            g8.n0 r10 = r1.I
            com.tplink.design.text.TPTextView r10 = r10.f47447p
            java.lang.CharSequence r10 = r10.getText()
            r5.append(r10)
            java.lang.String r5 = r5.toString()
            r4.setContentDescription(r5)
            g8.n0 r4 = r1.I
            androidx.constraintlayout.helper.widget.Layer r4 = r4.f47443l
            com.tplink.design.util.accessibility.d r4 = com.tplink.design.util.accessibility.g.g(r4)
            com.tplink.apps.feature.parentalcontrols.athome.adapter.l3 r5 = new com.tplink.apps.feature.parentalcontrols.athome.adapter.l3
            r5.<init>(r1)
            com.tplink.design.util.accessibility.d r4 = r4.h(r5)
            r4.g()
            boolean r4 = r0.f35987b
            if (r4 == 0) goto L_0x018d
            boolean r4 = r0.q(r3)
            if (r4 == 0) goto L_0x018d
            r4 = r8
            goto L_0x018e
        L_0x018d:
            r4 = r7
        L_0x018e:
            g8.n0 r5 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r5 = r5.f47436e
            if (r4 == 0) goto L_0x019c
            int r10 = r3.u0()
            if (r10 > 0) goto L_0x019c
            r10 = r6
            goto L_0x019d
        L_0x019c:
            r10 = r7
        L_0x019d:
            r5.setVisibility(r10)
            boolean r5 = r3.U()
            if (r5 == 0) goto L_0x01b7
            g8.n0 r5 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r10 = r5.f47436e
            com.tplink.design.card.TPConstraintCardView r5 = r5.getRoot()
            android.content.Context r5 = r5.getContext()
            int r11 = com.tplink.apps.design.c.k.common_allow
            int r12 = com.tplink.apps.feature.parentalcontrols.athome.c.C0330c.svg_allow
            goto L_0x01c7
        L_0x01b7:
            g8.n0 r5 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r10 = r5.f47436e
            com.tplink.design.card.TPConstraintCardView r5 = r5.getRoot()
            android.content.Context r5 = r5.getContext()
            int r11 = com.tplink.apps.design.c.k.common_block
            int r12 = com.tplink.apps.feature.parentalcontrols.athome.c.C0330c.svg_block
        L_0x01c7:
            android.text.SpannableStringBuilder r5 = r0.k(r5, r11, r12)
            r10.setDefaultText((java.lang.CharSequence) r5)
            g8.n0 r5 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r5 = r5.f47436e
            java.lang.String r10 = r2.getString(r11)
            r5.setContentDescription(r10)
            java.util.HashSet<java.lang.String> r5 = r0.f35991f
            java.lang.String r10 = r3.g0()
            boolean r5 = r5.contains(r10)
            if (r5 == 0) goto L_0x01ed
            g8.n0 r5 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r5 = r5.f47436e
            r5.setInProgress(r8)
            goto L_0x01f4
        L_0x01ed:
            g8.n0 r5 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r5 = r5.f47436e
            r5.O()
        L_0x01f4:
            g8.n0 r5 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r10 = r5.f47444m
            com.tplink.design.card.TPConstraintCardView r5 = r5.getRoot()
            android.content.Context r5 = r5.getContext()
            boolean r11 = r0.f35988c
            if (r11 == 0) goto L_0x0207
            int r11 = com.tplink.apps.design.c.k.common_adjust
            goto L_0x0209
        L_0x0207:
            int r11 = com.tplink.apps.feature.parentalcontrols.athome.c.h.family_care_owner_reward
        L_0x0209:
            int r12 = com.tplink.apps.feature.parentalcontrols.athome.c.C0330c.svg_adjust_time
            android.text.SpannableStringBuilder r5 = r0.k(r5, r11, r12)
            r10.setDefaultText((java.lang.CharSequence) r5)
            g8.n0 r5 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r5 = r5.f47444m
            boolean r10 = r0.f35988c
            if (r10 == 0) goto L_0x021d
            int r10 = com.tplink.apps.design.c.k.common_adjust
            goto L_0x021f
        L_0x021d:
            int r10 = com.tplink.apps.feature.parentalcontrols.athome.c.h.family_care_owner_reward
        L_0x021f:
            java.lang.String r10 = r2.getString(r10)
            r5.setContentDescription(r10)
            if (r4 == 0) goto L_0x024b
            g8.n0 r4 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r4 = r4.f47444m
            r4.setVisibility(r7)
            java.util.HashSet<java.lang.String> r4 = r0.f35992g
            java.lang.String r5 = r3.g0()
            boolean r4 = r4.contains(r5)
            if (r4 == 0) goto L_0x0243
            g8.n0 r4 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r4 = r4.f47444m
            r4.setInProgress(r8)
            goto L_0x0252
        L_0x0243:
            g8.n0 r4 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r4 = r4.f47444m
            r4.O()
            goto L_0x0252
        L_0x024b:
            g8.n0 r4 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r4 = r4.f47444m
            r4.setVisibility(r6)
        L_0x0252:
            g8.n0 r4 = r1.I
            android.widget.TextView r4 = r4.f47448q
            int r4 = r4.getVisibility()
            r5 = 2
            if (r4 != 0) goto L_0x027b
            int[] r4 = new int[r5]
            g8.n0 r10 = r1.I
            android.widget.TextView r10 = r10.f47449r
            int r10 = r10.getId()
            r4[r7] = r10
            g8.n0 r10 = r1.I
            android.widget.TextView r10 = r10.f47448q
            int r10 = r10.getId()
            r4[r8] = r10
            g8.n0 r10 = r1.I
            androidx.constraintlayout.helper.widget.Layer r10 = r10.f47442k
            r10.setReferencedIds(r4)
            goto L_0x028e
        L_0x027b:
            int[] r4 = new int[r8]
            g8.n0 r10 = r1.I
            android.widget.TextView r10 = r10.f47449r
            int r10 = r10.getId()
            r4[r7] = r10
            g8.n0 r10 = r1.I
            androidx.constraintlayout.helper.widget.Layer r10 = r10.f47442k
            r10.setReferencedIds(r4)
        L_0x028e:
            boolean r4 = r0.f35987b
            if (r4 == 0) goto L_0x0384
            boolean r4 = r3.H0()
            if (r4 == 0) goto L_0x0384
            java.lang.Integer r4 = r3.s0()
            if (r4 != 0) goto L_0x02a0
            r4 = r7
            goto L_0x02a8
        L_0x02a0:
            java.lang.Integer r4 = r3.s0()
            int r4 = r4.intValue()
        L_0x02a8:
            r10 = 100
            if (r4 > 0) goto L_0x02ae
            r4 = r7
            goto L_0x02c1
        L_0x02ae:
            java.lang.Integer r11 = r3.t0()
            if (r11 != 0) goto L_0x02b6
            r11 = r7
            goto L_0x02be
        L_0x02b6:
            java.lang.Integer r11 = r3.t0()
            int r11 = r11.intValue()
        L_0x02be:
            int r11 = r11 * r10
            int r10 = r11 / r4
        L_0x02c1:
            g8.n0 r11 = r1.I
            android.widget.ProgressBar r11 = r11.f47450s
            r11.setVisibility(r7)
            g8.n0 r11 = r1.I
            android.widget.ProgressBar r11 = r11.f47450s
            r11.setProgress(r10)
            int r10 = r3.v0()
            java.lang.String r10 = r0.l(r2, r4, r10)
            int r11 = com.tplink.apps.feature.parentalcontrols.athome.c.h.parent_control_insights_limit_time_used
            java.lang.Object[] r12 = new java.lang.Object[r8]
            r12[r7] = r10
            java.lang.String r10 = r2.getString(r11, r12)
            int r11 = r3.v0()
            java.lang.String r11 = b7.b.b0(r2, r11)
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r12.append(r11)
            java.lang.String r11 = " %s"
            r12.append(r11)
            java.lang.String r14 = r12.toString()
            com.tplink.apps.extensions.spannable.a r13 = com.tplink.apps.extensions.spannable.a.H()
            java.lang.String r16 = "sans-serif-body"
            r17 = 16
            int r11 = pb.b.e.tpds_color_text_color_secondary
            int r18 = androidx.core.content.ContextCompat.getColor(r2, r11)
            r15 = r10
            android.text.SpannableString r11 = r13.u(r14, r15, r16, r17, r18)
            java.lang.Integer r12 = r3.t0()
            if (r12 != 0) goto L_0x0315
            r12 = r7
            goto L_0x031d
        L_0x0315:
            java.lang.Integer r12 = r3.t0()
            int r12 = r12.intValue()
        L_0x031d:
            java.lang.String r12 = b7.b.c0(r2, r12)
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            int r14 = com.tplink.apps.feature.parentalcontrols.athome.c.h.parent_control_insights_traffic_hours
            java.lang.String r14 = r2.getString(r14)
            r13.append(r14)
            r13.append(r9)
            r13.append(r12)
            r13.append(r9)
            r13.append(r10)
            java.lang.String r9 = r13.toString()
            g8.n0 r10 = r1.I
            android.widget.TextView r10 = r10.f47448q
            int r10 = r10.getVisibility()
            if (r10 != r6) goto L_0x0375
            java.lang.String[] r5 = new java.lang.String[r5]
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r12)
            java.lang.String r9 = " "
            r6.append(r9)
            int r9 = com.tplink.apps.feature.parentalcontrols.athome.c.h.parent_control_insights_used
            java.lang.String r9 = r2.getString(r9)
            r6.append(r9)
            java.lang.String r6 = r6.toString()
            r5[r7] = r6
            int r6 = r3.v0()
            java.lang.String r4 = r0.m(r2, r4, r6)
            r5[r8] = r4
            java.lang.String r9 = com.tplink.design.util.accessibility.g.s(r5)
        L_0x0375:
            g8.n0 r4 = r1.I
            androidx.constraintlayout.helper.widget.Layer r4 = r4.f47442k
            r4.setContentDescription(r9)
            g8.n0 r4 = r1.I
            android.widget.TextView r4 = r4.f47449r
            r4.setText(r11)
            goto L_0x03ed
        L_0x0384:
            g8.n0 r4 = r1.I
            android.widget.ProgressBar r4 = r4.f47450s
            r4.setVisibility(r6)
            java.lang.Integer r4 = r3.t0()
            if (r4 != 0) goto L_0x0393
            r4 = r7
            goto L_0x039b
        L_0x0393:
            java.lang.Integer r4 = r3.t0()
            int r4 = r4.intValue()
        L_0x039b:
            java.lang.String r4 = b7.b.c0(r2, r4)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            int r10 = com.tplink.apps.feature.parentalcontrols.athome.c.h.parent_control_insights_traffic_hours
            java.lang.String r10 = r2.getString(r10)
            r6.append(r10)
            r6.append(r9)
            r6.append(r4)
            r6.append(r9)
            java.lang.String r4 = ""
            r6.append(r4)
            java.lang.String r6 = r6.toString()
            g8.n0 r9 = r1.I
            androidx.constraintlayout.helper.widget.Layer r9 = r9.f47442k
            r9.setContentDescription(r6)
            g8.n0 r6 = r1.I
            android.widget.TextView r6 = r6.f47449r
            java.lang.Object[] r5 = new java.lang.Object[r5]
            java.lang.Integer r9 = r3.t0()
            if (r9 != 0) goto L_0x03d4
            r9 = r7
            goto L_0x03dc
        L_0x03d4:
            java.lang.Integer r9 = r3.t0()
            int r9 = r9.intValue()
        L_0x03dc:
            java.lang.String r9 = b7.b.b0(r2, r9)
            r5[r7] = r9
            r5[r8] = r4
            java.lang.String r4 = "%s %s"
            java.lang.String r4 = java.lang.String.format(r4, r5)
            r6.setText(r4)
        L_0x03ed:
            com.tplink.apps.feature.parentalcontrols.athome.adapter.q3$e r4 = r0.f35994i
            if (r4 == 0) goto L_0x0461
            g8.n0 r4 = r1.I
            com.tplink.design.card.TPConstraintCardView r4 = r4.getRoot()
            r4.setTag(r3)
            g8.n0 r4 = r1.I
            com.tplink.design.card.TPConstraintCardView r4 = r4.getRoot()
            com.tplink.apps.feature.parentalcontrols.athome.adapter.m3 r5 = new com.tplink.apps.feature.parentalcontrols.athome.adapter.m3
            r5.<init>(r0)
            r4.setOnClickListener(r5)
            g8.n0 r4 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r4 = r4.f47436e
            boolean r5 = r3.K()
            r4.setEnabled(r5)
            g8.n0 r4 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r4 = r4.f47444m
            boolean r5 = r3.K()
            r4.setEnabled(r5)
            boolean r4 = r3.K()
            if (r4 == 0) goto L_0x0456
            g8.n0 r4 = r1.I
            com.tplink.design.card.TPConstraintCardView r4 = r4.getRoot()
            r5 = 1065353216(0x3f800000, float:1.0)
            r4.setAlpha(r5)
            g8.n0 r4 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r4 = r4.f47436e
            r4.setTag(r3)
            g8.n0 r4 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r4 = r4.f47436e
            com.tplink.apps.feature.parentalcontrols.athome.adapter.n3 r5 = new com.tplink.apps.feature.parentalcontrols.athome.adapter.n3
            r5.<init>(r0)
            r4.setOnClickListener(r5)
            g8.n0 r4 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r4 = r4.f47444m
            r4.setTag(r3)
            g8.n0 r3 = r1.I
            com.tplink.design.button.TPIndeterminateProgressButton r3 = r3.f47444m
            com.tplink.apps.feature.parentalcontrols.athome.adapter.o3 r4 = new com.tplink.apps.feature.parentalcontrols.athome.adapter.o3
            r4.<init>(r0, r1)
            r3.setOnClickListener(r4)
            goto L_0x0461
        L_0x0456:
            g8.n0 r3 = r1.I
            com.tplink.design.card.TPConstraintCardView r3 = r3.getRoot()
            r4 = 1056964608(0x3f000000, float:0.5)
            r3.setAlpha(r4)
        L_0x0461:
            boolean r3 = com.tplink.design.util.accessibility.g.E(r2)
            if (r3 == 0) goto L_0x0481
            r0.j(r1, r2)
            goto L_0x0481
        L_0x046b:
            boolean r2 = r1 instanceof com.tplink.apps.feature.parentalcontrols.athome.adapter.q3.c
            if (r2 == 0) goto L_0x0481
            com.tplink.apps.feature.parentalcontrols.athome.adapter.q3$c r1 = (com.tplink.apps.feature.parentalcontrols.athome.adapter.q3.c) r1
            com.tplink.apps.feature.parentalcontrols.athome.adapter.q3$e r2 = r0.f35994i
            if (r2 == 0) goto L_0x0481
            g8.m0 r1 = r1.I
            android.widget.Button r1 = r1.f47417e
            com.tplink.apps.feature.parentalcontrols.athome.adapter.p3 r2 = new com.tplink.apps.feature.parentalcontrols.athome.adapter.p3
            r2.<init>(r0)
            r1.setOnClickListener(r2)
        L_0x0481:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.adapter.q3.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$a0, int):void");
    }

    @NonNull
    public RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return i10 == 0 ? new c(m0.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false)) : new d(n0.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void y(g gVar) {
        if (gVar != null) {
            this.f35986a = gVar.f();
            this.f35987b = gVar.g();
            this.f35988c = gVar.e();
            this.f35989d.clear();
            this.f35990e.clear();
            this.f35989d.addAll(gVar.b());
            this.f35990e.putAll(gVar.c());
            this.f35996k.putAll(gVar.a());
            this.f35993h.clear();
            this.f35993h.addAll(gVar.d());
            notifyDataSetChanged();
        }
    }
}
