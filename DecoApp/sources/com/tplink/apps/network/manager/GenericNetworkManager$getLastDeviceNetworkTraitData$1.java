package com.tplink.apps.network.manager;

import com.tplink.apps.network.manager.repo.NetworkTrait;
import gm.l;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import rd.b;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\"\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003 \u0004*\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "it", "", "Lcom/tplink/apps/network/manager/repo/NetworkTrait;", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/String;)Ljava/util/Map;"}, k = 3, mv = {1, 7, 1})
final class GenericNetworkManager$getLastDeviceNetworkTraitData$1 extends Lambda implements l<String, Map<String, NetworkTrait>> {

    /* renamed from: a  reason: collision with root package name */
    public static final GenericNetworkManager$getLastDeviceNetworkTraitData$1 f44333a = new GenericNetworkManager$getLastDeviceNetworkTraitData$1();

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001¨\u0006\u0005"}, d2 = {"com/tplink/apps/network/manager/GenericNetworkManager$getLastDeviceNetworkTraitData$1$a", "Lcom/google/gson/reflect/a;", "", "", "Lcom/tplink/apps/network/manager/repo/NetworkTrait;", "manager_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends com.google.gson.reflect.a<Map<String, ? extends NetworkTrait>> {
        a() {
        }
    }

    GenericNetworkManager$getLastDeviceNetworkTraitData$1() {
        super(1);
    }

    /* renamed from: a */
    public final Map<String, NetworkTrait> invoke(@NotNull String str) {
        f0.p(str, "it");
        return (Map) b.a().o(str, new a().getType());
    }
}
