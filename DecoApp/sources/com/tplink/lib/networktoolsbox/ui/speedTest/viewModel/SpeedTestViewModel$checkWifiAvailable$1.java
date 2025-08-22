package com.tplink.lib.networktoolsbox.ui.speedTest.viewModel;

import com.tplink.lib.networktoolsbox.common.model.GeneralResponse;
import gm.a;
import gm.p;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d0;
import kotlin.d1;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.speedTest.viewModel.SpeedTestViewModel$checkWifiAvailable$1", f = "SpeedTestViewModel.kt", i = {}, l = {437}, m = "invokeSuspend", n = {}, s = {})
final class SpeedTestViewModel$checkWifiAvailable$1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    final /* synthetic */ a<d1> $connectBlock;
    final /* synthetic */ a<d1> $disconnectBlock;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SpeedTestViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SpeedTestViewModel$checkWifiAvailable$1(a<d1> aVar, a<d1> aVar2, SpeedTestViewModel speedTestViewModel, c<? super SpeedTestViewModel$checkWifiAvailable$1> cVar) {
        super(2, cVar);
        this.$disconnectBlock = aVar;
        this.$connectBlock = aVar2;
        this.this$0 = speedTestViewModel;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        SpeedTestViewModel$checkWifiAvailable$1 speedTestViewModel$checkWifiAvailable$1 = new SpeedTestViewModel$checkWifiAvailable$1(this.$disconnectBlock, this.$connectBlock, this.this$0, cVar);
        speedTestViewModel$checkWifiAvailable$1.L$0 = obj;
        return speedTestViewModel$checkWifiAvailable$1;
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((SpeedTestViewModel$checkWifiAvailable$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            Deferred async$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, (CoroutineContext) null, (CoroutineStart) null, new SpeedTestViewModel$checkWifiAvailable$1$wifiInfoReq$1(this.this$0, (c<? super SpeedTestViewModel$checkWifiAvailable$1$wifiInfoReq$1>) null), 3, (Object) null);
            this.label = 1;
            obj = async$default.await(this);
            if (obj == h10) {
                return h10;
            }
        } else if (i10 == 1) {
            d0.n(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        (((GeneralResponse) obj).getResult() == null ? this.$disconnectBlock : this.$connectBlock).invoke();
        return d1.f92397a;
    }
}
