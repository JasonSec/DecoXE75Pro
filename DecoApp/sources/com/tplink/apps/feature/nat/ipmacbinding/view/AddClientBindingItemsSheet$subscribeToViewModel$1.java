package com.tplink.apps.feature.nat.ipmacbinding.view;

import com.tplink.apps.data.nat.ipmacbinding.model.IpMacBindingClient;
import com.tplink.apps.extensions.resource.k;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class AddClientBindingItemsSheet$subscribeToViewModel$1 extends FunctionReferenceImpl implements l<k<List<? extends IpMacBindingClient>>, d1> {
    AddClientBindingItemsSheet$subscribeToViewModel$1(Object obj) {
        super(1, obj, AddClientBindingItemsSheet.class, "handleIPMacBindingClientListResult", "handleIPMacBindingClientListResult(Lcom/tplink/apps/extensions/resource/Resource;)V", 0);
    }

    public final void i(@NotNull k<List<IpMacBindingClient>> kVar) {
        f0.p(kVar, "p0");
        ((AddClientBindingItemsSheet) this.receiver).M3(kVar);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        i((k) obj);
        return d1.f92397a;
    }
}
