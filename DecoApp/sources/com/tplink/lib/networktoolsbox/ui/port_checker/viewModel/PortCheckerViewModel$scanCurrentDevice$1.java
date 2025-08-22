package com.tplink.lib.networktoolsbox.ui.port_checker.viewModel;

import androidx.constraintlayout.core.motion.utils.v;
import com.tplink.base.entity.wireless.wirelessdata.NetworkData;
import com.tplink.lib.networktoolsbox.common.model.GeneralResponse;
import com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode;
import com.tplink.lib.networktoolsbox.common.utils.TpToolsErrMsg;
import gm.p;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.a;
import kotlin.d0;
import kotlin.d1;
import kotlin.jvm.internal.u;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.port_checker.viewModel.PortCheckerViewModel$scanCurrentDevice$1", f = "PortCheckerViewModel.kt", i = {}, l = {204}, m = "invokeSuspend", n = {}, s = {})
final class PortCheckerViewModel$scanCurrentDevice$1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PortCheckerViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PortCheckerViewModel$scanCurrentDevice$1(PortCheckerViewModel portCheckerViewModel, c<? super PortCheckerViewModel$scanCurrentDevice$1> cVar) {
        super(2, cVar);
        this.this$0 = portCheckerViewModel;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        PortCheckerViewModel$scanCurrentDevice$1 portCheckerViewModel$scanCurrentDevice$1 = new PortCheckerViewModel$scanCurrentDevice$1(this.this$0, cVar);
        portCheckerViewModel$scanCurrentDevice$1.L$0 = obj;
        return portCheckerViewModel$scanCurrentDevice$1;
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((PortCheckerViewModel$scanCurrentDevice$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        NetworkData networkData;
        Object h10 = b.h();
        int i10 = this.label;
        boolean z10 = true;
        if (i10 == 0) {
            d0.n(obj);
            Deferred async$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, (CoroutineContext) null, (CoroutineStart) null, new PortCheckerViewModel$scanCurrentDevice$1$netInfoReq$1(this.this$0, (c<? super PortCheckerViewModel$scanCurrentDevice$1$netInfoReq$1>) null), 3, (Object) null);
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
        GeneralResponse generalResponse = (GeneralResponse) obj;
        if (generalResponse.isSuccess() && (networkData = (NetworkData) generalResponse.getResult()) != null) {
            PortCheckerViewModel portCheckerViewModel = this.this$0;
            String str = networkData.gateway;
            if (!(str == null || str.length() == 0)) {
                z10 = false;
            }
            if (z10) {
                portCheckerViewModel.showScanContent.q(a.a(false));
                portCheckerViewModel.getUiEvent().b().n(new com.tplink.lib.networktoolsbox.common.utils.c(new TpToolsErrMsg((String) null, (String) null, TpToolsErrorCode.ERROR_CODE_NO_NETWORK, (String) null, (String) null, (Integer) null, (Integer) null, (gm.a) null, (gm.a) null, v.g.f6260o, (u) null)));
            } else {
                portCheckerViewModel.startCheckPort(networkData.gateway);
            }
        }
        return d1.f92397a;
    }
}
