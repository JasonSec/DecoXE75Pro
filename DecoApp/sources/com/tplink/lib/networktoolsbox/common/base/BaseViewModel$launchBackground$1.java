package com.tplink.lib.networktoolsbox.common.base;

import com.tplink.lib.networktoolsbox.common.utils.TpToolsErrMsg;
import com.tplink.lib.networktoolsbox.common.utils.c;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lcom/tplink/lib/networktoolsbox/common/utils/TpToolsErrMsg;", "it", "Lkotlin/d1;", "invoke", "(Lcom/tplink/lib/networktoolsbox/common/utils/TpToolsErrMsg;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class BaseViewModel$launchBackground$1 extends Lambda implements l<TpToolsErrMsg, d1> {
    final /* synthetic */ BaseViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    BaseViewModel$launchBackground$1(BaseViewModel baseViewModel) {
        super(1);
        this.this$0 = baseViewModel;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((TpToolsErrMsg) obj);
        return d1.f92397a;
    }

    public final void invoke(@NotNull TpToolsErrMsg tpToolsErrMsg) {
        f0.p(tpToolsErrMsg, "it");
        this.this$0.getUiEvent().b().n(new c(tpToolsErrMsg));
    }
}
