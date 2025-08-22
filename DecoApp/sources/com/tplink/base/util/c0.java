package com.tplink.base.util;

import android.content.Context;
import android.text.format.DateUtils;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.tpm5.component.analysis.bean.NotificationTestAnalysisBean;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Locale;
import pd.a;

public class c0 {
    public static <T> T a(Object obj) {
        return obj;
    }

    public static <T> Collection<T> b(Collection<T> collection) throws IOException, ClassNotFoundException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        new ObjectOutputStream(byteArrayOutputStream).writeObject(collection);
        return (Collection) a(new ObjectInputStream(new ByteArrayInputStream(byteArrayOutputStream.toByteArray())).readObject());
    }

    public static int c(Context context, float f10) {
        if (context == null) {
            return -1;
        }
        return (int) ((f10 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static String d(float f10) {
        return new DecimalFormat("0.##").format((double) f10);
    }

    public static String e(long j10) {
        DecimalFormat decimalFormat = new DecimalFormat(".00");
        if (j10 < 1024) {
            return String.valueOf(j10) + NotificationTestAnalysisBean.PLAN_B;
        }
        float f10 = (float) j10;
        float f11 = f10 / 1024.0f;
        if (f11 < 1024.0f) {
            return decimalFormat.format((double) f11) + "KB";
        }
        return decimalFormat.format((double) (f10 / 1048576.0f)) + "MB";
    }

    public static Boolean f(Long l10) {
        Calendar instance = Calendar.getInstance();
        Calendar instance2 = Calendar.getInstance();
        instance.setTime(new Date(l10.longValue()));
        instance2.setTime(new Date());
        boolean z10 = true;
        if (!(instance2.get(1) == instance.get(1) && instance.get(3) == instance2.get(3))) {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }

    public static String g(Long l10) {
        return new SimpleDateFormat("MMMM dd, yyyy, HH:mm", Locale.getDefault()).format(new Date(l10.longValue()));
    }

    public static String h(Context context, Long l10) {
        if (DateUtils.isToday(l10.longValue())) {
            return DateUtils.formatDateTime(context, l10.longValue(), 1);
        }
        if (!a.B(new Date(l10.longValue()))) {
            return f(l10).booleanValue() ? DateUtils.formatDateTime(context, l10.longValue(), 524307) : DateUtils.formatDateTime(context, l10.longValue(), 524305);
        }
        return DateUtils.getRelativeDateTimeString(context, l10.longValue(), 60000, 86400000, 524307).toString();
    }

    public static String i(Context context, Long l10) {
        return DateUtils.formatDateTime(context, l10.longValue(), 131093);
    }

    public static String j(Number number) {
        if (number == null) {
            return null;
        }
        try {
            return String.valueOf(number);
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public static int k(Context context, float f10) {
        if (context == null) {
            return -1;
        }
        return (int) ((f10 / context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static Float l(String str) {
        try {
            return Float.valueOf(str);
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public static Integer m(String str) {
        try {
            return Integer.valueOf(str);
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public static Long n(String str) {
        try {
            return Long.valueOf(str);
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public static String o(String str) {
        float f10;
        float floatValue = Float.valueOf(str.substring(0, str.length() - 1)).floatValue();
        if (str.endsWith(ExifInterface.GPS_DIRECTION_TRUE)) {
            floatValue *= 1024.0f;
        } else if (!str.endsWith("G")) {
            if (!str.endsWith("K")) {
                return String.valueOf(floatValue);
            }
            f10 = floatValue / 1024.0f;
            return String.valueOf(f10);
        }
        f10 = floatValue * 1024.0f;
        return String.valueOf(f10);
    }
}
