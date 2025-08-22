package androidx.lifecycle;

import android.annotation.SuppressLint;
import androidx.annotation.AnyThread;
import androidx.annotation.MainThread;
import java.util.ArrayDeque;
import java.util.Queue;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0003J\b\u0010\u0006\u001a\u00020\u0004H\u0007J\b\u0010\u0007\u001a\u00020\u0004H\u0007J\b\u0010\b\u001a\u00020\u0004H\u0007J\b\u0010\t\u001a\u00020\u0004H\u0007J\b\u0010\u000b\u001a\u00020\nH\u0007J\u0018\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007R\u0016\u0010\u0011\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0012\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Landroidx/lifecycle/k;", "", "Ljava/lang/Runnable;", "runnable", "Lkotlin/d1;", "f", "h", "i", "g", "e", "", "b", "Lkotlin/coroutines/CoroutineContext;", "context", "c", "a", "Z", "paused", "finished", "isDraining", "Ljava/util/Queue;", "d", "Ljava/util/Queue;", "queue", "<init>", "()V", "lifecycle-runtime-ktx_release"}, k = 1, mv = {1, 6, 0})
public final class k {

    /* renamed from: a  reason: collision with root package name */
    private boolean f12002a = true;

    /* renamed from: b  reason: collision with root package name */
    private boolean f12003b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f12004c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Queue<Runnable> f12005d = new ArrayDeque();

    /* access modifiers changed from: private */
    public static final void d(k kVar, Runnable runnable) {
        f0.p(kVar, "this$0");
        f0.p(runnable, "$runnable");
        kVar.f(runnable);
    }

    @MainThread
    private final void f(Runnable runnable) {
        if (this.f12005d.offer(runnable)) {
            e();
            return;
        }
        throw new IllegalStateException("cannot enqueue any more runnables".toString());
    }

    @MainThread
    public final boolean b() {
        return this.f12003b || !this.f12002a;
    }

    @SuppressLint({"WrongThread"})
    @AnyThread
    public final void c(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        f0.p(coroutineContext, "context");
        f0.p(runnable, "runnable");
        MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
        if (immediate.isDispatchNeeded(coroutineContext) || b()) {
            immediate.dispatch(coroutineContext, new j(this, runnable));
        } else {
            f(runnable);
        }
    }

    @MainThread
    public final void e() {
        if (!this.f12004c) {
            boolean z10 = false;
            z10 = true;
            try {
                while (true) {
                    if (!(this.f12005d.isEmpty() ^ z10)) {
                        break;
                    } else if (!b()) {
                        break;
                    } else {
                        Runnable poll = this.f12005d.poll();
                        if (poll != null) {
                            poll.run();
                        }
                    }
                }
                this.f12004c = z10;
            } finally {
                this.f12004c = z10;
            }
        }
    }

    @MainThread
    public final void g() {
        this.f12003b = true;
        e();
    }

    @MainThread
    public final void h() {
        this.f12002a = true;
    }

    @MainThread
    public final void i() {
        if (this.f12002a) {
            if (!this.f12003b) {
                this.f12002a = false;
                e();
                return;
            }
            throw new IllegalStateException("Cannot resume a finished dispatcher".toString());
        }
    }
}
