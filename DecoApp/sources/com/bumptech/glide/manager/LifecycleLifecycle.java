package com.bumptech.glide.manager;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.w;
import androidx.lifecycle.x;
import com.bumptech.glide.util.n;
import java.util.HashSet;
import java.util.Set;

final class LifecycleLifecycle implements l, w {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final Set<m> f19533a = new HashSet();
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final Lifecycle f19534b;

    LifecycleLifecycle(Lifecycle lifecycle) {
        this.f19534b = lifecycle;
        lifecycle.a(this);
    }

    public void b(@NonNull m mVar) {
        this.f19533a.remove(mVar);
    }

    public void c(@NonNull m mVar) {
        this.f19533a.add(mVar);
        if (this.f19534b.b() == Lifecycle.State.DESTROYED) {
            mVar.onDestroy();
        } else if (this.f19534b.b().isAtLeast(Lifecycle.State.STARTED)) {
            mVar.onStart();
        } else {
            mVar.onStop();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy(@NonNull x xVar) {
        for (T onDestroy : n.k(this.f19533a)) {
            onDestroy.onDestroy();
        }
        xVar.getLifecycle().c(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart(@NonNull x xVar) {
        for (T onStart : n.k(this.f19533a)) {
            onStart.onStart();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop(@NonNull x xVar) {
        for (T onStop : n.k(this.f19533a)) {
            onStop.onStop();
        }
    }
}
