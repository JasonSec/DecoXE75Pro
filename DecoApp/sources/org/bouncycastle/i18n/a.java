package org.bouncycastle.i18n;

import java.io.UnsupportedEncodingException;
import java.util.Locale;
import java.util.TimeZone;

public class a extends d {

    /* renamed from: k  reason: collision with root package name */
    public static final String f16330k = "summary";

    /* renamed from: l  reason: collision with root package name */
    public static final String f16331l = "details";

    public a(String str, String str2) throws NullPointerException {
        super(str, str2);
    }

    public a(String str, String str2, String str3) throws NullPointerException, UnsupportedEncodingException {
        super(str, str2, str3);
    }

    public a(String str, String str2, String str3, Object[] objArr) throws NullPointerException, UnsupportedEncodingException {
        super(str, str2, str3, objArr);
    }

    public a(String str, String str2, Object[] objArr) throws NullPointerException {
        super(str, str2, objArr);
    }

    public String r(Locale locale) throws MissingEntryException {
        return e(f16331l, locale, TimeZone.getDefault());
    }

    public String s(Locale locale, TimeZone timeZone) throws MissingEntryException {
        return e(f16331l, locale, timeZone);
    }

    public String t(Locale locale) throws MissingEntryException {
        return e(f16330k, locale, TimeZone.getDefault());
    }

    public String u(Locale locale, TimeZone timeZone) throws MissingEntryException {
        return e(f16330k, locale, timeZone);
    }
}
