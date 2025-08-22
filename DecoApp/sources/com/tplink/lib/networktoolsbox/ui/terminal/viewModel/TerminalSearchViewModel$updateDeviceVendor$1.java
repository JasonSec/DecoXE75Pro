package com.tplink.lib.networktoolsbox.ui.terminal.viewModel;

import com.tplink.cloud.bean.tool.result.LookupMacVendorResult;
import com.tplink.lib.networktoolsbox.common.model.GeneralResponse;
import gm.p;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d0;
import kotlin.d1;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/tplink/lib/networktoolsbox/common/model/GeneralResponse;", "Lcom/tplink/cloud/bean/tool/result/LookupMacVendorResult;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.terminal.viewModel.TerminalSearchViewModel$updateDeviceVendor$1", f = "TerminalSearchViewModel.kt", i = {}, l = {196}, m = "invokeSuspend", n = {}, s = {})
final class TerminalSearchViewModel$updateDeviceVendor$1 extends SuspendLambda implements p<CoroutineScope, c<? super GeneralResponse<LookupMacVendorResult>>, Object> {
    final /* synthetic */ List<String> $macList;
    int label;
    final /* synthetic */ TerminalSearchViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TerminalSearchViewModel$updateDeviceVendor$1(TerminalSearchViewModel terminalSearchViewModel, List<String> list, c<? super TerminalSearchViewModel$updateDeviceVendor$1> cVar) {
        super(2, cVar);
        this.this$0 = terminalSearchViewModel;
        this.$macList = list;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new TerminalSearchViewModel$updateDeviceVendor$1(this.this$0, this.$macList, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super GeneralResponse<LookupMacVendorResult>> cVar) {
        return ((TerminalSearchViewModel$updateDeviceVendor$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            TerminalSearchViewModel terminalSearchViewModel = this.this$0;
            List<String> list = this.$macList;
            this.label = 1;
            obj = terminalSearchViewModel.getVendorLookUpResponse(list, this);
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
