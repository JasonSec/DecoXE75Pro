package com.tplink.apps.network.manager;

import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericNetwork;
import gm.l;
import io.reactivex.subjects.CompletableSubject;
import java.util.Map;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import ta.a;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u000622\u0010\u0005\u001a.\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001 \u0004*\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/tplink/apps/extensions/resource/k;", "", "", "Lcom/tplink/apps/network/manager/model/GenericNetwork;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/extensions/resource/k;)V"}, k = 3, mv = {1, 7, 1})
final class GenericNetworkManager$asyncFetchAccountNetwork$3 extends Lambda implements l<k<Map<String, ? extends GenericNetwork>>, d1> {
    final /* synthetic */ String $filterDeviceKey;
    final /* synthetic */ CompletableSubject $preConnectResultSubject;
    final /* synthetic */ String $preferDeviceKey;
    final /* synthetic */ GenericNetworkManager this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    GenericNetworkManager$asyncFetchAccountNetwork$3(GenericNetworkManager genericNetworkManager, CompletableSubject completableSubject, String str, String str2) {
        super(1);
        this.this$0 = genericNetworkManager;
        this.$preConnectResultSubject = completableSubject;
        this.$preferDeviceKey = str;
        this.$filterDeviceKey = str2;
    }

    public final void a(k<Map<String, GenericNetwork>> kVar) {
        GenericNetworkManager genericNetworkManager = this.this$0;
        f0.o(kVar, "it");
        genericNetworkManager.n4(kVar, this.$preConnectResultSubject, this.$preferDeviceKey, this.$filterDeviceKey);
        if (kVar.g() && a.g(kVar.d())) {
            this.this$0.f44323h.n(Boolean.TRUE);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((k) obj);
        return d1.f92397a;
    }
}
