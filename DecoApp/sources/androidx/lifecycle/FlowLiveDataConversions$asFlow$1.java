package androidx.lifecycle;

import gm.p;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d1;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H@"}, d2 = {"T", "Lkotlinx/coroutines/flow/FlowCollector;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
@DebugMetadata(c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1", f = "FlowLiveData.kt", i = {0, 0, 0, 1, 1, 2, 2}, l = {97, 101, 102}, m = "invokeSuspend", n = {"$this$flow", "channel", "observer", "$this$flow", "observer", "$this$flow", "observer"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$1"})
final class FlowLiveDataConversions$asFlow$1 extends SuspendLambda implements p<FlowCollector<? super T>, c<? super d1>, Object> {
    final /* synthetic */ LiveData<T> $this_asFlow;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    FlowLiveDataConversions$asFlow$1(LiveData<T> liveData, c<? super FlowLiveDataConversions$asFlow$1> cVar) {
        super(2, cVar);
        this.$this_asFlow = liveData;
    }

    /* access modifiers changed from: private */
    public static final void b(Channel channel, Object obj) {
        channel.m57trySendJP2dKIU(obj);
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        FlowLiveDataConversions$asFlow$1 flowLiveDataConversions$asFlow$1 = new FlowLiveDataConversions$asFlow$1(this.$this_asFlow, cVar);
        flowLiveDataConversions$asFlow$1.L$0 = obj;
        return flowLiveDataConversions$asFlow$1;
    }

    @Nullable
    public final Object invoke(@NotNull FlowCollector<? super T> flowCollector, @Nullable c<? super d1> cVar) {
        return ((FlowLiveDataConversions$asFlow$1) create(flowCollector, cVar)).invokeSuspend(d1.f92397a);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v18, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v7, resolved type: kotlinx.coroutines.flow.FlowCollector} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0099 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x009a  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00a7 A[Catch:{ all -> 0x00d8 }] */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.b.h()
            int r1 = r14.label
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L_0x0053
            if (r1 == r4) goto L_0x0043
            if (r1 == r3) goto L_0x002b
            if (r1 != r2) goto L_0x0023
            java.lang.Object r1 = r14.L$2
            kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
            java.lang.Object r4 = r14.L$1
            androidx.lifecycle.g0 r4 = (androidx.lifecycle.g0) r4
            java.lang.Object r6 = r14.L$0
            kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
            kotlin.d0.n(r15)     // Catch:{ all -> 0x003f }
            r15 = r1
            goto L_0x008a
        L_0x0023:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L_0x002b:
            java.lang.Object r1 = r14.L$2
            kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
            java.lang.Object r4 = r14.L$1
            androidx.lifecycle.g0 r4 = (androidx.lifecycle.g0) r4
            java.lang.Object r6 = r14.L$0
            kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
            kotlin.d0.n(r15)     // Catch:{ all -> 0x003f }
            r7 = r6
            r6 = r4
            r4 = r1
            r1 = r14
            goto L_0x009f
        L_0x003f:
            r15 = move-exception
        L_0x0040:
            r1 = r14
            goto L_0x00e1
        L_0x0043:
            java.lang.Object r1 = r14.L$2
            androidx.lifecycle.g0 r1 = (androidx.lifecycle.g0) r1
            java.lang.Object r4 = r14.L$1
            kotlinx.coroutines.channels.Channel r4 = (kotlinx.coroutines.channels.Channel) r4
            java.lang.Object r6 = r14.L$0
            kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
            kotlin.d0.n(r15)
            goto L_0x0085
        L_0x0053:
            kotlin.d0.n(r15)
            java.lang.Object r15 = r14.L$0
            r6 = r15
            kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
            r15 = -1
            r1 = 6
            kotlinx.coroutines.channels.Channel r15 = kotlinx.coroutines.channels.ChannelKt.Channel$default(r15, r5, r5, r1, r5)
            androidx.lifecycle.m r1 = new androidx.lifecycle.m
            r1.<init>(r15)
            kotlinx.coroutines.MainCoroutineDispatcher r7 = kotlinx.coroutines.Dispatchers.getMain()
            kotlinx.coroutines.MainCoroutineDispatcher r7 = r7.getImmediate()
            androidx.lifecycle.FlowLiveDataConversions$asFlow$1$1 r8 = new androidx.lifecycle.FlowLiveDataConversions$asFlow$1$1
            androidx.lifecycle.LiveData<T> r9 = r14.$this_asFlow
            r8.<init>(r9, r1, r5)
            r14.L$0 = r6
            r14.L$1 = r15
            r14.L$2 = r1
            r14.label = r4
            java.lang.Object r4 = kotlinx.coroutines.BuildersKt.withContext(r7, r8, r14)
            if (r4 != r0) goto L_0x0084
            return r0
        L_0x0084:
            r4 = r15
        L_0x0085:
            kotlinx.coroutines.channels.ChannelIterator r15 = r4.iterator()     // Catch:{ all -> 0x00dd }
            r4 = r1
        L_0x008a:
            r1 = r14
        L_0x008b:
            r1.L$0 = r6     // Catch:{ all -> 0x00db }
            r1.L$1 = r4     // Catch:{ all -> 0x00db }
            r1.L$2 = r15     // Catch:{ all -> 0x00db }
            r1.label = r3     // Catch:{ all -> 0x00db }
            java.lang.Object r7 = r15.hasNext(r1)     // Catch:{ all -> 0x00db }
            if (r7 != r0) goto L_0x009a
            return r0
        L_0x009a:
            r13 = r4
            r4 = r15
            r15 = r7
            r7 = r6
            r6 = r13
        L_0x009f:
            java.lang.Boolean r15 = (java.lang.Boolean) r15     // Catch:{ all -> 0x00d8 }
            boolean r15 = r15.booleanValue()     // Catch:{ all -> 0x00d8 }
            if (r15 == 0) goto L_0x00be
            java.lang.Object r15 = r4.next()     // Catch:{ all -> 0x00d8 }
            r1.L$0 = r7     // Catch:{ all -> 0x00d8 }
            r1.L$1 = r6     // Catch:{ all -> 0x00d8 }
            r1.L$2 = r4     // Catch:{ all -> 0x00d8 }
            r1.label = r2     // Catch:{ all -> 0x00d8 }
            java.lang.Object r15 = r7.emit(r15, r1)     // Catch:{ all -> 0x00d8 }
            if (r15 != r0) goto L_0x00ba
            return r0
        L_0x00ba:
            r15 = r4
            r4 = r6
            r6 = r7
            goto L_0x008b
        L_0x00be:
            kotlinx.coroutines.GlobalScope r7 = kotlinx.coroutines.GlobalScope.INSTANCE
            kotlinx.coroutines.MainCoroutineDispatcher r15 = kotlinx.coroutines.Dispatchers.getMain()
            kotlinx.coroutines.MainCoroutineDispatcher r8 = r15.getImmediate()
            r9 = 0
            androidx.lifecycle.FlowLiveDataConversions$asFlow$1$2 r10 = new androidx.lifecycle.FlowLiveDataConversions$asFlow$1$2
            androidx.lifecycle.LiveData<T> r15 = r1.$this_asFlow
            r10.<init>(r15, r6, r5)
            r11 = 2
            r12 = 0
            kotlinx.coroutines.Job unused = kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(r7, r8, r9, r10, r11, r12)
            kotlin.d1 r15 = kotlin.d1.f92397a
            return r15
        L_0x00d8:
            r15 = move-exception
            r4 = r6
            goto L_0x00e1
        L_0x00db:
            r15 = move-exception
            goto L_0x00e1
        L_0x00dd:
            r15 = move-exception
            r4 = r1
            goto L_0x0040
        L_0x00e1:
            kotlinx.coroutines.GlobalScope r6 = kotlinx.coroutines.GlobalScope.INSTANCE
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
            kotlinx.coroutines.MainCoroutineDispatcher r7 = r0.getImmediate()
            r8 = 0
            androidx.lifecycle.FlowLiveDataConversions$asFlow$1$2 r9 = new androidx.lifecycle.FlowLiveDataConversions$asFlow$1$2
            androidx.lifecycle.LiveData<T> r0 = r1.$this_asFlow
            r9.<init>(r0, r4, r5)
            r10 = 2
            r11 = 0
            kotlinx.coroutines.Job unused = kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(r6, r7, r8, r9, r10, r11)
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.FlowLiveDataConversions$asFlow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
