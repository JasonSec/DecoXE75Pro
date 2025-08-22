package androidx.window.layout;

import android.annotation.SuppressLint;
import android.app.Activity;
import androidx.annotation.GuardedBy;
import androidx.core.util.d;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.extensions.layout.WindowLayoutInfo;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001:\u0001\nB\u000f\u0012\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u001aJ&\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016J\u0016\u0010\u000b\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016R\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00130\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R&\u0010\u0018\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020\u00020\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015¨\u0006\u001b"}, d2 = {"Landroidx/window/layout/j;", "Landroidx/window/layout/p;", "Landroid/app/Activity;", "activity", "Ljava/util/concurrent/Executor;", "executor", "Landroidx/core/util/d;", "Landroidx/window/layout/u;", "callback", "Lkotlin/d1;", "a", "b", "Landroidx/window/extensions/layout/WindowLayoutComponent;", "Landroidx/window/extensions/layout/WindowLayoutComponent;", "component", "Ljava/util/concurrent/locks/ReentrantLock;", "Ljava/util/concurrent/locks/ReentrantLock;", "extensionWindowBackendLock", "", "Landroidx/window/layout/j$a;", "c", "Ljava/util/Map;", "activityToListeners", "d", "listenerToActivity", "<init>", "(Landroidx/window/extensions/layout/WindowLayoutComponent;)V", "window_release"}, k = 1, mv = {1, 6, 0})
public final class j implements p {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final WindowLayoutComponent f15413a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ReentrantLock f15414b = new ReentrantLock();
    @NotNull
    @GuardedBy("lock")

    /* renamed from: c  reason: collision with root package name */
    private final Map<Activity, a> f15415c = new LinkedHashMap();
    @NotNull
    @GuardedBy("lock")

    /* renamed from: d  reason: collision with root package name */
    private final Map<d<u>, Activity> f15416d = new LinkedHashMap();

    @SuppressLint({"NewApi"})
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\b\u0005\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0014\u0010\t\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006J\u0014\u0010\n\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006J\u0006\u0010\f\u001a\u00020\u000bR\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0013R \u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0016¨\u0006\u001a"}, d2 = {"Landroidx/window/layout/j$a;", "Ljava/util/function/Consumer;", "Landroidx/window/extensions/layout/WindowLayoutInfo;", "value", "Lkotlin/d1;", "a", "Landroidx/core/util/d;", "Landroidx/window/layout/u;", "listener", "b", "d", "", "c", "Landroid/app/Activity;", "Landroid/app/Activity;", "activity", "Ljava/util/concurrent/locks/ReentrantLock;", "Ljava/util/concurrent/locks/ReentrantLock;", "multicastConsumerLock", "Landroidx/window/layout/u;", "lastKnownValue", "", "Ljava/util/Set;", "registeredListeners", "<init>", "(Landroid/app/Activity;)V", "window_release"}, k = 1, mv = {1, 6, 0})
    private static final class a implements Consumer<WindowLayoutInfo> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Activity f15417a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final ReentrantLock f15418b = new ReentrantLock();
        @Nullable
        @GuardedBy("lock")

        /* renamed from: c  reason: collision with root package name */
        private u f15419c;
        @NotNull
        @GuardedBy("lock")

        /* renamed from: d  reason: collision with root package name */
        private final Set<d<u>> f15420d = new LinkedHashSet();

        public a(@NotNull Activity activity) {
            f0.p(activity, "activity");
            this.f15417a = activity;
        }

        /* renamed from: a */
        public void accept(@NotNull WindowLayoutInfo windowLayoutInfo) {
            f0.p(windowLayoutInfo, "value");
            ReentrantLock reentrantLock = this.f15418b;
            reentrantLock.lock();
            try {
                this.f15419c = k.f15421a.b(this.f15417a, windowLayoutInfo);
                for (d accept : this.f15420d) {
                    accept.accept(this.f15419c);
                }
                d1 d1Var = d1.f92397a;
            } finally {
                reentrantLock.unlock();
            }
        }

        public final void b(@NotNull d<u> dVar) {
            f0.p(dVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            ReentrantLock reentrantLock = this.f15418b;
            reentrantLock.lock();
            try {
                u uVar = this.f15419c;
                if (uVar != null) {
                    dVar.accept(uVar);
                }
                this.f15420d.add(dVar);
            } finally {
                reentrantLock.unlock();
            }
        }

        public final boolean c() {
            return this.f15420d.isEmpty();
        }

        public final void d(@NotNull d<u> dVar) {
            f0.p(dVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            ReentrantLock reentrantLock = this.f15418b;
            reentrantLock.lock();
            try {
                this.f15420d.remove(dVar);
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    public j(@NotNull WindowLayoutComponent windowLayoutComponent) {
        f0.p(windowLayoutComponent, "component");
        this.f15413a = windowLayoutComponent;
    }

    public void a(@NotNull Activity activity, @NotNull Executor executor, @NotNull d<u> dVar) {
        d1 d1Var;
        f0.p(activity, "activity");
        f0.p(executor, "executor");
        f0.p(dVar, "callback");
        ReentrantLock reentrantLock = this.f15414b;
        reentrantLock.lock();
        try {
            a aVar = this.f15415c.get(activity);
            if (aVar == null) {
                d1Var = null;
            } else {
                aVar.b(dVar);
                this.f15416d.put(dVar, activity);
                d1Var = d1.f92397a;
            }
            if (d1Var == null) {
                a aVar2 = new a(activity);
                this.f15415c.put(activity, aVar2);
                this.f15416d.put(dVar, activity);
                aVar2.b(dVar);
                this.f15413a.addWindowLayoutInfoListener(activity, aVar2);
            }
            d1 d1Var2 = d1.f92397a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public void b(@NotNull d<u> dVar) {
        f0.p(dVar, "callback");
        ReentrantLock reentrantLock = this.f15414b;
        reentrantLock.lock();
        try {
            Activity activity = this.f15416d.get(dVar);
            if (activity != null) {
                a aVar = this.f15415c.get(activity);
                if (aVar == null) {
                    reentrantLock.unlock();
                    return;
                }
                aVar.d(dVar);
                if (aVar.c()) {
                    this.f15413a.removeWindowLayoutInfoListener(aVar);
                }
                d1 d1Var = d1.f92397a;
                reentrantLock.unlock();
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
