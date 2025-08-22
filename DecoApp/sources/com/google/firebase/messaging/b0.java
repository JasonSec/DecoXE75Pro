package com.google.firebase.messaging;

public final /* synthetic */ class b0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SharedPreferencesQueue f25947a;

    public /* synthetic */ b0(SharedPreferencesQueue sharedPreferencesQueue) {
        this.f25947a = sharedPreferencesQueue;
    }

    public final void run() {
        this.f25947a.syncState();
    }
}
