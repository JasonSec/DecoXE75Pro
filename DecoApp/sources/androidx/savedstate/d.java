package androidx.savedstate;

import android.os.Bundle;
import androidx.annotation.MainThread;
import androidx.lifecycle.Lifecycle;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u00062\u00020\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0016J\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u0012\u0010\u0006\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0004H\u0007R\u0014\u0010\f\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0017\u0010\u0011\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013¨\u0006\u0017"}, d2 = {"Landroidx/savedstate/d;", "", "Lkotlin/d1;", "c", "Landroid/os/Bundle;", "savedState", "d", "outBundle", "e", "Landroidx/savedstate/e;", "a", "Landroidx/savedstate/e;", "owner", "Landroidx/savedstate/c;", "b", "Landroidx/savedstate/c;", "()Landroidx/savedstate/c;", "savedStateRegistry", "", "Z", "attached", "<init>", "(Landroidx/savedstate/e;)V", "savedstate_release"}, k = 1, mv = {1, 6, 0})
public final class d {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f14210d = new a((u) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final e f14211a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final c f14212b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f14213c;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\b"}, d2 = {"Landroidx/savedstate/d$a;", "", "Landroidx/savedstate/e;", "owner", "Landroidx/savedstate/d;", "a", "<init>", "()V", "savedstate_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        @NotNull
        public final d a(@NotNull e eVar) {
            f0.p(eVar, "owner");
            return new d(eVar, (u) null);
        }
    }

    private d(e eVar) {
        this.f14211a = eVar;
        this.f14212b = new c();
    }

    public /* synthetic */ d(e eVar, u uVar) {
        this(eVar);
    }

    @JvmStatic
    @NotNull
    public static final d a(@NotNull e eVar) {
        return f14210d.a(eVar);
    }

    @NotNull
    public final c b() {
        return this.f14212b;
    }

    @MainThread
    public final void c() {
        Lifecycle lifecycle = this.f14211a.getLifecycle();
        f0.o(lifecycle, "owner.lifecycle");
        if (lifecycle.b() == Lifecycle.State.INITIALIZED) {
            lifecycle.a(new Recreator(this.f14211a));
            this.f14212b.g(lifecycle);
            this.f14213c = true;
            return;
        }
        throw new IllegalStateException("Restarter must be created only during owner's initialization stage".toString());
    }

    @MainThread
    public final void d(@Nullable Bundle bundle) {
        if (!this.f14213c) {
            c();
        }
        Lifecycle lifecycle = this.f14211a.getLifecycle();
        f0.o(lifecycle, "owner.lifecycle");
        if (!lifecycle.b().isAtLeast(Lifecycle.State.STARTED)) {
            this.f14212b.h(bundle);
            return;
        }
        throw new IllegalStateException(("performRestore cannot be called when owner is " + lifecycle.b()).toString());
    }

    @MainThread
    public final void e(@NotNull Bundle bundle) {
        f0.p(bundle, "outBundle");
        this.f14212b.i(bundle);
    }
}
