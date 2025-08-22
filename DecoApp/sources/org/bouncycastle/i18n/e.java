package org.bouncycastle.i18n;

import java.io.UnsupportedEncodingException;
import java.util.Locale;
import java.util.TimeZone;

public class e extends c {

    /* renamed from: i  reason: collision with root package name */
    public static final String f16351i = "text";

    public e(String str, String str2) throws NullPointerException {
        super(str, str2);
    }

    public e(String str, String str2, String str3) throws NullPointerException, UnsupportedEncodingException {
        super(str, str2, str3);
    }

    public e(String str, String str2, String str3, Object[] objArr) throws NullPointerException, UnsupportedEncodingException {
        super(str, str2, str3, objArr);
    }

    public e(String str, String str2, Object[] objArr) throws NullPointerException {
        super(str, str2, objArr);
    }

    public String n(Locale locale) throws MissingEntryException {
        return e(f16351i, locale, TimeZone.getDefault());
    }

    public String o(Locale locale, TimeZone timeZone) throws MissingEntryException {
        return e(f16351i, locale, timeZone);
    }
}
