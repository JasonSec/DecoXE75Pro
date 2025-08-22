package com.tplink.apps.feature.trafficusage.helper;

import android.content.Context;
import android.text.SpannableString;
import android.text.format.DateFormat;
import android.text.format.DateUtils;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.b;
import com.tplink.apps.design.c;
import com.tplink.apps.design.chart.BarChart;
import com.tplink.apps.design.chart.c;
import com.tplink.apps.design.resource.FlowUnitUtils;
import com.tplink.apps.feature.trafficusage.c;
import com.tplink.design.util.accessibility.g;
import gm.l;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import kotlin.text.Regex;
import m2.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/tplink/apps/feature/trafficusage/helper/a;", "", "<init>", "()V", "a", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final C0365a f43219a = new C0365a((u) null);

    /* renamed from: b  reason: collision with root package name */
    private static final int f43220b = 24;

    /* renamed from: c  reason: collision with root package name */
    private static final float f43221c = 0.5f;

    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b5\u00106J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0005H\u0002J\b\u0010\t\u001a\u00020\u0005H\u0002J\b\u0010\n\u001a\u00020\u0005H\u0002J\b\u0010\u000b\u001a\u00020\u0005H\u0002J\u0016\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005J\u0016\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005J\u000e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005J\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005J \u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005J\u000e\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0005J\u000e\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0005J\u000e\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0005J\u000e\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0005J\u000e\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0005J\u0016\u0010 \u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0005J\u000e\u0010\"\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0002J\u000e\u0010$\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u0005J\u0016\u0010&\u001a\u00020%2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u0005J*\u0010,\u001a\u00020+2\u0006\u0010(\u001a\u00020'2\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00170)J\u0016\u0010.\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u0017J\u0016\u0010/\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u0017R\u0014\u00100\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00103\u001a\u0002028\u0002XT¢\u0006\u0006\n\u0004\b3\u00104¨\u00067"}, d2 = {"Lcom/tplink/apps/feature/trafficusage/helper/a$a;", "", "", "position", "x", "", "e", "i", "g", "j", "l", "k", "time", "curTime", "", "u", "r", "h", "f", "Landroid/content/Context;", "context", "millTime", "curMillTime", "", "a", "startDate", "v", "w", "s", "t", "b", "endDate", "c", "tag", "q", "usage", "p", "Landroid/text/SpannableString;", "d", "Lcom/tplink/apps/design/chart/BarChart;", "barChart", "Lkotlin/Function1;", "timeAction", "Lcom/tplink/apps/design/chart/c;", "o", "periodMode", "m", "n", "DEFAULT_SPANNABLE_TEXT_SIZE", "I", "", "ONE_HALF", "F", "<init>", "()V", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.tplink.apps.feature.trafficusage.helper.a$a  reason: collision with other inner class name */
    public static final class C0365a {

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/trafficusage/helper/a$a$a", "Lcom/tplink/apps/design/chart/c$b;", "", "index", "", "a", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
        /* renamed from: com.tplink.apps.feature.trafficusage.helper.a$a$a  reason: collision with other inner class name */
        public static final class C0366a implements c.b {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ BarChart f43222a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ l<Integer, String> f43223b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ Context f43224c;

            C0366a(BarChart barChart, l<? super Integer, String> lVar, Context context) {
                this.f43222a = barChart;
                this.f43223b = lVar;
                this.f43224c = context;
            }

            @NotNull
            public String a(int i10) {
                e k10 = this.f43222a.getBarData().k(0);
                f0.n(k10, "null cannot be cast to non-null type com.github.mikephil.charting.data.BarDataSet");
                List N1 = ((b) k10).N1();
                String str = "";
                if (N1.size() <= i10) {
                    return str;
                }
                BarEntry barEntry = (BarEntry) N1.get(i10);
                String invoke = this.f43223b.invoke(Integer.valueOf((int) (barEntry.o() - 0.5f)));
                String j10 = ((long) barEntry.K()[1]) < 0 ? str : FlowUnitUtils.j(this.f43224c, Long.valueOf((long) barEntry.K()[1]));
                if (((long) barEntry.K()[0]) >= 0) {
                    str = FlowUnitUtils.j(this.f43224c, Long.valueOf((long) barEntry.K()[0]));
                }
                String string = this.f43224c.getString(c.f.mp_gc_traffic_download_traffic_text, new Object[]{str});
                f0.o(string, "context.getString(\n     …                        )");
                String string2 = this.f43224c.getString(c.f.mp_gc_traffic_upload_traffic_text, new Object[]{j10});
                f0.o(string2, "context.getString(R.stri…_traffic_text, uploadStr)");
                f0.o(str, "downloadStr");
                if (str.length() > 0) {
                    invoke = g.u(new String[]{invoke, string}, (Boolean) null, 2, (Object) null);
                }
                f0.o(j10, "uploadStr");
                if (j10.length() > 0) {
                    invoke = g.u(new String[]{invoke, string2}, (Boolean) null, 2, (Object) null);
                }
                if (i10 != 0) {
                    return invoke;
                }
                String string3 = this.f43224c.getString(c.f.mp_gc_traffic_usage_x_is_time_y_is_traffic_usage);
                f0.o(string3, "context.getString(R.stri…_time_y_is_traffic_usage)");
                return g.u(new String[]{invoke, string3}, (Boolean) null, 2, (Object) null);
            }
        }

        private C0365a() {
        }

        public /* synthetic */ C0365a(u uVar) {
            this();
        }

        private final long e() {
            Calendar L = b7.b.L();
            L.set(11, 12);
            L.setTimeInMillis(System.currentTimeMillis());
            return L.getTimeInMillis();
        }

        private final long g() {
            Calendar L = b7.b.L();
            L.set(11, 12);
            L.setTimeInMillis(System.currentTimeMillis());
            return b7.b.I(L, 7 - b7.b.T(new Date(L.getTimeInMillis()))).getTimeInMillis();
        }

        private final long i() {
            Calendar L = b7.b.L();
            L.set(11, 12);
            L.setTimeInMillis(System.currentTimeMillis());
            return b7.b.I(L, (-b7.b.T(new Date(L.getTimeInMillis()))) + 1).getTimeInMillis();
        }

        private final long j() {
            Calendar L = b7.b.L();
            L.set(11, 12);
            L.setTimeInMillis(System.currentTimeMillis());
            return b7.b.I(L, -1).getTimeInMillis();
        }

        private final long k() {
            Calendar L = b7.b.L();
            L.set(11, 12);
            L.setTimeInMillis(System.currentTimeMillis());
            return b7.b.I(L, -b7.b.T(new Date(L.getTimeInMillis()))).getTimeInMillis();
        }

        private final long l() {
            Calendar L = b7.b.L();
            L.set(11, 12);
            L.setTimeInMillis(System.currentTimeMillis());
            return b7.b.I(L, (-b7.b.T(new Date(L.getTimeInMillis()))) - 6).getTimeInMillis();
        }

        private final int x(int i10) {
            Calendar instance = Calendar.getInstance(Locale.US);
            int firstDayOfWeek = i10 + instance.getFirstDayOfWeek();
            return firstDayOfWeek > instance.getMaximum(7) ? firstDayOfWeek - instance.getMaximum(7) : firstDayOfWeek;
        }

        @Nullable
        public final String a(@NotNull Context context, long j10, long j11) {
            StringBuilder sb2;
            String string;
            Regex regex;
            f0.p(context, "context");
            Date date = new Date(j10);
            Date date2 = new Date(j11);
            if (pd.a.w(date, date2)) {
                sb2 = new StringBuilder();
                sb2.append('\'');
                string = context.getString(c.k.common_today);
                f0.o(string, "context.getString(com.tp…gn.R.string.common_today)");
                regex = new Regex("'");
            } else if (pd.a.b(date, date2) >= 2) {
                return pd.a.b(date, date2) < 7 ? new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "EEEE, MMM dd"), Locale.getDefault()).format(date) : pd.a.b(date, date2) < 366 ? new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault()).format(date) : DateUtils.formatDateTime(context, j10, 524305);
            } else {
                sb2 = new StringBuilder();
                sb2.append('\'');
                string = context.getString(c.k.common_yesterday);
                f0.o(string, "context.getString(com.tp….string.common_yesterday)");
                regex = new Regex("'");
            }
            sb2.append(regex.replace((CharSequence) string, "''"));
            sb2.append("', MMM dd");
            String format = new SimpleDateFormat(sb2.toString(), Locale.getDefault()).format(date);
            f0.o(format, "SimpleDateFormat(formatS…etDefault()).format(date)");
            return format;
        }

        @NotNull
        public final String b(long j10) {
            Date date;
            SimpleDateFormat simpleDateFormat;
            if (u(j10, System.currentTimeMillis())) {
                simpleDateFormat = new SimpleDateFormat("MMM dd", Locale.getDefault());
                date = new Date(j10);
            } else {
                simpleDateFormat = new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault());
                date = new Date(j10);
            }
            String format = simpleDateFormat.format(date);
            f0.o(format, "{\n                Simple…startDate))\n            }");
            return format;
        }

        @NotNull
        public final String c(long j10, long j11) {
            Date date;
            SimpleDateFormat simpleDateFormat;
            Date date2;
            SimpleDateFormat simpleDateFormat2;
            s0 s0Var = s0.f92571a;
            Object[] objArr = new Object[2];
            if (u(j11, System.currentTimeMillis())) {
                simpleDateFormat = new SimpleDateFormat("MMM dd", Locale.getDefault());
                date = new Date(j10);
            } else {
                simpleDateFormat = new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault());
                date = new Date(j10);
            }
            objArr[0] = simpleDateFormat.format(date);
            if (u(j11, System.currentTimeMillis())) {
                simpleDateFormat2 = new SimpleDateFormat("MMM dd", Locale.getDefault());
                date2 = new Date(j11);
            } else {
                simpleDateFormat2 = new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault());
                date2 = new Date(j11);
            }
            objArr[1] = simpleDateFormat2.format(date2);
            String format = String.format("%s - %s", Arrays.copyOf(objArr, 2));
            f0.o(format, "format(format, *args)");
            return format;
        }

        @NotNull
        public final SpannableString d(@NotNull Context context, long j10) {
            f0.p(context, "context");
            return com.tplink.apps.extensions.spannable.a.f29779a.g(context, FlowUnitUtils.f((double) j10), p(j10), e7.c.d(context, 24));
        }

        public final long f(long j10) {
            Calendar L = b7.b.L();
            L.setTimeInMillis(j10);
            int T = b7.b.T(new Date(L.getTimeInMillis())) - 1;
            return T == 6 ? L.getTimeInMillis() : b7.b.I(L, 6 - T).getTimeInMillis();
        }

        public final long h(long j10) {
            Calendar L = b7.b.L();
            L.setTimeInMillis(j10);
            return b7.b.I(L, -(b7.b.T(new Date(L.getTimeInMillis())) - 1)).getTimeInMillis();
        }

        public final long m(long j10, @NotNull String str) {
            f0.p(str, "periodMode");
            Calendar L = b7.b.L();
            L.set(11, 12);
            L.setTimeInMillis(j10);
            Calendar I = f0.g(str, "day") ? b7.b.I(L, -6) : b7.b.J(b7.b.I(L, 1), -1);
            I.set(11, 0);
            I.set(12, 0);
            I.set(13, 0);
            I.set(14, 0);
            return I.getTimeInMillis();
        }

        public final long n(long j10, @NotNull String str) {
            f0.p(str, "periodMode");
            Calendar L = b7.b.L();
            L.set(11, 12);
            L.setTimeInMillis(j10);
            Calendar I = b7.b.I(L, f0.g(str, "day") ? -6 : (-b7.b.T(new Date(L.getTimeInMillis()))) - 20);
            I.set(11, 0);
            I.set(12, 0);
            I.set(13, 0);
            I.set(14, 0);
            return I.getTimeInMillis();
        }

        @NotNull
        public final com.tplink.apps.design.chart.c o(@NotNull BarChart barChart, @NotNull Context context, @NotNull l<? super Integer, String> lVar) {
            f0.p(barChart, "barChart");
            f0.p(context, "context");
            f0.p(lVar, "timeAction");
            com.github.mikephil.charting.renderer.g renderer = barChart.getRenderer();
            f0.n(renderer, "null cannot be cast to non-null type com.tplink.apps.design.chart.AccessibilityBarChartRenderer");
            return new com.tplink.apps.design.chart.c(barChart, (com.tplink.apps.design.chart.a) renderer, new C0366a(barChart, lVar, context));
        }

        @NotNull
        public final String p(long j10) {
            int i10 = (j10 > 1024000 ? 1 : (j10 == 1024000 ? 0 : -1));
            double d10 = (double) j10;
            String k10 = i10 < 0 ? FlowUnitUtils.k(d10) : FlowUnitUtils.q(d10);
            f0.o(k10, "{\n                FlowUn…          )\n            }");
            return k10;
        }

        public final int q(int i10) {
            Calendar L = b7.b.L();
            L.set(7, x(i10));
            switch (L.get(7)) {
                case 1:
                    return c.k.week_abbreviation_sunday;
                case 2:
                    return c.k.week_abbreviation_monday;
                case 3:
                    return c.k.week_abbreviation_tuesday;
                case 4:
                    return c.k.week_abbreviation_wednesday;
                case 5:
                    return c.k.week_abbreviation_thursday;
                case 6:
                    return c.k.week_abbreviation_friday;
                default:
                    return c.k.week_abbreviation_saturday;
            }
        }

        public final boolean r(long j10, long j11) {
            Calendar L = b7.b.L();
            L.setTimeInMillis(j10);
            Calendar L2 = b7.b.L();
            L2.setTimeInMillis(j11);
            return L.get(2) == L2.get(2);
        }

        public final boolean s(long j10) {
            return b7.b.k0(new Timestamp(j10), new Timestamp(j()));
        }

        public final boolean t(long j10) {
            return b7.b.k0(new Timestamp(j10), new Timestamp(l()));
        }

        public final boolean u(long j10, long j11) {
            Calendar L = b7.b.L();
            L.setTimeInMillis(j10);
            Calendar L2 = b7.b.L();
            L2.setTimeInMillis(j11);
            return L.get(1) == L2.get(1);
        }

        public final boolean v(long j10) {
            return b7.b.k0(new Timestamp(j10), new Timestamp(e()));
        }

        public final boolean w(long j10) {
            return b7.b.k0(new Timestamp(j10), new Timestamp(i()));
        }
    }
}
