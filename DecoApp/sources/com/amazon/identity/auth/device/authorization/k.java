package com.amazon.identity.auth.device.authorization;

import android.content.Context;
import android.os.Bundle;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.api.authorization.AuthorizeRequest;
import com.amazon.identity.auth.device.api.authorization.Region;
import com.amazon.identity.auth.device.authorization.api.AuthzConstants;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.amazon.identity.auth.device.datastore.h;
import com.amazon.identity.auth.device.endpoint.z;
import java.util.Arrays;
import java.util.concurrent.Future;

public class k {

    /* renamed from: c  reason: collision with root package name */
    private static final String f17539c = "com.amazon.identity.auth.device.authorization.k";

    /* renamed from: d  reason: collision with root package name */
    private static final com.amazon.identity.auth.device.appid.d f17540d = new com.amazon.identity.auth.device.appid.d();
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public static final z f17541e = new z();

    /* renamed from: f  reason: collision with root package name */
    private static k f17542f;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public String f17543a;

    /* renamed from: b  reason: collision with root package name */
    private AppInfo f17544b;

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f17545a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ a2.b f17546b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Bundle f17547c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ AuthorizeRequest f17548d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ String[] f17549e;

        a(Context context, a2.b bVar, Bundle bundle, AuthorizeRequest authorizeRequest, String[] strArr) {
            this.f17545a = context;
            this.f17546b = bVar;
            this.f17547c = bundle;
            this.f17548d = authorizeRequest;
            this.f17549e = strArr;
        }

        public void run() {
            if (!k.this.o(this.f17545a)) {
                this.f17546b.b(new AuthError("APIKey is invalid", AuthError.ERROR_TYPE.ERROR_ACCESS_DENIED));
                return;
            }
            Bundle bundle = this.f17547c == null ? new Bundle() : new Bundle(this.f17547c);
            AuthzConstants.BUNDLE_KEY bundle_key = AuthzConstants.BUNDLE_KEY.SANDBOX;
            if (!bundle.containsKey(bundle_key.val)) {
                bundle.putBoolean(bundle_key.val, com.amazon.identity.auth.device.api.authorization.a.e(this.f17545a));
            }
            p pVar = new p();
            try {
                AuthorizeRequest authorizeRequest = this.f17548d;
                Context context = this.f17545a;
                pVar.y(authorizeRequest, context, context.getPackageName(), k.this.f17543a, k.this.l(this.f17545a), this.f17549e, true, k.f17541e, this.f17546b, bundle);
            } catch (AuthError e10) {
                this.f17546b.b(e10);
            }
        }
    }

    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f17551a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ com.amazon.identity.auth.device.thread.a f17552b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String[] f17553c;

        class a implements c2.a {
            a() {
            }

            /* renamed from: b */
            public void a(AuthError authError) {
                b.this.f17552b.a(authError);
            }

            /* renamed from: c */
            public void onSuccess(Bundle bundle) {
                b.this.f17552b.onSuccess(bundle);
            }
        }

        b(Context context, com.amazon.identity.auth.device.thread.a aVar, String[] strArr) {
            this.f17551a = context;
            this.f17552b = aVar;
            this.f17553c = strArr;
        }

        public void run() {
            try {
                if (!k.this.o(this.f17551a)) {
                    this.f17552b.a(new AuthError("APIKey is invalid", AuthError.ERROR_TYPE.ERROR_ACCESS_DENIED));
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean(AuthzConstants.BUNDLE_KEY.SANDBOX.val, com.amazon.identity.auth.device.api.authorization.a.e(this.f17551a));
                Context context = this.f17551a;
                s.c(context, context.getPackageName(), k.this.f17543a, this.f17553c, new a(), new com.amazon.identity.auth.device.appid.d(), bundle);
            } catch (AuthError e10) {
                this.f17552b.a(e10);
            }
        }
    }

    class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f17556a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ com.amazon.identity.auth.device.thread.a f17557b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Bundle f17558c;

        class a implements c2.a {
            a() {
            }

            /* renamed from: b */
            public void a(AuthError authError) {
                c.this.f17557b.a(authError);
            }

            /* renamed from: c */
            public void onSuccess(Bundle bundle) {
                c.this.f17557b.onSuccess(bundle);
            }
        }

        c(Context context, com.amazon.identity.auth.device.thread.a aVar, Bundle bundle) {
            this.f17556a = context;
            this.f17557b = aVar;
            this.f17558c = bundle;
        }

        public void run() {
            if (!k.this.o(this.f17556a)) {
                this.f17557b.a(new AuthError("APIKey is invalid", AuthError.ERROR_TYPE.ERROR_ACCESS_DENIED));
                return;
            }
            Bundle bundle = this.f17558c == null ? new Bundle() : new Bundle(this.f17558c);
            AuthzConstants.BUNDLE_KEY bundle_key = AuthzConstants.BUNDLE_KEY.SANDBOX;
            if (!bundle.containsKey(bundle_key.val)) {
                bundle.putBoolean(bundle_key.val, com.amazon.identity.auth.device.api.authorization.a.e(this.f17556a));
            }
            Context context = this.f17556a;
            m.k(context, context.getPackageName(), bundle, new a());
        }
    }

    class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f17561a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ com.amazon.identity.auth.device.thread.a f17562b;

        d(Context context, com.amazon.identity.auth.device.thread.a aVar) {
            this.f17561a = context;
            this.f17562b = aVar;
        }

        public void run() {
            if (!k.this.o(this.f17561a)) {
                this.f17562b.a(new AuthError("APIKey is invalid", AuthError.ERROR_TYPE.ERROR_ACCESS_DENIED));
                return;
            }
            AuthError c10 = k.this.h(this.f17561a);
            AuthError d10 = k.this.g(this.f17561a);
            h.c(this.f17561a);
            if (c10 == null && d10 == null) {
                this.f17562b.onSuccess(new Bundle());
            } else if (c10 != null) {
                this.f17562b.a(c10);
            } else if (d10 != null) {
                this.f17562b.a(d10);
            }
        }
    }

    public k(Context context) {
        AppInfo l10 = f17540d.l(context.getPackageName(), context);
        this.f17544b = l10;
        if (l10 == null || l10.G() == null) {
            throw new IllegalArgumentException("Invalid API Key");
        }
        this.f17543a = this.f17544b.G();
    }

    /* access modifiers changed from: private */
    public AuthError g(Context context) {
        try {
            h.e(context);
            return null;
        } catch (AuthError e10) {
            return e10;
        }
    }

    /* access modifiers changed from: private */
    public AuthError h(Context context) {
        try {
            Bundle bundle = new Bundle();
            bundle.putBoolean(AuthzConstants.BUNDLE_KEY.SANDBOX.val, com.amazon.identity.auth.device.api.authorization.a.e(context));
            s.b(context, this.f17544b, bundle);
            return null;
        } catch (AuthError e10) {
            return e10;
        }
    }

    public static k j(Context context) {
        if (f17542f == null) {
            synchronized (k.class) {
                if (f17542f == null) {
                    f17542f = new k(context);
                }
            }
        }
        return f17542f;
    }

    public Future<Bundle> e(AuthorizeRequest authorizeRequest, Context context, String[] strArr, Bundle bundle, a2.b bVar) {
        if (strArr == null || strArr.length == 0) {
            throw new IllegalArgumentException("scopes must not be null or empty!");
        }
        String str = f17539c;
        com.amazon.identity.auth.map.device.utils.a.g(str, context.getPackageName() + " calling authorize: scopes=" + Arrays.toString(strArr));
        com.amazon.identity.auth.device.thread.d.f17936b.execute(new a(context, bVar, bundle, authorizeRequest, strArr));
        return null;
    }

    public Future<Bundle> f(Context context, c2.a aVar) {
        com.amazon.identity.auth.device.thread.a aVar2 = new com.amazon.identity.auth.device.thread.a(aVar);
        String str = f17539c;
        com.amazon.identity.auth.map.device.utils.a.g(str, context.getPackageName() + " calling clearAuthorizationState");
        com.amazon.identity.auth.device.thread.d.f17936b.execute(new d(context, aVar2));
        return aVar2;
    }

    public String i() {
        return this.f17543a;
    }

    public Future<Bundle> k(Context context, Bundle bundle, c2.a aVar) {
        String str = f17539c;
        com.amazon.identity.auth.map.device.utils.a.g(str, context.getPackageName() + " calling getProfile");
        com.amazon.identity.auth.device.thread.a aVar2 = new com.amazon.identity.auth.device.thread.a(aVar);
        com.amazon.identity.auth.device.thread.d.f17936b.execute(new c(context, aVar2, bundle));
        return aVar2;
    }

    public String l(Context context) {
        return f17540d.q(context);
    }

    public Region m(Context context) {
        Region c10 = com.amazon.identity.auth.device.h.c(context);
        return Region.AUTO == c10 ? com.amazon.identity.auth.device.env.b.a(context, this.f17544b).h() : c10;
    }

    public Future<Bundle> n(Context context, String[] strArr, c2.a aVar) {
        if (strArr == null || strArr.length == 0) {
            throw new IllegalArgumentException("scopes must not be null or empty!");
        }
        String str = f17539c;
        com.amazon.identity.auth.map.device.utils.a.g(str, context.getPackageName() + " calling getToken: scopes=" + Arrays.toString(strArr));
        com.amazon.identity.auth.device.thread.a aVar2 = new com.amazon.identity.auth.device.thread.a(aVar);
        com.amazon.identity.auth.device.thread.d.f17936b.execute(new b(context, aVar2, strArr));
        return aVar2;
    }

    public boolean o(Context context) {
        return f17540d.i(context) && this.f17543a != null;
    }

    public void p(Context context, Region region) {
        if (com.amazon.identity.auth.device.utils.a.a() != region) {
            com.amazon.identity.auth.device.h.i(context, region);
            com.amazon.identity.auth.device.utils.a.b(region);
        }
    }
}
