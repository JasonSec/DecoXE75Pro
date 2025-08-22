package ob;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import td.a;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private static final String f49655a = "c";

    /* renamed from: b  reason: collision with root package name */
    private static final String f49656b = "en_US";

    /* renamed from: c  reason: collision with root package name */
    private static final String f49657c = "pt_PT";

    /* renamed from: d  reason: collision with root package name */
    private static final String f49658d = "es_ES";

    /* renamed from: e  reason: collision with root package name */
    private static final String f49659e = "es_MX";

    /* renamed from: f  reason: collision with root package name */
    private static final String f49660f = "he_IL";

    /* renamed from: g  reason: collision with root package name */
    private static final List<String> f49661g = Arrays.asList(new String[]{f49656b, "bg_BG", "pl_PL", "da_DK", "de_DE", "ru_RU", "fr_FR", "zh_TW", "fi_FI", "ko_KR", "nl_NL", "cs_CZ", "ro_RO", "nb_NO", "pt_BR", f49657c, "ja_JP", "sv_SE", "sk_SK", "th_TH", "tr_TR", "uk_UA", f49659e, f49658d, "it_IT", "vi_VN", "hu_HU", "el_GR", "ms_MY", f49660f, "ar_SA"});

    /* renamed from: h  reason: collision with root package name */
    private static final List<String> f49662h = Arrays.asList(new String[]{"AR", "BO", "CL", "CO", "CR", "DO", "EC", "SV", "GT", "HN", "MX", "NI", "PA", "PY", "PE", "PR", "UY", "VE", "US"});

    private c() {
    }

    public static String a(Locale locale) {
        String str = f49656b;
        if (locale == null) {
            return str;
        }
        String country = locale.getCountry();
        String language = locale.getLanguage();
        String str2 = language + "_" + country;
        a.e(f49655a, "matchCloudEmailLocale, formatLocale = " + str2);
        List<String> list = f49661g;
        int indexOf = list.indexOf(str2);
        if (indexOf < 0 || indexOf >= list.size()) {
            Iterator<String> it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                String next = it2.next();
                String substring = next.substring(0, 2);
                if (!"pt".equalsIgnoreCase(language)) {
                    if (!"es".equalsIgnoreCase(language)) {
                        if (!"iw".equalsIgnoreCase(language)) {
                            if (substring.equalsIgnoreCase(language)) {
                                str = next;
                                break;
                            }
                        } else {
                            str = f49660f;
                            break;
                        }
                    } else {
                        str = f49662h.contains(country.toUpperCase()) ? f49659e : f49658d;
                    }
                } else {
                    str = f49657c;
                    break;
                }
            }
        } else {
            str = list.get(indexOf);
        }
        a.e(f49655a, "matchCloudEmailLocale, after match, targetLocale = " + str);
        return str;
    }
}
