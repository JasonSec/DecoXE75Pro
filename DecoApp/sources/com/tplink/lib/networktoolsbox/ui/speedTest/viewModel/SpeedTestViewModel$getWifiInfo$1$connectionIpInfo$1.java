package com.tplink.lib.networktoolsbox.ui.speedTest.viewModel;

import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.tool.result.ConnectionIpInfoResult;
import gm.p;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d0;
import kotlin.d1;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.rx2.RxAwaitKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/tplink/cloud/bean/common/CloudResult;", "Lcom/tplink/cloud/bean/tool/result/ConnectionIpInfoResult;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.speedTest.viewModel.SpeedTestViewModel$getWifiInfo$1$connectionIpInfo$1", f = "SpeedTestViewModel.kt", i = {}, l = {343}, m = "invokeSuspend", n = {}, s = {})
final class SpeedTestViewModel$getWifiInfo$1$connectionIpInfo$1 extends SuspendLambda implements p<CoroutineScope, c<? super CloudResult<ConnectionIpInfoResult>>, Object> {
    int label;
    final /* synthetic */ SpeedTestViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SpeedTestViewModel$getWifiInfo$1$connectionIpInfo$1(SpeedTestViewModel speedTestViewModel, c<? super SpeedTestViewModel$getWifiInfo$1$connectionIpInfo$1> cVar) {
        super(2, cVar);
        this.this$0 = speedTestViewModel;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new SpeedTestViewModel$getWifiInfo$1$connectionIpInfo$1(this.this$0, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super CloudResult<ConnectionIpInfoResult>> cVar) {
        return ((SpeedTestViewModel$getWifiInfo$1$connectionIpInfo$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            z<CloudResult<ConnectionIpInfoResult>> currentConnectionIpInfo = this.this$0.cloudRepo.getCurrentConnectionIpInfo();
            this.label = 1;
            obj = RxAwaitKt.awaitFirstOrNull(currentConnectionIpInfo, this);
            if (obj == h10) {
                return h10;
            }
        } else if (i10 == 1) {
            d0.n(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return obj;
    }
}
