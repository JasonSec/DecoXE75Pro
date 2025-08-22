package kotlinx.coroutines.selects;

import gm.l;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.e;
import kotlin.d1;
import kotlin.jvm.internal.c0;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.internal.Symbol;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aN\u0010\u000b\u001a\u00020\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u001c\u0010\u0007\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004H\u0007ø\u0001\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\t\u0010\n\u001aG\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u001f\b\u0004\u0010\r\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0001\u0012\u0004\u0012\u00020\b0\u0004¢\u0006\u0002\b\fHHø\u0001\u0000\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\u000e\u0010\u000f\" \u0010\u0010\u001a\u00020\u00068\u0000X\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013\" \u0010\u0016\u001a\u00020\u00068\u0000X\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u0011\u0012\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0017\u0010\u0013\"\u001a\u0010\u0019\u001a\u00020\u00068\u0002X\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0011\u0012\u0004\b\u001a\u0010\u0015\"\u001a\u0010\u001b\u001a\u00020\u00068\u0002X\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0011\u0012\u0004\b\u001c\u0010\u0015\"\u001a\u0010\u001e\u001a\u00020\u001d8\u0002X\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b \u0010\u0015\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006!"}, d2 = {"R", "Lkotlinx/coroutines/selects/SelectBuilder;", "Lkotlin/time/d;", "timeout", "Lkotlin/Function1;", "Lkotlin/coroutines/c;", "", "block", "Lkotlin/d1;", "onTimeout-8Mi8wO0", "(Lkotlinx/coroutines/selects/SelectBuilder;JLgm/l;)V", "onTimeout", "Lkotlin/ExtensionFunctionType;", "builder", "select", "(Lgm/l;Lkotlin/coroutines/c;)Ljava/lang/Object;", "NOT_SELECTED", "Ljava/lang/Object;", "getNOT_SELECTED", "()Ljava/lang/Object;", "getNOT_SELECTED$annotations", "()V", "ALREADY_SELECTED", "getALREADY_SELECTED", "getALREADY_SELECTED$annotations", "UNDECIDED", "getUNDECIDED$annotations", "RESUMED", "getRESUMED$annotations", "Lkotlinx/coroutines/selects/SeqNumber;", "selectOpSequenceNumber", "Lkotlinx/coroutines/selects/SeqNumber;", "getSelectOpSequenceNumber$annotations", "kotlinx-coroutines-core"}, k = 2, mv = {1, 6, 0})
public final class SelectKt {
    @NotNull
    private static final Object ALREADY_SELECTED = new Symbol("ALREADY_SELECTED");
    @NotNull
    private static final Object NOT_SELECTED = new Symbol("NOT_SELECTED");
    /* access modifiers changed from: private */
    @NotNull
    public static final Object RESUMED = new Symbol("RESUMED");
    /* access modifiers changed from: private */
    @NotNull
    public static final Object UNDECIDED = new Symbol("UNDECIDED");
    /* access modifiers changed from: private */
    @NotNull
    public static final SeqNumber selectOpSequenceNumber = new SeqNumber();

    @NotNull
    public static final Object getALREADY_SELECTED() {
        return ALREADY_SELECTED;
    }

    public static /* synthetic */ void getALREADY_SELECTED$annotations() {
    }

    @NotNull
    public static final Object getNOT_SELECTED() {
        return NOT_SELECTED;
    }

    public static /* synthetic */ void getNOT_SELECTED$annotations() {
    }

    private static /* synthetic */ void getRESUMED$annotations() {
    }

    private static /* synthetic */ void getSelectOpSequenceNumber$annotations() {
    }

    private static /* synthetic */ void getUNDECIDED$annotations() {
    }

    @ExperimentalCoroutinesApi
    /* renamed from: onTimeout-8Mi8wO0  reason: not valid java name */
    public static final <R> void m101onTimeout8Mi8wO0(@NotNull SelectBuilder<? super R> selectBuilder, long j10, @NotNull l<? super c<? super R>, ? extends Object> lVar) {
        selectBuilder.onTimeout(DelayKt.m17toDelayMillisLRDsOJo(j10), lVar);
    }

    @Nullable
    public static final <R> Object select(@NotNull l<? super SelectBuilder<? super R>, d1> lVar, @NotNull c<? super R> cVar) {
        SelectBuilderImpl selectBuilderImpl = new SelectBuilderImpl(cVar);
        try {
            lVar.invoke(selectBuilderImpl);
        } catch (Throwable th2) {
            selectBuilderImpl.handleBuilderException(th2);
        }
        Object result = selectBuilderImpl.getResult();
        if (result == b.h()) {
            e.c(cVar);
        }
        return result;
    }

    private static final <R> Object select$$forInline(l<? super SelectBuilder<? super R>, d1> lVar, c<? super R> cVar) {
        c0.e(0);
        SelectBuilderImpl selectBuilderImpl = new SelectBuilderImpl(cVar);
        try {
            lVar.invoke(selectBuilderImpl);
        } catch (Throwable th2) {
            selectBuilderImpl.handleBuilderException(th2);
        }
        Object result = selectBuilderImpl.getResult();
        if (result == b.h()) {
            e.c(cVar);
        }
        c0.e(1);
        return result;
    }
}
