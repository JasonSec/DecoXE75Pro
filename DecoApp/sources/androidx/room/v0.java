package androidx.room;

import android.annotation.SuppressLint;
import androidx.lifecycle.LiveData;
import androidx.room.o;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B=\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\u0006\u0010\u0014\u001a\u00020\u000f\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015\u0012\u000e\u00109\u001a\n\u0012\u0006\b\u0001\u0012\u00020807¢\u0006\u0004\b:\u0010;J\b\u0010\u0004\u001a\u00020\u0003H\u0014J\b\u0010\u0005\u001a\u00020\u0003H\u0014R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0017\u0010\u0014\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010 \u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010&\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010)\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b(\u0010%R\u0017\u0010+\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\u0018\u0010#\u001a\u0004\b*\u0010%R\u0017\u00100\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b(\u0010-\u001a\u0004\b.\u0010/R\u0017\u00102\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b\b\u0010-\u001a\u0004\b1\u0010/R\u0011\u00106\u001a\u0002038F¢\u0006\u0006\u001a\u0004\b4\u00105¨\u0006<"}, d2 = {"Landroidx/room/v0;", "T", "Landroidx/lifecycle/LiveData;", "Lkotlin/d1;", "l", "m", "Landroidx/room/RoomDatabase;", "Landroidx/room/RoomDatabase;", "v", "()Landroidx/room/RoomDatabase;", "database", "Landroidx/room/m;", "n", "Landroidx/room/m;", "container", "", "o", "Z", "w", "()Z", "inTransaction", "Ljava/util/concurrent/Callable;", "p", "Ljava/util/concurrent/Callable;", "t", "()Ljava/util/concurrent/Callable;", "computeFunction", "Landroidx/room/o$c;", "q", "Landroidx/room/o$c;", "z", "()Landroidx/room/o$c;", "observer", "Ljava/util/concurrent/atomic/AtomicBoolean;", "r", "Ljava/util/concurrent/atomic/AtomicBoolean;", "x", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "invalid", "s", "u", "computing", "C", "registeredObserver", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "B", "()Ljava/lang/Runnable;", "refreshRunnable", "y", "invalidationRunnable", "Ljava/util/concurrent/Executor;", "A", "()Ljava/util/concurrent/Executor;", "queryExecutor", "", "", "tableNames", "<init>", "(Landroidx/room/RoomDatabase;Landroidx/room/m;ZLjava/util/concurrent/Callable;[Ljava/lang/String;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
@SuppressLint({"RestrictedApi"})
public final class v0<T> extends LiveData<T> {
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final RoomDatabase f14127m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final m f14128n;

    /* renamed from: o  reason: collision with root package name */
    private final boolean f14129o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final Callable<T> f14130p;
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final o.c f14131q;
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private final AtomicBoolean f14132r = new AtomicBoolean(true);
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private final AtomicBoolean f14133s = new AtomicBoolean(false);
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    private final AtomicBoolean f14134t = new AtomicBoolean(false);
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    private final Runnable f14135u = new t0(this);
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    private final Runnable f14136v = new u0(this);

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¨\u0006\u0007"}, d2 = {"androidx/room/v0$a", "Landroidx/room/o$c;", "", "", "tables", "Lkotlin/d1;", "c", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends o.c {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ v0<T> f14137b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(String[] strArr, v0<T> v0Var) {
            super(strArr);
            this.f14137b = v0Var;
        }

        public void c(@NotNull Set<String> set) {
            f0.p(set, "tables");
            androidx.arch.core.executor.a.f().b(this.f14137b.y());
        }
    }

    public v0(@NotNull RoomDatabase roomDatabase, @NotNull m mVar, boolean z10, @NotNull Callable<T> callable, @NotNull String[] strArr) {
        f0.p(roomDatabase, "database");
        f0.p(mVar, "container");
        f0.p(callable, "computeFunction");
        f0.p(strArr, "tableNames");
        this.f14127m = roomDatabase;
        this.f14128n = mVar;
        this.f14129o = z10;
        this.f14130p = callable;
        this.f14131q = new a(strArr, this);
    }

    /* access modifiers changed from: private */
    public static final void D(v0 v0Var) {
        f0.p(v0Var, "this$0");
        boolean h10 = v0Var.h();
        if (v0Var.f14132r.compareAndSet(false, true) && h10) {
            v0Var.A().execute(v0Var.f14135u);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x004f  */
    /* JADX WARNING: Removed duplicated region for block: B:5:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void E(androidx.room.v0 r5) {
        /*
            java.lang.String r0 = "this$0"
            kotlin.jvm.internal.f0.p(r5, r0)
            java.util.concurrent.atomic.AtomicBoolean r0 = r5.f14134t
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r1, r2)
            if (r0 == 0) goto L_0x001a
            androidx.room.RoomDatabase r0 = r5.f14127m
            androidx.room.o r0 = r0.p()
            androidx.room.o$c r3 = r5.f14131q
            r0.c(r3)
        L_0x001a:
            java.util.concurrent.atomic.AtomicBoolean r0 = r5.f14133s
            boolean r0 = r0.compareAndSet(r1, r2)
            if (r0 == 0) goto L_0x004f
            r0 = 0
            r3 = r1
        L_0x0024:
            java.util.concurrent.atomic.AtomicBoolean r4 = r5.f14132r     // Catch:{ all -> 0x0048 }
            boolean r4 = r4.compareAndSet(r2, r1)     // Catch:{ all -> 0x0048 }
            if (r4 == 0) goto L_0x003d
            java.util.concurrent.Callable<T> r0 = r5.f14130p     // Catch:{ Exception -> 0x0034 }
            java.lang.Object r0 = r0.call()     // Catch:{ Exception -> 0x0034 }
            r3 = r2
            goto L_0x0024
        L_0x0034:
            r0 = move-exception
            java.lang.RuntimeException r2 = new java.lang.RuntimeException     // Catch:{ all -> 0x0048 }
            java.lang.String r3 = "Exception while computing database live data."
            r2.<init>(r3, r0)     // Catch:{ all -> 0x0048 }
            throw r2     // Catch:{ all -> 0x0048 }
        L_0x003d:
            if (r3 == 0) goto L_0x0042
            r5.n(r0)     // Catch:{ all -> 0x0048 }
        L_0x0042:
            java.util.concurrent.atomic.AtomicBoolean r0 = r5.f14133s
            r0.set(r1)
            goto L_0x0050
        L_0x0048:
            r0 = move-exception
            java.util.concurrent.atomic.AtomicBoolean r5 = r5.f14133s
            r5.set(r1)
            throw r0
        L_0x004f:
            r3 = r1
        L_0x0050:
            if (r3 == 0) goto L_0x005a
            java.util.concurrent.atomic.AtomicBoolean r0 = r5.f14132r
            boolean r0 = r0.get()
            if (r0 != 0) goto L_0x001a
        L_0x005a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.v0.E(androidx.room.v0):void");
    }

    @NotNull
    public final Executor A() {
        return this.f14129o ? this.f14127m.x() : this.f14127m.t();
    }

    @NotNull
    public final Runnable B() {
        return this.f14135u;
    }

    @NotNull
    public final AtomicBoolean C() {
        return this.f14134t;
    }

    /* access modifiers changed from: protected */
    public void l() {
        super.l();
        m mVar = this.f14128n;
        f0.n(this, "null cannot be cast to non-null type androidx.lifecycle.LiveData<kotlin.Any>");
        mVar.c(this);
        A().execute(this.f14135u);
    }

    /* access modifiers changed from: protected */
    public void m() {
        super.m();
        m mVar = this.f14128n;
        f0.n(this, "null cannot be cast to non-null type androidx.lifecycle.LiveData<kotlin.Any>");
        mVar.d(this);
    }

    @NotNull
    public final Callable<T> t() {
        return this.f14130p;
    }

    @NotNull
    public final AtomicBoolean u() {
        return this.f14133s;
    }

    @NotNull
    public final RoomDatabase v() {
        return this.f14127m;
    }

    public final boolean w() {
        return this.f14129o;
    }

    @NotNull
    public final AtomicBoolean x() {
        return this.f14132r;
    }

    @NotNull
    public final Runnable y() {
        return this.f14136v;
    }

    @NotNull
    public final o.c z() {
        return this.f14131q;
    }
}
