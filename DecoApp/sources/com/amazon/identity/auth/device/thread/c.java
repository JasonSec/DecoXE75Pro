package com.amazon.identity.auth.device.thread;

import a2.b;
import android.os.Bundle;
import c2.a;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.authorization.api.AuthzConstants;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class c implements Future<Bundle>, a {

    /* renamed from: e  reason: collision with root package name */
    private static final String f17929e = "Cannot call get on the main thread, unless you want ANRs";

    /* renamed from: f  reason: collision with root package name */
    private static final String f17930f = "com.amazon.identity.auth.device.thread.c";

    /* renamed from: a  reason: collision with root package name */
    protected final b f17931a;

    /* renamed from: b  reason: collision with root package name */
    protected final CountDownLatch f17932b;

    /* renamed from: c  reason: collision with root package name */
    protected Bundle f17933c;

    /* renamed from: d  reason: collision with root package name */
    protected AuthError f17934d;

    public c() {
        this((b) null);
    }

    public c(b bVar) {
        this.f17931a = bVar == null ? new b() : bVar;
        this.f17932b = new CountDownLatch(1);
    }

    private void i() {
        if (d.b()) {
            com.amazon.identity.auth.map.device.utils.a.c(f17930f, f17929e);
            throw new IllegalStateException(f17929e);
        }
    }

    /* renamed from: b */
    public void a(AuthError authError) {
        this.f17934d = authError;
        this.f17932b.countDown();
        this.f17931a.b(authError);
    }

    /* renamed from: c */
    public void onSuccess(Bundle bundle) {
        this.f17933c = bundle;
        if (bundle == null) {
            com.amazon.identity.auth.map.device.utils.a.q(f17930f, "Null Response");
            this.f17933c = new Bundle();
        }
        this.f17933c.putSerializable(AuthzConstants.BUNDLE_KEY.FUTURE.val, AuthzConstants.FUTURE_TYPE.SUCCESS);
        this.f17932b.countDown();
        this.f17931a.c(bundle);
    }

    public boolean cancel(boolean z10) {
        return false;
    }

    /* renamed from: f */
    public Bundle get() throws InterruptedException, ExecutionException {
        i();
        com.amazon.identity.auth.map.device.utils.a.g(f17930f, "Running get on Future");
        this.f17932b.await();
        return h();
    }

    /* renamed from: g */
    public Bundle get(long j10, TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        i();
        String str = f17930f;
        com.amazon.identity.auth.map.device.utils.a.g(str, "Running get on Future with timeout=" + j10 + "unit=" + timeUnit.name());
        this.f17932b.await(j10, timeUnit);
        return h();
    }

    /* access modifiers changed from: protected */
    public Bundle h() {
        AuthError authError = this.f17934d;
        if (authError == null) {
            return this.f17933c;
        }
        Bundle errorBundle = AuthError.getErrorBundle(authError);
        errorBundle.putSerializable(AuthzConstants.BUNDLE_KEY.FUTURE.val, AuthzConstants.FUTURE_TYPE.ERROR);
        return errorBundle;
    }

    public boolean isCancelled() {
        return false;
    }

    public boolean isDone() {
        return this.f17932b.getCount() == 0;
    }
}
