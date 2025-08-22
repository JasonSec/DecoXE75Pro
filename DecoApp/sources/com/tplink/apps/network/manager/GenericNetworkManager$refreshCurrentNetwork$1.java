package com.tplink.apps.network.manager;

import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.TmpGenericDevice;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0000 \u0004*\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0000\u0018\u00010\u00030\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Lcom/tplink/apps/network/manager/model/TmpGenericDevice;", "it", "Lcom/tplink/apps/extensions/resource/k;", "kotlin.jvm.PlatformType", "a", "(Ljava/util/List;)Lcom/tplink/apps/extensions/resource/k;"}, k = 3, mv = {1, 7, 1})
final class GenericNetworkManager$refreshCurrentNetwork$1 extends Lambda implements l<List<? extends TmpGenericDevice>, k<List<? extends TmpGenericDevice>>> {

    /* renamed from: a  reason: collision with root package name */
    public static final GenericNetworkManager$refreshCurrentNetwork$1 f44337a = new GenericNetworkManager$refreshCurrentNetwork$1();

    GenericNetworkManager$refreshCurrentNetwork$1() {
        super(1);
    }

    /* renamed from: a */
    public final k<List<TmpGenericDevice>> invoke(@NotNull List<? extends TmpGenericDevice> list) {
        f0.p(list, "it");
        return k.f29754e.g(list);
    }
}
