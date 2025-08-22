package androidx.activity.contextaware;

import android.content.Context;
import gm.l;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.e;
import kotlin.d0;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a3\u0010\u0005\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0014\b\u0004\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u0002HHø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, d2 = {"R", "Landroidx/activity/contextaware/a;", "Lkotlin/Function1;", "Landroid/content/Context;", "onContextAvailable", "a", "(Landroidx/activity/contextaware/a;Lgm/l;Lkotlin/coroutines/c;)Ljava/lang/Object;", "activity-ktx_release"}, k = 2, mv = {1, 7, 1})
public final class ContextAwareKt {

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"androidx/activity/contextaware/ContextAwareKt$a", "Landroidx/activity/contextaware/c;", "Landroid/content/Context;", "context", "Lkotlin/d1;", "a", "activity-ktx_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CancellableContinuation<R> f98a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ l<Context, R> f99b;

        public a(CancellableContinuation<? super R> cancellableContinuation, l<? super Context, ? extends R> lVar) {
            this.f98a = cancellableContinuation;
            this.f99b = lVar;
        }

        public void a(@NotNull Context context) {
            Object obj;
            f0.p(context, "context");
            CancellableContinuation<R> cancellableContinuation = this.f98a;
            l<Context, R> lVar = this.f99b;
            try {
                Result.a aVar = Result.Companion;
                obj = Result.m3constructorimpl(lVar.invoke(context));
            } catch (Throwable th2) {
                Result.a aVar2 = Result.Companion;
                obj = Result.m3constructorimpl(d0.a(th2));
            }
            cancellableContinuation.resumeWith(obj);
        }
    }

    @Nullable
    public static final <R> Object a(@NotNull a aVar, @NotNull l<? super Context, ? extends R> lVar, @NotNull c<? super R> cVar) {
        Context k10 = aVar.k();
        if (k10 != null) {
            return lVar.invoke(k10);
        }
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.d(cVar), 1);
        cancellableContinuationImpl.initCancellability();
        a aVar2 = new a(cancellableContinuationImpl, lVar);
        aVar.B(aVar2);
        cancellableContinuationImpl.invokeOnCancellation(new ContextAwareKt$withContextAvailable$2$1(aVar, aVar2));
        Object result = cancellableContinuationImpl.getResult();
        if (result == b.h()) {
            e.c(cVar);
        }
        return result;
    }

    private static final <R> Object b(a aVar, l<? super Context, ? extends R> lVar, c<? super R> cVar) {
        Context k10 = aVar.k();
        if (k10 != null) {
            return lVar.invoke(k10);
        }
        c0.e(0);
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.d(cVar), 1);
        cancellableContinuationImpl.initCancellability();
        a aVar2 = new a(cancellableContinuationImpl, lVar);
        aVar.B(aVar2);
        cancellableContinuationImpl.invokeOnCancellation(new ContextAwareKt$withContextAvailable$2$1(aVar, aVar2));
        Object result = cancellableContinuationImpl.getResult();
        if (result == b.h()) {
            e.c(cVar);
        }
        c0.e(1);
        return result;
    }
}
