package com.amazon.identity.auth.device;

import android.content.Context;
import android.net.Uri;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.endpoint.x;
import com.amazon.identity.auth.device.utils.LWAConstants;
import com.amazon.identity.auth.map.device.utils.a;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public final class f {

    /* renamed from: c  reason: collision with root package name */
    public static final String f17874c = "state";

    /* renamed from: d  reason: collision with root package name */
    public static final String f17875d = "clientRequestId";

    /* renamed from: e  reason: collision with root package name */
    private static final String f17876e = "com.amazon.identity.auth.device.f";

    /* renamed from: f  reason: collision with root package name */
    private static final int f17877f = 10;

    /* renamed from: g  reason: collision with root package name */
    private static f f17878g;

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, a> f17879a;

    /* renamed from: b  reason: collision with root package name */
    private final d f17880b;

    private f() {
        this(new d());
    }

    public f(d dVar) {
        this.f17879a = Collections.synchronizedMap(new LinkedHashMap(10));
        this.f17880b = dVar;
    }

    private void a() {
        while (this.f17879a.size() >= 10) {
            synchronized (this.f17879a) {
                String next = this.f17879a.keySet().iterator().next();
                String str = f17876e;
                a.a(str, "Purging active request " + next);
                this.f17879a.remove(next);
                g.a().d(next);
            }
        }
    }

    public static synchronized f c() {
        f fVar;
        synchronized (f.class) {
            if (f17878g == null) {
                f17878g = new f();
            }
            fVar = f17878g;
        }
        return fVar;
    }

    public static String e(Uri uri) throws AuthError {
        String str = new x(uri).a().get("clientRequestId");
        if (str != null) {
            return str;
        }
        throw new AuthError(String.format("Response does not have a requestId: %s", new Object[]{uri.toString()}), AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE);
    }

    public static boolean h(Uri uri) throws AuthError {
        return new x(uri).a().get(LWAConstants.f17943b) != null;
    }

    public static void i(f fVar) {
        f17878g = fVar;
    }

    public void b(a aVar, Context context) throws AuthError {
        String str = f17876e;
        a.a(str, "Executing request " + aVar.e());
        if (aVar.a()) {
            aVar.h();
            a();
            this.f17879a.put(aVar.e(), aVar);
            this.f17880b.b(aVar, aVar.f(context), context);
            return;
        }
        throw new AuthError(String.format("Reached maximum attempts for the request: %s", new Object[]{aVar.e()}), AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE);
    }

    public com.amazon.identity.auth.device.api.workflow.a d(String str) {
        a aVar = this.f17879a.get(str);
        if (aVar == null || aVar.d() == null) {
            return null;
        }
        return aVar.d().n();
    }

    public boolean f(Uri uri, Context context) throws AuthError {
        return g(uri, context, (com.amazon.identity.auth.device.api.workflow.a) null);
    }

    public boolean g(Uri uri, Context context, com.amazon.identity.auth.device.api.workflow.a aVar) throws AuthError {
        String e10 = e(uri);
        String str = f17876e;
        a.l(str, "Handling response for request " + e10, "uri=" + uri.toString());
        a remove = this.f17879a.remove(e10);
        if (remove == null) {
            return false;
        }
        if (aVar != null) {
            remove.d().q(aVar);
        }
        if (remove.g(uri, context)) {
            return true;
        }
        a.a(str, "Retrying request " + e10);
        b(remove, context);
        return true;
    }
}
