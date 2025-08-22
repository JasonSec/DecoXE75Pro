package b7;

import android.content.Context;
import android.os.Build;
import android.text.format.DateFormat;
import android.text.format.DateUtils;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.design.c;
import com.tplink.libtputility.platform.PlatformUtils;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import pd.a;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private static final int f22425a = 4;

    /* renamed from: b  reason: collision with root package name */
    private static final int f22426b = 2;

    /* renamed from: c  reason: collision with root package name */
    private static final int f22427c = 7;

    /* renamed from: d  reason: collision with root package name */
    private static final int f22428d = 1;

    /* renamed from: e  reason: collision with root package name */
    private static final int f22429e = (Build.VERSION.SDK_INT >= 26 ? 4 : 1);

    /* renamed from: f  reason: collision with root package name */
    private static final int f22430f = 2;

    private b() {
    }

    public static String A(Context context, long j10) {
        StringBuilder sb2;
        int i10;
        Date date = new Date(j10);
        String format = new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "hh:mm a"), Locale.getDefault()).format(date);
        if (a.z(date)) {
            sb2 = new StringBuilder();
            sb2.append(format);
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            i10 = c.k.common_today_lower;
        } else {
            sb2 = new StringBuilder();
            sb2.append(format);
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            i10 = c.k.common_tomorrow;
        }
        sb2.append(context.getString(i10));
        return sb2.toString();
    }

    public static String B(int i10) {
        int i11 = i10 % 60;
        int i12 = i10 / 60;
        return String.format(Locale.getDefault(), "%02d:%02d:%02d", new Object[]{Integer.valueOf(i12 / 60), Integer.valueOf(i12 % 60), Integer.valueOf(i11)});
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0055  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0067  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0042  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String C(android.content.Context r10, long r11) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 3600(0xe10, double:1.7786E-320)
            int r3 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            r4 = 0
            r5 = 1
            java.lang.String r6 = " "
            if (r3 != 0) goto L_0x0024
            int r3 = com.tplink.apps.design.c.k.thermostat_fan_time_hour
            java.lang.Object[] r7 = new java.lang.Object[r5]
            java.lang.Integer r8 = java.lang.Integer.valueOf(r5)
            r7[r4] = r8
            java.lang.String r3 = r10.getString(r3, r7)
        L_0x001d:
            r0.append(r3)
            r0.append(r6)
            goto L_0x0037
        L_0x0024:
            if (r3 <= 0) goto L_0x0037
            int r3 = com.tplink.apps.design.c.k.family_care_hour_plural
            java.lang.Object[] r7 = new java.lang.Object[r5]
            long r8 = r11 / r1
            java.lang.String r8 = java.lang.String.valueOf(r8)
            r7[r4] = r8
            java.lang.String r3 = r10.getString(r3, r7)
            goto L_0x001d
        L_0x0037:
            long r11 = r11 % r1
            r1 = 60
            long r3 = r11 / r1
            r7 = 1
            int r9 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r9 != 0) goto L_0x0055
            r0.append(r5)
            r0.append(r6)
            int r3 = com.tplink.apps.design.c.k.common_minute
        L_0x004a:
            java.lang.String r3 = r10.getString(r3)
            r0.append(r3)
            r0.append(r6)
            goto L_0x0060
        L_0x0055:
            if (r9 <= 0) goto L_0x0060
            r0.append(r3)
            r0.append(r6)
            int r3 = com.tplink.apps.design.c.k.common_minutes
            goto L_0x004a
        L_0x0060:
            long r11 = r11 % r1
            r1 = 0
            int r1 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            if (r1 != 0) goto L_0x0074
            int r1 = r0.length()
            if (r1 != 0) goto L_0x008a
            r0.append(r11)
            r0.append(r6)
            goto L_0x0081
        L_0x0074:
            r0.append(r11)
            r0.append(r6)
            int r11 = (r11 > r7 ? 1 : (r11 == r7 ? 0 : -1))
            if (r11 != 0) goto L_0x0081
            int r11 = com.tplink.apps.design.c.k.common_unit_second
            goto L_0x0083
        L_0x0081:
            int r11 = com.tplink.apps.design.c.k.common_unit_seconds
        L_0x0083:
            java.lang.String r10 = r10.getString(r11)
            r0.append(r10)
        L_0x008a:
            java.lang.String r10 = r0.toString()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: b7.b.C(android.content.Context, long):java.lang.String");
    }

    public static String D(int i10) {
        return String.format(Locale.getDefault(), "%01d:%02d", new Object[]{Integer.valueOf((i10 / 60) % 60), Integer.valueOf(i10 % 60)});
    }

    public static String E(int i10, int i11) {
        return y(i10) + " - " + y(i11);
    }

    public static String F(Context context, long j10) {
        String str;
        String str2;
        Locale locale;
        String bestDateTimePattern;
        StringBuilder sb2;
        int i10;
        Date date = new Date(j10);
        Date date2 = new Date();
        if (a.z(date)) {
            bestDateTimePattern = DateFormat.getBestDateTimePattern(Locale.getDefault(), "hh:mm a");
            sb2 = new StringBuilder();
            sb2.append("'");
            i10 = c.k.common_today;
        } else if (a.B(date)) {
            bestDateTimePattern = DateFormat.getBestDateTimePattern(Locale.getDefault(), "hh:mm a");
            sb2 = new StringBuilder();
            sb2.append("'");
            i10 = c.k.common_yesterday;
        } else {
            if (a.b(date, date2) < 7) {
                locale = Locale.getDefault();
                str2 = "EEEE, hh:mm a";
            } else {
                locale = Locale.getDefault();
                str2 = "E, d MMM hh:mm a";
            }
            str = DateFormat.getBestDateTimePattern(locale, str2);
            return new SimpleDateFormat(str, Locale.getDefault()).format(date);
        }
        sb2.append(context.getString(i10).replaceAll("'", "''"));
        sb2.append("', ");
        sb2.append(bestDateTimePattern);
        str = sb2.toString();
        return new SimpleDateFormat(str, Locale.getDefault()).format(date);
    }

    public static String G(Context context, long j10) {
        String str;
        String str2;
        Locale locale;
        String bestDateTimePattern;
        StringBuilder sb2;
        int i10;
        Date date = new Date(j10);
        Date date2 = new Date();
        if (a.z(date)) {
            bestDateTimePattern = DateFormat.getBestDateTimePattern(Locale.getDefault(), "hh:mm a");
            sb2 = new StringBuilder();
            sb2.append("'");
            i10 = c.k.common_today;
        } else if (a.B(date)) {
            bestDateTimePattern = DateFormat.getBestDateTimePattern(Locale.getDefault(), "hh:mm a");
            sb2 = new StringBuilder();
            sb2.append("'");
            i10 = c.k.common_yesterday;
        } else {
            if (a.b(date, date2) < 7) {
                locale = Locale.getDefault();
                str2 = "EEEE, hh:mm a";
            } else {
                locale = Locale.getDefault();
                str2 = "EEEE, d MMMM hh:mm a";
            }
            str = DateFormat.getBestDateTimePattern(locale, str2);
            return new SimpleDateFormat(str, Locale.getDefault()).format(date);
        }
        sb2.append(context.getString(i10).replaceAll("'", "''"));
        sb2.append("', ");
        sb2.append(bestDateTimePattern);
        str = sb2.toString();
        return new SimpleDateFormat(str, Locale.getDefault()).format(date);
    }

    public static String H(Context context, int i10) {
        if (i10 == 0 || i10 == 24) {
            return context.getString(c.k.family_care_time_limit_am, new Object[]{String.valueOf(12)});
        } else if (i10 < 12) {
            return context.getString(c.k.family_care_time_limit_am, new Object[]{String.valueOf(i10)});
        } else if (i10 == 12) {
            return context.getString(c.k.family_care_time_limit_pm, new Object[]{String.valueOf(12)});
        } else if (i10 > 24) {
            return context.getString(c.k.family_care_time_limit_am, new Object[]{String.valueOf(i10 % 12)});
        } else {
            return context.getString(c.k.family_care_time_limit_pm, new Object[]{String.valueOf(i10 % 12)});
        }
    }

    public static Calendar I(Calendar calendar, int i10) {
        Calendar calendar2 = (Calendar) calendar.clone();
        calendar2.add(5, i10);
        return calendar2;
    }

    public static Calendar J(Calendar calendar, int i10) {
        Calendar calendar2 = (Calendar) calendar.clone();
        calendar2.add(2, i10);
        return calendar2;
    }

    public static Calendar K() {
        Calendar instance = Calendar.getInstance(TimeZone.getDefault());
        instance.setTimeInMillis(System.currentTimeMillis());
        return instance;
    }

    public static Calendar L() {
        Calendar instance = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        instance.setTimeInMillis(System.currentTimeMillis());
        return instance;
    }

    public static String M(Context context, int i10) {
        String str = "%d " + context.getString(c.k.speedtest_unit_hour);
        String str2 = "%.1f " + context.getString(c.k.common_hours);
        String str3 = "%d " + context.getString(c.k.common_unit_minute_title);
        String str4 = "%d " + context.getString(c.k.common_unit_minutes_title);
        float f10 = ((float) i10) / 60.0f;
        if (i10 <= 0) {
            return "0";
        }
        if (i10 == 1) {
            return String.format(str3, new Object[]{Integer.valueOf(i10)});
        } else if (i10 < 60) {
            return String.format(str4, new Object[]{Integer.valueOf(i10)});
        } else {
            Object[] objArr = new Object[1];
            if (i10 == 60) {
                objArr[0] = Integer.valueOf((int) f10);
                return String.format(str, objArr);
            }
            objArr[0] = Float.valueOf(f10);
            return String.format(str2, objArr);
        }
    }

    private static String N(Context context, int i10) {
        if (i10 == 1) {
            return context.getString(c.k.thermostat_fan_time_day, new Object[]{Integer.valueOf(i10)});
        }
        return context.getString(c.k.thermostat_fan_time_days, new Object[]{Integer.valueOf(i10)});
    }

    public static int O(Timestamp timestamp) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(new Date(timestamp.getTime()));
        return instance.get(5);
    }

    public static int P(Calendar calendar, Calendar calendar2) {
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        calendar2.set(11, 0);
        calendar2.set(12, 0);
        calendar2.set(13, 0);
        calendar2.set(14, 0);
        return (int) ((calendar2.getTime().getTime() - calendar.getTime().getTime()) / 86400000);
    }

    private static String Q(Context context, int i10) {
        if (i10 == 1) {
            return context.getString(c.k.thermostat_fan_time_hour, new Object[]{Integer.valueOf(i10)});
        }
        return context.getString(c.k.thermostat_fan_time_hours, new Object[]{Integer.valueOf(i10)});
    }

    public static int R(Timestamp timestamp) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(new Date(timestamp.getTime()));
        return instance.get(11);
    }

    public static int S(Date date) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        return instance.get(5);
    }

    public static int T(Date date) {
        Calendar instance = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        instance.setTime(date);
        return instance.get(7);
    }

    public static String U(Timestamp timestamp) {
        if (timestamp == null) {
            return "";
        }
        return java.text.DateFormat.getDateInstance(2, Locale.getDefault()).format(new Date(timestamp.getTime()));
    }

    public static String V(Timestamp timestamp) {
        if (timestamp == null) {
            return "";
        }
        return java.text.DateFormat.getTimeInstance(2, Locale.getDefault()).format(new Date(timestamp.getTime()));
    }

    private static String W(Context context, int i10) {
        StringBuilder sb2;
        int i11;
        if (i10 == 1) {
            sb2 = new StringBuilder();
            sb2.append(i10);
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            i11 = c.k.common_minute;
        } else {
            sb2 = new StringBuilder();
            sb2.append(i10);
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            i11 = c.k.common_minutes;
        }
        sb2.append(context.getString(i11));
        return sb2.toString();
    }

    public static int X(Timestamp timestamp) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(new Date(timestamp.getTime()));
        return instance.get(12);
    }

    public static int Y(Timestamp timestamp) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(new Date(timestamp.getTime()));
        return instance.get(2);
    }

    public static String Z(Timestamp timestamp) {
        if (timestamp == null) {
            return "";
        }
        return java.text.DateFormat.getDateInstance(3, Locale.getDefault()).format(new Date(timestamp.getTime()));
    }

    public static int a(Calendar calendar) {
        Calendar instance = Calendar.getInstance();
        Calendar calendar2 = (Calendar) calendar.clone();
        calendar2.set(instance.get(1), instance.get(2), instance.get(5));
        if (calendar2.before(calendar)) {
            return -1;
        }
        if (calendar2.compareTo(calendar) < 1) {
            return 1;
        }
        calendar2.add(5, -30);
        return calendar2.compareTo(calendar) < 1 ? 0 : -1;
    }

    public static String a0(Timestamp timestamp) {
        if (timestamp == null) {
            return "";
        }
        return java.text.DateFormat.getTimeInstance(3, Locale.getDefault()).format(new Date(timestamp.getTime()));
    }

    public static String b(int i10) {
        Calendar instance = Calendar.getInstance();
        instance.set(6, instance.get(6) - i10);
        return new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "MM/dd"), Locale.getDefault()).format(instance.getTime());
    }

    public static String b0(Context context, int i10) {
        int i11 = i10 / 60;
        int i12 = i10 % 60;
        if (i11 > 0 && i12 > 0) {
            return context.getString(c.k.common_placeholder_within_blank, new Object[]{String.format("%s%s", new Object[]{Integer.valueOf(i11), context.getString(c.k.common_time_hour)}), String.format("%s%s", new Object[]{Integer.valueOf(i12), context.getString(c.k.common_time_minute)})});
        } else if (i11 > 0) {
            return String.format("%s%s", new Object[]{Integer.valueOf(i11), context.getString(c.k.common_time_hour)});
        } else if (i12 < 0) {
            return "";
        } else {
            return String.format("%s%s", new Object[]{Integer.valueOf(i12), context.getString(c.k.common_time_minute)});
        }
    }

    public static String c(int i10) {
        Calendar instance = Calendar.getInstance();
        instance.set(6, instance.get(6) - i10);
        return new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "EEEE, MMMM dd, yyyy"), Locale.getDefault()).format(instance.getTime());
    }

    public static String c0(Context context, int i10) {
        StringBuilder sb2;
        int i11;
        int i12 = i10 / 60;
        int i13 = i10 % 60;
        String string = (i12 > 1 || i12 == 0) ? context.getString(c.k.thermostat_fan_time_hours, new Object[]{Integer.valueOf(i12)}) : context.getString(c.k.thermostat_fan_time_hour, new Object[]{Integer.valueOf(i12)});
        if (i13 > 1 || i13 == 0) {
            sb2 = new StringBuilder();
            sb2.append(i13);
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            i11 = c.k.common_minutes;
        } else {
            sb2 = new StringBuilder();
            sb2.append(i13);
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            i11 = c.k.common_minute;
        }
        sb2.append(context.getString(i11));
        String sb3 = sb2.toString();
        if (i12 <= 0 || i13 <= 0) {
            return i12 > 0 ? string : i13 >= 0 ? sb3 : "";
        }
        return context.getString(c.k.common_placeholder_within_blank, new Object[]{string, sb3});
    }

    public static String d(String str) {
        return new SimpleDateFormat("MMM dd", Locale.getDefault()).format(str);
    }

    public static int d0(Timestamp timestamp) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(new Date(timestamp.getTime()));
        return instance.get(13);
    }

    public static String e(Calendar calendar) {
        return new SimpleDateFormat("yyyyMMdd", Locale.US).format(calendar.getTime());
    }

    public static Timestamp e0(long j10) {
        return u0(j10 * 1000);
    }

    public static String f(Context context, long j10) {
        String str;
        String bestDateTimePattern;
        StringBuilder sb2;
        int i10;
        Date date = new Date(j10);
        Date date2 = new Date();
        if (a.z(date)) {
            bestDateTimePattern = DateFormat.getBestDateTimePattern(Locale.getDefault(), "hh:mm");
            sb2 = new StringBuilder();
            sb2.append("'");
            i10 = c.k.common_today;
        } else if (a.B(date)) {
            bestDateTimePattern = DateFormat.getBestDateTimePattern(Locale.getDefault(), "hh:mm");
            sb2 = new StringBuilder();
            sb2.append("'");
            i10 = c.k.common_yesterday;
        } else if (a.b(date, date2) < 7) {
            String bestDateTimePattern2 = DateFormat.getBestDateTimePattern(Locale.getDefault(), "EEEE");
            String bestDateTimePattern3 = DateFormat.getBestDateTimePattern(Locale.getDefault(), "hh:mm");
            return new SimpleDateFormat(bestDateTimePattern2, Locale.getDefault()).format(date) + ", " + new SimpleDateFormat(bestDateTimePattern3, Locale.getDefault()).format(date);
        } else if (a.b(date, date2) >= 366) {
            return DateUtils.formatDateTime(context, j10, 524305);
        } else {
            str = DateFormat.getBestDateTimePattern(Locale.getDefault(), "E, d MMM hh:mm");
            return new SimpleDateFormat(str, Locale.getDefault()).format(date);
        }
        sb2.append(context.getString(i10).replaceAll("'", "''"));
        sb2.append("', ");
        sb2.append(bestDateTimePattern);
        str = sb2.toString();
        return new SimpleDateFormat(str, Locale.getDefault()).format(date);
    }

    public static String f0(Context context, int i10) {
        StringBuilder sb2 = new StringBuilder();
        if (i10 >= 0) {
            int i11 = i10 / 86400;
            int i12 = (i10 / 3600) % 24;
            int i13 = (i10 / 60) % 60;
            if (i11 > 0) {
                sb2.append(N(context, i11));
            }
            if (i12 > 0) {
                sb2.append(Q(context, i12));
            }
            sb2.append(W(context, i13));
        }
        return sb2.toString();
    }

    public static String g(Context context, long j10) {
        StringBuilder sb2;
        int i10;
        Date date = new Date(j10);
        Date date2 = new Date();
        if (a.z(date)) {
            sb2 = new StringBuilder();
            sb2.append("'");
            i10 = c.k.common_today;
        } else if (!a.B(date)) {
            return a.b(date, date2) < 7 ? new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "EEEE, MMM dd"), Locale.getDefault()).format(date) : a.b(date, date2) < 366 ? new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault()).format(date) : DateUtils.formatDateTime(context, j10, 524305);
        } else {
            sb2 = new StringBuilder();
            sb2.append("'");
            i10 = c.k.common_yesterday;
        }
        sb2.append(context.getString(i10).replaceAll("'", "''"));
        sb2.append("', MMM dd");
        return new SimpleDateFormat(sb2.toString(), Locale.getDefault()).format(date);
    }

    public static String g0(Context context, int i10) {
        String str = "0 " + context.getString(c.k.common_minutes);
        if (i10 <= 0) {
            return str;
        }
        int i11 = i10 / 60;
        int i12 = i10 % 60;
        if (i11 == 0) {
            return W(context, i12);
        }
        if (i12 == 0) {
            return Q(context, i11);
        }
        return Q(context, i11) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + W(context, i12);
    }

    public static String h(int i10) {
        Calendar instance = Calendar.getInstance();
        instance.set(6, instance.get(6) - i10);
        return new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "E, MM/dd"), Locale.getDefault()).format(instance.getTime());
    }

    public static String h0(Context context, int i10) {
        Calendar instance = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        Locale locale = context.getResources().getConfiguration().locale;
        instance.set(7, r0(i10));
        String displayName = instance.getDisplayName(7, f22430f, locale);
        return displayName == null ? "" : displayName;
    }

    public static String i(Context context, long j10) {
        String str;
        String bestDateTimePattern;
        StringBuilder sb2;
        int i10;
        Date date = new Date(j10);
        Date date2 = new Date();
        if (a.z(date)) {
            bestDateTimePattern = DateFormat.getBestDateTimePattern(Locale.getDefault(), "hh:mm a");
            sb2 = new StringBuilder();
            sb2.append("'");
            i10 = c.k.common_today;
        } else if (a.B(date)) {
            bestDateTimePattern = DateFormat.getBestDateTimePattern(Locale.getDefault(), "hh:mm a");
            sb2 = new StringBuilder();
            sb2.append("'");
            i10 = c.k.common_yesterday;
        } else if (a.b(date, date2) < 7) {
            String bestDateTimePattern2 = DateFormat.getBestDateTimePattern(Locale.getDefault(), "EEEE");
            String bestDateTimePattern3 = DateFormat.getBestDateTimePattern(Locale.getDefault(), "hh:mm a");
            return new SimpleDateFormat(bestDateTimePattern2, Locale.getDefault()).format(date) + ", " + new SimpleDateFormat(bestDateTimePattern3, Locale.getDefault()).format(date);
        } else if (a.b(date, date2) >= 366) {
            return DateUtils.formatDateTime(context, j10, 524305);
        } else {
            str = DateFormat.getBestDateTimePattern(Locale.getDefault(), "E, d MMM hh:mm a");
            return new SimpleDateFormat(str, Locale.getDefault()).format(date);
        }
        sb2.append(context.getString(i10).replaceAll("'", "''"));
        sb2.append("', ");
        sb2.append(bestDateTimePattern);
        str = sb2.toString();
        return new SimpleDateFormat(str, Locale.getDefault()).format(date);
    }

    public static String i0(Context context, int i10) {
        Calendar instance = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        Locale locale = context.getResources().getConfiguration().locale;
        instance.set(7, r0(i10));
        String displayName = instance.getDisplayName(7, f22429e, locale);
        return displayName == null ? "" : displayName;
    }

    public static String j(Context context, long j10) {
        return System.currentTimeMillis() - j10 < 600000 ? context.getString(c.k.speedtest_just_now) : i(context, j10);
    }

    public static int j0(Timestamp timestamp) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(new Date(timestamp.getTime()));
        return instance.get(1);
    }

    public static String k(Context context, Long l10) {
        return l(context, l10, TimeZone.getDefault());
    }

    public static boolean k0(Timestamp timestamp, Timestamp timestamp2) {
        return j0(timestamp) - j0(timestamp2) == 0 && Y(timestamp) - Y(timestamp2) == 0 && O(timestamp) - O(timestamp2) == 0;
    }

    public static String l(Context context, Long l10, TimeZone timeZone) {
        Locale locale;
        String str;
        Date date = new Date(l10.longValue());
        Date date2 = new Date();
        if (a.z(date)) {
            locale = Locale.getDefault();
            str = "hh:mm a";
        } else if (a.B(date)) {
            return context.getString(c.k.common_yesterday);
        } else {
            if (a.b(date, date2) < 7) {
                locale = Locale.getDefault();
                str = "EEEE";
            } else {
                locale = Locale.getDefault();
                str = "dd/MM/yy";
            }
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateFormat.getBestDateTimePattern(locale, str), Locale.getDefault());
        if (timeZone != null) {
            simpleDateFormat.setTimeZone(timeZone);
        }
        return simpleDateFormat.format(date);
    }

    public static boolean l0(Timestamp timestamp, Timestamp timestamp2) {
        if (!k0(timestamp, timestamp2)) {
            return false;
        }
        return R(timestamp) - R(timestamp2) == 0 && X(timestamp) - X(timestamp2) == 0 && d0(timestamp) - d0(timestamp2) == 0;
    }

    public static String m(Context context, long j10) {
        return n(context, j10, TimeZone.getTimeZone("UTC"));
    }

    private static boolean m0(Date date) {
        Calendar instance = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        instance.setTime(date);
        return instance.get(1) == K().get(1);
    }

    public static String n(Context context, long j10, TimeZone timeZone) {
        StringBuilder sb2;
        int i10;
        Date date = new Date(j10);
        Date date2 = new Date();
        if (a.z(date)) {
            sb2 = new StringBuilder();
            sb2.append("'");
            i10 = c.k.common_today;
        } else if (a.B(date)) {
            sb2 = new StringBuilder();
            sb2.append("'");
            i10 = c.k.common_yesterday;
        } else if (m0(date)) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "EEEE, MMM dd"), Locale.getDefault());
            if (timeZone != null) {
                simpleDateFormat.setTimeZone(timeZone);
            }
            return simpleDateFormat.format(date);
        } else if (a.b(date, date2) >= 366) {
            return DateUtils.formatDateTime(context, j10, 524305);
        } else {
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault());
            if (timeZone != null) {
                simpleDateFormat2.setTimeZone(timeZone);
            }
            return simpleDateFormat2.format(date);
        }
        sb2.append(context.getString(i10).replaceAll("'", "''"));
        sb2.append("', MMM dd");
        SimpleDateFormat simpleDateFormat3 = new SimpleDateFormat(sb2.toString(), Locale.getDefault());
        if (timeZone != null) {
            simpleDateFormat3.setTimeZone(timeZone);
        }
        return simpleDateFormat3.format(date);
    }

    public static boolean n0(long j10, long j11) {
        long t02 = t0(j10);
        return j11 >= t02 && j11 < t02 + 86400000;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0079, code lost:
        if (r3 != false) goto L_0x0053;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x004f, code lost:
        if (r3 != false) goto L_0x0053;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String o(android.content.Context r9, long r10, long r12) {
        /*
            long r12 = t0(r12)
            java.util.Date r0 = new java.util.Date
            r0.<init>(r12)
            java.util.Date r1 = new java.util.Date
            r1.<init>()
            java.sql.Timestamp r2 = u0(r12)
            int r2 = O(r2)
            r3 = 1
            if (r2 < r3) goto L_0x0026
            java.sql.Timestamp r2 = u0(r12)
            int r2 = O(r2)
            r4 = 9
            if (r2 > r4) goto L_0x0026
            goto L_0x0027
        L_0x0026:
            r3 = 0
        L_0x0027:
            boolean r2 = n0(r10, r12)
            java.lang.String r4 = "MMM d"
            java.lang.String r5 = "MMM dd"
            java.lang.String r6 = "', "
            java.lang.String r7 = "''"
            java.lang.String r8 = "'"
            if (r2 == 0) goto L_0x005b
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r8)
            int r11 = com.tplink.apps.design.c.k.common_today
            java.lang.String r9 = r9.getString(r11)
            java.lang.String r9 = r9.replaceAll(r8, r7)
            r10.append(r9)
            r10.append(r6)
            if (r3 == 0) goto L_0x0052
            goto L_0x0053
        L_0x0052:
            r4 = r5
        L_0x0053:
            r10.append(r4)
            java.lang.String r9 = r10.toString()
            goto L_0x007c
        L_0x005b:
            boolean r10 = p0(r10, r12)
            if (r10 == 0) goto L_0x008a
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r8)
            int r11 = com.tplink.apps.design.c.k.common_yesterday
            java.lang.String r9 = r9.getString(r11)
            java.lang.String r9 = r9.replaceAll(r8, r7)
            r10.append(r9)
            r10.append(r6)
            if (r3 == 0) goto L_0x0052
            goto L_0x0053
        L_0x007c:
            java.text.SimpleDateFormat r10 = new java.text.SimpleDateFormat
            java.util.Locale r11 = java.util.Locale.getDefault()
            r10.<init>(r9, r11)
            java.lang.String r9 = r10.format(r0)
            return r9
        L_0x008a:
            boolean r10 = m0(r0)
            if (r10 == 0) goto L_0x00ad
            java.util.Locale r9 = java.util.Locale.getDefault()
            if (r3 == 0) goto L_0x0099
            java.lang.String r10 = "EEEE, MMM d"
            goto L_0x009b
        L_0x0099:
            java.lang.String r10 = "EEEE, MMM dd"
        L_0x009b:
            java.lang.String r9 = android.text.format.DateFormat.getBestDateTimePattern(r9, r10)
            java.text.SimpleDateFormat r10 = new java.text.SimpleDateFormat
            java.util.Locale r11 = java.util.Locale.getDefault()
            r10.<init>(r9, r11)
            java.lang.String r9 = r10.format(r0)
            return r9
        L_0x00ad:
            long r10 = pd.a.b(r0, r1)
            r1 = 366(0x16e, double:1.81E-321)
            int r10 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r10 >= 0) goto L_0x00cc
            java.text.SimpleDateFormat r9 = new java.text.SimpleDateFormat
            if (r3 == 0) goto L_0x00be
            java.lang.String r10 = "MMM d, yyyy"
            goto L_0x00c0
        L_0x00be:
            java.lang.String r10 = "MMM dd, yyyy"
        L_0x00c0:
            java.util.Locale r11 = java.util.Locale.getDefault()
            r9.<init>(r10, r11)
            java.lang.String r9 = r9.format(r0)
            return r9
        L_0x00cc:
            r10 = 524305(0x80011, float:7.34708E-40)
            java.lang.String r9 = android.text.format.DateUtils.formatDateTime(r9, r12, r10)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: b7.b.o(android.content.Context, long, long):java.lang.String");
    }

    public static boolean o0(Timestamp timestamp) {
        return k0(new Timestamp(System.currentTimeMillis()), timestamp);
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0038  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String p(android.content.Context r8, int r9) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
            java.lang.String r2 = " "
            r3 = 1
            r4 = 60
            if (r9 != r4) goto L_0x0022
            int r5 = com.tplink.apps.design.c.k.thermostat_fan_time_hour
            java.lang.Object[] r6 = new java.lang.Object[r3]
            java.lang.Integer r7 = java.lang.Integer.valueOf(r3)
            r6[r1] = r7
            java.lang.String r1 = r8.getString(r5, r6)
        L_0x001b:
            r0.append(r1)
            r0.append(r2)
            goto L_0x0035
        L_0x0022:
            if (r9 <= r4) goto L_0x0035
            int r5 = com.tplink.apps.design.c.k.family_care_hour_plural
            java.lang.Object[] r6 = new java.lang.Object[r3]
            int r7 = r9 / 60
            java.lang.String r7 = java.lang.String.valueOf(r7)
            r6[r1] = r7
            java.lang.String r1 = r8.getString(r5, r6)
            goto L_0x001b
        L_0x0035:
            int r9 = r9 % r4
            if (r9 != 0) goto L_0x0045
            int r1 = r0.length()
            if (r1 != 0) goto L_0x0059
            r0.append(r9)
            r0.append(r2)
            goto L_0x0050
        L_0x0045:
            r0.append(r9)
            r0.append(r2)
            if (r9 != r3) goto L_0x0050
            int r9 = com.tplink.apps.design.c.k.common_minute
            goto L_0x0052
        L_0x0050:
            int r9 = com.tplink.apps.design.c.k.common_minutes
        L_0x0052:
            java.lang.String r8 = r8.getString(r9)
            r0.append(r8)
        L_0x0059:
            java.lang.String r8 = r0.toString()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: b7.b.p(android.content.Context, int):java.lang.String");
    }

    public static boolean p0(long j10, long j11) {
        long t02 = t0(j10);
        return j11 >= t02 - 86400000 && j11 < t02;
    }

    public static String q(Context context, int i10) {
        int i11;
        String string;
        StringBuilder sb2 = new StringBuilder();
        if (i10 == 60) {
            string = context.getString(c.k.homecare_qos_hour, new Object[]{String.valueOf(1)});
        } else {
            if (i10 > 60) {
                string = context.getString(c.k.homecare_qos_hour, new Object[]{String.valueOf(i10 / 60)});
            }
            i11 = i10 % 60;
            if (i11 != 0 || sb2.length() == 0) {
                sb2.append(i11);
                sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                sb2.append(context.getString(c.k.smart_time_picker_min));
            }
            return sb2.toString();
        }
        sb2.append(string);
        sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        i11 = i10 % 60;
        sb2.append(i11);
        sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        sb2.append(context.getString(c.k.smart_time_picker_min));
        return sb2.toString();
    }

    public static boolean q0(Timestamp timestamp) {
        Timestamp timestamp2 = new Timestamp(System.currentTimeMillis());
        return j0(timestamp2) - j0(timestamp) == 0 && Y(timestamp2) - Y(timestamp) == 0 && O(timestamp2) - O(timestamp) == 1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0038  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String r(android.content.Context r8, int r9) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
            java.lang.String r2 = " "
            r3 = 1
            r4 = 60
            if (r9 != r4) goto L_0x0022
            int r5 = com.tplink.apps.design.c.k.thermostat_fan_time_hour
            java.lang.Object[] r6 = new java.lang.Object[r3]
            java.lang.Integer r7 = java.lang.Integer.valueOf(r3)
            r6[r1] = r7
            java.lang.String r1 = r8.getString(r5, r6)
        L_0x001b:
            r0.append(r1)
            r0.append(r2)
            goto L_0x0035
        L_0x0022:
            if (r9 <= r4) goto L_0x0035
            int r5 = com.tplink.apps.design.c.k.family_care_hour_plural
            java.lang.Object[] r6 = new java.lang.Object[r3]
            int r7 = r9 / 60
            java.lang.String r7 = java.lang.String.valueOf(r7)
            r6[r1] = r7
            java.lang.String r1 = r8.getString(r5, r6)
            goto L_0x001b
        L_0x0035:
            int r9 = r9 % r4
            if (r9 != 0) goto L_0x0045
            int r1 = r0.length()
            if (r1 != 0) goto L_0x0059
            r0.append(r9)
            r0.append(r2)
            goto L_0x0050
        L_0x0045:
            r0.append(r9)
            r0.append(r2)
            if (r9 != r3) goto L_0x0050
            int r9 = com.tplink.apps.design.c.k.common_unit_minute_title
            goto L_0x0052
        L_0x0050:
            int r9 = com.tplink.apps.design.c.k.common_unit_minutes_title
        L_0x0052:
            java.lang.String r8 = r8.getString(r9)
            r0.append(r8)
        L_0x0059:
            java.lang.String r8 = r0.toString()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: b7.b.r(android.content.Context, int):java.lang.String");
    }

    private static int r0(int i10) {
        int i11 = i10 + 1;
        return i11 > 7 ? i11 - 7 : i11;
    }

    public static String s(Context context, int i10) {
        if (i10 == 60) {
            return context.getString(c.k.thermostat_fan_time_hour, new Object[]{1});
        }
        return context.getString(c.k.family_care_hour_plural, new Object[]{new DecimalFormat("0.#").format((double) (((float) i10) / 60.0f))});
    }

    public static String s0(Context context, long j10) {
        long j11 = j10 * 1000;
        Calendar instance = Calendar.getInstance();
        Calendar instance2 = Calendar.getInstance();
        instance.setTimeInMillis(j11);
        instance2.setTimeInMillis(System.currentTimeMillis());
        int P = P(instance, instance2);
        if (P == 0) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateFormat.is24HourFormat(context) ? "HH:mm" : "hh:mm a", Locale.getDefault());
            return context.getString(c.k.common_today) + AppInfo.f17638o + simpleDateFormat.format(new Date(j11));
        } else if (P == 1) {
            return context.getString(c.k.common_yesterday);
        } else {
            if (P >= 2 && P <= 6) {
                switch (instance.get(7)) {
                    case 1:
                        return context.getString(c.k.parent_control_time_control_sunday);
                    case 2:
                        return context.getString(c.k.parent_control_time_control_monday);
                    case 3:
                        return context.getString(c.k.parent_control_time_control_tuesday);
                    case 4:
                        return context.getString(c.k.parent_control_time_control_wednesday);
                    case 5:
                        return context.getString(c.k.parent_control_time_control_thursday);
                    case 6:
                        return context.getString(c.k.parent_control_time_control_friday);
                    case 7:
                        return context.getString(c.k.parent_control_time_control_saturday);
                }
            }
            return new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(j11));
        }
    }

    public static String t(int i10) {
        return new DecimalFormat("0.#").format((double) (((float) i10) / 60.0f));
    }

    public static long t0(long j10) {
        return TimeZone.getDefault().getOffset(System.currentTimeMillis()) < 0 ? j10 + 86400000 : j10;
    }

    public static String u(int i10) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(new Date());
        instance.set(11, i10 / 60);
        instance.set(12, i10 % 60);
        instance.set(13, 0);
        return new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "HH:mm"), Locale.getDefault()).format(instance.getTime());
    }

    public static Timestamp u0(long j10) {
        return new Timestamp(j10);
    }

    public static String v(Context context, int i10) {
        return PlatformUtils.h(context) ? u(i10) : z(i10);
    }

    public static Timestamp v0(String str) {
        return new Timestamp(Long.parseLong(str));
    }

    public static String w(int i10) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(new Date());
        instance.set(11, i10 / 60);
        instance.set(12, i10 % 60);
        instance.set(13, 0);
        return new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "hh a"), Locale.getDefault()).format(instance.getTime());
    }

    public static String x(int i10) {
        if (i10 > 720) {
            i10 -= 720;
        }
        if (i10 == 0) {
            i10 += 720;
        }
        return String.format(Locale.getDefault(), "%02d:%02d", new Object[]{Integer.valueOf(i10 / 60), Integer.valueOf(i10 % 60)});
    }

    public static String y(int i10) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(new Date());
        instance.set(11, i10 / 60);
        instance.set(12, i10 % 60);
        instance.set(13, 0);
        return new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "hh:mm a"), Locale.getDefault()).format(instance.getTime());
    }

    public static String z(int i10) {
        Locale locale;
        String str;
        Calendar instance = Calendar.getInstance();
        instance.setTime(new Date());
        instance.set(11, i10 / 60);
        int i11 = i10 % 60;
        instance.set(12, i11);
        instance.set(13, 0);
        if (i11 == 0) {
            locale = Locale.getDefault();
            str = "hh a";
        } else {
            locale = Locale.getDefault();
            str = "hh:mm a";
        }
        return new SimpleDateFormat(DateFormat.getBestDateTimePattern(locale, str), Locale.getDefault()).format(instance.getTime());
    }
}
