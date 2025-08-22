package com.tplink.apps.network.manager;

import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.context.a;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001aJ\u0012\u001e\b\u0001\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0000 \u0004*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0018\u00010\u00030\u0003 \u0004*$\u0012\u001e\b\u0001\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0000 \u0004*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/apps/network/manager/context/a;", "networkContext", "Lio/reactivex/e0;", "Lcom/tplink/apps/extensions/resource/k;", "kotlin.jvm.PlatformType", "b", "(Lcom/tplink/apps/network/manager/context/a;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class GenericNetworkManager$localConnectSpecifiedDevice$2 extends Lambda implements l<a, e0<? extends k<a>>> {
    final /* synthetic */ GenericNetworkManager this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    GenericNetworkManager$localConnectSpecifiedDevice$2(GenericNetworkManager genericNetworkManager) {
        super(1);
        this.this$0 = genericNetworkManager;
    }

    /* access modifiers changed from: private */
    public static final k c(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (k) lVar.invoke(obj);
    }

    /* renamed from: b */
    public final e0<? extends k<a>> invoke(@NotNull a aVar) {
        f0.p(aVar, "networkContext");
        return this.this$0.h5(aVar).g().o(z.just(k.f29754e.g(aVar))).onErrorReturn(new i1(AnonymousClass1.f44334a));
    }
}
