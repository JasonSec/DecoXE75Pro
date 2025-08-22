package com.tplink.tpm5.component.network.device.viewmodel;

import com.tplink.design.util.accessibility.i;
import gm.l;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00032$\u0010\u0004\u001a \u0012\u0004\u0012\u00020\u0001\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Lcom/tplink/design/util/accessibility/i;", "Lkotlin/Triple;", "", "<name for destructuring parameter 0>", "a", "(Ljava/util/Map$Entry;)Ljava/lang/Integer;"}, k = 3, mv = {1, 7, 1})
final class DeviceTopologyHelper$sortTopologyVirtualView$3 extends Lambda implements l<Map.Entry<? extends i, ? extends Triple<? extends Integer, ? extends Integer, ? extends Integer>>, Integer> {

    /* renamed from: a  reason: collision with root package name */
    public static final DeviceTopologyHelper$sortTopologyVirtualView$3 f73762a = new DeviceTopologyHelper$sortTopologyVirtualView$3();

    DeviceTopologyHelper$sortTopologyVirtualView$3() {
        super(1);
    }

    @NotNull
    /* renamed from: a */
    public final Integer invoke(@NotNull Map.Entry<? extends i, Triple<Integer, Integer, Integer>> entry) {
        f0.p(entry, "<name for destructuring parameter 0>");
        return (Integer) entry.getValue().getThird();
    }
}
