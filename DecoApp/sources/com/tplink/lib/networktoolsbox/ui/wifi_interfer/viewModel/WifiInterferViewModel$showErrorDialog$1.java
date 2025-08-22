package com.tplink.lib.networktoolsbox.ui.wifi_interfer.viewModel;

import gm.a;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/d1;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class WifiInterferViewModel$showErrorDialog$1 extends Lambda implements a<d1> {
    final /* synthetic */ l<Integer, d1> $block;
    final /* synthetic */ int $code;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WifiInterferViewModel$showErrorDialog$1(l<? super Integer, d1> lVar, int i10) {
        super(0);
        this.$block = lVar;
        this.$code = i10;
    }

    public final void invoke() {
        l<Integer, d1> lVar = this.$block;
        if (lVar != null) {
            lVar.invoke(Integer.valueOf(this.$code));
        }
    }
}
