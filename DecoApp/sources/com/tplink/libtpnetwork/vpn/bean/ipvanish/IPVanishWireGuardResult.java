package com.tplink.libtpnetwork.vpn.bean.ipvanish;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/tplink/libtpnetwork/vpn/bean/ipvanish/IPVanishWireGuardResult;", "", "config", "Lcom/tplink/libtpnetwork/vpn/bean/ipvanish/IPVanishWireGuardConfigBean;", "(Lcom/tplink/libtpnetwork/vpn/bean/ipvanish/IPVanishWireGuardConfigBean;)V", "getConfig", "()Lcom/tplink/libtpnetwork/vpn/bean/ipvanish/IPVanishWireGuardConfigBean;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class IPVanishWireGuardResult {
    @Nullable
    private final IPVanishWireGuardConfigBean config;

    public IPVanishWireGuardResult(@Nullable IPVanishWireGuardConfigBean iPVanishWireGuardConfigBean) {
        this.config = iPVanishWireGuardConfigBean;
    }

    public static /* synthetic */ IPVanishWireGuardResult copy$default(IPVanishWireGuardResult iPVanishWireGuardResult, IPVanishWireGuardConfigBean iPVanishWireGuardConfigBean, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            iPVanishWireGuardConfigBean = iPVanishWireGuardResult.config;
        }
        return iPVanishWireGuardResult.copy(iPVanishWireGuardConfigBean);
    }

    @Nullable
    public final IPVanishWireGuardConfigBean component1() {
        return this.config;
    }

    @NotNull
    public final IPVanishWireGuardResult copy(@Nullable IPVanishWireGuardConfigBean iPVanishWireGuardConfigBean) {
        return new IPVanishWireGuardResult(iPVanishWireGuardConfigBean);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof IPVanishWireGuardResult) && f0.g(this.config, ((IPVanishWireGuardResult) obj).config);
    }

    @Nullable
    public final IPVanishWireGuardConfigBean getConfig() {
        return this.config;
    }

    public int hashCode() {
        IPVanishWireGuardConfigBean iPVanishWireGuardConfigBean = this.config;
        if (iPVanishWireGuardConfigBean == null) {
            return 0;
        }
        return iPVanishWireGuardConfigBean.hashCode();
    }

    @NotNull
    public String toString() {
        return "IPVanishWireGuardResult(config=" + this.config + ')';
    }
}
