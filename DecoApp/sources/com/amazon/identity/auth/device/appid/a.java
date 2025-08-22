package com.amazon.identity.auth.device.appid;

import android.content.Context;
import android.content.pm.PackageManager;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.amazon.identity.auth.device.utils.HashAlgorithm;
import com.amazon.identity.auth.device.utils.JWTDecoder;
import com.amazon.identity.auth.device.utils.b;
import com.amazon.identity.auth.device.utils.f;
import com.amazon.identity.auth.device.utils.i;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static final String f17435a = "1";

    /* renamed from: b  reason: collision with root package name */
    private static final String f17436b = "3";

    /* renamed from: c  reason: collision with root package name */
    private static final String f17437c = "com.amazon.identity.auth.device.appid.a";

    /* renamed from: d  reason: collision with root package name */
    private static final String f17438d = "Failed to decode: ";

    /* renamed from: e  reason: collision with root package name */
    private static final char f17439e = ':';

    /* renamed from: f  reason: collision with root package name */
    private static final String f17440f = "Amazon";

    /* renamed from: g  reason: collision with root package name */
    private static final String f17441g = "iss";

    /* renamed from: h  reason: collision with root package name */
    private static final String f17442h = "appsig";

    /* renamed from: i  reason: collision with root package name */
    private static final String f17443i = "appsigSha256";

    /* renamed from: j  reason: collision with root package name */
    private static final String f17444j = "appId";

    /* renamed from: k  reason: collision with root package name */
    private static final String f17445k = "ver";

    /* renamed from: l  reason: collision with root package name */
    private static final String f17446l = "clientId";

    /* renamed from: m  reason: collision with root package name */
    private static final String f17447m = "pkg";

    /* renamed from: n  reason: collision with root package name */
    private static final String f17448n = "scopes";

    /* renamed from: o  reason: collision with root package name */
    private static final String f17449o = "perm";

    /* renamed from: p  reason: collision with root package name */
    private static final String f17450p = "appFamilyId";

    /* renamed from: q  reason: collision with root package name */
    private static final String f17451q = "appVariantId";

    /* renamed from: r  reason: collision with root package name */
    public static final String f17452r = "endpoints";

    /* renamed from: s  reason: collision with root package name */
    public static final String f17453s = "authz";

    /* renamed from: t  reason: collision with root package name */
    public static final String f17454t = "tokenExchange";

    /* renamed from: u  reason: collision with root package name */
    private static final String f17455u = "https";

    private a() throws Exception {
        throw new Exception("This class is not instantiable!");
    }

    public static AppInfo a(String str, String str2, Context context) {
        return b(str, str2, true, context);
    }

    static AppInfo b(String str, String str2, boolean z10, Context context) {
        StringBuilder sb2;
        String str3;
        String str4 = f17437c;
        com.amazon.identity.auth.map.device.utils.a.l(str4, "Begin decoding API Key for packageName=", str);
        JSONObject a10 = new JWTDecoder().a(str2);
        com.amazon.identity.auth.map.device.utils.a.l(str4, i.f17976g, "payload=" + a10);
        if (a10 == null) {
            com.amazon.identity.auth.map.device.utils.a.q(str4, "Unable to decode APIKey for pkg=" + str);
            return null;
        }
        if (z10) {
            try {
                d(str, a10, context);
            } catch (SecurityException e10) {
                e = e10;
                str3 = f17437c;
                sb2 = new StringBuilder();
                sb2.append(f17438d);
                sb2.append(e.getMessage());
                com.amazon.identity.auth.map.device.utils.a.q(str3, sb2.toString());
                String str5 = f17437c;
                com.amazon.identity.auth.map.device.utils.a.q(str5, "Unable to decode APIKey for pkg=" + str);
                return null;
            } catch (PackageManager.NameNotFoundException e11) {
                e = e11;
                str3 = f17437c;
                sb2 = new StringBuilder();
                sb2.append(f17438d);
                sb2.append(e.getMessage());
                com.amazon.identity.auth.map.device.utils.a.q(str3, sb2.toString());
                String str52 = f17437c;
                com.amazon.identity.auth.map.device.utils.a.q(str52, "Unable to decode APIKey for pkg=" + str);
                return null;
            } catch (CertificateException e12) {
                e = e12;
                str3 = f17437c;
                sb2 = new StringBuilder();
                sb2.append(f17438d);
                sb2.append(e.getMessage());
                com.amazon.identity.auth.map.device.utils.a.q(str3, sb2.toString());
                String str522 = f17437c;
                com.amazon.identity.auth.map.device.utils.a.q(str522, "Unable to decode APIKey for pkg=" + str);
                return null;
            } catch (NoSuchAlgorithmException e13) {
                e = e13;
                str3 = f17437c;
                sb2 = new StringBuilder();
                sb2.append(f17438d);
                sb2.append(e.getMessage());
                com.amazon.identity.auth.map.device.utils.a.q(str3, sb2.toString());
                String str5222 = f17437c;
                com.amazon.identity.auth.map.device.utils.a.q(str5222, "Unable to decode APIKey for pkg=" + str);
                return null;
            } catch (JSONException e14) {
                e = e14;
                str3 = f17437c;
                sb2 = new StringBuilder();
                sb2.append(f17438d);
                sb2.append(e.getMessage());
                com.amazon.identity.auth.map.device.utils.a.q(str3, sb2.toString());
                String str52222 = f17437c;
                com.amazon.identity.auth.map.device.utils.a.q(str52222, "Unable to decode APIKey for pkg=" + str);
                return null;
            } catch (IOException e15) {
                e = e15;
                str3 = f17437c;
                sb2 = new StringBuilder();
                sb2.append(f17438d);
                sb2.append(e.getMessage());
                com.amazon.identity.auth.map.device.utils.a.q(str3, sb2.toString());
                String str522222 = f17437c;
                com.amazon.identity.auth.map.device.utils.a.q(str522222, "Unable to decode APIKey for pkg=" + str);
                return null;
            } catch (AuthError e16) {
                e = e16;
                str3 = f17437c;
                sb2 = new StringBuilder();
                sb2.append(f17438d);
                sb2.append(e.getMessage());
                com.amazon.identity.auth.map.device.utils.a.q(str3, sb2.toString());
                String str5222222 = f17437c;
                com.amazon.identity.auth.map.device.utils.a.q(str5222222, "Unable to decode APIKey for pkg=" + str);
                return null;
            }
        }
        return c(a10);
    }

    public static AppInfo c(JSONObject jSONObject) throws JSONException, AuthError {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        JSONObject jSONObject2;
        String string = jSONObject.getString(f17445k);
        if (string.equals("1")) {
            str2 = jSONObject.getString(f17444j);
            str = str2;
        } else {
            str2 = jSONObject.getString(f17450p);
            str = jSONObject.getString(f17451q);
        }
        if (string.equals("3")) {
            try {
                jSONObject2 = jSONObject.getJSONObject(f17452r);
            } catch (JSONException unused) {
                com.amazon.identity.auth.map.device.utils.a.q(f17437c, "APIKey does not contain endpoints object");
                jSONObject2 = null;
            }
            if (jSONObject2 != null) {
                String string2 = jSONObject2.getString(f17453s);
                String string3 = jSONObject2.getString(f17454t);
                if (string2 != null && !string2.startsWith("https")) {
                    throw new AuthError("Authorization Host in APIKey is invalid", AuthError.ERROR_TYPE.ERROR_BAD_PARAM);
                } else if (string3 == null || string3.startsWith("https")) {
                    str3 = string3;
                    str4 = string2;
                    String string4 = jSONObject.getString(f17447m);
                    String[] a10 = b.a(jSONObject, f17448n);
                    str5 = jSONObject.getString("clientId");
                    return new AppInfo(str2, str, string4, a10, b.a(jSONObject, f17449o), str5, str4, str3, jSONObject);
                } else {
                    throw new AuthError("Exchange Host in APIKey is invalid", AuthError.ERROR_TYPE.ERROR_BAD_PARAM);
                }
            }
        }
        str4 = null;
        str3 = null;
        String string42 = jSONObject.getString(f17447m);
        String[] a102 = b.a(jSONObject, f17448n);
        try {
            str5 = jSONObject.getString("clientId");
        } catch (JSONException unused2) {
            com.amazon.identity.auth.map.device.utils.a.q(f17437c, "APIKey does not contain a client id");
            str5 = null;
        }
        return new AppInfo(str2, str, string42, a102, b.a(jSONObject, f17449o), str5, str4, str3, jSONObject);
    }

    private static void d(String str, JSONObject jSONObject, Context context) throws SecurityException, JSONException, PackageManager.NameNotFoundException, CertificateException, NoSuchAlgorithmException, IOException {
        String str2 = f17437c;
        com.amazon.identity.auth.map.device.utils.a.l(str2, "verifyPayload for packageName=", str);
        if (!jSONObject.getString(f17441g).equals(f17440f)) {
            throw new SecurityException("Decoding fails: issuer (" + jSONObject.getString(f17441g) + ") is not = " + f17440f + " pkg=" + str);
        } else if (str == null || str.equals(jSONObject.getString(f17447m))) {
            if (jSONObject.has(f17442h)) {
                String string = jSONObject.getString(f17442h);
                com.amazon.identity.auth.map.device.utils.a.l(str2, "Validating MD5 signature in API key", String.format("pkg = %s and signature %s", new Object[]{str, string}));
                e(string, str, HashAlgorithm.MD5, context);
            }
            if (jSONObject.has(f17443i)) {
                String string2 = jSONObject.getString(f17443i);
                com.amazon.identity.auth.map.device.utils.a.l(str2, "Validating SHA256 signature in API key", String.format("pkg = %s and signature %s", new Object[]{str, string2}));
                e(string2, str, HashAlgorithm.SHA_256, context);
            }
        } else {
            throw new SecurityException("Decoding fails: package names don't match! - " + str + " != " + jSONObject.getString(f17447m));
        }
    }

    private static void e(String str, String str2, HashAlgorithm hashAlgorithm, Context context) {
        if (str != null) {
            String replace = str.replace(":", "");
            List<String> a10 = f.a(str2, hashAlgorithm, context);
            String str3 = f17437c;
            com.amazon.identity.auth.map.device.utils.a.g(str3, "Number of signatures = " + a10.size());
            com.amazon.identity.auth.map.device.utils.a.l(str3, "Fingerprint checking", a10.toString());
            if (!a10.contains(replace.toLowerCase(Locale.US))) {
                throw new SecurityException("Decoding failed: certificate fingerprint can't be verified! pkg=" + str2);
            }
            return;
        }
        String str4 = f17437c;
        com.amazon.identity.auth.map.device.utils.a.a(str4, "App Signature is null. pkg=" + str2);
        throw new SecurityException("Decoding failed: certificate fingerprint can't be verified! pkg=" + str2);
    }
}
