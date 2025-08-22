package com.tplink.lib.networktoolsbox.ui.monitor.viewModel;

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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lio/reactivex/z;", "Lcom/tplink/cloud/bean/common/CloudResult;", "Lcom/tplink/cloud/bean/tool/result/ConnectionIpInfoResult;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel$getWifiNetworkInfo$1$connectionIpInfo$1", f = "MonitorViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MonitorViewModel$getWifiNetworkInfo$1$connectionIpInfo$1 extends SuspendLambda implements p<CoroutineScope, c<? super z<CloudResult<ConnectionIpInfoResult>>>, Object> {
    int label;
    final /* synthetic */ MonitorViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MonitorViewModel$getWifiNetworkInfo$1$connectionIpInfo$1(MonitorViewModel monitorViewModel, c<? super MonitorViewModel$getWifiNetworkInfo$1$connectionIpInfo$1> cVar) {
        super(2, cVar);
        this.this$0 = monitorViewModel;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new MonitorViewModel$getWifiNetworkInfo$1$connectionIpInfo$1(this.this$0, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super z<CloudResult<ConnectionIpInfoResult>>> cVar) {
        return ((MonitorViewModel$getWifiNetworkInfo$1$connectionIpInfo$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = b.h();
        if (this.label == 0) {
            d0.n(obj);
            return this.this$0.cloudRepo.getCurrentConnectionIpInfo();
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
