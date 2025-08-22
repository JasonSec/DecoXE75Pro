package com.amazon.identity.auth.device.authorization;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.api.authorization.AuthorizeRequest;
import com.amazon.identity.auth.device.appid.d;
import com.amazon.identity.auth.device.authorization.api.AuthzConstants;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.amazon.identity.auth.device.dataobject.RequestedScope;
import com.amazon.identity.auth.device.datastore.i;
import com.amazon.identity.auth.device.endpoint.z;
import com.amazon.identity.auth.device.f;
import com.amazon.identity.auth.device.h;
import com.amazon.identity.auth.device.utils.LWAConstants;
import java.util.List;

public class p extends c {

    /* renamed from: j  reason: collision with root package name */
    private static final String f17580j = "code";

    /* renamed from: k  reason: collision with root package name */
    private static final String f17581k = "scope_data";

    /* renamed from: l  reason: collision with root package name */
    private static final String f17582l = "com.amazon.oauth2.options";
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public static final String f17583m = "com.amazon.identity.auth.device.authorization.p";

    /* renamed from: n  reason: collision with root package name */
    private static final String f17584n = "client_id";

    /* renamed from: h  reason: collision with root package name */
    private r f17585h;

    /* renamed from: i  reason: collision with root package name */
    private i f17586i;

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f17587a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f17588b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ AuthorizeRequest f17589c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Context f17590d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ String f17591e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ String[] f17592f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ a2.b f17593g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ Bundle f17594h;

        /* renamed from: i  reason: collision with root package name */
        final /* synthetic */ AppInfo f17595i;

        a(boolean z10, boolean z11, AuthorizeRequest authorizeRequest, Context context, String str, String[] strArr, a2.b bVar, Bundle bundle, AppInfo appInfo) {
            this.f17587a = z10;
            this.f17588b = z11;
            this.f17589c = authorizeRequest;
            this.f17590d = context;
            this.f17591e = str;
            this.f17592f = strArr;
            this.f17593g = bVar;
            this.f17594h = bundle;
            this.f17595i = appInfo;
        }

        public void run() {
            try {
                if (!this.f17587a) {
                    if (!this.f17588b) {
                        this.f17593g.b(new AuthError("WebView is not allowed for Authorization", AuthError.ERROR_TYPE.ERROR_BAD_PARAM));
                        return;
                    }
                }
                p pVar = p.this;
                AuthorizeRequest authorizeRequest = this.f17589c;
                Context context = this.f17590d;
                pVar.z(authorizeRequest, context, context.getPackageName(), this.f17591e, this.f17592f, this.f17593g, this.f17594h, this.f17595i);
                h.k(this.f17590d, false);
            } catch (AuthError e10) {
                this.f17593g.b(e10);
            }
        }
    }

    class b implements a2.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a2.b f17597a;

        b(a2.b bVar) {
            this.f17597a = bVar;
        }

        /* renamed from: b */
        public void a(AuthError authError) {
            String u10 = p.f17583m;
            com.amazon.identity.auth.map.device.utils.a.c(u10, "Code for Token Exchange Error. " + authError.getMessage());
            a2.b bVar = this.f17597a;
            if (bVar != null) {
                bVar.b(authError);
            }
        }

        /* renamed from: c */
        public void onSuccess(Bundle bundle) {
            com.amazon.identity.auth.map.device.utils.a.g(p.f17583m, "Code for Token Exchange success");
            a2.b bVar = this.f17597a;
            if (bVar != null) {
                bVar.c(bundle);
            }
        }

        /* renamed from: d */
        public void e(Bundle bundle) {
            com.amazon.identity.auth.map.device.utils.a.q(p.f17583m, "Code for Token Exchange Cancel");
            a2.b bVar = this.f17597a;
            if (bVar != null) {
                bVar.d(bundle);
            }
        }
    }

    class c extends com.amazon.identity.auth.device.utils.c<Bundle> {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String[] f17599c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Bundle f17600d;

        c(String[] strArr, Bundle bundle) {
            this.f17599c = strArr;
            this.f17600d = bundle;
        }

        /* access modifiers changed from: protected */
        /* renamed from: c */
        public Bundle a(Context context, a aVar) throws AuthError, RemoteException {
            return p.A(context, this.f17599c, aVar, this.f17600d);
        }
    }

    public p() {
        this(new r());
    }

    public p(r rVar) {
        this.f17586i = i.f();
        this.f17585h = rVar;
    }

    /* access modifiers changed from: private */
    public static Bundle A(Context context, String[] strArr, a aVar, Bundle bundle) throws AuthError, RemoteException {
        Bundle j02 = aVar.j0(bundle, context.getPackageName(), strArr);
        if (j02 != null) {
            j02.setClassLoader(context.getClassLoader());
        }
        return j02;
    }

    private Bundle B(Bundle bundle) throws AuthError {
        Bundle bundle2;
        if (bundle.getBoolean(AuthzConstants.BUNDLE_KEY.GET_AUTH_CODE.val, false)) {
            String string = bundle.getString(AuthzConstants.BUNDLE_KEY.CODE_CHALLENGE.val);
            String string2 = bundle.getString(AuthzConstants.BUNDLE_KEY.CODE_CHALLENGE_METHOD.val);
            if (!TextUtils.isEmpty(string)) {
                bundle2 = new Bundle();
                bundle2.putString(i.f17528i, string);
                bundle2.putString(i.f17529j, string2);
            } else {
                throw new AuthError("Must provide code challenge parameter.", AuthError.ERROR_TYPE.ERROR_MISSING_CODE_CHALLENGE);
            }
        } else {
            bundle2 = this.f17586i.g();
        }
        AuthzConstants.BUNDLE_KEY bundle_key = AuthzConstants.BUNDLE_KEY.SCOPE_DATA;
        if (bundle.getString(bundle_key.val) != null) {
            bundle2.putString(f17581k, bundle.getString(bundle_key.val));
        }
        AuthzConstants.BUNDLE_KEY bundle_key2 = AuthzConstants.BUNDLE_KEY.X_AMAZON_OPTIONS;
        if (bundle.getString(bundle_key2.val) != null) {
            bundle2.putString(f17582l, bundle.getString(bundle_key2.val));
        }
        bundle2.putString("client_id", bundle.getString(AuthzConstants.BUNDLE_KEY.CLIENT_ID.val));
        return bundle2;
    }

    private void C(Context context, String str, String str2, Bundle bundle, Bundle bundle2, a2.b bVar) {
        c(context, str, str2, bundle, false, (String) null, new z(), new d(), bundle2, new b(bVar));
    }

    private Bundle D(Context context, String[] strArr, Bundle bundle) throws AuthError {
        Bundle bundle2 = (Bundle) new c(strArr, bundle).b(context, this.f17585h);
        return bundle2 != null ? bundle2 : new Bundle();
    }

    /* access modifiers changed from: private */
    public void z(AuthorizeRequest authorizeRequest, Context context, String str, String str2, String[] strArr, a2.b bVar, Bundle bundle, AppInfo appInfo) throws AuthError {
        bundle.getBundle(AuthzConstants.BUNDLE_KEY.EXTRA_URL_PARAMS.val).remove("client_id");
        d dVar = new d(authorizeRequest, str2, strArr, bundle, appInfo, bVar);
        Context context2 = context;
        f.c().b(dVar, context);
    }

    public void w(Context context, String str, String str2, String str3, String[] strArr, boolean z10, z zVar, a2.b bVar) throws AuthError {
        y((AuthorizeRequest) null, context, str, str2, str3, strArr, z10, zVar, bVar, Bundle.EMPTY);
    }

    public void x(Context context, String str, String str2, String str3, String[] strArr, boolean z10, z zVar, a2.b bVar, Bundle bundle) throws AuthError {
        y((AuthorizeRequest) null, context, str, str2, str3, strArr, z10, zVar, bVar, bundle);
    }

    public void y(AuthorizeRequest authorizeRequest, Context context, String str, String str2, String str3, String[] strArr, boolean z10, z zVar, a2.b bVar, Bundle bundle) throws AuthError {
        Context context2 = context;
        String str4 = str2;
        a2.b bVar2 = bVar;
        Bundle bundle2 = bundle;
        if (!com.amazon.identity.auth.device.thread.d.b()) {
            AppInfo l10 = new d().l(str, context2);
            List<RequestedScope> b10 = zVar.b(context2);
            String[] e10 = c.e(context2, strArr, b10);
            boolean z11 = bundle2.getBoolean(AuthzConstants.BUNDLE_KEY.SANDBOX.val, false);
            Bundle bundle3 = Bundle.EMPTY;
            if (bundle2 == bundle3) {
                bundle2 = new Bundle();
            }
            Bundle bundle4 = bundle2;
            bundle4.putBoolean(AuthzConstants.BUNDLE_KEY.CHECK_API_KEY.val, false);
            bundle4.putBoolean(AuthzConstants.BUNDLE_KEY.RETURN_CODE.val, true);
            bundle4.putString(LWAConstants.AUTHORIZE_BUNDLE_KEY.REGION.val, com.amazon.identity.auth.device.api.authorization.a.c(context).getStringValue());
            bundle4.putString(AuthzConstants.BUNDLE_KEY.CLIENT_ID.val, str4);
            bundle4.putString(AuthzConstants.BUNDLE_KEY.SDK_VERSION.val, "LWAAndroidSDK3.0.6");
            try {
                bundle4.putBundle(AuthzConstants.BUNDLE_KEY.EXTRA_URL_PARAMS.val, B(bundle4));
                if (!z11 && (h.f(context) || b10 == null || b10.size() == 0)) {
                    bundle3 = D(context2, e10, bundle4);
                }
                if (!bundle3.containsKey("code") || TextUtils.isEmpty(bundle3.getString("code"))) {
                    if (bundle3.containsKey(AuthError.AUTH_ERROR_EXECEPTION) || bundle3.containsKey(AuthzConstants.BUNDLE_KEY.AUTHORIZE.val) || bundle3.containsKey(AuthzConstants.BUNDLE_KEY.CAUSE_ID.val)) {
                        bundle3.setClassLoader(context.getClassLoader());
                        if (bundle3.containsKey(AuthzConstants.BUNDLE_KEY.CAUSE_ID.val)) {
                            bVar2.d(bundle3);
                        } else if (bundle3.containsKey(AuthError.AUTH_ERROR_EXECEPTION)) {
                            bVar2.b(AuthError.extractError(bundle3));
                        } else {
                            com.amazon.identity.auth.device.datastore.h.c(context);
                            Bundle bundle5 = new Bundle();
                            bundle5.putString(AuthzConstants.BUNDLE_KEY.AUTHORIZE.val, "authorized via service");
                            bVar2.c(bundle5);
                        }
                    } else {
                        i.u(context).b();
                        new Handler(Looper.getMainLooper()).post(new a(z10, z11, authorizeRequest, context, str2, e10, bVar, bundle4, l10));
                    }
                } else if (bundle4.getBoolean(AuthzConstants.BUNDLE_KEY.GET_AUTH_CODE.val, false)) {
                    c.r(bundle3.getString("code"), str4, str3, bVar2);
                } else {
                    C(context, str, this.f17586i.e(), bundle3, bundle4, bVar);
                    h.k(context2, true);
                }
            } catch (AuthError e11) {
                bVar2.b(e11);
            }
        } else {
            com.amazon.identity.auth.map.device.utils.a.c(f17583m, "authorize started on main thread");
            throw new IllegalStateException("authorize started on main thread");
        }
    }
}
