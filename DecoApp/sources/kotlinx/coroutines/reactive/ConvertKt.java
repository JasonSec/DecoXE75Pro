package kotlinx.coroutines.reactive;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.c;
import kotlinx.coroutines.channels.ReceiveChannel;
import org.reactivestreams.o;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\u0006"}, d2 = {"T", "Lkotlinx/coroutines/channels/ReceiveChannel;", "Lkotlin/coroutines/CoroutineContext;", "context", "Lorg/reactivestreams/o;", "asPublisher", "kotlinx-coroutines-reactive"}, k = 2, mv = {1, 6, 0})
public final class ConvertKt {
    public static /* synthetic */ o asPublisher$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        return PublishKt.publish(coroutineContext, new ConvertKt$asPublisher$1(receiveChannel, (c<? super ConvertKt$asPublisher$1>) null));
    }
}
