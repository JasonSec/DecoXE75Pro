package com.amazon.identity.auth.device.api.authorization;

import android.content.Context;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.appid.d;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class h {

    /* renamed from: a  reason: collision with root package name */
    private com.amazon.identity.auth.device.api.workflow.a f17404a;

    /* renamed from: b  reason: collision with root package name */
    private List<l> f17405b;

    /* renamed from: c  reason: collision with root package name */
    private g f17406c;

    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final h f17407a;

        public b(com.amazon.identity.auth.device.api.workflow.a aVar) throws AuthError {
            if (aVar != null) {
                this.f17407a = new h(aVar);
                return;
            }
            throw new IllegalArgumentException("A RequestContext is necessary for making interactive requests");
        }

        public b a(g gVar) {
            this.f17407a.a(gVar);
            return this;
        }

        public b b(l lVar) {
            this.f17407a.b(lVar);
            return this;
        }

        public b c(l... lVarArr) {
            this.f17407a.c(lVarArr);
            return this;
        }

        public h d() throws AuthError {
            if (this.f17407a.f() == null) {
                throw new AuthError("get token listener has not been registered", AuthError.ERROR_TYPE.ERROR_INVALID_API);
            } else if (this.f17407a.g() != null && !this.f17407a.g().isEmpty()) {
                return this.f17407a;
            } else {
                throw new AuthError("No scopes provided for the get token request", AuthError.ERROR_TYPE.ERROR_INVALID_API);
            }
        }
    }

    private h(com.amazon.identity.auth.device.api.workflow.a aVar) throws AuthError {
        if (aVar != null) {
            this.f17404a = aVar;
            this.f17405b = new ArrayList();
            return;
        }
        throw new IllegalArgumentException("requestContext must be non-null");
    }

    public void a(g gVar) {
        this.f17406c = gVar;
    }

    public void b(l lVar) {
        this.f17405b.add(lVar);
    }

    public void c(l... lVarArr) {
        Collections.addAll(this.f17405b, lVarArr);
    }

    public AppInfo d() {
        return new d().l(e().getPackageName(), e());
    }

    public Context e() {
        return this.f17404a.l();
    }

    public g f() {
        return this.f17406c;
    }

    public List<l> g() {
        return this.f17405b;
    }
}
