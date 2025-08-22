package com.amazon.identity.auth.device.authorization;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.InsufficientScopeAuthError;
import com.amazon.identity.auth.device.InvalidTokenAuthError;
import com.amazon.identity.auth.device.appid.d;
import com.amazon.identity.auth.device.authorization.api.AuthzConstants;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.amazon.identity.auth.device.dataobject.Profile;
import com.amazon.identity.auth.device.dataobject.RequestedScope;
import com.amazon.identity.auth.device.datastore.h;
import com.amazon.identity.auth.device.datastore.i;
import com.amazon.identity.auth.device.datastore.j;
import com.amazon.identity.auth.device.endpoint.y;
import com.amazon.identity.auth.device.utils.LWAConstants;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

public class m {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public static final String f17567a = "com.amazon.identity.auth.device.authorization.m";

    /* renamed from: b  reason: collision with root package name */
    private static y f17568b = new y();

    static class a implements c2.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f17569a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Bundle f17570b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ c2.a f17571c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ AppInfo f17572d;

        a(Context context, Bundle bundle, c2.a aVar, AppInfo appInfo) {
            this.f17569a = context;
            this.f17570b = bundle;
            this.f17571c = aVar;
            this.f17572d = appInfo;
        }

        /* renamed from: b */
        public void a(AuthError authError) {
            this.f17571c.b(authError);
        }

        /* renamed from: c */
        public void onSuccess(Bundle bundle) {
            AuthError authError;
            c2.a aVar;
            String string = bundle.getString(AuthzConstants.BUNDLE_KEY.TOKEN.val);
            if (TextUtils.isEmpty(string)) {
                i.u(this.f17569a).b();
                com.amazon.identity.auth.map.device.utils.a.c(m.f17567a, "Not authorized for getProfile");
                if (m.o(this.f17570b)) {
                    this.f17571c.b(new InsufficientScopeAuthError("Profile request not valid for authorized scopes"));
                    return;
                } else {
                    this.f17571c.c(m.i((Bundle) null));
                    return;
                }
            } else {
                Bundle d10 = m.l(this.f17569a, this.f17572d.u());
                if (d10 != null) {
                    com.amazon.identity.auth.map.device.utils.a.l(m.f17567a, "Returning local profile information", d10.toString());
                    this.f17571c.c(m.i(d10));
                    return;
                }
                try {
                    JSONObject e10 = m.m(this.f17569a, string, this.f17570b, this.f17572d);
                    com.amazon.identity.auth.map.device.utils.a.a(m.f17567a, "Returning remote profile information");
                    this.f17571c.c(m.i(m.h(e10)));
                    m.p(this.f17569a, this.f17572d.u(), e10);
                    return;
                } catch (IOException e11) {
                    com.amazon.identity.auth.map.device.utils.a.d(m.f17567a, e11.getMessage(), e11);
                    aVar = this.f17571c;
                    authError = new AuthError(e11.getMessage(), AuthError.ERROR_TYPE.ERROR_IO);
                } catch (InvalidTokenAuthError e12) {
                    e = e12;
                    com.amazon.identity.auth.map.device.utils.a.c(m.f17567a, "Invalid token sent to the server. Cleaning up local state");
                    h.c(this.f17569a);
                    this.f17571c.b(e);
                    return;
                } catch (InsufficientScopeAuthError e13) {
                    e = e13;
                    com.amazon.identity.auth.map.device.utils.a.c(m.f17567a, e.getMessage());
                    if (!m.o(this.f17570b)) {
                        this.f17571c.c(m.i((Bundle) null));
                        return;
                    }
                    this.f17571c.b(e);
                    return;
                } catch (AuthError e14) {
                    e = e14;
                    com.amazon.identity.auth.map.device.utils.a.c(m.f17567a, e.getMessage());
                    this.f17571c.b(e);
                    return;
                } catch (JSONException e15) {
                    com.amazon.identity.auth.map.device.utils.a.d(m.f17567a, e15.getMessage(), e15);
                    aVar = this.f17571c;
                    authError = new AuthError(e15.getMessage(), AuthError.ERROR_TYPE.ERROR_JSON);
                }
            }
            aVar.b(authError);
        }
    }

    /* access modifiers changed from: private */
    public static Bundle h(JSONObject jSONObject) throws JSONException {
        Bundle bundle = new Bundle();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            bundle.putString(next, jSONObject.getString(next));
        }
        com.amazon.identity.auth.map.device.utils.a.l(f17567a, "Profile Information", bundle.toString());
        return bundle;
    }

    /* access modifiers changed from: private */
    public static Bundle i(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putBundle(AuthzConstants.BUNDLE_KEY.PROFILE.val, bundle);
        return bundle2;
    }

    private static String[] j(Context context, AppInfo appInfo) {
        List<RequestedScope> x10 = j.D(context).x(appInfo.u());
        String[] strArr = new String[x10.size()];
        int i10 = 0;
        for (RequestedScope E : x10) {
            strArr[i10] = E.E();
            i10++;
        }
        return strArr;
    }

    public static void k(Context context, String str, Bundle bundle, c2.a aVar) {
        AppInfo l10 = new d().l(str, context);
        if (l10 == null) {
            aVar.b(new AuthError("App info is null", AuthError.ERROR_TYPE.ERROR_ACCESS_DENIED));
            return;
        }
        try {
            s.c(context, str, l10.G(), j(context, l10), new a(context, bundle, aVar, l10), new d(), bundle);
        } catch (AuthError e10) {
            aVar.b(e10);
        }
    }

    /* access modifiers changed from: private */
    public static Bundle l(Context context, String str) {
        String str2 = f17567a;
        com.amazon.identity.auth.map.device.utils.a.a(str2, "Accessing local profile information");
        Profile v10 = i.u(context).v(str);
        if (v10 == null || v10.H()) {
            com.amazon.identity.auth.map.device.utils.a.a(str2, "Local profile information does not exist, or has expired");
            return null;
        }
        try {
            return v10.u();
        } catch (AuthError unused) {
            com.amazon.identity.auth.map.device.utils.a.a(f17567a, "Local profile information invalid");
            return null;
        }
    }

    /* access modifiers changed from: private */
    public static JSONObject m(Context context, String str, Bundle bundle, AppInfo appInfo) throws IOException, AuthError {
        com.amazon.identity.auth.map.device.utils.a.a(f17567a, "Fetching remote profile information");
        return f17568b.e(context, str, bundle, appInfo);
    }

    static void n(y yVar) {
        f17568b = yVar;
    }

    /* access modifiers changed from: private */
    public static boolean o(Bundle bundle) {
        return bundle != null && bundle.containsKey(LWAConstants.PROFILE_BUNDLE_KEY.FAIL_ON_INSUFFICIENT_SCOPE.val);
    }

    /* access modifiers changed from: private */
    public static void p(Context context, String str, JSONObject jSONObject) {
        com.amazon.identity.auth.map.device.utils.a.a(f17567a, "Updating local profile information");
        i u10 = i.u(context);
        u10.b();
        u10.r(new Profile(str, jSONObject.toString()), context);
    }
}
