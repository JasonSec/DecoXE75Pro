package androidx.lifecycle;

import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import gm.p;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d0;
import kotlin.d1;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.Mutex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/lifecycle/x;", "<anonymous parameter 0>", "Landroidx/lifecycle/Lifecycle$Event;", "event", "Lkotlin/d1;", "h", "(Landroidx/lifecycle/x;Landroidx/lifecycle/Lifecycle$Event;)V"}, k = 3, mv = {1, 6, 0})
final class RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1 implements u {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ Lifecycle.Event f11919a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ Ref.ObjectRef<Job> f11920b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ CoroutineScope f11921c;

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ Lifecycle.Event f11922d;

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ CancellableContinuation<d1> f11923e;

    /* renamed from: f  reason: collision with root package name */
    final /* synthetic */ Mutex f11924f;

    /* renamed from: g  reason: collision with root package name */
    final /* synthetic */ p<CoroutineScope, c<? super d1>, Object> f11925g;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
    @DebugMetadata(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1", f = "RepeatOnLifecycle.kt", i = {0, 1}, l = {171, 110}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
    /* renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1  reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
        Object L$0;
        Object L$1;
        int label;

        @NotNull
        public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
            return new AnonymousClass1(mutex, pVar, cVar);
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
            return ((AnonymousClass1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Throwable th2;
            Mutex mutex;
            Mutex mutex2;
            p<CoroutineScope, c<? super d1>, Object> pVar;
            Object h10 = b.h();
            int i10 = this.label;
            if (i10 == 0) {
                d0.n(obj);
                mutex2 = mutex;
                pVar = pVar;
                this.L$0 = mutex2;
                this.L$1 = pVar;
                this.label = 1;
                if (mutex2.lock((Object) null, this) == h10) {
                    return h10;
                }
            } else if (i10 == 1) {
                pVar = (p) this.L$1;
                d0.n(obj);
                mutex2 = (Mutex) this.L$0;
            } else if (i10 == 2) {
                mutex = (Mutex) this.L$0;
                try {
                    d0.n(obj);
                    d1 d1Var = d1.f92397a;
                    mutex.unlock((Object) null);
                    return d1Var;
                } catch (Throwable th3) {
                    th2 = th3;
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1 repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1 = new RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1(pVar, (c<? super RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1>) null);
                this.L$0 = mutex2;
                this.L$1 = null;
                this.label = 2;
                if (CoroutineScopeKt.coroutineScope(repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1, this) == h10) {
                    return h10;
                }
                mutex = mutex2;
                d1 d1Var2 = d1.f92397a;
                mutex.unlock((Object) null);
                return d1Var2;
            } catch (Throwable th4) {
                Throwable th5 = th4;
                mutex = mutex2;
                th2 = th5;
                mutex.unlock((Object) null);
                throw th2;
            }
        }
    }

    RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1(Lifecycle.Event event, Ref.ObjectRef<Job> objectRef, CoroutineScope coroutineScope, Lifecycle.Event event2, CancellableContinuation<? super d1> cancellableContinuation, Mutex mutex, p<? super CoroutineScope, ? super c<? super d1>, ? extends Object> pVar) {
        this.f11919a = event;
        this.f11920b = objectRef;
        this.f11921c = coroutineScope;
        this.f11922d = event2;
        this.f11923e = cancellableContinuation;
        this.f11924f = mutex;
        this.f11925g = pVar;
    }

    public final void h(@NotNull x xVar, @NotNull Lifecycle.Event event) {
        f0.p(xVar, "<anonymous parameter 0>");
        f0.p(event, NotificationCompat.f8192u0);
        if (event == this.f11919a) {
            Ref.ObjectRef<Job> objectRef = this.f11920b;
            CoroutineScope coroutineScope = this.f11921c;
            final Mutex mutex = this.f11924f;
            final p<CoroutineScope, c<? super d1>, Object> pVar = this.f11925g;
            objectRef.element = BuildersKt__Builders_commonKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1((c<? super AnonymousClass1>) null), 3, (Object) null);
            return;
        }
        if (event == this.f11922d) {
            Job job = (Job) this.f11920b.element;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.f11920b.element = null;
        }
        if (event == Lifecycle.Event.ON_DESTROY) {
            CancellableContinuation<d1> cancellableContinuation = this.f11923e;
            Result.a aVar = Result.Companion;
            cancellableContinuation.resumeWith(Result.m3constructorimpl(d1.f92397a));
        }
    }
}
