package kotlinx.coroutines.sync;

import com.tplink.nbu.bean.kidshield.TerminalInfoBean;
import gm.a;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.jvm.internal.c0;
import kotlinx.coroutines.internal.Symbol;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0010\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000\u001aD\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0004*\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007HHø\u0001\u0000\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b\t\u0010\n\"\u001a\u0010\f\u001a\u00020\u000b8\u0002X\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u0012\u0004\b\u000e\u0010\u000f\"\u001a\u0010\u0010\u001a\u00020\u000b8\u0002X\u0004¢\u0006\f\n\u0004\b\u0010\u0010\r\u0012\u0004\b\u0011\u0010\u000f\"\u001a\u0010\u0012\u001a\u00020\u000b8\u0002X\u0004¢\u0006\f\n\u0004\b\u0012\u0010\r\u0012\u0004\b\u0013\u0010\u000f\"\u001a\u0010\u0014\u001a\u00020\u000b8\u0002X\u0004¢\u0006\f\n\u0004\b\u0014\u0010\r\u0012\u0004\b\u0015\u0010\u000f\"\u001a\u0010\u0017\u001a\u00020\u00168\u0002X\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u0012\u0004\b\u0019\u0010\u000f\"\u001a\u0010\u001a\u001a\u00020\u00168\u0002X\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u0012\u0004\b\u001b\u0010\u000f\u0002\u0004\n\u0002\b\u0019¨\u0006\u001c"}, d2 = {"", "locked", "Lkotlinx/coroutines/sync/Mutex;", "Mutex", "T", "", "owner", "Lkotlin/Function0;", "action", "withLock", "(Lkotlinx/coroutines/sync/Mutex;Ljava/lang/Object;Lgm/a;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lkotlinx/coroutines/internal/Symbol;", "LOCK_FAIL", "Lkotlinx/coroutines/internal/Symbol;", "getLOCK_FAIL$annotations", "()V", "UNLOCK_FAIL", "getUNLOCK_FAIL$annotations", "LOCKED", "getLOCKED$annotations", "UNLOCKED", "getUNLOCKED$annotations", "Lkotlinx/coroutines/sync/Empty;", "EMPTY_LOCKED", "Lkotlinx/coroutines/sync/Empty;", "getEMPTY_LOCKED$annotations", "EMPTY_UNLOCKED", "getEMPTY_UNLOCKED$annotations", "kotlinx-coroutines-core"}, k = 2, mv = {1, 6, 0})
public final class MutexKt {
    /* access modifiers changed from: private */
    @NotNull
    public static final Empty EMPTY_LOCKED;
    /* access modifiers changed from: private */
    @NotNull
    public static final Empty EMPTY_UNLOCKED;
    /* access modifiers changed from: private */
    @NotNull
    public static final Symbol LOCKED;
    /* access modifiers changed from: private */
    @NotNull
    public static final Symbol LOCK_FAIL = new Symbol("LOCK_FAIL");
    /* access modifiers changed from: private */
    @NotNull
    public static final Symbol UNLOCKED;
    /* access modifiers changed from: private */
    @NotNull
    public static final Symbol UNLOCK_FAIL = new Symbol("UNLOCK_FAIL");

    static {
        Symbol symbol = new Symbol(TerminalInfoBean.TerminalStatus.LOCKED);
        LOCKED = symbol;
        Symbol symbol2 = new Symbol("UNLOCKED");
        UNLOCKED = symbol2;
        EMPTY_LOCKED = new Empty(symbol);
        EMPTY_UNLOCKED = new Empty(symbol2);
    }

    @NotNull
    public static final Mutex Mutex(boolean z10) {
        return new MutexImpl(z10);
    }

    public static /* synthetic */ Mutex Mutex$default(boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return Mutex(z10);
    }

    private static /* synthetic */ void getEMPTY_LOCKED$annotations() {
    }

    private static /* synthetic */ void getEMPTY_UNLOCKED$annotations() {
    }

    private static /* synthetic */ void getLOCKED$annotations() {
    }

    private static /* synthetic */ void getLOCK_FAIL$annotations() {
    }

    private static /* synthetic */ void getUNLOCKED$annotations() {
    }

    private static /* synthetic */ void getUNLOCK_FAIL$annotations() {
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v4, resolved type: gm.a<? extends T>} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final <T> java.lang.Object withLock(@org.jetbrains.annotations.NotNull kotlinx.coroutines.sync.Mutex r4, @org.jetbrains.annotations.Nullable java.lang.Object r5, @org.jetbrains.annotations.NotNull gm.a<? extends T> r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.c<? super T> r7) {
        /*
            boolean r0 = r7 instanceof kotlinx.coroutines.sync.MutexKt$withLock$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            kotlinx.coroutines.sync.MutexKt$withLock$1 r0 = (kotlinx.coroutines.sync.MutexKt$withLock$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            kotlinx.coroutines.sync.MutexKt$withLock$1 r0 = new kotlinx.coroutines.sync.MutexKt$withLock$1
            r0.<init>(r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.b.h()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x003c
            if (r2 != r3) goto L_0x0034
            java.lang.Object r4 = r0.L$2
            r6 = r4
            gm.a r6 = (gm.a) r6
            java.lang.Object r5 = r0.L$1
            java.lang.Object r4 = r0.L$0
            kotlinx.coroutines.sync.Mutex r4 = (kotlinx.coroutines.sync.Mutex) r4
            kotlin.d0.n(r7)
            goto L_0x004e
        L_0x0034:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x003c:
            kotlin.d0.n(r7)
            r0.L$0 = r4
            r0.L$1 = r5
            r0.L$2 = r6
            r0.label = r3
            java.lang.Object r7 = r4.lock(r5, r0)
            if (r7 != r1) goto L_0x004e
            return r1
        L_0x004e:
            java.lang.Object r6 = r6.invoke()     // Catch:{ all -> 0x005c }
            kotlin.jvm.internal.c0.d(r3)
            r4.unlock(r5)
            kotlin.jvm.internal.c0.c(r3)
            return r6
        L_0x005c:
            r6 = move-exception
            kotlin.jvm.internal.c0.d(r3)
            r4.unlock(r5)
            kotlin.jvm.internal.c0.c(r3)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.sync.MutexKt.withLock(kotlinx.coroutines.sync.Mutex, java.lang.Object, gm.a, kotlin.coroutines.c):java.lang.Object");
    }

    private static final <T> Object withLock$$forInline(Mutex mutex, Object obj, a<? extends T> aVar, c<? super T> cVar) {
        c0.e(0);
        mutex.lock(obj, cVar);
        c0.e(1);
        try {
            return aVar.invoke();
        } finally {
            c0.d(1);
            mutex.unlock(obj);
            c0.c(1);
        }
    }

    public static /* synthetic */ Object withLock$default(Mutex mutex, Object obj, a aVar, c cVar, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            obj = null;
        }
        c0.e(0);
        mutex.lock(obj, cVar);
        c0.e(1);
        try {
            return aVar.invoke();
        } finally {
            c0.d(1);
            mutex.unlock(obj);
            c0.c(1);
        }
    }
}
