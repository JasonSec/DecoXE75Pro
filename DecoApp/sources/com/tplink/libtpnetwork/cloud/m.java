package com.tplink.libtpnetwork.cloud;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import td.a;

public class m {

    /* renamed from: a  reason: collision with root package name */
    private static final String f56078a = "m";

    /* renamed from: b  reason: collision with root package name */
    private static final String f56079b = "en_US";

    /* renamed from: c  reason: collision with root package name */
    private static final String f56080c = "pt_PT";

    /* renamed from: d  reason: collision with root package name */
    private static final String f56081d = "es_ES";

    /* renamed from: e  reason: collision with root package name */
    private static final String f56082e = "es_MX";

    /* renamed from: f  reason: collision with root package name */
    private static final String f56083f = "he_IL";

    /* renamed from: g  reason: collision with root package name */
    private static final List<String> f56084g = Arrays.asList(new String[]{f56079b, "bg_BG", "pl_PL", "da_DK", "de_DE", "ru_RU", "fr_FR", "zh_TW", "fi_FI", "ko_KR", "nl_NL", "cs_CZ", "ro_RO", "nb_NO", "pt_BR", f56080c, "ja_JP", "sv_SE", "sk_SK", "th_TH", "tr_TR", "uk_UA", f56082e, f56081d, "it_IT", "vi_VN", "hu_HU", "el_GR", "ms_MY", f56083f, "ar_SA"});

    /* renamed from: h  reason: collision with root package name */
    private static final List<String> f56085h = Arrays.asList(new String[]{"AR", "BO", "CL", "CO", "CR", "DO", "EC", "SV", "GT", "HN", "MX", "NI", "PA", "PY", "PE", "PR", "UY", "VE", "US"});

    public static String a(Locale locale) {
        String str = f56079b;
        if (locale == null) {
            return str;
        }
        String country = locale.getCountry();
        String language = locale.getLanguage();
        String str2 = language + "_" + country;
        a.e(f56078a, "matchCloudEmailLocale, formatLocale = " + str2);
        List<String> list = f56084g;
        int indexOf = list.indexOf(str2);
        if (indexOf >= 0 && indexOf < list.size()) {
            str = list.get(indexOf);
        } else if (language != null) {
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
                            str = f56083f;
                            break;
                        }
                    } else {
                        str = (country == null || !f56085h.contains(country.toUpperCase())) ? f56081d : f56082e;
                    }
                } else {
                    str = f56080c;
                    break;
                }
            }
        }
        a.e(f56078a, "matchCloudEmailLocale, after match, targetLocale = " + str);
        return str;
    }
}
