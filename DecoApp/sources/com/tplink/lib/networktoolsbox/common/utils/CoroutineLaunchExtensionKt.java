package com.tplink.lib.networktoolsbox.common.utils;

import gm.l;
import gm.p;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.c;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\u001a$\u0010\u0006\u001a\u00020\u00052\u001a\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0000j\u0004\u0018\u0001`\u0003H\u0002\u001a$\u0010\b\u001a\u00020\u00072\u001a\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0000j\u0004\u0018\u0001`\u0003H\u0002\u001a[\u0010\u0010\u001a\u00020\u000f*\u00020\t2'\u0010\u000e\u001a#\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\n¢\u0006\u0002\b\r2\u001c\b\u0002\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0000j\u0004\u0018\u0001`\u0003ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0006\u0010\u0012\u001a\u00020\t\u001aN\u0010\u0018\u001a\u00020\u000f*\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u00162\u001c\u0010\u000e\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0000ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001aN\u0010\u001a\u001a\u00020\u000f*\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u00162\u001c\u0010\u000e\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0000ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u0019\u001ap\u0010 \u001a\u00020\u000f*\u00020\t2\u0006\u0010\u001b\u001a\u00020\u00132\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u0015\u001a\u00020\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u00162\"\u0010\u000e\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\n2\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001eø\u0001\u0000¢\u0006\u0004\b \u0010!\u001at\u0010$\u001a\u00020\u000f*\u00020\t2\u0006\u0010\u001b\u001a\u00020\u00132\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u001e2\b\b\u0002\u0010\u0015\u001a\u00020\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u00162\"\u0010\u000e\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\n2\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001eø\u0001\u0000¢\u0006\u0004\b$\u0010%\"\u0014\u0010'\u001a\u00020\u001c8\u0006XT¢\u0006\u0006\n\u0004\b\u0012\u0010&\"\u0014\u0010(\u001a\u00020\u001c8\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010&\"\u0014\u0010)\u001a\u00020\u001c8\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010&*\"\u0010*\"\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000\u0002\u0004\n\u0002\b\u0019¨\u0006+"}, d2 = {"Lkotlin/Function1;", "", "Lkotlin/d1;", "Lcom/tplink/lib/networktoolsbox/common/utils/CoroutineThrowableHandler;", "throwableHandler", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "c", "Lkotlin/coroutines/CoroutineContext;", "b", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/Function2;", "Lkotlin/coroutines/c;", "", "Lkotlin/ExtensionFunctionType;", "block", "Lkotlinx/coroutines/Job;", "l", "(Lkotlinx/coroutines/CoroutineScope;Lgm/p;Lgm/l;)Lkotlinx/coroutines/Job;", "a", "", "timeMills", "context", "Lkotlinx/coroutines/CoroutineStart;", "start", "f", "(Lkotlinx/coroutines/CoroutineScope;JLkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lgm/l;)Lkotlinx/coroutines/Job;", "d", "interval", "", "count", "Lkotlin/Function0;", "completeBlock", "j", "(Lkotlinx/coroutines/CoroutineScope;JILkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lgm/p;Lgm/a;)Lkotlinx/coroutines/Job;", "", "predicate", "h", "(Lkotlinx/coroutines/CoroutineScope;JLgm/a;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lgm/p;Lgm/a;)Lkotlinx/coroutines/Job;", "I", "ERROR_CODE_NORM", "ERROR_CODE_INIT", "ERROR_CODE_MORE", "CoroutineThrowableHandler", "libNetworkToolsBox_release"}, k = 2, mv = {1, 7, 1})
public final class CoroutineLaunchExtensionKt {

    /* renamed from: a  reason: collision with root package name */
    public static final int f54041a = 65280;

    /* renamed from: b  reason: collision with root package name */
    public static final int f54042b = 65296;

    /* renamed from: c  reason: collision with root package name */
    public static final int f54043c = 65297;

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\t¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/a;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "Lkotlin/d1;", "handleException", "kotlinx-coroutines-core"}, k = 1, mv = {1, 7, 1})
    public static final class a extends kotlin.coroutines.a implements CoroutineExceptionHandler {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l f54044a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(CoroutineExceptionHandler.Key key, l lVar) {
            super(key);
            this.f54044a = lVar;
        }

        public void handleException(@NotNull CoroutineContext coroutineContext, @NotNull Throwable th2) {
            l lVar = this.f54044a;
            if (lVar != null) {
                lVar.invoke(th2);
            }
        }
    }

    @NotNull
    public static final CoroutineScope a() {
        return CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
    }

    private static final CoroutineContext b(l<? super Throwable, d1> lVar) {
        return c(lVar).plus(GlobalScope.INSTANCE.getCoroutineContext());
    }

    private static final CoroutineExceptionHandler c(l<? super Throwable, d1> lVar) {
        return new a(CoroutineExceptionHandler.Key, lVar);
    }

    @NotNull
    public static final Job d(@NotNull CoroutineScope coroutineScope, long j10, @NotNull CoroutineContext coroutineContext, @NotNull CoroutineStart coroutineStart, @NotNull l<? super c<? super d1>, ? extends Object> lVar) {
        f0.p(coroutineScope, "<this>");
        f0.p(coroutineContext, "context");
        f0.p(coroutineStart, "start");
        f0.p(lVar, "block");
        return BuildersKt.async(coroutineScope, coroutineContext, coroutineStart, new CoroutineLaunchExtensionKt$delayAsync$1(j10, lVar, (c<? super CoroutineLaunchExtensionKt$delayAsync$1>) null));
    }

    public static /* synthetic */ Job e(CoroutineScope coroutineScope, long j10, CoroutineContext coroutineContext, CoroutineStart coroutineStart, l lVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        CoroutineContext coroutineContext2 = coroutineContext;
        if ((i10 & 4) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        return d(coroutineScope, j10, coroutineContext2, coroutineStart, lVar);
    }

    @NotNull
    public static final Job f(@NotNull CoroutineScope coroutineScope, long j10, @NotNull CoroutineContext coroutineContext, @NotNull CoroutineStart coroutineStart, @NotNull l<? super c<? super d1>, ? extends Object> lVar) {
        f0.p(coroutineScope, "<this>");
        f0.p(coroutineContext, "context");
        f0.p(coroutineStart, "start");
        f0.p(lVar, "block");
        return BuildersKt.launch(coroutineScope, coroutineContext, coroutineStart, new CoroutineLaunchExtensionKt$delayLaunch$1(j10, lVar, (c<? super CoroutineLaunchExtensionKt$delayLaunch$1>) null));
    }

    public static /* synthetic */ Job g(CoroutineScope coroutineScope, long j10, CoroutineContext coroutineContext, CoroutineStart coroutineStart, l lVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        CoroutineContext coroutineContext2 = coroutineContext;
        if ((i10 & 4) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        return f(coroutineScope, j10, coroutineContext2, coroutineStart, lVar);
    }

    @NotNull
    public static final Job h(@NotNull CoroutineScope coroutineScope, long j10, @NotNull gm.a<Boolean> aVar, @NotNull CoroutineContext coroutineContext, @NotNull CoroutineStart coroutineStart, @NotNull p<? super Integer, ? super c<? super d1>, ? extends Object> pVar, @Nullable gm.a<d1> aVar2) {
        f0.p(coroutineScope, "<this>");
        f0.p(aVar, "predicate");
        f0.p(coroutineContext, "context");
        f0.p(coroutineStart, "start");
        f0.p(pVar, "block");
        return BuildersKt.launch(coroutineScope, coroutineContext, coroutineStart, new CoroutineLaunchExtensionKt$repeatIf$1(j10, aVar, pVar, aVar2, (c<? super CoroutineLaunchExtensionKt$repeatIf$1>) null));
    }

    public static /* synthetic */ Job i(CoroutineScope coroutineScope, long j10, gm.a aVar, CoroutineContext coroutineContext, CoroutineStart coroutineStart, p pVar, gm.a aVar2, int i10, Object obj) {
        return h(coroutineScope, j10, aVar, (i10 & 4) != 0 ? EmptyCoroutineContext.INSTANCE : coroutineContext, (i10 & 8) != 0 ? CoroutineStart.DEFAULT : coroutineStart, pVar, (i10 & 32) != 0 ? null : aVar2);
    }

    @NotNull
    public static final Job j(@NotNull CoroutineScope coroutineScope, long j10, int i10, @NotNull CoroutineContext coroutineContext, @NotNull CoroutineStart coroutineStart, @NotNull p<? super Integer, ? super c<? super d1>, ? extends Object> pVar, @Nullable gm.a<d1> aVar) {
        f0.p(coroutineScope, "<this>");
        f0.p(coroutineContext, "context");
        f0.p(coroutineStart, "start");
        f0.p(pVar, "block");
        return BuildersKt.launch(coroutineScope, coroutineContext, coroutineStart, new CoroutineLaunchExtensionKt$repeatLaunch$1(j10, i10, aVar, pVar, (c<? super CoroutineLaunchExtensionKt$repeatLaunch$1>) null));
    }

    public static /* synthetic */ Job k(CoroutineScope coroutineScope, long j10, int i10, CoroutineContext coroutineContext, CoroutineStart coroutineStart, p pVar, gm.a aVar, int i11, Object obj) {
        return j(coroutineScope, j10, (i11 & 2) != 0 ? Integer.MAX_VALUE : i10, (i11 & 4) != 0 ? EmptyCoroutineContext.INSTANCE : coroutineContext, (i11 & 8) != 0 ? CoroutineStart.DEFAULT : coroutineStart, pVar, (i11 & 32) != 0 ? null : aVar);
    }

    @NotNull
    public static final Job l(@NotNull CoroutineScope coroutineScope, @NotNull p<? super CoroutineScope, ? super c<? super d1>, ? extends Object> pVar, @Nullable l<? super Throwable, d1> lVar) {
        f0.p(coroutineScope, "<this>");
        f0.p(pVar, "block");
        return BuildersKt__Builders_commonKt.launch$default(coroutineScope, b(lVar), (CoroutineStart) null, new CoroutineLaunchExtensionKt$safeLaunch$1(pVar, (c<? super CoroutineLaunchExtensionKt$safeLaunch$1>) null), 2, (Object) null);
    }

    public static /* synthetic */ Job m(CoroutineScope coroutineScope, p pVar, l lVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            lVar = null;
        }
        return l(coroutineScope, pVar, lVar);
    }
}
