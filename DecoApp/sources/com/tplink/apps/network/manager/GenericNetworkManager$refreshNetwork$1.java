package com.tplink.apps.network.manager;

import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.context.a;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.apps.network.manager.model.TmpGenericDevice;
import gm.q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\n\u001a\u00020\t2\u0018\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0000H\n¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lcom/tplink/apps/extensions/resource/k;", "", "", "Lcom/tplink/apps/network/manager/model/GenericNetwork;", "cloudNetwork", "localNetwork", "", "Lcom/tplink/apps/network/manager/model/TmpGenericDevice;", "tmpNetwork", "", "a", "(Lcom/tplink/apps/extensions/resource/k;Ljava/util/Map;Lcom/tplink/apps/extensions/resource/k;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
final class GenericNetworkManager$refreshNetwork$1 extends Lambda implements q<k<Map<String, GenericNetwork>>, Map<String, GenericNetwork>, k<List<? extends TmpGenericDevice>>, Boolean> {
    final /* synthetic */ GenericNetworkManager this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    GenericNetworkManager$refreshNetwork$1(GenericNetworkManager genericNetworkManager) {
        super(3);
        this.this$0 = genericNetworkManager;
    }

    @NotNull
    /* renamed from: a */
    public final Boolean invoke(@NotNull k<Map<String, GenericNetwork>> kVar, @NotNull Map<String, GenericNetwork> map, @NotNull k<List<TmpGenericDevice>> kVar2) {
        f0.p(kVar, "cloudNetwork");
        f0.p(map, "localNetwork");
        f0.p(kVar2, "tmpNetwork");
        HashMap hashMap = new HashMap();
        this.this$0.f44319d.c(k.f29754e.g(map), kVar, hashMap, new HashMap());
        List c10 = kVar2.c();
        if (c10 == null) {
            c10 = new ArrayList();
        }
        boolean a42 = this.this$0.Z5(hashMap, c10);
        a N3 = this.this$0.f44330o;
        if (N3 != null) {
            N3.h0(c10, Boolean.valueOf(kVar.g()));
        }
        if (kVar2.d() == null) {
            return Boolean.valueOf(a42);
        }
        Throwable d10 = kVar2.d();
        f0.m(d10);
        throw d10;
    }
}
