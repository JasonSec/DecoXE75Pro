package com.tplink.libtpnetwork.vpn.bean.purevpn;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnServerResult;", "", "servers", "", "Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnServerBean;", "(Ljava/util/List;)V", "getServers", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PureVpnServerResult {
    @NotNull
    private final List<PureVpnServerBean> servers;

    public PureVpnServerResult(@NotNull List<PureVpnServerBean> list) {
        f0.p(list, "servers");
        this.servers = list;
    }

    public static /* synthetic */ PureVpnServerResult copy$default(PureVpnServerResult pureVpnServerResult, List<PureVpnServerBean> list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = pureVpnServerResult.servers;
        }
        return pureVpnServerResult.copy(list);
    }

    @NotNull
    public final List<PureVpnServerBean> component1() {
        return this.servers;
    }

    @NotNull
    public final PureVpnServerResult copy(@NotNull List<PureVpnServerBean> list) {
        f0.p(list, "servers");
        return new PureVpnServerResult(list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PureVpnServerResult) && f0.g(this.servers, ((PureVpnServerResult) obj).servers);
    }

    @NotNull
    public final List<PureVpnServerBean> getServers() {
        return this.servers;
    }

    public int hashCode() {
        return this.servers.hashCode();
    }

    @NotNull
    public String toString() {
        return "PureVpnServerResult(servers=" + this.servers + ')';
    }
}
