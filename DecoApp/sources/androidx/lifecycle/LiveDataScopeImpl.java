package androidx.lifecycle;

import android.annotation.SuppressLint;
import androidx.constraintlayout.core.motion.utils.v;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.c;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.DisposableHandle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\f\u0012\u0006\u0010\u0019\u001a\u00020\u0013¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bR(\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\f8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0018\u001a\u0004\u0018\u00018\u00008VX\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0017\u0002\u0004\n\u0002\b\u0019¨\u0006\u001c"}, d2 = {"Landroidx/lifecycle/LiveDataScopeImpl;", "T", "Landroidx/lifecycle/c0;", "Landroidx/lifecycle/LiveData;", "source", "Lkotlinx/coroutines/DisposableHandle;", "a", "(Landroidx/lifecycle/LiveData;Lkotlin/coroutines/c;)Ljava/lang/Object;", "value", "Lkotlin/d1;", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Landroidx/lifecycle/CoroutineLiveData;", "Landroidx/lifecycle/CoroutineLiveData;", "c", "()Landroidx/lifecycle/CoroutineLiveData;", "d", "(Landroidx/lifecycle/CoroutineLiveData;)V", "target", "Lkotlin/coroutines/CoroutineContext;", "b", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "()Ljava/lang/Object;", "latestValue", "context", "<init>", "(Landroidx/lifecycle/CoroutineLiveData;Lkotlin/coroutines/CoroutineContext;)V", "lifecycle-livedata-ktx_release"}, k = 1, mv = {1, 6, 0})
public final class LiveDataScopeImpl<T> implements c0<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private CoroutineLiveData<T> f11915a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final CoroutineContext f11916b;

    public LiveDataScopeImpl(@NotNull CoroutineLiveData<T> coroutineLiveData, @NotNull CoroutineContext coroutineContext) {
        f0.p(coroutineLiveData, v.a.M);
        f0.p(coroutineContext, "context");
        this.f11915a = coroutineLiveData;
        this.f11916b = coroutineContext.plus(Dispatchers.getMain().getImmediate());
    }

    @Nullable
    public Object a(@NotNull LiveData<T> liveData, @NotNull c<? super DisposableHandle> cVar) {
        return BuildersKt.withContext(this.f11916b, new LiveDataScopeImpl$emitSource$2(this, liveData, (c<? super LiveDataScopeImpl$emitSource$2>) null), cVar);
    }

    @Nullable
    public T b() {
        return this.f11915a.f();
    }

    @NotNull
    public final CoroutineLiveData<T> c() {
        return this.f11915a;
    }

    public final void d(@NotNull CoroutineLiveData<T> coroutineLiveData) {
        f0.p(coroutineLiveData, "<set-?>");
        this.f11915a = coroutineLiveData;
    }

    @Nullable
    @SuppressLint({"NullSafeMutableLiveData"})
    public Object emit(T t10, @NotNull c<? super d1> cVar) {
        Object withContext = BuildersKt.withContext(this.f11916b, new LiveDataScopeImpl$emit$2(this, t10, (c<? super LiveDataScopeImpl$emit$2>) null), cVar);
        return withContext == b.h() ? withContext : d1.f92397a;
    }
}
