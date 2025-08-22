package com.amazon.identity.auth.device.thread;

import a2.b;
import android.os.Bundle;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.authorization.api.AuthzConstants;

public class a extends c implements b {
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public static final String f17925h = "com.amazon.identity.auth.device.thread.a";

    /* renamed from: g  reason: collision with root package name */
    private Bundle f17926g;

    /* renamed from: com.amazon.identity.auth.device.thread.a$a  reason: collision with other inner class name */
    class C0202a implements b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c2.a f17927a;

        C0202a(c2.a aVar) {
            this.f17927a = aVar;
        }

        /* renamed from: b */
        public void a(AuthError authError) {
            c2.a aVar = this.f17927a;
            if (aVar != null) {
                aVar.b(authError);
            }
        }

        /* renamed from: c */
        public void onSuccess(Bundle bundle) {
            c2.a aVar = this.f17927a;
            if (aVar != null) {
                aVar.c(bundle);
            }
        }

        /* renamed from: d */
        public void e(Bundle bundle) {
            com.amazon.identity.auth.map.device.utils.a.q(a.f17925h, "onCancel called in for APIListener");
        }
    }

    public a() {
        this((b) null);
    }

    public a(b bVar) {
        super(bVar);
    }

    public a(c2.a aVar) {
        super(new C0202a(aVar));
    }

    /* renamed from: d */
    public void e(Bundle bundle) {
        this.f17926g = bundle;
        bundle.putSerializable(AuthzConstants.BUNDLE_KEY.FUTURE.val, AuthzConstants.FUTURE_TYPE.CANCEL);
        this.f17932b.countDown();
        this.f17931a.d(this.f17926g);
    }

    /* access modifiers changed from: protected */
    public Bundle h() {
        Bundle bundle = this.f17926g;
        return bundle != null ? bundle : super.h();
    }
}
