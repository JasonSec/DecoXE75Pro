package com.tplink.tpm5.component.parentalcontrol.avira.onthego.notification;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.CallSuper;
import dagger.hilt.android.internal.managers.e;
import dl.g;

abstract class c extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    private volatile boolean f75656a = false;

    /* renamed from: b  reason: collision with root package name */
    private final Object f75657b = new Object();

    /* renamed from: c  reason: collision with root package name */
    private final boolean f75658c = false;

    c() {
    }

    /* access modifiers changed from: protected */
    public void a(Context context) {
        if (!this.f75656a) {
            synchronized (this.f75657b) {
                if (!this.f75656a) {
                    ((a) e.a(context)).f((AlarmReceiver) g.a(this));
                    this.f75656a = true;
                }
            }
        }
    }

    @CallSuper
    public void onReceive(Context context, Intent intent) {
        a(context);
    }
}
