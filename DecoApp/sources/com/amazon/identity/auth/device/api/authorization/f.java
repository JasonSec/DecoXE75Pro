package com.amazon.identity.auth.device.api.authorization;

import android.content.Context;
import com.amazon.identity.auth.device.CodePairError;
import com.amazon.identity.auth.device.appid.d;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class f {

    /* renamed from: a  reason: collision with root package name */
    private com.amazon.identity.auth.device.api.workflow.a f17400a;

    /* renamed from: b  reason: collision with root package name */
    private List<l> f17401b;

    /* renamed from: c  reason: collision with root package name */
    private c f17402c;

    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final f f17403a;

        public b(com.amazon.identity.auth.device.api.workflow.a aVar) {
            if (aVar != null) {
                this.f17403a = new f(aVar);
                return;
            }
            throw new IllegalArgumentException("A RequestContext is necessary for making interactive requests");
        }

        public b a(c cVar) {
            this.f17403a.a(cVar);
            return this;
        }

        public b b(l lVar) {
            this.f17403a.b(lVar);
            return this;
        }

        public b c(l... lVarArr) {
            this.f17403a.c(lVarArr);
            return this;
        }

        public f d() throws CodePairError {
            if (this.f17403a.f() == null) {
                throw new CodePairError("create code pair listener has not been registered", CodePairError.ERROR_TYPE.ERROR_INVALID_API);
            } else if (this.f17403a.g() != null && !this.f17403a.g().isEmpty()) {
                return this.f17403a;
            } else {
                throw new CodePairError("No scopes provided for the create code pair request", CodePairError.ERROR_TYPE.ERROR_INVALID_API);
            }
        }
    }

    private f(com.amazon.identity.auth.device.api.workflow.a aVar) {
        if (aVar != null) {
            this.f17400a = aVar;
            this.f17401b = new ArrayList();
            return;
        }
        throw new IllegalArgumentException("requestContext must be non-null");
    }

    public void a(c cVar) {
        this.f17402c = cVar;
    }

    public void b(l lVar) {
        this.f17401b.add(lVar);
    }

    public void c(l... lVarArr) {
        Collections.addAll(this.f17401b, lVarArr);
    }

    public AppInfo d() {
        return new d().l(e().getPackageName(), e());
    }

    public Context e() {
        return this.f17400a.l();
    }

    public c f() {
        return this.f17402c;
    }

    public List<l> g() {
        return this.f17401b;
    }
}
