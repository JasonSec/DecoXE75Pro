package com.amazon.identity.auth.device.authorization;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.authorization.api.AuthzConstants;
import com.amazon.identity.auth.device.authorization.r;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.amazon.identity.auth.device.datastore.h;
import com.amazon.identity.auth.device.datastore.i;
import com.amazon.identity.auth.device.endpoint.y;
import com.amazon.identity.auth.device.endpoint.z;
import com.amazon.identity.auth.device.utils.c;
import java.io.IOException;
import java.util.Arrays;

public final class s {

    /* renamed from: a  reason: collision with root package name */
    private static final String f17627a = "com.amazon.identity.auth.device.authorization.s";

    /* renamed from: b  reason: collision with root package name */
    private static z f17628b = new z();

    static class a extends c<String> {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String[] f17629c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ String f17630d;

        a(String[] strArr, String str) {
            this.f17629c = strArr;
            this.f17630d = str;
        }

        /* access modifiers changed from: protected */
        /* renamed from: c */
        public String a(Context context, a aVar) throws AuthError, RemoteException {
            return s.e(context, this.f17629c, this.f17630d, aVar);
        }
    }

    private s() {
    }

    public static void b(Context context, AppInfo appInfo, Bundle bundle) throws AuthError {
        try {
            f17628b.a(context, appInfo, bundle);
        } catch (IOException e10) {
            com.amazon.identity.auth.map.device.utils.a.d(f17627a, e10.getMessage(), e10);
            throw new AuthError(e10.getMessage(), AuthError.ERROR_TYPE.ERROR_IO);
        }
    }

    public static void c(Context context, String str, String str2, String[] strArr, c2.a aVar, com.amazon.identity.auth.device.appid.c cVar, Bundle bundle) throws AuthError {
        String str3 = f17627a;
        com.amazon.identity.auth.map.device.utils.a.l(str3, "Scopes=" + Arrays.toString(strArr), "GetToken pkg=" + str);
        AppInfo l10 = cVar.l(str, context);
        if (l10 == null) {
            com.amazon.identity.auth.map.device.utils.a.c(str3, "appInfo is null for " + str);
            aVar.b(new AuthError("APIKey info is unavailable for " + str, (Throwable) null, AuthError.ERROR_TYPE.ERROR_ACCESS_DENIED));
            return;
        }
        try {
            String f10 = f(context, str, strArr, l10, bundle);
            aVar.c(f10 == null ? new Bundle() : b2.a.c(AuthzConstants.BUNDLE_KEY.TOKEN.val, f10));
        } catch (AuthError e10) {
            aVar.b(e10);
        }
    }

    private static String d(Context context, String str, String[] strArr) throws AuthError {
        return (String) new a(strArr, str).b(context, new r());
    }

    /* access modifiers changed from: private */
    public static String e(Context context, String[] strArr, String str, a aVar) throws AuthError, RemoteException {
        h.c(context);
        i.u(context).b();
        Bundle Q = aVar.Q((Bundle) null, str, strArr);
        if (Q != null) {
            Q.setClassLoader(context.getClassLoader());
            String string = Q.getString(r.d.f17624a);
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
            AuthError authError = (AuthError) Q.getParcelable(AuthError.AUTH_ERROR_EXECEPTION);
            if (authError == null) {
                com.amazon.identity.auth.map.device.utils.a.g(f17627a, "No results from service");
            } else if (AuthError.ERROR_TYPE.ERROR_INVALID_TOKEN == authError.getType()) {
                com.amazon.identity.auth.map.device.utils.a.c(f17627a, "Invalid token. Cleaning up.");
                i.u(context).b();
            } else {
                String str2 = f17627a;
                com.amazon.identity.auth.map.device.utils.a.g(str2, "AuthError from service " + authError.getMessage());
                r.c(context);
                throw authError;
            }
        }
        return null;
    }

    public static String f(Context context, String str, String[] strArr, AppInfo appInfo, Bundle bundle) throws AuthError {
        try {
            String p10 = f17628b.p((String) null, strArr, context, bundle, appInfo);
            if (p10 == null) {
                p10 = d(context, str, strArr);
            }
            String str2 = f17627a;
            com.amazon.identity.auth.map.device.utils.a.l(str2, "GetToken", " appid=" + appInfo.u() + " atzToken=" + p10);
            return p10;
        } catch (IOException e10) {
            com.amazon.identity.auth.map.device.utils.a.d(f17627a, e10.getMessage(), e10);
            throw new AuthError("Error communicating with server", e10, AuthError.ERROR_TYPE.ERROR_IO);
        }
    }

    static void g(y yVar) {
        f17628b.i(yVar);
    }
}
