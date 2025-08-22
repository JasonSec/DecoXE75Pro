package com.tplink.lib.networktoolsbox.ui.wireless_examine.viewModel;

import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.base.BaseViewModel;
import com.tplink.lib.networktoolsbox.ui.monitor.model.ExamineResult;
import gm.a;
import gm.p;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d0;
import kotlin.d1;
import kotlin.jvm.internal.u;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.wireless_examine.viewModel.WirelessExamineHistoryViewModel$deleteOneHistory$1", f = "WirelessExamineHistoryViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class WirelessExamineHistoryViewModel$deleteOneHistory$1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    final /* synthetic */ ExamineResult $item;
    int label;
    final /* synthetic */ WirelessExamineHistoryViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WirelessExamineHistoryViewModel$deleteOneHistory$1(WirelessExamineHistoryViewModel wirelessExamineHistoryViewModel, ExamineResult examineResult, c<? super WirelessExamineHistoryViewModel$deleteOneHistory$1> cVar) {
        super(2, cVar);
        this.this$0 = wirelessExamineHistoryViewModel;
        this.$item = examineResult;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new WirelessExamineHistoryViewModel$deleteOneHistory$1(this.this$0, this.$item, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((WirelessExamineHistoryViewModel$deleteOneHistory$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = b.h();
        if (this.label == 0) {
            d0.n(obj);
            this.this$0.wifiRepository.deleteOneItem(this.this$0.context, this.$item);
            this.this$0.getUiEvent().d().n(new com.tplink.lib.networktoolsbox.common.utils.c(new BaseViewModel.a(this.this$0.getString(c.r.tools_common_success), (String) null, (a) null, 6, (u) null)));
            this.this$0.getHistoryList();
            return d1.f92397a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
