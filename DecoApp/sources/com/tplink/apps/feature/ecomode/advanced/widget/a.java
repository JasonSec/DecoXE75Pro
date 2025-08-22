package com.tplink.apps.feature.ecomode.advanced.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import b7.b;
import com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo;
import com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem;
import com.tplink.apps.data.ecomode.advanced.model.PowerModeBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.design.snackbar.TPSnackBar;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Marker;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\u001a\u0012\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001\u001a\u0012\u0010\u0006\u001a\u00020\u0003*\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0001\u001a\u0014\u0010\u0007\u001a\u00020\u0003*\u0004\u0018\u00010\u00052\u0006\u0010\u0002\u001a\u00020\u0001\u001a\u0014\u0010\b\u001a\u00020\u0003*\u0004\u0018\u00010\u00052\u0006\u0010\u0002\u001a\u00020\u0001\u001a+\u0010\r\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000e\u001a\f\u0010\u000f\u001a\u00020\u000b*\u0004\u0018\u00010\u0003\u001a/\u0010\u0010\u001a\u00020\u0003*\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0010\u0010\u000e\u001a!\u0010\u0012\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\"\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0014\u001a\u0004\u0018\u00010\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0000\u001a$\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\n\u001a\u0004\u0018\u00010\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002\u001a\u001a\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002\u001a \u0010!\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u0005H\u0002\u001a(\u0010%\u001a\u0012\u0012\u0004\u0012\u00020\u00170#j\b\u0012\u0004\u0012\u00020\u0017`$2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u0005H\u0002\u001a(\u0010)\u001a\u0012\u0012\u0004\u0012\u00020\u00170#j\b\u0012\u0004\u0012\u00020\u0017`$2\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&H\u0002\u001a!\u0010,\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\u000b2\b\u0010+\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b,\u0010-\u001a2\u00100\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00170/2\u0006\u0010.\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u0005H\u0002\u001a2\u00101\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00170/2\u0006\u0010.\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u0005H\u0002\u001a(\u00103\u001a\u00020\u000b2\u0016\u0010(\u001a\u0012\u0012\u0004\u0012\u00020\u00170#j\b\u0012\u0004\u0012\u00020\u0017`$2\u0006\u00102\u001a\u00020\u000bH\u0002\u001a2\u00107\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00170/2\u0006\u00104\u001a\u00020\u000b2\u0006\u00105\u001a\u00020\u000b2\u0006\u00106\u001a\u00020\u0017H\u0002\u001a0\u00109\u001a\u00020\u000b2\u0016\u0010(\u001a\u0012\u0012\u0004\u0012\u00020\u00170#j\b\u0012\u0004\u0012\u00020\u0017`$2\u0006\u00102\u001a\u00020\u000b2\u0006\u00108\u001a\u00020\u0017H\u0002\u001a<\u0010<\u001a\u00020\u00032\u0006\u0010:\u001a\u00020\u000b2\u0018\u0010;\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00170/2\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002\u001a\u0018\u0010>\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010=\u001a\u00020\u000bH\u0002\u001a\u0014\u0010?\u001a\u0004\u0018\u00010\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002\u001a\u0012\u0010A\u001a\u0004\u0018\u00010\u00032\u0006\u0010@\u001a\u00020\u0019H\u0002\u001a\u0018\u0010C\u001a\u00020\u00172\u0006\u0010:\u001a\u00020\u000b2\u0006\u0010B\u001a\u00020\u000bH\u0002\u001a\u001a\u0010E\u001a\u00020D*\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0002\u001a\u00020\u0001\u001a4\u0010I\u001a\u00020H*\u00020\u00052\u0006\u0010F\u001a\u00020D2\u0006\u0010.\u001a\u00020\u000b2\u0006\u0010G\u001a\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u001a\u001c\u0010K\u001a\u0004\u0018\u00010\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010J\u001a\u00020\u000bH\u0002\u001a*\u0010L\u001a\u00020H*\u00020\u00052\u0006\u0010F\u001a\u00020D2\u0006\u0010.\u001a\u00020\u000b2\u0006\u0010G\u001a\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u0001\u001a(\u0010M\u001a\u00020\u000b2\u0016\u0010(\u001a\u0012\u0012\u0004\u0012\u00020\u00170#j\b\u0012\u0004\u0012\u00020\u0017`$2\u0006\u00102\u001a\u00020\u000bH\u0002\u001a\u001c\u0010O\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010N\u001a\u0004\u0018\u00010\t\u001a0\u0010Q\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030P2\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0014\u001a\u0004\u0018\u00010\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0000H\u0002\u001aR\u0010R\u001a4\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00170/\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00170/\u0018\u00010P2\u0006\u0010.\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u0005H\u0002\u001aj\u0010Y\u001a4\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00170/\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00170/\u0018\u00010P2\u0006\u0010S\u001a\u00020\u000b2\u0006\u0010T\u001a\u00020\u000b2\u0006\u0010U\u001a\u00020\u00172\u0006\u0010V\u001a\u00020\u000b2\u0006\u0010W\u001a\u00020\u000b2\u0006\u0010X\u001a\u00020\u0017H\u0002\u001a\u001c\u0010]\u001a\u00020H*\u0004\u0018\u00010Z2\u0006\u0010[\u001a\u00020\u00032\u0006\u0010\\\u001a\u00020\u000b\u001a\u001c\u0010a\u001a\u00020H*\u00020^2\u0006\u0010_\u001a\u00020\u00172\b\b\u0002\u0010`\u001a\u00020\u000b\"\u0014\u0010c\u001a\u00020\u00038\u0006XT¢\u0006\u0006\n\u0004\ba\u0010b\"\u0014\u0010e\u001a\u00020\u000b8\u0006XT¢\u0006\u0006\n\u0004\bd\u0010C\"\u0014\u0010f\u001a\u00020\u000b8\u0006XT¢\u0006\u0006\n\u0004\b)\u0010C\"\u0014\u0010g\u001a\u00020\u000b8\u0006XT¢\u0006\u0006\n\u0004\bI\u0010C\"\u0014\u0010h\u001a\u00020\u000b8\u0006XT¢\u0006\u0006\n\u0004\bL\u0010C\"\u0014\u0010i\u001a\u00020\u000b8\u0006XT¢\u0006\u0006\n\u0004\bA\u0010C\"\u0014\u0010j\u001a\u00020\u000b8\u0006XT¢\u0006\u0006\n\u0004\b%\u0010C\"\u0014\u0010k\u001a\u00020\u000b8\u0006XT¢\u0006\u0006\n\u0004\b7\u0010C\"\u0014\u0010l\u001a\u00020\u000b8\u0006XT¢\u0006\u0006\n\u0004\b\u0004\u0010C\"\u0014\u0010m\u001a\u00020\u000b8\u0006XT¢\u0006\u0006\n\u0004\b<\u0010C\"\u0014\u0010n\u001a\u00020\u000b8\u0006XT¢\u0006\u0006\n\u0004\bK\u0010C\"\u0014\u0010o\u001a\u00020\u000b8\u0006XT¢\u0006\u0006\n\u0004\bM\u0010C\"\u0014\u0010p\u001a\u00020\u000b8\u0006XT¢\u0006\u0006\n\u0004\b3\u0010C\"\u0014\u0010q\u001a\u00020\u000b8\u0006XT¢\u0006\u0006\n\u0004\b1\u0010C\"\u0014\u0010r\u001a\u00020\u000b8\u0006XT¢\u0006\u0006\n\u0004\bY\u0010C\"\u0014\u0010s\u001a\u00020\u000b8\u0006XT¢\u0006\u0006\n\u0004\bR\u0010C\"\u0014\u0010t\u001a\u00020\u000b8\u0006XT¢\u0006\u0006\n\u0004\bQ\u0010C\"\u0014\u0010u\u001a\u00020\u000b8\u0006XT¢\u0006\u0006\n\u0004\b9\u0010C¨\u0006v"}, d2 = {"Lcom/tplink/apps/data/ecomode/advanced/model/EcoModeDeviceItem;", "Landroid/content/Context;", "context", "", "i", "Lcom/tplink/apps/data/ecomode/advanced/model/PowerModeBean;", "y", "w", "B", "Lcom/tplink/apps/data/ecomode/advanced/model/EcoModeAdvancedSettingsInfo;", "ecoMode", "", "timeZone", "x", "(Lcom/tplink/apps/data/ecomode/advanced/model/EcoModeDeviceItem;Landroid/content/Context;Lcom/tplink/apps/data/ecomode/advanced/model/EcoModeAdvancedSettingsInfo;Ljava/lang/Integer;)Ljava/lang/String;", "z", "u", "offset", "K", "(Ljava/lang/Integer;Landroid/content/Context;)Ljava/lang/String;", "ecoModeBean", "ecoItem", "s", "", "isActive", "Ljava/util/Calendar;", "deviceCalender", "H", "deviceItem", "F", "day", "minute", "bean", "E", "dayIndex", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "g", "", "", "list", "c", "", "configure", "G", "(ILjava/lang/Byte;)Z", "curDay", "Lkotlin/Triple;", "t", "n", "currentIndex", "m", "nextPeriodStartTime", "nextDay", "isFindNextWeek", "h", "lastEndIndex", "r", "deviceDay", "nextStartOrEndTriple", "j", "bit", "D", "v", "calendar", "f", "nextEffectiveDay", "I", "Lcom/tplink/apps/feature/ecomode/advanced/bean/a;", "A", "progressBean", "curMin", "Lkotlin/d1;", "d", "dayFormer", "k", "e", "l", "eco", "C", "Lkotlin/Pair;", "q", "p", "nextEndMinute", "nextStartMinute", "isStartTimeNextWeek", "nextEndDay", "nextStartDay", "isEndTimeNextWeek", "o", "Landroid/view/View;", "message", "top", "J", "Landroid/widget/LinearLayout;", "isLargeFontScale", "marginTopWhenVertical", "a", "Ljava/lang/String;", "TIME_FORMAT", "b", "SECOND_SIZE", "NUM_SIX", "NUM_SEVEN", "NUM_FIVE", "NUM_EIGHT", "NUM_FORTY_EIGHT", "NUM_FORTY_SEVEN", "NUM_FORTY_SIX", "GRANULARITY", "ALL_DAY_MINUTE", "MON", "TUE", "WED", "THU", "FRI", "SAT", "SUN", "ecomode_release"}, k = 2, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final String f31077a = "%s %s";

    /* renamed from: b  reason: collision with root package name */
    public static final int f31078b = 60;

    /* renamed from: c  reason: collision with root package name */
    public static final int f31079c = 6;

    /* renamed from: d  reason: collision with root package name */
    public static final int f31080d = 7;

    /* renamed from: e  reason: collision with root package name */
    public static final int f31081e = 5;

    /* renamed from: f  reason: collision with root package name */
    public static final int f31082f = 8;

    /* renamed from: g  reason: collision with root package name */
    public static final int f31083g = 48;

    /* renamed from: h  reason: collision with root package name */
    public static final int f31084h = 47;

    /* renamed from: i  reason: collision with root package name */
    public static final int f31085i = 46;

    /* renamed from: j  reason: collision with root package name */
    public static final int f31086j = 30;

    /* renamed from: k  reason: collision with root package name */
    public static final int f31087k = 1440;

    /* renamed from: l  reason: collision with root package name */
    public static final int f31088l = 0;

    /* renamed from: m  reason: collision with root package name */
    public static final int f31089m = 1;

    /* renamed from: n  reason: collision with root package name */
    public static final int f31090n = 2;

    /* renamed from: o  reason: collision with root package name */
    public static final int f31091o = 3;

    /* renamed from: p  reason: collision with root package name */
    public static final int f31092p = 4;

    /* renamed from: q  reason: collision with root package name */
    public static final int f31093q = 5;

    /* renamed from: r  reason: collision with root package name */
    public static final int f31094r = 6;

    @NotNull
    public static final com.tplink.apps.feature.ecomode.advanced.bean.a A(@NotNull PowerModeBean powerModeBean, @NotNull Calendar calendar, @NotNull Context context) {
        f0.p(powerModeBean, "<this>");
        f0.p(calendar, "deviceCalender");
        f0.p(context, "context");
        com.tplink.apps.feature.ecomode.advanced.bean.a aVar = new com.tplink.apps.feature.ecomode.advanced.bean.a((String) null, (Integer) null, (String) null, (Integer) null, 15, (u) null);
        int i10 = calendar.get(7) - 1;
        int i11 = (calendar.get(11) * 60) + calendar.get(12);
        d(powerModeBean, aVar, i10, i11, context, calendar);
        e(powerModeBean, aVar, i10, i11, context);
        return aVar;
    }

    @NotNull
    public static final String B(@Nullable PowerModeBean powerModeBean, @NotNull Context context) {
        String str;
        String str2;
        f0.p(context, "context");
        if (powerModeBean == null) {
            String string = context.getString(c.h.mp_ad_eco_always_on);
            f0.o(string, "context.getString(R.string.mp_ad_eco_always_on)");
            return string;
        }
        String scheduleMode = powerModeBean.getScheduleMode();
        if (scheduleMode != null) {
            int hashCode = scheduleMode.hashCode();
            if (hashCode != -1349088399) {
                if (hashCode != 95346201) {
                    if (hashCode == 1525159659 && scheduleMode.equals("workday")) {
                        str2 = context.getString(c.h.mp_ad_workday);
                        str = "context.getString(R.string.mp_ad_workday)";
                    }
                } else if (scheduleMode.equals("daily")) {
                    str2 = context.getString(c.h.mp_ad_every_day);
                    str = "context.getString(R.string.mp_ad_every_day)";
                }
            } else if (scheduleMode.equals("custom")) {
                str2 = context.getString(c.h.mp_ad_custom_days);
                str = "context.getString(R.string.mp_ad_custom_days)";
            }
            f0.o(str2, str);
            return str2;
        }
        String string2 = context.getString(c.h.mp_ad_eco_always_on);
        f0.o(string2, "context.getString(R.string.mp_ad_eco_always_on)");
        return string2;
    }

    @NotNull
    public static final String C(@NotNull EcoModeDeviceItem ecoModeDeviceItem, @NotNull Context context, @Nullable EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo) {
        f0.p(ecoModeDeviceItem, "<this>");
        f0.p(context, "context");
        Pair<String, String> q10 = q(context, ecoModeAdvancedSettingsInfo, ecoModeDeviceItem);
        String string = context.getString(c.h.mp_ad_eco_mode_v2_skip_next_message, new Object[]{q10.getFirst(), q10.getSecond()});
        f0.o(string, "context.getString(R.stri… pair.first, pair.second)");
        return string;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x004b, code lost:
        kotlin.jvm.internal.f0.o(r2, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:?, code lost:
        return r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static final java.lang.String D(android.content.Context r2, int r3) {
        /*
            r0 = 0
            if (r3 < 0) goto L_0x0007
            r1 = 7
            if (r3 >= r1) goto L_0x0007
            r0 = 1
        L_0x0007:
            if (r0 == 0) goto L_0x004f
            switch(r3) {
                case 0: goto L_0x0043;
                case 1: goto L_0x003a;
                case 2: goto L_0x0031;
                case 3: goto L_0x0028;
                case 4: goto L_0x001f;
                case 5: goto L_0x0016;
                case 6: goto L_0x000d;
                default: goto L_0x000c;
            }
        L_0x000c:
            goto L_0x004f
        L_0x000d:
            int r3 = com.tplink.apps.design.c.k.parent_control_time_control_sunday
            java.lang.String r2 = r2.getString(r3)
            java.lang.String r3 = "context.getString(com.tp…trol_time_control_sunday)"
            goto L_0x004b
        L_0x0016:
            int r3 = com.tplink.apps.design.c.k.parent_control_time_control_saturday
            java.lang.String r2 = r2.getString(r3)
            java.lang.String r3 = "context.getString(com.tp…ol_time_control_saturday)"
            goto L_0x004b
        L_0x001f:
            int r3 = com.tplink.apps.design.c.k.parent_control_time_control_friday
            java.lang.String r2 = r2.getString(r3)
            java.lang.String r3 = "context.getString(com.tp…trol_time_control_friday)"
            goto L_0x004b
        L_0x0028:
            int r3 = com.tplink.apps.design.c.k.parent_control_time_control_thursday
            java.lang.String r2 = r2.getString(r3)
            java.lang.String r3 = "context.getString(com.tp…ol_time_control_thursday)"
            goto L_0x004b
        L_0x0031:
            int r3 = com.tplink.apps.design.c.k.parent_control_time_control_wednesday
            java.lang.String r2 = r2.getString(r3)
            java.lang.String r3 = "context.getString(com.tp…l_time_control_wednesday)"
            goto L_0x004b
        L_0x003a:
            int r3 = com.tplink.apps.design.c.k.parent_control_time_control_tuesday
            java.lang.String r2 = r2.getString(r3)
            java.lang.String r3 = "context.getString(com.tp…rol_time_control_tuesday)"
            goto L_0x004b
        L_0x0043:
            int r3 = com.tplink.apps.design.c.k.parent_control_time_control_monday
            java.lang.String r2 = r2.getString(r3)
            java.lang.String r3 = "context.getString(com.tp…trol_time_control_monday)"
        L_0x004b:
            kotlin.jvm.internal.f0.o(r2, r3)
            goto L_0x0051
        L_0x004f:
            java.lang.String r2 = ""
        L_0x0051:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.advanced.widget.a.D(android.content.Context, int):java.lang.String");
    }

    private static final boolean E(int i10, int i11, PowerModeBean powerModeBean) {
        ArrayList<Boolean> g10 = g(i10, powerModeBean);
        int i12 = i11 / 30;
        if (i12 < g10.size() && g10.size() >= 48) {
            Boolean bool = g10.get(i12);
            f0.o(bool, "dayList[minute / GRANULARITY]");
            if (bool.booleanValue()) {
                return true;
            }
        }
        return false;
    }

    private static final boolean F(EcoModeDeviceItem ecoModeDeviceItem, Calendar calendar) {
        if (ecoModeDeviceItem.getPowerMode() == null || calendar == null) {
            return true;
        }
        PowerModeBean powerMode = ecoModeDeviceItem.getPowerMode();
        f0.m(powerMode);
        return E(calendar.get(7) - 1, (calendar.get(11) * 60) + calendar.get(12), powerMode);
    }

    private static final boolean G(int i10, Byte b10) {
        return b10 != null && ((1 << (6 - i10)) & b10.byteValue()) == 0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r1 = r2.getPowerMode();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static final boolean H(boolean r1, com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem r2, java.util.Calendar r3) {
        /*
            if (r1 == 0) goto L_0x0020
            if (r2 == 0) goto L_0x000f
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r2.getPowerMode()
            if (r1 == 0) goto L_0x000f
            java.lang.String r1 = r1.getBeyondScheduleMode()
            goto L_0x0010
        L_0x000f:
            r1 = 0
        L_0x0010:
            java.lang.String r0 = "auto"
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r0)
            if (r1 == 0) goto L_0x001e
            boolean r1 = F(r2, r3)
            if (r1 == 0) goto L_0x0020
        L_0x001e:
            r1 = 1
            goto L_0x0021
        L_0x0020:
            r1 = 0
        L_0x0021:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.advanced.widget.a.H(boolean, com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem, java.util.Calendar):boolean");
    }

    private static final boolean I(int i10, int i11) {
        return i10 == 6 && i11 == 0;
    }

    public static final void J(@Nullable View view, @NotNull String str, int i10) {
        f0.p(str, "message");
        if (view != null) {
            TPSnackBar.a aVar = new TPSnackBar.a(view, str);
            aVar.U(true);
            aVar.L(true);
            aVar.V(i10);
            aVar.a().q();
        }
    }

    private static final String K(Integer num, Context context) {
        String str;
        String str2;
        if (num == null) {
            return "";
        }
        if (num.intValue() < 0) {
            str2 = context.getString(c.h.mp_ad_utc, new Object[]{String.valueOf(num.intValue() / 60)});
            str = "{\n        context.getStr…D_SIZE).toString())\n    }";
        } else {
            s0 s0Var = s0.f92571a;
            String format = String.format("%s%s", Arrays.copyOf(new Object[]{Marker.ANY_NON_NULL_MARKER, Integer.valueOf(num.intValue() / 60)}, 2));
            f0.o(format, "format(format, *args)");
            str2 = context.getString(c.h.mp_ad_utc, new Object[]{format});
            str = "{\n        val utcOffset …_ad_utc, utcOffset)\n    }";
        }
        f0.o(str2, str);
        return str2;
    }

    public static final void a(@NotNull LinearLayout linearLayout, boolean z10, int i10) {
        f0.p(linearLayout, "<this>");
        if (z10) {
            linearLayout.setOrientation(1);
            int childCount = linearLayout.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = linearLayout.getChildAt(i11);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                layoutParams.width = -1;
                layoutParams.height = -2;
                if (layoutParams instanceof LinearLayout.LayoutParams) {
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                    layoutParams2.weight = 0.0f;
                    if (i11 != 0) {
                        layoutParams2.topMargin = i10;
                    }
                }
                childAt.setLayoutParams(layoutParams);
            }
        } else {
            linearLayout.setOrientation(0);
            int childCount2 = linearLayout.getChildCount();
            for (int i12 = 0; i12 < childCount2; i12++) {
                View childAt2 = linearLayout.getChildAt(i12);
                ViewGroup.LayoutParams layoutParams3 = childAt2.getLayoutParams();
                layoutParams3.width = 0;
                layoutParams3.height = -2;
                if (layoutParams3 instanceof LinearLayout.LayoutParams) {
                    LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                    layoutParams4.weight = 1.0f;
                    layoutParams4.topMargin = 0;
                }
                childAt2.setLayoutParams(layoutParams3);
            }
        }
        linearLayout.requestLayout();
    }

    public static /* synthetic */ void b(LinearLayout linearLayout, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        a(linearLayout, z10, i10);
    }

    private static final ArrayList<Boolean> c(List<Short> list) {
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            return new ArrayList<>(48);
        }
        ArrayList<Boolean> arrayList = new ArrayList<>(48);
        for (int i10 = 0; i10 < 6; i10++) {
            for (int i11 = 0; i11 < 8; i11++) {
                arrayList.add(Boolean.valueOf(((list.get(i10).shortValue() >> i11) & 1) == 1));
            }
        }
        return arrayList;
    }

    public static final void d(@NotNull PowerModeBean powerModeBean, @NotNull com.tplink.apps.feature.ecomode.advanced.bean.a aVar, int i10, int i11, @NotNull Context context, @Nullable Calendar calendar) {
        int i12;
        f0.p(powerModeBean, "<this>");
        f0.p(aVar, "progressBean");
        f0.p(context, "context");
        int l10 = l(g(i10, powerModeBean), i11 / 30);
        if (l10 != -1) {
            int i13 = l10 * 30;
            aVar.k(b.v(context, i13));
            i12 = i11 - i13;
        } else {
            int i14 = 0;
            while (i14 < 7) {
                int l11 = l(g(((i10 - i14) + 6) % 7, powerModeBean), 47);
                if (l11 != -1) {
                    if (l11 != 47) {
                        aVar.k(b.v(context, l11 * 30));
                        i11 += (47 - l11) * 60;
                    } else {
                        aVar.k(b.v(context, 0));
                        i14 *= i14;
                    }
                    i12 = i11 + (i14 * 1440);
                } else {
                    i14++;
                }
            }
            return;
        }
        aVar.l(Integer.valueOf(i12));
    }

    public static final void e(@NotNull PowerModeBean powerModeBean, @NotNull com.tplink.apps.feature.ecomode.advanced.bean.a aVar, int i10, int i11, @NotNull Context context) {
        String str;
        int i12;
        Integer valueOf;
        String str2;
        f0.p(powerModeBean, "<this>");
        f0.p(aVar, "progressBean");
        f0.p(context, "context");
        int m10 = m(g(i10, powerModeBean), i11 / 30);
        if (m10 != -1) {
            aVar.m(b.v(context, m10));
            valueOf = Integer.valueOf(m10 - i11);
        } else {
            int i13 = 0;
            while (i13 < 7) {
                int i14 = ((i10 + i13) + 1) % 7;
                int m11 = m(g(i14, powerModeBean), 0);
                if (m11 != -1) {
                    int i15 = i14 - i10;
                    if (m11 != 0) {
                        if (i15 == 1 || I(i10, i14)) {
                            s0 s0Var = s0.f92571a;
                            str2 = String.format(f31077a, Arrays.copyOf(new Object[]{b.v(context, m11), context.getString(c.k.common_tomorrow)}, 2));
                        } else if (i14 == i10) {
                            s0 s0Var2 = s0.f92571a;
                            str2 = String.format(f31077a, Arrays.copyOf(new Object[]{b.v(context, m11), context.getString(c.h.mp_ad_eco_mode_next_week, new Object[]{D(context, i14)})}, 2));
                        } else {
                            s0 s0Var3 = s0.f92571a;
                            str2 = String.format(f31077a, Arrays.copyOf(new Object[]{b.v(context, m11), D(context, (i14 + 6) % 7)}, 2));
                        }
                        f0.o(str2, "format(format, *args)");
                        aVar.m(str2);
                        i12 = (1440 - i11) + m11;
                    } else {
                        if (i15 == 1 || I(i10, i14)) {
                            s0 s0Var4 = s0.f92571a;
                            str = String.format(f31077a, Arrays.copyOf(new Object[]{b.v(context, 0), context.getString(c.k.common_tomorrow)}, 2));
                        } else if (i14 == i10) {
                            s0 s0Var5 = s0.f92571a;
                            str = String.format(f31077a, Arrays.copyOf(new Object[]{b.v(context, 0), context.getString(c.h.mp_ad_eco_mode_next_week, new Object[]{D(context, i10)})}, 2));
                        } else {
                            s0 s0Var6 = s0.f92571a;
                            str = String.format(f31077a, Arrays.copyOf(new Object[]{b.v(context, m11), D(context, (i14 + 6) % 7)}, 2));
                        }
                        f0.o(str, "format(format, *args)");
                        aVar.m(str);
                        i12 = 1440 - i11;
                    }
                    valueOf = Integer.valueOf(i12 + (i13 * 1440));
                } else {
                    i13++;
                }
            }
            return;
        }
        aVar.n(valueOf);
    }

    private static final String f(Calendar calendar) {
        return new SimpleDateFormat("MMM dd", Locale.US).format(calendar.getTime());
    }

    private static final ArrayList<Boolean> g(int i10, PowerModeBean powerModeBean) {
        List<Short> list;
        if (f0.g("daily", powerModeBean.getScheduleMode())) {
            list = powerModeBean.getDailyTime();
        } else if (f0.g("workday", powerModeBean.getScheduleMode())) {
            list = G(i10, powerModeBean.getWorkdayConfig()) ? powerModeBean.getWeekendTime() : powerModeBean.getWorkdayTime();
        } else {
            List<List<Short>> customTime = powerModeBean.getCustomTime();
            list = customTime != null ? customTime.get(i10) : null;
        }
        return c(list);
    }

    private static final Triple<Integer, Integer, Boolean> h(int i10, int i11, boolean z10) {
        return i10 < 0 ? new Triple<>(Integer.valueOf(i11), 0, Boolean.valueOf(z10)) : new Triple<>(Integer.valueOf(i11), Integer.valueOf(i10), Boolean.valueOf(z10));
    }

    @NotNull
    public static final String i(@NotNull EcoModeDeviceItem ecoModeDeviceItem, @NotNull Context context) {
        String str;
        String str2;
        f0.p(ecoModeDeviceItem, "<this>");
        f0.p(context, "context");
        Boolean isActive = ecoModeDeviceItem.isActive();
        Boolean bool = Boolean.TRUE;
        if (f0.g(isActive, bool)) {
            int i10 = c.h.mp_ad_eco_mode_current_in;
            Object[] objArr = new Object[1];
            PowerModeBean powerMode = ecoModeDeviceItem.getPowerMode();
            objArr[0] = powerMode != null ? y(powerMode, context) : null;
            str2 = context.getString(i10, objArr);
            str = "{\n        context.getStr…rModeType(context))\n    }";
        } else if (f0.g(ecoModeDeviceItem.getEnable(), bool)) {
            str2 = context.getString(c.h.mp_ad_eco_mode_inactive);
            str = "{\n        context.getStr…_eco_mode_inactive)\n    }";
        } else {
            str2 = context.getString(c.h.mp_ad_eco_mode_is_off);
            str = "{\n        context.getStr…ad_eco_mode_is_off)\n    }";
        }
        f0.o(str2, str);
        return str2;
    }

    private static final String j(int i10, Triple<Integer, Integer, Boolean> triple, Context context, Calendar calendar) {
        String format;
        if (triple.getThird().booleanValue()) {
            if (i10 == triple.getFirst().intValue()) {
                s0 s0Var = s0.f92571a;
                format = String.format(f31077a, Arrays.copyOf(new Object[]{b.v(context, triple.getSecond().intValue()), context.getString(c.h.mp_ad_eco_mode_next_week, new Object[]{D(context, (triple.getFirst().intValue() + 6) % 7)})}, 2));
            } else {
                s0 s0Var2 = s0.f92571a;
                format = String.format(f31077a, Arrays.copyOf(new Object[]{b.v(context, triple.getSecond().intValue()), context.getString(c.h.mp_ad_eco_mode_on_someday, new Object[]{v(calendar)})}, 2));
            }
        } else if (i10 == triple.getFirst().intValue()) {
            String v10 = b.v(context, triple.getSecond().intValue());
            f0.o(v10, "{\n        TimestampUtils…OrEndTriple.second)\n    }");
            return v10;
        } else if (triple.getFirst().intValue() - i10 == 1 || I(i10, triple.getFirst().intValue())) {
            s0 s0Var3 = s0.f92571a;
            format = String.format(f31077a, Arrays.copyOf(new Object[]{b.v(context, triple.getSecond().intValue()), context.getString(c.k.common_tomorrow)}, 2));
        } else {
            s0 s0Var4 = s0.f92571a;
            format = String.format(f31077a, Arrays.copyOf(new Object[]{b.v(context, triple.getSecond().intValue()), context.getString(c.h.mp_ad_eco_mode_on_someday, new Object[]{D(context, (triple.getFirst().intValue() + 6) % 7)})}, 2));
        }
        f0.o(format, "format(format, *args)");
        return format;
    }

    private static final String k(Calendar calendar, int i10) {
        Calendar instance = Calendar.getInstance();
        if (calendar != null) {
            instance = Calendar.getInstance(calendar.getTimeZone());
            instance.setTime(calendar.getTime());
            instance.add(5, i10 * -1);
        }
        f0.o(instance, "nextCalendar");
        return f(instance);
    }

    private static final int l(ArrayList<Boolean> arrayList, int i10) {
        if (arrayList.size() < 48) {
            return -1;
        }
        while (-1 < i10) {
            if (i10 == 47 && !arrayList.get(i10).booleanValue()) {
                return i10;
            }
            if (i10 == 0 && !arrayList.get(i10).booleanValue()) {
                return 0;
            }
            if (i10 > 0) {
                Boolean bool = arrayList.get(i10);
                f0.o(bool, "list[ind]");
                if (bool.booleanValue() && !arrayList.get(i10 - 1).booleanValue()) {
                    return i10;
                }
            }
            i10--;
        }
        return -1;
    }

    private static final int m(ArrayList<Boolean> arrayList, int i10) {
        if (arrayList.size() >= 48 && i10 < 47) {
            while (i10 < 47) {
                if (i10 == 0 && !arrayList.get(0).booleanValue()) {
                    return 0;
                }
                Boolean bool = arrayList.get(i10);
                f0.o(bool, "list[ind]");
                if (bool.booleanValue()) {
                    int i11 = i10 + 1;
                    if (!arrayList.get(i11).booleanValue()) {
                        return i11 * 30;
                    }
                }
                i10++;
            }
        }
        return -1;
    }

    private static final Triple<Integer, Integer, Boolean> n(int i10, int i11, PowerModeBean powerModeBean) {
        int i12;
        Triple<Integer, Integer, Boolean> triple;
        int i13 = 0;
        boolean z10 = false;
        while (true) {
            if (i13 >= 8) {
                i12 = -1;
                break;
            }
            boolean z11 = i13 == 7;
            i12 = m(g(i10, powerModeBean), i13 == 0 ? i11 / 30 : 0);
            if (i12 >= 0) {
                z10 = z11;
                break;
            }
            i10 = (i10 + 1) % 7;
            i13++;
            z10 = z11;
        }
        Integer valueOf = Integer.valueOf(i10);
        if (i12 < 0) {
            Boolean valueOf2 = Boolean.valueOf(z10);
        } else {
            triple = new Triple<>(valueOf, Integer.valueOf(i12), Boolean.valueOf(z10));
        }
        return triple;
    }

    private static final Pair<Triple<Integer, Integer, Boolean>, Triple<Integer, Integer, Boolean>> o(int i10, int i11, boolean z10, int i12, int i13, boolean z11) {
        if (i10 >= 0) {
            return new Pair<>(new Triple(Integer.valueOf(i13), Integer.valueOf(i11), Boolean.valueOf(z10)), new Triple(Integer.valueOf(i12), Integer.valueOf(i10), Boolean.valueOf(z11)));
        }
        return null;
    }

    private static final Pair<Triple<Integer, Integer, Boolean>, Triple<Integer, Integer, Boolean>> p(int i10, int i11, PowerModeBean powerModeBean) {
        int i12;
        int i13 = i10;
        int i14 = i13;
        int i15 = -1;
        int i16 = -1;
        int i17 = 0;
        boolean z10 = false;
        boolean z11 = false;
        int i18 = 0;
        boolean z12 = true;
        while (true) {
            if (i17 >= 8) {
                i12 = i10;
                break;
            }
            ArrayList<Boolean> g10 = g(i13, powerModeBean);
            if (i15 == -1) {
                i15 = r(g10, i17 == 0 ? i11 / 30 : 0, z12);
                i18 = i17;
                z10 = i17 == 7;
                i14 = i13;
            }
            if (i15 >= 0 && i16 == -1) {
                i16 = m(g10, i17 == i18 ? i15 / 30 : 0);
                z11 = i17 == 7;
            }
            if (i16 >= 0) {
                i12 = i13;
                break;
            }
            i13 = (i13 + 1) % 7;
            Boolean bool = g10.get(g10.size() - 1);
            f0.o(bool, "dayList[dayList.size - 1]");
            z12 = bool.booleanValue();
            i17++;
        }
        return o(i16, i15, z10, i12, i14, z11);
    }

    private static final Pair<String, String> q(Context context, EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo, EcoModeDeviceItem ecoModeDeviceItem) {
        PowerModeBean powerModeBean = null;
        Calendar deviceCalendar = ecoModeAdvancedSettingsInfo != null ? ecoModeAdvancedSettingsInfo.getDeviceCalendar() : null;
        if (deviceCalendar != null) {
            if (ecoModeDeviceItem != null) {
                powerModeBean = ecoModeDeviceItem.getPowerMode();
            }
            if (powerModeBean != null) {
                int i10 = deviceCalendar.get(7) - 1;
                PowerModeBean powerMode = ecoModeDeviceItem.getPowerMode();
                f0.m(powerMode);
                Pair<Triple<Integer, Integer, Boolean>, Triple<Integer, Integer, Boolean>> p10 = p(i10, (deviceCalendar.get(11) * 60) + deviceCalendar.get(12), powerMode);
                return p10 == null ? new Pair<>("", "") : new Pair<>(j(i10, p10.component1(), context, deviceCalendar), j(i10, p10.component2(), context, deviceCalendar));
            }
        }
        return new Pair<>("", "");
    }

    private static final int r(ArrayList<Boolean> arrayList, int i10, boolean z10) {
        if (arrayList.size() >= 48 && i10 < 47) {
            while (i10 < 47) {
                if (i10 == 0) {
                    Boolean bool = arrayList.get(0);
                    f0.o(bool, "list[0]");
                    if (bool.booleanValue() && !z10) {
                        return 0;
                    }
                }
                if (!arrayList.get(i10).booleanValue()) {
                    int i11 = i10 + 1;
                    Boolean bool2 = arrayList.get(i11);
                    f0.o(bool2, "list[ind + 1]");
                    if (bool2.booleanValue()) {
                        return i11 * 30;
                    }
                }
                i10++;
            }
        }
        return -1;
    }

    @NotNull
    public static final String s(@NotNull Context context, @Nullable EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo, @Nullable EcoModeDeviceItem ecoModeDeviceItem) {
        Calendar deviceCalendar;
        f0.p(context, "context");
        if ((ecoModeDeviceItem != null ? ecoModeDeviceItem.getPowerMode() : null) == null || ecoModeAdvancedSettingsInfo == null || (deviceCalendar = ecoModeAdvancedSettingsInfo.getDeviceCalendar()) == null) {
            return "";
        }
        int i10 = deviceCalendar.get(7) - 1;
        int i11 = (deviceCalendar.get(11) * 60) + deviceCalendar.get(12);
        boolean H = H(f0.g(ecoModeDeviceItem.isActive(), Boolean.TRUE), ecoModeDeviceItem, deviceCalendar);
        PowerModeBean powerMode = ecoModeDeviceItem.getPowerMode();
        f0.m(powerMode);
        return j(i10, H ? n(i10, i11, powerMode) : t(i10, i11, powerMode), context, deviceCalendar);
    }

    private static final Triple<Integer, Integer, Boolean> t(int i10, int i11, PowerModeBean powerModeBean) {
        int i12;
        Triple<Integer, Integer, Boolean> triple;
        boolean z10 = true;
        int i13 = 0;
        boolean z11 = false;
        while (true) {
            if (i13 >= 8) {
                i12 = -1;
                break;
            }
            boolean z12 = i13 == 7;
            ArrayList<Boolean> g10 = g(i10, powerModeBean);
            i12 = r(g10, i13 == 0 ? i11 / 30 : 0, z10);
            if (i12 >= 0) {
                z11 = z12;
                break;
            }
            i10 = (i10 + 1) % 7;
            Boolean bool = g10.get(g10.size() - 1);
            f0.o(bool, "dayList[dayList.size - 1]");
            z10 = bool.booleanValue();
            i13++;
            z11 = z12;
        }
        Integer valueOf = Integer.valueOf(i10);
        if (i12 < 0) {
            Boolean valueOf2 = Boolean.valueOf(z11);
        } else {
            triple = new Triple<>(valueOf, Integer.valueOf(i12), Boolean.valueOf(z11));
        }
        return triple;
    }

    @NotNull
    public static final String u(@Nullable EcoModeDeviceItem ecoModeDeviceItem, @NotNull Context context, @Nullable EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo, @Nullable Integer num) {
        f0.p(context, "context");
        if (num == null) {
            return s(context, ecoModeAdvancedSettingsInfo, ecoModeDeviceItem);
        }
        return s(context, ecoModeAdvancedSettingsInfo, ecoModeDeviceItem) + K(num, context);
    }

    private static final String v(Calendar calendar) {
        Calendar instance = Calendar.getInstance();
        if (calendar != null) {
            instance = Calendar.getInstance(calendar.getTimeZone());
            instance.setTime(calendar.getTime());
            instance.add(5, 8);
        }
        f0.o(instance, "nextCalendar");
        return f(instance);
    }

    @NotNull
    public static final String w(@Nullable PowerModeBean powerModeBean, @NotNull Context context) {
        String str;
        String str2;
        f0.p(context, "context");
        if (powerModeBean == null) {
            String string = context.getString(c.h.mp_ad_eco_mode_v2_balanced);
            f0.o(string, "context.getString(R.stri…_ad_eco_mode_v2_balanced)");
            return string;
        }
        String type = powerModeBean.getType();
        if (type != null) {
            int hashCode = type.hashCode();
            if (hashCode != -965653354) {
                if (hashCode != -687751078) {
                    if (hashCode == -42890635 && type.equals("auto_power")) {
                        str2 = context.getString(c.h.mp_ad_eco_mode_smart_mode);
                        str = "context.getString(R.stri…p_ad_eco_mode_smart_mode)";
                    }
                } else if (type.equals("low_power")) {
                    str2 = context.getString(c.h.mp_ad_eco_mode_v2_efficient);
                    str = "context.getString(R.stri…ad_eco_mode_v2_efficient)";
                }
            } else if (type.equals("super_low_power")) {
                str2 = context.getString(c.h.mp_ad_eco_mode_v2_standby);
                str = "context.getString(R.stri…p_ad_eco_mode_v2_standby)";
            }
            f0.o(str2, str);
            return str2;
        }
        String string2 = context.getString(c.h.mp_ad_eco_mode_v2_balanced);
        f0.o(string2, "context.getString(R.stri…_ad_eco_mode_v2_balanced)");
        return string2;
    }

    @NotNull
    public static final String x(@NotNull EcoModeDeviceItem ecoModeDeviceItem, @NotNull Context context, @NotNull EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo, @Nullable Integer num) {
        String str;
        String str2;
        int hashCode;
        f0.p(ecoModeDeviceItem, "<this>");
        f0.p(context, "context");
        f0.p(ecoModeAdvancedSettingsInfo, "ecoMode");
        PowerModeBean powerMode = ecoModeDeviceItem.getPowerMode();
        String str3 = null;
        if (f0.g(powerMode != null ? powerMode.getType() : null, "auto_power")) {
            str = context.getString(c.h.mp_ad_eco_mode_smart_tip);
            str2 = "context.getString(R.stri…mp_ad_eco_mode_smart_tip)";
        } else {
            PowerModeBean powerMode2 = ecoModeDeviceItem.getPowerMode();
            String scheduleMode = powerMode2 != null ? powerMode2.getScheduleMode() : null;
            if (scheduleMode == null || ((hashCode = scheduleMode.hashCode()) == -1349088399 ? !scheduleMode.equals("custom") : hashCode == 95346201 ? !scheduleMode.equals("daily") : !(hashCode == 1525159659 && scheduleMode.equals("workday")))) {
                int i10 = c.h.mp_ad_eco_mode_v2_saving_percentage;
                Object[] objArr = new Object[1];
                PowerModeBean powerMode3 = ecoModeDeviceItem.getPowerMode();
                if (powerMode3 != null) {
                    str3 = powerMode3.getType();
                }
                objArr[0] = context.getString(z(str3));
                str = context.getString(i10, objArr);
            } else if (f0.g(ecoModeDeviceItem.isActive(), Boolean.TRUE)) {
                int i11 = c.h.mp_ad_eco_mode_saving_active_state_tip;
                Object[] objArr2 = new Object[2];
                PowerModeBean powerMode4 = ecoModeDeviceItem.getPowerMode();
                if (powerMode4 != null) {
                    str3 = y(powerMode4, context);
                }
                objArr2[0] = str3;
                objArr2[1] = u(ecoModeDeviceItem, context, ecoModeAdvancedSettingsInfo, num);
                str = context.getString(i11, objArr2);
            } else {
                int i12 = c.h.mp_ad_eco_mode_v2_saving_inactive_state_tip;
                Object[] objArr3 = new Object[2];
                PowerModeBean powerMode5 = ecoModeDeviceItem.getPowerMode();
                if (powerMode5 != null) {
                    str3 = y(powerMode5, context);
                }
                objArr3[0] = str3;
                objArr3[1] = u(ecoModeDeviceItem, context, ecoModeAdvancedSettingsInfo, num);
                str = context.getString(i12, objArr3);
            }
            str2 = "{\n            when (powe…)\n            }\n        }";
        }
        f0.o(str, str2);
        return str;
    }

    @NotNull
    public static final String y(@NotNull PowerModeBean powerModeBean, @NotNull Context context) {
        String str;
        String str2;
        f0.p(powerModeBean, "<this>");
        f0.p(context, "context");
        String type = powerModeBean.getType();
        if (type != null) {
            int hashCode = type.hashCode();
            if (hashCode != -965653354) {
                if (hashCode != -687751078) {
                    if (hashCode == -42890635 && type.equals("auto_power")) {
                        str2 = context.getString(c.h.mp_ad_eco_smart_mode);
                        str = "context.getString(R.string.mp_ad_eco_smart_mode)";
                        f0.o(str2, str);
                        return str2;
                    }
                } else if (type.equals("low_power")) {
                    str2 = context.getString(c.h.mp_ad_eco_mode_v2_mode_efficient);
                    str = "context.getString(R.stri…o_mode_v2_mode_efficient)";
                    f0.o(str2, str);
                    return str2;
                }
            } else if (type.equals("super_low_power")) {
                str2 = context.getString(c.h.mp_ad_eco_mode_v2_mode_standby);
                str = "context.getString(R.stri…eco_mode_v2_mode_standby)";
                f0.o(str2, str);
                return str2;
            }
        }
        str2 = context.getString(c.h.mp_ad_eco_mode_v2_mode_balanced);
        str = "context.getString(R.stri…co_mode_v2_mode_balanced)";
        f0.o(str2, str);
        return str2;
    }

    public static final int z(@Nullable String str) {
        return f0.g(str, "low_power") ? c.h.mp_ad_eco_mode_v2_estimate_25_percentage : f0.g(str, "super_low_power") ? c.h.mp_ad_eco_mode_v2_estimate_35_percentage : c.h.mp_ad_eco_mode_v2_estimate_10_percentage;
    }
}
