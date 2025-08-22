package com.tplink.lib.networktoolsbox.ui.port_checker.viewModel;

import android.app.Application;
import com.tplink.base.entity.wireless.wirelessdata.NetworkData;
import com.tplink.lib.networktoolsbox.common.model.GeneralResponse;
import com.tplink.lib.networktoolsbox.common.repository.WifiRepository;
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

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/tplink/lib/networktoolsbox/common/model/GeneralResponse;", "Lcom/tplink/base/entity/wireless/wirelessdata/NetworkData;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.port_checker.viewModel.PortCheckerViewModel$scanCurrentDevice$1$netInfoReq$1", f = "PortCheckerViewModel.kt", i = {}, l = {203}, m = "invokeSuspend", n = {}, s = {})
final class PortCheckerViewModel$scanCurrentDevice$1$netInfoReq$1 extends SuspendLambda implements p<CoroutineScope, c<? super GeneralResponse<NetworkData>>, Object> {
    int label;
    final /* synthetic */ PortCheckerViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PortCheckerViewModel$scanCurrentDevice$1$netInfoReq$1(PortCheckerViewModel portCheckerViewModel, c<? super PortCheckerViewModel$scanCurrentDevice$1$netInfoReq$1> cVar) {
        super(2, cVar);
        this.this$0 = portCheckerViewModel;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new PortCheckerViewModel$scanCurrentDevice$1$netInfoReq$1(this.this$0, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super GeneralResponse<NetworkData>> cVar) {
        return ((PortCheckerViewModel$scanCurrentDevice$1$netInfoReq$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            WifiRepository access$getWifiRepo$p = this.this$0.wifiRepo;
            Application context = this.this$0.getContext();
            this.label = 1;
            obj = access$getWifiRepo$p.getNetworkData(context, this);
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
