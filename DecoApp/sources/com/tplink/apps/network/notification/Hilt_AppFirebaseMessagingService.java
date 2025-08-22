package com.tplink.apps.network.notification;

import androidx.annotation.CallSuper;
import com.google.firebase.messaging.FirebaseMessagingService;
import dagger.hilt.android.internal.managers.k;
import dl.c;
import dl.g;

public abstract class Hilt_AppFirebaseMessagingService extends FirebaseMessagingService implements c {

    /* renamed from: a  reason: collision with root package name */
    private volatile k f44641a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f44642b = new Object();

    /* renamed from: c  reason: collision with root package name */
    private boolean f44643c = false;

    Hilt_AppFirebaseMessagingService() {
    }

    public final Object Q() {
        return j0().Q();
    }

    /* renamed from: c */
    public final k j0() {
        if (this.f44641a == null) {
            synchronized (this.f44642b) {
                if (this.f44641a == null) {
                    this.f44641a = d();
                }
            }
        }
        return this.f44641a;
    }

    /* access modifiers changed from: protected */
    public k d() {
        return new k(this);
    }

    /* access modifiers changed from: protected */
    public void e() {
        if (!this.f44643c) {
            this.f44643c = true;
            ((a) Q()).a((AppFirebaseMessagingService) g.a(this));
        }
    }

    @CallSuper
    public void onCreate() {
        e();
        super.onCreate();
    }
}
