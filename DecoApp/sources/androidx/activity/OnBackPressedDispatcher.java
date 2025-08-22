package androidx.activity;

import android.annotation.SuppressLint;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.DoNotInline;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.OptIn;
import androidx.annotation.RequiresApi;
import androidx.core.os.BuildCompat;
import androidx.core.util.d;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.u;
import androidx.lifecycle.x;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Objects;

public final class OnBackPressedDispatcher {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final Runnable f78a;

    /* renamed from: b  reason: collision with root package name */
    final ArrayDeque<l> f79b;

    /* renamed from: c  reason: collision with root package name */
    private d<Boolean> f80c;

    /* renamed from: d  reason: collision with root package name */
    private OnBackInvokedCallback f81d;

    /* renamed from: e  reason: collision with root package name */
    private OnBackInvokedDispatcher f82e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f83f;

    private class LifecycleOnBackPressedCancellable implements u, f {

        /* renamed from: a  reason: collision with root package name */
        private final Lifecycle f84a;

        /* renamed from: b  reason: collision with root package name */
        private final l f85b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private f f86c;

        LifecycleOnBackPressedCancellable(@NonNull Lifecycle lifecycle, @NonNull l lVar) {
            this.f84a = lifecycle;
            this.f85b = lVar;
            lifecycle.a(this);
        }

        public void cancel() {
            this.f84a.c(this);
            this.f85b.h(this);
            f fVar = this.f86c;
            if (fVar != null) {
                fVar.cancel();
                this.f86c = null;
            }
        }

        public void h(@NonNull x xVar, @NonNull Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_START) {
                this.f86c = OnBackPressedDispatcher.this.d(this.f85b);
            } else if (event == Lifecycle.Event.ON_STOP) {
                f fVar = this.f86c;
                if (fVar != null) {
                    fVar.cancel();
                }
            } else if (event == Lifecycle.Event.ON_DESTROY) {
                cancel();
            }
        }
    }

    @RequiresApi(33)
    static class a {
        private a() {
        }

        @DoNotInline
        static OnBackInvokedCallback a(Runnable runnable) {
            Objects.requireNonNull(runnable);
            return new o(runnable);
        }

        @DoNotInline
        static void b(Object obj, int i10, Object obj2) {
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i10, (OnBackInvokedCallback) obj2);
        }

        @DoNotInline
        static void c(Object obj, Object obj2) {
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    private class b implements f {

        /* renamed from: a  reason: collision with root package name */
        private final l f88a;

        b(l lVar) {
            this.f88a = lVar;
        }

        @OptIn(markerClass = {BuildCompat.PrereleaseSdkCheck.class})
        public void cancel() {
            OnBackPressedDispatcher.this.f79b.remove(this.f88a);
            this.f88a.h(this);
            if (BuildCompat.k()) {
                this.f88a.j((d<Boolean>) null);
                OnBackPressedDispatcher.this.i();
            }
        }
    }

    public OnBackPressedDispatcher() {
        this((Runnable) null);
    }

    @OptIn(markerClass = {BuildCompat.PrereleaseSdkCheck.class})
    public OnBackPressedDispatcher(@Nullable Runnable runnable) {
        this.f79b = new ArrayDeque<>();
        this.f83f = false;
        this.f78a = runnable;
        if (BuildCompat.k()) {
            this.f80c = new m(this);
            this.f81d = a.a(new n(this));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f(Boolean bool) {
        if (BuildCompat.k()) {
            i();
        }
    }

    @MainThread
    public void b(@NonNull l lVar) {
        d(lVar);
    }

    @SuppressLint({"LambdaLast"})
    @MainThread
    @OptIn(markerClass = {BuildCompat.PrereleaseSdkCheck.class})
    public void c(@NonNull x xVar, @NonNull l lVar) {
        Lifecycle lifecycle = xVar.getLifecycle();
        if (lifecycle.b() != Lifecycle.State.DESTROYED) {
            lVar.d(new LifecycleOnBackPressedCancellable(lifecycle, lVar));
            if (BuildCompat.k()) {
                i();
                lVar.j(this.f80c);
            }
        }
    }

    /* access modifiers changed from: package-private */
    @MainThread
    @NonNull
    @OptIn(markerClass = {BuildCompat.PrereleaseSdkCheck.class})
    public f d(@NonNull l lVar) {
        this.f79b.add(lVar);
        b bVar = new b(lVar);
        lVar.d(bVar);
        if (BuildCompat.k()) {
            i();
            lVar.j(this.f80c);
        }
        return bVar;
    }

    @MainThread
    public boolean e() {
        Iterator<l> descendingIterator = this.f79b.descendingIterator();
        while (descendingIterator.hasNext()) {
            if (descendingIterator.next().f()) {
                return true;
            }
        }
        return false;
    }

    @MainThread
    public void g() {
        Iterator<l> descendingIterator = this.f79b.descendingIterator();
        while (descendingIterator.hasNext()) {
            l next = descendingIterator.next();
            if (next.f()) {
                next.e();
                return;
            }
        }
        Runnable runnable = this.f78a;
        if (runnable != null) {
            runnable.run();
        }
    }

    @RequiresApi(33)
    public void h(@NonNull OnBackInvokedDispatcher onBackInvokedDispatcher) {
        this.f82e = onBackInvokedDispatcher;
        i();
    }

    /* access modifiers changed from: package-private */
    @RequiresApi(33)
    public void i() {
        boolean e10 = e();
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f82e;
        if (onBackInvokedDispatcher == null) {
            return;
        }
        if (e10 && !this.f83f) {
            a.b(onBackInvokedDispatcher, 0, this.f81d);
            this.f83f = true;
        } else if (!e10 && this.f83f) {
            a.c(onBackInvokedDispatcher, this.f81d);
            this.f83f = false;
        }
    }
}
