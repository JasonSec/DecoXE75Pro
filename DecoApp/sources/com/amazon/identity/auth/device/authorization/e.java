package com.amazon.identity.auth.device.authorization;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.authorization.api.AuthzConstants;
import com.amazon.identity.auth.device.endpoint.x;
import com.amazon.identity.auth.map.device.utils.a;
import com.tplink.tpm5.component.account.cooperation.view.l;
import java.util.Map;

class e {

    /* renamed from: a  reason: collision with root package name */
    private static final String f17500a = "com.amazon.identity.auth.device.authorization.e";

    /* renamed from: b  reason: collision with root package name */
    public static final String f17501b = "clientRequestId";

    /* renamed from: c  reason: collision with root package name */
    public static final String f17502c = "redirectUri";

    /* renamed from: d  reason: collision with root package name */
    public static final String f17503d = "clientId";

    /* renamed from: e  reason: collision with root package name */
    public static final String f17504e = "scope";

    /* renamed from: f  reason: collision with root package name */
    public static final String f17505f = "code";

    /* renamed from: g  reason: collision with root package name */
    public static final String f17506g = "responseUrl";

    /* renamed from: h  reason: collision with root package name */
    public static final String f17507h = "error";

    /* renamed from: i  reason: collision with root package name */
    public static final String f17508i = "error_description";

    /* renamed from: j  reason: collision with root package name */
    public static final String f17509j = "access_denied";

    /* renamed from: k  reason: collision with root package name */
    public static final String f17510k = "invalid_atn_token";

    /* renamed from: l  reason: collision with root package name */
    public static final String f17511l = "Access not permitted.";

    /* renamed from: m  reason: collision with root package name */
    public static final String f17512m = "Access+not+permitted.";

    e() {
    }

    private Bundle a(Bundle bundle, String str, String str2) throws AuthError {
        if (!f17509j.equals(str) || TextUtils.isEmpty(str2) || (!f17511l.equals(str2) && !f17512m.equals(str2))) {
            AuthError.ERROR_TYPE error_type = AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE;
            if (f17510k.equals(str)) {
                error_type = AuthError.ERROR_TYPE.ERROR_INVALID_TOKEN;
            }
            throw new AuthError("Error=" + str + " error_description=" + str2, error_type);
        }
        a.a(f17500a, "Cancel response due to access denied");
        bundle.putInt(AuthzConstants.BUNDLE_KEY.CAUSE_ID.val, 0);
        bundle.putString(AuthzConstants.BUNDLE_KEY.ON_CANCEL_TYPE.val, str);
        bundle.putString(AuthzConstants.BUNDLE_KEY.ON_CANCEL_DESCRIPTION.val, str2);
        return bundle;
    }

    private Bundle b(Bundle bundle, Map<String, String> map, String str, String[] strArr) {
        bundle.putString(f17503d, map.get(f17503d));
        bundle.putString(f17502c, map.get(f17502c));
        AuthzConstants.BUNDLE_KEY bundle_key = AuthzConstants.BUNDLE_KEY.GET_AUTH_CODE;
        bundle.putBoolean(bundle_key.val, Boolean.valueOf(map.get(bundle_key.val)).booleanValue());
        if (str != null) {
            bundle.putStringArray(f17504e, o.a(str));
        } else {
            a.a(f17500a, "No scopes from OAuth2 response, using requested scopes");
            bundle.putStringArray(f17504e, strArr);
        }
        return bundle;
    }

    /* access modifiers changed from: package-private */
    public Bundle c(Uri uri, String[] strArr) throws AuthError {
        Bundle bundle = new Bundle();
        String str = f17500a;
        a.l(str, "Received response from OAuth2 flow", "response=" + uri.toString());
        bundle.putString(f17506g, Base64.encodeToString(uri.toString().getBytes(), 0));
        String queryParameter = uri.getQueryParameter(f17505f);
        bundle.putString(f17505f, queryParameter);
        a.l(str, "Code extracted from response", l.f58371r + queryParameter);
        String queryParameter2 = uri.getQueryParameter("error");
        if (!TextUtils.isEmpty(queryParameter2)) {
            return a(bundle, queryParameter2, uri.getQueryParameter(f17508i));
        }
        if (!TextUtils.isEmpty(queryParameter)) {
            return b(bundle, new x(uri).a(), uri.getQueryParameter(f17504e), strArr);
        }
        throw new AuthError("No code in OAuth2 response", AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE);
    }

    /* access modifiers changed from: package-private */
    public Bundle d(String str, String[] strArr) throws AuthError {
        return c(Uri.parse(str), strArr);
    }
}
