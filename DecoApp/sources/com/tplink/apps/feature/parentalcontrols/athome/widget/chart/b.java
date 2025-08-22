package com.tplink.apps.feature.parentalcontrols.athome.widget.chart;

import android.content.Context;
import android.text.format.DateFormat;
import androidx.core.view.ViewCompat;
import com.github.mikephil.charting.data.BarEntry;
import com.tplink.apps.design.c;
import com.tplink.apps.design.chart.BarChart;
import com.tplink.apps.design.chart.c;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.insights.AtHomeInsightsModeFragment;
import com.tplink.design.util.accessibility.g;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b+\u0010,J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J \u0010\f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006H\u0002J\u0006\u0010\r\u001a\u00020\u0000J\u000e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\bJ\u000e\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011J\u0014\u0010\u0017\u001a\u00020\u000f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014J\u000e\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0004J\u0016\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001aR\u0016\u0010\u001f\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!R&\u0010'\u001a\u0012\u0012\u0004\u0012\u00020\u00150#j\b\u0012\u0004\u0012\u00020\u0015`$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010*\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006-"}, d2 = {"Lcom/tplink/apps/feature/parentalcontrols/athome/widget/chart/b;", "", "Landroid/content/Context;", "context", "", "index", "", "entryY", "", "f", "xIndex", "y", "g", "h", "dateMode", "Lkotlin/d1;", "m", "", "selectDate", "n", "", "Lcom/github/mikephil/charting/data/BarEntry;", "list", "l", "average", "k", "Lcom/tplink/apps/design/chart/BarChart;", "chartView", "i", "a", "Ljava/lang/String;", "mDateMode", "b", "J", "mSelectDate", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "c", "Ljava/util/ArrayList;", "mBarEntryList", "d", "I", "mAverage", "<init>", "()V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public final class b {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public String f37567a = AtHomeInsightsModeFragment.X;

    /* renamed from: b  reason: collision with root package name */
    private long f37568b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public ArrayList<BarEntry> f37569c = new ArrayList<>();

    /* renamed from: d  reason: collision with root package name */
    private int f37570d;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/parentalcontrols/athome/widget/chart/b$a", "Lcom/tplink/apps/design/chart/c$b;", "", "index", "", "a", "homeshield_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements c.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ BarChart f37571a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ b f37572b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Context f37573c;

        a(BarChart barChart, b bVar, Context context) {
            this.f37571a = barChart;
            this.f37572b = bVar;
            this.f37573c = context;
        }

        @NotNull
        public String a(int i10) {
            if (this.f37571a.getData() == null || ((com.github.mikephil.charting.data.a) this.f37571a.getData()).m() <= 0 || this.f37572b.f37569c.size() <= i10) {
                return "";
            }
            Object obj = this.f37572b.f37569c.get(i10);
            f0.o(obj, "mBarEntryList[index]");
            BarEntry barEntry = (BarEntry) obj;
            float d10 = barEntry.d();
            return f0.g(AtHomeInsightsModeFragment.X, this.f37572b.f37567a) ? this.f37572b.g(this.f37573c, (int) barEntry.o(), d10) : this.f37572b.f(this.f37573c, i10, d10);
        }
    }

    /* access modifiers changed from: private */
    public final String f(Context context, int i10, float f10) {
        String str;
        String str2;
        Calendar instance = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        instance.setTimeInMillis(this.f37568b);
        instance.add(5, i10);
        if (f0.g(AtHomeInsightsModeFragment.Y, this.f37567a)) {
            str2 = DateFormat.getBestDateTimePattern(Locale.getDefault(), "EEEE");
            str = "{\n            DateFormat…ault(), \"EEEE\")\n        }";
        } else {
            str2 = DateFormat.getBestDateTimePattern(Locale.getDefault(), "MMMM dd");
            str = "{\n            DateFormat…t(), \"MMMM dd\")\n        }";
        }
        f0.o(str2, str);
        String format = new SimpleDateFormat(str2, Locale.getDefault()).format(instance.getTime());
        f0.o(format, "SimpleDateFormat(formatS…()).format(calendar.time)");
        int i11 = (int) f10;
        String c02 = b7.b.c0(context, i11);
        f0.o(c02, "getOnlineTimeDescription(context, entryY.toInt())");
        String string = context.getString(c.h.parent_control_insights_used);
        f0.o(string, "context.getString(R.stri…nt_control_insights_used)");
        String t10 = g.t(new String[]{c02, string}, Boolean.TRUE);
        String string2 = i11 > this.f37570d ? context.getString(c.h.mp_hs_parent_control_usage_exceeds_average) : "";
        f0.o(string2, "if (entryY.toInt() > mAv…\n            \"\"\n        }");
        String string3 = context.getString(c.h.mp_hs_parent_control_chart_coordinate);
        f0.o(string3, "context.getString(R.stri…control_chart_coordinate)");
        if (i10 == 0) {
            return g.u(new String[]{format, t10, string2, string3}, (Boolean) null, 2, (Object) null);
        }
        return g.u(new String[]{format, t10, string2}, (Boolean) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public final String g(Context context, int i10, float f10) {
        Context context2 = context;
        float f11 = f10;
        int i11 = i10 + 1;
        if (i11 == 1) {
            int i12 = c.h.mp_hs_parent_control_slide_time_tip;
            StringBuilder sb2 = new StringBuilder();
            int i13 = c.h.mp_hs_parent_control_clock;
            sb2.append(context2.getString(i13, new Object[]{12}));
            sb2.append(' ');
            int i14 = c.k.common_unit_am;
            sb2.append(context2.getString(i14));
            String string = context2.getString(i12, new Object[]{sb2.toString(), context2.getString(i13, new Object[]{Integer.valueOf(i11)}) + ' ' + context2.getString(i14)});
            f0.o(string, "context.getString(\n     …on_unit_am)\n            )");
            String string2 = context2.getString(c.h.mp_hs_parent_control_chart_time_usage, new Object[]{Integer.valueOf((int) f11)});
            f0.o(string2, "context.getString(R.stri…rt_time_usage, y.toInt())");
            String t10 = g.t(new String[]{string2}, Boolean.TRUE);
            String string3 = context2.getString(c.h.mp_hs_parent_control_chart_coordinate);
            f0.o(string3, "context.getString(R.stri…control_chart_coordinate)");
            return g.u(new String[]{string, t10, string3}, (Boolean) null, 2, (Object) null);
        } else if (i11 < 12) {
            int i15 = c.h.mp_hs_parent_control_slide_time_tip;
            StringBuilder sb3 = new StringBuilder();
            int i16 = c.h.mp_hs_parent_control_clock;
            sb3.append(context2.getString(i16, new Object[]{Integer.valueOf(i11 - 1)}));
            sb3.append(' ');
            int i17 = c.k.common_unit_am;
            sb3.append(context2.getString(i17));
            String string4 = context2.getString(i15, new Object[]{sb3.toString(), context2.getString(i16, new Object[]{Integer.valueOf(i11)}) + ' ' + context2.getString(i17)});
            f0.o(string4, "context.getString(\n     …on_unit_am)\n            )");
            String string5 = context2.getString(c.h.mp_hs_parent_control_chart_time_usage, new Object[]{Integer.valueOf((int) f11)});
            f0.o(string5, "context.getString(R.stri…rt_time_usage, y.toInt())");
            return g.u(new String[]{string4, g.t(new String[]{string5}, Boolean.TRUE)}, (Boolean) null, 2, (Object) null);
        } else if (i11 == 12) {
            int i18 = c.h.mp_hs_parent_control_slide_time_tip;
            StringBuilder sb4 = new StringBuilder();
            int i19 = c.h.mp_hs_parent_control_clock;
            sb4.append(context2.getString(i19, new Object[]{Integer.valueOf(i11 - 1)}));
            sb4.append(' ');
            sb4.append(context2.getString(c.k.common_unit_am));
            String string6 = context2.getString(i18, new Object[]{sb4.toString(), context2.getString(i19, new Object[]{Integer.valueOf(i11)}) + ' ' + context2.getString(c.k.common_unit_pm)});
            f0.o(string6, "context.getString(\n     …on_unit_pm)\n            )");
            String string7 = context2.getString(c.h.mp_hs_parent_control_chart_time_usage, new Object[]{Integer.valueOf((int) f11)});
            f0.o(string7, "context.getString(R.stri…rt_time_usage, y.toInt())");
            return g.u(new String[]{string6, g.t(new String[]{string7}, Boolean.TRUE)}, (Boolean) null, 2, (Object) null);
        } else if (i11 == 24) {
            int i20 = c.h.mp_hs_parent_control_slide_time_tip;
            StringBuilder sb5 = new StringBuilder();
            int i21 = c.h.mp_hs_parent_control_clock;
            sb5.append(context2.getString(i21, new Object[]{Integer.valueOf(i11 - 13)}));
            sb5.append(' ');
            sb5.append(context2.getString(c.k.common_unit_pm));
            String string8 = context2.getString(i20, new Object[]{sb5.toString(), context2.getString(i21, new Object[]{12}) + ' ' + context2.getString(c.k.common_unit_am)});
            f0.o(string8, "context.getString(\n     …on_unit_am)\n            )");
            String string9 = context2.getString(c.h.mp_hs_parent_control_chart_time_usage, new Object[]{Integer.valueOf((int) f11)});
            f0.o(string9, "context.getString(R.stri…rt_time_usage, y.toInt())");
            return g.u(new String[]{string8, g.t(new String[]{string9}, Boolean.TRUE)}, (Boolean) null, 2, (Object) null);
        } else {
            int i22 = c.h.mp_hs_parent_control_slide_time_tip;
            if (i11 == 13) {
                StringBuilder sb6 = new StringBuilder();
                int i23 = c.h.mp_hs_parent_control_clock;
                sb6.append(context2.getString(i23, new Object[]{12}));
                sb6.append(' ');
                int i24 = c.k.common_unit_pm;
                sb6.append(context2.getString(i24));
                String string10 = context2.getString(i22, new Object[]{sb6.toString(), context2.getString(i23, new Object[]{Integer.valueOf(i11 - 12)}) + ' ' + context2.getString(i24)});
                f0.o(string10, "context.getString(\n     …on_unit_pm)\n            )");
                String string11 = context2.getString(c.h.mp_hs_parent_control_chart_time_usage, new Object[]{Integer.valueOf((int) f11)});
                f0.o(string11, "context.getString(R.stri…rt_time_usage, y.toInt())");
                return g.u(new String[]{string10, g.t(new String[]{string11}, Boolean.TRUE)}, (Boolean) null, 2, (Object) null);
            }
            StringBuilder sb7 = new StringBuilder();
            int i25 = c.h.mp_hs_parent_control_clock;
            sb7.append(context2.getString(i25, new Object[]{Integer.valueOf(i11 - 13)}));
            sb7.append(' ');
            int i26 = c.k.common_unit_pm;
            sb7.append(context2.getString(i26));
            String string12 = context2.getString(i22, new Object[]{sb7.toString(), context2.getString(i25, new Object[]{Integer.valueOf(i11 - 12)}) + ' ' + context2.getString(i26)});
            f0.o(string12, "context.getString(\n     …on_unit_pm)\n            )");
            String string13 = context2.getString(c.h.mp_hs_parent_control_chart_time_usage, new Object[]{Integer.valueOf((int) f11)});
            f0.o(string13, "context.getString(R.stri…rt_time_usage, y.toInt())");
            return g.u(new String[]{string12, g.t(new String[]{string13}, Boolean.TRUE)}, (Boolean) null, 2, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void j(com.tplink.apps.design.chart.c cVar) {
        f0.p(cVar, "$barAccessibilityHelper");
        cVar.G0();
    }

    @NotNull
    public final b h() {
        return new b();
    }

    public final void i(@NotNull Context context, @NotNull BarChart barChart) {
        f0.p(context, "context");
        f0.p(barChart, "chartView");
        com.github.mikephil.charting.renderer.g renderer = barChart.getRenderer();
        f0.n(renderer, "null cannot be cast to non-null type com.tplink.apps.design.chart.AccessibilityBarChartRenderer");
        com.tplink.apps.design.chart.c cVar = new com.tplink.apps.design.chart.c(barChart, (com.tplink.apps.design.chart.a) renderer, new a(barChart, this, context));
        ViewCompat.B1(barChart, cVar);
        barChart.setAccessibilityHelper(cVar);
        barChart.post(new a(cVar));
    }

    public final void k(int i10) {
        this.f37570d = i10;
    }

    public final void l(@NotNull List<? extends BarEntry> list) {
        f0.p(list, "list");
        this.f37569c.clear();
        this.f37569c.addAll(list);
    }

    public final void m(@NotNull String str) {
        f0.p(str, "dateMode");
        this.f37567a = str;
    }

    public final void n(long j10) {
        this.f37568b = j10;
    }
}
