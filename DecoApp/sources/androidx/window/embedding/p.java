package androidx.window.embedding;

import android.app.Activity;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.d;
import androidx.window.core.ExperimentalWindowApi;
import androidx.window.embedding.k;
import androidx.window.embedding.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u00152\u00020\u0001:\u0003\u0007\u0004\u0013B\u0013\b\u0007\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b-\u0010\u001dJ\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0003H\u0016J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0003H\u0016J,\u0010\u0013\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000fH\u0016J\u001c\u0010\u0015\u001a\u00020\u00062\u0012\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000fH\u0016J\b\u0010\u0017\u001a\u00020\u0016H\u0016R$\u0010\u001e\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR&\u0010&\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010!\u0012\u0004\b$\u0010%\u001a\u0004\b\"\u0010#R\u0018\u0010)\u001a\u00060'R\u00020\u00008\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010(R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00030*8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010+¨\u0006."}, d2 = {"Landroidx/window/embedding/p;", "Landroidx/window/embedding/j;", "", "Landroidx/window/embedding/m;", "b", "rules", "Lkotlin/d1;", "a", "rule", "d", "g", "Landroid/app/Activity;", "activity", "Ljava/util/concurrent/Executor;", "executor", "Landroidx/core/util/d;", "", "Landroidx/window/embedding/t;", "callback", "c", "consumer", "e", "", "f", "Landroidx/window/embedding/l;", "Landroidx/window/embedding/l;", "k", "()Landroidx/window/embedding/l;", "n", "(Landroidx/window/embedding/l;)V", "embeddingExtension", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Landroidx/window/embedding/p$c;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "l", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "getSplitChangeCallbacks$annotations", "()V", "splitChangeCallbacks", "Landroidx/window/embedding/p$b;", "Landroidx/window/embedding/p$b;", "splitInfoEmbeddingCallback", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Ljava/util/concurrent/CopyOnWriteArraySet;", "splitRules", "<init>", "window_release"}, k = 1, mv = {1, 6, 0})
@ExperimentalWindowApi
public final class p implements j {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f15332e = new a((u) null);
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    public static volatile p f15333f = null;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final ReentrantLock f15334g = new ReentrantLock();
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private static final String f15335h = "EmbeddingBackend";
    @VisibleForTesting
    @Nullable
    @GuardedBy("globalLock")

    /* renamed from: a  reason: collision with root package name */
    private l f15336a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final CopyOnWriteArrayList<c> f15337b = new CopyOnWriteArrayList<>();
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final b f15338c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final CopyOnWriteArraySet<m> f15339d;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0006\u0010\u0005\u001a\u00020\u0004J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Landroidx/window/embedding/p$a;", "", "Landroidx/window/embedding/l;", "b", "Landroidx/window/embedding/p;", "a", "", "extensionVersion", "", "c", "(Ljava/lang/Integer;)Z", "", "TAG", "Ljava/lang/String;", "globalInstance", "Landroidx/window/embedding/p;", "Ljava/util/concurrent/locks/ReentrantLock;", "globalLock", "Ljava/util/concurrent/locks/ReentrantLock;", "<init>", "()V", "window_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        private final l b() {
            k kVar = null;
            try {
                k.a aVar = k.f15325c;
                if (c(aVar.b()) && aVar.c()) {
                    kVar = new k();
                }
            } catch (Throwable th2) {
                Log.d(p.f15335h, f0.C("Failed to load embedding extension: ", th2));
            }
            if (kVar == null) {
                Log.d(p.f15335h, "No supported embedding extension found");
            }
            return kVar;
        }

        @NotNull
        public final p a() {
            if (p.f15333f == null) {
                ReentrantLock i10 = p.f15334g;
                i10.lock();
                try {
                    if (p.f15333f == null) {
                        p.f15333f = new p(p.f15332e.b());
                    }
                    d1 d1Var = d1.f92397a;
                } finally {
                    i10.unlock();
                }
            }
            p h10 = p.f15333f;
            f0.m(h10);
            return h10;
        }

        @VisibleForTesting
        public final boolean c(@Nullable Integer num) {
            return num != null && num.intValue() >= 1;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016R*\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u000f"}, d2 = {"Landroidx/window/embedding/p$b;", "Landroidx/window/embedding/l$a;", "", "Landroidx/window/embedding/t;", "splitInfo", "Lkotlin/d1;", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "c", "(Ljava/util/List;)V", "lastInfo", "<init>", "(Landroidx/window/embedding/p;)V", "window_release"}, k = 1, mv = {1, 6, 0})
    public final class b implements l.a {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private List<t> f15340a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ p f15341b;

        public b(p pVar) {
            f0.p(pVar, "this$0");
            this.f15341b = pVar;
        }

        public void a(@NotNull List<t> list) {
            f0.p(list, "splitInfo");
            this.f15340a = list;
            Iterator<c> it2 = this.f15341b.l().iterator();
            while (it2.hasNext()) {
                it2.next().b(list);
            }
        }

        @Nullable
        public final List<t> b() {
            return this.f15340a;
        }

        public final void c(@Nullable List<t> list) {
            this.f15340a = list;
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0012\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0017J\u0014\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\fR#\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0014¨\u0006\u0018"}, d2 = {"Landroidx/window/embedding/p$c;", "", "", "Landroidx/window/embedding/t;", "splitInfoList", "Lkotlin/d1;", "b", "Landroid/app/Activity;", "a", "Landroid/app/Activity;", "activity", "Ljava/util/concurrent/Executor;", "Ljava/util/concurrent/Executor;", "executor", "Landroidx/core/util/d;", "c", "Landroidx/core/util/d;", "d", "()Landroidx/core/util/d;", "callback", "Ljava/util/List;", "lastValue", "<init>", "(Landroid/app/Activity;Ljava/util/concurrent/Executor;Landroidx/core/util/d;)V", "window_release"}, k = 1, mv = {1, 6, 0})
    public static final class c {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Activity f15342a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final Executor f15343b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final d<List<t>> f15344c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private List<t> f15345d;

        public c(@NotNull Activity activity, @NotNull Executor executor, @NotNull d<List<t>> dVar) {
            f0.p(activity, "activity");
            f0.p(executor, "executor");
            f0.p(dVar, "callback");
            this.f15342a = activity;
            this.f15343b = executor;
            this.f15344c = dVar;
        }

        /* access modifiers changed from: private */
        public static final void c(c cVar, List list) {
            f0.p(cVar, "this$0");
            f0.p(list, "$splitsWithActivity");
            cVar.f15344c.accept(list);
        }

        public final void b(@NotNull List<t> list) {
            f0.p(list, "splitInfoList");
            ArrayList arrayList = new ArrayList();
            for (Object next : list) {
                if (((t) next).a(this.f15342a)) {
                    arrayList.add(next);
                }
            }
            if (!f0.g(arrayList, this.f15345d)) {
                this.f15345d = arrayList;
                this.f15343b.execute(new q(this, arrayList));
            }
        }

        @NotNull
        public final d<List<t>> d() {
            return this.f15344c;
        }
    }

    @VisibleForTesting
    public p(@Nullable l lVar) {
        this.f15336a = lVar;
        b bVar = new b(this);
        this.f15338c = bVar;
        l lVar2 = this.f15336a;
        if (lVar2 != null) {
            lVar2.b(bVar);
        }
        this.f15339d = new CopyOnWriteArraySet<>();
    }

    @VisibleForTesting
    public static /* synthetic */ void m() {
    }

    public void a(@NotNull Set<? extends m> set) {
        f0.p(set, "rules");
        this.f15339d.clear();
        this.f15339d.addAll(set);
        l lVar = this.f15336a;
        if (lVar != null) {
            lVar.a(this.f15339d);
        }
    }

    @NotNull
    public Set<m> b() {
        return this.f15339d;
    }

    public void c(@NotNull Activity activity, @NotNull Executor executor, @NotNull d<List<t>> dVar) {
        List<t> F;
        f0.p(activity, "activity");
        f0.p(executor, "executor");
        f0.p(dVar, "callback");
        ReentrantLock reentrantLock = f15334g;
        reentrantLock.lock();
        try {
            if (k() == null) {
                Log.v(f15335h, "Extension not loaded, skipping callback registration.");
                dVar.accept(CollectionsKt__CollectionsKt.F());
                return;
            }
            c cVar = new c(activity, executor, dVar);
            l().add(cVar);
            if (this.f15338c.b() != null) {
                F = this.f15338c.b();
                f0.m(F);
            } else {
                F = CollectionsKt__CollectionsKt.F();
            }
            cVar.b(F);
            d1 d1Var = d1.f92397a;
            reentrantLock.unlock();
        } finally {
            reentrantLock.unlock();
        }
    }

    public void d(@NotNull m mVar) {
        f0.p(mVar, "rule");
        if (!this.f15339d.contains(mVar)) {
            this.f15339d.add(mVar);
            l lVar = this.f15336a;
            if (lVar != null) {
                lVar.a(this.f15339d);
            }
        }
    }

    public void e(@NotNull d<List<t>> dVar) {
        f0.p(dVar, "consumer");
        ReentrantLock reentrantLock = f15334g;
        reentrantLock.lock();
        try {
            Iterator<c> it2 = l().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                c next = it2.next();
                if (f0.g(next.d(), dVar)) {
                    l().remove(next);
                    break;
                }
            }
            d1 d1Var = d1.f92397a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public boolean f() {
        return this.f15336a != null;
    }

    public void g(@NotNull m mVar) {
        f0.p(mVar, "rule");
        if (this.f15339d.contains(mVar)) {
            this.f15339d.remove(mVar);
            l lVar = this.f15336a;
            if (lVar != null) {
                lVar.a(this.f15339d);
            }
        }
    }

    @Nullable
    public final l k() {
        return this.f15336a;
    }

    @NotNull
    public final CopyOnWriteArrayList<c> l() {
        return this.f15337b;
    }

    public final void n(@Nullable l lVar) {
        this.f15336a = lVar;
    }
}
