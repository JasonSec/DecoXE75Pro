package com.amazon.identity.auth.map.device.token;

import android.content.Context;
import android.text.TextUtils;
import android.text.format.Time;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import com.amazon.identity.auth.device.AuthError;
import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.TimeZone;

public class MAPCookie implements b, Serializable {
    private static final String COOKIE_ATTRIBUTE_SEPERATOR = ";";
    public static final String COOKIE_DATE_FORMAT = "dd MMM yyyy kk:mm:ss z";
    private static final String COOKIE_NAME_VALUE_SEPERATOR = "=";
    private static final String DOMAIN_PREFIX = "www";
    private static final String DOT = ".";
    private static final String EMPTY_COOKIE = "";
    private static final String GMT = "GMT";
    public static final String KEY_COMMENT = "Comment";
    public static final String KEY_COMMENT_URL = "CommentUrl";
    public static final String KEY_DIRECTED_ID = "DirectedId";
    public static final String KEY_DOMAIN = "Domain";
    public static final String KEY_EXPIRES = "Expires";
    public static final String KEY_HTTP_ONLY = "HttpOnly";
    public static final String KEY_NAME = "Name";
    public static final String KEY_PATH = "Path";
    public static final String KEY_PERSISTANT = "Persistant";
    public static final String KEY_SECURE = "Secure";
    public static final String KEY_VALUE = "Value";
    public static final String KEY_VERSION = "Version";
    private static final String LOG_TAG = "com.amazon.identity.auth.map.device.token.MAPCookie";
    public static final int NO_VERSION = -1;
    private static final long serialVersionUID = 551200964665L;
    private final Map<String, String> _cookieData;
    private final transient Time _localCreationTimestamp = new Time();
    private int[] _ports;

    private class a {

        /* renamed from: b  reason: collision with root package name */
        private static final String f18081b = "; expires=";

        /* renamed from: c  reason: collision with root package name */
        private static final String f18082c = "; httponly";

        /* renamed from: d  reason: collision with root package name */
        private static final String f18083d = "; secure";

        /* renamed from: e  reason: collision with root package name */
        private static final String f18084e = "; domain=";

        /* renamed from: f  reason: collision with root package name */
        private static final String f18085f = "; path=/";

        private a() {
        }
    }

    public MAPCookie(String str, String str2, String str3, String str4, boolean z10) {
        HashMap hashMap = new HashMap();
        this._cookieData = hashMap;
        hashMap.put(KEY_NAME, str);
        hashMap.put(KEY_VALUE, str2);
        hashMap.put("DirectedId", str4);
        hashMap.put("Domain", str3);
        setSecure(z10);
        logCookie();
    }

    public MAPCookie(Map<String, String> map) throws AuthError {
        this._cookieData = map;
        logCookie();
    }

    public static void clearCookieInCookieManager(Context context, MAPCookie mAPCookie, String str, String str2) throws AuthError {
        CookieSyncManager cookieSyncManager;
        try {
            cookieSyncManager = CookieSyncManager.getInstance();
        } catch (IllegalStateException unused) {
            com.amazon.identity.auth.map.device.utils.a.g(LOG_TAG, "CookieSyncManager not yet created... creating");
            CookieSyncManager.createInstance(context);
            cookieSyncManager = CookieSyncManager.getInstance();
        }
        CookieManager instance = CookieManager.getInstance();
        instance.setAcceptCookie(true);
        cookieSyncManager.sync();
        instance.setCookie(str, getClearSetCookieHeader(mAPCookie));
        cookieSyncManager.sync();
    }

    public static String[] extractCookieStringArray(List<MAPCookie> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (MAPCookie setCookieHeader : list) {
            arrayList.add(getSetCookieHeader(setCookieHeader));
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static String formatDate(Date date) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(COOKIE_DATE_FORMAT, Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone(GMT));
        return simpleDateFormat.format(date);
    }

    private static final String getClearSetCookieHeader(MAPCookie mAPCookie) {
        StringBuilder sb2 = new StringBuilder(mAPCookie.getName().trim());
        sb2.append(COOKIE_NAME_VALUE_SEPERATOR);
        sb2.append("");
        sb2.append("; path=/");
        sb2.append("; domain=" + mAPCookie.getDomain().trim());
        if (mAPCookie.isSecure()) {
            sb2.append("; secure");
        }
        Date expiryDate = mAPCookie.getExpiryDate();
        if (expiryDate != null) {
            sb2.append("; expires=");
            if (expiryDate.before(Calendar.getInstance().getTime())) {
                String str = LOG_TAG;
                com.amazon.identity.auth.map.device.utils.a.g(str, "Cookie " + mAPCookie.getName() + " expired : " + expiryDate);
            }
            sb2.append(formatDate(expiryDate));
        }
        return sb2.toString();
    }

    private static Date getCookieExpireDate(String str) throws ParseException {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(COOKIE_DATE_FORMAT, Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone(GMT));
        return simpleDateFormat.parse(str);
    }

    public static List<MAPCookie> getCookiesFromCookieManager(Context context, String str, String str2) throws AuthError {
        String cookiesStringFromCookieManager = getCookiesStringFromCookieManager(context, str);
        String str3 = LOG_TAG;
        com.amazon.identity.auth.map.device.utils.a.l(str3, "Extracting cookie list for domain=" + str, "directedId=" + str2);
        ArrayList arrayList = new ArrayList();
        if (cookiesStringFromCookieManager != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(cookiesStringFromCookieManager, COOKIE_ATTRIBUTE_SEPERATOR);
            while (stringTokenizer.hasMoreTokens()) {
                StringTokenizer stringTokenizer2 = new StringTokenizer(stringTokenizer.nextToken().trim(), COOKIE_NAME_VALUE_SEPERATOR);
                if (stringTokenizer2.hasMoreTokens()) {
                    arrayList.add(new MAPCookie(stringTokenizer2.nextToken(), stringTokenizer2.hasMoreTokens() ? stringTokenizer2.nextToken() : "", str, str2, false));
                }
            }
        } else {
            com.amazon.identity.auth.map.device.utils.a.g(str3, "No cookies in Cookie manager for " + str);
        }
        return arrayList;
    }

    public static String getCookiesStringFromCookieManager(Context context, String str) {
        CookieSyncManager cookieSyncManager;
        try {
            cookieSyncManager = CookieSyncManager.getInstance();
        } catch (IllegalStateException unused) {
            com.amazon.identity.auth.map.device.utils.a.g(LOG_TAG, "CookieSyncManager not yet created... creating");
            CookieSyncManager.createInstance(context);
            cookieSyncManager = CookieSyncManager.getInstance();
        }
        CookieManager instance = CookieManager.getInstance();
        instance.setAcceptCookie(true);
        cookieSyncManager.sync();
        if (str.startsWith(".")) {
            str = DOMAIN_PREFIX + str;
        }
        String cookie = instance.getCookie(str);
        com.amazon.identity.auth.map.device.utils.a.g(LOG_TAG, "Extracting cookies from CookieManager for domain=" + str);
        return cookie;
    }

    public static final String getSetCookieHeader(MAPCookie mAPCookie) {
        StringBuilder sb2 = new StringBuilder(mAPCookie.getName().trim());
        sb2.append(COOKIE_NAME_VALUE_SEPERATOR);
        sb2.append(mAPCookie.getValue().trim());
        sb2.append("; path=/");
        sb2.append("; domain=" + mAPCookie.getDomain().trim());
        if (mAPCookie.isSecure()) {
            sb2.append("; secure");
        }
        Date expiryDate = mAPCookie.getExpiryDate();
        if (expiryDate != null) {
            sb2.append("; expires=");
            if (expiryDate.before(Calendar.getInstance().getTime())) {
                String str = LOG_TAG;
                com.amazon.identity.auth.map.device.utils.a.g(str, "Cookie " + mAPCookie.getName() + " expired : " + expiryDate);
            }
            sb2.append(formatDate(expiryDate));
        }
        return sb2.toString();
    }

    private void logCookie() {
        com.amazon.identity.auth.map.device.utils.a.l(LOG_TAG, "Creating Cookie from data. name=" + getName(), "domain:" + getDomain() + " directedId:" + getDirectedId() + " cookie:" + getValue());
    }

    public String getAttribute(String str) {
        return this._cookieData.get(str);
    }

    public String getComment() {
        return getAttribute(KEY_COMMENT);
    }

    public String getCommentURL() {
        return getAttribute(KEY_COMMENT_URL);
    }

    public Map<String, String> getData() {
        return this._cookieData;
    }

    public String getDirectedId() {
        return getAttribute("DirectedId");
    }

    public String getDomain() {
        return getAttribute("Domain");
    }

    public Date getExpiryDate() {
        String attribute = getAttribute("Expires");
        if (attribute != null) {
            try {
                return getCookieExpireDate(attribute);
            } catch (ParseException e10) {
                com.amazon.identity.auth.map.device.utils.a.d(LOG_TAG, "Date parse error on MAP Cookie", e10);
            }
        }
        return null;
    }

    public Time getLocalTimestamp() {
        return this._localCreationTimestamp;
    }

    public String getName() {
        return getAttribute(KEY_NAME);
    }

    public String getPath() {
        return getAttribute("Path");
    }

    public int[] getPorts() {
        return this._ports;
    }

    public String getType() {
        return getName();
    }

    public String getValue() {
        return getAttribute(KEY_VALUE);
    }

    public int getVersion() {
        if (TextUtils.isEmpty(getAttribute(KEY_VERSION))) {
            return -1;
        }
        return Integer.parseInt(getAttribute(KEY_VERSION));
    }

    public boolean hasExpired() {
        return isExpired(Calendar.getInstance().getTime());
    }

    public boolean isExpired(Date date) {
        if (getExpiryDate() == null) {
            return false;
        }
        if (date == null) {
            date = Calendar.getInstance().getTime();
        }
        return getExpiryDate().before(date);
    }

    public boolean isHttpOnly() {
        String attribute = getAttribute(KEY_HTTP_ONLY);
        if (TextUtils.isEmpty(attribute)) {
            return false;
        }
        return Boolean.parseBoolean(attribute);
    }

    public boolean isPersistent() {
        return Boolean.parseBoolean(getAttribute(KEY_PERSISTANT));
    }

    public boolean isSecure() {
        return Boolean.parseBoolean(getAttribute("Secure"));
    }

    public String setAttribute(String str, String str2) {
        return this._cookieData.put(str, str2);
    }

    public void setExpiryDate(String str) {
        setAttribute("Expires", str);
    }

    public void setHttpOnly(boolean z10) {
        this._cookieData.put(KEY_HTTP_ONLY, Boolean.toString(z10));
    }

    public void setPath(String str) {
        setAttribute("Path", str);
    }

    public void setPorts(int[] iArr) {
        int[] iArr2 = new int[iArr.length];
        this._ports = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
    }

    /* access modifiers changed from: protected */
    public void setSecure(boolean z10) {
        setAttribute("Secure", Boolean.toString(z10));
    }
}
