package kotlinx.coroutines.reactive;

import gm.l;
import gm.p;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d0;
import kotlin.d1;
import kotlinx.coroutines.channels.SendChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0003\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000\"\u0006\b\u0001\u0010\u0001 \u0000H@"}, d2 = {"R", "T", "<anonymous>"}, k = 3, mv = {1, 6, 0})
@DebugMetadata(c = "kotlinx.coroutines.reactive.PublisherCoroutine$registerSelectClause2$clause$1", f = "Publish.kt", i = {}, l = {110}, m = "invokeSuspend", n = {}, s = {})
final class PublisherCoroutine$registerSelectClause2$clause$1 extends SuspendLambda implements l<c<? super R>, Object> {
    final /* synthetic */ p<SendChannel<? super T>, c<? super R>, Object> $block;
    final /* synthetic */ T $element;
    int label;
    final /* synthetic */ PublisherCoroutine<T> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PublisherCoroutine$registerSelectClause2$clause$1(PublisherCoroutine<? super T> publisherCoroutine, T t10, p<? super SendChannel<? super T>, ? super c<? super R>, ? extends Object> pVar, c<? super PublisherCoroutine$registerSelectClause2$clause$1> cVar) {
        super(1, cVar);
        this.this$0 = publisherCoroutine;
        this.$element = t10;
        this.$block = pVar;
    }

    @NotNull
    public final c<d1> create(@NotNull c<?> cVar) {
        return new PublisherCoroutine$registerSelectClause2$clause$1(this.this$0, this.$element, this.$block, cVar);
    }

    @Nullable
    public final Object invoke(@Nullable c<? super R> cVar) {
        return ((PublisherCoroutine$registerSelectClause2$clause$1) create(cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            Throwable access$doLockedNext = this.this$0.doLockedNext(this.$element);
            if (access$doLockedNext == null) {
                p<SendChannel<? super T>, c<? super R>, Object> pVar = this.$block;
                PublisherCoroutine<T> publisherCoroutine = this.this$0;
                this.label = 1;
                obj = pVar.invoke(publisherCoroutine, this);
                if (obj == h10) {
                    return h10;
                }
            } else {
                throw access$doLockedNext;
            }
        } else if (i10 == 1) {
            d0.n(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return obj;
    }
}
