package com.tplink.apps.feature.parentalcontrols.athome.view.insights;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.n;
import androidx.lifecycle.a1;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.formatter.h;
import com.github.mikephil.charting.utils.k;
import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.datepicker.CompositeDateValidator;
import com.google.android.material.datepicker.DateValidatorPointBackward;
import com.google.android.material.datepicker.DateValidatorPointForward;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightDpiUsedClient;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightWebsite;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsights;
import com.tplink.apps.design.c;
import com.tplink.apps.design.chart.BarChart;
import com.tplink.apps.design.chart.j;
import com.tplink.apps.design.widget.WeekDateSelector;
import com.tplink.apps.extensions.spannable.a;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.h3;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.i2;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.o;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.y;
import com.tplink.apps.feature.parentalcontrols.athome.bean.InsightsDateBean;
import com.tplink.apps.feature.parentalcontrols.athome.bean.analysis.ParentalControlInsightAnalysisBean;
import com.tplink.apps.feature.parentalcontrols.athome.bean.analysis.ParentalControlsAnalysis;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileInsightsViewModel;
import com.tplink.apps.feature.parentalcontrols.athome.widget.TPBarChartTimeUsedMarkerView;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.layout.TPRefreshLayout;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.util.accessibility.g;
import com.zyyoona7.wheel.WheelView;
import dagger.hilt.android.AndroidEntryPoint;
import g8.r;
import g8.x1;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.d1;
import org.jetbrains.annotations.NotNull;
import pb.b;
import z3.f;

@AndroidEntryPoint
public class AtHomeInsightsModeFragment extends c4<r, AtHomeProfileInsightsViewModel> {
    public static final String W = "date_mode";
    public static final String X = "date_mode_day";
    public static final String Y = "date_mode_week";
    public static final String Z = "date_mode_month";

    /* renamed from: b1  reason: collision with root package name */
    public static final int f36732b1 = 99;

    /* renamed from: i1  reason: collision with root package name */
    public static final int f36733i1 = 24;

    /* renamed from: v1  reason: collision with root package name */
    public static final int f36734v1 = 7;

    /* renamed from: x1  reason: collision with root package name */
    public static final int f36735x1 = 60;

    /* renamed from: y1  reason: collision with root package name */
    private static final List<Integer> f36736y1 = new ArrayList();
    private long A;
    protected Calendar B;
    private boolean C = true;
    protected boolean D = true;
    private String E = "";
    private String F = "";
    protected int G = b7.b.j0(new Timestamp(MaterialDatePicker.todayInUtcMilliseconds()));
    protected int H = (b7.b.Y(new Timestamp(MaterialDatePicker.todayInUtcMilliseconds())) + 1);
    private ParentalControlInsightAnalysisBean I;
    private long J;
    private o K;
    private y L;
    private ProfileInsights M;
    private boolean P = true;
    private com.tplink.apps.feature.parentalcontrols.athome.widget.chart.b Q = new com.tplink.apps.feature.parentalcontrols.athome.widget.chart.b();
    private sb.c S;

    /* renamed from: t  reason: collision with root package name */
    private i2 f36737t;

    /* renamed from: u  reason: collision with root package name */
    private h3 f36738u;

    /* renamed from: v  reason: collision with root package name */
    private i2 f36739v;

    /* renamed from: w  reason: collision with root package name */
    protected String f36740w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f36741x = false;
    /* access modifiers changed from: private */

    /* renamed from: y  reason: collision with root package name */
    public long f36742y;
    /* access modifiers changed from: private */

    /* renamed from: z  reason: collision with root package name */
    public long f36743z;

    class a extends h {
        a() {
        }

        /* JADX WARNING: Removed duplicated region for block: B:17:0x003a  */
        /* JADX WARNING: Removed duplicated region for block: B:27:0x0060  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.lang.String h(float r5) {
            /*
                r4 = this;
                com.tplink.apps.feature.parentalcontrols.athome.view.insights.AtHomeInsightsModeFragment r0 = com.tplink.apps.feature.parentalcontrols.athome.view.insights.AtHomeInsightsModeFragment.this
                java.lang.String r0 = r0.f36740w
                int r1 = r0.hashCode()
                r2 = -829265807(0xffffffffce926871, float:-1.2281591E9)
                r3 = 1
                if (r1 == r2) goto L_0x002d
                r2 = 63133119(0x3c355bf, float:1.1480756E-36)
                if (r1 == r2) goto L_0x0023
                r2 = 1948198421(0x741f2615, float:5.0436255E31)
                if (r1 == r2) goto L_0x0019
                goto L_0x0037
            L_0x0019:
                java.lang.String r1 = "date_mode_month"
                boolean r0 = r0.equals(r1)
                if (r0 == 0) goto L_0x0037
                r0 = r3
                goto L_0x0038
            L_0x0023:
                java.lang.String r1 = "date_mode_week"
                boolean r0 = r0.equals(r1)
                if (r0 == 0) goto L_0x0037
                r0 = 0
                goto L_0x0038
            L_0x002d:
                java.lang.String r1 = "date_mode_day"
                boolean r0 = r0.equals(r1)
                if (r0 == 0) goto L_0x0037
                r0 = 2
                goto L_0x0038
            L_0x0037:
                r0 = -1
            L_0x0038:
                if (r0 == 0) goto L_0x0060
                java.lang.String r1 = ""
                if (r0 == r3) goto L_0x004e
                r0 = 1103101952(0x41c00000, float:24.0)
                int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
                if (r0 == 0) goto L_0x004d
                r0 = 1114636288(0x42700000, float:60.0)
                float r5 = r5 * r0
                int r5 = (int) r5
                java.lang.String r5 = b7.b.w(r5)
                return r5
            L_0x004d:
                return r1
            L_0x004e:
                r0 = 1065353216(0x3f800000, float:1.0)
                float r5 = r5 + r0
                int r5 = (int) r5
                com.tplink.apps.feature.parentalcontrols.athome.view.insights.AtHomeInsightsModeFragment r0 = com.tplink.apps.feature.parentalcontrols.athome.view.insights.AtHomeInsightsModeFragment.this
                int r0 = r0.f3()
                if (r5 <= r0) goto L_0x005b
                goto L_0x005f
            L_0x005b:
                java.lang.String r1 = java.lang.String.valueOf(r5)
            L_0x005f:
                return r1
            L_0x0060:
                com.tplink.apps.feature.parentalcontrols.athome.view.insights.AtHomeInsightsModeFragment r0 = com.tplink.apps.feature.parentalcontrols.athome.view.insights.AtHomeInsightsModeFragment.this
                android.content.Context r0 = r0.requireContext()
                int r5 = (int) r5
                java.lang.String r5 = b7.b.i0(r0, r5)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.insights.AtHomeInsightsModeFragment.a.h(float):java.lang.String");
        }
    }

    class b implements com.github.mikephil.charting.listener.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ BarChart f36745a;

        b(BarChart barChart) {
            this.f36745a = barChart;
        }

        public void a(Entry entry, com.github.mikephil.charting.highlight.d dVar) {
            long L2 = AtHomeInsightsModeFragment.this.f36742y;
            if (AtHomeInsightsModeFragment.Y.equals(AtHomeInsightsModeFragment.this.f36740w)) {
                L2 = b7.b.t0(AtHomeInsightsModeFragment.this.f36743z);
            } else if (AtHomeInsightsModeFragment.Z.equals(AtHomeInsightsModeFragment.this.f36740w)) {
                L2 = AtHomeInsightsModeFragment.this.g3().getTimeInMillis();
            }
            long j10 = L2;
            Context context = AtHomeInsightsModeFragment.this.getContext();
            AtHomeInsightsModeFragment atHomeInsightsModeFragment = AtHomeInsightsModeFragment.this;
            TPBarChartTimeUsedMarkerView tPBarChartTimeUsedMarkerView = new TPBarChartTimeUsedMarkerView(context, atHomeInsightsModeFragment.f36740w, j10, atHomeInsightsModeFragment.G0());
            tPBarChartTimeUsedMarkerView.setChartView(this.f36745a);
            BarChart barChart = this.f36745a;
            if (entry.d() <= 0.0f) {
                tPBarChartTimeUsedMarkerView = null;
            }
            barChart.setMarker(tPBarChartTimeUsedMarkerView);
            AtHomeInsightsModeFragment.this.r3(entry.d() > 0.0f);
        }

        public void b() {
            this.f36745a.setMarker((com.github.mikephil.charting.components.d) null);
            AtHomeInsightsModeFragment.this.r3(false);
        }
    }

    class c extends h {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ float f36747c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ float f36748d;

        c(float f10, float f11) {
            this.f36747c = f10;
            this.f36748d = f11;
        }

        public String h(float f10) {
            StringBuilder sb2;
            String str;
            if (f10 >= this.f36747c) {
                sb2 = new StringBuilder();
                str = "60";
            } else if (f10 >= this.f36748d) {
                sb2 = new StringBuilder();
                str = "30";
            } else {
                sb2 = new StringBuilder();
                str = "0";
            }
            sb2.append(str);
            sb2.append(AtHomeInsightsModeFragment.this.getString(c.k.smart_time_picker_min));
            return sb2.toString();
        }
    }

    class d extends h {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ float f36750c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ float f36751d;

        d(float f10, float f11) {
            this.f36750c = f10;
            this.f36751d = f11;
        }

        public String h(float f10) {
            StringBuilder sb2;
            String str;
            if (f10 >= this.f36750c) {
                sb2 = new StringBuilder();
                str = "24";
            } else if (f10 >= this.f36751d) {
                sb2 = new StringBuilder();
                str = "12";
            } else {
                sb2 = new StringBuilder();
                str = "0";
            }
            sb2.append(str);
            sb2.append(AtHomeInsightsModeFragment.this.getString(c.k.common_time_hour));
            return sb2.toString();
        }
    }

    private boolean A3() {
        Calendar T2 = T2();
        T2.setTimeInMillis(this.f36743z);
        Calendar T22 = T2();
        T22.setTimeInMillis(this.A);
        return T2.get(2) == T22.get(2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A4(Long l10) {
        this.f36742y = l10.longValue();
        M4(b7.b.o(getContext(), b3(), this.f36742y));
        boolean z10 = true;
        P4(pd.a.b(new Date(this.f36742y), new Date()) >= 1);
        if (pd.a.b(new Date(h3()), new Date(this.f36742y)) < 1) {
            z10 = false;
        }
        Q4(z10);
        c3();
    }

    private boolean B3() {
        Calendar g32 = g3();
        return (g32.get(1) == Z2() && g32.get(2) == W2()) ? false : true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B4(MaterialDatePicker materialDatePicker, Long l10) {
        if (pd.a.b(new Date(l10.longValue()), new Date()) <= 6 && ((AtHomeProfileInsightsViewModel) this.f36480l).e5()) {
            this.f36742y = l10.longValue();
            M4(b7.b.o(getContext(), b3(), this.f36742y));
            boolean z10 = true;
            P4(pd.a.b(new Date(this.f36742y), new Date()) >= 1);
            if (pd.a.b(new Date(h3()), new Date(this.f36742y)) < 1) {
                z10 = false;
            }
            Q4(z10);
            c3();
        } else if (materialDatePicker.getSelection() != null && ((Long) materialDatePicker.getSelection()).longValue() < b3()) {
            V4(ParentalControlsAnalysis.LABEL_ENTRY_IAP_PARENTAL_CONTROL_TIME_LIMITS);
        }
    }

    private boolean C3() {
        String str = this.f36740w;
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -829265807:
                if (str.equals(X)) {
                    c10 = 0;
                    break;
                }
                break;
            case 63133119:
                if (str.equals(Y)) {
                    c10 = 1;
                    break;
                }
                break;
            case 1948198421:
                if (str.equals(Z)) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return pd.a.b(new Date(h3()), new Date(this.f36742y)) >= 1;
            case 1:
                return pd.a.b(new Date(h3()), new Date(this.f36743z)) >= 7;
            case 2:
                return D3();
            default:
                return false;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C4(View view, TPModalBottomSheet tPModalBottomSheet) {
        p3(x1.a(view), tPModalBottomSheet);
    }

    private boolean D3() {
        Calendar e32 = e3();
        Calendar g32 = g3();
        return (e32.get(1) == g32.get(1) && e32.get(2) == g32.get(2)) ? false : true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D4(TPModalBottomSheet tPModalBottomSheet, View view) {
        view.post(new q2(this, view, tPModalBottomSheet));
    }

    private boolean E3(Date date) {
        this.B.setTime(date);
        return this.B.get(1) == Z2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E4(String str, DialogInterface dialogInterface, int i10) {
        x1(str);
    }

    private boolean F3() {
        return X.equals(this.f36740w) && ((AtHomeProfileInsightsViewModel) this.f36480l).u0() && pd.a.b(new Date(this.f36742y), new Date()) <= 6;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F4(n nVar) {
        this.f36743z = ((Long) nVar.f9452a).longValue();
        this.A = ((Long) nVar.f9453b).longValue();
        O4();
        boolean z10 = true;
        P4(!H3());
        if (pd.a.b(new Date(h3()), new Date(this.f36743z)) < 7) {
            z10 = false;
        }
        Q4(z10);
        c3();
    }

    private boolean G3() {
        Calendar g32 = g3();
        return g32.get(2) == W2() && E3(new Date(g32.getTimeInMillis()));
    }

    public static AtHomeInsightsModeFragment G4(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(W, str);
        bundle.putString(AtHomeBaseActivity.S, str2);
        AtHomeInsightsModeFragment atHomeInsightsModeFragment = new AtHomeInsightsModeFragment();
        atHomeInsightsModeFragment.setArguments(bundle);
        return atHomeInsightsModeFragment;
    }

    private boolean H3() {
        return b7.b.n0(b3(), this.A) || this.A >= b3();
    }

    private void H4() {
        boolean z10 = true;
        Q4(true);
        String str = this.f36740w;
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -829265807:
                if (str.equals(X)) {
                    c10 = 0;
                    break;
                }
                break;
            case 63133119:
                if (str.equals(Y)) {
                    c10 = 1;
                    break;
                }
                break;
            case 1948198421:
                if (str.equals(Z)) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                this.B.setTimeInMillis(this.f36742y);
                this.f36742y = b7.b.I(this.B, 1).getTimeInMillis();
                M4(b7.b.o(getContext(), b3(), this.f36742y));
                if (pd.a.b(new Date(this.f36742y), new Date(b3())) < 1) {
                    z10 = false;
                    break;
                }
                break;
            case 1:
                this.B.setTimeInMillis(this.f36743z);
                this.f36743z = b7.b.I(this.B, 7).getTimeInMillis();
                this.A = b7.b.I(this.B, 13).getTimeInMillis();
                O4();
                z10 = true ^ H3();
                break;
            case 2:
                int i10 = this.H;
                if (i10 < 12) {
                    this.H = i10 + 1;
                } else if (i10 == 12) {
                    this.H = 1;
                    this.G++;
                }
                N4();
                z10 = B3();
                break;
            default:
                return;
        }
        P4(z10);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0091, code lost:
        if (pd.a.b(new java.util.Date(h3()), new java.util.Date(r7.f36743z)) >= 7) goto L_0x0093;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0093, code lost:
        r0 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x00d4, code lost:
        if (pd.a.b(new java.util.Date(h3()), new java.util.Date(r7.f36742y)) >= 1) goto L_0x0093;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void I4() {
        /*
            r7 = this;
            r0 = 0
            r7.C = r0
            r1 = 1
            r7.P4(r1)
            java.lang.String r2 = r7.f36740w
            r2.hashCode()
            int r3 = r2.hashCode()
            r4 = -1
            switch(r3) {
                case -829265807: goto L_0x002c;
                case 63133119: goto L_0x0021;
                case 1948198421: goto L_0x0016;
                default: goto L_0x0014;
            }
        L_0x0014:
            r2 = r4
            goto L_0x0036
        L_0x0016:
            java.lang.String r3 = "date_mode_month"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x001f
            goto L_0x0014
        L_0x001f:
            r2 = 2
            goto L_0x0036
        L_0x0021:
            java.lang.String r3 = "date_mode_week"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x002a
            goto L_0x0014
        L_0x002a:
            r2 = r1
            goto L_0x0036
        L_0x002c:
            java.lang.String r3 = "date_mode_day"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x0035
            goto L_0x0014
        L_0x0035:
            r2 = r0
        L_0x0036:
            switch(r2) {
                case 0: goto L_0x0098;
                case 1: goto L_0x0056;
                case 2: goto L_0x003b;
                default: goto L_0x0039;
            }
        L_0x0039:
            goto L_0x00d7
        L_0x003b:
            int r0 = r7.H
            if (r0 != r1) goto L_0x0049
            r0 = 12
            r7.H = r0
            int r0 = r7.G
            int r0 = r0 - r1
            r7.G = r0
            goto L_0x004e
        L_0x0049:
            if (r0 <= r1) goto L_0x004e
            int r0 = r0 - r1
            r7.H = r0
        L_0x004e:
            r7.N4()
            boolean r0 = r7.D3()
            goto L_0x0094
        L_0x0056:
            java.util.Calendar r2 = r7.B
            long r5 = r7.f36743z
            r2.setTimeInMillis(r5)
            java.util.Calendar r2 = r7.B
            r3 = -7
            java.util.Calendar r2 = b7.b.I(r2, r3)
            long r2 = r2.getTimeInMillis()
            r7.f36743z = r2
            java.util.Calendar r2 = r7.B
            java.util.Calendar r2 = b7.b.I(r2, r4)
            long r2 = r2.getTimeInMillis()
            r7.A = r2
            r7.O4()
            java.util.Date r2 = new java.util.Date
            long r3 = r7.h3()
            r2.<init>(r3)
            java.util.Date r3 = new java.util.Date
            long r4 = r7.f36743z
            r3.<init>(r4)
            long r2 = pd.a.b(r2, r3)
            r4 = 7
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 < 0) goto L_0x0094
        L_0x0093:
            r0 = r1
        L_0x0094:
            r7.Q4(r0)
            goto L_0x00d7
        L_0x0098:
            java.util.Calendar r2 = r7.B
            long r5 = r7.f36742y
            r2.setTimeInMillis(r5)
            java.util.Calendar r2 = r7.B
            java.util.Calendar r2 = b7.b.I(r2, r4)
            long r2 = r2.getTimeInMillis()
            r7.f36742y = r2
            android.content.Context r2 = r7.getContext()
            long r3 = r7.b3()
            long r5 = r7.f36742y
            java.lang.String r2 = b7.b.o(r2, r3, r5)
            r7.M4(r2)
            java.util.Date r2 = new java.util.Date
            long r3 = r7.h3()
            r2.<init>(r3)
            java.util.Date r3 = new java.util.Date
            long r4 = r7.f36742y
            r3.<init>(r4)
            long r2 = pd.a.b(r2, r3)
            r4 = 1
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 < 0) goto L_0x0094
            goto L_0x0093
        L_0x00d7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.insights.AtHomeInsightsModeFragment.I4():void");
    }

    private void J4(BarChart barChart, List<Integer> list) {
        float f10;
        YAxis axisLeft = barChart.getAxisLeft();
        axisLeft.r0(3, true);
        float f11 = 1.0f;
        axisLeft.c0(1.0f);
        if (z3(list)) {
            f10 = 0.5f;
        } else if (X.equals(this.f36740w) || (Y.equals(this.f36740w) && !this.f36741x && ((AtHomeProfileInsightsViewModel) this.f36480l).f5())) {
            f11 = 60.0f;
            axisLeft.c0(60.0f);
            f10 = 30.0f;
        } else {
            f11 = 1440.0f;
            axisLeft.c0(1440.0f);
            f10 = 720.0f;
        }
        axisLeft.u0(X.equals(this.f36740w) ? new c(f11, f10) : new d(f11, f10));
    }

    private void K4() {
        a.c cVar;
        int i10;
        int i11;
        boolean z10;
        String str;
        int i12;
        Context context;
        com.tplink.apps.extensions.spannable.a aVar;
        TextView textView;
        a.c cVar2;
        int i13;
        int i14;
        boolean z11;
        String str2;
        int i15;
        Context context2;
        com.tplink.apps.extensions.spannable.a aVar2;
        TextView textView2;
        int i16 = 8;
        if (Y.equals(this.f36740w)) {
            ((r) this.f28066b).f47552w.setVisibility((this.f36741x || ((AtHomeProfileInsightsViewModel) this.f36480l).f5()) ? 0 : 8);
            ((r) this.f28066b).H.setVisibility((this.f36741x || ((AtHomeProfileInsightsViewModel) this.f36480l).f5()) ? 8 : 0);
            if (((AtHomeProfileInsightsViewModel) this.f36480l).D0()) {
                ((r) this.f28066b).H.setCompoundDrawablesRelativeWithIntrinsicBounds(0, c.g.mp_hs_ill_parent_control_homecare_guide_empty, 0, 0);
                textView2 = ((r) this.f28066b).H;
                aVar2 = com.tplink.apps.extensions.spannable.a.H();
                context2 = requireContext();
                i15 = c.h.mp_hs_parent_control_homecare_unlock_insights;
                str2 = H0(c.h.mp_hs_parent_control_homecare_unlock_insights_gotobilling);
                z11 = true;
                i14 = B0(16842907);
                i13 = B0(b.c.textColorLinkVariant);
                cVar2 = new i2(this);
            } else {
                textView2 = ((r) this.f28066b).H;
                aVar2 = com.tplink.apps.extensions.spannable.a.H();
                context2 = requireContext();
                i15 = c.h.parent_control_insights_upgrade_to_unlock_tips_week;
                str2 = H0(((AtHomeProfileInsightsViewModel) this.f36480l).m0());
                z11 = true;
                i14 = B0(16842907);
                i13 = B0(b.c.textColorLinkVariant);
                cVar2 = new j2(this);
            }
            textView2.setText(aVar2.r(context2, i15, str2, z11, i14, i13, cVar2));
            if (this.f36741x || !((AtHomeProfileInsightsViewModel) this.f36480l).f5()) {
                ((r) this.f28066b).f47555z.setVisibility(0);
                ((r) this.f28066b).f47553x.setVisibility(0);
                ((r) this.f28066b).G.setVisibility(0);
                ((r) this.f28066b).f47538i.setVisibility(8);
                ((r) this.f28066b).f47536g.setVisibility(8);
                ((r) this.f28066b).f47537h.setOnClickListener(new o2(this));
                ((r) this.f28066b).H.setMovementMethod(com.tplink.apps.extensions.spannable.a.H().I());
                ((r) this.f28066b).f47539j.setMovementMethod(com.tplink.apps.extensions.spannable.a.H().I());
                ((r) this.f28066b).f47545p.setText(getString(c.h.parent_control_dpi_free_upgrade_note, H0(((AtHomeProfileInsightsViewModel) this.f36480l).Z())));
            }
            ((r) this.f28066b).f47555z.setVisibility(8);
            ((r) this.f28066b).f47553x.setVisibility(8);
            ((r) this.f28066b).G.setVisibility(8);
            textView = ((r) this.f28066b).f47539j;
            aVar = com.tplink.apps.extensions.spannable.a.H();
            context = requireContext();
            i12 = c.h.parent_control_insights_upgrade_to_unlock_tips_day;
            str = H0(((AtHomeProfileInsightsViewModel) this.f36480l).m0());
            z10 = true;
            i11 = B0(16842907);
            i10 = B0(b.c.textColorLinkVariant);
            cVar = new k2(this);
        } else if (Z.equals(this.f36740w)) {
            ((r) this.f28066b).f47552w.setVisibility(this.f36741x ? 0 : 8);
            TextView textView3 = ((r) this.f28066b).H;
            if (!this.f36741x) {
                i16 = 0;
            }
            textView3.setVisibility(i16);
            if (((AtHomeProfileInsightsViewModel) this.f36480l).D0()) {
                ((r) this.f28066b).H.setCompoundDrawablesRelativeWithIntrinsicBounds(0, c.g.mp_hs_ill_parent_control_homecare_guide_empty, 0, 0);
                textView = ((r) this.f28066b).H;
                aVar = com.tplink.apps.extensions.spannable.a.H();
                context = requireContext();
                i12 = c.h.mp_hs_parent_control_homecare_unlock_insights;
                str = H0(c.h.mp_hs_parent_control_homecare_unlock_insights_gotobilling);
                z10 = true;
                i11 = B0(16842907);
                i10 = B0(b.c.textColorLinkVariant);
                cVar = new l2(this);
            } else {
                textView = ((r) this.f28066b).H;
                aVar = com.tplink.apps.extensions.spannable.a.H();
                context = requireContext();
                i12 = c.h.parent_control_insights_upgrade_to_unlock_tips_month;
                str = H0(((AtHomeProfileInsightsViewModel) this.f36480l).m0());
                z10 = true;
                i11 = B0(16842907);
                i10 = B0(b.c.textColorLinkVariant);
                cVar = new m2(this);
            }
        } else {
            ((r) this.f28066b).f47555z.setVisibility(this.f36741x ? 0 : 8);
            ((r) this.f28066b).f47553x.setVisibility(8);
            ((r) this.f28066b).G.setVisibility(8);
            textView = ((r) this.f28066b).f47539j;
            aVar = com.tplink.apps.extensions.spannable.a.H();
            context = requireContext();
            i12 = c.h.parent_control_insights_upgrade_to_unlock_tips_day;
            str = H0(((AtHomeProfileInsightsViewModel) this.f36480l).m0());
            z10 = true;
            i11 = B0(16842907);
            i10 = B0(b.c.textColorLinkVariant);
            cVar = new n2(this);
        }
        textView.setText(aVar.r(context, i12, str, z10, i11, i10, cVar));
        ((r) this.f28066b).f47537h.setOnClickListener(new o2(this));
        ((r) this.f28066b).H.setMovementMethod(com.tplink.apps.extensions.spannable.a.H().I());
        ((r) this.f28066b).f47539j.setMovementMethod(com.tplink.apps.extensions.spannable.a.H().I());
        ((r) this.f28066b).f47545p.setText(getString(c.h.parent_control_dpi_free_upgrade_note, H0(((AtHomeProfileInsightsViewModel) this.f36480l).Z())));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L3(x1 x1Var, TPModalBottomSheet tPModalBottomSheet, View view) {
        if (this.S == null) {
            this.S = new sb.c();
        }
        if (!this.S.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/insights/AtHomeInsightsModeFragment", "lambda$handleMonthPicker$26", new Object[]{view}))) {
            this.G = x1Var.f47725c.getSelectedYear();
            this.H = x1Var.f47725c.getSelectedMonth();
            N4();
            P4(B3());
            Q4(D3());
            c3();
            tPModalBottomSheet.dismiss();
        }
    }

    private void L4(int i10) {
        int i11;
        int f32;
        if (i10 < 0) {
            i10 = 0;
        }
        if (Y.equals(this.f36740w)) {
            if (H3()) {
                f32 = V2();
            } else {
                i11 = i10 / 7;
                ((r) this.f28066b).A.setVisibility(0);
                ((r) this.f28066b).A.setText(b7.b.b0(requireContext(), i11));
                this.E = b7.b.c0(requireContext(), i11);
                ((r) this.f28066b).G.setContentText(b7.b.b0(requireContext(), i10));
                g.g(((r) this.f28066b).G).r(new p2(this, i10));
            }
        } else if (Z.equals(this.f36740w)) {
            f32 = (g3().get(2) != W2() || !E3(new Date(g3().getTimeInMillis()))) ? f3() : U2();
        } else {
            i11 = i10;
            ((r) this.f28066b).A.setVisibility(0);
            ((r) this.f28066b).A.setText(b7.b.b0(requireContext(), i11));
            this.E = b7.b.c0(requireContext(), i11);
            ((r) this.f28066b).G.setContentText(b7.b.b0(requireContext(), i10));
            g.g(((r) this.f28066b).G).r(new p2(this, i10));
        }
        i11 = i10 / f32;
        ((r) this.f28066b).A.setVisibility(0);
        ((r) this.f28066b).A.setText(b7.b.b0(requireContext(), i11));
        this.E = b7.b.c0(requireContext(), i11);
        ((r) this.f28066b).G.setContentText(b7.b.b0(requireContext(), i10));
        g.g(((r) this.f28066b).G).r(new p2(this, i10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M3(Long l10, View view) {
        if (this.S == null) {
            this.S = new sb.c();
        }
        if (!this.S.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/insights/AtHomeInsightsModeFragment", "lambda$handleSetFreeGuideViewVisibility$18", new Object[]{view}))) {
            ((AtHomeProfileInsightsViewModel) this.f36480l).B5(this.f36478j, l10);
            ((r) this.f28066b).f47543n.setVisibility(8);
        }
    }

    private void M4(String str) {
        ((r) this.f28066b).f47540k.setTitle(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String N3() {
        return getString(c.h.mp_hs_parent_control_insights_select_date_hint);
    }

    private void N4() {
        String format;
        Calendar g32 = g3();
        if (g32.get(2) != W2() || !E3(new Date(g32.getTimeInMillis()))) {
            format = new SimpleDateFormat(g32.get(1) == Z2() ? "MMMM" : "MMM, yyyy", Locale.getDefault()).format(new Date(this.G - 1900, this.H - 1, 1));
        } else {
            format = getString(c.k.m6_monthly_report_this_month);
        }
        M4(format);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String O3() {
        return "";
    }

    private void O4() {
        String str;
        if (H3()) {
            str = getString(c.h.parent_control_insights_this_week);
        } else {
            Date date = new Date(b7.b.t0(this.f36743z));
            Date date2 = new Date(b7.b.t0(this.A));
            String str2 = E3(date) == E3(date2) ? "MMM dd - " : "MMM dd, yyyy - ";
            String str3 = A3() ? "dd" : "MMM dd";
            if (!E3(date2)) {
                str3 = str3 + ", yyyy";
            }
            str = new SimpleDateFormat(str2, Locale.getDefault()).format(date) + new SimpleDateFormat(str3, Locale.getDefault()).format(date2);
        }
        M4(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String P3() {
        return getString(c.h.mp_hs_parent_control_insights_show_detail_hint);
    }

    private void P4(boolean z10) {
        if (!((AtHomeProfileInsightsViewModel) this.f36480l).d5()) {
            z10 = false;
        }
        this.C = !z10;
        ((r) this.f28066b).f47540k.setEndOptionIcon(z10 ? c.C0330c.mp_hs_svg_date_select_arrow_end_availeble : c.C0330c.mp_hs_svg_date_select_arrow_end_unavaileble);
        ((r) this.f28066b).f47540k.setEndOptionEnable(z10);
        ((r) this.f28066b).f47540k.setEndContentDescription(getString(c.k.common_next));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String Q3() {
        return g.s(((r) this.f28066b).f47554y.getText().toString(), this.E, this.F);
    }

    private void Q4(boolean z10) {
        if (!((AtHomeProfileInsightsViewModel) this.f36480l).d5()) {
            z10 = false;
        }
        ((r) this.f28066b).f47540k.setStartOptionIcon(z10 ? c.C0330c.mp_hs_svg_date_select_arrow_start_availeble : c.C0330c.mp_hs_svg_date_select_arrow_start_unavaileble);
        ((r) this.f28066b).f47540k.setStartOptionEnable(z10);
        ((r) this.f28066b).f47540k.setStartContentDescription(getString(c.k.talkback_prev));
    }

    private void R2() {
        int i10;
        BarChart barChart;
        if (((r) this.f28066b).f47538i.getVisibility() == 0) {
            barChart = ((r) this.f28066b).f47536g;
            i10 = 2;
        } else {
            barChart = ((r) this.f28066b).f47536g;
            i10 = 1;
        }
        barChart.setImportantForAccessibility(i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String R3() {
        return getString(c.h.mp_hs_parent_control_insights_show_detail_hint);
    }

    private void R4(int i10, Integer num) {
        String str;
        String string;
        this.F = "";
        if (num != null) {
            char c10 = 65535;
            if (num.intValue() != -1) {
                ((r) this.f28066b).J.setVisibility(this.C ? 8 : 0);
                ((r) this.f28066b).K.setVisibility(this.C ? 8 : 0);
                String str2 = this.f36740w;
                int hashCode = str2.hashCode();
                if (hashCode != -829265807) {
                    if (hashCode != 63133119) {
                        if (hashCode == 1948198421 && str2.equals(Z)) {
                            c10 = 1;
                        }
                    } else if (str2.equals(Y)) {
                        c10 = 0;
                    }
                } else if (str2.equals(X)) {
                    c10 = 2;
                }
                String lowerCase = getString(c10 != 0 ? c10 != 1 ? c.h.parent_control_insights_tab_day : c.h.parent_control_insights_tab_month : c.h.parent_control_insights_tab_week).toLowerCase();
                int intValue = i10 - num.intValue();
                if (intValue == 0) {
                    ((r) this.f28066b).J.setVisibility(8);
                    ((r) this.f28066b).K.setVisibility(8);
                    return;
                }
                int i11 = 100;
                int intValue2 = (num.intValue() * 100) / intValue;
                if (intValue2 == 0) {
                    ((r) this.f28066b).J.setImageResource(c.C0330c.svg_circle_variation_same);
                    str = String.format(getString(c.h.parent_control_insights_variation_same), new Object[]{lowerCase});
                    this.F = str;
                } else {
                    if (intValue2 > 0) {
                        ((r) this.f28066b).J.setImageResource(c.f.mp_svg_arrow_up_circle);
                        int i12 = c.h.parent_control_insights_variation_different;
                        str = getString(i12, Math.abs(intValue2) + "%", lowerCase);
                        string = getString(i12, getString(c.h.mp_hs_parent_control_increased_percent, Integer.valueOf(intValue2)), lowerCase);
                    } else {
                        if (intValue2 >= -100) {
                            i11 = intValue2;
                        }
                        ((r) this.f28066b).J.setImageResource(c.f.mp_svg_arrow_down_circle);
                        int i13 = c.h.parent_control_insights_variation_different;
                        str = getString(i13, Math.abs(i11) + "%", lowerCase);
                        string = getString(i13, getString(c.h.mp_hs_parent_control_decreased_percent, Integer.valueOf(Math.abs(i11))), lowerCase);
                    }
                    this.F = string;
                }
                ((r) this.f28066b).K.setText(str);
                return;
            }
        }
        ((r) this.f28066b).J.setVisibility(8);
        ((r) this.f28066b).K.setVisibility(8);
    }

    private int S2(List<Integer> list) {
        if (list.isEmpty()) {
            return 0;
        }
        int i10 = 0;
        int i11 = 0;
        for (Integer intValue : list) {
            int intValue2 = intValue.intValue();
            if (intValue2 < 0) {
                intValue2 = 0;
            } else if (intValue2 > 0) {
                i10++;
            }
            i11 += intValue2;
        }
        if (i10 == 0) {
            return 0;
        }
        return Math.round(((float) i11) / ((float) i10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String S3() {
        return getString(c.h.mp_hs_parent_control_insights_show_detail_hint);
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x004c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void S4() {
        /*
            r4 = this;
            java.lang.String r0 = r4.f36740w
            int r1 = r0.hashCode()
            r2 = -829265807(0xffffffffce926871, float:-1.2281591E9)
            r3 = 1
            if (r1 == r2) goto L_0x002b
            r2 = 63133119(0x3c355bf, float:1.1480756E-36)
            if (r1 == r2) goto L_0x0021
            r2 = 1948198421(0x741f2615, float:5.0436255E31)
            if (r1 == r2) goto L_0x0017
            goto L_0x0035
        L_0x0017:
            java.lang.String r1 = "date_mode_month"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0035
            r0 = r3
            goto L_0x0036
        L_0x0021:
            java.lang.String r1 = "date_mode_week"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0035
            r0 = 0
            goto L_0x0036
        L_0x002b:
            java.lang.String r1 = "date_mode_day"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0035
            r0 = 2
            goto L_0x0036
        L_0x0035:
            r0 = -1
        L_0x0036:
            if (r0 == 0) goto L_0x004c
            if (r0 == r3) goto L_0x0048
            R r0 = r4.f36480l
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileInsightsViewModel r0 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileInsightsViewModel) r0
            boolean r0 = r0.d5()
            if (r0 == 0) goto L_0x004f
            r4.T4()
            goto L_0x004f
        L_0x0048:
            r4.U4()
            goto L_0x004f
        L_0x004c:
            r4.W4()
        L_0x004f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.insights.AtHomeInsightsModeFragment.S4():void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String T3() {
        return getString(c.h.mp_hs_parent_control_insights_show_detail_hint);
    }

    private void T4() {
        com.google.android.material.datepicker.h hVar;
        MaterialDatePicker<Long> materialDatePicker;
        if (this.f36741x) {
            materialDatePicker = MaterialDatePicker.g.d().i(0).n(Long.valueOf(this.f36742y)).g(new CalendarConstraints.b().e(h3()).b(b3()).d(this.f36742y).f(CompositeDateValidator.d(Arrays.asList(new CalendarConstraints.DateValidator[]{DateValidatorPointForward.b(h3()), DateValidatorPointBackward.b(b3())}))).a()).a();
            hVar = new g2(this);
        } else {
            materialDatePicker = MaterialDatePicker.g.d().i(0).n(Long.valueOf(this.f36742y)).g(new CalendarConstraints.b().e(b3()).b(b3()).d(b3()).f(DateValidatorPointBackward.b(b3())).a()).a();
            hVar = new r2(this, materialDatePicker);
        }
        materialDatePicker.addOnPositiveButtonClickListener(hVar);
        materialDatePicker.show(getChildFragmentManager(), "MaterialDatePicker");
        if (G0() != null) {
            G0().i(getChildFragmentManager(), materialDatePicker);
        }
    }

    private int U2() {
        this.B.setTime(T2().getTime());
        return b7.b.S(new Date(this.B.getTimeInMillis()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String U3() {
        return getString(c.h.mp_hs_parent_control_insights_show_detail_hint);
    }

    private void U4() {
        if (this.f36741x) {
            new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).h(false).A(c.f.mp_svg_date).z(false).m(c.f.mp_svg_cross_circle_surface).j(c.k.common_close).f(c.e.sheet_parent_control_month_picker).g(new k1(this)).L(getChildFragmentManager(), "TPModalBottomSheet");
        }
    }

    private int V2() {
        this.B.setTime(T2().getTime());
        return b7.b.T(new Date(this.B.getTimeInMillis()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V3(View view) {
        if (this.S == null) {
            this.S = new sb.c();
        }
        if (!this.S.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/insights/AtHomeInsightsModeFragment", "lambda$initDetailView$10", new Object[]{view}))) {
            m3();
        }
    }

    private void V4(String str) {
        new x2.b(requireContext()).n(H0(((AtHomeProfileInsightsViewModel) this.f36480l).n0())).B(c.k.home_care_upgrade, new z0(this, str)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    private int W2() {
        return i3().get(2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W3(View view) {
        if (this.S == null) {
            this.S = new sb.c();
        }
        if (!this.S.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/insights/AtHomeInsightsModeFragment", "lambda$initDetailView$11", new Object[]{view}))) {
            k3(DpiDateModeSelectActivity.M3, "");
        }
    }

    @SuppressLint({"RestrictedApi"})
    private void W4() {
        if (this.f36741x) {
            this.B.setTimeInMillis(b3());
            this.B = b7.b.J(this.B, -12);
            MaterialDatePicker a10 = MaterialDatePicker.g.c(new WeekDateSelector()).i(0).n(new n(Long.valueOf(this.f36743z), Long.valueOf(this.A))).g(new CalendarConstraints.b().e(this.B.getTimeInMillis()).b(b3()).d(this.f36743z).f(CompositeDateValidator.d(Arrays.asList(new CalendarConstraints.DateValidator[]{DateValidatorPointForward.b(h3()), DateValidatorPointBackward.b(b3())}))).a()).a();
            a10.show(getChildFragmentManager(), "MaterialDatePicker");
            a10.addOnPositiveButtonClickListener(new n1(this));
            if (G0() != null) {
                G0().i(getChildFragmentManager(), a10);
            }
        }
    }

    private long X2() {
        int T = b7.b.T(new Date(this.B.getTimeInMillis())) - 1;
        return (T == 6 ? this.B : b7.b.I(this.B, 6 - T)).getTimeInMillis();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X3(View view) {
        if (this.S == null) {
            this.S = new sb.c();
        }
        if (!this.S.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/insights/AtHomeInsightsModeFragment", "lambda$initDetailView$12", new Object[]{view}))) {
            k3(DpiDateModeSelectActivity.E4, (String) view.getTag());
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0058, code lost:
        r4 = r4 - 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x008a, code lost:
        if (r1.equals(((g8.r) r0.f28066b).f47536g) == false) goto L_0x008d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x008d, code lost:
        r3 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x008e, code lost:
        o3(r2, r3);
        r9 = S2(r2);
        J4(r1, r2);
        r4 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x009d, code lost:
        if (r4 >= r2.size()) goto L_0x00be;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x009f, code lost:
        r5 = r2.get(r4).intValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00a9, code lost:
        if (r4 <= r3) goto L_0x00ae;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00ab, code lost:
        if (r5 == 0) goto L_0x00ae;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00ad, code lost:
        r5 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00ae, code lost:
        r10.add(new com.github.mikephil.charting.data.BarEntry(((float) r4) + 0.5f, (float) r5));
        r4 = r4 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00be, code lost:
        r2 = new com.github.mikephil.charting.data.b(r10, com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta.ANDROID);
        r2.a2(255);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00d0, code lost:
        if (X.equals(r0.f36740w) == false) goto L_0x00e2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00d2, code lost:
        com.tplink.apps.design.chart.f.c(requireContext(), r2, com.tplink.apps.feature.parentalcontrols.athome.c.i.Widget_MP_BarDataSet_OverAverage, G0());
        r17 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00e2, code lost:
        r17 = r9;
        com.tplink.apps.design.chart.f.d(requireContext(), r2, r10, com.tplink.apps.feature.parentalcontrols.athome.c.i.Widget_MP_BarDataSet_Common, com.tplink.apps.feature.parentalcontrols.athome.c.i.Widget_MP_BarDataSet_OverAverage, r9, G0());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00f8, code lost:
        r3 = new com.github.mikephil.charting.data.a(r2);
        r3.J(false);
        com.tplink.apps.design.chart.f.e(requireContext(), r3, com.tplink.apps.feature.parentalcontrols.athome.c.i.Widget_MP_BarData);
        r3.K(true);
        r3.T(0.7f);
        r2 = r19.getAxisLeft();
        r2.U();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x011f, code lost:
        if (r0.f36741x == false) goto L_0x0161;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0127, code lost:
        if (X.equals(r0.f36740w) != false) goto L_0x0161;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0129, code lost:
        r5 = r17;
        r4 = new com.github.mikephil.charting.components.LimitLine((float) r5, "avg");
        r4.z(1.0f);
        r6 = getResources();
        r7 = pb.b.e.tpds_color_text_color_primary;
        r4.y(r6.getColor(r7));
        r4.h(getResources().getColor(r7));
        r4.x(com.github.mikephil.charting.components.LimitLine.LimitLabelPosition.RIGHT_TOP);
        r4.n(5.0f, 3.0f, 0.0f);
        r2.m(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0161, code lost:
        r5 = r17;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0163, code lost:
        r1.setData(r3);
        r19.invalidate();
        r0.Q.k(r5);
        r0.Q.l(r10);
        r0.Q.m(r0.f36740w);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x0180, code lost:
        if (Y.equals(r0.f36740w) == false) goto L_0x018e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0182, code lost:
        r2 = r0.Q;
        r3 = b7.b.t0(r0.f36743z);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x018a, code lost:
        r2.n(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0194, code lost:
        if (Z.equals(r0.f36740w) == false) goto L_0x01a1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0196, code lost:
        r2 = r0.Q;
        r3 = g3().getTimeInMillis();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x01a1, code lost:
        r0.Q.i(requireContext(), r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x01aa, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void X4(com.tplink.apps.design.chart.BarChart r19, java.util.List<java.lang.Integer> r20) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            if (r2 != 0) goto L_0x000d
            java.util.List r2 = r18.a3()
            goto L_0x0013
        L_0x000d:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>(r2)
            r2 = r3
        L_0x0013:
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.lang.String r3 = r0.f36740w
            r3.hashCode()
            int r4 = r3.hashCode()
            java.lang.String r11 = "date_mode_month"
            java.lang.String r12 = "date_mode_week"
            java.lang.String r13 = "date_mode_day"
            r14 = 0
            r15 = 1
            r5 = -1
            switch(r4) {
                case -829265807: goto L_0x0040;
                case 63133119: goto L_0x0037;
                case 1948198421: goto L_0x002e;
                default: goto L_0x002d;
            }
        L_0x002d:
            goto L_0x0048
        L_0x002e:
            boolean r3 = r3.equals(r11)
            if (r3 != 0) goto L_0x0035
            goto L_0x0048
        L_0x0035:
            r5 = 2
            goto L_0x0048
        L_0x0037:
            boolean r3 = r3.equals(r12)
            if (r3 != 0) goto L_0x003e
            goto L_0x0048
        L_0x003e:
            r5 = r15
            goto L_0x0048
        L_0x0040:
            boolean r3 = r3.equals(r13)
            if (r3 != 0) goto L_0x0047
            goto L_0x0048
        L_0x0047:
            r5 = r14
        L_0x0048:
            r3 = 99
            switch(r5) {
                case 0: goto L_0x0065;
                case 1: goto L_0x005a;
                case 2: goto L_0x004e;
                default: goto L_0x004d;
            }
        L_0x004d:
            goto L_0x007f
        L_0x004e:
            boolean r4 = r18.G3()
            if (r4 == 0) goto L_0x007f
            int r4 = r18.U2()
        L_0x0058:
            int r4 = r4 - r15
            goto L_0x0080
        L_0x005a:
            boolean r4 = r18.H3()
            if (r4 == 0) goto L_0x007f
            int r4 = r18.V2()
            goto L_0x0058
        L_0x0065:
            long r4 = r18.b3()
            long r6 = r0.f36742y
            boolean r4 = b7.b.n0(r4, r6)
            if (r4 == 0) goto L_0x007f
            java.sql.Timestamp r4 = new java.sql.Timestamp
            long r5 = java.lang.System.currentTimeMillis()
            r4.<init>(r5)
            int r4 = b7.b.R(r4)
            goto L_0x0080
        L_0x007f:
            r4 = r3
        L_0x0080:
            T r5 = r0.f28066b
            g8.r r5 = (g8.r) r5
            com.tplink.apps.design.chart.BarChart r5 = r5.f47536g
            boolean r5 = r1.equals(r5)
            if (r5 == 0) goto L_0x008d
            goto L_0x008e
        L_0x008d:
            r3 = r4
        L_0x008e:
            r0.o3(r2, r3)
            int r9 = r0.S2(r2)
            r0.J4(r1, r2)
            r4 = r14
        L_0x0099:
            int r5 = r2.size()
            if (r4 >= r5) goto L_0x00be
            java.lang.Object r5 = r2.get(r4)
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            if (r4 <= r3) goto L_0x00ae
            if (r5 == 0) goto L_0x00ae
            r5 = r14
        L_0x00ae:
            com.github.mikephil.charting.data.BarEntry r6 = new com.github.mikephil.charting.data.BarEntry
            float r7 = (float) r4
            r8 = 1056964608(0x3f000000, float:0.5)
            float r7 = r7 + r8
            float r5 = (float) r5
            r6.<init>((float) r7, (float) r5)
            r10.add(r6)
            int r4 = r4 + 1
            goto L_0x0099
        L_0x00be:
            com.github.mikephil.charting.data.b r2 = new com.github.mikephil.charting.data.b
            java.lang.String r3 = "1"
            r2.<init>(r10, r3)
            r3 = 255(0xff, float:3.57E-43)
            r2.a2(r3)
            java.lang.String r3 = r0.f36740w
            boolean r3 = r13.equals(r3)
            if (r3 == 0) goto L_0x00e2
            android.content.Context r3 = r18.requireContext()
            int r4 = com.tplink.apps.feature.parentalcontrols.athome.c.i.Widget_MP_BarDataSet_OverAverage
            com.tplink.apps.architecture.lifecycle.a$e r5 = r18.G0()
            com.tplink.apps.design.chart.f.c(r3, r2, r4, r5)
            r17 = r9
            goto L_0x00f8
        L_0x00e2:
            android.content.Context r3 = r18.requireContext()
            int r6 = com.tplink.apps.feature.parentalcontrols.athome.c.i.Widget_MP_BarDataSet_Common
            int r7 = com.tplink.apps.feature.parentalcontrols.athome.c.i.Widget_MP_BarDataSet_OverAverage
            com.tplink.apps.architecture.lifecycle.a$e r16 = r18.G0()
            r4 = r2
            r5 = r10
            r8 = r9
            r17 = r9
            r9 = r16
            com.tplink.apps.design.chart.f.d(r3, r4, r5, r6, r7, r8, r9)
        L_0x00f8:
            com.github.mikephil.charting.data.a r3 = new com.github.mikephil.charting.data.a
            m2.a[] r4 = new m2.a[r15]
            r4[r14] = r2
            r3.<init>((m2.a[]) r4)
            r3.J(r14)
            android.content.Context r2 = r18.requireContext()
            int r4 = com.tplink.apps.feature.parentalcontrols.athome.c.i.Widget_MP_BarData
            com.tplink.apps.design.chart.f.e(r2, r3, r4)
            r3.K(r15)
            r2 = 1060320051(0x3f333333, float:0.7)
            r3.T(r2)
            com.github.mikephil.charting.components.YAxis r2 = r19.getAxisLeft()
            r2.U()
            boolean r4 = r0.f36741x
            if (r4 == 0) goto L_0x0161
            java.lang.String r4 = r0.f36740w
            boolean r4 = r13.equals(r4)
            if (r4 != 0) goto L_0x0161
            com.github.mikephil.charting.components.LimitLine r4 = new com.github.mikephil.charting.components.LimitLine
            r5 = r17
            float r6 = (float) r5
            java.lang.String r7 = "avg"
            r4.<init>(r6, r7)
            r6 = 1065353216(0x3f800000, float:1.0)
            r4.z(r6)
            android.content.res.Resources r6 = r18.getResources()
            int r7 = pb.b.e.tpds_color_text_color_primary
            int r6 = r6.getColor(r7)
            r4.y(r6)
            android.content.res.Resources r6 = r18.getResources()
            int r6 = r6.getColor(r7)
            r4.h(r6)
            com.github.mikephil.charting.components.LimitLine$LimitLabelPosition r6 = com.github.mikephil.charting.components.LimitLine.LimitLabelPosition.RIGHT_TOP
            r4.x(r6)
            r6 = 1077936128(0x40400000, float:3.0)
            r7 = 0
            r8 = 1084227584(0x40a00000, float:5.0)
            r4.n(r8, r6, r7)
            r2.m(r4)
            goto L_0x0163
        L_0x0161:
            r5 = r17
        L_0x0163:
            r1.setData(r3)
            r19.invalidate()
            com.tplink.apps.feature.parentalcontrols.athome.widget.chart.b r2 = r0.Q
            r2.k(r5)
            com.tplink.apps.feature.parentalcontrols.athome.widget.chart.b r2 = r0.Q
            r2.l(r10)
            com.tplink.apps.feature.parentalcontrols.athome.widget.chart.b r2 = r0.Q
            java.lang.String r3 = r0.f36740w
            r2.m(r3)
            java.lang.String r2 = r0.f36740w
            boolean r2 = r12.equals(r2)
            if (r2 == 0) goto L_0x018e
            com.tplink.apps.feature.parentalcontrols.athome.widget.chart.b r2 = r0.Q
            long r3 = r0.f36743z
            long r3 = b7.b.t0(r3)
        L_0x018a:
            r2.n(r3)
            goto L_0x01a1
        L_0x018e:
            java.lang.String r2 = r0.f36740w
            boolean r2 = r11.equals(r2)
            if (r2 == 0) goto L_0x01a1
            com.tplink.apps.feature.parentalcontrols.athome.widget.chart.b r2 = r0.Q
            java.util.Calendar r3 = r18.g3()
            long r3 = r3.getTimeInMillis()
            goto L_0x018a
        L_0x01a1:
            com.tplink.apps.feature.parentalcontrols.athome.widget.chart.b r2 = r0.Q
            android.content.Context r3 = r18.requireContext()
            r2.i(r3, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.insights.AtHomeInsightsModeFragment.X4(com.tplink.apps.design.chart.BarChart, java.util.List):void");
    }

    private long Y2() {
        return b7.b.I(this.B, -(b7.b.T(new Date(this.B.getTimeInMillis())) - 1)).getTimeInMillis();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean Y3(View view, MotionEvent motionEvent) {
        return ((r) this.f28066b).f47549t.onTouchEvent(motionEvent);
    }

    private void Y4(ProfileInsights profileInsights) {
        List<ProfileInsightDpiUsedClient> clientElapsedTimeList = profileInsights.getClientElapsedTimeList();
        if (!((AtHomeProfileInsightsViewModel) this.f36480l).z0() || clientElapsedTimeList == null || clientElapsedTimeList.isEmpty()) {
            ((r) this.f28066b).f47535f.setVisibility(8);
        } else {
            ((r) this.f28066b).f47535f.setVisibility(0);
            this.K.j(((AtHomeProfileInsightsViewModel) this.f36480l).u4(this.f36478j, clientElapsedTimeList));
        }
        a5(profileInsights);
    }

    private int Z2() {
        return i3().get(1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 Z3() {
        ((r) this.f28066b).f47538i.setVisibility(8);
        ((r) this.f28066b).f47536g.setVisibility(8);
        ((AtHomeProfileInsightsViewModel) this.f36480l).z4(this.f36478j);
        return null;
    }

    private void Z4(ProfileInsights profileInsights) {
        if (this.I == null) {
            this.I = new ParentalControlInsightAnalysisBean();
        }
        this.I.setHasData(new ParentalControlInsightAnalysisBean.InsightData(profileInsights, ((AtHomeProfileInsightsViewModel) this.f36480l).z0()));
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x005d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.util.List<java.lang.Integer> a3() {
        /*
            r5 = this;
            java.lang.String r0 = r5.f36740w
            int r1 = r0.hashCode()
            r2 = -829265807(0xffffffffce926871, float:-1.2281591E9)
            r3 = 1
            r4 = 0
            if (r1 == r2) goto L_0x002c
            r2 = 63133119(0x3c355bf, float:1.1480756E-36)
            if (r1 == r2) goto L_0x0022
            r2 = 1948198421(0x741f2615, float:5.0436255E31)
            if (r1 == r2) goto L_0x0018
            goto L_0x0036
        L_0x0018:
            java.lang.String r1 = "date_mode_month"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0036
            r0 = r3
            goto L_0x0037
        L_0x0022:
            java.lang.String r1 = "date_mode_week"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0036
            r0 = r4
            goto L_0x0037
        L_0x002c:
            java.lang.String r1 = "date_mode_day"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0036
            r0 = 2
            goto L_0x0037
        L_0x0036:
            r0 = -1
        L_0x0037:
            if (r0 == 0) goto L_0x005d
            if (r0 == r3) goto L_0x004b
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 24
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            java.util.List r1 = java.util.Collections.nCopies(r1, r2)
            r0.<init>(r1)
            return r0
        L_0x004b:
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r5.f3()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            java.util.List r1 = java.util.Collections.nCopies(r1, r2)
            r0.<init>(r1)
            return r0
        L_0x005d:
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 7
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            java.util.List r1 = java.util.Collections.nCopies(r1, r2)
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.insights.AtHomeInsightsModeFragment.a3():java.util.List");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String a4() {
        return g.s(((r) this.f28066b).f47546q.getText().toString(), ((r) this.f28066b).f47545p.getText().toString());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0022, code lost:
        if (r6.isEmpty() == false) goto L_0x0042;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0040, code lost:
        if (r6.isEmpty() == false) goto L_0x0042;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a5(com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsights r6) {
        /*
            r5 = this;
            if (r6 != 0) goto L_0x0003
            return
        L_0x0003:
            boolean r0 = r5.P
            r1 = 8
            r2 = 0
            r3 = 0
            if (r0 == 0) goto L_0x0025
            R r0 = r5.f36480l
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileInsightsViewModel r0 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileInsightsViewModel) r0
            java.util.List r6 = r0.x4(r6)
            com.tplink.apps.feature.parentalcontrols.athome.adapter.y r0 = r5.L
            r0.m(r6, r3, r2)
            T r0 = r5.f28066b
            g8.r r0 = (g8.r) r0
            android.widget.Button r0 = r0.D
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L_0x0043
            goto L_0x0042
        L_0x0025:
            R r0 = r5.f36480l
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileInsightsViewModel r0 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileInsightsViewModel) r0
            android.content.Context r4 = r5.requireContext()
            java.util.List r6 = r0.w4(r6, r4)
            com.tplink.apps.feature.parentalcontrols.athome.adapter.y r0 = r5.L
            r0.n(r6, r3, r2)
            T r0 = r5.f28066b
            g8.r r0 = (g8.r) r0
            android.widget.Button r0 = r0.D
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L_0x0043
        L_0x0042:
            r1 = r3
        L_0x0043:
            r0.setVisibility(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.insights.AtHomeInsightsModeFragment.a5(com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsights):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String b4() {
        return getString(c.h.mp_hs_parent_control_insights_free_upgrade_card_hint);
    }

    /* access modifiers changed from: private */
    public void b5(List<com.tplink.apps.data.parentalcontrols.athome.model.a> list) {
        if (list != null && !list.isEmpty()) {
            for (com.tplink.apps.data.parentalcontrols.athome.model.a aVar : new ArrayList(list)) {
                if (X.equals(this.f36740w) && this.C && aVar.g0() != null && aVar.g0().equals(this.f36478j)) {
                    this.f36479k = aVar;
                    L4(j3((ProfileInsights) null));
                }
            }
        }
    }

    private void c3() {
        String str = this.f36740w;
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -829265807:
                if (str.equals(X)) {
                    c10 = 0;
                    break;
                }
                break;
            case 63133119:
                if (str.equals(Y)) {
                    c10 = 1;
                    break;
                }
                break;
            case 1948198421:
                if (str.equals(Z)) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                ((AtHomeProfileInsightsViewModel) this.f36480l).F4(this.f36478j, new Date(this.f36742y), this.f36741x);
                break;
            case 1:
                if (!this.f36741x) {
                    if (((AtHomeProfileInsightsViewModel) this.f36480l).f5()) {
                        ((AtHomeProfileInsightsViewModel) this.f36480l).X4(this.f36478j);
                        break;
                    }
                } else {
                    ((AtHomeProfileInsightsViewModel) this.f36480l).W4(this.f36478j, new Date(this.f36743z), new Date(this.A));
                    break;
                }
                break;
            case 2:
                if (this.f36741x) {
                    ((AtHomeProfileInsightsViewModel) this.f36480l).O4(this.f36478j, new Date(this.G - 1900, this.H - 1, 1), new Date(this.G - 1900, this.H - 1, f3()));
                    break;
                }
                break;
        }
        ((AtHomeProfileInsightsViewModel) this.f36480l).N4(this.f36478j);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 c4() {
        ((r) this.f28066b).f47538i.setVisibility(8);
        ((r) this.f28066b).f47536g.setVisibility(8);
        ((AtHomeProfileInsightsViewModel) this.f36480l).z4(this.f36478j);
        return null;
    }

    private void c5(ProfileInsights profileInsights, String str) {
        this.M = profileInsights;
        ((r) this.f28066b).C.w();
        ((r) this.f28066b).f47555z.q();
        if (profileInsights == null || !str.equals(this.f36740w)) {
            C1();
            return;
        }
        if (X.equals(str) && this.C) {
            profileInsights.setTotalElapsedTime(j3(profileInsights));
        }
        L4(profileInsights.getTotalElapsedTime());
        if (((AtHomeProfileInsightsViewModel) this.f36480l).C0()) {
            this.f36737t.u(com.tplink.apps.feature.parentalcontrols.athome.utils.d.d(profileInsights.getVisitWebsiteList(), false), new n(Boolean.TRUE, Boolean.FALSE));
        } else {
            this.f36738u.o(com.tplink.apps.feature.parentalcontrols.athome.utils.d.e(profileInsights.getVisitWebsiteList()), true, this.D);
        }
        i2 i2Var = this.f36739v;
        List<ProfileInsightWebsite> d10 = com.tplink.apps.feature.parentalcontrols.athome.utils.d.d(profileInsights.getFilterWebsiteList(), false);
        Boolean bool = Boolean.FALSE;
        i2Var.u(d10, new n(bool, bool));
        R4(profileInsights.getTotalElapsedTime(), profileInsights.getElapsedTimeVariation());
        if (this.f36741x) {
            X4(((r) this.f28066b).f47555z, profileInsights.getElapsedTimeList());
        }
        Z4(profileInsights);
        if (J3()) {
            Y4(profileInsights);
        }
        r3(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d4(View view) {
        if (this.S == null) {
            this.S = new sb.c();
        }
        if (!this.S.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/insights/AtHomeInsightsModeFragment", "lambda$initDetailView$7", new Object[]{view}))) {
            x1("");
        }
    }

    private void d5() {
        ParentalControlInsightAnalysisBean parentalControlInsightAnalysisBean = this.I;
        if (parentalControlInsightAnalysisBean != null) {
            parentalControlInsightAnalysisBean.setTime((System.currentTimeMillis() / 1000) - this.J);
            this.I.setVersion(((AtHomeProfileInsightsViewModel) this.f36480l).r0());
            Y0("CategoryParentalControl", "ActionMemberDetail", this.I.toString());
        }
    }

    private Calendar e3() {
        int i10;
        int Z2 = Z2();
        int i11 = i3().get(2) + 1;
        if (i11 == 12) {
            i10 = 1;
        } else {
            i10 = i11 + 1;
            Z2--;
        }
        Calendar T2 = T2();
        T2.set(1, Z2);
        T2.set(2, i10 - 1);
        return T2;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e4(View view) {
        if (this.S == null) {
            this.S = new sb.c();
        }
        if (!this.S.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/insights/AtHomeInsightsModeFragment", "lambda$initDetailView$8", new Object[]{view}))) {
            boolean z10 = !this.P;
            this.P = z10;
            ((r) this.f28066b).f47550u.setTitleText(z10 ? c.h.parent_control_insights_most_used_app : c.h.parent_control_insights_most_used_category);
            ((r) this.f28066b).I.setText(this.P ? c.h.parent_control_insights_show_category : c.h.parent_control_insights_show_app);
            a5(this.M);
        }
    }

    /* access modifiers changed from: private */
    public int f3() {
        Calendar T2 = T2();
        T2.clear();
        T2.set(5, 1);
        T2.set(2, this.H - 1);
        T2.set(1, this.G);
        return T2.getActualMaximum(5);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f4(View view) {
        if (this.S == null) {
            this.S = new sb.c();
        }
        if (!this.S.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/insights/AtHomeInsightsModeFragment", "lambda$initDetailView$9", new Object[]{view}))) {
            m3();
        }
    }

    /* access modifiers changed from: private */
    public Calendar g3() {
        Calendar T2 = T2();
        T2.set(1, this.G);
        T2.set(2, this.H - 1);
        T2.set(5, 1);
        return T2;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g4(View view) {
        if (this.S == null) {
            this.S = new sb.c();
        }
        if (!this.S.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/insights/AtHomeInsightsModeFragment", "lambda$initView$0", new Object[]{view}))) {
            S4();
        }
    }

    private long h3() {
        this.B.setTimeInMillis(b3());
        Calendar J2 = b7.b.J(this.B, -12);
        this.B = J2;
        return J2.getTimeInMillis();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h4() {
        if (this.f36741x || (X.equals(this.f36740w) && ((AtHomeProfileInsightsViewModel) this.f36480l).e5() && pd.a.b(new Date(this.f36742y), new Date()) < 6)) {
            I4();
            c3();
            return;
        }
        V4(ParentalControlsAnalysis.LABEL_ENTRY_IAP_PARENTAL_CONTROL_DATE_PICK);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i4() {
        H4();
        c3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j4(View view) {
        if (this.S == null) {
            this.S = new sb.c();
        }
        if (!this.S.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/insights/AtHomeInsightsModeFragment", "lambda$initView$3", new Object[]{view}))) {
            n3(true);
        }
    }

    private void k3(String str, String str2) {
        if (this.f36741x && ((AtHomeProfileInsightsViewModel) this.f36480l).z0()) {
            InsightsDateBean insightsDateBean = new InsightsDateBean(this.f36740w, this.f36742y, this.f36743z, this.A, g3().getTimeInMillis());
            insightsDateBean.setMonth(this.H);
            insightsDateBean.setYear(this.G);
            Intent intent = new Intent(getActivity(), DpiDateModeSelectActivity.class);
            intent.putExtra(AtHomeInsightsDetailTabActivity.f36725v1, insightsDateBean);
            intent.putExtra(DpiDateModeSelectActivity.V2, str);
            intent.putExtra(AtHomeBaseActivity.S, this.f36478j);
            intent.putExtra("client_id", str2);
            startActivity(intent);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k4(View view) {
        if (this.S == null) {
            this.S = new sb.c();
        }
        if (!this.S.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/insights/AtHomeInsightsModeFragment", "lambda$initView$4", new Object[]{view}))) {
            n3(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l4(View view) {
        if (this.S == null) {
            this.S = new sb.c();
        }
        if (!this.S.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/insights/AtHomeInsightsModeFragment", "lambda$initView$5", new Object[]{view}))) {
            l3();
        }
    }

    private void m3() {
        InsightsDateBean insightsDateBean = new InsightsDateBean(this.f36740w, this.f36742y, this.f36743z, this.A, g3().getTimeInMillis());
        Intent intent = new Intent(getActivity(), DpiDateModeSelectActivity.class);
        insightsDateBean.setMonth(this.H);
        insightsDateBean.setYear(this.G);
        intent.putExtra(DpiDateModeSelectActivity.V2, DpiDateModeSelectActivity.f36759w3);
        intent.putExtra(AtHomeBaseActivity.S, this.f36478j);
        intent.putExtra(DpiDateModeSelectActivity.M4, this.P);
        intent.putExtra(AtHomeInsightsDetailTabActivity.f36725v1, insightsDateBean);
        startActivity(intent);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m4(f fVar) {
        c3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n4(View view) {
        x1(ParentalControlsAnalysis.LABEL_ENTRY_IAP_PARENTAL_CONTROL_ONLINE_TIME);
    }

    private void o3(List<Integer> list, int i10) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (list.get(i11).intValue() < 0 || i11 > i10) {
                list.set(i11, 0);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o4(View view) {
        x1(ParentalControlsAnalysis.LABEL_ENTRY_IAP_PARENTAL_CONTROL_ONLINE_TIME);
    }

    private void p3(x1 x1Var, TPModalBottomSheet tPModalBottomSheet) {
        Calendar e32 = e3();
        Calendar i32 = i3();
        x1Var.f47725c.setShowDay(false);
        x1Var.f47725c.setYearRange(Z2() - 1, Z2());
        x1Var.f47725c.setDateRange(e32, i32, WheelView.OverRangeMode.HIDE_ITEM);
        x1Var.f47725c.setSelectedDate(new Date(g3().getTimeInMillis()));
        x1Var.f47725c.setFocusable(true);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MMM, yyyy", Locale.getDefault());
        x1Var.f47725c.setContentDescription(simpleDateFormat.format(new Date()));
        x1Var.f47725c.setOnDateSelectedListener(new s2(simpleDateFormat, x1Var));
        x1Var.f47724b.setOnClickListener(new t2(this, x1Var, tPModalBottomSheet));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p4(View view) {
        x1(ParentalControlsAnalysis.LABEL_ENTRY_IAP_PARENTAL_CONTROL_ONLINE_TIME);
    }

    /* access modifiers changed from: private */
    public void q3(Long l10) {
        ((r) this.f28066b).f47543n.setVisibility(((AtHomeProfileInsightsViewModel) this.f36480l).g5(l10, this.H) ? 0 : 8);
        ((r) this.f28066b).f47542m.setOnClickListener(new v1(this, l10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q4(View view) {
        x1(ParentalControlsAnalysis.LABEL_ENTRY_IAP_PARENTAL_CONTROL_ONLINE_TIME);
    }

    /* access modifiers changed from: private */
    public void r3(boolean z10) {
        ((r) this.f28066b).A.setVisibility(z10 ? 8 : 0);
        if (z10) {
            this.E = "";
            ((r) this.f28066b).J.setVisibility(8);
            ((r) this.f28066b).K.setVisibility(8);
            return;
        }
        ProfileInsights profileInsights = this.M;
        if (profileInsights == null) {
            R4(0, (Integer) null);
        } else {
            R4(profileInsights.getTotalElapsedTime(), this.M.getElapsedTimeVariation());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r4(View view) {
        x1(ParentalControlsAnalysis.LABEL_ENTRY_IAP_PARENTAL_CONTROL_ONLINE_TIME);
    }

    private void s3() {
        g1 g1Var;
        com.tplink.design.util.accessibility.d dVar;
        g.g(((r) this.f28066b).f47540k.getTitleView()).g().h(new e1(this));
        if (!this.f36741x || !((AtHomeProfileInsightsViewModel) this.f36480l).z0()) {
            dVar = g.g(((r) this.f28066b).B).n(View.class.getName());
            new f1
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0053: CONSTRUCTOR  (r1v9 ? I:com.tplink.apps.feature.parentalcontrols.athome.view.insights.f1) =  call: com.tplink.apps.feature.parentalcontrols.athome.view.insights.f1.<init>():void type: CONSTRUCTOR in method: com.tplink.apps.feature.parentalcontrols.athome.view.insights.AtHomeInsightsModeFragment.s3():void, dex: classes4.dex
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:256)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:221)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:109)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:55)
                	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:98)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:142)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:211)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:204)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:318)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:271)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:240)
                	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                	at java.util.ArrayList.forEach(ArrayList.java:1259)
                	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                	at java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:483)
                	at java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:472)
                	at java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:150)
                	at java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:173)
                	at java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
                	at java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:485)
                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:236)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:227)
                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:112)
                	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:78)
                	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:44)
                	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:33)
                	at jadx.core.codegen.CodeGen.generate(CodeGen.java:21)
                	at jadx.core.ProcessClass.generateCode(ProcessClass.java:61)
                	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:273)
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r1v9 ?
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:189)
                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:620)
                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:364)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:250)
                	... 34 more
                */
            /*
                this = this;
                T r0 = r2.f28066b
                g8.r r0 = (g8.r) r0
                com.tplink.design.topbar.TPTopBar r0 = r0.f47540k
                android.widget.TextView r0 = r0.getTitleView()
                com.tplink.design.util.accessibility.d r0 = com.tplink.design.util.accessibility.g.g(r0)
                com.tplink.design.util.accessibility.d r0 = r0.g()
                com.tplink.apps.feature.parentalcontrols.athome.view.insights.e1 r1 = new com.tplink.apps.feature.parentalcontrols.athome.view.insights.e1
                r1.<init>(r2)
                r0.h(r1)
                boolean r0 = r2.f36741x
                if (r0 == 0) goto L_0x003d
                R r0 = r2.f36480l
                com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileInsightsViewModel r0 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileInsightsViewModel) r0
                boolean r0 = r0.z0()
                if (r0 != 0) goto L_0x0029
                goto L_0x003d
            L_0x0029:
                T r0 = r2.f28066b
                g8.r r0 = (g8.r) r0
                androidx.constraintlayout.helper.widget.Layer r0 = r0.B
                com.tplink.design.util.accessibility.d r0 = com.tplink.design.util.accessibility.g.g(r0)
                com.tplink.design.util.accessibility.d r0 = r0.g()
                com.tplink.apps.feature.parentalcontrols.athome.view.insights.g1 r1 = new com.tplink.apps.feature.parentalcontrols.athome.view.insights.g1
                r1.<init>(r2)
                goto L_0x0056
            L_0x003d:
                T r0 = r2.f28066b
                g8.r r0 = (g8.r) r0
                androidx.constraintlayout.helper.widget.Layer r0 = r0.B
                com.tplink.design.util.accessibility.d r0 = com.tplink.design.util.accessibility.g.g(r0)
                java.lang.Class<android.view.View> r1 = android.view.View.class
                java.lang.String r1 = r1.getName()
                com.tplink.design.util.accessibility.d r0 = r0.n(r1)
                com.tplink.apps.feature.parentalcontrols.athome.view.insights.f1 r1 = new com.tplink.apps.feature.parentalcontrols.athome.view.insights.f1
                r1.<init>()
            L_0x0056:
                r0.h(r1)
                T r0 = r2.f28066b
                g8.r r0 = (g8.r) r0
                androidx.constraintlayout.helper.widget.Layer r0 = r0.B
                com.tplink.design.util.accessibility.d r0 = com.tplink.design.util.accessibility.g.g(r0)
                com.tplink.apps.feature.parentalcontrols.athome.view.insights.h1 r1 = new com.tplink.apps.feature.parentalcontrols.athome.view.insights.h1
                r1.<init>(r2)
                r0.r(r1)
                T r0 = r2.f28066b
                g8.r r0 = (g8.r) r0
                com.tplink.design.list.TPSingleLineItemView r0 = r0.f47550u
                com.tplink.design.util.accessibility.d r0 = com.tplink.design.util.accessibility.g.g(r0)
                com.tplink.design.util.accessibility.d r0 = r0.g()
                com.tplink.apps.feature.parentalcontrols.athome.view.insights.i1 r1 = new com.tplink.apps.feature.parentalcontrols.athome.view.insights.i1
                r1.<init>(r2)
                r0.h(r1)
                T r0 = r2.f28066b
                g8.r r0 = (g8.r) r0
                com.tplink.design.list.TPSingleLineItemView r0 = r0.E
                com.tplink.design.util.accessibility.d r0 = com.tplink.design.util.accessibility.g.g(r0)
                com.tplink.design.util.accessibility.d r0 = r0.g()
                com.tplink.apps.feature.parentalcontrols.athome.view.insights.j1 r1 = new com.tplink.apps.feature.parentalcontrols.athome.view.insights.j1
                r1.<init>(r2)
                r0.h(r1)
                T r0 = r2.f28066b
                g8.r r0 = (g8.r) r0
                com.tplink.design.list.TPSingleLineItemView r0 = r0.f47532c
                com.tplink.design.util.accessibility.d r0 = com.tplink.design.util.accessibility.g.g(r0)
                com.tplink.design.util.accessibility.d r0 = r0.g()
                com.tplink.apps.feature.parentalcontrols.athome.view.insights.l1 r1 = new com.tplink.apps.feature.parentalcontrols.athome.view.insights.l1
                r1.<init>(r2)
                r0.h(r1)
                T r0 = r2.f28066b
                g8.r r0 = (g8.r) r0
                com.tplink.design.list.TPSingleLineItemView r0 = r0.f47547r
                com.tplink.design.util.accessibility.d r0 = com.tplink.design.util.accessibility.g.g(r0)
                com.tplink.design.util.accessibility.d r0 = r0.g()
                com.tplink.apps.feature.parentalcontrols.athome.view.insights.m1 r1 = new com.tplink.apps.feature.parentalcontrols.athome.view.insights.m1
                r1.<init>(r2)
                r0.h(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.insights.AtHomeInsightsModeFragment.s3():void");
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void s4(View view) {
            x1(ParentalControlsAnalysis.LABEL_ENTRY_IAP_PARENTAL_CONTROL_ONLINE_TIME);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void t4(View view) {
            if (this.S == null) {
                this.S = new sb.c();
            }
            if (!this.S.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/insights/AtHomeInsightsModeFragment", "lambda$setLockView$34", new Object[]{view}))) {
                ((r) this.f28066b).f47538i.setVisibility(8);
                ((r) this.f28066b).f47536g.setVisibility(8);
                ((AtHomeProfileInsightsViewModel) this.f36480l).z4(this.f36478j);
            }
        }

        private void u3(BarChart barChart) {
            barChart.getLegend().g(false);
            barChart.setTouchEnabled(true);
            barChart.setDragEnabled(true);
            barChart.setScaleEnabled(false);
            barChart.getDescription().g(false);
            barChart.setViewPortOffsets(com.tplink.apps.design.chart.g.e(120.0f), com.tplink.apps.design.chart.g.e((float) (barChart.equals(((r) this.f28066b).f47555z) ? 140 : 60)), com.tplink.apps.design.chart.g.e(50.0f), com.tplink.apps.design.chart.g.e((float) (barChart.equals(((r) this.f28066b).f47555z) ? 55 : 70)));
            YAxis axisLeft = barChart.getAxisLeft();
            axisLeft.P0(0.1f);
            axisLeft.h0(true);
            axisLeft.e0(0.0f);
            axisLeft.g0(false);
            Resources resources = getResources();
            int i10 = c.b.parental_control_barchart_text_color;
            axisLeft.h(resources.getColor(i10));
            Resources resources2 = getResources();
            int i11 = c.b.parental_control_barchart_y_grid_color;
            axisLeft.n0(resources2.getColor(i11));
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
            xAxis.r0(Y.equals(this.f36740w) ? 7 : 5, true);
            xAxis.h(getResources().getColor(i10));
            xAxis.n0(getResources().getColor(c.b.parental_control_barchart_x_grid_color));
            xAxis.Y(getResources().getColor(i11));
            xAxis.u0(new a());
            barChart.h(500);
            j jVar = new j(barChart, barChart.getAnimator(), barChart.getViewPortHandler());
            jVar.r(k.e(2.0f));
            barChart.setRenderer(jVar);
            if (barChart.equals(((r) this.f28066b).f47555z)) {
                X4(barChart, a3());
            }
            ((r) this.f28066b).f47555z.setOnChartValueSelectedListener(new b(barChart));
        }

        /* access modifiers changed from: private */
        public /* synthetic */ String u4(int i10) {
            return g.s(((r) this.f28066b).G.getTitle().getText().toString(), b7.b.c0(requireContext(), i10));
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void v4(ProfileInsights profileInsights) {
            c5(profileInsights, X);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void w4(ProfileInsights profileInsights) {
            c5(profileInsights, Y);
        }

        private void x3() {
            if (!this.f36741x) {
                u3(((r) this.f28066b).f47536g);
                X4(((r) this.f28066b).f47536g, f36736y1);
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void x4(ProfileInsights profileInsights) {
            c5(profileInsights, Z);
        }

        /* JADX WARNING: Removed duplicated region for block: B:17:0x0039  */
        /* JADX WARNING: Removed duplicated region for block: B:20:0x0067  */
        /* JADX WARNING: Removed duplicated region for block: B:25:0x0084  */
        /* JADX WARNING: Removed duplicated region for block: B:26:0x0090  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private void y3() {
            /*
                r7 = this;
                java.lang.String r0 = r7.f36740w
                int r1 = r0.hashCode()
                r2 = -829265807(0xffffffffce926871, float:-1.2281591E9)
                r3 = 1
                r4 = 0
                if (r1 == r2) goto L_0x002c
                r2 = 63133119(0x3c355bf, float:1.1480756E-36)
                if (r1 == r2) goto L_0x0022
                r2 = 1948198421(0x741f2615, float:5.0436255E31)
                if (r1 == r2) goto L_0x0018
                goto L_0x0036
            L_0x0018:
                java.lang.String r1 = "date_mode_month"
                boolean r0 = r0.equals(r1)
                if (r0 == 0) goto L_0x0036
                r0 = r3
                goto L_0x0037
            L_0x0022:
                java.lang.String r1 = "date_mode_week"
                boolean r0 = r0.equals(r1)
                if (r0 == 0) goto L_0x0036
                r0 = r4
                goto L_0x0037
            L_0x002c:
                java.lang.String r1 = "date_mode_day"
                boolean r0 = r0.equals(r1)
                if (r0 == 0) goto L_0x0036
                r0 = 2
                goto L_0x0037
            L_0x0036:
                r0 = -1
            L_0x0037:
                if (r0 == 0) goto L_0x0067
                if (r0 == r3) goto L_0x0058
                T r0 = r7.f28066b
                g8.r r0 = (g8.r) r0
                android.widget.TextView r0 = r0.f47554y
                int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.h.parent_control_insights_traffic_hours
                r0.setText(r1)
                android.content.Context r0 = r7.getContext()
                long r1 = r7.b3()
                long r5 = r7.f36742y
                java.lang.String r0 = b7.b.o(r0, r1, r5)
                r7.M4(r0)
                goto L_0x0075
            L_0x0058:
                T r0 = r7.f28066b
                g8.r r0 = (g8.r) r0
                android.widget.TextView r0 = r0.f47554y
                int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.h.parent_control_insights_daily_traffic_hours
                r0.setText(r1)
                r7.N4()
                goto L_0x0075
            L_0x0067:
                T r0 = r7.f28066b
                g8.r r0 = (g8.r) r0
                android.widget.TextView r0 = r0.f47554y
                int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.h.parent_control_insights_daily_traffic_hours
                r0.setText(r1)
                r7.O4()
            L_0x0075:
                boolean r0 = r7.f36741x
                if (r0 == 0) goto L_0x0090
                R r0 = r7.f36480l
                com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileInsightsViewModel r0 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileInsightsViewModel) r0
                boolean r0 = r0.z0()
                if (r0 != 0) goto L_0x0084
                goto L_0x0090
            L_0x0084:
                T r0 = r7.f28066b
                g8.r r0 = (g8.r) r0
                android.widget.TextView r0 = r0.f47554y
                int r1 = com.tplink.apps.design.c.f.mp_svg_arrow_end
                r0.setCompoundDrawablesRelativeWithIntrinsicBounds(r4, r4, r1, r4)
                goto L_0x0099
            L_0x0090:
                T r0 = r7.f28066b
                g8.r r0 = (g8.r) r0
                android.widget.TextView r0 = r0.f47554y
                r0.setCompoundDrawablesRelativeWithIntrinsicBounds(r4, r4, r4, r4)
            L_0x0099:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.insights.AtHomeInsightsModeFragment.y3():void");
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void y4(Float f10) {
            boolean z10 = false;
            if (f10 == null || f10.floatValue() < 1.0f) {
                ((r) this.f28066b).f47541l.setVisibility(8);
            } else {
                ((r) this.f28066b).f47541l.setVisibility(0);
            }
            ((r) this.f28066b).f47540k.setBackgroundColor(getResources().getColor(f10.floatValue() >= 1.0f ? b.e.tpds_color_surface : b.e.tpds_transparent));
            TPRefreshLayout tPRefreshLayout = ((r) this.f28066b).C;
            if ((this.f36741x || X.equals(this.f36740w)) && I3(f10)) {
                z10 = true;
            }
            tPRefreshLayout.p0(z10);
        }

        private boolean z3(List<Integer> list) {
            if (list != null && !list.isEmpty()) {
                for (Integer intValue : list) {
                    if (intValue.intValue() > 0) {
                        return false;
                    }
                }
            }
            return true;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void z4(Boolean bool) {
            BarChart barChart;
            int i10 = 8;
            if (!Boolean.TRUE.equals(bool) || Z.equals(this.f36740w)) {
                ((r) this.f28066b).f47538i.setVisibility(8);
                barChart = ((r) this.f28066b).f47536g;
            } else {
                ((r) this.f28066b).f47538i.setVisibility((this.f36741x || !((AtHomeProfileInsightsViewModel) this.f36480l).d5()) ? 8 : 0);
                barChart = ((r) this.f28066b).f47536g;
                if (!this.f36741x && ((AtHomeProfileInsightsViewModel) this.f36480l).d5()) {
                    i10 = 0;
                }
            }
            barChart.setVisibility(i10);
            R2();
        }

        /* access modifiers changed from: protected */
        public void C1() {
            y3();
            s3();
            Q4(C3());
            P4(!this.C);
            if (!X.equals(this.f36740w) || !this.C) {
                L4(0);
            } else {
                L4(j3((ProfileInsights) null));
            }
            R4(0, (Integer) null);
            int i10 = 8;
            ((r) this.f28066b).f47540k.setVisibility((this.f36741x || X.equals(this.f36740w)) ? 0 : 8);
            ((r) this.f28066b).J.setVisibility(8);
            ((r) this.f28066b).K.setVisibility(8);
            if (((AtHomeProfileInsightsViewModel) this.f36480l).C0()) {
                this.f36737t = new i2();
            } else {
                this.f36738u = new h3();
            }
            ((r) this.f28066b).F.setAdapter(((AtHomeProfileInsightsViewModel) this.f36480l).C0() ? this.f36737t : this.f36738u);
            i2 i2Var = new i2();
            this.f36739v = i2Var;
            ((r) this.f28066b).f47533d.setAdapter(i2Var);
            ((r) this.f28066b).f47540k.setTitleListener(new u2(this));
            ((r) this.f28066b).f47540k.setStartActionListener(new v2(this));
            ((r) this.f28066b).f47540k.setEndActionListener(new w2(this));
            ((r) this.f28066b).E.setOnClickListener(new a1(this));
            ((r) this.f28066b).f47532c.setOnClickListener(new b1(this));
            TPSingleLineItemView tPSingleLineItemView = ((r) this.f28066b).f47547r;
            if (F3()) {
                i10 = 0;
            }
            tPSingleLineItemView.setVisibility(i10);
            ((r) this.f28066b).f47547r.setOnClickListener(new c1(this));
            ((r) this.f28066b).C.P(new d1(this));
            if (!this.f36741x && !X.equals(this.f36740w)) {
                ((r) this.f28066b).C.p0(false);
            }
            K4();
            u3(((r) this.f28066b).f47555z);
            x3();
            v3();
        }

        /* access modifiers changed from: protected */
        public void G1() {
            ((AtHomeProfileInsightsViewModel) this.f36480l).G4().j(this, new o1(this));
            ((AtHomeProfileInsightsViewModel) this.f36480l).Y4().j(this, new p1(this));
            ((AtHomeProfileInsightsViewModel) this.f36480l).P4().j(this, new q1(this));
            ((AtHomeProfileInsightsViewModel) this.f36480l).V4().j(this, new r1(this));
            ((AtHomeProfileInsightsViewModel) this.f36480l).T4().j(this, new s1(this));
            ((AtHomeProfileInsightsViewModel) this.f36480l).d0().j(this, new t1(this));
            ((AtHomeProfileInsightsViewModel) this.f36480l).J4().j(getViewLifecycleOwner(), new u1(this));
        }

        /* access modifiers changed from: protected */
        public boolean I3(Float f10) {
            return f10 != null && (f10.floatValue() >= 1.0f || f10.floatValue() == 0.0f);
        }

        /* access modifiers changed from: protected */
        public boolean J3() {
            return (this.f36741x || ((AtHomeProfileInsightsViewModel) this.f36480l).x0()) && ((AtHomeProfileInsightsViewModel) this.f36480l).z0();
        }

        /* access modifiers changed from: protected */
        /* renamed from: Q2 */
        public r q0(@NotNull @NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
            return r.d(layoutInflater, viewGroup, false);
        }

        /* access modifiers changed from: protected */
        public Calendar T2() {
            return Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        }

        /* access modifiers changed from: protected */
        public long b3() {
            return MaterialDatePicker.todayInUtcMilliseconds();
        }

        /* access modifiers changed from: protected */
        public Class<? extends AtHomeInsightsDetailTabActivity> d3() {
            return AtHomeInsightsDetailTabActivity.class;
        }

        /* access modifiers changed from: protected */
        public void g1() {
            super.g1();
            c3();
            ((AtHomeProfileInsightsViewModel) this.f36480l).U4(this.f36478j);
            ((AtHomeProfileInsightsViewModel) this.f36480l).y4(this.f36478j);
        }

        public /* bridge */ /* synthetic */ Context getContext() {
            return super.getContext();
        }

        /* access modifiers changed from: protected */
        public void h1() {
            super.h1();
            ((AtHomeProfileInsightsViewModel) this.f36480l).b5(requireContext());
        }

        /* access modifiers changed from: protected */
        public Calendar i3() {
            Calendar T2 = T2();
            T2.setTimeInMillis(b3());
            return T2;
        }

        /* access modifiers changed from: protected */
        public int j3(ProfileInsights profileInsights) {
            com.tplink.apps.data.parentalcontrols.athome.model.a aVar = this.f36479k;
            if (aVar == null || aVar.t0() == null) {
                return 0;
            }
            return this.f36479k.t0().intValue();
        }

        /* access modifiers changed from: protected */
        public void l3() {
            Intent intent = new Intent(getActivity(), ParentControlHistoryActivity.class);
            intent.putExtra(AtHomeBaseActivity.S, this.f36478j);
            startActivity(intent);
        }

        /* access modifiers changed from: protected */
        public void n3(boolean z10) {
            InsightsDateBean insightsDateBean = new InsightsDateBean(this.f36740w, this.f36742y, this.f36743z, this.A, g3().getTimeInMillis());
            Intent intent = new Intent(getActivity(), d3());
            insightsDateBean.setMonth(this.H);
            insightsDateBean.setYear(this.G);
            intent.putExtra(AtHomeBaseActivity.S, this.f36478j);
            intent.putExtra(AtHomeInsightsDetailTabActivity.f36726x1, z10);
            intent.putExtra(AtHomeInsightsDetailTabActivity.f36725v1, insightsDateBean);
            startActivity(intent);
        }

        @CallSuper
        @MainThread
        public /* bridge */ /* synthetic */ void onAttach(Activity activity) {
            super.onAttach(activity);
        }

        @CallSuper
        public /* bridge */ /* synthetic */ void onAttach(Context context) {
            super.onAttach(context);
        }

        public void onDestroy() {
            d5();
            super.onDestroy();
        }

        public /* bridge */ /* synthetic */ LayoutInflater onGetLayoutInflater(Bundle bundle) {
            return super.onGetLayoutInflater(bundle);
        }

        /* access modifiers changed from: protected */
        public void s1() {
            super.s1();
            if (getArguments() != null && getArguments().containsKey(W)) {
                this.f36740w = getArguments().getString(W);
            }
            this.f36741x = ((AtHomeProfileInsightsViewModel) this.f36480l).m();
            this.J = System.currentTimeMillis() / 1000;
            Calendar T2 = T2();
            this.B = T2;
            T2.setTimeInMillis(MaterialDatePicker.todayInUtcMilliseconds());
            t3();
            w3();
        }

        /* access modifiers changed from: protected */
        public void t3() {
            this.f36742y = this.B.getTimeInMillis();
            this.f36743z = Y2();
            this.A = X2();
        }

        /* access modifiers changed from: protected */
        public Class<? extends AtHomeProfileInsightsViewModel> v1() {
            return AtHomeProfileInsightsViewModel.class;
        }

        /* access modifiers changed from: protected */
        public void v3() {
            ((r) this.f28066b).f47549t.setVisibility((!((AtHomeProfileInsightsViewModel) this.f36480l).z0() || (!((AtHomeProfileInsightsViewModel) this.f36480l).D0() && !this.f36741x)) ? 8 : 0);
            ((r) this.f28066b).f47543n.setOnClickListener(new w1(this));
            this.K = new o();
            ((r) this.f28066b).f47535f.setLayoutManager(new LinearLayoutManager(requireContext(), 0, false));
            ((r) this.f28066b).f47535f.setAdapter(this.K);
            y yVar = new y();
            this.L = yVar;
            ((r) this.f28066b).f47551v.setAdapter(yVar);
            ((r) this.f28066b).I.setOnClickListener(new y1(this));
            ((r) this.f28066b).f47549t.setOnClickListener(new z1(this));
            ((r) this.f28066b).D.setOnClickListener(new a2(this));
            ((r) this.f28066b).f47534e.setOnClickListener(new b2(this));
            this.K.i(new c2(this));
            ((r) this.f28066b).D.setVisibility(8);
            ((r) this.f28066b).f47551v.setOnTouchListener(new d2(this));
            com.tplink.design.util.accessibility.d g10 = g.g(((r) this.f28066b).f47539j).g();
            int i10 = c.h.mp_hs_parent_control_common_dismiss_label;
            g10.q(i10, getString(i10), new e2(this));
            g.g(((r) this.f28066b).f47543n).g().r(new f2(this)).h(new h2(this)).q(i10, getString(i10), new x1(this));
            g.g(((r) this.f28066b).H).g();
        }

        /* access modifiers changed from: protected */
        public a1 w1() {
            return getActivity() != null ? requireActivity() : super.w1();
        }

        public void w3() {
            if (f36736y1.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < 24; i10++) {
                    arrayList.add(Integer.valueOf((int) (Math.random() * 60.0d)));
                }
                List<Integer> list = f36736y1;
                list.clear();
                list.addAll(arrayList);
            }
        }

        /* access modifiers changed from: protected */
        public boolean z1() {
            if (getActivity() == null) {
                return true;
            }
            getActivity().finish();
            return true;
        }
    }
