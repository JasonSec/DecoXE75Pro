package jk;

import android.content.Context;
import android.text.format.DateFormat;
import android.text.format.DateUtils;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.tpm5.R;
import java.sql.Timestamp;
import java.text.DateFormatSymbols;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

public class a {
    private a() {
    }

    public static String A(int i10) {
        if (i10 > 720) {
            i10 -= 720;
        }
        if (i10 == 0) {
            i10 += 720;
        }
        return String.format(Locale.getDefault(), "%02d:%02d", new Object[]{Integer.valueOf(i10 / 60), Integer.valueOf(i10 % 60)});
    }

    public static String B(int i10) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(new Date());
        instance.set(11, i10 / 60);
        instance.set(12, i10 % 60);
        instance.set(13, 0);
        return new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "hh:mm a"), Locale.getDefault()).format(instance.getTime());
    }

    public static String C(Context context, long j10) {
        StringBuilder sb2;
        int i10;
        Date date = new Date(j10);
        String format = new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "hh:mm a"), Locale.getDefault()).format(date);
        if (pd.a.z(date)) {
            sb2 = new StringBuilder();
            sb2.append(format);
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            i10 = R.string.common_today_lower;
        } else {
            sb2 = new StringBuilder();
            sb2.append(format);
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            i10 = R.string.common_tomorrow;
        }
        sb2.append(context.getString(i10));
        return sb2.toString();
    }

    public static String D(int i10) {
        int i11 = i10 % 60;
        int i12 = i10 / 60;
        return String.format(Locale.getDefault(), "%02d:%02d:%02d", new Object[]{Integer.valueOf(i12 / 60), Integer.valueOf(i12 % 60), Integer.valueOf(i11)});
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0050  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x003c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String E(android.content.Context r10, long r11) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 3600(0xe10, double:1.7786E-320)
            int r3 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            r4 = 1
            java.lang.String r5 = " "
            if (r3 != 0) goto L_0x001c
            r3 = 2131953129(0x7f1305e9, float:1.954272E38)
            java.lang.String r3 = r10.getString(r3)
        L_0x0015:
            r0.append(r3)
            r0.append(r5)
            goto L_0x0031
        L_0x001c:
            if (r3 <= 0) goto L_0x0031
            java.lang.Object[] r3 = new java.lang.Object[r4]
            long r6 = r11 / r1
            java.lang.String r6 = java.lang.String.valueOf(r6)
            r7 = 0
            r3[r7] = r6
            r6 = 2131953876(0x7f1308d4, float:1.9544235E38)
            java.lang.String r3 = r10.getString(r6, r3)
            goto L_0x0015
        L_0x0031:
            long r11 = r11 % r1
            r1 = 60
            long r6 = r11 / r1
            r8 = 1
            int r3 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r3 != 0) goto L_0x0050
            r0.append(r4)
            r0.append(r5)
            r3 = 2131953171(0x7f130613, float:1.9542805E38)
        L_0x0045:
            java.lang.String r3 = r10.getString(r3)
            r0.append(r3)
            r0.append(r5)
            goto L_0x005c
        L_0x0050:
            if (r3 <= 0) goto L_0x005c
            r0.append(r6)
            r0.append(r5)
            r3 = 2131953172(0x7f130614, float:1.9542807E38)
            goto L_0x0045
        L_0x005c:
            long r11 = r11 % r1
            r1 = 0
            int r1 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            r2 = 2131953336(0x7f1306b8, float:1.954314E38)
            if (r1 != 0) goto L_0x0073
            int r1 = r0.length()
            if (r1 != 0) goto L_0x008c
            r0.append(r11)
            r0.append(r5)
            goto L_0x0085
        L_0x0073:
            r0.append(r11)
            r0.append(r5)
            int r11 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
            if (r11 != 0) goto L_0x0085
            r11 = 2131953335(0x7f1306b7, float:1.9543138E38)
            java.lang.String r10 = r10.getString(r11)
            goto L_0x0089
        L_0x0085:
            java.lang.String r10 = r10.getString(r2)
        L_0x0089:
            r0.append(r10)
        L_0x008c:
            java.lang.String r10 = r0.toString()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: jk.a.E(android.content.Context, long):java.lang.String");
    }

    public static String F(int i10) {
        return String.format(Locale.getDefault(), "%01d:%02d", new Object[]{Integer.valueOf((i10 / 60) % 60), Integer.valueOf(i10 % 60)});
    }

    public static String G(int i10, int i11) {
        return B(i10) + " - " + B(i11);
    }

    public static String H(Context context, long j10) {
        String str;
        String str2;
        Locale locale;
        String bestDateTimePattern;
        StringBuilder sb2;
        int i10;
        Date date = new Date(j10);
        Date date2 = new Date();
        if (pd.a.z(date)) {
            bestDateTimePattern = DateFormat.getBestDateTimePattern(Locale.getDefault(), "hh:mm a");
            sb2 = new StringBuilder();
            sb2.append("'");
            i10 = R.string.common_today;
        } else if (pd.a.B(date)) {
            bestDateTimePattern = DateFormat.getBestDateTimePattern(Locale.getDefault(), "hh:mm a");
            sb2 = new StringBuilder();
            sb2.append("'");
            i10 = R.string.common_yesterday;
        } else {
            if (pd.a.b(date, date2) < 7) {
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

    public static String I(Context context, int i10) {
        if (i10 == 0 || i10 == 24) {
            return context.getString(R.string.family_care_time_limit_am, new Object[]{String.valueOf(12)});
        } else if (i10 < 12) {
            return context.getString(R.string.family_care_time_limit_am, new Object[]{String.valueOf(i10)});
        } else if (i10 == 12) {
            return context.getString(R.string.family_care_time_limit_pm, new Object[]{String.valueOf(12)});
        } else if (i10 > 24) {
            return context.getString(R.string.family_care_time_limit_am, new Object[]{String.valueOf(i10 % 12)});
        } else {
            return context.getString(R.string.family_care_time_limit_pm, new Object[]{String.valueOf(i10 % 12)});
        }
    }

    public static Calendar J(Calendar calendar, int i10) {
        Calendar calendar2 = (Calendar) calendar.clone();
        calendar2.add(5, i10);
        return calendar2;
    }

    public static Calendar K(Calendar calendar, int i10) {
        Calendar calendar2 = (Calendar) calendar.clone();
        calendar2.add(2, i10);
        return calendar2;
    }

    public static Calendar L() {
        Calendar instance = Calendar.getInstance(TimeZone.getDefault());
        instance.setTimeInMillis(System.currentTimeMillis());
        return instance;
    }

    public static String M(Context context, int i10) {
        String str = "%d " + context.getString(R.string.speedtest_unit_hour);
        String str2 = "%.1f " + context.getString(R.string.common_hours);
        String str3 = "%d " + context.getString(R.string.common_unit_minute_title);
        String str4 = "%d " + context.getString(R.string.common_unit_minutes_title);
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

    public static int N(Timestamp timestamp) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(new Date(timestamp.getTime()));
        return instance.get(5);
    }

    public static int O(Calendar calendar, Calendar calendar2) {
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

    private static String P(Context context, int i10) {
        StringBuilder sb2;
        int i11;
        if (i10 == 1) {
            sb2 = new StringBuilder();
            sb2.append(i10);
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            i11 = R.string.speedtest_unit_hour;
        } else {
            sb2 = new StringBuilder();
            sb2.append(i10);
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            i11 = R.string.common_hours;
        }
        sb2.append(context.getString(i11));
        return sb2.toString();
    }

    public static int Q(Timestamp timestamp) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(new Date(timestamp.getTime()));
        return instance.get(11);
    }

    public static int R(Date date) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        return instance.get(5);
    }

    public static int S(Date date) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        return instance.get(7);
    }

    public static String T(Timestamp timestamp) {
        if (timestamp == null) {
            return "";
        }
        return java.text.DateFormat.getDateInstance(2, Locale.getDefault()).format(new Date(timestamp.getTime()));
    }

    public static String U(Timestamp timestamp) {
        if (timestamp == null) {
            return "";
        }
        return java.text.DateFormat.getTimeInstance(2, Locale.getDefault()).format(new Date(timestamp.getTime()));
    }

    private static String V(Context context, int i10) {
        StringBuilder sb2;
        int i11;
        if (i10 == 1) {
            sb2 = new StringBuilder();
            sb2.append(i10);
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            i11 = R.string.common_minute;
        } else {
            sb2 = new StringBuilder();
            sb2.append(i10);
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            i11 = R.string.common_minutes;
        }
        sb2.append(context.getString(i11));
        return sb2.toString();
    }

    public static int W(Timestamp timestamp) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(new Date(timestamp.getTime()));
        return instance.get(12);
    }

    public static int X(Timestamp timestamp) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(new Date(timestamp.getTime()));
        return instance.get(2);
    }

    public static String Y(Timestamp timestamp) {
        if (timestamp == null) {
            return "";
        }
        return java.text.DateFormat.getDateInstance(3, Locale.getDefault()).format(new Date(timestamp.getTime()));
    }

    public static String Z(Timestamp timestamp) {
        if (timestamp == null) {
            return "";
        }
        return java.text.DateFormat.getTimeInstance(3, Locale.getDefault()).format(new Date(timestamp.getTime()));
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

    public static String a0(Context context, int i10) {
        int i11 = i10 / 60;
        int i12 = i10 % 60;
        if (i11 > 0 && i12 > 0) {
            return context.getString(R.string.common_placeholder_within_blank, new Object[]{String.format("%s%s", new Object[]{Integer.valueOf(i11), context.getString(R.string.common_time_hour)}), String.format("%s%s", new Object[]{Integer.valueOf(i12), context.getString(R.string.common_time_minute)})});
        } else if (i11 > 0) {
            return String.format("%s%s", new Object[]{Integer.valueOf(i11), context.getString(R.string.common_time_hour)});
        } else if (i12 < 0) {
            return "";
        } else {
            return String.format("%s%s", new Object[]{Integer.valueOf(i12), context.getString(R.string.common_time_minute)});
        }
    }

    public static String b(int i10) {
        Calendar instance = Calendar.getInstance();
        instance.set(6, instance.get(6) - i10);
        return new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "MM/dd"), Locale.getDefault()).format(instance.getTime());
    }

    public static String b0(Context context, int i10) {
        String str;
        StringBuilder sb2;
        int i11;
        int i12 = i10 / 60;
        int i13 = i10 % 60;
        Object[] objArr = new Object[1];
        Integer valueOf = Integer.valueOf(i12);
        if (i12 > 1) {
            objArr[0] = valueOf;
            str = context.getString(R.string.thermostat_fan_time_hours, objArr);
        } else {
            objArr[0] = valueOf;
            str = context.getString(R.string.thermostat_fan_time_hour, objArr);
        }
        if (i13 > 1) {
            sb2.append(i13);
            i11 = R.string.common_minutes;
        } else {
            sb2 = new StringBuilder();
            sb2.append(i13);
            i11 = R.string.common_minute;
        }
        sb2.append(context.getString(i11));
        String sb3 = sb2.toString();
        if (i12 <= 0 || i13 <= 0) {
            return i12 > 0 ? str : i13 >= 0 ? sb3 : "";
        }
        return context.getString(R.string.common_placeholder_within_blank, new Object[]{str, sb3});
    }

    public static String c(String str) {
        return new SimpleDateFormat("MMM dd", Locale.getDefault()).format(str);
    }

    public static String c0(Context context, int i10) {
        if (i10 < 60) {
            Object[] objArr = new Object[2];
            objArr[0] = String.valueOf(i10);
            objArr[1] = context.getString(i10 > 1 ? R.string.common_unit_seconds : R.string.common_unit_second);
            return context.getString(R.string.common_placeholder_within_blank, objArr);
        }
        int i11 = R.string.common_minutes;
        if (i10 < 3600) {
            int i12 = i10 / 60;
            Object[] objArr2 = new Object[2];
            objArr2[0] = String.valueOf(i12);
            if (i12 <= 1) {
                i11 = R.string.common_minute;
            }
            objArr2[1] = context.getString(i11);
            return context.getString(R.string.common_placeholder_within_blank, objArr2);
        }
        int i13 = R.string.common_hours;
        if (i10 < 86400) {
            int i14 = i10 / 3600;
            int i15 = (i10 % 3600) / 60;
            Object[] objArr3 = new Object[2];
            objArr3[0] = String.valueOf(i14);
            if (i14 <= 1) {
                i13 = R.string.speedtest_unit_hour;
            }
            objArr3[1] = context.getString(i13);
            String string = context.getString(R.string.common_placeholder_within_blank, objArr3);
            Object[] objArr4 = new Object[2];
            objArr4[0] = String.valueOf(i15);
            if (i15 <= 1) {
                i11 = R.string.common_minute;
            }
            objArr4[1] = context.getString(i11);
            String string2 = context.getString(R.string.common_placeholder_within_blank, objArr4);
            if (i15 <= 0) {
                return string;
            }
            return context.getString(R.string.common_placeholder_within_blank, new Object[]{string, string2});
        }
        int i16 = i10 / 86400;
        int i17 = (i10 % 86400) / 3600;
        String string3 = context.getString(i16 > 1 ? R.string.home_care_days_unit : R.string.home_care_day_unit, new Object[]{String.valueOf(i16)});
        Object[] objArr5 = new Object[2];
        objArr5[0] = String.valueOf(i17);
        if (i17 <= 1) {
            i13 = R.string.speedtest_unit_hour;
        }
        objArr5[1] = context.getString(i13);
        String string4 = context.getString(R.string.common_placeholder_within_blank, objArr5);
        if (i17 <= 0) {
            return string3;
        }
        return context.getString(R.string.common_placeholder_within_blank, new Object[]{string3, string4});
    }

    public static String d(Calendar calendar) {
        return new SimpleDateFormat("yyyyMMdd", Locale.US).format(calendar.getTime());
    }

    public static int d0(Timestamp timestamp) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(new Date(timestamp.getTime()));
        return instance.get(13);
    }

    public static String e(Context context, long j10) {
        StringBuilder sb2;
        int i10;
        Date date = new Date(j10);
        Date date2 = new Date();
        if (pd.a.z(date)) {
            sb2 = new StringBuilder();
            sb2.append("'");
            i10 = R.string.common_today;
        } else if (!pd.a.B(date)) {
            return pd.a.b(date, date2) < 7 ? new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "EEEE, MMM dd"), Locale.getDefault()).format(date) : pd.a.b(date, date2) < 366 ? new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault()).format(date) : DateUtils.formatDateTime(context, j10, 524305);
        } else {
            sb2 = new StringBuilder();
            sb2.append("'");
            i10 = R.string.common_yesterday;
        }
        sb2.append(context.getString(i10).replaceAll("'", "''"));
        sb2.append("', MMM dd");
        return new SimpleDateFormat(sb2.toString(), Locale.getDefault()).format(date);
    }

    public static Timestamp e0(long j10) {
        return o0(j10 * 1000);
    }

    public static String f(int i10) {
        Calendar instance = Calendar.getInstance();
        instance.set(6, instance.get(6) - i10);
        return new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "E, MM/dd"), Locale.getDefault()).format(instance.getTime());
    }

    public static String f0(Context context, int i10) {
        String str = "0 " + context.getString(R.string.common_minutes);
        if (i10 <= 0) {
            return str;
        }
        int i11 = i10 / 60;
        int i12 = i10 % 60;
        if (i11 == 0) {
            return V(context, i12);
        }
        if (i12 == 0) {
            return P(context, i11);
        }
        return P(context, i11) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + V(context, i12);
    }

    public static String g(Context context, long j10) {
        String str;
        String bestDateTimePattern;
        StringBuilder sb2;
        int i10;
        Date date = new Date(j10);
        Date date2 = new Date();
        if (pd.a.z(date)) {
            bestDateTimePattern = DateFormat.getBestDateTimePattern(Locale.getDefault(), "hh:mm a");
            sb2 = new StringBuilder();
            sb2.append("'");
            i10 = R.string.common_today;
        } else if (pd.a.B(date)) {
            bestDateTimePattern = DateFormat.getBestDateTimePattern(Locale.getDefault(), "hh:mm a");
            sb2 = new StringBuilder();
            sb2.append("'");
            i10 = R.string.common_yesterday;
        } else if (pd.a.b(date, date2) < 7) {
            String bestDateTimePattern2 = DateFormat.getBestDateTimePattern(Locale.getDefault(), "EEEE");
            String bestDateTimePattern3 = DateFormat.getBestDateTimePattern(Locale.getDefault(), "hh:mm a");
            return new SimpleDateFormat(bestDateTimePattern2, Locale.getDefault()).format(date) + ", " + new SimpleDateFormat(bestDateTimePattern3, Locale.getDefault()).format(date);
        } else if (pd.a.b(date, date2) >= 366) {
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

    public static int g0(Timestamp timestamp) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(new Date(timestamp.getTime()));
        return instance.get(1);
    }

    public static String h(Context context, long j10) {
        return System.currentTimeMillis() - j10 < 600000 ? context.getString(R.string.speedtest_just_now) : j(context, j10);
    }

    public static boolean h0(Timestamp timestamp, Timestamp timestamp2) {
        return g0(timestamp) - g0(timestamp2) == 0 && X(timestamp) - X(timestamp2) == 0 && N(timestamp) - N(timestamp2) == 0;
    }

    public static String i(Context context, long j10) {
        String str;
        Locale locale;
        Date date = new Date(j10);
        Date date2 = new Date();
        if (pd.a.z(date)) {
            return context.getString(R.string.common_today);
        }
        if (pd.a.B(date)) {
            return context.getString(R.string.common_yesterday);
        }
        if (pd.a.b(date, date2) < 7) {
            return new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "EEEE"), Locale.getDefault()).format(date);
        }
        if (j0(date)) {
            locale = Locale.getDefault();
            str = "MMM d";
        } else {
            locale = Locale.getDefault();
            str = "MMM d, yyyy";
        }
        return new SimpleDateFormat(DateFormat.getBestDateTimePattern(locale, str), Locale.getDefault()).format(date);
    }

    public static boolean i0(Timestamp timestamp, Timestamp timestamp2) {
        if (!h0(timestamp, timestamp2)) {
            return false;
        }
        return Q(timestamp) - Q(timestamp2) == 0 && W(timestamp) - W(timestamp2) == 0 && d0(timestamp) - d0(timestamp2) == 0;
    }

    public static String j(Context context, long j10) {
        String str;
        String str2;
        Locale locale;
        String bestDateTimePattern;
        StringBuilder sb2;
        int i10;
        Date date = new Date(j10);
        Date date2 = new Date();
        if (pd.a.z(date)) {
            bestDateTimePattern = DateFormat.getBestDateTimePattern(Locale.getDefault(), "hh:mm a");
            sb2 = new StringBuilder();
            sb2.append("'");
            i10 = R.string.common_today;
        } else if (pd.a.B(date)) {
            bestDateTimePattern = DateFormat.getBestDateTimePattern(Locale.getDefault(), "hh:mm a");
            sb2 = new StringBuilder();
            sb2.append("'");
            i10 = R.string.common_yesterday;
        } else if (pd.a.b(date, date2) < 7) {
            String bestDateTimePattern2 = DateFormat.getBestDateTimePattern(Locale.getDefault(), "EEEE");
            String bestDateTimePattern3 = DateFormat.getBestDateTimePattern(Locale.getDefault(), "hh:mm a");
            return new SimpleDateFormat(bestDateTimePattern2, Locale.getDefault()).format(date) + ", " + new SimpleDateFormat(bestDateTimePattern3, Locale.getDefault()).format(date);
        } else {
            if (j0(date)) {
                locale = Locale.getDefault();
                str2 = "MMM d, hh:mm a";
            } else {
                locale = Locale.getDefault();
                str2 = "MMM d, yyyy, hh:mm a";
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

    public static boolean j0(Date date) {
        Calendar instance = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        instance.setTime(date);
        return instance.get(1) == L().get(1);
    }

    public static String k(Context context, Long l10) {
        return l(context, l10, TimeZone.getDefault());
    }

    public static boolean k0(long j10) {
        Calendar instance = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        Calendar instance2 = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        instance2.setTimeInMillis(j10);
        return instance.get(1) == instance2.get(1) && instance.get(3) == instance2.get(3);
    }

    public static String l(Context context, Long l10, TimeZone timeZone) {
        Locale locale;
        String str;
        Date date = new Date(l10.longValue());
        Date date2 = new Date();
        if (pd.a.z(date)) {
            locale = Locale.getDefault();
            str = "hh:mm a";
        } else if (pd.a.B(date)) {
            return context.getString(R.string.common_yesterday);
        } else {
            if (pd.a.b(date, date2) < 7) {
                locale = Locale.getDefault();
                str = "EEEE";
            } else if (j0(date)) {
                locale = Locale.getDefault();
                str = "MMM d";
            } else {
                locale = Locale.getDefault();
                str = "MMM d, yyyy";
            }
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateFormat.getBestDateTimePattern(locale, str), Locale.getDefault());
        if (timeZone != null) {
            simpleDateFormat.setTimeZone(timeZone);
        }
        return simpleDateFormat.format(date);
    }

    public static boolean l0(Timestamp timestamp) {
        return h0(new Timestamp(System.currentTimeMillis()), timestamp);
    }

    public static String m(Context context, long j10) {
        StringBuilder sb2;
        int i10;
        Date date = new Date(j10);
        Date date2 = new Date();
        if (pd.a.z(date)) {
            sb2 = new StringBuilder();
            sb2.append("'");
            i10 = R.string.common_today;
        } else if (!pd.a.B(date)) {
            return pd.a.b(date, date2) < 7 ? new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "EEEE, MMMM dd"), Locale.getDefault()).format(date) : pd.a.b(date, date2) < 366 ? new SimpleDateFormat("MMMM dd, yyyy", Locale.getDefault()).format(date) : DateUtils.formatDateTime(context, j10, 524305);
        } else {
            sb2 = new StringBuilder();
            sb2.append("'");
            i10 = R.string.common_yesterday;
        }
        sb2.append(context.getString(i10).replaceAll("'", "''"));
        sb2.append("', MMMM dd");
        return new SimpleDateFormat(sb2.toString(), Locale.getDefault()).format(date);
    }

    public static boolean m0(Timestamp timestamp) {
        Timestamp timestamp2 = new Timestamp(System.currentTimeMillis());
        return g0(timestamp2) - g0(timestamp) == 0 && X(timestamp2) - X(timestamp) == 0 && N(timestamp2) - N(timestamp) == 1;
    }

    public static String n(Context context, long j10) {
        if (System.currentTimeMillis() - j10 < 600000) {
            return context.getString(R.string.speedtest_just_now);
        }
        Date date = new Date(j10);
        DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(Locale.getDefault());
        dateFormatSymbols.setAmPmStrings(new String[]{context.getString(R.string.common_unit_am), context.getString(R.string.common_unit_pm)});
        if (pd.a.z(date)) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "hh:mm a"), Locale.getDefault());
            simpleDateFormat.setDateFormatSymbols(dateFormatSymbols);
            return simpleDateFormat.format(date);
        } else if (pd.a.B(date)) {
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "hh:mm a"), Locale.getDefault());
            simpleDateFormat2.setDateFormatSymbols(dateFormatSymbols);
            return simpleDateFormat2.format(date) + ", " + context.getString(R.string.common_yesterday);
        } else if (k0(j10)) {
            String bestDateTimePattern = DateFormat.getBestDateTimePattern(Locale.getDefault(), "hh:mm a");
            String bestDateTimePattern2 = DateFormat.getBestDateTimePattern(Locale.getDefault(), "EE");
            SimpleDateFormat simpleDateFormat3 = new SimpleDateFormat(bestDateTimePattern, Locale.getDefault());
            simpleDateFormat3.setDateFormatSymbols(dateFormatSymbols);
            return simpleDateFormat3.format(date) + ", " + new SimpleDateFormat(bestDateTimePattern2, Locale.getDefault()).format(date);
        } else if (j0(date)) {
            String bestDateTimePattern3 = DateFormat.getBestDateTimePattern(Locale.getDefault(), "hh:mm a");
            String bestDateTimePattern4 = DateFormat.getBestDateTimePattern(Locale.getDefault(), "MMM d");
            SimpleDateFormat simpleDateFormat4 = new SimpleDateFormat(bestDateTimePattern3, Locale.getDefault());
            simpleDateFormat4.setDateFormatSymbols(dateFormatSymbols);
            return simpleDateFormat4.format(date) + ", " + new SimpleDateFormat(bestDateTimePattern4, Locale.getDefault()).format(date);
        } else {
            String bestDateTimePattern5 = DateFormat.getBestDateTimePattern(Locale.getDefault(), "hh:mm a");
            String bestDateTimePattern6 = DateFormat.getBestDateTimePattern(Locale.getDefault(), "MMM d");
            String bestDateTimePattern7 = DateFormat.getBestDateTimePattern(Locale.getDefault(), "yyyy");
            SimpleDateFormat simpleDateFormat5 = new SimpleDateFormat(bestDateTimePattern5, Locale.getDefault());
            simpleDateFormat5.setDateFormatSymbols(dateFormatSymbols);
            return simpleDateFormat5.format(date) + ", " + new SimpleDateFormat(bestDateTimePattern6, Locale.getDefault()).format(date) + ", " + new SimpleDateFormat(bestDateTimePattern7, Locale.getDefault()).format(date);
        }
    }

    public static String n0(Context context, long j10) {
        long j11 = j10 * 1000;
        Calendar instance = Calendar.getInstance();
        Calendar instance2 = Calendar.getInstance();
        instance.setTimeInMillis(j11);
        instance2.setTimeInMillis(System.currentTimeMillis());
        int O = O(instance, instance2);
        if (O == 0) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateFormat.is24HourFormat(context) ? "HH:mm" : "hh:mm a", Locale.getDefault());
            return context.getString(R.string.common_today) + AppInfo.f17638o + simpleDateFormat.format(new Date(j11));
        } else if (O == 1) {
            return context.getString(R.string.common_yesterday);
        } else {
            if (O >= 2 && O <= 6) {
                switch (instance.get(7)) {
                    case 1:
                        return context.getString(R.string.parent_control_time_control_sunday);
                    case 2:
                        return context.getString(R.string.parent_control_time_control_monday);
                    case 3:
                        return context.getString(R.string.parent_control_time_control_tuesday);
                    case 4:
                        return context.getString(R.string.parent_control_time_control_wednesday);
                    case 5:
                        return context.getString(R.string.parent_control_time_control_thursday);
                    case 6:
                        return context.getString(R.string.parent_control_time_control_friday);
                    case 7:
                        return context.getString(R.string.parent_control_time_control_saturday);
                }
            }
            return new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(j11));
        }
    }

    public static String o(Context context, long j10) {
        return p(context, j10, TimeZone.getTimeZone("UTC"));
    }

    public static Timestamp o0(long j10) {
        return new Timestamp(j10);
    }

    public static String p(Context context, long j10, TimeZone timeZone) {
        StringBuilder sb2;
        int i10;
        if (timeZone == null) {
            timeZone = TimeZone.getDefault();
        }
        Calendar instance = Calendar.getInstance(timeZone);
        instance.setTimeInMillis(j10);
        Calendar instance2 = Calendar.getInstance(timeZone);
        Calendar instance3 = Calendar.getInstance(timeZone);
        instance3.add(5, -1);
        if (pd.a.v(instance, instance2)) {
            sb2 = new StringBuilder();
            sb2.append("'");
            i10 = R.string.common_today;
        } else if (pd.a.v(instance, instance3)) {
            sb2 = new StringBuilder();
            sb2.append("'");
            i10 = R.string.common_yesterday;
        } else if (j0(instance.getTime())) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "EEEE, MMM dd"), Locale.getDefault());
            simpleDateFormat.setTimeZone(timeZone);
            return simpleDateFormat.format(instance.getTime());
        } else if (pd.a.b(instance.getTime(), instance2.getTime()) >= 366) {
            return DateUtils.formatDateTime(context, j10, 524305);
        } else {
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault());
            simpleDateFormat2.setTimeZone(timeZone);
            return simpleDateFormat2.format(instance.getTime());
        }
        sb2.append(context.getString(i10).replaceAll("'", "''"));
        sb2.append("', MMM dd");
        SimpleDateFormat simpleDateFormat3 = new SimpleDateFormat(sb2.toString(), Locale.getDefault());
        simpleDateFormat3.setTimeZone(timeZone);
        return simpleDateFormat3.format(instance.getTime());
    }

    public static Timestamp p0(String str) {
        return new Timestamp(Long.parseLong(str));
    }

    public static String q(Context context, int i10) {
        int i11;
        String string;
        StringBuilder sb2 = new StringBuilder();
        if (i10 == 60) {
            string = context.getString(R.string.homecare_qos_hour, new Object[]{String.valueOf(1)});
        } else {
            if (i10 > 60) {
                string = context.getString(R.string.homecare_qos_hour, new Object[]{String.valueOf(i10 / 60)});
            }
            i11 = i10 % 60;
            if (i11 != 0 || sb2.length() == 0) {
                sb2.append(i11);
                sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                sb2.append(context.getString(R.string.smart_time_picker_min));
            }
            return sb2.toString();
        }
        sb2.append(string);
        sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        i11 = i10 % 60;
        sb2.append(i11);
        sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        sb2.append(context.getString(R.string.smart_time_picker_min));
        return sb2.toString();
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0035  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String r(android.content.Context r7, int r8) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 1
            java.lang.String r2 = " "
            r3 = 60
            if (r8 != r3) goto L_0x001a
            r4 = 2131953129(0x7f1305e9, float:1.954272E38)
            java.lang.String r4 = r7.getString(r4)
        L_0x0013:
            r0.append(r4)
            r0.append(r2)
            goto L_0x002f
        L_0x001a:
            if (r8 <= r3) goto L_0x002f
            java.lang.Object[] r4 = new java.lang.Object[r1]
            int r5 = r8 / 60
            java.lang.String r5 = java.lang.String.valueOf(r5)
            r6 = 0
            r4[r6] = r5
            r5 = 2131953876(0x7f1308d4, float:1.9544235E38)
            java.lang.String r4 = r7.getString(r5, r4)
            goto L_0x0013
        L_0x002f:
            int r8 = r8 % r3
            r3 = 2131953330(0x7f1306b2, float:1.9543128E38)
            if (r8 != 0) goto L_0x0042
            int r1 = r0.length()
            if (r1 != 0) goto L_0x0059
            r0.append(r8)
            r0.append(r2)
            goto L_0x0052
        L_0x0042:
            r0.append(r8)
            r0.append(r2)
            if (r8 != r1) goto L_0x0052
            r8 = 2131953329(0x7f1306b1, float:1.9543126E38)
            java.lang.String r7 = r7.getString(r8)
            goto L_0x0056
        L_0x0052:
            java.lang.String r7 = r7.getString(r3)
        L_0x0056:
            r0.append(r7)
        L_0x0059:
            java.lang.String r7 = r0.toString()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: jk.a.r(android.content.Context, int):java.lang.String");
    }

    public static String s(Context context, int i10) {
        if (i10 == 60) {
            return context.getString(R.string.common_hour);
        }
        return context.getString(R.string.family_care_hour_plural, new Object[]{new DecimalFormat("0.#", new DecimalFormatSymbols(Locale.US)).format((double) (((float) i10) / 60.0f))});
    }

    public static String t(int i10) {
        return new DecimalFormat("0.#", new DecimalFormatSymbols(Locale.US)).format((double) (((float) i10) / 60.0f));
    }

    public static String u(Context context, int i10) {
        return PlatformUtils.h(context) ? w(context, i10) : v(context, i10);
    }

    public static String v(Context context, int i10) {
        int i11;
        int i12 = i10 / 60;
        int i13 = i10 % 60;
        if (i12 >= 12) {
            if (i12 > 12) {
                i12 -= 12;
            }
            i11 = R.string.common_unit_pm;
        } else {
            if (i12 == 0) {
                i12 = 12;
            }
            i11 = R.string.common_unit_am;
        }
        String string = context.getString(i11);
        if (i13 == 0) {
            return g.t(new String[]{String.format(String.valueOf(i12), new Object[0]), string}, Boolean.TRUE);
        }
        return g.t(new String[]{String.format(String.valueOf(i12), new Object[0]), String.format(String.valueOf(i13), new Object[0]), string}, Boolean.TRUE);
    }

    public static String w(Context context, int i10) {
        int i11 = i10 / 60;
        int i12 = i10 % 60;
        if (i12 == 0) {
            return context.getString(R.string.camera_security_clock, new Object[]{Integer.valueOf(i11)});
        } else if (i11 == 0) {
            return context.getString(R.string.camera_security_midnight, new Object[]{Integer.valueOf(i12)});
        } else {
            return g.t(new String[]{String.format(String.valueOf(i11), new Object[0]), String.format(String.valueOf(i12), new Object[0])}, Boolean.TRUE);
        }
    }

    public static String x(int i10) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(new Date());
        instance.set(11, i10 / 60);
        instance.set(12, i10 % 60);
        instance.set(13, 0);
        return new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "HH:mm"), Locale.getDefault()).format(instance.getTime());
    }

    public static String y(Context context, int i10) {
        return PlatformUtils.h(context) ? x(i10) : B(i10);
    }

    public static String z(int i10) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(new Date());
        instance.set(11, i10 / 60);
        instance.set(12, i10 % 60);
        instance.set(13, 0);
        return new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "hh a"), Locale.getDefault()).format(instance.getTime());
    }
}
