package pd;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class a {

    /* renamed from: a  reason: collision with root package name */
    public static final String f67796a = "yyyy-MM-dd HH:mm:ss";

    /* renamed from: b  reason: collision with root package name */
    public static final String f67797b = "yyyy-MM-dd HH:mm:ss:SSS";

    /* renamed from: c  reason: collision with root package name */
    public static final String f67798c = "yyyy-MM-dd";

    private a() {
    }

    public static boolean A(Calendar calendar) {
        Calendar instance = Calendar.getInstance();
        instance.add(5, -1);
        return v(calendar, instance);
    }

    public static boolean B(Date date) {
        Calendar instance = Calendar.getInstance();
        instance.add(5, -1);
        Calendar instance2 = Calendar.getInstance();
        instance2.setTime(date);
        return v(instance2, instance);
    }

    public static Calendar C(String str) {
        return D(f67796a, str);
    }

    public static Calendar D(String str, String str2) {
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) DateFormat.getInstance();
        simpleDateFormat.applyPattern(str);
        Calendar instance = Calendar.getInstance();
        try {
            Date parse = simpleDateFormat.parse(str2);
            if (parse != null) {
                instance.setTime(parse);
            }
        } catch (ParseException unused) {
        }
        return instance;
    }

    public static Date a(Date date, int i10) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        instance.add(5, i10);
        return instance.getTime();
    }

    public static long b(Date date, Date date2) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        long timeInMillis = instance.getTimeInMillis();
        instance.setTime(date2);
        return (instance.getTimeInMillis() - timeInMillis) / 86400000;
    }

    public static String c(String str) {
        StringBuilder sb2 = new StringBuilder(str);
        if (sb2.length() != 12) {
            return str;
        }
        for (int i10 = 1; i10 < 3; i10++) {
            sb2.insert(12 - (i10 * 2), ":");
        }
        sb2.insert(6, MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        for (int i11 = 1; i11 < 3; i11++) {
            sb2.insert(6 - (i11 * 2), "-");
        }
        return sb2.toString();
    }

    public static String d() {
        return f("yyyy-MM-dd");
    }

    public static String e() {
        return f(f67796a);
    }

    public static String f(String str) {
        return k(str, Calendar.getInstance());
    }

    public static String g(long j10) {
        return j(f67796a, j10);
    }

    public static String h(Date date) {
        return ((SimpleDateFormat) DateFormat.getDateInstance(2)).format(Long.valueOf(date.getTime()));
    }

    public static String i(long j10) {
        return ((SimpleDateFormat) DateFormat.getInstance()).format(Long.valueOf(j10));
    }

    public static String j(String str, long j10) {
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) DateFormat.getDateTimeInstance();
        simpleDateFormat.applyPattern(str);
        return simpleDateFormat.format(Long.valueOf(j10));
    }

    public static String k(String str, Calendar calendar) {
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) DateFormat.getDateTimeInstance();
        simpleDateFormat.applyPattern(str);
        return simpleDateFormat.format(calendar.getTime());
    }

    public static String l(String str, Date date) {
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) DateFormat.getDateTimeInstance();
        simpleDateFormat.applyPattern(str);
        return simpleDateFormat.format(Long.valueOf(date.getTime()));
    }

    public static String m(Calendar calendar) {
        return ((SimpleDateFormat) DateFormat.getInstance()).format(calendar.getTime());
    }

    public static String n(Date date) {
        return ((SimpleDateFormat) DateFormat.getInstance()).format(Long.valueOf(date.getTime()));
    }

    public static String o(long j10) {
        return j("yyyy-MM-dd", j10);
    }

    public static String p(long j10) {
        return j("MM-dd HH:mm", j10);
    }

    public static String q(long j10) {
        return j(f67797b, j10);
    }

    public static String r(long j10) {
        return j("HH:mm", j10);
    }

    public static String s(Date date) {
        return ((SimpleDateFormat) DateFormat.getTimeInstance(2)).format(Long.valueOf(date.getTime()));
    }

    public static String t(Date date) {
        return ((SimpleDateFormat) DateFormat.getTimeInstance(3)).format(Long.valueOf(date.getTime()));
    }

    public static boolean u() {
        return Calendar.getInstance().get(5) == 1;
    }

    public static boolean v(Calendar calendar, Calendar calendar2) {
        return calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6);
    }

    public static boolean w(Date date, Date date2) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        Calendar instance2 = Calendar.getInstance();
        instance2.setTime(date2);
        return instance.get(1) == instance2.get(1) && instance.get(2) == instance2.get(2) && instance.get(5) == instance2.get(5);
    }

    public static boolean x(Date date, Date date2) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        int i10 = instance.get(1);
        int i11 = instance.get(2);
        instance.setTime(date2);
        return i10 == instance.get(1) && i11 == instance.get(2);
    }

    public static boolean y(Calendar calendar) {
        return v(calendar, Calendar.getInstance());
    }

    public static boolean z(Date date) {
        return w(date, new Date());
    }
}
