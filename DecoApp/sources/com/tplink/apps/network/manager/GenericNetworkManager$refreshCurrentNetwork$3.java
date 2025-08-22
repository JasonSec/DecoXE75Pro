package com.tplink.apps.network.manager;

import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.TmpGenericDevice;
import gm.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003 \u0005*\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "it", "Lcom/tplink/apps/extensions/resource/k;", "", "Lcom/tplink/apps/network/manager/model/TmpGenericDevice;", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/Throwable;)Lcom/tplink/apps/extensions/resource/k;"}, k = 3, mv = {1, 7, 1})
final class GenericNetworkManager$refreshCurrentNetwork$3 extends Lambda implements l<Throwable, k<List<? extends TmpGenericDevice>>> {

    /* renamed from: a  reason: collision with root package name */
    public static final GenericNetworkManager$refreshCurrentNetwork$3 f44338a = new GenericNetworkManager$refreshCurrentNetwork$3();

    GenericNetworkManager$refreshCurrentNetwork$3() {
        super(1);
    }

    /* renamed from: a */
    public final k<List<TmpGenericDevice>> invoke(@NotNull Throwable th2) {
        f0.p(th2, "it");
        return k.f29754e.b(new ArrayList(), th2);
    }
}
