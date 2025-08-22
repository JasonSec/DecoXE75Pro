package androidx.window.embedding;

import android.app.Activity;
import android.content.Context;
import androidx.core.util.d;
import androidx.window.core.ExperimentalWindowApi;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001\u0019B\t\b\u0002¢\u0006\u0004\b\u001f\u0010 J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0003J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0003J\u0006\u0010\u000b\u001a\u00020\u0005J*\u0010\u0014\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u0010J\u001a\u0010\u0015\u001a\u00020\u00052\u0012\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u0010J\u0006\u0010\u0017\u001a\u00020\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\""}, d2 = {"Landroidx/window/embedding/s;", "", "", "Landroidx/window/embedding/m;", "staticRules", "Lkotlin/d1;", "m", "h", "rule", "k", "n", "f", "Landroid/app/Activity;", "activity", "Ljava/util/concurrent/Executor;", "executor", "Landroidx/core/util/d;", "", "Landroidx/window/embedding/t;", "consumer", "e", "l", "", "j", "Landroidx/window/embedding/j;", "a", "Landroidx/window/embedding/j;", "embeddingBackend", "b", "Ljava/util/Set;", "staticSplitRules", "<init>", "()V", "c", "window_release"}, k = 1, mv = {1, 6, 0})
@ExperimentalWindowApi
public final class s {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f15351c = new a((u) null);
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public static volatile s f15352d = null;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final ReentrantLock f15353e = new ReentrantLock();

    /* renamed from: f  reason: collision with root package name */
    public static final boolean f15354f = false;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final j f15355a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private Set<? extends m> f15356b;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0000XT¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Landroidx/window/embedding/s$a;", "", "Landroidx/window/embedding/s;", "a", "Landroid/content/Context;", "context", "", "staticRuleResourceId", "Lkotlin/d1;", "b", "globalInstance", "Landroidx/window/embedding/s;", "Ljava/util/concurrent/locks/ReentrantLock;", "globalLock", "Ljava/util/concurrent/locks/ReentrantLock;", "", "sDebug", "Z", "<init>", "()V", "window_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        @NotNull
        public final s a() {
            if (s.f15352d == null) {
                ReentrantLock b10 = s.f15353e;
                b10.lock();
                try {
                    if (s.f15352d == null) {
                        a aVar = s.f15351c;
                        s.f15352d = new s((u) null);
                    }
                    d1 d1Var = d1.f92397a;
                } finally {
                    b10.unlock();
                }
            }
            s a10 = s.f15352d;
            f0.m(a10);
            return a10;
        }

        @JvmStatic
        public final void b(@NotNull Context context, int i10) {
            f0.p(context, "context");
            Set<m> g10 = new y().g(context, i10);
            s a10 = a();
            if (g10 == null) {
                g10 = f1.k();
            }
            a10.m(g10);
        }
    }

    private s() {
        this.f15355a = p.f15332e.a();
        this.f15356b = f1.k();
    }

    public /* synthetic */ s(u uVar) {
        this();
    }

    @JvmStatic
    @NotNull
    public static final s g() {
        return f15351c.a();
    }

    @JvmStatic
    public static final void i(@NotNull Context context, int i10) {
        f15351c.b(context, i10);
    }

    /* access modifiers changed from: private */
    public final void m(Set<? extends m> set) {
        this.f15356b = set;
        this.f15355a.a(set);
    }

    public final void e(@NotNull Activity activity, @NotNull Executor executor, @NotNull d<List<t>> dVar) {
        f0.p(activity, "activity");
        f0.p(executor, "executor");
        f0.p(dVar, "consumer");
        this.f15355a.c(activity, executor, dVar);
    }

    public final void f() {
        this.f15355a.a(this.f15356b);
    }

    @NotNull
    public final Set<m> h() {
        return CollectionsKt___CollectionsKt.V5(this.f15355a.b());
    }

    public final boolean j() {
        return this.f15355a.f();
    }

    public final void k(@NotNull m mVar) {
        f0.p(mVar, "rule");
        this.f15355a.d(mVar);
    }

    public final void l(@NotNull d<List<t>> dVar) {
        f0.p(dVar, "consumer");
        this.f15355a.e(dVar);
    }

    public final void n(@NotNull m mVar) {
        f0.p(mVar, "rule");
        this.f15355a.g(mVar);
    }
}
