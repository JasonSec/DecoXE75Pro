package kotlinx.coroutines.intrinsics;

import gm.a;
import gm.l;
import gm.p;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.e;
import kotlin.d0;
import kotlin.jvm.internal.t0;
import kotlin.jvm.internal.u;
import kotlinx.coroutines.CompletedExceptionally;
import kotlinx.coroutines.JobSupportKt;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.internal.ScopeCoroutine;
import kotlinx.coroutines.internal.ThreadContextKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a@\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001aT\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\b\"\u0004\b\u0001\u0010\u0000*\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\t2\u0006\u0010\n\u001a\u00028\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u000b\u001a@\u0010\f\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u0007\u001aT\u0010\f\u001a\u00020\u0005\"\u0004\b\u0000\u0010\b\"\u0004\b\u0001\u0010\u0000*\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\t2\u0006\u0010\n\u001a\u00028\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002H\u0000ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u000b\u001a9\u0010\u000e\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u001a\u0010\r\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001H\b\u001a[\u0010\u0011\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\b*\b\u0012\u0004\u0012\u00028\u00000\u000f2\u0006\u0010\n\u001a\u00028\u00012'\u0010\r\u001a#\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\t¢\u0006\u0002\b\u0010H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a[\u0010\u0013\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\b*\b\u0012\u0004\u0012\u00028\u00000\u000f2\u0006\u0010\n\u001a\u00028\u00012'\u0010\r\u001a#\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\t¢\u0006\u0002\b\u0010H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0012\u001a?\u0010\u0019\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000f2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00012\u000e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0017H\b\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a"}, d2 = {"T", "Lkotlin/Function1;", "Lkotlin/coroutines/c;", "", "completion", "Lkotlin/d1;", "startCoroutineUnintercepted", "(Lgm/l;Lkotlin/coroutines/c;)V", "R", "Lkotlin/Function2;", "receiver", "(Lgm/p;Ljava/lang/Object;Lkotlin/coroutines/c;)V", "startCoroutineUndispatched", "block", "startDirect", "Lkotlinx/coroutines/internal/ScopeCoroutine;", "Lkotlin/ExtensionFunctionType;", "startUndispatchedOrReturn", "(Lkotlinx/coroutines/internal/ScopeCoroutine;Ljava/lang/Object;Lgm/p;)Ljava/lang/Object;", "startUndispatchedOrReturnIgnoreTimeout", "", "", "shouldThrow", "Lkotlin/Function0;", "startBlock", "undispatchedResult", "kotlinx-coroutines-core"}, k = 2, mv = {1, 6, 0})
public final class UndispatchedKt {
    public static final <T> void startCoroutineUndispatched(@NotNull l<? super c<? super T>, ? extends Object> lVar, @NotNull c<? super T> cVar) {
        Object obj;
        CoroutineContext context;
        Object updateThreadContext;
        c<? super T> a10 = e.a(cVar);
        try {
            context = cVar.getContext();
            updateThreadContext = ThreadContextKt.updateThreadContext(context, (Object) null);
            obj = ((l) t0.q(lVar, 1)).invoke(a10);
            ThreadContextKt.restoreThreadContext(context, updateThreadContext);
            if (obj != b.h()) {
                Result.a aVar = Result.Companion;
                a10.resumeWith(Result.m3constructorimpl(obj));
            }
        } catch (Throwable th2) {
            Result.a aVar2 = Result.Companion;
            obj = d0.a(th2);
        }
    }

    public static final <R, T> void startCoroutineUndispatched(@NotNull p<? super R, ? super c<? super T>, ? extends Object> pVar, R r10, @NotNull c<? super T> cVar) {
        Object obj;
        CoroutineContext context;
        Object updateThreadContext;
        c<? super T> a10 = e.a(cVar);
        try {
            context = cVar.getContext();
            updateThreadContext = ThreadContextKt.updateThreadContext(context, (Object) null);
            obj = ((p) t0.q(pVar, 2)).invoke(r10, a10);
            ThreadContextKt.restoreThreadContext(context, updateThreadContext);
            if (obj != b.h()) {
                Result.a aVar = Result.Companion;
                a10.resumeWith(Result.m3constructorimpl(obj));
            }
        } catch (Throwable th2) {
            Result.a aVar2 = Result.Companion;
            obj = d0.a(th2);
        }
    }

    public static final <T> void startCoroutineUnintercepted(@NotNull l<? super c<? super T>, ? extends Object> lVar, @NotNull c<? super T> cVar) {
        Object obj;
        c<? super T> a10 = e.a(cVar);
        try {
            obj = ((l) t0.q(lVar, 1)).invoke(a10);
            if (obj != b.h()) {
                Result.a aVar = Result.Companion;
                a10.resumeWith(Result.m3constructorimpl(obj));
            }
        } catch (Throwable th2) {
            Result.a aVar2 = Result.Companion;
            obj = d0.a(th2);
        }
    }

    public static final <R, T> void startCoroutineUnintercepted(@NotNull p<? super R, ? super c<? super T>, ? extends Object> pVar, R r10, @NotNull c<? super T> cVar) {
        Object obj;
        c<? super T> a10 = e.a(cVar);
        try {
            obj = ((p) t0.q(pVar, 2)).invoke(r10, a10);
            if (obj != b.h()) {
                Result.a aVar = Result.Companion;
                a10.resumeWith(Result.m3constructorimpl(obj));
            }
        } catch (Throwable th2) {
            Result.a aVar2 = Result.Companion;
            obj = d0.a(th2);
        }
    }

    private static final <T> void startDirect(c<? super T> cVar, l<? super c<? super T>, ? extends Object> lVar) {
        c<? super T> a10 = e.a(cVar);
        try {
            Object invoke = lVar.invoke(a10);
            if (invoke != b.h()) {
                Result.a aVar = Result.Companion;
                a10.resumeWith(Result.m3constructorimpl(invoke));
            }
        } catch (Throwable th2) {
            Result.a aVar2 = Result.Companion;
            a10.resumeWith(Result.m3constructorimpl(d0.a(th2)));
        }
    }

    @Nullable
    public static final <T, R> Object startUndispatchedOrReturn(@NotNull ScopeCoroutine<? super T> scopeCoroutine, R r10, @NotNull p<? super R, ? super c<? super T>, ? extends Object> pVar) {
        Object obj;
        Object makeCompletingOnce$kotlinx_coroutines_core;
        try {
            obj = ((p) t0.q(pVar, 2)).invoke(r10, scopeCoroutine);
        } catch (Throwable th2) {
            obj = new CompletedExceptionally(th2, false, 2, (u) null);
        }
        if (obj == b.h() || (makeCompletingOnce$kotlinx_coroutines_core = scopeCoroutine.makeCompletingOnce$kotlinx_coroutines_core(obj)) == JobSupportKt.COMPLETING_WAITING_CHILDREN) {
            return b.h();
        }
        if (!(makeCompletingOnce$kotlinx_coroutines_core instanceof CompletedExceptionally)) {
            return JobSupportKt.unboxState(makeCompletingOnce$kotlinx_coroutines_core);
        }
        throw ((CompletedExceptionally) makeCompletingOnce$kotlinx_coroutines_core).cause;
    }

    @Nullable
    public static final <T, R> Object startUndispatchedOrReturnIgnoreTimeout(@NotNull ScopeCoroutine<? super T> scopeCoroutine, R r10, @NotNull p<? super R, ? super c<? super T>, ? extends Object> pVar) {
        Object obj;
        Object makeCompletingOnce$kotlinx_coroutines_core;
        boolean z10 = false;
        try {
            obj = ((p) t0.q(pVar, 2)).invoke(r10, scopeCoroutine);
        } catch (Throwable th2) {
            obj = new CompletedExceptionally(th2, false, 2, (u) null);
        }
        if (obj == b.h() || (makeCompletingOnce$kotlinx_coroutines_core = scopeCoroutine.makeCompletingOnce$kotlinx_coroutines_core(obj)) == JobSupportKt.COMPLETING_WAITING_CHILDREN) {
            return b.h();
        }
        if (makeCompletingOnce$kotlinx_coroutines_core instanceof CompletedExceptionally) {
            Throwable th3 = ((CompletedExceptionally) makeCompletingOnce$kotlinx_coroutines_core).cause;
            if (!(th3 instanceof TimeoutCancellationException) || ((TimeoutCancellationException) th3).coroutine != scopeCoroutine) {
                z10 = true;
            }
            if (z10) {
                throw th3;
            } else if (obj instanceof CompletedExceptionally) {
                throw ((CompletedExceptionally) obj).cause;
            }
        } else {
            obj = JobSupportKt.unboxState(makeCompletingOnce$kotlinx_coroutines_core);
        }
        return obj;
    }

    private static final <T> Object undispatchedResult(ScopeCoroutine<? super T> scopeCoroutine, l<? super Throwable, Boolean> lVar, a<? extends Object> aVar) {
        Object obj;
        try {
            obj = aVar.invoke();
        } catch (Throwable th2) {
            obj = new CompletedExceptionally(th2, false, 2, (u) null);
        }
        if (obj == b.h()) {
            return b.h();
        }
        Object makeCompletingOnce$kotlinx_coroutines_core = scopeCoroutine.makeCompletingOnce$kotlinx_coroutines_core(obj);
        if (makeCompletingOnce$kotlinx_coroutines_core == JobSupportKt.COMPLETING_WAITING_CHILDREN) {
            return b.h();
        }
        if (!(makeCompletingOnce$kotlinx_coroutines_core instanceof CompletedExceptionally)) {
            return JobSupportKt.unboxState(makeCompletingOnce$kotlinx_coroutines_core);
        }
        CompletedExceptionally completedExceptionally = (CompletedExceptionally) makeCompletingOnce$kotlinx_coroutines_core;
        if (lVar.invoke(completedExceptionally.cause).booleanValue()) {
            throw completedExceptionally.cause;
        } else if (!(obj instanceof CompletedExceptionally)) {
            return obj;
        } else {
            throw ((CompletedExceptionally) obj).cause;
        }
    }
}
