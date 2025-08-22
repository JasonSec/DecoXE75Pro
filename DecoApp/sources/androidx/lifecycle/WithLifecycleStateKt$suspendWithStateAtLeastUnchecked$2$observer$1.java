package androidx.lifecycle;

import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import com.google.firebase.messaging.Constants;
import gm.a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.d0;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.CancellableContinuation;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"androidx/lifecycle/WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1", "Landroidx/lifecycle/u;", "Landroidx/lifecycle/x;", "source", "Landroidx/lifecycle/Lifecycle$Event;", "event", "Lkotlin/d1;", "h", "lifecycle-runtime-ktx_release"}, k = 1, mv = {1, 6, 0})
public final class WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 implements u {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ Lifecycle.State f11951a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ Lifecycle f11952b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ CancellableContinuation<R> f11953c;

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ a<R> f11954d;

    WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1(Lifecycle.State state, Lifecycle lifecycle, CancellableContinuation<? super R> cancellableContinuation, a<? extends R> aVar) {
        this.f11951a = state;
        this.f11952b = lifecycle;
        this.f11953c = cancellableContinuation;
        this.f11954d = aVar;
    }

    public void h(@NotNull x xVar, @NotNull Lifecycle.Event event) {
        Object obj;
        CancellableContinuation<R> cancellableContinuation;
        LifecycleDestroyedException th2;
        f0.p(xVar, Constants.ScionAnalytics.PARAM_SOURCE);
        f0.p(event, NotificationCompat.f8192u0);
        if (event == Lifecycle.Event.upTo(this.f11951a)) {
            this.f11952b.c(this);
            cancellableContinuation = this.f11953c;
            a<R> aVar = this.f11954d;
            try {
                Result.a aVar2 = Result.Companion;
                obj = Result.m3constructorimpl(aVar.invoke());
            } catch (Throwable th3) {
                th2 = th3;
                Result.a aVar3 = Result.Companion;
            }
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            this.f11952b.c(this);
            cancellableContinuation = this.f11953c;
            Result.a aVar4 = Result.Companion;
            th2 = new LifecycleDestroyedException();
            obj = Result.m3constructorimpl(d0.a(th2));
        } else {
            return;
        }
        cancellableContinuation.resumeWith(obj);
    }
}
