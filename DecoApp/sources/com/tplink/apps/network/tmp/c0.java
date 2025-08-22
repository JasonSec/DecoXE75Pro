package com.tplink.apps.network.tmp;

import com.tplink.tmp.transport.a;
import com.tplink.tmp.transport.ata.g;
import com.tplink.tmp.transport.ssh2.SSH2TransportLayerException;
import com.tplink.tmp.transport.tls.TlsTransportLayerException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\"\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\t¨\u0006\r"}, d2 = {"Lcom/tplink/apps/network/tmp/c0;", "Lcom/tplink/apps/network/tmp/x;", "", "t", "", "a", "", "", "Lcom/tplink/tmp/transport/a;", "Ljava/util/Map;", "transportParamsMap", "<init>", "(Ljava/util/Map;)V", "tmp_release"}, k = 1, mv = {1, 7, 1})
public final class c0 implements x {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, a> f44974a;

    public c0(@Nullable Map<String, ? extends a> map) {
        this.f44974a = map;
    }

    /* renamed from: a */
    public boolean test(@NotNull Throwable th2) {
        f0.p(th2, "t");
        Map<String, a> map = this.f44974a;
        return (map != null && map.containsKey(g.f57986n)) && ((th2 instanceof SSH2TransportLayerException) || (th2 instanceof TlsTransportLayerException));
    }
}
