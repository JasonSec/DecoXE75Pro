package kotlin;

import gm.q;
import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.e;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.t0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\b\u0012\u0004\u0012\u00028\u00010\u0004BM\u00129\u0010%\u001a5\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0002\b\u0007\u0012\u0006\u0010\u0011\u001a\u00028\u0000ø\u0001\u0000¢\u0006\u0004\b&\u0010'Je\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000429\u0010\b\u001a5\b\u0001\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0002\b\u00072\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004H\u0002ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ \u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u00028\u00012\u0006\u0010\u0011\u001a\u00028\u0000H@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u0017\u001a\u00028\u0003\"\u0004\b\u0002\u0010\u0014\"\u0004\b\u0003\u0010\u0015*\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00162\u0006\u0010\u0011\u001a\u00028\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00028\u0001¢\u0006\u0004\b\u0019\u0010\u001aRL\u0010\u001c\u001a5\b\u0001\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0002\b\u00078\u0002@\u0002X\u000eø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0012\u0010\u001bR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001dR \u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR$\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\f8\u0002@\u0002X\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b \u0010\u001dR\u0014\u0010$\u001a\u00020!8VX\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#\u0002\b\n\u0002\b\u0019\n\u0002\b!¨\u0006("}, d2 = {"Lkotlin/h;", "T", "R", "Lkotlin/g;", "Lkotlin/coroutines/c;", "Lkotlin/Function3;", "", "Lkotlin/ExtensionFunctionType;", "currentFunction", "cont", "g", "(Lgm/q;Lkotlin/coroutines/c;)Lkotlin/coroutines/c;", "Lkotlin/Result;", "result", "Lkotlin/d1;", "resumeWith", "(Ljava/lang/Object;)V", "value", "a", "(Ljava/lang/Object;Lkotlin/coroutines/c;)Ljava/lang/Object;", "U", "S", "Lkotlin/e;", "b", "(Lkotlin/e;Ljava/lang/Object;Lkotlin/coroutines/c;)Ljava/lang/Object;", "h", "()Ljava/lang/Object;", "Lgm/q;", "function", "Ljava/lang/Object;", "c", "Lkotlin/coroutines/c;", "d", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "context", "block", "<init>", "(Lgm/q;Ljava/lang/Object;)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
final class h<T, R> extends g<T, R> implements c<R> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public q<? super g<?, ?>, Object, ? super c<Object>, ? extends Object> f92402a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private Object f92403b;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    public c<Object> f92404c = this;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public Object f92405d = f.f92399a;

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J \u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078VX\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b¸\u0006\u0000"}, d2 = {"kotlin/coroutines/e$a", "Lkotlin/coroutines/c;", "Lkotlin/Result;", "result", "Lkotlin/d1;", "resumeWith", "(Ljava/lang/Object;)V", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "context", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class a implements c<Object> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CoroutineContext f92406a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ h f92407b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ q f92408c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ c f92409d;

        public a(CoroutineContext coroutineContext, h hVar, q qVar, c cVar) {
            this.f92406a = coroutineContext;
            this.f92407b = hVar;
            this.f92408c = qVar;
            this.f92409d = cVar;
        }

        @NotNull
        public CoroutineContext getContext() {
            return this.f92406a;
        }

        public void resumeWith(@NotNull Object obj) {
            this.f92407b.f92402a = this.f92408c;
            this.f92407b.f92404c = this.f92409d;
            this.f92407b.f92405d = obj;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h(@NotNull q<? super g<T, R>, ? super T, ? super c<? super R>, ? extends Object> qVar, T t10) {
        super((u) null);
        f0.p(qVar, "block");
        this.f92402a = qVar;
        this.f92403b = t10;
        f0.n(this, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
    }

    private final c<Object> g(q<? super g<?, ?>, Object, ? super c<Object>, ? extends Object> qVar, c<Object> cVar) {
        return new a(EmptyCoroutineContext.INSTANCE, this, qVar, cVar);
    }

    @Nullable
    public Object a(T t10, @NotNull c<? super R> cVar) {
        f0.n(cVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        this.f92404c = cVar;
        this.f92403b = t10;
        Object h10 = b.h();
        if (h10 == b.h()) {
            e.c(cVar);
        }
        return h10;
    }

    @Nullable
    public <U, S> Object b(@NotNull e<U, S> eVar, U u10, @NotNull c<? super S> cVar) {
        q<g<U, S>, U, c<? super S>, Object> a10 = eVar.a();
        f0.n(a10, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.coroutines.SuspendFunction2<kotlin.DeepRecursiveScope<*, *>, kotlin.Any?, kotlin.Any?>{ kotlin.DeepRecursiveKt.DeepRecursiveFunctionBlock }");
        q<? super g<?, ?>, Object, ? super c<Object>, ? extends Object> qVar = this.f92402a;
        if (a10 != qVar) {
            this.f92402a = a10;
            f0.n(cVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            this.f92404c = g(qVar, cVar);
        } else {
            f0.n(cVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            this.f92404c = cVar;
        }
        this.f92403b = u10;
        Object h10 = b.h();
        if (h10 == b.h()) {
            e.c(cVar);
        }
        return h10;
    }

    @NotNull
    public CoroutineContext getContext() {
        return EmptyCoroutineContext.INSTANCE;
    }

    public final R h() {
        Object obj;
        while (true) {
            R r10 = this.f92405d;
            c<Object> cVar = this.f92404c;
            if (cVar == null) {
                d0.n(r10);
                return r10;
            }
            if (Result.m5equalsimpl0(f.f92399a, r10)) {
                try {
                    q<? super g<?, ?>, Object, ? super c<Object>, ? extends Object> qVar = this.f92402a;
                    Object obj2 = this.f92403b;
                    f0.n(qVar, "null cannot be cast to non-null type kotlin.Function3<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.startCoroutineUninterceptedOrReturn, P of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.startCoroutineUninterceptedOrReturn, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.startCoroutineUninterceptedOrReturn>, kotlin.Any?>");
                    obj = ((q) t0.q(qVar, 3)).invoke(this, obj2, cVar);
                    if (obj != b.h()) {
                        Result.a aVar = Result.Companion;
                        r10 = Result.m3constructorimpl(obj);
                    }
                } catch (Throwable th2) {
                    Result.a aVar2 = Result.Companion;
                    obj = d0.a(th2);
                }
            } else {
                this.f92405d = f.f92399a;
            }
            cVar.resumeWith(r10);
        }
    }

    public void resumeWith(@NotNull Object obj) {
        this.f92404c = null;
        this.f92405d = obj;
    }
}
