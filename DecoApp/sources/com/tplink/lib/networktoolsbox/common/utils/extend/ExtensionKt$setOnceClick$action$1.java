package com.tplink.lib.networktoolsbox.common.utils.extend;

import gm.l;
import gm.p;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d1;
import kotlinx.coroutines.channels.ActorScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H@"}, d2 = {"Lkotlinx/coroutines/channels/ActorScope;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.common.utils.extend.ExtensionKt$setOnceClick$action$1", f = "Extension.kt", i = {}, l = {226, 226}, m = "invokeSuspend", n = {}, s = {})
final class ExtensionKt$setOnceClick$action$1 extends SuspendLambda implements p<ActorScope<d1>, c<? super d1>, Object> {
    final /* synthetic */ l<c<? super d1>, Object> $block;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ExtensionKt$setOnceClick$action$1(l<? super c<? super d1>, ? extends Object> lVar, c<? super ExtensionKt$setOnceClick$action$1> cVar) {
        super(2, cVar);
        this.$block = lVar;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull ActorScope<d1> actorScope, @Nullable c<? super d1> cVar) {
        return ((ExtensionKt$setOnceClick$action$1) create(actorScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        ExtensionKt$setOnceClick$action$1 extensionKt$setOnceClick$action$1 = new ExtensionKt$setOnceClick$action$1(this.$block, cVar);
        extensionKt$setOnceClick$action$1.L$0 = obj;
        return extensionKt$setOnceClick$action$1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0043  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x004f  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.b.h()
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x0028
            if (r1 == r3) goto L_0x001f
            if (r1 != r2) goto L_0x0017
            java.lang.Object r1 = r6.L$0
            kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
            kotlin.d0.n(r7)
            r7 = r1
            goto L_0x0037
        L_0x0017:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L_0x001f:
            java.lang.Object r1 = r6.L$0
            kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
            kotlin.d0.n(r7)
            r4 = r6
            goto L_0x0047
        L_0x0028:
            kotlin.d0.n(r7)
            java.lang.Object r7 = r6.L$0
            kotlinx.coroutines.channels.ActorScope r7 = (kotlinx.coroutines.channels.ActorScope) r7
            kotlinx.coroutines.channels.Channel r7 = r7.getChannel()
            kotlinx.coroutines.channels.ChannelIterator r7 = r7.iterator()
        L_0x0037:
            r1 = r6
        L_0x0038:
            r1.L$0 = r7
            r1.label = r3
            java.lang.Object r4 = r7.hasNext(r1)
            if (r4 != r0) goto L_0x0043
            return r0
        L_0x0043:
            r5 = r1
            r1 = r7
            r7 = r4
            r4 = r5
        L_0x0047:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L_0x0062
            r1.next()
            gm.l<kotlin.coroutines.c<? super kotlin.d1>, java.lang.Object> r7 = r4.$block
            r4.L$0 = r1
            r4.label = r2
            java.lang.Object r7 = r7.invoke(r4)
            if (r7 != r0) goto L_0x005f
            return r0
        L_0x005f:
            r7 = r1
            r1 = r4
            goto L_0x0038
        L_0x0062:
            kotlin.d1 r7 = kotlin.d1.f92397a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.common.utils.extend.ExtensionKt$setOnceClick$action$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
