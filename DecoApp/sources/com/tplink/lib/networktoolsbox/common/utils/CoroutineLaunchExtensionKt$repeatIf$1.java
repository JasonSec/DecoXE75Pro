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
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.common.utils.CoroutineLaunchExtensionKt$repeatIf$1", f = "CoroutineLaunchExtension.kt", i = {0, 1}, l = {107, 108}, m = "invokeSuspend", n = {"start", "start"}, s = {"I$0", "I$0"})
final class CoroutineLaunchExtensionKt$repeatIf$1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    final /* synthetic */ p<Integer, c<? super d1>, Object> $block;
    final /* synthetic */ a<d1> $completeBlock;
    final /* synthetic */ long $interval;
    final /* synthetic */ a<Boolean> $predicate;
    int I$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CoroutineLaunchExtensionKt$repeatIf$1(long j10, a<Boolean> aVar, p<? super Integer, ? super c<? super d1>, ? extends Object> pVar, a<d1> aVar2, c<? super CoroutineLaunchExtensionKt$repeatIf$1> cVar) {
        super(2, cVar);
        this.$interval = j10;
        this.$predicate = aVar;
        this.$block = pVar;
        this.$completeBlock = aVar2;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new CoroutineLaunchExtensionKt$repeatIf$1(this.$interval, this.$predicate, this.$block, this.$completeBlock, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((CoroutineLaunchExtensionKt$repeatIf$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0043  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0063 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0068  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.b.h()
            int r1 = r8.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x0023
            if (r1 == r3) goto L_0x001c
            if (r1 != r2) goto L_0x0014
            int r1 = r8.I$0
            kotlin.d0.n(r9)
            goto L_0x0034
        L_0x0014:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L_0x001c:
            int r1 = r8.I$0
            kotlin.d0.n(r9)
            r9 = r8
            goto L_0x0057
        L_0x0023:
            kotlin.d0.n(r9)
            long r4 = r8.$interval
            r6 = 0
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            r1 = 0
            if (r9 < 0) goto L_0x0031
            r9 = r3
            goto L_0x0032
        L_0x0031:
            r9 = r1
        L_0x0032:
            if (r9 == 0) goto L_0x006e
        L_0x0034:
            r9 = r8
        L_0x0035:
            gm.a<java.lang.Boolean> r4 = r9.$predicate
            java.lang.Object r4 = r4.invoke()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 != 0) goto L_0x0064
            gm.p<java.lang.Integer, kotlin.coroutines.c<? super kotlin.d1>, java.lang.Object> r4 = r9.$block
            int r5 = r1 + 1
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.a.f(r1)
            r9.I$0 = r5
            r9.label = r3
            java.lang.Object r1 = r4.invoke(r1, r9)
            if (r1 != r0) goto L_0x0056
            return r0
        L_0x0056:
            r1 = r5
        L_0x0057:
            long r4 = r9.$interval
            r9.I$0 = r1
            r9.label = r2
            java.lang.Object r4 = kotlinx.coroutines.DelayKt.delay(r4, r9)
            if (r4 != r0) goto L_0x0035
            return r0
        L_0x0064:
            gm.a<kotlin.d1> r9 = r9.$completeBlock
            if (r9 == 0) goto L_0x006b
            r9.invoke()
        L_0x006b:
            kotlin.d1 r9 = kotlin.d1.f92397a
            return r9
        L_0x006e:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "interval time must be positive"
            java.lang.String r0 = r0.toString()
            r9.<init>(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.common.utils.CoroutineLaunchExtensionKt$repeatIf$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
