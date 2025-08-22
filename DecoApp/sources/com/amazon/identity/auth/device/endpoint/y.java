package com.amazon.identity.auth.device.endpoint;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Bundle;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.InvalidGrantAuthError;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.amazon.identity.auth.device.dataobject.AuthorizationToken;
import com.amazon.identity.auth.device.dataobject.CodePair;
import com.amazon.identity.auth.device.dataobject.c;
import com.amazon.identity.auth.device.datastore.h;
import com.amazon.identity.auth.map.device.utils.a;
import d2.b;
import java.io.IOException;
import java.util.Arrays;
import org.json.JSONObject;

public class y {

    /* renamed from: a  reason: collision with root package name */
    private static final String f17860a = "com.amazon.identity.auth.device.endpoint.y";

    @SuppressLint({"MissingPermission"})
    private static void a(Context context) throws IOException {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null || connectivityManager.getActiveNetworkInfo() == null) {
            throw new IOException("Network is unavailable");
        }
    }

    public <T extends w> T b(f<T> fVar, Context context) throws IOException, AuthError {
        a(context);
        T k10 = fVar.k();
        k10.parse();
        return k10;
    }

    public AuthorizationToken[] c(b bVar, String str, String[] strArr, Context context, Bundle bundle, AppInfo appInfo) throws IOException, AuthError {
        a.l(f17860a, "Scopes=" + Arrays.toString(strArr), "getAuthorizationTokens : appId=" + appInfo.u());
        a(context);
        try {
            r rVar = (r) new q(context, bVar, appInfo).k();
            rVar.parse();
            return rVar.p();
        } catch (InvalidGrantAuthError e10) {
            a.c(f17860a, "Invalid grant request given to the server. Cleaning up local state");
            h.c(context);
            throw e10;
        }
    }

    public CodePair d(c[] cVarArr, Context context, AppInfo appInfo) throws IOException, AuthError {
        a(context);
        i iVar = (i) new h(context, appInfo, cVarArr).k();
        iVar.parse();
        return iVar.k();
    }

    public JSONObject e(Context context, String str, Bundle bundle, AppInfo appInfo) throws AuthError, IOException {
        a(context);
        v vVar = (v) new u(bundle, str, context, appInfo).k();
        vVar.parse();
        return vVar.k();
    }

    public AuthorizationToken[] f(String str, String str2, String str3, String[] strArr, String str4, Context context, AppInfo appInfo) throws IOException, AuthError {
        a.l(f17860a, "Scopes=" + Arrays.toString(strArr), "getAuthorizationTokens : appId=" + appInfo.u());
        a(context);
        o oVar = (o) new n(str, str2, str3, str4, appInfo, context).k();
        oVar.parse();
        return oVar.p();
    }

    public AuthorizationToken[] g(String str, String str2, String[] strArr, String str3, AppInfo appInfo, Context context) throws IOException, AuthError {
        return f(str, (String) null, str2, strArr, str3, context, appInfo);
    }

    public AuthorizationToken[] h(String str, String str2, Context context, AppInfo appInfo) throws IOException, AuthError {
        a(context);
        r rVar = (r) new p(str, str2, appInfo, context).k();
        rVar.parse();
        return rVar.p();
    }
}
