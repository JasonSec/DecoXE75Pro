package com.amazon.identity.auth.device.authorization.api;

import a2.b;
import android.content.Context;
import android.os.Bundle;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.api.authorization.AuthorizeRequest;
import com.amazon.identity.auth.device.appid.d;
import com.amazon.identity.auth.device.authorization.api.AuthzConstants;
import com.amazon.identity.auth.device.authorization.k;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import java.util.concurrent.Future;

public class a {

    /* renamed from: c  reason: collision with root package name */
    private static final String f17473c = "com.amazon.identity.auth.device.authorization.api.a";

    /* renamed from: d  reason: collision with root package name */
    private static final d f17474d = new d();

    /* renamed from: a  reason: collision with root package name */
    private String f17475a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f17476b;

    public a(Context context, Bundle bundle) {
        String str = f17473c;
        com.amazon.identity.auth.map.device.utils.a.l(str, "AmazonAuthorizationManager:sdkVer=3.0.6 libVer=3.5.8", "options=" + bundle);
        if (context != null) {
            this.f17476b = context;
            if (bundle == null) {
                com.amazon.identity.auth.map.device.utils.a.g(str, "Options bundle is null");
            }
            AppInfo l10 = f17474d.l(context.getPackageName(), context);
            if (l10 == null || l10.G() == null) {
                throw new IllegalArgumentException("Invalid API Key");
            }
            this.f17475a = l10.G();
            if (bundle != null) {
                com.amazon.identity.auth.device.api.authorization.a.g(context, bundle.getBoolean(AuthzConstants.BUNDLE_KEY.SANDBOX.val, false));
                return;
            }
            return;
        }
        throw new IllegalArgumentException("context must not be null!");
    }

    private boolean i() {
        return k.j(this.f17476b).o(this.f17476b);
    }

    @Deprecated
    public Future<Bundle> a(String[] strArr, Bundle bundle, b bVar) {
        return k.j(this.f17476b).e((AuthorizeRequest) null, this.f17476b, strArr, bundle, bVar);
    }

    @Deprecated
    public Future<Bundle> b(c2.a aVar) {
        return k.j(this.f17476b).f(this.f17476b, aVar);
    }

    public String c() throws AuthError {
        if (i()) {
            String str = f17473c;
            com.amazon.identity.auth.map.device.utils.a.g(str, this.f17476b.getPackageName() + " calling getAppId");
            AppInfo l10 = new d().l(this.f17476b.getPackageName(), this.f17476b);
            if (l10 == null) {
                return null;
            }
            return l10.u();
        }
        throw new AuthError("APIKey is invalid", AuthError.ERROR_TYPE.ERROR_ACCESS_DENIED);
    }

    public String d() throws AuthError {
        if (i()) {
            String str = f17473c;
            com.amazon.identity.auth.map.device.utils.a.g(str, this.f17476b.getPackageName() + " calling getAppId");
            AppInfo l10 = new d().l(this.f17476b.getPackageName(), this.f17476b);
            if (l10 == null) {
                return null;
            }
            return l10.v();
        }
        throw new AuthError("APIKey is invalid", AuthError.ERROR_TYPE.ERROR_ACCESS_DENIED);
    }

    @Deprecated
    public String e() {
        return k.j(this.f17476b).i();
    }

    @Deprecated
    public Future<Bundle> f(c2.a aVar) {
        return k.j(this.f17476b).k(this.f17476b, (Bundle) null, aVar);
    }

    @Deprecated
    public String g() throws AuthError {
        return k.j(this.f17476b).l(this.f17476b);
    }

    @Deprecated
    public Future<Bundle> h(String[] strArr, c2.a aVar) {
        return k.j(this.f17476b).n(this.f17476b, strArr, aVar);
    }
}
