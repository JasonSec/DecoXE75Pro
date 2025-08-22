package com.tplink.tpm5.component.more.vpn.repository;

import com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean;
import gm.l;
import io.reactivex.disposables.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lio/reactivex/disposables/b;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "invoke", "(Lio/reactivex/disposables/b;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class MeshVPNServerRepository$modifyAccount$1 extends Lambda implements l<b, d1> {
    final /* synthetic */ List<AccountBean> $accountList;
    final /* synthetic */ String $vpnType;
    final /* synthetic */ MeshVPNServerRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MeshVPNServerRepository$modifyAccount$1(MeshVPNServerRepository meshVPNServerRepository, String str, List<AccountBean> list) {
        super(1);
        this.this$0 = meshVPNServerRepository;
        this.$vpnType = str;
        this.$accountList = list;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((b) obj);
        return d1.f92397a;
    }

    public final void invoke(b bVar) {
        this.this$0.v0(this.$vpnType, this.$accountList);
    }
}
