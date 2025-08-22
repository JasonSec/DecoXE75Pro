package androidx.room;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0006\u0010\u0006\u001a\u00020\u0004R\u0014\u0010\t\u001a\u00020\u00018\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Landroidx/room/b1;", "Ljava/util/concurrent/Executor;", "Ljava/lang/Runnable;", "command", "Lkotlin/d1;", "execute", "c", "a", "Ljava/util/concurrent/Executor;", "executor", "Ljava/util/ArrayDeque;", "b", "Ljava/util/ArrayDeque;", "tasks", "Ljava/lang/Runnable;", "active", "", "d", "Ljava/lang/Object;", "syncLock", "<init>", "(Ljava/util/concurrent/Executor;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
public final class b1 implements Executor {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Executor f13911a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ArrayDeque<Runnable> f13912b = new ArrayDeque<>();
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private Runnable f13913c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Object f13914d = new Object();

    public b1(@NotNull Executor executor) {
        f0.p(executor, "executor");
        this.f13911a = executor;
    }

    /* access modifiers changed from: private */
    public static final void b(Runnable runnable, b1 b1Var) {
        f0.p(runnable, "$command");
        f0.p(b1Var, "this$0");
        try {
            runnable.run();
        } finally {
            b1Var.c();
        }
    }

    public final void c() {
        synchronized (this.f13914d) {
            Runnable poll = this.f13912b.poll();
            Runnable runnable = poll;
            this.f13913c = runnable;
            if (poll != null) {
                this.f13911a.execute(runnable);
            }
            d1 d1Var = d1.f92397a;
        }
    }

    public void execute(@NotNull Runnable runnable) {
        f0.p(runnable, "command");
        synchronized (this.f13914d) {
            this.f13912b.offer(new a1(runnable, this));
            if (this.f13913c == null) {
                c();
            }
            d1 d1Var = d1.f92397a;
        }
    }
}
