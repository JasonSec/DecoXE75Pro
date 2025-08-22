package org.bouncycastle.asn1;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

class f3 {

    /* renamed from: a  reason: collision with root package name */
    private static Long f96361a = c(0);

    /* renamed from: b  reason: collision with root package name */
    private static final Map f96362b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    static Locale f96363c = b();

    f3() {
    }

    static Date a(Date date) throws ParseException {
        Locale locale = Locale.getDefault();
        if (locale == null) {
            return date;
        }
        Map map = f96362b;
        synchronized (map) {
            Long l10 = (Long) map.get(locale);
            if (l10 == null) {
                long time = new SimpleDateFormat("yyyyMMddHHmmssz").parse("19700101000000GMT+00:00").getTime();
                l10 = time == 0 ? f96361a : c(time);
                map.put(locale, l10);
            }
            if (l10 == f96361a) {
                return date;
            }
            Date date2 = new Date(date.getTime() - l10.longValue());
            return date2;
        }
    }

    private static Locale b() {
        if ("en".equalsIgnoreCase(Locale.getDefault().getLanguage())) {
            return Locale.getDefault();
        }
        Locale[] availableLocales = Locale.getAvailableLocales();
        for (int i10 = 0; i10 != availableLocales.length; i10++) {
            if ("en".equalsIgnoreCase(availableLocales[i10].getLanguage())) {
                return availableLocales[i10];
            }
        }
        return Locale.getDefault();
    }

    private static Long c(long j10) {
        return Long.valueOf(j10);
    }
}
