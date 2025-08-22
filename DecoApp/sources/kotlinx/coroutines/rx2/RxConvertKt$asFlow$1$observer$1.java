package kotlinx.coroutines.rx2;

import androidx.camera.view.o;
import io.reactivex.disposables.b;
import io.reactivex.g0;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.SendChannel;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¨\u0006\r"}, d2 = {"kotlinx/coroutines/rx2/RxConvertKt$asFlow$1$observer$1", "Lio/reactivex/g0;", "Lkotlin/d1;", "onComplete", "Lio/reactivex/disposables/b;", "d", "onSubscribe", "t", "onNext", "(Ljava/lang/Object;)V", "", "e", "onError", "kotlinx-coroutines-rx2"}, k = 1, mv = {1, 6, 0})
public final class RxConvertKt$asFlow$1$observer$1 implements g0<T> {
    final /* synthetic */ ProducerScope<T> $$this$callbackFlow;
    final /* synthetic */ AtomicReference<b> $disposableRef;

    RxConvertKt$asFlow$1$observer$1(ProducerScope<? super T> producerScope, AtomicReference<b> atomicReference) {
        this.$$this$callbackFlow = producerScope;
        this.$disposableRef = atomicReference;
    }

    public void onComplete() {
        SendChannel.DefaultImpls.close$default(this.$$this$callbackFlow, (Throwable) null, 1, (Object) null);
    }

    public void onError(@NotNull Throwable th2) {
        this.$$this$callbackFlow.close(th2);
    }

    public void onNext(@NotNull T t10) {
        try {
            ChannelsKt.trySendBlocking(this.$$this$callbackFlow, t10);
        } catch (InterruptedException unused) {
        }
    }

    public void onSubscribe(@NotNull b bVar) {
        if (!o.a(this.$disposableRef, (Object) null, bVar)) {
            bVar.dispose();
        }
    }
}
