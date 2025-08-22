package com.google.firebase.installations;

public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FirebaseInstallations f25932a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f25933b;

    public /* synthetic */ a(FirebaseInstallations firebaseInstallations, boolean z10) {
        this.f25932a = firebaseInstallations;
        this.f25933b = z10;
    }

    public final void run() {
        this.f25932a.lambda$doRegistrationOrRefresh$3(this.f25933b);
    }
}
