package com.tplink.tpm5.component.more.vpn.view.client.thirdparty.config;

import com.tplink.design.dialog.b;
import gm.l;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 7, 1})
final class PureVpnFragment$subscribeToViewModel$1 extends Lambda implements l<Integer, d1> {
    final /* synthetic */ PureVpnFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PureVpnFragment$subscribeToViewModel$1(PureVpnFragment pureVpnFragment) {
        super(1);
        this.this$0 = pureVpnFragment;
    }

    public final void a(@Nullable Integer num) {
        b.f46261a.d();
        if (num != null && num.intValue() == 401) {
            this.this$0.o4();
        } else {
            this.this$0.x4(new ArrayList());
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Integer) obj);
        return d1.f92397a;
    }
}
