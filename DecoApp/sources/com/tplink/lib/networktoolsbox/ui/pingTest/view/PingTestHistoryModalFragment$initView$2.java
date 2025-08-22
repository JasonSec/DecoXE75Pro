package com.tplink.lib.networktoolsbox.ui.pingTest.view;

import com.tplink.design.blank.TPBlankView;
import gm.l;
import ic.k0;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class PingTestHistoryModalFragment$initView$2 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ PingTestHistoryModalFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PingTestHistoryModalFragment$initView$2(PingTestHistoryModalFragment pingTestHistoryModalFragment) {
        super(1);
        this.this$0 = pingTestHistoryModalFragment;
    }

    public final void a(Boolean bool) {
        k0 K2 = this.this$0.X;
        k0 k0Var = null;
        if (K2 == null) {
            f0.S("mBinding");
            K2 = null;
        }
        TPBlankView tPBlankView = K2.f66494b;
        f0.o(bool, "it");
        tPBlankView.setVisibility(bool.booleanValue() ? 0 : 8);
        k0 K22 = this.this$0.X;
        if (K22 == null) {
            f0.S("mBinding");
        } else {
            k0Var = K22;
        }
        k0Var.f66498f.setEndOptionVisible(!bool.booleanValue());
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
