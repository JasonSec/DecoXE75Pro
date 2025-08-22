package com.tplink.lib.networktoolsbox.ui.terminal.viewModel;

import android.app.Application;
import com.tplink.base.entity.wireless.wirelessdata.WiFiData;
import com.tplink.lib.networktoolsbox.common.model.GeneralResponse;
import com.tplink.lib.networktoolsbox.common.repository.ClientScanRepository;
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

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/tplink/lib/networktoolsbox/common/model/GeneralResponse;", "Lcom/tplink/base/entity/wireless/wirelessdata/WiFiData;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.terminal.viewModel.TerminalSearchViewModel$getSsid$1$wifiInfoRequest$1", f = "TerminalSearchViewModel.kt", i = {}, l = {81}, m = "invokeSuspend", n = {}, s = {})
final class TerminalSearchViewModel$getSsid$1$wifiInfoRequest$1 extends SuspendLambda implements p<CoroutineScope, c<? super GeneralResponse<WiFiData>>, Object> {
    int label;
    final /* synthetic */ TerminalSearchViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TerminalSearchViewModel$getSsid$1$wifiInfoRequest$1(TerminalSearchViewModel terminalSearchViewModel, c<? super TerminalSearchViewModel$getSsid$1$wifiInfoRequest$1> cVar) {
        super(2, cVar);
        this.this$0 = terminalSearchViewModel;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new TerminalSearchViewModel$getSsid$1$wifiInfoRequest$1(this.this$0, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super GeneralResponse<WiFiData>> cVar) {
        return ((TerminalSearchViewModel$getSsid$1$wifiInfoRequest$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            ClientScanRepository access$getClientScanRepo$p = this.this$0.clientScanRepo;
            Application app = this.this$0.getApp();
            this.label = 1;
            obj = access$getClientScanRepo$p.getWifiData(app, this);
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
