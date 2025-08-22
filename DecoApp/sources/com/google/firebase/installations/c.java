package com.google.firebase.installations;

public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FirebaseInstallations f25935a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f25936b;

    public /* synthetic */ c(FirebaseInstallations firebaseInstallations, boolean z10) {
        this.f25935a = firebaseInstallations;
        this.f25936b = z10;
    }

    public final void run() {
        this.f25935a.lambda$getToken$2(this.f25936b);
    }
}
