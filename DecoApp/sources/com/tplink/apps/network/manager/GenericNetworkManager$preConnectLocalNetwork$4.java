package com.tplink.apps.network.manager;

import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.apps.network.manager.repo.n1;
import gm.l;
import io.reactivex.g;
import io.reactivex.subjects.CompletableSubject;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/apps/network/manager/repo/n1;", "preferences", "Lio/reactivex/g;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/apps/network/manager/repo/n1;)Lio/reactivex/g;"}, k = 3, mv = {1, 7, 1})
final class GenericNetworkManager$preConnectLocalNetwork$4 extends Lambda implements l<n1, g> {
    final /* synthetic */ CompletableSubject $preConnectResultSubject;
    final /* synthetic */ GenericNetworkManager this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    GenericNetworkManager$preConnectLocalNetwork$4(GenericNetworkManager genericNetworkManager, CompletableSubject completableSubject) {
        super(1);
        this.this$0 = genericNetworkManager;
        this.$preConnectResultSubject = completableSubject;
    }

    /* renamed from: a */
    public final g invoke(@NotNull n1 n1Var) {
        f0.p(n1Var, "preferences");
        GenericNetworkManager genericNetworkManager = this.this$0;
        GenericNetwork k10 = n1Var.k();
        f0.m(k10);
        return genericNetworkManager.D5(k10, this.$preConnectResultSubject);
    }
}
