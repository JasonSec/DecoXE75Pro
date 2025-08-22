package com.tplink.lib.networktoolsbox.common.utils;

import gm.a;
import gm.p;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d1;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.common.utils.CoroutineLaunchExtensionKt$repeatLaunch$1", f = "CoroutineLaunchExtension.kt", i = {}, l = {90, 91}, m = "invokeSuspend", n = {}, s = {})
final class CoroutineLaunchExtensionKt$repeatLaunch$1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    final /* synthetic */ p<Integer, c<? super d1>, Object> $block;
    final /* synthetic */ a<d1> $completeBlock;
    final /* synthetic */ int $count;
    final /* synthetic */ long $interval;
    int I$0;
    int I$1;
    long J$0;
    Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CoroutineLaunchExtensionKt$repeatLaunch$1(long j10, int i10, a<d1> aVar, p<? super Integer, ? super c<? super d1>, ? extends Object> pVar, c<? super CoroutineLaunchExtensionKt$repeatLaunch$1> cVar) {
        super(2, cVar);
        this.$interval = j10;
        this.$count = i10;
        this.$completeBlock = aVar;
        this.$block = pVar;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new CoroutineLaunchExtensionKt$repeatLaunch$1(this.$interval, this.$count, this.$completeBlock, this.$block, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((CoroutineLaunchExtensionKt$repeatLaunch$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x0080  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.b.h()
            int r1 = r10.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x0038
            if (r1 == r3) goto L_0x0028
            if (r1 != r2) goto L_0x0020
            int r1 = r10.I$1
            long r4 = r10.J$0
            int r6 = r10.I$0
            java.lang.Object r7 = r10.L$0
            gm.p r7 = (gm.p) r7
            kotlin.d0.n(r11)
            r11 = r6
            r6 = r7
            r7 = r10
            goto L_0x0083
        L_0x0020:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L_0x0028:
            int r1 = r10.I$1
            long r4 = r10.J$0
            int r6 = r10.I$0
            java.lang.Object r7 = r10.L$0
            gm.p r7 = (gm.p) r7
            kotlin.d0.n(r11)
            r11 = r7
            r7 = r10
            goto L_0x006f
        L_0x0038:
            kotlin.d0.n(r11)
            long r4 = r10.$interval
            r6 = 0
            int r11 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            r1 = 0
            if (r11 < 0) goto L_0x0046
            r11 = r3
            goto L_0x0047
        L_0x0046:
            r11 = r1
        L_0x0047:
            if (r11 == 0) goto L_0x009b
            int r11 = r10.$count
            if (r11 <= 0) goto L_0x004f
            r6 = r3
            goto L_0x0050
        L_0x004f:
            r6 = r1
        L_0x0050:
            if (r6 == 0) goto L_0x008f
            gm.p<java.lang.Integer, kotlin.coroutines.c<? super kotlin.d1>, java.lang.Object> r6 = r10.$block
            r7 = r10
        L_0x0055:
            if (r1 >= r11) goto L_0x0085
            java.lang.Integer r8 = kotlin.coroutines.jvm.internal.a.f(r1)
            r7.L$0 = r6
            r7.I$0 = r11
            r7.J$0 = r4
            r7.I$1 = r1
            r7.label = r3
            java.lang.Object r8 = r6.invoke(r8, r7)
            if (r8 != r0) goto L_0x006c
            return r0
        L_0x006c:
            r9 = r6
            r6 = r11
            r11 = r9
        L_0x006f:
            r7.L$0 = r11
            r7.I$0 = r6
            r7.J$0 = r4
            r7.I$1 = r1
            r7.label = r2
            java.lang.Object r8 = kotlinx.coroutines.DelayKt.delay(r4, r7)
            if (r8 != r0) goto L_0x0080
            return r0
        L_0x0080:
            r9 = r6
            r6 = r11
            r11 = r9
        L_0x0083:
            int r1 = r1 + r3
            goto L_0x0055
        L_0x0085:
            gm.a<kotlin.d1> r11 = r7.$completeBlock
            if (r11 == 0) goto L_0x008c
            r11.invoke()
        L_0x008c:
            kotlin.d1 r11 = kotlin.d1.f92397a
            return r11
        L_0x008f:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "repeat count must larger than 0"
            java.lang.String r0 = r0.toString()
            r11.<init>(r0)
            throw r11
        L_0x009b:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "interval time must be positive"
            java.lang.String r0 = r0.toString()
            r11.<init>(r0)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.common.utils.CoroutineLaunchExtensionKt$repeatLaunch$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
