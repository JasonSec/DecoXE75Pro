package com.tplink.apps.design.resource;

import android.content.Context;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.design.c;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class FlowUnitUtils {

    @Retention(RetentionPolicy.SOURCE)
    public @interface FlowUnit {
        public static final String EB = "EB";
        public static final String GB = "GB";
        public static final String KB = "KB";
        public static final String MB = "MB";
        public static final String PB = "PB";
        public static final String TB = "TB";
    }

    private FlowUnitUtils() {
    }

    public static int a(double d10) {
        return d10 < 1000.0d ? c.k.common_complete_unit_kb : d10 < 1024000.0d ? c.k.common_complete_unit_mb : d10 < 1.048576E9d ? c.k.common_complete_unit_gb : d10 < 1.073741824E12d ? c.k.common_complete_unit_tb : d10 / 1024.0d < 1.073741824E12d ? c.k.common_complete_unit_pb : c.k.common_complete_unit_eb;
    }

    public static String b(double d10) {
        return d10 < 1024.0d ? "KB" : d10 < 1048576.0d ? "MB" : d10 < 1.073741824E9d ? "GB" : d10 < 1.099511627776E12d ? "TB" : d10 / 1024.0d < 1.099511627776E12d ? "PB" : "EB";
    }

    public static String c(double d10) {
        return d10 < 1000.0d ? "KB" : d10 < 1024000.0d ? "MB" : d10 < 1.048576E9d ? "GB" : d10 < 1.073741824E12d ? "TB" : d10 / 1024.0d < 1.073741824E12d ? "PB" : "EB";
    }

    public static String d(Context context, Double d10) {
        if (d10 != null) {
            String b10 = b(d10.doubleValue());
            b10.hashCode();
            char c10 = 65535;
            switch (b10.hashCode()) {
                case 2205:
                    if (b10.equals("EB")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case 2267:
                    if (b10.equals("GB")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 2453:
                    if (b10.equals("MB")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 2546:
                    if (b10.equals("PB")) {
                        c10 = 3;
                        break;
                    }
                    break;
                case 2670:
                    if (b10.equals("TB")) {
                        c10 = 4;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    return context.getString(c.k.common_eb_no_blank, new Object[]{p(d10.doubleValue())});
                case 1:
                    return context.getString(c.k.common_gb_no_blank, new Object[]{p(d10.doubleValue())});
                case 2:
                    return context.getString(c.k.common_mb_no_blank, new Object[]{p(d10.doubleValue())});
                case 3:
                    return context.getString(c.k.common_pb_no_blank, new Object[]{p(d10.doubleValue())});
                case 4:
                    return context.getString(c.k.common_tb_no_blank, new Object[]{p(d10.doubleValue())});
                default:
                    return context.getString(c.k.common_kb_no_blank, new Object[]{p(d10.doubleValue())});
            }
        } else {
            return context.getString(c.k.common_kb_no_blank, new Object[]{String.valueOf(0)});
        }
    }

    public static String e(Context context, Long l10) {
        if (l10 != null) {
            String b10 = b((double) l10.longValue());
            b10.hashCode();
            char c10 = 65535;
            switch (b10.hashCode()) {
                case 2205:
                    if (b10.equals("EB")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case 2267:
                    if (b10.equals("GB")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 2453:
                    if (b10.equals("MB")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 2546:
                    if (b10.equals("PB")) {
                        c10 = 3;
                        break;
                    }
                    break;
                case 2670:
                    if (b10.equals("TB")) {
                        c10 = 4;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    return context.getString(c.k.common_eb_no_blank, new Object[]{p((double) l10.longValue())});
                case 1:
                    return context.getString(c.k.common_gb_no_blank, new Object[]{p((double) l10.longValue())});
                case 2:
                    return context.getString(c.k.common_mb_no_blank, new Object[]{p((double) l10.longValue())});
                case 3:
                    return context.getString(c.k.common_pb_no_blank, new Object[]{p((double) l10.longValue())});
                case 4:
                    return context.getString(c.k.common_tb_no_blank, new Object[]{p((double) l10.longValue())});
                default:
                    return context.getString(c.k.common_kb_no_blank, new Object[]{p((double) l10.longValue())});
            }
        } else {
            return context.getString(c.k.common_kb_no_blank, new Object[]{String.valueOf(0)});
        }
    }

    public static int f(double d10) {
        return d10 < 1000.0d ? c.k.homecare_report_kb_num : d10 < 1024000.0d ? c.k.homecare_report_mb_num : d10 < 1.048576E9d ? c.k.common_unit_gb : d10 < 1.073741824E12d ? c.k.common_unit_tb : d10 / 1024.0d < 1.073741824E12d ? c.k.common_unit_pb : c.k.common_unit_eb;
    }

    public static String g(Context context, Double d10) {
        if (d10 != null) {
            String c10 = c(d10.doubleValue());
            c10.hashCode();
            char c11 = 65535;
            switch (c10.hashCode()) {
                case 2205:
                    if (c10.equals("EB")) {
                        c11 = 0;
                        break;
                    }
                    break;
                case 2267:
                    if (c10.equals("GB")) {
                        c11 = 1;
                        break;
                    }
                    break;
                case 2391:
                    if (c10.equals("KB")) {
                        c11 = 2;
                        break;
                    }
                    break;
                case 2453:
                    if (c10.equals("MB")) {
                        c11 = 3;
                        break;
                    }
                    break;
                case 2546:
                    if (c10.equals("PB")) {
                        c11 = 4;
                        break;
                    }
                    break;
                case 2670:
                    if (c10.equals("TB")) {
                        c11 = 5;
                        break;
                    }
                    break;
            }
            switch (c11) {
                case 0:
                    return context.getString(c.k.common_unit_eb, new Object[]{q(d10.doubleValue())});
                case 1:
                    return context.getString(c.k.common_unit_gb, new Object[]{q(d10.doubleValue())});
                case 2:
                    return context.getString(c.k.homecare_report_kb_num, new Object[]{q(d10.doubleValue())});
                case 3:
                    return context.getString(c.k.homecare_report_mb_num, new Object[]{q(d10.doubleValue())});
                case 4:
                    return context.getString(c.k.common_unit_pb, new Object[]{q(d10.doubleValue())});
                case 5:
                    return context.getString(c.k.common_unit_tb, new Object[]{q(d10.doubleValue())});
            }
        }
        return context.getString(c.k.homecare_report_kb_num, new Object[]{String.valueOf(0)});
    }

    public static String h(Context context, Long l10) {
        if (l10 != null) {
            String c10 = c((double) l10.longValue());
            c10.hashCode();
            char c11 = 65535;
            switch (c10.hashCode()) {
                case 2205:
                    if (c10.equals("EB")) {
                        c11 = 0;
                        break;
                    }
                    break;
                case 2267:
                    if (c10.equals("GB")) {
                        c11 = 1;
                        break;
                    }
                    break;
                case 2453:
                    if (c10.equals("MB")) {
                        c11 = 2;
                        break;
                    }
                    break;
                case 2546:
                    if (c10.equals("PB")) {
                        c11 = 3;
                        break;
                    }
                    break;
                case 2670:
                    if (c10.equals("TB")) {
                        c11 = 4;
                        break;
                    }
                    break;
            }
            switch (c11) {
                case 0:
                    return context.getString(c.k.common_eb_no_blank, new Object[]{q((double) l10.longValue())});
                case 1:
                    return context.getString(c.k.common_gb_no_blank, new Object[]{q((double) l10.longValue())});
                case 2:
                    return context.getString(c.k.common_mb_no_blank, new Object[]{q((double) l10.longValue())});
                case 3:
                    return context.getString(c.k.common_pb_no_blank, new Object[]{q((double) l10.longValue())});
                case 4:
                    return context.getString(c.k.common_tb_no_blank, new Object[]{q((double) l10.longValue())});
                default:
                    return context.getString(c.k.common_kb_no_blank, new Object[]{q((double) l10.longValue())});
            }
        } else {
            return context.getString(c.k.common_kb_no_blank, new Object[]{String.valueOf(0)});
        }
    }

    public static int i(Long l10) {
        if (l10 == null) {
            return c.k.accessibility_kilo_byte;
        }
        String c10 = c((double) l10.longValue());
        c10.hashCode();
        char c11 = 65535;
        switch (c10.hashCode()) {
            case 2205:
                if (c10.equals("EB")) {
                    c11 = 0;
                    break;
                }
                break;
            case 2267:
                if (c10.equals("GB")) {
                    c11 = 1;
                    break;
                }
                break;
            case 2453:
                if (c10.equals("MB")) {
                    c11 = 2;
                    break;
                }
                break;
            case 2546:
                if (c10.equals("PB")) {
                    c11 = 3;
                    break;
                }
                break;
            case 2670:
                if (c10.equals("TB")) {
                    c11 = 4;
                    break;
                }
                break;
        }
        switch (c11) {
            case 0:
                return c.k.accessibility_exa_byte;
            case 1:
                return c.k.accessibility_giga_byte;
            case 2:
                return c.k.accessibility_mega_byte;
            case 3:
                return c.k.accessibility_peta_byte;
            case 4:
                return c.k.accessibility_tera_byte;
            default:
                return c.k.accessibility_kilo_byte;
        }
    }

    public static String j(Context context, Long l10) {
        return context.getString(i(l10), new Object[]{q((double) l10.longValue())});
    }

    public static String k(double d10) {
        DecimalFormat decimalFormat = new DecimalFormat("0", new DecimalFormatSymbols(Locale.US));
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        if (d10 < 1000.0d) {
            return decimalFormat.format(d10);
        }
        if (d10 < 1024000.0d) {
            if (d10 < 1024.0d) {
                d10 = 1024.0d;
            }
            return decimalFormat.format(d10 / 1024.0d);
        } else if (d10 < 1.048576E9d) {
            if (d10 < 1048576.0d) {
                d10 = 1048576.0d;
            }
            return decimalFormat.format(d10 / 1048576.0d);
        } else if (d10 < 1.073741824E12d) {
            if (d10 < 1.073741824E9d) {
                d10 = 1.073741824E9d;
            }
            return decimalFormat.format(d10 / 1.073741824E9d);
        } else {
            double d11 = d10 / 1024.0d;
            if (d11 >= 1.073741824E12d) {
                return decimalFormat.format(d11 / 1.099511627776E12d);
            }
            if (d10 < 1.099511627776E12d) {
                d10 = 1.099511627776E12d;
            }
            return decimalFormat.format(d10 / 1.099511627776E12d);
        }
    }

    public static int l(int i10) {
        return i10 < 1000 ? c.k.common_complete_unit_kbps : i10 < 1000000 ? c.k.common_complete_unit_mbps : i10 < 1000000000 ? c.k.common_complete_unit_gbps : c.k.common_complete_unit_tbps;
    }

    public static int m(long j10) {
        return j10 < 1000 ? c.k.common_unit_kbps_title : j10 < 1000000 ? c.k.common_unit_mbps_title : j10 < 1000000000 ? c.k.common_unit_gbps_title : c.k.common_unit_tbps_title;
    }

    public static String n(double d10) {
        if (d10 == 0.0d) {
            return String.valueOf(0);
        }
        DecimalFormat decimalFormat = new DecimalFormat("0.###", new DecimalFormatSymbols(Locale.US));
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        double d11 = 1000.0d;
        if (d10 >= 1000.0d) {
            if (d10 >= 1000000.0d) {
                d11 = 1.0E9d;
                if (d10 < 1.0E9d) {
                    d10 /= 1000000.0d;
                }
            }
            d10 /= d11;
        }
        double pow = Math.pow(10.0d, (double) ((float) (3 - ((int) Math.ceil(Math.log10(d10))))));
        return decimalFormat.format(((double) Math.round(d10 * pow)) / pow);
    }

    public static int o(int i10) {
        return i10 < 1000 ? c.k.common_unit_kbps : i10 < 1000000 ? c.k.common_unit_mbps : i10 < 1000000000 ? c.k.common_unit_gbps : c.k.common_unit_tbps;
    }

    public static String p(double d10) {
        DecimalFormat decimalFormat = new DecimalFormat("0.#", new DecimalFormatSymbols(Locale.US));
        decimalFormat.setRoundingMode(RoundingMode.DOWN);
        if (d10 < 1024.0d) {
            return decimalFormat.format(d10);
        }
        if (d10 < 1048576.0d) {
            return decimalFormat.format(d10 / 1024.0d);
        }
        if (d10 < 1.073741824E9d) {
            return decimalFormat.format(d10 / 1048576.0d);
        }
        if (d10 < 1.099511627776E12d) {
            return decimalFormat.format(d10 / 1.073741824E9d);
        }
        double d11 = d10 / 1024.0d;
        return d11 < 1.099511627776E12d ? decimalFormat.format(d10 / 1.099511627776E12d) : decimalFormat.format(d11 / 1.099511627776E12d);
    }

    public static String q(double d10) {
        DecimalFormat decimalFormat = new DecimalFormat("0.#", new DecimalFormatSymbols(Locale.US));
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        if (d10 < 1000.0d) {
            return decimalFormat.format(d10);
        }
        if (d10 < 1024000.0d) {
            if (d10 < 1024.0d) {
                d10 = 1024.0d;
            }
            return decimalFormat.format(d10 / 1024.0d);
        } else if (d10 < 1.048576E9d) {
            if (d10 < 1048576.0d) {
                d10 = 1048576.0d;
            }
            return decimalFormat.format(d10 / 1048576.0d);
        } else if (d10 < 1.073741824E12d) {
            if (d10 < 1.073741824E9d) {
                d10 = 1.073741824E9d;
            }
            return decimalFormat.format(d10 / 1.073741824E9d);
        } else {
            double d11 = d10 / 1024.0d;
            if (d11 >= 1.073741824E12d) {
                return decimalFormat.format(d11 / 1.099511627776E12d);
            }
            if (d10 < 1.099511627776E12d) {
                d10 = 1.099511627776E12d;
            }
            return decimalFormat.format(d10 / 1.099511627776E12d);
        }
    }

    public static String r(Context context, String str) {
        return str.replace(context.getString(c.k.common_mb_no_blank, new Object[]{""}), context.getString(c.k.accessibility_mega_byte, new Object[]{MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR})).replace(context.getString(c.k.common_gb_no_blank, new Object[]{""}), context.getString(c.k.accessibility_giga_byte, new Object[]{MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR})).replace(context.getString(c.k.common_tb_no_blank, new Object[]{""}), context.getString(c.k.accessibility_tera_byte, new Object[]{MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR})).replace(context.getString(c.k.common_pb_no_blank, new Object[]{""}), context.getString(c.k.accessibility_peta_byte, new Object[]{MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR})).replace(context.getString(c.k.common_eb_no_blank, new Object[]{""}), context.getString(c.k.accessibility_exa_byte, new Object[]{MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR})).replace(context.getString(c.k.common_kb_no_blank, new Object[]{""}), context.getString(c.k.accessibility_kilo_byte, new Object[]{MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR}));
    }
}
