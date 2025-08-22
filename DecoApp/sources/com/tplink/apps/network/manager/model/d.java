package com.tplink.apps.network.manager.model;

import com.tplink.apps.network.cloud.basic.model.device.NegotiationComponent;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&J\u0016\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004H\u0016¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/tplink/apps/network/manager/model/d;", "", "Lcom/tplink/apps/network/manager/model/g;", "a", "", "", "Lcom/tplink/apps/network/cloud/basic/model/device/NegotiationComponent;", "b", "manager_release"}, k = 1, mv = {1, 7, 1})
public interface d {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a {
        @Nullable
        @Deprecated
        public static Map<String, NegotiationComponent> a(@NotNull d dVar) {
            return d.super.b();
        }
    }

    @Nullable
    g a();

    @Nullable
    Map<String, NegotiationComponent> b() {
        return null;
    }
}
