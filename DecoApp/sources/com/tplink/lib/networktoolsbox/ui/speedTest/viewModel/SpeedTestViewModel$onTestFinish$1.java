package com.tplink.lib.networktoolsbox.ui.speedTest.viewModel;

import gm.l;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.a;
import kotlin.d0;
import kotlin.d1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0006\n\u0002\u0018\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.speedTest.viewModel.SpeedTestViewModel$onTestFinish$1", f = "SpeedTestViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class SpeedTestViewModel$onTestFinish$1 extends SuspendLambda implements l<c<? super d1>, Object> {
    int label;
    final /* synthetic */ SpeedTestViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SpeedTestViewModel$onTestFinish$1(SpeedTestViewModel speedTestViewModel, c<? super SpeedTestViewModel$onTestFinish$1> cVar) {
        super(1, cVar);
        this.this$0 = speedTestViewModel;
    }

    @NotNull
    public final c<d1> create(@NotNull c<?> cVar) {
        return new SpeedTestViewModel$onTestFinish$1(this.this$0, cVar);
    }

    @Nullable
    public final Object invoke(@Nullable c<? super d1> cVar) {
        return ((SpeedTestViewModel$onTestFinish$1) create(cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = b.h();
        if (this.label == 0) {
            d0.n(obj);
            this.this$0.showGameResult.n(a.a(true));
            return d1.f92397a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
