package com.google.firebase.components;

import com.google.firebase.inject.Provider;

public final /* synthetic */ class i implements Provider {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ComponentRuntime f25848a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Component f25849b;

    public /* synthetic */ i(ComponentRuntime componentRuntime, Component component) {
        this.f25848a = componentRuntime;
        this.f25849b = component;
    }

    public final Object get() {
        return this.f25848a.lambda$discoverComponents$0(this.f25849b);
    }
}
