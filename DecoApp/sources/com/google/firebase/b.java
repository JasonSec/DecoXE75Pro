package com.google.firebase;

import com.google.firebase.FirebaseApp;

public final /* synthetic */ class b implements FirebaseApp.BackgroundStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FirebaseApp f25839a;

    public /* synthetic */ b(FirebaseApp firebaseApp) {
        this.f25839a = firebaseApp;
    }

    public final void onBackgroundStateChanged(boolean z10) {
        this.f25839a.lambda$new$1(z10);
    }
}
