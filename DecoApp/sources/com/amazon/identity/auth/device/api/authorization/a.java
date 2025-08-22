package com.amazon.identity.auth.device.api.authorization;

import android.content.Context;
import android.os.Bundle;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.api.authorization.AuthorizeRequest;
import com.amazon.identity.auth.device.authorization.api.AuthzConstants;
import com.amazon.identity.auth.device.authorization.k;
import com.amazon.identity.auth.device.h;
import com.amazon.identity.auth.device.utils.LWAConstants;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import org.json.JSONException;
import org.json.JSONObject;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static final String f17374a = "com.amazon.identity.auth.device.api.authorization.a";

    /* renamed from: b  reason: collision with root package name */
    private static Boolean f17375b;

    /* renamed from: com.amazon.identity.auth.device.api.authorization.a$a  reason: collision with other inner class name */
    static class C0197a implements z1.b<Void, AuthError> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CountDownLatch f17376a;

        C0197a(CountDownLatch countDownLatch) {
            this.f17376a = countDownLatch;
        }

        /* renamed from: b */
        public void a(AuthError authError) {
            this.f17376a.countDown();
        }

        /* renamed from: f */
        public void onSuccess(Void voidR) {
            this.f17376a.countDown();
        }
    }

    static class b implements a2.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f17377a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ AuthorizeRequest f17378b;

        b(Context context, AuthorizeRequest authorizeRequest) {
            this.f17377a = context;
            this.f17378b = authorizeRequest;
        }

        /* renamed from: b */
        public void a(AuthError authError) {
            this.f17378b.a(authError);
        }

        /* renamed from: c */
        public void onSuccess(Bundle bundle) {
            Context context = this.f17377a;
            AuthorizeRequest authorizeRequest = this.f17378b;
            b.k(context, bundle, authorizeRequest, authorizeRequest.H());
        }

        /* renamed from: d */
        public void e(Bundle bundle) {
            this.f17378b.e(new AuthCancellation(bundle));
        }
    }

    static class c implements c2.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ z1.b f17379a;

        c(z1.b bVar) {
            this.f17379a = bVar;
        }

        /* renamed from: b */
        public void a(AuthError authError) {
            this.f17379a.a(authError);
        }

        /* renamed from: c */
        public void onSuccess(Bundle bundle) {
            this.f17379a.onSuccess(new AuthorizeResult(bundle));
        }
    }

    static class d implements c2.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ z1.b f17380a;

        d(z1.b bVar) {
            this.f17380a = bVar;
        }

        /* renamed from: b */
        public void a(AuthError authError) {
            this.f17380a.a(authError);
        }

        /* renamed from: c */
        public void onSuccess(Bundle bundle) {
            this.f17380a.onSuccess(null);
        }
    }

    public static void a(AuthorizeRequest authorizeRequest) {
        Context l10 = authorizeRequest.l();
        String str = f17374a;
        com.amazon.identity.auth.map.device.utils.a.g(str, l10.getPackageName() + " calling authorize");
        List<l> y10 = authorizeRequest.y();
        int size = y10.size();
        String[] strArr = new String[size];
        JSONObject jSONObject = new JSONObject();
        for (int i10 = 0; i10 < size; i10++) {
            l lVar = y10.get(i10);
            String name = lVar.getName();
            strArr[i10] = name;
            if (lVar.a() != null) {
                try {
                    jSONObject.put(name, lVar.a());
                } catch (JSONException e10) {
                    String str2 = f17374a;
                    com.amazon.identity.auth.map.device.utils.a.m(str2, "Unable to serialize scope data for scope \"" + name + "\"", lVar.a().toString(), e10);
                }
            }
        }
        Bundle bundle = new Bundle();
        if (jSONObject.length() > 0) {
            bundle.putString(AuthzConstants.BUNDLE_KEY.SCOPE_DATA.val, jSONObject.toString());
        }
        if (authorizeRequest.x() == AuthorizeRequest.GrantType.AUTHORIZATION_CODE) {
            bundle.putBoolean(AuthzConstants.BUNDLE_KEY.GET_AUTH_CODE.val, true);
        }
        if (authorizeRequest.v() != null) {
            bundle.putString(AuthzConstants.BUNDLE_KEY.CODE_CHALLENGE.val, authorizeRequest.v());
        }
        if (authorizeRequest.w() != null) {
            bundle.putString(AuthzConstants.BUNDLE_KEY.CODE_CHALLENGE_METHOD.val, authorizeRequest.w());
        }
        bundle.putBoolean(LWAConstants.AUTHORIZE_BUNDLE_KEY.RETURN_ACCESS_TOKEN.val, true);
        bundle.putBoolean(LWAConstants.AUTHORIZE_BUNDLE_KEY.SHOW_PROGRESS.val, authorizeRequest.I());
        bundle.putString(AuthzConstants.BUNDLE_KEY.X_AMAZON_OPTIONS.val, b(authorizeRequest));
        k.j(l10).e(authorizeRequest, l10, strArr, bundle, new b(l10, authorizeRequest));
    }

    private static String b(AuthorizeRequest authorizeRequest) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (n next : authorizeRequest.z()) {
            String name = next.getName();
            JSONObject a10 = next.a();
            try {
                jSONObject2.put(name, a10);
            } catch (JSONException e10) {
                String str = f17374a;
                com.amazon.identity.auth.map.device.utils.a.m(str, "Unable to serialize workflow data for workflow \"" + name + "\"", a10.toString(), e10);
            }
        }
        try {
            jSONObject.put("workflow_data", jSONObject2);
        } catch (JSONException e11) {
            com.amazon.identity.auth.map.device.utils.a.m(f17374a, "Unable to add workflow_data to com.amazon.oauth2.options parameter", jSONObject2.toString(), e11);
        }
        return jSONObject.toString();
    }

    public static Region c(Context context) {
        return k.j(context).m(context);
    }

    public static void d(Context context, l[] lVarArr, z1.b<AuthorizeResult, AuthError> bVar) {
        String str = f17374a;
        com.amazon.identity.auth.map.device.utils.a.g(str, context.getPackageName() + " calling getToken");
        String[] strArr = new String[lVarArr.length];
        for (int i10 = 0; i10 < lVarArr.length; i10++) {
            strArr[i10] = lVarArr[i10].getName();
        }
        k.j(context).n(context, strArr, new c(bVar));
    }

    public static boolean e(Context context) {
        if (f17375b == null) {
            f17375b = Boolean.valueOf(h.e(context));
        }
        return f17375b.booleanValue();
    }

    public static void f(Context context, Region region) {
        k.j(context).p(context, region);
    }

    public static void g(Context context, boolean z10) {
        boolean e10 = e(context);
        String str = f17374a;
        com.amazon.identity.auth.map.device.utils.a.g(str, "Changing sandbox mode from " + e10 + " to " + z10);
        if (e10 != z10) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            h(context, new C0197a(countDownLatch));
            try {
                countDownLatch.await();
            } catch (InterruptedException e11) {
                com.amazon.identity.auth.map.device.utils.a.d(f17374a, "Interrupted waiting to sign out. Local auth state may be invalid", e11);
            } catch (Throwable th2) {
                h.j(context, z10);
                throw th2;
            }
            h.j(context, z10);
        }
        f17375b = Boolean.valueOf(z10);
        String str2 = f17374a;
        com.amazon.identity.auth.map.device.utils.a.g(str2, "Sandbox mode changed to: " + z10);
    }

    public static void h(Context context, z1.b<Void, AuthError> bVar) {
        String str = f17374a;
        com.amazon.identity.auth.map.device.utils.a.g(str, context.getPackageName() + " calling signOut");
        k.j(context).f(context, new d(bVar));
    }
}
