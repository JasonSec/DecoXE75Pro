package com.tplink.apps.network.manager.model;

import gm.p;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010&\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u00062&\u0010\u0004\u001a\"\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002 \u0003*\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00000\u00002&\u0010\u0005\u001a\"\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002 \u0003*\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"", "", "Lcom/tplink/apps/network/manager/model/GenericDevice;", "kotlin.jvm.PlatformType", "<name for destructuring parameter 0>", "<name for destructuring parameter 1>", "", "a", "(Ljava/util/Map$Entry;Ljava/util/Map$Entry;)Ljava/lang/Integer;"}, k = 3, mv = {1, 7, 1})
final class GenericNetwork$sortDeviceList$1$1 extends Lambda implements p<Map.Entry<? extends String, ? extends GenericDevice>, Map.Entry<? extends String, ? extends GenericDevice>, Integer> {

    /* renamed from: a  reason: collision with root package name */
    public static final GenericNetwork$sortDeviceList$1$1 f44396a = new GenericNetwork$sortDeviceList$1$1();

    GenericNetwork$sortDeviceList$1$1() {
        super(2);
    }

    @NotNull
    /* renamed from: a */
    public final Integer invoke(Map.Entry<String, GenericDevice> entry, Map.Entry<String, GenericDevice> entry2) {
        f0.o(entry, "(_, v1)");
        f0.o(entry2, "(_, v2)");
        return Integer.valueOf(entry.getValue().compareTo(entry2.getValue()));
    }
}
