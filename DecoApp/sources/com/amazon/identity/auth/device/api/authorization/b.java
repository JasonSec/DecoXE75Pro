package com.amazon.identity.auth.device.api.authorization;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.authorization.api.AuthzConstants;
import com.amazon.identity.auth.device.authorization.f;
import com.amazon.identity.auth.device.interactive.InteractiveRequestRecord;
import com.amazon.identity.auth.device.interactive.d;
import com.amazon.identity.auth.device.utils.LWAConstants;
import com.amazon.identity.auth.device.workflow.WorkflowCancellation;

public abstract class b implements d<AuthorizeResult, AuthCancellation, AuthError> {

    /* renamed from: a  reason: collision with root package name */
    private static final String f17381a = "com.amazon.identity.auth.device.api.authorization.b";

    class a implements a2.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f17382a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f17383b;

        a(Context context, boolean z10) {
            this.f17382a = context;
            this.f17383b = z10;
        }

        /* renamed from: b */
        public void a(AuthError authError) {
            b.this.a(authError);
        }

        /* renamed from: c */
        public void onSuccess(Bundle bundle) {
            b.k(this.f17382a, bundle, b.this, this.f17383b);
        }

        /* renamed from: d */
        public void e(Bundle bundle) {
            b.this.e(new AuthCancellation(bundle));
        }
    }

    /* renamed from: com.amazon.identity.auth.device.api.authorization.b$b  reason: collision with other inner class name */
    static class C0198b implements z1.b<User, AuthError> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d f17385a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Bundle f17386b;

        C0198b(d dVar, Bundle bundle) {
            this.f17385a = dVar;
            this.f17386b = bundle;
        }

        /* renamed from: b */
        public void a(AuthError authError) {
            this.f17385a.a(authError);
        }

        /* renamed from: f */
        public void onSuccess(User user) {
            this.f17385a.onSuccess(new AuthorizeResult(this.f17386b, user));
        }
    }

    static void j(Context context, Bundle bundle, d<AuthorizeResult, AuthCancellation, AuthError> dVar) {
        com.amazon.identity.auth.map.device.utils.a.g(f17381a, "Fetching User as part of authorize request");
        User.c(context, new C0198b(dVar, bundle));
    }

    static void k(Context context, Bundle bundle, d<AuthorizeResult, AuthCancellation, AuthError> dVar, boolean z10) {
        if (bundle.getString(AuthzConstants.BUNDLE_KEY.AUTHORIZATION_CODE.val) != null || !z10) {
            dVar.onSuccess(new AuthorizeResult(bundle));
        } else {
            j(context, bundle, dVar);
        }
    }

    /* renamed from: b */
    public abstract void a(AuthError authError);

    public final void f(Context context, InteractiveRequestRecord interactiveRequestRecord, WorkflowCancellation workflowCancellation) {
        com.amazon.identity.auth.map.device.utils.a.c(f17381a, "Unexpected invocation of onRequestCancel");
    }

    public final void g(Context context, InteractiveRequestRecord interactiveRequestRecord, Uri uri) {
        Bundle c10 = interactiveRequestRecord.c();
        f.b(context, uri, c10.getStringArray("requestedScopes"), true, new a(context, c10.getBoolean("shouldReturnUserData")));
    }

    public final String h() {
        return LWAConstants.f17944c;
    }

    public final void i(Context context, InteractiveRequestRecord interactiveRequestRecord, Exception exc) {
        if (exc instanceof AuthError) {
            a((AuthError) exc);
        } else {
            a(new AuthError("Could not complete the authorization request", exc, AuthError.ERROR_TYPE.ERROR_UNKNOWN));
        }
    }

    /* renamed from: l */
    public abstract void e(AuthCancellation authCancellation);

    /* renamed from: m */
    public abstract void onSuccess(AuthorizeResult authorizeResult);
}
