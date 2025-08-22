package com.tplink.apps.feature.parentalcontrols.athome.view.insights;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.formatter.l;
import com.github.mikephil.charting.highlight.d;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiClientElapsedTime;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiClientUsages;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightDpiUsedClient;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsights;
import com.tplink.apps.design.c;
import com.tplink.apps.design.chart.BarChart;
import com.tplink.apps.design.chart.j;
import com.tplink.apps.design.chart.k;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.r;
import com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileInsightsViewModel;
import com.tplink.apps.feature.parentalcontrols.athome.widget.TPBarChartTimeUsedMarkerView;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import g8.s;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import pb.b;
import sb.c;

@AndroidEntryPoint
public class DpiClientUsageFragment extends d4 {
    private r Y;
    private String Z = "";

    /* renamed from: b1  reason: collision with root package name */
    private ProfileInsights f36753b1;

    /* renamed from: i1  reason: collision with root package name */
    private ProfileDpiClientUsages f36754i1;

    /* renamed from: v1  reason: collision with root package name */
    private c f36755v1;

    class a implements com.github.mikephil.charting.listener.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f36756a;

        a(boolean z10) {
            this.f36756a = z10;
        }

        public void a(Entry entry, d dVar) {
            long selectDay = DpiClientUsageFragment.this.f36722z.getSelectDay();
            if (AtHomeInsightsModeFragment.Y.equals(DpiClientUsageFragment.this.f36722z.getDateMode())) {
                selectDay = b7.b.t0(DpiClientUsageFragment.this.f36722z.getSelectWeekStart());
            } else if (AtHomeInsightsModeFragment.Z.equals(DpiClientUsageFragment.this.f36722z.getDateMode())) {
                selectDay = DpiClientUsageFragment.this.z2().getTimeInMillis();
            }
            TPBarChartTimeUsedMarkerView tPBarChartTimeUsedMarkerView = new TPBarChartTimeUsedMarkerView(DpiClientUsageFragment.this.getContext(), DpiClientUsageFragment.this.f36722z.getDateMode(), selectDay, this.f36756a, DpiClientUsageFragment.this.G0());
            tPBarChartTimeUsedMarkerView.setChartView(((s) DpiClientUsageFragment.this.f28066b).f47577k);
            BarChart barChart = ((s) DpiClientUsageFragment.this.f28066b).f47577k;
            if (entry.d() <= 0.0f) {
                tPBarChartTimeUsedMarkerView = null;
            }
            barChart.setMarker(tPBarChartTimeUsedMarkerView);
            DpiClientUsageFragment.this.Z4(entry.d() > 0.0f);
        }

        public void b() {
            ((s) DpiClientUsageFragment.this.f28066b).f47577k.setMarker((com.github.mikephil.charting.components.d) null);
            DpiClientUsageFragment.this.Z4(false);
        }
    }

    class b extends l {
        b() {
        }

        public String h(float f10) {
            return String.valueOf(f10);
        }
    }

    private ProfileInsightDpiUsedClient V4(ProfileInsightDpiUsedClient profileInsightDpiUsedClient) {
        ProfileInsightDpiUsedClient profileInsightDpiUsedClient2 = new ProfileInsightDpiUsedClient();
        profileInsightDpiUsedClient2.setClientId(profileInsightDpiUsedClient.getClientId());
        profileInsightDpiUsedClient2.setClientName(profileInsightDpiUsedClient.getClientName());
        profileInsightDpiUsedClient2.setElapsedTime(profileInsightDpiUsedClient.getElapsedTime());
        profileInsightDpiUsedClient2.setElapsedTimeVariation(profileInsightDpiUsedClient.getElapsedTimeVariation());
        return profileInsightDpiUsedClient2;
    }

    private List<ProfileInsightDpiUsedClient> W4(List<ProfileInsightDpiUsedClient> list) {
        int y22;
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            Iterator it2 = new ArrayList(list).iterator();
            while (it2.hasNext()) {
                ProfileInsightDpiUsedClient V4 = V4((ProfileInsightDpiUsedClient) it2.next());
                int elapsedTime = V4.getElapsedTime();
                if (AtHomeInsightsModeFragment.Y.equals(this.f36722z.getDateMode())) {
                    if (N2()) {
                        y22 = g4();
                    } else {
                        elapsedTime /= 7;
                        V4.setElapsedTime(elapsedTime);
                        arrayList.add(V4);
                    }
                } else if (!AtHomeInsightsModeFragment.Z.equals(this.f36722z.getDateMode())) {
                    V4.setElapsedTime(elapsedTime);
                    arrayList.add(V4);
                } else {
                    y22 = (z2().get(2) != b7.b.K().get(2) || !M2(new Date(z2().getTimeInMillis()))) ? y2() : f4();
                }
                elapsedTime /= y22;
                V4.setElapsedTime(elapsedTime);
                arrayList.add(V4);
            }
        }
        return arrayList;
    }

    private String X4() {
        ProfileInsights profileInsights = this.f36753b1;
        if (!(profileInsights == null || profileInsights.getClientElapsedTimeList() == null || this.f36753b1.getClientElapsedTimeList().isEmpty())) {
            for (ProfileInsightDpiUsedClient next : this.f36753b1.getClientElapsedTimeList()) {
                if (this.Z.equals(next.getClientId())) {
                    return next.getClientName();
                }
            }
        }
        return "";
    }

    private ProfileDpiClientElapsedTime Y4(ProfileDpiClientUsages profileDpiClientUsages) {
        if (!(profileDpiClientUsages == null || profileDpiClientUsages.getClientsUsageList() == null || profileDpiClientUsages.getClientsUsageList().isEmpty())) {
            for (ProfileDpiClientElapsedTime next : profileDpiClientUsages.getClientsUsageList()) {
                if (Objects.equals(next.getClientId(), this.Z)) {
                    return next;
                }
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public void Z4(boolean z10) {
        ((s) this.f28066b).f47578l.setVisibility(z10 ? 8 : 0);
        if (z10) {
            ((s) this.f28066b).f47589w.setVisibility(8);
            ((s) this.f28066b).f47590x.setVisibility(8);
            return;
        }
        ProfileInsights profileInsights = this.f36753b1;
        if (profileInsights == null) {
            m5(0, (Integer) null);
        } else {
            m5(profileInsights.getTotalElapsedTime(), this.f36753b1.getElapsedTimeVariation());
        }
    }

    private void a5() {
        l5(0);
        k4(((s) this.f28066b).f47577k);
        this.Y.l(new ArrayList(), "");
        m5(0, (Integer) null);
    }

    private boolean b5() {
        String dateMode = this.f36722z.getDateMode();
        if (dateMode == null) {
            dateMode = AtHomeInsightsModeFragment.X;
        }
        return !dateMode.equals(AtHomeInsightsModeFragment.Y) ? !dateMode.equals(AtHomeInsightsModeFragment.Z) ? pd.a.z(new Date(this.f36722z.getSelectDay())) : q4() : N2();
    }

    private boolean c5(ProfileInsights profileInsights) {
        if (profileInsights == null || profileInsights.getClientElapsedTimeList() == null || profileInsights.getClientElapsedTimeList().isEmpty()) {
            return false;
        }
        for (ProfileInsightDpiUsedClient clientId : profileInsights.getClientElapsedTimeList()) {
            if (this.Z.equals(clientId.getClientId())) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String d5() {
        return getString(c.h.mp_hs_parent_control_insights_select_date_hint);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e5(ProfileInsights profileInsights) {
        O3(profileInsights, AtHomeInsightsModeFragment.X);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f5(ProfileInsights profileInsights) {
        O3(profileInsights, AtHomeInsightsModeFragment.Y);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g5(ProfileInsights profileInsights) {
        O3(profileInsights, AtHomeInsightsModeFragment.Z);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h5(ProfileDpiClientUsages profileDpiClientUsages) {
        n5(profileDpiClientUsages, true);
    }

    public static DpiClientUsageFragment i5(InsightsDateBean insightsDateBean, String str, String str2, String str3) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(AtHomeInsightsDetailTabActivity.f36725v1, insightsDateBean);
        bundle.putString(AtHomeBaseActivity.S, str);
        bundle.putString(DpiDateModeSelectActivity.V2, str2);
        bundle.putString("client_id", str3);
        DpiClientUsageFragment dpiClientUsageFragment = new DpiClientUsageFragment();
        dpiClientUsageFragment.setArguments(bundle);
        return dpiClientUsageFragment;
    }

    private void j5() {
        if (TextUtils.isEmpty(this.Z)) {
            if (!AtHomeInsightsModeFragment.X.equals(this.f36722z.getDateMode())) {
                ((s) this.f28066b).f47572f.setText(com.tplink.apps.extensions.spannable.a.H().u(" %s" + getString(c.h.parent_control_insights_daily_average), String.format("%s | ", new Object[]{getString(c.h.smart_device_all)}), "sans-serif-medium", e7.c.d(requireContext(), 16), ContextCompat.getColor(requireContext(), b.e.tpds_color_text_color_primary)));
            } else {
                ((s) this.f28066b).f47572f.setText(c.h.smart_device_all);
            }
            ((s) this.f28066b).f47580n.setVisibility(8);
            return;
        }
        String string = X4().isEmpty() ? getString(c.h.smart_device_all) : X4();
        if (!AtHomeInsightsModeFragment.X.equals(this.f36722z.getDateMode())) {
            ((s) this.f28066b).f47572f.setText(com.tplink.apps.extensions.spannable.a.H().u(" %s" + getString(c.h.parent_control_insights_daily_average), String.format("%s | ", new Object[]{string}), "sans-serif-medium", e7.c.d(requireContext(), 16), ContextCompat.getColor(requireContext(), b.e.tpds_color_text_color_primary)));
        } else {
            ((s) this.f28066b).f47572f.setText(X4());
        }
        ((s) this.f28066b).f47580n.setVisibility(0);
    }

    private void k5(boolean z10) {
        ((s) this.f28066b).f47577k.q();
        Z4(false);
        ((s) this.f28066b).f47577k.setOnChartValueSelectedListener(new a(z10));
        BarChart barChart = ((s) this.f28066b).f47577k;
        if (z10) {
            k kVar = new k(barChart, barChart.getAnimator(), barChart.getViewPortHandler());
            kVar.s(com.github.mikephil.charting.utils.k.e(2.0f));
            barChart.setRenderer(kVar);
            barChart.m(500);
            return;
        }
        j jVar = new j(barChart, barChart.getAnimator(), barChart.getViewPortHandler());
        jVar.r(com.github.mikephil.charting.utils.k.e(2.0f));
        barChart.setRenderer(jVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x00fe  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0100  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0116  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void l5(int r7) {
        /*
            r6 = this;
            r0 = 0
            if (r7 >= 0) goto L_0x0004
            r7 = r0
        L_0x0004:
            com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean r1 = r6.f36722z
            java.lang.String r1 = r1.getDateMode()
            java.lang.String r2 = "date_mode_week"
            boolean r1 = r2.equals(r1)
            r2 = 2
            if (r1 == 0) goto L_0x0023
            boolean r1 = r6.N2()
            if (r1 == 0) goto L_0x0020
            int r1 = r6.g4()
        L_0x001d:
            int r1 = r7 / r1
            goto L_0x0078
        L_0x0020:
            int r1 = r7 / 7
            goto L_0x0078
        L_0x0023:
            com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean r1 = r6.f36722z
            java.lang.String r1 = r1.getDateMode()
            java.lang.String r3 = "date_mode_month"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L_0x0060
            java.util.Calendar r1 = r6.z2()
            int r1 = r1.get(r2)
            java.util.Calendar r3 = b7.b.K()
            int r3 = r3.get(r2)
            if (r1 != r3) goto L_0x005b
            java.util.Date r1 = new java.util.Date
            java.util.Calendar r3 = r6.z2()
            long r3 = r3.getTimeInMillis()
            r1.<init>(r3)
            boolean r1 = r6.M2(r1)
            if (r1 == 0) goto L_0x005b
            int r1 = r6.f4()
            goto L_0x001d
        L_0x005b:
            int r1 = r6.y2()
            goto L_0x001d
        L_0x0060:
            java.lang.String r1 = r6.Z
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L_0x0077
            boolean r1 = r6.b5()
            if (r1 == 0) goto L_0x0077
            com.tplink.apps.data.parentalcontrols.athome.model.a r1 = r6.f36479k
            if (r1 == 0) goto L_0x0077
            int r1 = r1.v0()
            goto L_0x0078
        L_0x0077:
            r1 = r7
        L_0x0078:
            T r3 = r6.f28066b
            g8.s r3 = (g8.s) r3
            android.widget.TextView r3 = r3.f47578l
            android.content.Context r4 = r6.requireContext()
            java.lang.String r4 = b7.b.b0(r4, r1)
            r3.setText(r4)
            T r3 = r6.f28066b
            g8.s r3 = (g8.s) r3
            android.widget.TextView r3 = r3.f47578l
            java.lang.String[] r4 = new java.lang.String[r2]
            int r5 = com.tplink.apps.feature.parentalcontrols.athome.c.h.mp_hs_parent_control_online_time
            java.lang.String r5 = r6.getString(r5)
            r4[r0] = r5
            android.content.Context r5 = r6.requireContext()
            java.lang.String r1 = b7.b.c0(r5, r1)
            r5 = 1
            r4[r5] = r1
            java.lang.String r1 = com.tplink.design.util.accessibility.g.s(r4)
            r3.setContentDescription(r1)
            T r1 = r6.f28066b
            g8.s r1 = (g8.s) r1
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f47583q
            android.content.Context r3 = r6.requireContext()
            java.lang.String r3 = b7.b.b0(r3, r7)
            r1.setContentText((java.lang.String) r3)
            T r1 = r6.f28066b
            r3 = r1
            g8.s r3 = (g8.s) r3
            com.tplink.design.list.TPTwoLineItemView r3 = r3.f47583q
            java.lang.String[] r2 = new java.lang.String[r2]
            g8.s r1 = (g8.s) r1
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f47583q
            android.widget.TextView r1 = r1.getTitle()
            java.lang.CharSequence r1 = r1.getText()
            java.lang.String r1 = r1.toString()
            r2[r0] = r1
            android.content.Context r1 = r6.requireContext()
            java.lang.String r7 = b7.b.c0(r1, r7)
            r2[r5] = r7
            java.lang.String r7 = com.tplink.design.util.accessibility.g.s(r2)
            r3.setContentDescription(r7)
            T r7 = r6.f28066b
            g8.s r7 = (g8.s) r7
            com.tplink.design.list.TPTwoLineItemView r7 = r7.f47583q
            com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean r1 = r6.f36722z
            java.lang.String r1 = r1.getDateMode()
            java.lang.String r2 = "date_mode_day"
            boolean r1 = r2.equals(r1)
            r3 = 8
            if (r1 == 0) goto L_0x0100
            r1 = r3
            goto L_0x0101
        L_0x0100:
            r1 = r0
        L_0x0101:
            r7.setVisibility(r1)
            T r7 = r6.f28066b
            g8.s r7 = (g8.s) r7
            com.tplink.design.divider.MaterialDivider r7 = r7.f47576j
            com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean r1 = r6.f36722z
            java.lang.String r1 = r1.getDateMode()
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L_0x0117
            r0 = r3
        L_0x0117:
            r7.setVisibility(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.insights.DpiClientUsageFragment.l5(int):void");
    }

    private void m5(int i10, Integer num) {
        String str;
        if (num != null) {
            char c10 = 65535;
            if (num.intValue() != -1) {
                ((s) this.f28066b).f47589w.setVisibility(b5() ? 8 : 0);
                ((s) this.f28066b).f47590x.setVisibility(b5() ? 8 : 0);
                String dateMode = this.f36722z.getDateMode();
                int hashCode = dateMode.hashCode();
                if (hashCode != -829265807) {
                    if (hashCode != 63133119) {
                        if (hashCode == 1948198421 && dateMode.equals(AtHomeInsightsModeFragment.Z)) {
                            c10 = 1;
                        }
                    } else if (dateMode.equals(AtHomeInsightsModeFragment.Y)) {
                        c10 = 0;
                    }
                } else if (dateMode.equals(AtHomeInsightsModeFragment.X)) {
                    c10 = 2;
                }
                String lowerCase = getString(c10 != 0 ? c10 != 1 ? c.h.parent_control_insights_tab_day : c.h.parent_control_insights_tab_month : c.h.parent_control_insights_tab_week).toLowerCase();
                int intValue = i10 - num.intValue();
                if (intValue == 0) {
                    ((s) this.f28066b).f47589w.setVisibility(8);
                    ((s) this.f28066b).f47590x.setVisibility(8);
                    return;
                }
                int i11 = 100;
                int intValue2 = (num.intValue() * 100) / intValue;
                if (intValue2 == 0) {
                    ((s) this.f28066b).f47589w.setImageResource(c.C0330c.svg_circle_variation_same);
                    str = String.format(getString(c.h.parent_control_insights_variation_same), new Object[]{lowerCase});
                } else if (intValue2 > 0) {
                    ((s) this.f28066b).f47589w.setImageResource(c.f.mp_svg_arrow_up_circle);
                    str = getString(c.h.parent_control_insights_variation_different, String.valueOf(Math.abs(intValue2)) + "%", lowerCase);
                } else {
                    if (intValue2 >= -100) {
                        i11 = intValue2;
                    }
                    ((s) this.f28066b).f47589w.setImageResource(c.f.mp_svg_arrow_down_circle);
                    str = getString(c.h.parent_control_insights_variation_different, String.valueOf(Math.abs(i11)) + "%", lowerCase);
                }
                ((s) this.f28066b).f47590x.setText(str);
                return;
            }
        }
        ((s) this.f28066b).f47589w.setVisibility(8);
        ((s) this.f28066b).f47590x.setVisibility(8);
    }

    private void n5(ProfileDpiClientUsages profileDpiClientUsages, boolean z10) {
        if (z10) {
            this.f36754i1 = profileDpiClientUsages;
        }
        if (!TextUtils.isEmpty(this.Z)) {
            this.Y.k(this.Z);
            o5(Y4(profileDpiClientUsages));
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00a4, code lost:
        r14 = r14 - 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00d2, code lost:
        r2 = new int[r13.f36753b1.getElapsedTimeList().size()];
        r6 = new int[r0.size()];
        r7 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00e9, code lost:
        if (r7 >= r0.size()) goto L_0x0102;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00eb, code lost:
        r8 = new java.util.ArrayList(r0);
        i4(r8, r14);
        r6[r7] = ((java.lang.Integer) r8.get(r7)).intValue();
        r7 = r7 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0102, code lost:
        r7 = new java.util.ArrayList(r13.f36753b1.getElapsedTimeList());
        r8 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0118, code lost:
        if (r8 >= r13.f36753b1.getElapsedTimeList().size()) goto L_0x0132;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x011a, code lost:
        i4(r7, r14);
        r9 = ((java.lang.Integer) r7.get(r8)).intValue() - r6[r8];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x012a, code lost:
        if (r9 >= 0) goto L_0x012d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x012c, code lost:
        r9 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x012d, code lost:
        r2[r8] = r9;
        r8 = r8 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0132, code lost:
        r14 = new java.util.ArrayList();
        r8 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0142, code lost:
        if (r8 >= r13.f36753b1.getElapsedTimeList().size()) goto L_0x015f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0144, code lost:
        r14.add(new com.github.mikephil.charting.data.BarEntry(((float) r8) + 0.5f, new float[]{(float) r6[r8], (float) r2[r8]}));
        r8 = r8 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0163, code lost:
        if (n4(r7) == false) goto L_0x0171;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0169, code lost:
        if (n4(r0) != false) goto L_0x0171;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x016b, code lost:
        r2 = new java.util.ArrayList(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0171, code lost:
        r2 = new java.util.ArrayList(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x0176, code lost:
        B4(r2, ((g8.s) r13.f28066b).f47577k);
        r2 = new com.github.mikephil.charting.data.b(r14, "Online Time");
        r14 = E0(com.tplink.apps.feature.parentalcontrols.athome.c.b.parent_control_bar_chart_gradient_start);
        r3 = E0(com.tplink.apps.feature.parentalcontrols.athome.c.b.parent_control_bar_chart_gradient_end);
        r6 = E0(com.tplink.apps.feature.parentalcontrols.athome.c.b.parent_control_bar_chart_fill);
        r7 = new java.util.ArrayList();
        r7.add(new o2.a(r14, r3));
        r7.add(new o2.a(r6, r6));
        r2.H1(r7);
        r2.b2(new java.lang.String[]{"client_online", "total_online"});
        r14 = new java.util.ArrayList();
        r14.add(r2);
        r3 = new com.github.mikephil.charting.data.a((java.util.List<m2.a>) r14);
        r3.L(new com.tplink.apps.feature.parentalcontrols.athome.view.insights.DpiClientUsageFragment.b(r13));
        r3.J(false);
        r3.T(0.7f);
        k5(true);
        r2.R1(E0(com.tplink.apps.feature.parentalcontrols.athome.c.b.parent_control_bar_chart_click));
        r2.a2(0);
        ((g8.s) r13.f28066b).f47577k.setData(r3);
        r14 = ((g8.s) r13.f28066b).f47577k.getAxisLeft();
        r14.U();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x0208, code lost:
        if (com.tplink.apps.feature.parentalcontrols.athome.view.insights.AtHomeInsightsModeFragment.X.equals(r13.f36722z.getDateMode()) != false) goto L_0x0243;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x020a, code lost:
        r1 = new com.github.mikephil.charting.components.LimitLine((float) e4(r0), "avg");
        r1.z(1.0f);
        r0 = getResources();
        r2 = pb.b.e.tpds_color_text_color_primary;
        r1.y(r0.getColor(r2));
        r1.h(getResources().getColor(r2));
        r1.x(com.github.mikephil.charting.components.LimitLine.LimitLabelPosition.RIGHT_TOP);
        r1.n(5.0f, 3.0f, 0.0f);
        r14.m(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x0243, code lost:
        ((g8.s) r13.f28066b).f47577k.O();
        ((g8.s) r13.f28066b).f47577k.invalidate();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void o5(com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiClientElapsedTime r14) {
        /*
            r13 = this;
            java.util.List r0 = r13.h4()
            r1 = 0
            if (r14 != 0) goto L_0x0009
            r2 = r1
            goto L_0x000d
        L_0x0009:
            int r2 = r14.getTotalElapsedTime()
        L_0x000d:
            if (r14 != 0) goto L_0x0011
            r3 = 0
            goto L_0x0015
        L_0x0011:
            java.lang.Integer r3 = r14.getElapsedTimeVariation()
        L_0x0015:
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsights r4 = r13.f36753b1
            if (r4 != 0) goto L_0x001f
            if (r14 != 0) goto L_0x001f
            java.lang.String r4 = ""
            r13.Z = r4
        L_0x001f:
            r13.j5()
            r13.m5(r2, r3)
            r13.l5(r2)
            if (r14 == 0) goto L_0x003e
            java.util.List r2 = r14.getElapsedTimeList()
            if (r2 == 0) goto L_0x003e
            java.util.List r2 = r14.getElapsedTimeList()
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L_0x003e
            java.util.List r0 = r14.getElapsedTimeList()
        L_0x003e:
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsights r14 = r13.f36753b1
            if (r14 == 0) goto L_0x0255
            java.util.List r14 = r14.getElapsedTimeList()
            if (r14 == 0) goto L_0x0255
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsights r14 = r13.f36753b1
            java.util.List r14 = r14.getElapsedTimeList()
            if (r14 == 0) goto L_0x0062
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsights r14 = r13.f36753b1
            java.util.List r14 = r14.getElapsedTimeList()
            int r14 = r14.size()
            int r2 = r0.size()
            if (r14 == r2) goto L_0x0062
            goto L_0x0255
        L_0x0062:
            com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean r14 = r13.f36722z
            java.lang.String r14 = r14.getDateMode()
            r14.hashCode()
            int r2 = r14.hashCode()
            r3 = 2
            java.lang.String r4 = "date_mode_day"
            r5 = 1
            r6 = -1
            switch(r2) {
                case -829265807: goto L_0x008e;
                case 63133119: goto L_0x0083;
                case 1948198421: goto L_0x0078;
                default: goto L_0x0077;
            }
        L_0x0077:
            goto L_0x0096
        L_0x0078:
            java.lang.String r2 = "date_mode_month"
            boolean r14 = r14.equals(r2)
            if (r14 != 0) goto L_0x0081
            goto L_0x0096
        L_0x0081:
            r6 = r3
            goto L_0x0096
        L_0x0083:
            java.lang.String r2 = "date_mode_week"
            boolean r14 = r14.equals(r2)
            if (r14 != 0) goto L_0x008c
            goto L_0x0096
        L_0x008c:
            r6 = r5
            goto L_0x0096
        L_0x008e:
            boolean r14 = r14.equals(r4)
            if (r14 != 0) goto L_0x0095
            goto L_0x0096
        L_0x0095:
            r6 = r1
        L_0x0096:
            switch(r6) {
                case 0: goto L_0x00b1;
                case 1: goto L_0x00a6;
                case 2: goto L_0x009a;
                default: goto L_0x0099;
            }
        L_0x0099:
            goto L_0x00d0
        L_0x009a:
            boolean r14 = r13.q4()
            if (r14 == 0) goto L_0x00d0
            int r14 = r13.f4()
        L_0x00a4:
            int r14 = r14 - r5
            goto L_0x00d2
        L_0x00a6:
            boolean r14 = r13.N2()
            if (r14 == 0) goto L_0x00d0
            int r14 = r13.g4()
            goto L_0x00a4
        L_0x00b1:
            java.util.Date r14 = new java.util.Date
            com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean r2 = r13.f36722z
            long r6 = r2.getSelectDay()
            r14.<init>(r6)
            boolean r14 = pd.a.z(r14)
            if (r14 == 0) goto L_0x00d0
            java.sql.Timestamp r14 = new java.sql.Timestamp
            long r6 = java.lang.System.currentTimeMillis()
            r14.<init>(r6)
            int r14 = b7.b.R(r14)
            goto L_0x00d2
        L_0x00d0:
            r14 = 99
        L_0x00d2:
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsights r2 = r13.f36753b1
            java.util.List r2 = r2.getElapsedTimeList()
            int r2 = r2.size()
            int[] r2 = new int[r2]
            int r6 = r0.size()
            int[] r6 = new int[r6]
            r7 = r1
        L_0x00e5:
            int r8 = r0.size()
            if (r7 >= r8) goto L_0x0102
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>(r0)
            r13.i4(r8, r14)
            java.lang.Object r8 = r8.get(r7)
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r8 = r8.intValue()
            r6[r7] = r8
            int r7 = r7 + 1
            goto L_0x00e5
        L_0x0102:
            java.util.ArrayList r7 = new java.util.ArrayList
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsights r8 = r13.f36753b1
            java.util.List r8 = r8.getElapsedTimeList()
            r7.<init>(r8)
            r8 = r1
        L_0x010e:
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsights r9 = r13.f36753b1
            java.util.List r9 = r9.getElapsedTimeList()
            int r9 = r9.size()
            if (r8 >= r9) goto L_0x0132
            r13.i4(r7, r14)
            java.lang.Object r9 = r7.get(r8)
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r9 = r9.intValue()
            r10 = r6[r8]
            int r9 = r9 - r10
            if (r9 >= 0) goto L_0x012d
            r9 = r1
        L_0x012d:
            r2[r8] = r9
            int r8 = r8 + 1
            goto L_0x010e
        L_0x0132:
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            r8 = r1
        L_0x0138:
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsights r9 = r13.f36753b1
            java.util.List r9 = r9.getElapsedTimeList()
            int r9 = r9.size()
            if (r8 >= r9) goto L_0x015f
            com.github.mikephil.charting.data.BarEntry r9 = new com.github.mikephil.charting.data.BarEntry
            float r10 = (float) r8
            r11 = 1056964608(0x3f000000, float:0.5)
            float r10 = r10 + r11
            float[] r11 = new float[r3]
            r12 = r6[r8]
            float r12 = (float) r12
            r11[r1] = r12
            r12 = r2[r8]
            float r12 = (float) r12
            r11[r5] = r12
            r9.<init>((float) r10, (float[]) r11)
            r14.add(r9)
            int r8 = r8 + 1
            goto L_0x0138
        L_0x015f:
            boolean r2 = r13.n4(r7)
            if (r2 == 0) goto L_0x0171
            boolean r2 = r13.n4(r0)
            if (r2 != 0) goto L_0x0171
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>(r0)
            goto L_0x0176
        L_0x0171:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>(r7)
        L_0x0176:
            T r3 = r13.f28066b
            g8.s r3 = (g8.s) r3
            com.tplink.apps.design.chart.BarChart r3 = r3.f47577k
            r13.B4(r2, r3)
            com.github.mikephil.charting.data.b r2 = new com.github.mikephil.charting.data.b
            java.lang.String r3 = "Online Time"
            r2.<init>(r14, r3)
            int r14 = com.tplink.apps.feature.parentalcontrols.athome.c.b.parent_control_bar_chart_gradient_start
            int r14 = r13.E0(r14)
            int r3 = com.tplink.apps.feature.parentalcontrols.athome.c.b.parent_control_bar_chart_gradient_end
            int r3 = r13.E0(r3)
            int r6 = com.tplink.apps.feature.parentalcontrols.athome.c.b.parent_control_bar_chart_fill
            int r6 = r13.E0(r6)
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            o2.a r8 = new o2.a
            r8.<init>(r14, r3)
            r7.add(r8)
            o2.a r14 = new o2.a
            r14.<init>(r6, r6)
            r7.add(r14)
            r2.H1(r7)
            java.lang.String r14 = "client_online"
            java.lang.String r3 = "total_online"
            java.lang.String[] r14 = new java.lang.String[]{r14, r3}
            r2.b2(r14)
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            r14.add(r2)
            com.github.mikephil.charting.data.a r3 = new com.github.mikephil.charting.data.a
            r3.<init>((java.util.List<m2.a>) r14)
            com.tplink.apps.feature.parentalcontrols.athome.view.insights.DpiClientUsageFragment$b r14 = new com.tplink.apps.feature.parentalcontrols.athome.view.insights.DpiClientUsageFragment$b
            r14.<init>()
            r3.L(r14)
            r3.J(r1)
            r14 = 1060320051(0x3f333333, float:0.7)
            r3.T(r14)
            r13.k5(r5)
            int r14 = com.tplink.apps.feature.parentalcontrols.athome.c.b.parent_control_bar_chart_click
            int r14 = r13.E0(r14)
            r2.R1(r14)
            r2.a2(r1)
            T r14 = r13.f28066b
            g8.s r14 = (g8.s) r14
            com.tplink.apps.design.chart.BarChart r14 = r14.f47577k
            r14.setData(r3)
            T r14 = r13.f28066b
            g8.s r14 = (g8.s) r14
            com.tplink.apps.design.chart.BarChart r14 = r14.f47577k
            com.github.mikephil.charting.components.YAxis r14 = r14.getAxisLeft()
            r14.U()
            com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean r1 = r13.f36722z
            java.lang.String r1 = r1.getDateMode()
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L_0x0243
            int r0 = r13.e4(r0)
            com.github.mikephil.charting.components.LimitLine r1 = new com.github.mikephil.charting.components.LimitLine
            float r0 = (float) r0
            java.lang.String r2 = "avg"
            r1.<init>(r0, r2)
            r0 = 1065353216(0x3f800000, float:1.0)
            r1.z(r0)
            android.content.res.Resources r0 = r13.getResources()
            int r2 = pb.b.e.tpds_color_text_color_primary
            int r0 = r0.getColor(r2)
            r1.y(r0)
            android.content.res.Resources r0 = r13.getResources()
            int r0 = r0.getColor(r2)
            r1.h(r0)
            com.github.mikephil.charting.components.LimitLine$LimitLabelPosition r0 = com.github.mikephil.charting.components.LimitLine.LimitLabelPosition.RIGHT_TOP
            r1.x(r0)
            r0 = 1077936128(0x40400000, float:3.0)
            r2 = 0
            r3 = 1084227584(0x40a00000, float:5.0)
            r1.n(r3, r0, r2)
            r14.m(r1)
        L_0x0243:
            T r14 = r13.f28066b
            g8.s r14 = (g8.s) r14
            com.tplink.apps.design.chart.BarChart r14 = r14.f47577k
            r14.O()
            T r14 = r13.f28066b
            g8.s r14 = (g8.s) r14
            com.tplink.apps.design.chart.BarChart r14 = r14.f47577k
            r14.invalidate()
        L_0x0255:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.insights.DpiClientUsageFragment.o5(com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiClientElapsedTime):void");
    }

    private void p5(ProfileInsights profileInsights) {
        j5();
        k5(false);
        l5(profileInsights.getTotalElapsedTime());
        m5(profileInsights.getTotalElapsedTime(), profileInsights.getElapsedTimeVariation());
        H4(profileInsights.getElapsedTimeList(), ((s) this.f28066b).f47577k);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s4(View view) {
        if (this.f36755v1 == null) {
            this.f36755v1 = new sb.c();
        }
        if (!this.f36755v1.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/insights/DpiClientUsageFragment", "lambda$initDetailData$0", new Object[]{view}))) {
            String str = (String) view.getTag();
            if (this.Z.equals(str)) {
                this.Z = "";
                this.Y.k("");
                ProfileInsights profileInsights = this.f36753b1;
                if (profileInsights != null) {
                    O3(profileInsights, this.f36722z.getDateMode());
                }
                j5();
                return;
            }
            this.Z = str;
            o5(Y4(this.f36754i1));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t4(View view) {
        if (this.f36755v1 == null) {
            this.f36755v1 = new sb.c();
        }
        if (!this.f36755v1.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/insights/DpiClientUsageFragment", "lambda$initDetailData$1", new Object[]{view}))) {
            this.Z = "";
            this.Y.k("");
            ProfileInsights profileInsights = this.f36753b1;
            if (profileInsights != null) {
                O3(profileInsights, this.f36722z.getDateMode());
            }
            j5();
        }
    }

    /* access modifiers changed from: protected */
    public void G1() {
        ((AtHomeProfileInsightsViewModel) this.f36480l).G4().j(getViewLifecycleOwner(), new b3(this));
        ((AtHomeProfileInsightsViewModel) this.f36480l).Y4().j(getViewLifecycleOwner(), new c3(this));
        ((AtHomeProfileInsightsViewModel) this.f36480l).P4().j(getViewLifecycleOwner(), new d3(this));
        ((AtHomeProfileInsightsViewModel) this.f36480l).H4().j(getViewLifecycleOwner(), new e3(this));
    }

    /* access modifiers changed from: protected */
    public void G2() {
        ((s) this.f28066b).f47570d.setVisibility(0);
        r rVar = new r();
        this.Y = rVar;
        ((s) this.f28066b).f47573g.setAdapter(rVar);
        this.Y.j(new y2(this));
        ((s) this.f28066b).f47580n.setOnClickListener(new z2(this));
        g.g(((s) this.f28066b).f47582p.getTitleView()).h(new a3(this)).g();
        g.g(((s) this.f28066b).f47580n).g();
        a5();
        j5();
    }

    /* access modifiers changed from: protected */
    public void I3(boolean z10, boolean z11) {
        super.I3(z10, z11);
        ((s) this.f28066b).f47569c.setBlankLabel(c.k.home_care_no_data);
        int i10 = 8;
        ((s) this.f28066b).f47591y.setVisibility(8);
        RecyclerView recyclerView = ((s) this.f28066b).f47573g;
        if (!z10 && !z11) {
            i10 = 0;
        }
        recyclerView.setVisibility(i10);
    }

    /* access modifiers changed from: protected */
    public void O3(ProfileInsights profileInsights, String str) {
        this.f36753b1 = profileInsights;
        if (profileInsights == null || !str.equals(this.f36722z.getDateMode())) {
            I3(false, false);
            C1();
            return;
        }
        if (this.Z.isEmpty() || !c5(profileInsights)) {
            this.Z = "";
            p5(profileInsights);
        }
        this.Y.l(((AtHomeProfileInsightsViewModel) this.f36480l).v4(W4(profileInsights.getClientElapsedTimeList())), this.Z);
        n5(this.f36754i1, false);
        I3(false, false);
    }

    /* access modifiers changed from: protected */
    public void s1() {
        super.s1();
        if (getArguments() != null) {
            this.Z = getArguments().getString("client_id");
        }
    }

    /* access modifiers changed from: protected */
    public void u2() {
        String dateMode = this.f36722z.getDateMode();
        dateMode.hashCode();
        char c10 = 65535;
        switch (dateMode.hashCode()) {
            case -829265807:
                if (dateMode.equals(AtHomeInsightsModeFragment.X)) {
                    c10 = 0;
                    break;
                }
                break;
            case 63133119:
                if (dateMode.equals(AtHomeInsightsModeFragment.Y)) {
                    c10 = 1;
                    break;
                }
                break;
            case 1948198421:
                if (dateMode.equals(AtHomeInsightsModeFragment.Z)) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                ((AtHomeProfileInsightsViewModel) this.f36480l).F4(this.f36478j, new Date(this.f36722z.getSelectDay()), true);
                ((AtHomeProfileInsightsViewModel) this.f36480l).D4(this.f36478j, new Date(this.f36722z.getSelectDay()));
                break;
            case 1:
                Date date = new Date(this.f36722z.getSelectWeekStart());
                Date date2 = new Date(this.f36722z.getSelectWeekEnd());
                ((AtHomeProfileInsightsViewModel) this.f36480l).W4(this.f36478j, date, date2);
                ((AtHomeProfileInsightsViewModel) this.f36480l).Z4(this.f36478j, date, date2);
                break;
            case 2:
                Date date3 = new Date(this.B - 1900, this.C - 1, 1);
                Date date4 = new Date(this.B - 1900, this.C - 1, y2());
                ((AtHomeProfileInsightsViewModel) this.f36480l).O4(this.f36478j, date3, date4);
                ((AtHomeProfileInsightsViewModel) this.f36480l).Q4(this.f36478j, date3, date4);
                break;
            default:
                return;
        }
        I3(true, false);
    }
}
