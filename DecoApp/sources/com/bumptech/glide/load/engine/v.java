package com.bumptech.glide.load.engine;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

class v {

    /* renamed from: a  reason: collision with root package name */
    private boolean f19090a;

    /* renamed from: b  reason: collision with root package name */
    private final Handler f19091b = new Handler(Looper.getMainLooper(), new a());

    private static final class a implements Handler.Callback {

        /* renamed from: a  reason: collision with root package name */
        static final int f19092a = 1;

        a() {
        }

        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((s) message.obj).c();
            return true;
        }
    }

    v() {
    }

    /* access modifiers changed from: package-private */
    public synchronized void a(s<?> sVar, boolean z10) {
        if (!this.f19090a) {
            if (!z10) {
                this.f19090a = true;
                sVar.c();
                this.f19090a = false;
            }
        }
        this.f19091b.obtainMessage(1, sVar).sendToTarget();
    }
}
