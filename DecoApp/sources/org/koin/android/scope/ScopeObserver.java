package org.koin.android.scope;

import androidx.constraintlayout.core.motion.utils.v;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.w;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.koin.core.Koin;
import org.koin.core.KoinApplication;
import org.koin.core.a;
import org.koin.core.scope.Scope;
import sp.b;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\u0011\u001a\u00020\f\u0012\u0006\u0010\u0016\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010\u0004\u001a\u00020\u0003H\u0007J\b\u0010\u0005\u001a\u00020\u0003H\u0007R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0016\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0019"}, d2 = {"Lorg/koin/android/scope/ScopeObserver;", "Landroidx/lifecycle/w;", "Lorg/koin/core/a;", "Lkotlin/d1;", "onStop", "onDestroy", "Landroidx/lifecycle/Lifecycle$Event;", "a", "Landroidx/lifecycle/Lifecycle$Event;", "getEvent", "()Landroid/arch/lifecycle/Lifecycle$Event;", "event", "", "b", "Ljava/lang/Object;", "d", "()Ljava/lang/Object;", "target", "Lorg/koin/core/scope/Scope;", "c", "Lorg/koin/core/scope/Scope;", "()Lorg/koin/core/scope/Scope;", "scope", "<init>", "(Landroid/arch/lifecycle/Lifecycle$Event;Ljava/lang/Object;Lorg/koin/core/scope/Scope;)V", "koin-android-scope_release"}, k = 1, mv = {1, 4, 0})
public final class ScopeObserver implements w, a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Lifecycle.Event f103476a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Object f103477b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Scope f103478c;

    public ScopeObserver(@NotNull Lifecycle.Event event, @NotNull Object obj, @NotNull Scope scope) {
        f0.q(event, NotificationCompat.f8192u0);
        f0.q(obj, v.a.M);
        f0.q(scope, e.f17504e);
        this.f103476a = event;
        this.f103477b = obj;
        this.f103478c = scope;
    }

    @NotNull
    public final Lifecycle.Event b() {
        return this.f103476a;
    }

    @NotNull
    public final Scope c() {
        return this.f103478c;
    }

    @NotNull
    public final Object d() {
        return this.f103477b;
    }

    @NotNull
    public Koin getKoin() {
        return a.C0728a.a(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        if (this.f103476a == Lifecycle.Event.ON_DESTROY) {
            b b10 = KoinApplication.f103498c.b();
            b10.a(this.f103477b + " received ON_DESTROY");
            this.f103478c.e();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        if (this.f103476a == Lifecycle.Event.ON_STOP) {
            b b10 = KoinApplication.f103498c.b();
            b10.a(this.f103477b + " received ON_STOP");
            this.f103478c.e();
        }
    }
}
