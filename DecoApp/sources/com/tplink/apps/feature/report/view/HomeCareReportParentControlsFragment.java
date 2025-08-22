package com.tplink.apps.feature.report.view;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.w0;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.formatter.l;
import com.github.mikephil.charting.utils.k;
import com.google.android.material.tabs.TabLayout;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.apps.data.report.model.FamilyCareProfileBean;
import com.tplink.apps.data.report.model.FamilyCareRankingBean;
import com.tplink.apps.data.report.model.FlowBean;
import com.tplink.apps.data.report.model.ParentControlReportBean;
import com.tplink.apps.data.report.model.SpentTimeBean;
import com.tplink.apps.data.report.model.SpentTimeSlotBean;
import com.tplink.apps.data.report.model.WebsiteBean;
import com.tplink.apps.design.c;
import com.tplink.apps.design.chart.BarChart;
import com.tplink.apps.design.chart.c;
import com.tplink.apps.design.chart.j;
import com.tplink.apps.design.resource.FlowUnitUtils;
import com.tplink.apps.feature.report.adapter.f;
import com.tplink.apps.feature.report.adapter.m;
import com.tplink.apps.feature.report.c;
import com.tplink.apps.feature.report.viewmodel.HomecareAviraReportViewModel;
import com.tplink.apps.feature.report.widget.BarChartMarkerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.d1;
import m8.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class HomeCareReportParentControlsFragment extends BaseMvvmFragment<e> {
    /* access modifiers changed from: private */
    public boolean A = false;
    private sb.c B;

    /* renamed from: j  reason: collision with root package name */
    private final Map<String, Integer> f38842j = new HashMap();

    /* renamed from: k  reason: collision with root package name */
    private final Map<Integer, String> f38843k = new HashMap();

    /* renamed from: l  reason: collision with root package name */
    private final List<SpentTimeBean> f38844l = new ArrayList();

    /* renamed from: m  reason: collision with root package name */
    private final List<FlowBean> f38845m = new ArrayList();

    /* renamed from: n  reason: collision with root package name */
    private final List<FamilyCareProfileBean> f38846n = new ArrayList();

    /* renamed from: o  reason: collision with root package name */
    protected HomecareAviraReportViewModel f38847o;

    /* renamed from: p  reason: collision with root package name */
    protected boolean f38848p = true;

    /* renamed from: q  reason: collision with root package name */
    protected boolean f38849q;

    /* renamed from: r  reason: collision with root package name */
    protected boolean f38850r;

    /* renamed from: s  reason: collision with root package name */
    protected String f38851s;

    /* renamed from: t  reason: collision with root package name */
    private m f38852t;

    /* renamed from: u  reason: collision with root package name */
    private m f38853u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f38854v = true;

    /* renamed from: w  reason: collision with root package name */
    private f f38855w;

    /* renamed from: x  reason: collision with root package name */
    private String f38856x = "";
    /* access modifiers changed from: private */

    /* renamed from: y  reason: collision with root package name */
    public ArrayList<Integer> f38857y = new ArrayList<>();
    /* access modifiers changed from: private */

    /* renamed from: z  reason: collision with root package name */
    public ArrayList<Integer> f38858z = new ArrayList<>();

    class a extends l {
        a() {
        }

        public String h(float f10) {
            return f10 != 24.0f ? b7.b.w((int) (f10 * 60.0f)) : "";
        }
    }

    class b implements TabLayout.d {
        b() {
        }

        public void C(TabLayout.g gVar) {
        }

        public void N(TabLayout.g gVar) {
        }

        public void q(TabLayout.g gVar) {
            HomeCareReportParentControlsFragment.this.i3(gVar.k());
        }
    }

    class c extends l {
        c() {
        }

        public String h(float f10) {
            return "";
        }
    }

    class d implements c.b {
        d() {
        }

        @NonNull
        public String a(int i10) {
            String str = "";
            if (((com.github.mikephil.charting.data.a) ((e) HomeCareReportParentControlsFragment.this.f28066b).f48696b.f48794g.getData()).m() <= 0) {
                return str;
            }
            List N1 = ((com.github.mikephil.charting.data.b) ((com.github.mikephil.charting.data.a) ((e) HomeCareReportParentControlsFragment.this.f28066b).f48696b.f48794g.getData()).k(0)).N1();
            if (N1.size() <= i10) {
                return str;
            }
            BarEntry barEntry = (BarEntry) N1.get(i10);
            int o10 = (int) (((double) barEntry.o()) + 0.5d);
            float d10 = barEntry.d();
            if (!HomeCareReportParentControlsFragment.this.A ? !(HomeCareReportParentControlsFragment.this.f38857y.isEmpty() || !HomeCareReportParentControlsFragment.this.f38857y.contains(Integer.valueOf(i10))) : !(HomeCareReportParentControlsFragment.this.f38858z.isEmpty() || !HomeCareReportParentControlsFragment.this.f38858z.contains(Integer.valueOf(i10)))) {
                str = HomeCareReportParentControlsFragment.this.getString(c.h.mp_report_highest_duration);
            }
            if (o10 != 1) {
                return g.s(str, HomeCareReportParentControlsFragment.this.d2(o10, d10));
            } else if (HomeCareReportParentControlsFragment.this.A) {
                return g.s(str, HomeCareReportParentControlsFragment.this.d2(o10, d10), HomeCareReportParentControlsFragment.this.getString(c.h.mp_report_time_length_barchart_description));
            } else {
                return g.s(str, HomeCareReportParentControlsFragment.this.d2(o10, d10), HomeCareReportParentControlsFragment.this.getString(c.h.mp_report_time_traffic_barchart_description));
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 A2() {
        int selectedTabPosition = ((e) this.f28066b).f48696b.f48807t.getSelectedTabPosition();
        if (selectedTabPosition <= 0) {
            return null;
        }
        T t10 = this.f28066b;
        ((e) t10).f48696b.f48807t.R(((e) t10).f48696b.f48807t.D(selectedTabPosition - 1));
        T t11 = this.f28066b;
        ((e) t11).f48696b.f48807t.announceForAccessibility(this.f38846n.get(((e) t11).f48696b.f48807t.getSelectedTabPosition()).getProfileName());
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String B2() {
        return getString(this.f38848p ? c.h.mp_report_activate_to_show_weekends : c.h.mp_report_activate_to_show_weekdays);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String C2() {
        return g.s(getString(c.h.sub_page_iot_switch_usage_time), getString(c.h.mp_report_position_of_total, 1, 2));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean D2() {
        return Boolean.valueOf(((e) this.f28066b).f48696b.f48812y.isSelected());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String E2() {
        return g.s(getString(c.h.homecare_report_rank_flow), getString(c.h.mp_report_position_of_total, 2, 2));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean F2() {
        return Boolean.valueOf(((e) this.f28066b).f48696b.f48811x.isSelected());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String G2() {
        return g.s(getString(c.h.sub_page_iot_switch_usage_time), getString(c.h.mp_report_position_of_total, 1, 2));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean H2() {
        return Boolean.valueOf(((e) this.f28066b).f48696b.f48809v.isSelected());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String I2() {
        return g.s(getString(c.h.homecare_report_rank_flow), getString(c.h.mp_report_position_of_total, 2, 2));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean J2() {
        return Boolean.valueOf(((e) this.f28066b).f48696b.f48808u.isSelected());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2(View view) {
        if (this.B == null) {
            this.B = new sb.c();
        }
        if (!this.B.b(sb.d.b("com/tplink/apps/feature/report/view/HomeCareReportParentControlsFragment", "lambda$initOwnerAnalysisLayout$3", new Object[]{view}))) {
            k2(!this.f38848p);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L2(View view) {
        if (this.B == null) {
            this.B = new sb.c();
        }
        if (!this.B.b(sb.d.b("com/tplink/apps/feature/report/view/HomeCareReportParentControlsFragment", "lambda$initOwnerAnalysisLayout$4", new Object[]{view}))) {
            k3((String) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M2(View view) {
        if (this.B == null) {
            this.B = new sb.c();
        }
        if (!this.B.b(sb.d.b("com/tplink/apps/feature/report/view/HomeCareReportParentControlsFragment", "lambda$initOwnerAnalysisLayout$5", new Object[]{view}))) {
            g3((String) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N2(View view) {
        if (this.B == null) {
            this.B = new sb.c();
        }
        if (!this.B.b(sb.d.b("com/tplink/apps/feature/report/view/HomeCareReportParentControlsFragment", "lambda$initRankLayout$11", new Object[]{view}))) {
            l2(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O2(View view) {
        if (this.B == null) {
            this.B = new sb.c();
        }
        if (!this.B.b(sb.d.b("com/tplink/apps/feature/report/view/HomeCareReportParentControlsFragment", "lambda$initRankLayout$12", new Object[]{view}))) {
            l2(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P2(int i10) {
        T t10 = this.f28066b;
        if (t10 != null) {
            LinearLayout linearLayout = (LinearLayout) ((e) t10).f48696b.f48807t.getChildAt(0);
            for (int i11 = 0; i11 < linearLayout.getChildCount(); i11++) {
                View childAt = linearLayout.getChildAt(i11);
                childAt.setPadding(0, 0, 0, 0);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.setMarginStart(i10);
                if (i11 == linearLayout.getChildCount() - 1) {
                    layoutParams.setMarginEnd(i10);
                }
                childAt.setLayoutParams(layoutParams);
                childAt.invalidate();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q2(View view) {
        if (this.B == null) {
            this.B = new sb.c();
        }
        if (!this.B.b(sb.d.b("com/tplink/apps/feature/report/view/HomeCareReportParentControlsFragment", "lambda$refreshFamilyCareView$13", new Object[]{view}))) {
            T0("tplink://modular.platform/feature/parental_controls/at_home/profile_create");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Bitmap T2(String str) {
        return this.f38847o.M(requireContext(), str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U2(String str, DialogInterface dialogInterface, int i10) {
        this.f38847o.A(this.f38856x, str);
        com.tplink.design.dialog.b.n(requireContext(), (Integer) null, (CharSequence) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V2(String str, DialogInterface dialogInterface, int i10) {
        com.tplink.libtputility.platform.a.p(getContext(), String.format("https://www.google.com/search?q=%s&ie=utf-8&oe=utf-8", new Object[]{str}));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W2(List list, String str, DialogInterface dialogInterface, int i10) {
        if (list != null) {
            if (list.contains(str)) {
                this.f38847o.a1(this.f38856x, str);
                com.tplink.design.dialog.b.n(requireContext(), (Integer) null, (CharSequence) null);
            } else if (list.size() >= this.f38847o.r0()) {
                com.tplink.design.dialog.b.k(requireContext(), (Integer) null, getString(c.h.family_care_website_msg_over, Integer.valueOf(this.f38847o.r0())));
                return;
            }
        }
        this.f38847o.B(this.f38856x, str);
        com.tplink.design.dialog.b.n(requireContext(), (Integer) null, (CharSequence) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X2(String str, DialogInterface dialogInterface, int i10) {
        com.tplink.libtputility.platform.a.p(getContext(), String.format("https://www.google.com/search?q=%s&ie=utf-8&oe=utf-8", new Object[]{str}));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y2(List list, String str, List list2, DialogInterface dialogInterface, int i10) {
        if (list != null && list.contains(str)) {
            f3(str);
        } else if (list2 == null || list2.size() < this.f38847o.Q()) {
            if (this.f38847o.P(this.f38856x).contains(str)) {
                this.f38847o.Z0(this.f38856x, str);
            } else {
                this.f38847o.A(this.f38856x, str);
            }
            com.tplink.design.dialog.b.n(requireContext(), (Integer) null, (CharSequence) null);
        } else {
            com.tplink.design.dialog.b.k(requireContext(), (Integer) null, getString(c.h.family_care_website_msg_over, Integer.valueOf(this.f38847o.Q())));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z2(Boolean bool) {
        com.tplink.design.dialog.b.d();
        if (bool == null) {
            return;
        }
        if (bool.booleanValue()) {
            com.tplink.design.dialog.b.u(requireContext(), Integer.valueOf(c.k.common_succeeded), (CharSequence) null);
        } else {
            com.tplink.design.dialog.b.k(requireContext(), Integer.valueOf(c.k.common_failed), (CharSequence) null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a3(Boolean bool) {
        boolean z10 = this.f38849q && bool.booleanValue();
        this.f38852t.p(z10);
        this.f38853u.p(z10);
    }

    private void b2() {
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.H(((e) this.f28066b).f48697c.getRoot());
        cVar.K(((e) this.f28066b).f48697c.f48825l.getId(), 7, ((e) this.f28066b).f48697c.getRoot().getId(), 7);
        cVar.L(((e) this.f28066b).f48697c.f48824k.getId(), 6, ((e) this.f28066b).f48697c.f48825l.getId(), 6, 0);
        cVar.L(((e) this.f28066b).f48697c.f48824k.getId(), 3, ((e) this.f28066b).f48697c.f48825l.getId(), 4, 20);
        cVar.L(((e) this.f28066b).f48697c.f48823j.getId(), 6, ((e) this.f28066b).f48697c.f48824k.getId(), 7, 32);
        cVar.K(((e) this.f28066b).f48697c.f48823j.getId(), 3, ((e) this.f28066b).f48697c.f48824k.getId(), 3);
        cVar.F(((e) this.f28066b).f48697c.f48823j.getId(), 7);
        cVar.F(((e) this.f28066b).f48697c.f48824k.getId(), 4);
        cVar.F(((e) this.f28066b).f48697c.f48823j.getId(), 4);
        cVar.K(((e) this.f28066b).f48697c.f48820g.getId(), 3, ((e) this.f28066b).f48697c.f48824k.getId(), 4);
        cVar.r(((e) this.f28066b).f48697c.getRoot());
        androidx.constraintlayout.widget.c cVar2 = new androidx.constraintlayout.widget.c();
        cVar2.H(((e) this.f28066b).f48696b.getRoot());
        cVar2.K(((e) this.f28066b).f48696b.C.getId(), 7, ((e) this.f28066b).f48696b.getRoot().getId(), 7);
        androidx.constraintlayout.widget.c cVar3 = cVar2;
        cVar3.L(((e) this.f28066b).f48696b.f48812y.getId(), 6, ((e) this.f28066b).f48696b.C.getId(), 6, 0);
        cVar3.L(((e) this.f28066b).f48696b.f48812y.getId(), 3, ((e) this.f28066b).f48696b.C.getId(), 4, 20);
        cVar3.L(((e) this.f28066b).f48696b.f48811x.getId(), 6, ((e) this.f28066b).f48696b.f48812y.getId(), 7, 32);
        cVar2.K(((e) this.f28066b).f48696b.f48811x.getId(), 3, ((e) this.f28066b).f48696b.f48812y.getId(), 3);
        cVar2.F(((e) this.f28066b).f48696b.f48811x.getId(), 7);
        cVar2.F(((e) this.f28066b).f48696b.f48812y.getId(), 4);
        cVar2.F(((e) this.f28066b).f48696b.f48811x.getId(), 4);
        cVar2.K(((e) this.f28066b).f48696b.f48796i.getId(), 3, ((e) this.f28066b).f48696b.f48812y.getId(), 4);
        cVar2.K(((e) this.f28066b).f48696b.A.getId(), 7, ((e) this.f28066b).f48696b.getRoot().getId(), 7);
        cVar3.L(((e) this.f28066b).f48696b.f48809v.getId(), 6, ((e) this.f28066b).f48696b.A.getId(), 6, 0);
        cVar3.L(((e) this.f28066b).f48696b.f48809v.getId(), 3, ((e) this.f28066b).f48696b.A.getId(), 4, 20);
        cVar3.L(((e) this.f28066b).f48696b.f48808u.getId(), 6, ((e) this.f28066b).f48696b.f48809v.getId(), 7, 32);
        cVar2.K(((e) this.f28066b).f48696b.f48808u.getId(), 3, ((e) this.f28066b).f48696b.f48809v.getId(), 3);
        cVar2.F(((e) this.f28066b).f48696b.f48808u.getId(), 7);
        cVar2.F(((e) this.f28066b).f48696b.f48809v.getId(), 4);
        cVar2.F(((e) this.f28066b).f48696b.f48808u.getId(), 4);
        cVar3.L(((e) this.f28066b).f48696b.f48789b.getRoot().getId(), 7, ((e) this.f28066b).f48696b.getRoot().getId(), 7, 32);
        cVar2.F(((e) this.f28066b).f48696b.f48789b.getRoot().getId(), 4);
        cVar3.L(((e) this.f28066b).f48696b.f48790c.getRoot().getId(), 3, ((e) this.f28066b).f48696b.f48789b.getRoot().getId(), 4, 32);
        cVar2.K(((e) this.f28066b).f48696b.f48790c.getRoot().getId(), 6, ((e) this.f28066b).f48696b.f48789b.getRoot().getId(), 6);
        cVar2.K(((e) this.f28066b).f48696b.f48790c.getRoot().getId(), 7, ((e) this.f28066b).f48696b.f48789b.getRoot().getId(), 7);
        cVar2.F(((e) this.f28066b).f48696b.f48790c.getRoot().getId(), 4);
        cVar3.L(((e) this.f28066b).f48696b.f48791d.getRoot().getId(), 3, ((e) this.f28066b).f48696b.f48790c.getRoot().getId(), 4, 32);
        cVar2.K(((e) this.f28066b).f48696b.f48791d.getRoot().getId(), 6, ((e) this.f28066b).f48696b.f48790c.getRoot().getId(), 6);
        cVar2.K(((e) this.f28066b).f48696b.f48791d.getRoot().getId(), 7, ((e) this.f28066b).f48696b.f48790c.getRoot().getId(), 7);
        cVar2.r(((e) this.f28066b).f48696b.getRoot());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String b3() {
        String str = "";
        String charSequence = ((e) this.f28066b).f48697c.f48821h.getVisibility() == 0 ? ((e) this.f28066b).f48697c.f48821h.getText().toString() : str;
        if (((e) this.f28066b).f48697c.f48822i.getVisibility() == 0) {
            str = ((e) this.f28066b).f48697c.f48822i.getText().toString();
        }
        return g.s(charSequence, str);
    }

    private List<Integer> c2(List<Integer> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (true) {
            if (i10 >= 24) {
                break;
            }
            int i11 = i10 + 1;
            if (list.size() >= i11) {
                arrayList.add(list.get(i10) != null ? list.get(i10) : 0);
                i10 = i11;
            } else {
                while (i10 < 24) {
                    arrayList.add(0);
                    i10++;
                }
            }
        }
        return arrayList;
    }

    private void c3(List<FamilyCareProfileBean> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        boolean isEmpty = list.isEmpty();
        this.f38846n.clear();
        this.f38846n.addAll(list);
        ((e) this.f28066b).f48696b.f48807t.L();
        ((e) this.f28066b).f48696b.f48807t.setVisibility(isEmpty ? 8 : 0);
        if (!isEmpty) {
            s2();
            ((e) this.f28066b).f48696b.f48807t.post(new y1(this, com.tplink.libtputility.platform.a.b(requireContext(), 0.0f)));
            ((e) this.f28066b).f48696b.f48807t.h(new b());
            return;
        }
        i3(-1);
    }

    /* access modifiers changed from: private */
    public String d2(int i10, float f10) {
        String str;
        String str2;
        if (i10 == 1) {
            int i11 = c.h.mp_report_date;
            StringBuilder sb2 = new StringBuilder();
            int i12 = c.h.mp_report_clock;
            sb2.append(getString(i12, 12));
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            int i13 = c.k.common_unit_am;
            sb2.append(getString(i13));
            str = getString(i11, sb2.toString(), getString(i12, Integer.valueOf(i10)) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(i13));
        } else if (i10 < 12) {
            int i14 = c.h.mp_report_date;
            StringBuilder sb3 = new StringBuilder();
            int i15 = c.h.mp_report_clock;
            sb3.append(getString(i15, Integer.valueOf(i10 - 1)));
            sb3.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            int i16 = c.k.common_unit_am;
            sb3.append(getString(i16));
            str = getString(i14, sb3.toString(), getString(i15, Integer.valueOf(i10)) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(i16));
        } else if (i10 == 12) {
            int i17 = c.h.mp_report_date;
            StringBuilder sb4 = new StringBuilder();
            int i18 = c.h.mp_report_clock;
            sb4.append(getString(i18, Integer.valueOf(i10 - 1)));
            sb4.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            sb4.append(getString(c.k.common_unit_am));
            str = getString(i17, sb4.toString(), getString(i18, Integer.valueOf(i10)) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(c.k.common_unit_pm));
        } else if (i10 == 24) {
            int i19 = c.h.mp_report_date;
            StringBuilder sb5 = new StringBuilder();
            int i20 = c.h.mp_report_clock;
            sb5.append(getString(i20, Integer.valueOf(i10 - 13)));
            sb5.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            sb5.append(getString(c.k.common_unit_pm));
            str = getString(i19, sb5.toString(), getString(i20, 12) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(c.k.common_unit_am));
        } else if (i10 == 13) {
            int i21 = c.h.mp_report_date;
            StringBuilder sb6 = new StringBuilder();
            int i22 = c.h.mp_report_clock;
            sb6.append(getString(i22, 12));
            sb6.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            int i23 = c.k.common_unit_pm;
            sb6.append(getString(i23));
            str = getString(i21, sb6.toString(), getString(i22, Integer.valueOf(i10 - 12)) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(i23));
        } else {
            int i24 = c.h.mp_report_date;
            StringBuilder sb7 = new StringBuilder();
            int i25 = c.h.mp_report_clock;
            sb7.append(getString(i25, Integer.valueOf(i10 - 13)));
            sb7.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            int i26 = c.k.common_unit_pm;
            sb7.append(getString(i26));
            str = getString(i24, sb7.toString(), getString(i25, Integer.valueOf(i10 - 12)) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(i26));
        }
        if (this.A) {
            str2 = b7.b.p(requireContext(), (int) f10);
        } else {
            double d10 = (double) f10;
            str2 = getString(FlowUnitUtils.a(d10), FlowUnitUtils.q(d10));
        }
        return g.s(str, str2);
    }

    private List<FamilyCareProfileBean> e2() {
        ArrayList arrayList = new ArrayList();
        String[] stringArray = getResources().getStringArray(c.a.family_care_avatar_example);
        for (int i10 = 0; i10 < 5; i10++) {
            FamilyCareProfileBean familyCareProfileBean = new FamilyCareProfileBean();
            familyCareProfileBean.setProfileName(stringArray[i10]);
            SpentTimeSlotBean spentTimeSlotBean = new SpentTimeSlotBean();
            spentTimeSlotBean.setWeekdayList(Arrays.asList(new Integer[]{0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 4, 1, 0, 0, 0, 0, 1, 5, 9, 9, 6, 10, 5}));
            spentTimeSlotBean.setWeekendList(Arrays.asList(new Integer[]{2, 0, 0, 0, 0, 0, 0, 0, 2, 8, 8, 4, 1, 0, 1, 4, 4, 3, 4, 5, 5, 9, 10, 8}));
            familyCareProfileBean.setSpendTimeSlot(spentTimeSlotBean);
            familyCareProfileBean.setVisitWebsiteList(Arrays.asList(new WebsiteBean[]{new WebsiteBean("https://www.*.com", 25, 45, 200), new WebsiteBean("https://www.**.com", 20, 40, 190), new WebsiteBean("https://www.***.com", 15, 45, 185), new WebsiteBean("https://www.****.com", 10, 30, 180)}));
            familyCareProfileBean.setFilterWebsiteList(Arrays.asList(new WebsiteBean[]{new WebsiteBean("https://www.*****.com", 5), new WebsiteBean("https://www.******.com", 2)}));
            arrayList.add(familyCareProfileBean);
        }
        return arrayList;
    }

    private void e3(FamilyCareRankingBean familyCareRankingBean) {
        if (familyCareRankingBean == null) {
            familyCareRankingBean = new FamilyCareRankingBean();
        }
        if (familyCareRankingBean.getSpendTimeList() == null) {
            familyCareRankingBean.setSpendTimeList(new ArrayList());
        }
        boolean isEmpty = familyCareRankingBean.getSpendTimeList().isEmpty();
        if (familyCareRankingBean.getFlowList() == null) {
            familyCareRankingBean.setFlowList(new ArrayList());
        }
        boolean isEmpty2 = familyCareRankingBean.getFlowList().isEmpty();
        this.f38842j.clear();
        this.f38843k.clear();
        this.f38844l.clear();
        int i10 = 0;
        for (SpentTimeBean next : familyCareRankingBean.getSpendTimeList()) {
            if (!this.f38842j.containsKey(next.getProfileId())) {
                this.f38842j.put(next.getProfileId(), Integer.valueOf(i10));
                this.f38843k.put(Integer.valueOf(i10), next.getProfileName());
                i10++;
            }
            this.f38844l.add(next);
        }
        this.f38845m.clear();
        for (FlowBean next2 : familyCareRankingBean.getFlowList()) {
            if (!this.f38842j.containsKey(next2.getProfileId())) {
                this.f38842j.put(next2.getProfileId(), Integer.valueOf(i10));
                this.f38843k.put(Integer.valueOf(i10), next2.getProfileName());
                i10++;
            }
            this.f38845m.add(next2);
        }
        if (this.f38844l.isEmpty()) {
            isEmpty = true;
        }
        if (this.f38845m.isEmpty()) {
            isEmpty2 = true;
        }
        int i11 = 8;
        ((e) this.f28066b).f48697c.f48822i.setVisibility((isEmpty2 || !this.f38849q) ? 8 : 0);
        TextView textView = ((e) this.f28066b).f48697c.f48821h;
        if (!isEmpty) {
            i11 = 0;
        }
        textView.setVisibility(i11);
        m3();
        Collections.sort(this.f38844l, new q1());
        Collections.sort(this.f38845m, new r1());
        if (!this.f38844l.isEmpty()) {
            ((e) this.f28066b).f48697c.f48821h.setCompoundDrawablesRelativeWithIntrinsicBounds(c.g.ic_report_rank_time, 0, 0, 0);
            ((e) this.f28066b).f48697c.f48821h.setText(getString(c.h.homecare_report_most_online, this.f38844l.get(0).getProfileName()));
        }
        if (!this.f38845m.isEmpty()) {
            ((e) this.f28066b).f48697c.f48822i.setCompoundDrawablesRelativeWithIntrinsicBounds(c.g.ic_report_rank_flow, 0, 0, 0);
            ((e) this.f28066b).f48697c.f48822i.setText(getString(c.h.report_parental_control_most_traffic_tip, this.f38845m.get(0).getProfileName()));
        }
        this.f38855w = this.f38854v ? new f(true, this.f38844l, G0()) : new f(false, this.f38845m, G0());
        this.f38855w.j(new s1(this));
        ((e) this.f28066b).f48697c.f48820g.setAdapter(this.f38855w);
    }

    private ArrayList<Integer> f2(List<Integer> list) {
        ArrayList<Integer> arrayList = new ArrayList<>();
        Integer num = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (num.intValue() < list.get(i10).intValue()) {
                num = list.get(i10);
                arrayList.clear();
            } else if (!num.equals(list.get(i10))) {
            }
            arrayList.add(Integer.valueOf(i10));
        }
        return arrayList;
    }

    private void f3(String str) {
        new x2.b(requireContext()).m(c.h.family_care_add_block_website_tip).B(c.k.common_move, new t1(this, str)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    private void g3(String str) {
        if (this.f38847o.B0(this.f38856x)) {
            j3();
            return;
        }
        List<String> s02 = this.f38847o.s0(this.f38856x);
        new x2.b(requireContext()).n(str).B(c.h.m6_monthly_report_search_title, new w1(this, str)).r(h2(str, true, s02, this.f38847o.P(this.f38856x)), new x1(this, s02, str)).O();
    }

    private int h2(String str, boolean z10, List<String> list, List<String> list2) {
        return z10 ? (list == null || !list.contains(str)) ? c.h.parent_control_insights_approve_website : c.h.parent_control_insights_block_websites : (list2 == null || !list2.contains(str)) ? c.h.parent_control_insights_block_websites : c.h.parent_control_insights_approve_website;
    }

    private void j3() {
        com.tplink.design.dialog.b.j(requireContext(), Integer.valueOf(c.h.widget_parent_control_no_profile));
    }

    private void k2(boolean z10) {
        this.f38848p = z10;
        h3();
        ((e) this.f28066b).f48696b.f48796i.setText(this.f38848p ? c.k.parent_control_time_control_workday : c.k.parent_control_time_control_weekend);
    }

    private void k3(String str) {
        if (this.f38847o.B0(this.f38856x)) {
            j3();
            return;
        }
        List<String> s02 = this.f38847o.s0(this.f38856x);
        List<String> P = this.f38847o.P(this.f38856x);
        new x2.b(requireContext()).n(str).B(c.h.parent_control_insights_visit, new o1(this, str)).r(h2(str, false, s02, P), new p1(this, s02, str, P)).O();
    }

    private void l2(boolean z10) {
        if (!((!((e) this.f28066b).f48697c.f48824k.isSelected()) ^ z10)) {
            this.f38854v = z10;
            ((e) this.f28066b).f48697c.f48824k.setSelected(z10);
            ((e) this.f28066b).f48697c.f48823j.setSelected(!z10);
            this.f38855w.i(z10 ? this.f38844l : this.f38845m, z10);
        }
    }

    private void l3() {
        this.f38847o.j0().j(this, new m1(this));
        this.f38847o.h0().j(this, new n1(this));
    }

    private void m2(BarChart barChart) {
        com.tplink.apps.design.chart.f.b(requireContext(), barChart, c.i.Widget_MP_BarChart);
        barChart.setDoubleTapToZoomEnabled(false);
        barChart.setScaleEnabled(false);
        barChart.getLegend().g(false);
        barChart.getDescription().g(false);
        barChart.setExtraBottomOffset(10.0f);
        barChart.setExtraLeftOffset(30.0f);
        barChart.setExtraRightOffset(30.0f);
        XAxis xAxis = barChart.getXAxis();
        xAxis.A0(XAxis.XAxisPosition.BOTTOM);
        xAxis.r0(5, true);
        xAxis.a0(1.0f);
        xAxis.p0(1.0f);
        xAxis.e0(0.0f);
        xAxis.h(ContextCompat.getColor(requireContext(), c.C0338c.traffic_x_axis_text_color));
        xAxis.i(12.0f);
        xAxis.r(k.e(4.0f), k.e(4.0f), 0.0f);
        xAxis.u0(new a());
        Context requireContext = requireContext();
        int i10 = c.l.Widget_MP_BarChart_Axis;
        com.tplink.apps.design.chart.f.a(requireContext, xAxis, i10);
        YAxis axisLeft = barChart.getAxisLeft();
        axisLeft.e0(0.0f);
        axisLeft.T0(50.0f);
        axisLeft.h0(false);
        com.tplink.apps.design.chart.f.a(requireContext(), axisLeft, i10);
        axisLeft.g(false);
        barChart.getAxisRight().g(false);
        j jVar = new j(barChart, barChart.getAnimator(), barChart.getViewPortHandler());
        jVar.r(k.e(2.0f));
        barChart.setRenderer(jVar);
    }

    private void m3() {
        Layer layer;
        int i10 = 8;
        if (((e) this.f28066b).f48697c.f48821h.getVisibility() == 8 && ((e) this.f28066b).f48697c.f48822i.getVisibility() == 8) {
            layer = ((e) this.f28066b).f48697c.f48815b;
        } else {
            layer = ((e) this.f28066b).f48697c.f48815b;
            i10 = 0;
        }
        layer.setVisibility(i10);
    }

    private void n2() {
        T t10 = this.f28066b;
        com.tplink.apps.design.chart.c cVar = new com.tplink.apps.design.chart.c(((e) t10).f48696b.f48794g, (com.tplink.apps.design.chart.a) ((e) t10).f48696b.f48794g.getRenderer(), new d());
        ViewCompat.B1(((e) this.f28066b).f48696b.f48794g, cVar);
        ((e) this.f28066b).f48696b.f48794g.setAccessibilityHelper(cVar);
    }

    private void p2() {
        t2();
        r2();
    }

    private void q2() {
        g.g(((e) this.f28066b).f48696b.f48801n).t().r(new z1(this));
        g.g(((e) this.f28066b).f48696b.f48802o).h(new e2(this)).r(new a1(this)).s().j(new b1(this)).c(new c1(this));
        g.g(((e) this.f28066b).f48696b.f48796i).h(new d1(this));
        g.g(((e) this.f28066b).f48696b.f48812y).g().r(new e1(this)).f(new f1(this));
        g.g(((e) this.f28066b).f48696b.f48811x).g().r(new g1(this)).f(new h1(this));
        g.g(((e) this.f28066b).f48696b.f48809v).g().r(new a2(this)).f(new b2(this));
        g.g(((e) this.f28066b).f48696b.f48808u).g().r(new c2(this)).f(new d2(this));
    }

    private void s2() {
        int i10 = 0;
        while (i10 < this.f38846n.size()) {
            TabLayout.g I = ((e) this.f28066b).f48696b.f48807t.I();
            I.u(c.f.layout_tab_homecare_avira_report_owner);
            ImageView imageView = (ImageView) I.g().findViewById(c.e.iv_avatar);
            TextView textView = (TextView) I.g().findViewById(c.e.tv_name);
            if (this.f38850r) {
                int i11 = i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? 0 : c.g.ill_avatar_kevin : c.g.ill_avatar_ramona : c.g.ill_avatar_alvin : c.g.ill_avatar_rea : c.g.ill_avatar_gavin;
                if (i11 != 0) {
                    imageView.setImageResource(i11);
                }
            } else {
                Bitmap M = this.f38847o.M(requireContext(), this.f38846n.get(i10).getProfileId());
                if (M != null) {
                    imageView.setImageBitmap(M);
                }
            }
            if (TextUtils.isEmpty(this.f38846n.get(i10).getProfileName())) {
                textView.setContentDescription(getString(c.h.mp_report_member));
            }
            textView.setText(this.f38846n.get(i10).getProfileName());
            ((e) this.f28066b).f48696b.f48807t.i(I);
            TabLayout.g D = ((e) this.f28066b).f48696b.f48807t.D(i10);
            if (D != null) {
                D.D(TextUtils.isEmpty(this.f38846n.get(i10).getProfileName()) ? getString(c.h.mp_report_member) : this.f38846n.get(i10).getProfileName());
                ((e) this.f28066b).f48696b.f48807t.a0(D);
            }
            if (i10 == 0) {
                I.r();
                i3(0);
            }
            i10++;
        }
    }

    private void t2() {
        ((e) this.f28066b).f48697c.f48824k.setSelected(true);
        ((e) this.f28066b).f48697c.f48823j.setSelected(false);
        ((e) this.f28066b).f48697c.f48824k.setOnClickListener(new z0(this));
        ((e) this.f28066b).f48697c.f48823j.setOnClickListener(new k1(this));
    }

    private boolean u2(List<SpentTimeBean> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (list.get(i10).getSpendTime() > 0) {
                return false;
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String w2() {
        if (((e) this.f28066b).f48696b.f48810w.getVisibility() == 8) {
            return getString(c.h.report_online_behavior);
        }
        return g.s(getString(c.h.report_online_behavior), getString(c.k.homecare_example));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String x2() {
        return getString(c.h.mp_report_swipe_up_or_down_to_select_profile);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String y2() {
        return g.s(getString(c.h.mp_report_profile_selector), this.f38846n.get(((e) this.f28066b).f48696b.f48807t.getSelectedTabPosition()).getProfileName());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 z2() {
        int selectedTabPosition = ((e) this.f28066b).f48696b.f48807t.getSelectedTabPosition();
        if (selectedTabPosition >= ((e) this.f28066b).f48696b.f48807t.getTabCount() - 1) {
            return null;
        }
        T t10 = this.f28066b;
        ((e) t10).f48696b.f48807t.R(((e) t10).f48696b.f48807t.D(selectedTabPosition + 1));
        T t11 = this.f28066b;
        ((e) t11).f48696b.f48807t.announceForAccessibility(this.f38846n.get(((e) t11).f48696b.f48807t.getSelectedTabPosition()).getProfileName());
        return null;
    }

    /* access modifiers changed from: protected */
    /* renamed from: a2 */
    public e q0(@NotNull @NonNull LayoutInflater layoutInflater, @Nullable @androidx.annotation.Nullable ViewGroup viewGroup, @Nullable @androidx.annotation.Nullable Bundle bundle) {
        return e.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void d3(ParentControlReportBean parentControlReportBean) {
        if (this.f38850r) {
            ((e) this.f28066b).f48697c.getRoot().setVisibility(8);
            ((e) this.f28066b).f48696b.getRoot().setVisibility(0);
            ((e) this.f28066b).f48696b.f48810w.setVisibility(0);
            if (parentControlReportBean == null) {
                parentControlReportBean = new ParentControlReportBean();
            }
            parentControlReportBean.setRanking(new FamilyCareRankingBean());
            parentControlReportBean.setProfileList(e2());
            c3(parentControlReportBean.getProfileList());
            return;
        }
        if (this.f38849q) {
            ((e) this.f28066b).f48697c.getRoot().setVisibility((!this.f38847o.y0() || this.f38847o.x0()) ? 0 : 8);
            ((e) this.f28066b).f48696b.getRoot().setVisibility(0);
        } else {
            ((e) this.f28066b).f48697c.getRoot().setVisibility((!this.f38847o.y0() || this.f38847o.x0()) ? 0 : 8);
            ((e) this.f28066b).f48696b.getRoot().setVisibility(8);
        }
        ((e) this.f28066b).f48696b.f48810w.setVisibility(8);
        if (parentControlReportBean == null || parentControlReportBean.getRanking().getSpendTimeList() == null || parentControlReportBean.getRanking().getSpendTimeList().isEmpty()) {
            ((e) this.f28066b).f48696b.getRoot().setVisibility(8);
            ((e) this.f28066b).f48697c.f48821h.setVisibility(8);
            ((e) this.f28066b).f48697c.f48822i.setVisibility(8);
            m3();
            ((e) this.f28066b).f48697c.f48816c.setVisibility(8);
            ((e) this.f28066b).f48697c.f48825l.setVisibility(8);
            ((e) this.f28066b).f48697c.f48824k.setVisibility(8);
            ((e) this.f28066b).f48697c.f48823j.setVisibility(8);
            ((e) this.f28066b).f48697c.f48820g.setVisibility(8);
            ((e) this.f28066b).f48697c.f48819f.setVisibility(0);
            ((e) this.f28066b).f48697c.f48819f.setBlankImage(c.j.mp_ill_list_empty);
            ((e) this.f28066b).f48697c.f48819f.setBlankActionTextVisibility(true);
            ((e) this.f28066b).f48697c.f48819f.setBlankLabel(c.h.report_no_profile_yet);
            ((e) this.f28066b).f48697c.f48819f.setBlankActionClickListener(new u1(this));
        } else if (u2(parentControlReportBean.getRanking().getSpendTimeList())) {
            ((e) this.f28066b).f48696b.getRoot().setVisibility(8);
            ((e) this.f28066b).f48697c.f48821h.setVisibility(8);
            ((e) this.f28066b).f48697c.f48822i.setVisibility(8);
            m3();
            ((e) this.f28066b).f48697c.f48816c.setVisibility(8);
            ((e) this.f28066b).f48697c.f48825l.setVisibility(8);
            ((e) this.f28066b).f48697c.f48824k.setVisibility(8);
            ((e) this.f28066b).f48697c.f48823j.setVisibility(8);
            ((e) this.f28066b).f48697c.f48820g.setVisibility(8);
            ((e) this.f28066b).f48697c.f48819f.setVisibility(0);
            ((e) this.f28066b).f48697c.f48819f.setBlankImage(c.j.mp_ill_list_empty);
            TPBlankView tPBlankView = ((e) this.f28066b).f48697c.f48819f;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(getString("monthly".equals(this.f38847o.S()) ? c.h.report_profile_no_data_month : c.h.report_profile_no_data_week));
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            sb2.append(getString(c.h.parent_control_empty_online_data_device_tip));
            tPBlankView.setBlankLabel((CharSequence) sb2.toString());
            ((e) this.f28066b).f48697c.f48819f.setBlankActionTextVisibility(false);
        } else {
            ((e) this.f28066b).f48696b.getRoot().setVisibility((this.f38850r || this.f38849q) ? 0 : 8);
            ((e) this.f28066b).f48697c.f48821h.setVisibility(0);
            ((e) this.f28066b).f48697c.f48822i.setVisibility(this.f38849q ? 0 : 8);
            m3();
            ((e) this.f28066b).f48697c.f48816c.setVisibility(0);
            ((e) this.f28066b).f48697c.f48825l.setVisibility(0);
            ((e) this.f28066b).f48697c.f48824k.setVisibility(this.f38849q ? 0 : 8);
            ((e) this.f28066b).f48697c.f48823j.setVisibility(this.f38849q ? 0 : 8);
            ((e) this.f28066b).f48697c.f48820g.setVisibility(0);
            ((e) this.f28066b).f48697c.f48819f.setVisibility(8);
            e3(parentControlReportBean.getRanking());
            c3(parentControlReportBean.getProfileList());
        }
    }

    /* access modifiers changed from: protected */
    public BarChartMarkerView g2() {
        return new BarChartMarkerView(requireContext());
    }

    /* access modifiers changed from: protected */
    public void h3() {
        boolean z10;
        if (((e) this.f28066b).f48696b.f48807t.getSelectedTabPosition() != -1) {
            FamilyCareProfileBean familyCareProfileBean = this.f38846n.get(((e) this.f28066b).f48696b.f48807t.getSelectedTabPosition());
            List<Integer> j22 = j2(familyCareProfileBean);
            if (j22 != null) {
                z10 = true;
                for (int i10 = 0; i10 < j22.size(); i10++) {
                    if (j22.get(i10).intValue() != 0) {
                        z10 = false;
                    }
                }
            } else {
                z10 = true;
            }
            if (v2(familyCareProfileBean)) {
                z10 = false;
            }
            n3(z10, familyCareProfileBean);
            if (!z10) {
                BarChartMarkerView g22 = g2();
                g22.setChartView(((e) this.f28066b).f48696b.f48794g);
                ((e) this.f28066b).f48696b.f48794g.setMarker(g22);
                this.A = g22.e();
                List<Integer> c22 = c2(j22);
                ArrayList arrayList = new ArrayList();
                for (int i11 = 0; i11 < 24; i11++) {
                    arrayList.add(new BarEntry(((float) i11) + 0.5f, (float) c22.get(i11).intValue()));
                }
                if (this.A) {
                    this.f38858z = f2(c22);
                } else {
                    this.f38857y = f2(c22);
                }
                com.github.mikephil.charting.data.b bVar = new com.github.mikephil.charting.data.b(arrayList, TerminalMeta.ANDROID);
                com.tplink.apps.design.chart.f.c(requireContext(), bVar, i2(), G0());
                bVar.a2(0);
                com.github.mikephil.charting.data.a aVar = new com.github.mikephil.charting.data.a(bVar);
                aVar.J(true);
                aVar.T(0.7f);
                com.tplink.apps.design.chart.f.e(requireContext(), aVar, c.i.Widget_MP_BarData);
                aVar.K(true);
                aVar.L(new c());
                ((e) this.f28066b).f48696b.f48794g.setData(aVar);
                this.f38847o.C(c22, ((e) this.f28066b).f48696b.f48794g);
                ((e) this.f28066b).f48696b.f48794g.invalidate();
                n2();
            }
        }
    }

    /* access modifiers changed from: protected */
    public int i2() {
        return c.i.Widget_MP_BarDataSet_Traffic;
    }

    /* access modifiers changed from: protected */
    public void i3(int i10) {
        int i11 = 8;
        if (i10 >= 0) {
            this.f38851s = this.f38846n.get(i10).getProfileId();
            TPConstraintCardView b10 = ((e) this.f28066b).f48696b.getRoot();
            if (this.f38850r || this.f38849q) {
                i11 = 0;
            }
            b10.setVisibility(i11);
            h3();
            ((e) this.f28066b).f48696b.f48796i.setText(this.f38848p ? c.k.parent_control_time_control_workday : c.k.parent_control_time_control_weekend);
            this.f38852t.n(this.f38846n.get(i10).getVisitWebsiteList());
            this.f38853u.n(this.f38846n.get(i10).getFilterWebsiteList());
            this.f38856x = this.f38846n.get(i10).getProfileId();
            return;
        }
        this.f38851s = "";
        this.f38856x = "";
        ((e) this.f28066b).f48696b.getRoot().setVisibility(8);
    }

    /* access modifiers changed from: protected */
    public List<Integer> j2(FamilyCareProfileBean familyCareProfileBean) {
        boolean z10 = this.f38848p;
        SpentTimeSlotBean spendTimeSlot = familyCareProfileBean.getSpendTimeSlot();
        return z10 ? spendTimeSlot.getWeekdayList() : spendTimeSlot.getWeekendList();
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        HomecareAviraReportViewModel homecareAviraReportViewModel = (HomecareAviraReportViewModel) new w0(requireActivity()).a(HomecareAviraReportViewModel.class);
        this.f38847o = homecareAviraReportViewModel;
        boolean z10 = this.f38849q && !homecareAviraReportViewModel.E0();
        this.f38852t = new m(requireContext(), new ArrayList(), true, z10);
        this.f38853u = new m(requireContext(), new ArrayList(), false, z10);
        o2();
        p2();
        d3(this.f38847o.b0());
        l3();
        q2();
        g.g(((e) this.f28066b).f48697c.f48815b).r(new v1(this));
        g.g(((e) this.f28066b).f48697c.f48817d).t();
        if (g.E(requireContext())) {
            b2();
        }
    }

    /* access modifiers changed from: protected */
    public void n3(boolean z10, FamilyCareProfileBean familyCareProfileBean) {
        if (z10) {
            ((e) this.f28066b).f48696b.f48794g.setVisibility(8);
            ((e) this.f28066b).f48696b.f48798k.setVisibility(8);
            ((e) this.f28066b).f48696b.B.setVisibility(8);
            ((e) this.f28066b).f48696b.f48806s.setVisibility(8);
            ((e) this.f28066b).f48696b.f48799l.setVisibility(8);
            ((e) this.f28066b).f48696b.f48813z.setVisibility(8);
            ((e) this.f28066b).f48696b.f48804q.setVisibility(8);
            ((e) this.f28066b).f48696b.f48795h.setVisibility(0);
            ((e) this.f28066b).f48696b.f48795h.setBlankLabel((CharSequence) String.format(getString("monthly".equals(this.f38847o.S()) ? c.h.report_profile_no_online_data_month : c.h.report_profile_no_online_data_week), new Object[]{familyCareProfileBean.getProfileName()}));
            return;
        }
        ((e) this.f28066b).f48696b.f48794g.setVisibility(0);
        ((e) this.f28066b).f48696b.f48798k.setVisibility(0);
        ((e) this.f28066b).f48696b.B.setVisibility(0);
        ((e) this.f28066b).f48696b.f48806s.setVisibility(0);
        ((e) this.f28066b).f48696b.f48799l.setVisibility(0);
        ((e) this.f28066b).f48696b.f48813z.setVisibility(0);
        ((e) this.f28066b).f48696b.f48804q.setVisibility(0);
        ((e) this.f28066b).f48696b.f48795h.setVisibility(8);
    }

    /* access modifiers changed from: protected */
    public void o2() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f38849q = arguments.getBoolean(HomeCareReportSubscribeFragment.f38868v, false);
            this.f38850r = arguments.getBoolean(HomeCareReportSubscribeFragment.f38869w, false);
        }
    }

    public void onStart() {
        super.onStart();
        ViewParent parent = ((e) this.f28066b).getRoot().getParent();
        if (parent instanceof ViewGroup) {
            ViewCompat.R1((View) parent, 2);
        }
    }

    /* access modifiers changed from: protected */
    public void r2() {
        ((e) this.f28066b).f48696b.f48812y.setVisibility(8);
        ((e) this.f28066b).f48696b.f48811x.setVisibility(8);
        ((e) this.f28066b).f48696b.A.setVisibility(8);
        ((e) this.f28066b).f48696b.f48809v.setVisibility(8);
        ((e) this.f28066b).f48696b.f48808u.setVisibility(8);
        ((e) this.f28066b).f48696b.f48789b.getRoot().setVisibility(8);
        ((e) this.f28066b).f48696b.f48790c.getRoot().setVisibility(8);
        ((e) this.f28066b).f48696b.f48791d.getRoot().setVisibility(8);
        ((e) this.f28066b).f48696b.f48805r.setVisibility(8);
        ((e) this.f28066b).f48696b.f48796i.setOnClickListener(new i1(this));
        m2(((e) this.f28066b).f48696b.f48794g);
        this.f38852t.o(new j1(this));
        ((e) this.f28066b).f48696b.f48806s.setAdapter(this.f38852t);
        this.f38853u.o(new l1(this));
        ((e) this.f28066b).f48696b.f48804q.setAdapter(this.f38853u);
    }

    /* access modifiers changed from: protected */
    public boolean v2(FamilyCareProfileBean familyCareProfileBean) {
        return (familyCareProfileBean.getVisitWebsiteList() != null && !familyCareProfileBean.getVisitWebsiteList().isEmpty()) || (familyCareProfileBean.getFilterWebsiteList() != null && !familyCareProfileBean.getFilterWebsiteList().isEmpty());
    }
}
