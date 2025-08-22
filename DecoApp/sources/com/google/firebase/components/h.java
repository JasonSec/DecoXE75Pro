package com.google.firebase.components;

import com.google.firebase.inject.Provider;

public final /* synthetic */ class h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OptionalProvider f25846a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Provider f25847b;

    public /* synthetic */ h(OptionalProvider optionalProvider, Provider provider) {
        this.f25846a = optionalProvider;
        this.f25847b = provider;
    }

    public final void run() {
        this.f25846a.set(this.f25847b);
    }
}
