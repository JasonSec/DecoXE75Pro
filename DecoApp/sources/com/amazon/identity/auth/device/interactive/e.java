package com.amazon.identity.auth.device.interactive;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.amazon.identity.auth.device.api.workflow.ListenerNotFoundException;
import com.amazon.identity.auth.device.interactive.d;
import com.amazon.identity.auth.device.workflow.WorkflowCancellation;

public abstract class e<T extends d<S, U, V>, S, U, V> implements c, d<S, U, V> {

    /* renamed from: a  reason: collision with root package name */
    private com.amazon.identity.auth.device.api.workflow.a f17906a;

    public static abstract class a<W extends e<?, ?, ?, ?>> {

        /* renamed from: a  reason: collision with root package name */
        protected com.amazon.identity.auth.device.api.workflow.a f17907a;

        public a(com.amazon.identity.auth.device.api.workflow.a aVar) {
            if (aVar != null) {
                this.f17907a = aVar;
                return;
            }
            throw new IllegalArgumentException("A RequestContext is necessary for making interactive requests");
        }

        public abstract W a();
    }

    public e(com.amazon.identity.auth.device.api.workflow.a aVar) {
        q(aVar);
    }

    private d<S, U, V> k() {
        return this.f17906a.k(this);
    }

    public void a(V v10) {
        k().a(v10);
    }

    public void e(U u10) {
        k().e(u10);
    }

    public void f(Context context, InteractiveRequestRecord interactiveRequestRecord, WorkflowCancellation workflowCancellation) {
        k().f(context, interactiveRequestRecord, workflowCancellation);
    }

    public void g(Context context, InteractiveRequestRecord interactiveRequestRecord, Uri uri) {
        k().g(context, interactiveRequestRecord, uri);
    }

    public void i(Context context, InteractiveRequestRecord interactiveRequestRecord, Exception exc) {
        k().i(context, interactiveRequestRecord, exc);
    }

    public void j() throws ListenerNotFoundException {
        this.f17906a.d(this);
    }

    public Context l() {
        return this.f17906a.l();
    }

    public abstract Class<T> m();

    public com.amazon.identity.auth.device.api.workflow.a n() {
        return this.f17906a;
    }

    public Bundle o() {
        return null;
    }

    public void onSuccess(S s10) {
        k().onSuccess(s10);
    }

    public boolean p() {
        return this.f17906a.p();
    }

    public void q(com.amazon.identity.auth.device.api.workflow.a aVar) {
        if (aVar != null) {
            this.f17906a = aVar;
            return;
        }
        throw new IllegalArgumentException("requestContext must be non-null");
    }
}
