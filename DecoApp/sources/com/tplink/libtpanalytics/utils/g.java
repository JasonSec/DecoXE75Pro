package com.tplink.libtpanalytics.utils;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public class g {

    /* renamed from: a  reason: collision with root package name */
    private static final String f55318a = "en_US";

    /* renamed from: b  reason: collision with root package name */
    private static final String f55319b = "pt_PT";

    /* renamed from: c  reason: collision with root package name */
    private static final String f55320c = "es_ES";

    /* renamed from: d  reason: collision with root package name */
    private static final List<String> f55321d = Arrays.asList(new String[]{"ar_SA", "bg_BG", "cs_CZ", "da_DK", "de_DE", "el_GR", f55318a, f55320c, "es_MX", "fi_FI", "fr_FR", "he_IL", "hu_HU", "it_IT", "ja_JP", "ko_KR", "ms_MY", "nb_NO", "nl_NL", "pl_PL", "pt_BR", f55319b, "ro_RO", "ru_RU", "sk_SK", "sv_SE", "th_TH", "tr_TR", "uk_UA", "vi_VN", "zh_TW"});

    /* renamed from: e  reason: collision with root package name */
    private static final List<String> f55322e = Arrays.asList(new String[]{f55318a, "da_DK", "de_DE", "ru_RU", "fr_FR", "zh_TW", "fi_FI", "ko_KR", "nl_NL", "nb_NO", "pt_BR", f55319b, "ja_JP", "sv_SE", f55320c, "it_IT"});

    public static String a(Locale locale) {
        if (locale == null) {
            return f55318a;
        }
        String str = locale.getLanguage() + "_" + locale.getCountry();
        String language = locale.getLanguage();
        List<String> list = f55321d;
        int indexOf = list.indexOf(str);
        if (indexOf >= 0 && indexOf < list.size()) {
            return list.get(indexOf);
        }
        if (language == null) {
            return f55318a;
        }
        for (String next : list) {
            String substring = next.substring(0, 2);
            if ("pt".equalsIgnoreCase(language)) {
                return f55319b;
            }
            if ("es".equalsIgnoreCase(language)) {
                return f55320c;
            }
            if (substring.equalsIgnoreCase(language)) {
                return next;
            }
        }
        return f55318a;
    }
}
