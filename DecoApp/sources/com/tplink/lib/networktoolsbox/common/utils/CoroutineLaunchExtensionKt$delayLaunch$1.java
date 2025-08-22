package com.tplink.lib.networktoolsbox.common.utils;

import gm.l;
import gm.p;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d0;
import kotlin.d1;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.common.utils.CoroutineLaunchExtensionKt$delayLaunch$1", f = "CoroutineLaunchExtension.kt", i = {}, l = {61, 62}, m = "invokeSuspend", n = {}, s = {})
final class CoroutineLaunchExtensionKt$delayLaunch$1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    final /* synthetic */ l<c<? super d1>, Object> $block;
    final /* synthetic */ long $timeMills;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CoroutineLaunchExtensionKt$delayLaunch$1(long j10, l<? super c<? super d1>, ? extends Object> lVar, c<? super CoroutineLaunchExtensionKt$delayLaunch$1> cVar) {
        super(2, cVar);
        this.$timeMills = j10;
        this.$block = lVar;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new CoroutineLaunchExtensionKt$delayLaunch$1(this.$timeMills, this.$block, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((CoroutineLaunchExtensionKt$delayLaunch$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            long j10 = this.$timeMills;
            if (j10 >= 0) {
                this.label = 1;
                if (DelayKt.delay(j10, this) == h10) {
                    return h10;
                }
            } else {
                throw new IllegalStateException("timeMills must be positive".toString());
            }
        } else if (i10 == 1) {
            d0.n(obj);
        } else if (i10 == 2) {
            d0.n(obj);
            return d1.f92397a;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        l<c<? super d1>, Object> lVar = this.$block;
        this.label = 2;
        if (lVar.invoke(this) == h10) {
            return h10;
        }
        return d1.f92397a;
    }
}
