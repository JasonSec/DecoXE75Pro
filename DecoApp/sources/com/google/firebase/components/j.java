package com.google.firebase.components;

import com.google.firebase.inject.Provider;

public final /* synthetic */ class j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LazySet f25850a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Provider f25851b;

    public /* synthetic */ j(LazySet lazySet, Provider provider) {
        this.f25850a = lazySet;
        this.f25851b = provider;
    }

    public final void run() {
        this.f25850a.add(this.f25851b);
    }
}
