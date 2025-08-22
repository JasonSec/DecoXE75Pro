package com.tplink.tpm5.component.more.datasetting;

import android.content.Context;
import com.tplink.tpm5.R;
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

    public static String a(Context context, Double d10) {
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
                    return context.getString(R.string.common_complete_unit_eb, new Object[]{r(d10.doubleValue())});
                case 1:
                    return context.getString(R.string.common_complete_unit_gb, new Object[]{r(d10.doubleValue())});
                case 2:
                    return context.getString(R.string.common_complete_unit_kb, new Object[]{r(d10.doubleValue())});
                case 3:
                    return context.getString(R.string.common_complete_unit_mb, new Object[]{r(d10.doubleValue())});
                case 4:
                    return context.getString(R.string.common_complete_unit_pb, new Object[]{r(d10.doubleValue())});
                case 5:
                    return context.getString(R.string.common_complete_unit_tb, new Object[]{r(d10.doubleValue())});
                default:
                    return context.getString(R.string.common_complete_unit_kb, new Object[]{String.valueOf(0)});
            }
        } else {
            return context.getString(R.string.common_complete_unit_kb, new Object[]{String.valueOf(0)});
        }
    }

    public static String b(double d10) {
        return d10 < 1024.0d ? "KB" : d10 < 1048576.0d ? "MB" : d10 < 1.073741824E9d ? "GB" : d10 < 1.099511627776E12d ? "TB" : d10 / 1024.0d < 1.099511627776E12d ? "PB" : "EB";
    }

    public static String c(double d10) {
        return d10 < 1000.0d ? "KB" : d10 < 1024000.0d ? "MB" : d10 < 1.048576E9d ? "GB" : d10 < 1.073741824E12d ? "TB" : d10 / 1024.0d < 1.073741824E12d ? "PB" : "EB";
    }

    public static String d(Context context, Long l10) {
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
                    return context.getString(R.string.common_eb_no_blank, new Object[]{p((double) l10.longValue())});
                case 1:
                    return context.getString(R.string.common_gb_no_blank, new Object[]{p((double) l10.longValue())});
                case 2:
                    return context.getString(R.string.common_mb_no_blank, new Object[]{p((double) l10.longValue())});
                case 3:
                    return context.getString(R.string.common_pb_no_blank, new Object[]{p((double) l10.longValue())});
                case 4:
                    return context.getString(R.string.common_tb_no_blank, new Object[]{p((double) l10.longValue())});
                default:
                    return context.getString(R.string.common_kb_no_blank, new Object[]{p((double) l10.longValue())});
            }
        } else {
            return context.getString(R.string.common_kb_no_blank, new Object[]{String.valueOf(0)});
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
                    return context.getString(R.string.common_eb_no_blank, new Object[]{q((double) l10.longValue())});
                case 1:
                    return context.getString(R.string.common_gb_no_blank, new Object[]{q((double) l10.longValue())});
                case 2:
                    return context.getString(R.string.common_mb_no_blank, new Object[]{q((double) l10.longValue())});
                case 3:
                    return context.getString(R.string.common_pb_no_blank, new Object[]{q((double) l10.longValue())});
                case 4:
                    return context.getString(R.string.common_tb_no_blank, new Object[]{q((double) l10.longValue())});
                default:
                    return context.getString(R.string.common_kb_no_blank, new Object[]{q((double) l10.longValue())});
            }
        } else {
            return context.getString(R.string.common_kb_no_blank, new Object[]{String.valueOf(0)});
        }
    }

    public static int f(double d10) {
        return d10 < 1000.0d ? R.string.homecare_report_kb_num : d10 < 1024000.0d ? R.string.homecare_report_mb_num : d10 < 1.048576E9d ? R.string.common_unit_gb : d10 < 1.073741824E12d ? R.string.common_unit_tb : d10 / 1024.0d < 1.073741824E12d ? R.string.common_unit_pb : R.string.common_unit_eb;
    }

    public static int g(double d10) {
        return d10 < 1000.0d ? R.string.homecare_report_kb_num : d10 < 1024000.0d ? R.string.homecare_report_mb_num : d10 < 1.048576E9d ? R.string.common_unit_gb : d10 < 1.073741824E12d ? R.string.common_unit_tb : d10 / 1024.0d < 1.073741824E12d ? R.string.common_unit_pb : R.string.common_unit_eb;
    }

    public static String h(Context context, Double d10) {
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
                    return context.getString(R.string.common_unit_eb, new Object[]{r(d10.doubleValue())});
                case 1:
                    return context.getString(R.string.common_unit_gb, new Object[]{r(d10.doubleValue())});
                case 2:
                    return context.getString(R.string.homecare_report_kb_num, new Object[]{r(d10.doubleValue())});
                case 3:
                    return context.getString(R.string.homecare_report_mb_num, new Object[]{r(d10.doubleValue())});
                case 4:
                    return context.getString(R.string.common_unit_pb, new Object[]{r(d10.doubleValue())});
                case 5:
                    return context.getString(R.string.common_unit_tb, new Object[]{r(d10.doubleValue())});
            }
        }
        return context.getString(R.string.homecare_report_kb_num, new Object[]{String.valueOf(0)});
    }

    public static String i(Context context, Double d10) {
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
                    return context.getString(R.string.common_eb_no_blank, new Object[]{r(d10.doubleValue())});
                case 1:
                    return context.getString(R.string.common_gb_no_blank, new Object[]{r(d10.doubleValue())});
                case 2:
                    return context.getString(R.string.common_mb_no_blank, new Object[]{r(d10.doubleValue())});
                case 3:
                    return context.getString(R.string.common_pb_no_blank, new Object[]{r(d10.doubleValue())});
                case 4:
                    return context.getString(R.string.common_tb_no_blank, new Object[]{r(d10.doubleValue())});
                default:
                    return context.getString(R.string.common_kb_no_blank, new Object[]{r(d10.doubleValue())});
            }
        } else {
            return context.getString(R.string.common_kb_no_blank, new Object[]{String.valueOf(0)});
        }
    }

    public static String j(Context context, Long l10) {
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
                    return context.getString(R.string.common_eb_no_blank, new Object[]{r((double) l10.longValue())});
                case 1:
                    return context.getString(R.string.common_gb_no_blank, new Object[]{r((double) l10.longValue())});
                case 2:
                    return context.getString(R.string.common_mb_no_blank, new Object[]{r((double) l10.longValue())});
                case 3:
                    return context.getString(R.string.common_pb_no_blank, new Object[]{r((double) l10.longValue())});
                case 4:
                    return context.getString(R.string.common_tb_no_blank, new Object[]{r((double) l10.longValue())});
                default:
                    return context.getString(R.string.common_kb_no_blank, new Object[]{r((double) l10.longValue())});
            }
        } else {
            return context.getString(R.string.common_kb_no_blank, new Object[]{String.valueOf(0)});
        }
    }

    public static String k(Context context, int i10) {
        if (i10 < 1000) {
            return context.getString(R.string.common_complete_unit_kbps, new Object[]{r((double) i10)});
        } else if (i10 < 1000000) {
            return context.getString(R.string.common_complete_unit_mbps, new Object[]{r((double) i10)});
        } else if (i10 < 1000000000) {
            return context.getString(R.string.common_complete_unit_gbps, new Object[]{r((double) i10)});
        } else {
            return context.getString(R.string.common_complete_unit_tbps, new Object[]{r((double) i10)});
        }
    }

    public static String l(double d10) {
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

    public static int m(long j10) {
        return j10 < 1000 ? R.string.common_unit_kbps_title : j10 < 1000000 ? R.string.common_unit_mbps_title : j10 < 1000000000 ? R.string.common_unit_gbps_title : R.string.common_unit_tbps_title;
    }

    public static String n(double d10) {
        if (d10 == 0.0d) {
            return String.valueOf(0);
        }
        DecimalFormat decimalFormat = new DecimalFormat("0.##", new DecimalFormatSymbols(Locale.US));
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
        double pow = Math.pow(10.0d, (double) ((float) Math.max(0, 2 - ((int) Math.ceil(Math.log10(d10))))));
        return decimalFormat.format(((double) Math.round(d10 * pow)) / pow);
    }

    public static int o(int i10) {
        return i10 < 1000 ? R.string.common_unit_kbps : i10 < 1000000 ? R.string.common_unit_mbps : i10 < 1000000000 ? R.string.common_unit_gbps : R.string.common_unit_tbps;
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
        long j10;
        if (d10 >= 1024.0d) {
            double d11 = 1048576.0d;
            if (d10 < 1048576.0d) {
                d10 /= 1024.0d;
            } else {
                if (d10 >= 1.073741824E9d) {
                    d11 = 1.099511627776E12d;
                    if (d10 < 1.099511627776E12d) {
                        d10 /= 1.073741824E9d;
                    } else {
                        double d12 = d10 / 1024.0d;
                        if (d12 >= 1.099511627776E12d) {
                            j10 = Math.round(d12 / 1.099511627776E12d);
                            return String.valueOf(j10);
                        }
                    }
                }
                d10 /= d11;
            }
        }
        j10 = Math.round(d10);
        return String.valueOf(j10);
    }

    public static String r(double d10) {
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
}
