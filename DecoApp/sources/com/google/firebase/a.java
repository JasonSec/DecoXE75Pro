package com.google.firebase;

import android.content.Context;
import com.google.firebase.inject.Provider;

public final /* synthetic */ class a implements Provider {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FirebaseApp f25837a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f25838b;

    public /* synthetic */ a(FirebaseApp firebaseApp, Context context) {
        this.f25837a = firebaseApp;
        this.f25838b = context;
    }

    public final Object get() {
        return this.f25837a.lambda$new$0(this.f25838b);
    }
}
