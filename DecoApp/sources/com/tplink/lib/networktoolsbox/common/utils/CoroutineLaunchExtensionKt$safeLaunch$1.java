package com.tplink.lib.networktoolsbox.common.utils;

import gm.p;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d0;
import kotlin.d1;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.common.utils.CoroutineLaunchExtensionKt$safeLaunch$1", f = "CoroutineLaunchExtension.kt", i = {}, l = {46}, m = "invokeSuspend", n = {}, s = {})
final class CoroutineLaunchExtensionKt$safeLaunch$1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    final /* synthetic */ p<CoroutineScope, c<? super d1>, Object> $block;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CoroutineLaunchExtensionKt$safeLaunch$1(p<? super CoroutineScope, ? super c<? super d1>, ? extends Object> pVar, c<? super CoroutineLaunchExtensionKt$safeLaunch$1> cVar) {
        super(2, cVar);
        this.$block = pVar;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        CoroutineLaunchExtensionKt$safeLaunch$1 coroutineLaunchExtensionKt$safeLaunch$1 = new CoroutineLaunchExtensionKt$safeLaunch$1(this.$block, cVar);
        coroutineLaunchExtensionKt$safeLaunch$1.L$0 = obj;
        return coroutineLaunchExtensionKt$safeLaunch$1;
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((CoroutineLaunchExtensionKt$safeLaunch$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            p<CoroutineScope, c<? super d1>, Object> pVar = this.$block;
            this.label = 1;
            if (pVar.invoke((CoroutineScope) this.L$0, this) == h10) {
                return h10;
            }
        } else if (i10 == 1) {
            d0.n(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return d1.f92397a;
    }
}
