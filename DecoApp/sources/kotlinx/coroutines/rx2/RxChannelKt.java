package kotlinx.coroutines.rx2;

import io.reactivex.e0;
import io.reactivex.w;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlinx.coroutines.channels.ReceiveChannel;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\u0005\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0002HHø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a7\u0010\u0005\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00072\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0002HHø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\b\u001a\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0001\u001a\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0001\u001a\u001e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0007\u001a\u001e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0007\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"T", "Lio/reactivex/w;", "Lkotlin/Function1;", "Lkotlin/d1;", "action", "collect", "(Lio/reactivex/w;Lgm/l;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lio/reactivex/e0;", "(Lio/reactivex/e0;Lgm/l;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/ReceiveChannel;", "toChannel", "openSubscription", "kotlinx-coroutines-rx2"}, k = 2, mv = {1, 6, 0})
public final class RxChannelKt {
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x006d A[Catch:{ all -> 0x0085 }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final <T> java.lang.Object collect(@org.jetbrains.annotations.NotNull io.reactivex.e0<T> r5, @org.jetbrains.annotations.NotNull gm.l<? super T, kotlin.d1> r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.c<? super kotlin.d1> r7) {
        /*
            boolean r0 = r7 instanceof kotlinx.coroutines.rx2.RxChannelKt$collect$2
            if (r0 == 0) goto L_0x0013
            r0 = r7
            kotlinx.coroutines.rx2.RxChannelKt$collect$2 r0 = (kotlinx.coroutines.rx2.RxChannelKt$collect$2) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            kotlinx.coroutines.rx2.RxChannelKt$collect$2 r0 = new kotlinx.coroutines.rx2.RxChannelKt$collect$2
            r0.<init>(r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.b.h()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0044
            if (r2 != r3) goto L_0x003c
            java.lang.Object r5 = r0.L$2
            kotlinx.coroutines.channels.ChannelIterator r5 = (kotlinx.coroutines.channels.ChannelIterator) r5
            java.lang.Object r6 = r0.L$1
            kotlinx.coroutines.channels.ReceiveChannel r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6
            java.lang.Object r2 = r0.L$0
            gm.l r2 = (gm.l) r2
            kotlin.d0.n(r7)     // Catch:{ all -> 0x003a }
            r4 = r0
            r0 = r6
            r6 = r2
        L_0x0037:
            r2 = r1
            r1 = r4
            goto L_0x0065
        L_0x003a:
            r5 = move-exception
            goto L_0x008f
        L_0x003c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0044:
            kotlin.d0.n(r7)
            kotlinx.coroutines.channels.ReceiveChannel r5 = toChannel(r5)
            kotlinx.coroutines.channels.ChannelIterator r7 = r5.iterator()     // Catch:{ all -> 0x008b }
            r4 = r7
            r7 = r5
            r5 = r4
        L_0x0052:
            r0.L$0 = r6     // Catch:{ all -> 0x0088 }
            r0.L$1 = r7     // Catch:{ all -> 0x0088 }
            r0.L$2 = r5     // Catch:{ all -> 0x0088 }
            r0.label = r3     // Catch:{ all -> 0x0088 }
            java.lang.Object r2 = r5.hasNext(r0)     // Catch:{ all -> 0x0088 }
            if (r2 != r1) goto L_0x0061
            return r1
        L_0x0061:
            r4 = r0
            r0 = r7
            r7 = r2
            goto L_0x0037
        L_0x0065:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch:{ all -> 0x0085 }
            boolean r7 = r7.booleanValue()     // Catch:{ all -> 0x0085 }
            if (r7 == 0) goto L_0x0078
            java.lang.Object r7 = r5.next()     // Catch:{ all -> 0x0085 }
            r6.invoke(r7)     // Catch:{ all -> 0x0085 }
            r7 = r0
            r0 = r1
            r1 = r2
            goto L_0x0052
        L_0x0078:
            kotlin.jvm.internal.c0.d(r3)
            r5 = 0
            kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r0, r5)
            kotlin.jvm.internal.c0.c(r3)
            kotlin.d1 r5 = kotlin.d1.f92397a
            return r5
        L_0x0085:
            r5 = move-exception
            r6 = r0
            goto L_0x008f
        L_0x0088:
            r5 = move-exception
            r6 = r7
            goto L_0x008f
        L_0x008b:
            r6 = move-exception
            r4 = r6
            r6 = r5
            r5 = r4
        L_0x008f:
            throw r5     // Catch:{ all -> 0x0090 }
        L_0x0090:
            r7 = move-exception
            kotlin.jvm.internal.c0.d(r3)
            kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r6, r5)
            kotlin.jvm.internal.c0.c(r3)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.rx2.RxChannelKt.collect(io.reactivex.e0, gm.l, kotlin.coroutines.c):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x006d A[Catch:{ all -> 0x0085 }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final <T> java.lang.Object collect(@org.jetbrains.annotations.NotNull io.reactivex.w<T> r5, @org.jetbrains.annotations.NotNull gm.l<? super T, kotlin.d1> r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.c<? super kotlin.d1> r7) {
        /*
            boolean r0 = r7 instanceof kotlinx.coroutines.rx2.RxChannelKt$collect$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            kotlinx.coroutines.rx2.RxChannelKt$collect$1 r0 = (kotlinx.coroutines.rx2.RxChannelKt$collect$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            kotlinx.coroutines.rx2.RxChannelKt$collect$1 r0 = new kotlinx.coroutines.rx2.RxChannelKt$collect$1
            r0.<init>(r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.b.h()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0044
            if (r2 != r3) goto L_0x003c
            java.lang.Object r5 = r0.L$2
            kotlinx.coroutines.channels.ChannelIterator r5 = (kotlinx.coroutines.channels.ChannelIterator) r5
            java.lang.Object r6 = r0.L$1
            kotlinx.coroutines.channels.ReceiveChannel r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6
            java.lang.Object r2 = r0.L$0
            gm.l r2 = (gm.l) r2
            kotlin.d0.n(r7)     // Catch:{ all -> 0x003a }
            r4 = r0
            r0 = r6
            r6 = r2
        L_0x0037:
            r2 = r1
            r1 = r4
            goto L_0x0065
        L_0x003a:
            r5 = move-exception
            goto L_0x008f
        L_0x003c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0044:
            kotlin.d0.n(r7)
            kotlinx.coroutines.channels.ReceiveChannel r5 = toChannel(r5)
            kotlinx.coroutines.channels.ChannelIterator r7 = r5.iterator()     // Catch:{ all -> 0x008b }
            r4 = r7
            r7 = r5
            r5 = r4
        L_0x0052:
            r0.L$0 = r6     // Catch:{ all -> 0x0088 }
            r0.L$1 = r7     // Catch:{ all -> 0x0088 }
            r0.L$2 = r5     // Catch:{ all -> 0x0088 }
            r0.label = r3     // Catch:{ all -> 0x0088 }
            java.lang.Object r2 = r5.hasNext(r0)     // Catch:{ all -> 0x0088 }
            if (r2 != r1) goto L_0x0061
            return r1
        L_0x0061:
            r4 = r0
            r0 = r7
            r7 = r2
            goto L_0x0037
        L_0x0065:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch:{ all -> 0x0085 }
            boolean r7 = r7.booleanValue()     // Catch:{ all -> 0x0085 }
            if (r7 == 0) goto L_0x0078
            java.lang.Object r7 = r5.next()     // Catch:{ all -> 0x0085 }
            r6.invoke(r7)     // Catch:{ all -> 0x0085 }
            r7 = r0
            r0 = r1
            r1 = r2
            goto L_0x0052
        L_0x0078:
            kotlin.jvm.internal.c0.d(r3)
            r5 = 0
            kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r0, r5)
            kotlin.jvm.internal.c0.c(r3)
            kotlin.d1 r5 = kotlin.d1.f92397a
            return r5
        L_0x0085:
            r5 = move-exception
            r6 = r0
            goto L_0x008f
        L_0x0088:
            r5 = move-exception
            r6 = r7
            goto L_0x008f
        L_0x008b:
            r6 = move-exception
            r4 = r6
            r6 = r5
            r5 = r4
        L_0x008f:
            throw r5     // Catch:{ all -> 0x0090 }
        L_0x0090:
            r7 = move-exception
            kotlin.jvm.internal.c0.d(r3)
            kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r6, r5)
            kotlin.jvm.internal.c0.c(r3)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.rx2.RxChannelKt.collect(io.reactivex.w, gm.l, kotlin.coroutines.c):java.lang.Object");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0037, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0038, code lost:
        kotlin.jvm.internal.c0.d(1);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r3, r4);
        kotlin.jvm.internal.c0.c(1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0041, code lost:
        throw r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static final <T> java.lang.Object collect$$forInline(io.reactivex.e0<T> r3, gm.l<? super T, kotlin.d1> r4, kotlin.coroutines.c<? super kotlin.d1> r5) {
        /*
            kotlinx.coroutines.channels.ReceiveChannel r3 = toChannel(r3)
            r5 = 1
            kotlinx.coroutines.channels.ChannelIterator r0 = r3.iterator()     // Catch:{ all -> 0x0035 }
        L_0x0009:
            r1 = 3
            kotlin.jvm.internal.c0.e(r1)     // Catch:{ all -> 0x0035 }
            r1 = 0
            kotlin.jvm.internal.c0.e(r1)     // Catch:{ all -> 0x0035 }
            r1 = 0
            java.lang.Object r2 = r0.hasNext(r1)     // Catch:{ all -> 0x0035 }
            kotlin.jvm.internal.c0.e(r5)     // Catch:{ all -> 0x0035 }
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch:{ all -> 0x0035 }
            boolean r2 = r2.booleanValue()     // Catch:{ all -> 0x0035 }
            if (r2 == 0) goto L_0x0029
            java.lang.Object r1 = r0.next()     // Catch:{ all -> 0x0035 }
            r4.invoke(r1)     // Catch:{ all -> 0x0035 }
            goto L_0x0009
        L_0x0029:
            kotlin.d1 r4 = kotlin.d1.f92397a     // Catch:{ all -> 0x0035 }
            kotlin.jvm.internal.c0.d(r5)
            kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r3, r1)
            kotlin.jvm.internal.c0.c(r5)
            return r4
        L_0x0035:
            r4 = move-exception
            throw r4     // Catch:{ all -> 0x0037 }
        L_0x0037:
            r0 = move-exception
            kotlin.jvm.internal.c0.d(r5)
            kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r3, r4)
            kotlin.jvm.internal.c0.c(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.rx2.RxChannelKt.collect$$forInline(io.reactivex.e0, gm.l, kotlin.coroutines.c):java.lang.Object");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0037, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0038, code lost:
        kotlin.jvm.internal.c0.d(1);
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r3, r4);
        kotlin.jvm.internal.c0.c(1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0041, code lost:
        throw r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static final <T> java.lang.Object collect$$forInline(io.reactivex.w<T> r3, gm.l<? super T, kotlin.d1> r4, kotlin.coroutines.c<? super kotlin.d1> r5) {
        /*
            kotlinx.coroutines.channels.ReceiveChannel r3 = toChannel(r3)
            r5 = 1
            kotlinx.coroutines.channels.ChannelIterator r0 = r3.iterator()     // Catch:{ all -> 0x0035 }
        L_0x0009:
            r1 = 3
            kotlin.jvm.internal.c0.e(r1)     // Catch:{ all -> 0x0035 }
            r1 = 0
            kotlin.jvm.internal.c0.e(r1)     // Catch:{ all -> 0x0035 }
            r1 = 0
            java.lang.Object r2 = r0.hasNext(r1)     // Catch:{ all -> 0x0035 }
            kotlin.jvm.internal.c0.e(r5)     // Catch:{ all -> 0x0035 }
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch:{ all -> 0x0035 }
            boolean r2 = r2.booleanValue()     // Catch:{ all -> 0x0035 }
            if (r2 == 0) goto L_0x0029
            java.lang.Object r1 = r0.next()     // Catch:{ all -> 0x0035 }
            r4.invoke(r1)     // Catch:{ all -> 0x0035 }
            goto L_0x0009
        L_0x0029:
            kotlin.d1 r4 = kotlin.d1.f92397a     // Catch:{ all -> 0x0035 }
            kotlin.jvm.internal.c0.d(r5)
            kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r3, r1)
            kotlin.jvm.internal.c0.c(r5)
            return r4
        L_0x0035:
            r4 = move-exception
            throw r4     // Catch:{ all -> 0x0037 }
        L_0x0037:
            r0 = move-exception
            kotlin.jvm.internal.c0.d(r5)
            kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r3, r4)
            kotlin.jvm.internal.c0.c(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.rx2.RxChannelKt.collect$$forInline(io.reactivex.w, gm.l, kotlin.coroutines.c):java.lang.Object");
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Deprecated in the favour of Flow")
    public static final /* synthetic */ ReceiveChannel openSubscription(e0 e0Var) {
        SubscriptionChannel subscriptionChannel = new SubscriptionChannel();
        e0Var.subscribe(subscriptionChannel);
        return subscriptionChannel;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Deprecated in the favour of Flow")
    public static final /* synthetic */ ReceiveChannel openSubscription(w wVar) {
        SubscriptionChannel subscriptionChannel = new SubscriptionChannel();
        wVar.a(subscriptionChannel);
        return subscriptionChannel;
    }

    @NotNull
    @PublishedApi
    public static final <T> ReceiveChannel<T> toChannel(@NotNull e0<T> e0Var) {
        SubscriptionChannel subscriptionChannel = new SubscriptionChannel();
        e0Var.subscribe(subscriptionChannel);
        return subscriptionChannel;
    }

    @NotNull
    @PublishedApi
    public static final <T> ReceiveChannel<T> toChannel(@NotNull w<T> wVar) {
        SubscriptionChannel subscriptionChannel = new SubscriptionChannel();
        wVar.a(subscriptionChannel);
        return subscriptionChannel;
    }
}
