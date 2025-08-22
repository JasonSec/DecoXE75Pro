package com.amazon.identity.auth.device.endpoint;

import android.content.Context;
import android.os.Bundle;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.authorization.api.AuthzConstants;
import com.amazon.identity.auth.device.authorization.r;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.amazon.identity.auth.device.dataobject.AuthorizationToken;
import com.amazon.identity.auth.device.dataobject.RequestedScope;
import com.amazon.identity.auth.device.datastore.e;
import com.amazon.identity.auth.device.datastore.i;
import com.amazon.identity.auth.device.datastore.j;
import com.amazon.identity.auth.device.utils.LWAConstants;
import d2.a;
import d2.b;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class z {

    /* renamed from: b  reason: collision with root package name */
    private static final String f17861b = "com.amazon.identity.auth.device.endpoint.z";

    /* renamed from: c  reason: collision with root package name */
    private static final int f17862c = 300;

    /* renamed from: a  reason: collision with root package name */
    protected y f17863a = new y();

    private static a c(RequestedScope[] requestedScopeArr, Context context) {
        com.amazon.identity.auth.map.device.utils.a.g(f17861b, "Try finding a common access token for requested scopes");
        if (requestedScopeArr == null || requestedScopeArr.length == 0) {
            return null;
        }
        e A = e.A(context);
        a aVar = (a) A.y(requestedScopeArr[0].t());
        if (aVar == null) {
            return null;
        }
        for (int i10 = 1; i10 < requestedScopeArr.length; i10++) {
            AuthorizationToken y10 = A.y(requestedScopeArr[i10].t());
            if (y10 == null || y10.f() != aVar.f()) {
                com.amazon.identity.auth.map.device.utils.a.g(f17861b, "Common access token not found!");
                return null;
            }
        }
        String str = f17861b;
        com.amazon.identity.auth.map.device.utils.a.l(str, "Common access token found.", "accessAtzToken=" + aVar);
        return aVar;
    }

    private static b d(RequestedScope[] requestedScopeArr, Context context) {
        com.amazon.identity.auth.map.device.utils.a.g(f17861b, "Try finding a common refresh token for requested scopes");
        if (requestedScopeArr == null || requestedScopeArr.length == 0) {
            return null;
        }
        e A = e.A(context);
        b bVar = (b) A.y(requestedScopeArr[0].u());
        if (bVar == null) {
            return null;
        }
        for (int i10 = 1; i10 < requestedScopeArr.length; i10++) {
            AuthorizationToken y10 = A.y(requestedScopeArr[i10].u());
            if (y10 == null || y10.f() != bVar.f()) {
                com.amazon.identity.auth.map.device.utils.a.g(f17861b, "Common refresh token not found!");
                return null;
            }
        }
        String str = f17861b;
        com.amazon.identity.auth.map.device.utils.a.l(str, "Common refresh token found.", "refreshAtzToken=" + bVar);
        return bVar;
    }

    private boolean h(a aVar, Bundle bundle) {
        int i10 = 300;
        if (bundle != null) {
            i10 = bundle.getInt(AuthzConstants.BUNDLE_KEY.MINIMUM_TOKEN_LIFETIME.val, 300);
        }
        return aVar != null && aVar.J(i10);
    }

    private void j(AuthorizationToken authorizationToken, AuthorizationToken authorizationToken2, Context context) throws IOException {
        authorizationToken.n(authorizationToken2.f());
        if (!authorizationToken.o(context)) {
            throw new IOException("Updating token failed unexpectedly!");
        }
    }

    private String k(b bVar, String str, String[] strArr, a aVar, Context context, AppInfo appInfo) throws IOException, AuthError {
        AuthorizationToken authorizationToken;
        b bVar2 = bVar;
        String[] strArr2 = strArr;
        a aVar2 = aVar;
        Context context2 = context;
        String str2 = f17861b;
        com.amazon.identity.auth.map.device.utils.a.l(str2, "Updating existing token", "token=" + aVar2);
        if (bVar2 != null) {
            if (strArr2 != null) {
                try {
                    if (strArr2.length != 0) {
                        AuthorizationToken[] c10 = this.f17863a.c(bVar, str, strArr, context, (Bundle) null, appInfo);
                        boolean z10 = false;
                        authorizationToken = c10[0];
                        if (c10[1] != null) {
                            com.amazon.identity.auth.map.device.utils.a.l(str2, "Refresh token", "token=" + bVar2);
                            j(c10[1], bVar2, context2);
                            bVar2 = (b) c10[1];
                        }
                        b bVar3 = bVar2;
                        if (authorizationToken != null) {
                            com.amazon.identity.auth.map.device.utils.a.l(str2, "Refreshed token", "token=" + aVar2);
                            if (aVar2 != null) {
                                authorizationToken.n(aVar.f());
                            } else {
                                z10 = true;
                            }
                            i.u(context).b();
                            if (authorizationToken.m(context2)) {
                                if (z10) {
                                    l(appInfo.u(), strArr, context, (a) authorizationToken, bVar3, str);
                                }
                                com.amazon.identity.auth.map.device.utils.a.g(str2, "Update success!");
                            } else {
                                throw new IOException("Updating token failed unexpectedly!");
                            }
                        }
                    }
                } catch (Throwable th2) {
                    r.m(context);
                    throw th2;
                }
            }
            r.m(context);
            return null;
        }
        authorizationToken = null;
        r.m(context);
        if (authorizationToken != null) {
            return authorizationToken.E();
        }
        return null;
    }

    public void a(Context context, AppInfo appInfo, Bundle bundle) throws AuthError, IOException {
        a c10;
        List<RequestedScope> b10 = b(context);
        if (!b10.isEmpty() && (c10 = c((RequestedScope[]) b10.toArray(new RequestedScope[b10.size()]), context)) != null) {
            ((m) this.f17863a.b(new l(context, appInfo, c10.E()), context)).k();
        }
    }

    public List<RequestedScope> b(Context context) {
        return j.D(context).f();
    }

    public RequestedScope[] e(String str, String str2, String[] strArr, Context context) {
        int length = strArr.length;
        RequestedScope[] requestedScopeArr = new RequestedScope[length];
        for (int i10 = 0; i10 < length; i10++) {
            RequestedScope B = j.D(context).B(strArr[i10], str2, str);
            if (B != null) {
                requestedScopeArr[i10] = B;
            } else {
                String str3 = f17861b;
                com.amazon.identity.auth.map.device.utils.a.q(str3, "RequestedScope shouldn't be null!!!! - " + B + ", but continuing anyway...");
                requestedScopeArr[i10] = new RequestedScope(strArr[i10], str2, str);
            }
        }
        return requestedScopeArr;
    }

    /* access modifiers changed from: protected */
    public void f(Context context, AuthorizationToken authorizationToken) throws AuthError {
        if (authorizationToken.k(context) == -1) {
            throw new AuthError("Unable to insert " + authorizationToken.getType() + " token into db", AuthError.ERROR_TYPE.ERROR_DATA_STORAGE);
        }
    }

    public void g(Context context, a aVar, b bVar, String str, String str2, String[] strArr) throws AuthError {
        long k10 = aVar.k(context);
        if (k10 != -1) {
            aVar.T(k10);
            long k11 = bVar.k(context);
            if (k11 != -1) {
                bVar.T(k11);
                l(str2, strArr, context, aVar, bVar, str);
                return;
            }
            throw new AuthError("Unable to insert refresh token into db", AuthError.ERROR_TYPE.ERROR_DATA_STORAGE);
        }
        throw new AuthError("Unable to insert access atz token into db", AuthError.ERROR_TYPE.ERROR_DATA_STORAGE);
    }

    public void i(y yVar) {
        this.f17863a = yVar;
    }

    /* access modifiers changed from: protected */
    public void l(String str, String[] strArr, Context context, a aVar, b bVar, String str2) {
        String str3;
        String str4;
        for (RequestedScope requestedScope : e(str2, str, strArr, context)) {
            if (requestedScope.f() == -1) {
                requestedScope.J(aVar.f());
                requestedScope.K(bVar.f());
                str3 = f17861b;
                str4 = "Inserting " + requestedScope + " : rowid=" + requestedScope.k(context);
            } else {
                AuthorizationToken authorizationToken = (AuthorizationToken) aVar.d(context).i(requestedScope.t());
                if (authorizationToken != null) {
                    com.amazon.identity.auth.map.device.utils.a.l(f17861b, "Deleting old access token.", "accessAtzToken=" + authorizationToken + " : " + authorizationToken.c(context));
                }
                requestedScope.J(aVar.f());
                AuthorizationToken authorizationToken2 = (AuthorizationToken) bVar.d(context).i(requestedScope.u());
                if (authorizationToken2 != null) {
                    com.amazon.identity.auth.map.device.utils.a.l(f17861b, "Deleting old refresh token ", "refreshAtzToken=" + authorizationToken2 + " : " + authorizationToken2.c(context));
                }
                requestedScope.K(bVar.f());
                str3 = f17861b;
                str4 = "Updating " + requestedScope + " : " + requestedScope.o(context);
            }
            com.amazon.identity.auth.map.device.utils.a.g(str3, str4);
        }
    }

    public Bundle m(String str, String str2, String str3, String[] strArr, String str4, Context context, AppInfo appInfo) throws IOException, AuthError {
        return n(str, str2, str3, strArr, str4, context, appInfo, Bundle.EMPTY);
    }

    public Bundle n(String str, String str2, String str3, String[] strArr, String str4, Context context, AppInfo appInfo, Bundle bundle) throws IOException, AuthError {
        String[] strArr2 = strArr;
        Context context2 = context;
        Bundle bundle2 = bundle;
        if (strArr2 == null || strArr2.length == 0) {
            throw new AuthError("No scopes provided in parameters", AuthError.ERROR_TYPE.ERROR_BAD_API_PARAM);
        }
        com.amazon.identity.auth.map.device.utils.a.g(f17861b, "Vending new tokens from Code");
        AuthorizationToken[] f10 = this.f17863a.f(str, str2, str3, strArr, str4, context, appInfo);
        if (f10 != null) {
            a aVar = (a) f10[0];
            if (aVar != null) {
                f(context2, aVar);
                b bVar = (b) f10[1];
                if (bVar != null) {
                    f(context2, bVar);
                    Bundle bundle3 = bundle2;
                    l(appInfo.u(), strArr, context, aVar, bVar, str4);
                    Bundle bundle4 = new Bundle();
                    bundle4.putString(AuthzConstants.BUNDLE_KEY.AUTHORIZE.val, "authorized");
                    if (bundle3 != null && bundle3.getBoolean(LWAConstants.AUTHORIZE_BUNDLE_KEY.RETURN_ACCESS_TOKEN.val)) {
                        bundle4.putString(AuthzConstants.BUNDLE_KEY.TOKEN.val, aVar.E());
                    }
                    return bundle4;
                }
                throw new AuthError("Refresh Atz token was null from server communication", AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE);
            }
            throw new AuthError("Access Atz token was null from server communication", AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE);
        }
        throw new AuthError("No tokens returned", AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE);
    }

    public Bundle o(String str, String str2, String[] strArr, String str3, AppInfo appInfo, Context context) throws IOException, AuthError {
        return m(str, (String) null, str2, strArr, str3, context, appInfo);
    }

    public String p(String str, String[] strArr, Context context, Bundle bundle, AppInfo appInfo) throws IOException, AuthError {
        String str2 = f17861b;
        com.amazon.identity.auth.map.device.utils.a.l(str2, "Vending out token: appId=" + appInfo.u() + ", scopes=" + Arrays.toString(strArr), "directedId=" + str);
        if (strArr == null || strArr.length == 0) {
            com.amazon.identity.auth.map.device.utils.a.g(str2, "Vend token - No scopes passed in");
        }
        RequestedScope[] e10 = e(str, appInfo.u(), strArr, context);
        a c10 = c(e10, context);
        b d10 = d(e10, context);
        if (!h(c10, bundle)) {
            return k(d10, str, strArr, c10, context, appInfo);
        }
        com.amazon.identity.auth.map.device.utils.a.g(str2, "Common token still has acceptable life, returning it back to caller");
        return c10.E();
    }
}
