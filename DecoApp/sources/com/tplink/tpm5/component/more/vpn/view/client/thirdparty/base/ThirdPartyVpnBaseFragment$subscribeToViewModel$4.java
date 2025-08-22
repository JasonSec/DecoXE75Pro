package com.tplink.tpm5.component.more.vpn.view.client.thirdparty.base;

import com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Lcom/tplink/tpm5/component/more/vpn/bean/ThirdPartyServerBean;", "it", "Lkotlin/d1;", "a", "(Ljava/util/List;)V"}, k = 3, mv = {1, 7, 1})
final class ThirdPartyVpnBaseFragment$subscribeToViewModel$4 extends Lambda implements l<List<ThirdPartyServerBean>, d1> {
    final /* synthetic */ ThirdPartyVpnBaseFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ThirdPartyVpnBaseFragment$subscribeToViewModel$4(ThirdPartyVpnBaseFragment thirdPartyVpnBaseFragment) {
        super(1);
        this.this$0 = thirdPartyVpnBaseFragment;
    }

    public final void a(@Nullable List<ThirdPartyServerBean> list) {
        this.this$0.f4().m0(list == null);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((List) obj);
        return d1.f92397a;
    }
}
