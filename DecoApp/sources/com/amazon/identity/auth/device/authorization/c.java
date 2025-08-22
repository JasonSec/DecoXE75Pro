package com.amazon.identity.auth.device.authorization;

import a2.b;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.authorization.api.AuthzConstants;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.amazon.identity.auth.device.dataobject.RequestedScope;
import com.amazon.identity.auth.device.endpoint.z;
import com.amazon.identity.auth.device.thread.d;
import com.amazon.identity.auth.device.utils.HashAlgorithm;
import com.amazon.identity.auth.device.utils.LWAConstants;
import com.amazon.identity.auth.device.utils.MAPConstants;
import com.amazon.identity.auth.device.utils.f;
import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import com.tplink.tpm5.component.account.cooperation.view.l;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.text.y;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private static final String f17477a = "com.amazon.identity.auth.device.authorization.c";

    /* renamed from: b  reason: collision with root package name */
    private static final String f17478b = "https";

    /* renamed from: c  reason: collision with root package name */
    private static final String f17479c = "&language=";

    /* renamed from: d  reason: collision with root package name */
    public static final String f17480d = "authzParams";

    /* renamed from: e  reason: collision with root package name */
    private static final String f17481e = "400";

    /* renamed from: f  reason: collision with root package name */
    private static final String f17482f = "lwa-android-session-expired-title";

    /* renamed from: g  reason: collision with root package name */
    private static final String f17483g = "lwa-android-session-expired-body";

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Bundle f17484a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Context f17485b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f17486c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ String f17487d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ String f17488e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ z f17489f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ com.amazon.identity.auth.device.appid.c f17490g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ boolean f17491h;

        /* renamed from: i  reason: collision with root package name */
        final /* synthetic */ Bundle f17492i;

        /* renamed from: j  reason: collision with root package name */
        final /* synthetic */ b f17493j;

        a(Bundle bundle, Context context, String str, String str2, String str3, z zVar, com.amazon.identity.auth.device.appid.c cVar, boolean z10, Bundle bundle2, b bVar) {
            this.f17484a = bundle;
            this.f17485b = context;
            this.f17486c = str;
            this.f17487d = str2;
            this.f17488e = str3;
            this.f17489f = zVar;
            this.f17490g = cVar;
            this.f17491h = z10;
            this.f17492i = bundle2;
            this.f17493j = bVar;
        }

        public void run() {
            Bundle bundle = this.f17484a;
            if (bundle != null) {
                c.this.s(this.f17485b, this.f17486c, this.f17487d, this.f17488e, this.f17489f, this.f17490g, bundle, this.f17491h, this.f17492i, this.f17493j);
            } else {
                this.f17493j.b(new AuthError("Response bundle from Authorization was null", AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE));
            }
        }
    }

    private static String d(Context context, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("package", str);
            for (HashAlgorithm hashAlgorithm : HashAlgorithm.values()) {
                jSONObject.put(hashAlgorithm.getAlgorithmName(), new JSONArray(f.a(str, hashAlgorithm, context)));
            }
            return Base64.encodeToString(jSONObject.toString().getBytes(), 0);
        } catch (JSONException e10) {
            com.amazon.identity.auth.map.device.utils.a.d(f17477a, "Encountered exception while generating app identifier blob", e10);
            return null;
        }
    }

    public static String[] e(Context context, String[] strArr, List<RequestedScope> list) {
        List asList = Arrays.asList(strArr);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(asList);
        if (list != null) {
            for (RequestedScope E : list) {
                String E2 = E.E();
                if (!arrayList.contains(E2)) {
                    arrayList.add(E2);
                }
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static String f(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(f17480d);
        StringBuffer stringBuffer = new StringBuffer("");
        if (bundle2 != null) {
            for (String next : bundle2.keySet()) {
                stringBuffer.append(y.f92897d);
                stringBuffer.append(q(next, bundle2.getString(next)));
            }
        }
        return stringBuffer.toString();
    }

    private static String g() {
        return "/ap/oa";
    }

    private static String h() {
        return "/ap/oacerror";
    }

    private static String i() {
        return "?" + q("errorCode", f17481e) + l.f58374u + q("title", f17482f) + l.f58374u + q("message", f17483g) + l.f58374u + q("applicationName", "");
    }

    private static String j(Bundle bundle) {
        if (bundle == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it2 = bundle.keySet().iterator();
        while (true) {
            boolean z10 = true;
            if (!it2.hasNext()) {
                break;
            }
            String next = it2.next();
            String string = bundle.getString(next);
            AuthzConstants.BUNDLE_KEY[] values = AuthzConstants.BUNDLE_KEY.values();
            int length = values.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    z10 = false;
                    break;
                } else if (values[i10].val.equalsIgnoreCase(next)) {
                    break;
                } else {
                    i10++;
                }
            }
            if (!z10) {
                sb2.append(q(next, string));
                sb2.append(l.f58374u);
            }
        }
        if (sb2.length() > 0) {
            sb2.deleteCharAt(sb2.length() - 1);
        }
        return sb2.toString();
    }

    private static String k() {
        return f17479c + Locale.getDefault().toString();
    }

    public static String l(Context context) {
        URL url = null;
        String e10 = com.amazon.identity.auth.device.env.b.a(context, (AppInfo) null).d(Service.AUTHORIZATION).e();
        try {
            url = new URL("https", e10, h() + i() + k());
        } catch (MalformedURLException unused) {
            com.amazon.identity.auth.map.device.utils.a.q(f17477a, "Unable to generate OAuth2Error URL");
        }
        String str = f17477a;
        com.amazon.identity.auth.map.device.utils.a.l(str, "Generating OAuth2Error URL", "url=" + url.toString());
        return url.toString();
    }

    public static String m(Context context, String str, String str2, String[] strArr, String str3, boolean z10, boolean z11, Bundle bundle, AppInfo appInfo) throws MalformedURLException {
        com.amazon.identity.auth.device.env.a d10 = com.amazon.identity.auth.device.env.b.a(context, appInfo).d(Service.AUTHORIZATION);
        LWAConstants.AUTHORIZE_BUNDLE_KEY authorize_bundle_key = LWAConstants.AUTHORIZE_BUNDLE_KEY.REGION;
        if (bundle.containsKey(authorize_bundle_key.val)) {
            d10.b(n.a(bundle.getString(authorize_bundle_key.val)));
        }
        String n10 = n(context, str, str2, strArr, str3, z10, z11, bundle);
        String url = new URL(d10.e() + g() + n10 + k() + f(bundle)).toString();
        String str4 = f17477a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("url=");
        sb2.append(url);
        com.amazon.identity.auth.map.device.utils.a.l(str4, "Generating OAUTH2 URL", sb2.toString());
        return url;
    }

    private static String n(Context context, String str, String str2, String[] strArr, String str3, boolean z10, boolean z11, Bundle bundle) {
        StringBuffer stringBuffer = new StringBuffer("?");
        String o10 = o(str);
        stringBuffer.append(q("response_type", e.f17505f));
        stringBuffer.append(l.f58374u);
        stringBuffer.append(q("redirect_uri", o10));
        if (str2 != null) {
            stringBuffer.append(l.f58374u);
            stringBuffer.append(q("client_id", str2));
        }
        stringBuffer.append(l.f58374u);
        if (z10) {
            stringBuffer.append(q("amzn_respectRmrMeAuthState", TerminalMeta.ANDROID));
            stringBuffer.append(l.f58374u);
            stringBuffer.append(q("amzn_showRmrMe", TerminalMeta.ANDROID));
            stringBuffer.append(l.f58374u);
            stringBuffer.append(q("amzn_rmrMeDefaultSelected", TerminalMeta.ANDROID));
            stringBuffer.append(l.f58374u);
        }
        if (z11) {
            stringBuffer.append(q("skipSignIn", TerminalMeta.ANDROID));
            stringBuffer.append(l.f58374u);
        }
        if (bundle.getBoolean(AuthzConstants.BUNDLE_KEY.SANDBOX.val, false)) {
            stringBuffer.append(q(MAPConstants.f17951g, ok.a.f87262g));
            stringBuffer.append(l.f58374u);
        }
        if (str2 == null) {
            str2 = str3;
        }
        AuthzConstants.BUNDLE_KEY bundle_key = AuthzConstants.BUNDLE_KEY.GET_AUTH_CODE;
        boolean z12 = bundle.getBoolean(bundle_key.val, false);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("clientId=" + str2 + l.f58374u);
        sb2.append("redirectUri=" + o10 + l.f58374u);
        sb2.append("clientRequestId=" + str3.toString() + l.f58374u);
        if (bundle.containsKey(LWAConstants.f17943b)) {
            sb2.append("InteractiveRequestType=" + bundle.getString(LWAConstants.f17943b) + l.f58374u);
        }
        sb2.append(bundle_key.val + "=" + String.valueOf(z12));
        stringBuffer.append(q("state", sb2.toString()));
        stringBuffer.append(l.f58374u);
        stringBuffer.append(q(e.f17504e, o.b(strArr)));
        stringBuffer.append(l.f58374u);
        stringBuffer.append(q("appIdentifier", d(context, str)));
        if (bundle.containsKey(AuthzConstants.BUNDLE_KEY.SDK_VERSION.val) || bundle.containsKey(AuthzConstants.BUNDLE_KEY.SSO_VERSION.val)) {
            stringBuffer.append(l.f58374u);
            stringBuffer.append(q("sw_ver", p(bundle)));
        }
        stringBuffer.append(l.f58374u);
        stringBuffer.append(j(bundle.getBundle(AuthzConstants.BUNDLE_KEY.EXTRA_URL_PARAMS.val)));
        return stringBuffer.toString();
    }

    private static String o(String str) {
        String str2 = "amzn://" + str;
        com.amazon.identity.auth.map.device.utils.a.l(f17477a, "Generating Redirect URI", "rediectUri=" + str2);
        return str2;
    }

    private static String p(Bundle bundle) {
        StringBuilder sb2 = new StringBuilder();
        AuthzConstants.BUNDLE_KEY bundle_key = AuthzConstants.BUNDLE_KEY.SDK_VERSION;
        if (bundle.containsKey(bundle_key.val)) {
            sb2.append(bundle.getString(bundle_key.val));
            if (bundle.containsKey(AuthzConstants.BUNDLE_KEY.SSO_VERSION.val)) {
                sb2.append("-");
            }
        }
        AuthzConstants.BUNDLE_KEY bundle_key2 = AuthzConstants.BUNDLE_KEY.SSO_VERSION;
        if (bundle.containsKey(bundle_key2.val)) {
            sb2.append(bundle.getString(bundle_key2.val));
        }
        return sb2.toString();
    }

    private static String q(String str, String str2) {
        StringBuilder sb2 = new StringBuilder(URLEncoder.encode(str));
        sb2.append("=");
        if (str2 != null) {
            sb2.append(URLEncoder.encode(str2));
        }
        return sb2.toString();
    }

    public static void r(String str, String str2, String str3, b bVar) {
        try {
            if (!TextUtils.isEmpty(str)) {
                Bundle bundle = new Bundle();
                bundle.putString(AuthzConstants.BUNDLE_KEY.AUTHORIZATION_CODE.val, str);
                bundle.putString(AuthzConstants.BUNDLE_KEY.CLIENT_ID.val, str2);
                bundle.putString(AuthzConstants.BUNDLE_KEY.REDIRECT_URI.val, str3);
                com.amazon.identity.auth.map.device.utils.a.g(f17477a, "Return auth code success");
                if (bVar != null) {
                    bVar.c(bundle);
                    return;
                }
                return;
            }
            throw new AuthError("Response bundle from Authorization does not contain authorization code", AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE);
        } catch (AuthError e10) {
            String str4 = f17477a;
            com.amazon.identity.auth.map.device.utils.a.c(str4, "Return auth code error. " + e10.getMessage());
            if (bVar != null) {
                bVar.b(e10);
            }
        }
    }

    /* access modifiers changed from: private */
    public void s(Context context, String str, String str2, String str3, z zVar, com.amazon.identity.auth.device.appid.c cVar, Bundle bundle, boolean z10, Bundle bundle2, b bVar) {
        AuthError e10;
        String str4 = str;
        Bundle bundle3 = bundle;
        b bVar2 = bVar;
        if (!d.b()) {
            String string = bundle3.getString(e.f17505f);
            if (!TextUtils.isEmpty(string)) {
                String string2 = bundle3.getString(e.f17503d);
                String string3 = bundle3.getString(e.f17502c);
                String[] stringArray = bundle3.getStringArray(e.f17504e);
                String string4 = bundle3.getString(e.f17506g);
                String str5 = f17477a;
                com.amazon.identity.auth.map.device.utils.a.l(str5, "Params extracted from OAuth2 response", l.f58371r + string + "clientId=" + string2 + " redirectUri=" + string3 + " directedId=" + str3 + " scopes=" + Arrays.toString(stringArray));
                Context context2 = context;
                AppInfo l10 = cVar.l(str4, context);
                if (l10 != null) {
                    try {
                        Bundle n10 = zVar.n(string, str2, string3, stringArray, str3, context, l10, bundle2);
                        if (z10) {
                            n10.putString(e.f17506g, string4);
                        }
                        bVar2.c(n10);
                        return;
                    } catch (IOException e11) {
                        bVar2.b(new AuthError("Failed to exchange code for token", e11, AuthError.ERROR_TYPE.ERROR_IO));
                        return;
                    } catch (AuthError e12) {
                        e10 = e12;
                        String str6 = f17477a;
                        com.amazon.identity.auth.map.device.utils.a.c(str6, "Failed doing code for token exchange " + e10.getMessage());
                    }
                } else {
                    com.amazon.identity.auth.map.device.utils.a.c(str5, "Unable to extract AppInfo for " + str4);
                    e10 = new AuthError("Unable to extract AppInfo", AuthError.ERROR_TYPE.ERROR_UNKNOWN);
                }
            } else {
                e10 = new AuthError("Response bundle from Authorization was empty", AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE);
            }
            bVar2.b(e10);
            return;
        }
        com.amazon.identity.auth.map.device.utils.a.c(f17477a, "code for token exchange started on main thread");
        throw new IllegalStateException("authorize started on main thread");
    }

    /* access modifiers changed from: package-private */
    public void b(Context context, String str, Bundle bundle, boolean z10, String str2, z zVar, com.amazon.identity.auth.device.appid.c cVar, b bVar) {
        c(context, str, (String) null, bundle, z10, str2, zVar, cVar, Bundle.EMPTY, bVar);
    }

    /* access modifiers changed from: package-private */
    public void c(Context context, String str, String str2, Bundle bundle, boolean z10, String str3, z zVar, com.amazon.identity.auth.device.appid.c cVar, Bundle bundle2, b bVar) {
        d.f17936b.execute(new a(bundle, context, str, str2, str3, zVar, cVar, z10, bundle2, bVar));
    }
}
