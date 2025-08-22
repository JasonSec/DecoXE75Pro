package com.tplink.apps.network.manager;

import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.context.a;
import com.tplink.tpresourceupdate.b;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/apps/extensions/resource/k;", "", "resource", "Lcom/tplink/apps/network/manager/context/a;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/apps/extensions/resource/k;)Lcom/tplink/apps/network/manager/context/a;"}, k = 3, mv = {1, 7, 1})
final class GenericNetworkManager$reconnectNetwork$1 extends Lambda implements l<k<Boolean>, a> {
    final /* synthetic */ GenericNetworkManager this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    GenericNetworkManager$reconnectNetwork$1(GenericNetworkManager genericNetworkManager) {
        super(1);
        this.this$0 = genericNetworkManager;
    }

    /* renamed from: a */
    public final a invoke(@NotNull k<Boolean> kVar) {
        f0.p(kVar, b.f79972i);
        if (!kVar.g()) {
            a N3 = this.this$0.f44330o;
            f0.m(N3);
            return N3;
        }
        Throwable d10 = kVar.d();
        f0.m(d10);
        throw d10;
    }
}
