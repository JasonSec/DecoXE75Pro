package com.tplink.lib.networktoolsbox.common.base;

import gm.a;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/base/BaseViewModel;", "T", "Lt1/c;", "Lkotlin/d1;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class BaseActivity$askLocationPermission$1 extends Lambda implements a<d1> {
    final /* synthetic */ a<d1> $errorBlock;
    final /* synthetic */ a<d1> $successBlock;
    final /* synthetic */ T $viewModel;
    final /* synthetic */ BaseActivity<T> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    BaseActivity$askLocationPermission$1(BaseActivity<T> baseActivity, T t10, a<d1> aVar, a<d1> aVar2) {
        super(0);
        this.this$0 = baseActivity;
        this.$viewModel = t10;
        this.$successBlock = aVar;
        this.$errorBlock = aVar2;
    }

    public final void invoke() {
        this.this$0.q2(this.$viewModel, this.$successBlock, this.$errorBlock);
    }
}
