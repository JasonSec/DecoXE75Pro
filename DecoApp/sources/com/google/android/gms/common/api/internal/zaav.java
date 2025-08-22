package com.google.android.gms.common.api.internal;

import androidx.annotation.WorkerThread;

abstract class zaav implements Runnable {
    final /* synthetic */ zaaw zab;

    /* synthetic */ zaav(zaaw zaaw, zaau zaau) {
        this.zab = zaaw;
    }

    @WorkerThread
    public final void run() {
        this.zab.zab.lock();
        try {
            if (!Thread.interrupted()) {
                zaa();
            }
        } catch (RuntimeException e10) {
            this.zab.zaa.zam(e10);
        } catch (Throwable th2) {
            this.zab.zab.unlock();
            throw th2;
        }
        this.zab.zab.unlock();
    }

    /* access modifiers changed from: protected */
    @WorkerThread
    public abstract void zaa();
}
