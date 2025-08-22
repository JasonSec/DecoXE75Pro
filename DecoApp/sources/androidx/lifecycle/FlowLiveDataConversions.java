package androidx.lifecycle;

import androidx.annotation.RequiresApi;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.time.Duration;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.c;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a2\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007\u001a\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0006\u001a0\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0007¨\u0006\f"}, d2 = {"T", "Lkotlinx/coroutines/flow/Flow;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "timeoutInMs", "Landroidx/lifecycle/LiveData;", "d", "a", "Ljava/time/Duration;", "timeout", "e", "lifecycle-livedata-ktx_release"}, k = 2, mv = {1, 6, 0})
@JvmName(name = "FlowLiveDataConversions")
public final class FlowLiveDataConversions {
    @NotNull
    public static final <T> Flow<T> a(@NotNull LiveData<T> liveData) {
        f0.p(liveData, "<this>");
        return FlowKt.flow(new FlowLiveDataConversions$asFlow$1(liveData, (c<? super FlowLiveDataConversions$asFlow$1>) null));
    }

    @NotNull
    @JvmOverloads
    public static final <T> LiveData<T> b(@NotNull Flow<? extends T> flow) {
        f0.p(flow, "<this>");
        return f(flow, (CoroutineContext) null, 0, 3, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public static final <T> LiveData<T> c(@NotNull Flow<? extends T> flow, @NotNull CoroutineContext coroutineContext) {
        f0.p(flow, "<this>");
        f0.p(coroutineContext, "context");
        return f(flow, coroutineContext, 0, 2, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public static final <T> LiveData<T> d(@NotNull Flow<? extends T> flow, @NotNull CoroutineContext coroutineContext, long j10) {
        f0.p(flow, "<this>");
        f0.p(coroutineContext, "context");
        return CoroutineLiveDataKt.b(coroutineContext, j10, new FlowLiveDataConversions$asLiveData$1(flow, (c<? super FlowLiveDataConversions$asLiveData$1>) null));
    }

    @RequiresApi(26)
    @NotNull
    public static final <T> LiveData<T> e(@NotNull Flow<? extends T> flow, @NotNull CoroutineContext coroutineContext, @NotNull Duration duration) {
        f0.p(flow, "<this>");
        f0.p(coroutineContext, "context");
        f0.p(duration, RtspHeaders.Values.TIMEOUT);
        return d(flow, coroutineContext, d.f11960a.a(duration));
    }

    public static /* synthetic */ LiveData f(Flow flow, CoroutineContext coroutineContext, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i10 & 2) != 0) {
            j10 = CoroutineLiveDataKt.f11872a;
        }
        return d(flow, coroutineContext, j10);
    }

    public static /* synthetic */ LiveData g(Flow flow, CoroutineContext coroutineContext, Duration duration, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        return e(flow, coroutineContext, duration);
    }
}
