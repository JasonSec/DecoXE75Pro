package com.tplink.lib.networktoolsbox.common.base;

import com.tplink.lib.networktoolsbox.common.base.BaseViewModel;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/base/BaseViewModel$UIChange;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseViewModel;", "a", "()Lcom/tplink/lib/networktoolsbox/common/base/BaseViewModel$UIChange;"}, k = 3, mv = {1, 7, 1})
final class BaseViewModel$uiEvent$2 extends Lambda implements a<BaseViewModel.UIChange> {
    final /* synthetic */ BaseViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    BaseViewModel$uiEvent$2(BaseViewModel baseViewModel) {
        super(0);
        this.this$0 = baseViewModel;
    }

    @NotNull
    /* renamed from: a */
    public final BaseViewModel.UIChange invoke() {
        return new BaseViewModel.UIChange();
    }
}
