package com.amazon.identity.auth.device.utils;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.amazon.identity.auth.device.dataobject.c;
import com.amazon.identity.auth.device.datastore.h;
import com.amazon.identity.auth.map.device.utils.a;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public final class MAPUtils {

    /* renamed from: a  reason: collision with root package name */
    private static final String f17952a = ".amazon.";

    /* renamed from: b  reason: collision with root package name */
    private static final String f17953b = "http";

    /* renamed from: c  reason: collision with root package name */
    private static final String f17954c = "/ap/";

    /* renamed from: d  reason: collision with root package name */
    private static final String f17955d = "/gp/yourstore/home";

    /* renamed from: e  reason: collision with root package name */
    private static final String f17956e = "/ap/forgotpassword";

    /* renamed from: f  reason: collision with root package name */
    private static final String f17957f = "com.amazon.identity.auth.device.utils.MAPUtils";

    /* renamed from: g  reason: collision with root package name */
    private static SQLiteDatabase f17958g;

    private enum SCOPE_MODIFIER {
        LOCAL,
        REMOTE,
        ALL
    }

    private MAPUtils() throws Exception {
        throw new Exception("This class is not instantiable!");
    }

    public static boolean a(AppInfo appInfo, String[] strArr) {
        return d(appInfo, strArr, SCOPE_MODIFIER.LOCAL);
    }

    public static boolean b(AppInfo appInfo, String[] strArr) {
        return d(appInfo, strArr, SCOPE_MODIFIER.REMOTE);
    }

    public static boolean c(AppInfo appInfo, String[] strArr) {
        return d(appInfo, strArr, SCOPE_MODIFIER.ALL);
    }

    private static boolean d(AppInfo appInfo, String[] strArr, SCOPE_MODIFIER scope_modifier) {
        String str = f17957f;
        a.g(str, "areScopesValid : modifier=" + scope_modifier.name() + " scopes=" + Arrays.toString(strArr));
        if (strArr == null || strArr.length == 0) {
            a.q(str, "Scopes are invalid: array is either null or empty");
            return false;
        } else if (appInfo == null || appInfo.t() == null) {
            a.q(str, "Scopes are invalid: either appInfo is null or allowedScopes is null");
            return false;
        } else {
            HashSet hashSet = new HashSet(Arrays.asList(appInfo.t()));
            a.g(str, "allowedScopeSet : " + hashSet);
            int length = strArr.length;
            int i10 = 0;
            while (i10 < length) {
                String str2 = strArr[i10];
                if (str2 == null || !hashSet.contains(str2)) {
                    String str3 = f17957f;
                    a.q(str3, "Invalid scope: " + str2 + " (it's either null or not part of the allowed set)");
                    return false;
                } else if (scope_modifier != SCOPE_MODIFIER.REMOTE || !c.f(str2)) {
                    if (scope_modifier == SCOPE_MODIFIER.LOCAL && !c.f(str2)) {
                        String str4 = f17957f;
                        a.q(str4, "Invalid scope: " + str2 + " is remote!");
                    }
                    i10++;
                } else {
                    String str5 = f17957f;
                    a.q(str5, "Invalid scope: " + str2 + " is local!");
                    return false;
                }
            }
            return true;
        }
    }

    public static boolean e(String[] strArr, String str) {
        if (strArr == null) {
            return false;
        }
        for (String equals : strArr) {
            if (equals.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static SQLiteDatabase f(Context context) {
        try {
            String str = f17957f;
            a.a(str, "deleteDatabase so we can create it from scratch");
            boolean deleteDatabase = context.deleteDatabase(h.f17749l);
            a.a(str, "deleteDatabase was successful : " + deleteDatabase);
        } catch (SQLiteException e10) {
            String str2 = f17957f;
            a.a(str2, "deleteDatabase exception: " + e10.getMessage());
        }
        return f17958g;
    }

    public static String g(Context context) {
        ApplicationInfo applicationInfo;
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        try {
            applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException unused) {
            applicationInfo = null;
        }
        return (String) (applicationInfo != null ? packageManager.getApplicationLabel(applicationInfo) : context.getPackageName());
    }

    public static String h() {
        return "some-device-id";
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(4:5|6|7|8) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0013 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static synchronized android.database.sqlite.SQLiteDatabase i(android.content.Context r2) {
        /*
            java.lang.Class<com.amazon.identity.auth.device.utils.MAPUtils> r0 = com.amazon.identity.auth.device.utils.MAPUtils.class
            monitor-enter(r0)
            android.database.sqlite.SQLiteDatabase r1 = f17958g     // Catch:{ all -> 0x0025 }
            if (r1 != 0) goto L_0x0021
            com.amazon.identity.auth.device.datastore.h r1 = new com.amazon.identity.auth.device.datastore.h     // Catch:{ SQLiteException -> 0x0013 }
            r1.<init>(r2)     // Catch:{ SQLiteException -> 0x0013 }
            android.database.sqlite.SQLiteDatabase r1 = r1.getWritableDatabase()     // Catch:{ SQLiteException -> 0x0013 }
            f17958g = r1     // Catch:{ SQLiteException -> 0x0013 }
            goto L_0x0021
        L_0x0013:
            f(r2)     // Catch:{ all -> 0x0025 }
            com.amazon.identity.auth.device.datastore.h r1 = new com.amazon.identity.auth.device.datastore.h     // Catch:{ all -> 0x0025 }
            r1.<init>(r2)     // Catch:{ all -> 0x0025 }
            android.database.sqlite.SQLiteDatabase r2 = r1.getWritableDatabase()     // Catch:{ all -> 0x0025 }
            f17958g = r2     // Catch:{ all -> 0x0025 }
        L_0x0021:
            android.database.sqlite.SQLiteDatabase r2 = f17958g     // Catch:{ all -> 0x0025 }
            monitor-exit(r0)
            return r2
        L_0x0025:
            r2 = move-exception
            monitor-exit(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazon.identity.auth.device.utils.MAPUtils.i(android.content.Context):android.database.sqlite.SQLiteDatabase");
    }

    public static Set<String> j(String[] strArr, String[] strArr2) {
        if (strArr == null) {
            return new HashSet();
        }
        if (strArr2 == null) {
            return new HashSet(Arrays.asList(strArr));
        }
        HashSet hashSet = new HashSet(Arrays.asList(strArr));
        hashSet.removeAll(Arrays.asList(strArr2));
        return hashSet;
    }

    public static String k(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e10) {
            String str = f17957f;
            a.q(str, "Unable to get verison info from app" + e10.getMessage());
            return "N/A";
        }
    }

    public static boolean l(String str) {
        if (str == null) {
            a.g(f17957f, "URL is null");
            return false;
        }
        try {
            URL url = new URL(str);
            String protocol = url.getProtocol();
            if (!TextUtils.isEmpty(protocol) && protocol.contains("http")) {
                String host = url.getHost();
                if (!TextUtils.isEmpty(host) && host.contains(f17952a)) {
                    String path = url.getPath();
                    boolean isEmpty = TextUtils.isEmpty(path);
                    boolean startsWith = path.startsWith(f17954c);
                    boolean equals = path.equals(f17955d);
                    boolean equals2 = path.equals(f17956e);
                    String str2 = f17957f;
                    a.a(str2, " isEmpty=" + isEmpty + "startsWithAP=" + startsWith + "equalsGP=" + equals + "equalsForgotPassword=" + equals2);
                    return !isEmpty && ((startsWith && !equals2) || equals);
                }
            }
        } catch (MalformedURLException unused) {
            String str3 = f17957f;
            a.l(str3, "MalformedURLException", " url=" + str);
            return false;
        }
    }

    public static void m() {
        f17958g = null;
    }

    public static String n(String[] strArr, String str) {
        if (strArr == null || strArr.length <= 0) {
            return null;
        }
        int i10 = 0;
        String str2 = "";
        while (i10 < strArr.length) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str2);
            sb2.append(strArr[i10].trim());
            sb2.append(i10 == strArr.length + -1 ? "" : str);
            str2 = sb2.toString();
            i10++;
        }
        return str2;
    }

    public static String o(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b10 : bArr) {
            String hexString = Integer.toHexString(b10 & 255);
            if (hexString.length() == 1) {
                stringBuffer.append("0");
            }
            stringBuffer.append(hexString);
        }
        return stringBuffer.toString();
    }

    public static String[] p(String str, String str2) {
        if (str == null || str.trim().length() <= 0) {
            return null;
        }
        String trim = str.trim();
        return trim.split("[" + str2 + "]");
    }
}
