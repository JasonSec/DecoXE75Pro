package androidx.datastore.core;

import gm.l;
import gm.p;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.c;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002Bh\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0014\u0010\u001a\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0012\u0004\u0012\u00020\u00040\u0018\u0012\u001a\u0010\u001b\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0012\u0004\u0012\u00020\u00040\u000b\u0012\"\u0010\u000f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\f\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000bø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR3\u0010\u000f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\f\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b8\u0002X\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016\u0002\u0004\n\u0002\b\u0019¨\u0006\u001e"}, d2 = {"Landroidx/datastore/core/SimpleActor;", "T", "", "msg", "Lkotlin/d1;", "e", "(Ljava/lang/Object;)V", "Lkotlinx/coroutines/CoroutineScope;", "a", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlin/Function2;", "Lkotlin/coroutines/c;", "b", "Lgm/p;", "consumeMessage", "Lkotlinx/coroutines/channels/Channel;", "c", "Lkotlinx/coroutines/channels/Channel;", "messageQueue", "Ljava/util/concurrent/atomic/AtomicInteger;", "d", "Ljava/util/concurrent/atomic/AtomicInteger;", "remainingMessages", "Lkotlin/Function1;", "", "onComplete", "onUndeliveredElement", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lgm/l;Lgm/p;Lgm/p;)V", "datastore-core"}, k = 1, mv = {1, 5, 1})
public final class SimpleActor<T> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final CoroutineScope f10366a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final p<T, c<? super d1>, Object> f10367b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final Channel<T> f10368c = ChannelKt.Channel$default(Integer.MAX_VALUE, (BufferOverflow) null, (l) null, 6, (Object) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final AtomicInteger f10369d = new AtomicInteger(0);

    public SimpleActor(@NotNull CoroutineScope coroutineScope, @NotNull final l<? super Throwable, d1> lVar, @NotNull final p<? super T, ? super Throwable, d1> pVar, @NotNull p<? super T, ? super c<? super d1>, ? extends Object> pVar2) {
        f0.p(coroutineScope, e.f17504e);
        f0.p(lVar, "onComplete");
        f0.p(pVar, "onUndeliveredElement");
        f0.p(pVar2, "consumeMessage");
        this.f10366a = coroutineScope;
        this.f10367b = pVar2;
        Job job = (Job) coroutineScope.getCoroutineContext().get(Job.Key);
        if (job != null) {
            job.invokeOnCompletion(new l<Throwable, d1>() {
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return d1.f92397a;
                }

                public final void invoke(@Nullable Throwable th2) {
                    d1 d1Var;
                    lVar.invoke(th2);
                    this.f10368c.close(th2);
                    do {
                        Object r02 = ChannelResult.m40getOrNullimpl(this.f10368c.m55tryReceivePtdJZtk());
                        if (r02 == null) {
                            d1Var = null;
                            continue;
                        } else {
                            pVar.invoke(r02, th2);
                            d1Var = d1.f92397a;
                            continue;
                        }
                    } while (d1Var != null);
                }
            });
        }
    }

    public final void e(T t10) {
        Object r72 = this.f10368c.m57trySendJP2dKIU(t10);
        if (r72 instanceof ChannelResult.Closed) {
            Throwable r73 = ChannelResult.m39exceptionOrNullimpl(r72);
            if (r73 == null) {
                r73 = new ClosedSendChannelException("Channel was closed normally");
            }
            throw r73;
        } else if (!ChannelResult.m45isSuccessimpl(r72)) {
            throw new IllegalStateException("Check failed.".toString());
        } else if (this.f10369d.getAndIncrement() == 0) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(this.f10366a, (CoroutineContext) null, (CoroutineStart) null, new SimpleActor$offer$2(this, (c<? super SimpleActor$offer$2>) null), 3, (Object) null);
        }
    }
}
