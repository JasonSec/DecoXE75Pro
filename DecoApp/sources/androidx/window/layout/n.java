package androidx.window.layout;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import androidx.annotation.GuardedBy;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.d;
import androidx.window.core.Version;
import androidx.window.layout.i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \u001f2\u00020\u0001:\u0003\r\u000e\u001fB\u0013\b\u0007\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u001e\u0010\u0014J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0003J&\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J\u0016\u0010\u000e\u001a\u00020\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016R$\u0010\u0015\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R&\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0006X\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010\u0018\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001a¨\u0006 "}, d2 = {"Landroidx/window/layout/n;", "Landroidx/window/layout/p;", "Landroid/app/Activity;", "activity", "", "j", "Lkotlin/d1;", "f", "Ljava/util/concurrent/Executor;", "executor", "Landroidx/core/util/d;", "Landroidx/window/layout/u;", "callback", "a", "b", "Landroidx/window/layout/i;", "Landroidx/window/layout/i;", "g", "()Landroidx/window/layout/i;", "k", "(Landroidx/window/layout/i;)V", "windowExtension", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Landroidx/window/layout/n$c;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "h", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "getWindowLayoutChangeCallbacks$annotations", "()V", "windowLayoutChangeCallbacks", "<init>", "c", "window_release"}, k = 1, mv = {1, 6, 0})
public final class n implements p {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f15442c = new a((u) null);

    /* renamed from: d  reason: collision with root package name */
    public static final boolean f15443d = false;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    public static volatile n f15444e = null;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final ReentrantLock f15445f = new ReentrantLock();
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static final String f15446g = "WindowServer";
    @VisibleForTesting
    @Nullable
    @GuardedBy("globalLock")

    /* renamed from: a  reason: collision with root package name */
    private i f15447a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final CopyOnWriteArrayList<c> f15448b = new CopyOnWriteArrayList<>();

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u0002J\u0012\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007J\b\u0010\r\u001a\u00020\fH\u0007R\u0014\u0010\u000e\u001a\u00020\n8\u0006XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002XT¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Landroidx/window/layout/n$a;", "", "Landroid/content/Context;", "context", "Landroidx/window/layout/n;", "a", "Landroidx/window/layout/i;", "b", "Landroidx/window/core/Version;", "sidecarVersion", "", "c", "Lkotlin/d1;", "d", "DEBUG", "Z", "", "TAG", "Ljava/lang/String;", "globalInstance", "Landroidx/window/layout/n;", "Ljava/util/concurrent/locks/ReentrantLock;", "globalLock", "Ljava/util/concurrent/locks/ReentrantLock;", "<init>", "()V", "window_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final n a(@NotNull Context context) {
            f0.p(context, "context");
            if (n.f15444e == null) {
                ReentrantLock d10 = n.f15445f;
                d10.lock();
                try {
                    if (n.f15444e == null) {
                        n.f15444e = new n(n.f15442c.b(context));
                    }
                    d1 d1Var = d1.f92397a;
                } finally {
                    d10.unlock();
                }
            }
            n c10 = n.f15444e;
            f0.m(c10);
            return c10;
        }

        @Nullable
        public final i b(@NotNull Context context) {
            f0.p(context, "context");
            try {
                if (!c(SidecarCompat.f15379f.c())) {
                    return null;
                }
                SidecarCompat sidecarCompat = new SidecarCompat(context);
                if (!sidecarCompat.d()) {
                    return null;
                }
                return sidecarCompat;
            } catch (Throwable unused) {
                return null;
            }
        }

        @VisibleForTesting
        public final boolean c(@Nullable Version version) {
            return version != null && version.compareTo(Version.f15278f.c()) >= 0;
        }

        @VisibleForTesting
        public final void d() {
            n.f15444e = null;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¨\u0006\n"}, d2 = {"Landroidx/window/layout/n$b;", "Landroidx/window/layout/i$a;", "Landroid/app/Activity;", "activity", "Landroidx/window/layout/u;", "newLayout", "Lkotlin/d1;", "a", "<init>", "(Landroidx/window/layout/n;)V", "window_release"}, k = 1, mv = {1, 6, 0})
    @VisibleForTesting
    public final class b implements i.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ n f15449a;

        public b(n nVar) {
            f0.p(nVar, "this$0");
            this.f15449a = nVar;
        }

        @SuppressLint({"SyntheticAccessor"})
        public void a(@NotNull Activity activity, @NotNull u uVar) {
            f0.p(activity, "activity");
            f0.p(uVar, "newLayout");
            Iterator<c> it2 = this.f15449a.h().iterator();
            while (it2.hasNext()) {
                c next = it2.next();
                if (f0.g(next.d(), activity)) {
                    next.b(uVar);
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f¢\u0006\u0004\b\u001b\u0010\u001cJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\rR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R$\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Landroidx/window/layout/n$c;", "", "Landroidx/window/layout/u;", "newLayoutInfo", "Lkotlin/d1;", "b", "Landroid/app/Activity;", "a", "Landroid/app/Activity;", "d", "()Landroid/app/Activity;", "activity", "Ljava/util/concurrent/Executor;", "Ljava/util/concurrent/Executor;", "executor", "Landroidx/core/util/d;", "c", "Landroidx/core/util/d;", "e", "()Landroidx/core/util/d;", "callback", "Landroidx/window/layout/u;", "f", "()Landroidx/window/layout/u;", "g", "(Landroidx/window/layout/u;)V", "lastInfo", "<init>", "(Landroid/app/Activity;Ljava/util/concurrent/Executor;Landroidx/core/util/d;)V", "window_release"}, k = 1, mv = {1, 6, 0})
    public static final class c {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Activity f15450a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final Executor f15451b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final d<u> f15452c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private u f15453d;

        public c(@NotNull Activity activity, @NotNull Executor executor, @NotNull d<u> dVar) {
            f0.p(activity, "activity");
            f0.p(executor, "executor");
            f0.p(dVar, "callback");
            this.f15450a = activity;
            this.f15451b = executor;
            this.f15452c = dVar;
        }

        /* access modifiers changed from: private */
        public static final void c(c cVar, u uVar) {
            f0.p(cVar, "this$0");
            f0.p(uVar, "$newLayoutInfo");
            cVar.f15452c.accept(uVar);
        }

        public final void b(@NotNull u uVar) {
            f0.p(uVar, "newLayoutInfo");
            this.f15453d = uVar;
            this.f15451b.execute(new o(this, uVar));
        }

        @NotNull
        public final Activity d() {
            return this.f15450a;
        }

        @NotNull
        public final d<u> e() {
            return this.f15452c;
        }

        @Nullable
        public final u f() {
            return this.f15453d;
        }

        public final void g(@Nullable u uVar) {
            this.f15453d = uVar;
        }
    }

    @VisibleForTesting
    public n(@Nullable i iVar) {
        this.f15447a = iVar;
        i iVar2 = this.f15447a;
        if (iVar2 != null) {
            iVar2.a(new b(this));
        }
    }

    @GuardedBy("sLock")
    private final void f(Activity activity) {
        i iVar;
        CopyOnWriteArrayList<c> copyOnWriteArrayList = this.f15448b;
        boolean z10 = false;
        if (!(copyOnWriteArrayList instanceof Collection) || !copyOnWriteArrayList.isEmpty()) {
            Iterator<T> it2 = copyOnWriteArrayList.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (f0.g(((c) it2.next()).d(), activity)) {
                        z10 = true;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        if (!z10 && (iVar = this.f15447a) != null) {
            iVar.c(activity);
        }
    }

    @VisibleForTesting
    public static /* synthetic */ void i() {
    }

    private final boolean j(Activity activity) {
        CopyOnWriteArrayList<c> copyOnWriteArrayList = this.f15448b;
        if ((copyOnWriteArrayList instanceof Collection) && copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        for (c d10 : copyOnWriteArrayList) {
            if (f0.g(d10.d(), activity)) {
                return true;
            }
        }
        return false;
    }

    public void a(@NotNull Activity activity, @NotNull Executor executor, @NotNull d<u> dVar) {
        u uVar;
        T t10;
        f0.p(activity, "activity");
        f0.p(executor, "executor");
        f0.p(dVar, "callback");
        ReentrantLock reentrantLock = f15445f;
        reentrantLock.lock();
        try {
            i g10 = g();
            if (g10 == null) {
                dVar.accept(new u(CollectionsKt__CollectionsKt.F()));
                return;
            }
            boolean j10 = j(activity);
            c cVar = new c(activity, executor, dVar);
            h().add(cVar);
            if (!j10) {
                g10.b(activity);
            } else {
                Iterator<T> it2 = h().iterator();
                while (true) {
                    uVar = null;
                    if (!it2.hasNext()) {
                        t10 = null;
                        break;
                    }
                    t10 = it2.next();
                    if (f0.g(activity, ((c) t10).d())) {
                        break;
                    }
                }
                c cVar2 = (c) t10;
                if (cVar2 != null) {
                    uVar = cVar2.f();
                }
                if (uVar != null) {
                    cVar.b(uVar);
                }
            }
            d1 d1Var = d1.f92397a;
            reentrantLock.unlock();
        } finally {
            reentrantLock.unlock();
        }
    }

    public void b(@NotNull d<u> dVar) {
        f0.p(dVar, "callback");
        synchronized (f15445f) {
            if (g() != null) {
                ArrayList<c> arrayList = new ArrayList<>();
                Iterator<c> it2 = h().iterator();
                while (it2.hasNext()) {
                    c next = it2.next();
                    if (next.e() == dVar) {
                        f0.o(next, "callbackWrapper");
                        arrayList.add(next);
                    }
                }
                h().removeAll(arrayList);
                for (c d10 : arrayList) {
                    f(d10.d());
                }
                d1 d1Var = d1.f92397a;
            }
        }
    }

    @Nullable
    public final i g() {
        return this.f15447a;
    }

    @NotNull
    public final CopyOnWriteArrayList<c> h() {
        return this.f15448b;
    }

    public final void k(@Nullable i iVar) {
        this.f15447a = iVar;
    }
}
