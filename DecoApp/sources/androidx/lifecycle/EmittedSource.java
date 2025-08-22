package androidx.lifecycle;

import androidx.annotation.MainThread;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.c;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u0007\u0012\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u000b¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0003\u001a\u00020\u0002H\u0003J\u0013\u0010\u0004\u001a\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0002H\u0016R\u0018\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0018\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\fR\u0016\u0010\u0010\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, d2 = {"Landroidx/lifecycle/EmittedSource;", "Lkotlinx/coroutines/DisposableHandle;", "Lkotlin/d1;", "c", "b", "(Lkotlin/coroutines/c;)Ljava/lang/Object;", "dispose", "Landroidx/lifecycle/LiveData;", "a", "Landroidx/lifecycle/LiveData;", "source", "Landroidx/lifecycle/d0;", "Landroidx/lifecycle/d0;", "mediator", "", "Z", "disposed", "<init>", "(Landroidx/lifecycle/LiveData;Landroidx/lifecycle/d0;)V", "lifecycle-livedata-ktx_release"}, k = 1, mv = {1, 6, 0})
public final class EmittedSource implements DisposableHandle {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final LiveData<?> f11873a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final d0<?> f11874b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f11875c;

    public EmittedSource(@NotNull LiveData<?> liveData, @NotNull d0<?> d0Var) {
        f0.p(liveData, Constants.ScionAnalytics.PARAM_SOURCE);
        f0.p(d0Var, "mediator");
        this.f11873a = liveData;
        this.f11874b = d0Var;
    }

    /* access modifiers changed from: private */
    @MainThread
    public final void c() {
        if (!this.f11875c) {
            this.f11874b.s(this.f11873a);
            this.f11875c = true;
        }
    }

    @Nullable
    public final Object b(@NotNull c<? super d1> cVar) {
        Object withContext = BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new EmittedSource$disposeNow$2(this, (c<? super EmittedSource$disposeNow$2>) null), cVar);
        return withContext == b.h() ? withContext : d1.f92397a;
    }

    public void dispose() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().getImmediate()), (CoroutineContext) null, (CoroutineStart) null, new EmittedSource$dispose$1(this, (c<? super EmittedSource$dispose$1>) null), 3, (Object) null);
    }
}
