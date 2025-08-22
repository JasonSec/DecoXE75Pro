package kotlinx.coroutines.channels;

import gm.p;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.selects.SelectClause1;
import kotlinx.coroutines.selects.SelectInstance;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0001JL\u0010\n\u001a\u00020\t\"\u0004\b\u0001\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u00032$\u0010\b\u001a \b\u0001\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0005H\u0017ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"kotlinx/coroutines/channels/ReceiveChannel$onReceiveOrNull$1", "Lkotlinx/coroutines/selects/SelectClause1;", "R", "Lkotlinx/coroutines/selects/SelectInstance;", "select", "Lkotlin/Function2;", "Lkotlin/coroutines/c;", "", "block", "Lkotlin/d1;", "registerSelectClause1", "(Lkotlinx/coroutines/selects/SelectInstance;Lgm/p;)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
public final class ReceiveChannel$onReceiveOrNull$1 implements SelectClause1<E> {
    final /* synthetic */ ReceiveChannel<E> this$0;

    ReceiveChannel$onReceiveOrNull$1(ReceiveChannel<? extends E> receiveChannel) {
        this.this$0 = receiveChannel;
    }

    @InternalCoroutinesApi
    public <R> void registerSelectClause1(@NotNull SelectInstance<? super R> selectInstance, @NotNull p<? super E, ? super c<? super R>, ? extends Object> pVar) {
        this.this$0.getOnReceiveCatching().registerSelectClause1(selectInstance, new ReceiveChannel$onReceiveOrNull$1$registerSelectClause1$1(pVar, (c<? super ReceiveChannel$onReceiveOrNull$1$registerSelectClause1$1>) null));
    }
}
