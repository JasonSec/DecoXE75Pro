package com.tplink.libtpnetwork.vpn.bean.ipvanish;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/tplink/libtpnetwork/vpn/bean/ipvanish/IPVanishWireGuardConfigBean;", "", "interfaceInfo", "Lcom/tplink/libtpnetwork/vpn/bean/ipvanish/IPVanishWireGuardConfigInterfaceBean;", "peerInfo", "Lcom/tplink/libtpnetwork/vpn/bean/ipvanish/IPVanishWireGuardConfigPeerBean;", "(Lcom/tplink/libtpnetwork/vpn/bean/ipvanish/IPVanishWireGuardConfigInterfaceBean;Lcom/tplink/libtpnetwork/vpn/bean/ipvanish/IPVanishWireGuardConfigPeerBean;)V", "getInterfaceInfo", "()Lcom/tplink/libtpnetwork/vpn/bean/ipvanish/IPVanishWireGuardConfigInterfaceBean;", "getPeerInfo", "()Lcom/tplink/libtpnetwork/vpn/bean/ipvanish/IPVanishWireGuardConfigPeerBean;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class IPVanishWireGuardConfigBean {
    @SerializedName("Interface")
    @NotNull
    private final IPVanishWireGuardConfigInterfaceBean interfaceInfo;
    @SerializedName("Peer")
    @NotNull
    private final IPVanishWireGuardConfigPeerBean peerInfo;

    public IPVanishWireGuardConfigBean(@NotNull IPVanishWireGuardConfigInterfaceBean iPVanishWireGuardConfigInterfaceBean, @NotNull IPVanishWireGuardConfigPeerBean iPVanishWireGuardConfigPeerBean) {
        f0.p(iPVanishWireGuardConfigInterfaceBean, "interfaceInfo");
        f0.p(iPVanishWireGuardConfigPeerBean, "peerInfo");
        this.interfaceInfo = iPVanishWireGuardConfigInterfaceBean;
        this.peerInfo = iPVanishWireGuardConfigPeerBean;
    }

    public static /* synthetic */ IPVanishWireGuardConfigBean copy$default(IPVanishWireGuardConfigBean iPVanishWireGuardConfigBean, IPVanishWireGuardConfigInterfaceBean iPVanishWireGuardConfigInterfaceBean, IPVanishWireGuardConfigPeerBean iPVanishWireGuardConfigPeerBean, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            iPVanishWireGuardConfigInterfaceBean = iPVanishWireGuardConfigBean.interfaceInfo;
        }
        if ((i10 & 2) != 0) {
            iPVanishWireGuardConfigPeerBean = iPVanishWireGuardConfigBean.peerInfo;
        }
        return iPVanishWireGuardConfigBean.copy(iPVanishWireGuardConfigInterfaceBean, iPVanishWireGuardConfigPeerBean);
    }

    @NotNull
    public final IPVanishWireGuardConfigInterfaceBean component1() {
        return this.interfaceInfo;
    }

    @NotNull
    public final IPVanishWireGuardConfigPeerBean component2() {
        return this.peerInfo;
    }

    @NotNull
    public final IPVanishWireGuardConfigBean copy(@NotNull IPVanishWireGuardConfigInterfaceBean iPVanishWireGuardConfigInterfaceBean, @NotNull IPVanishWireGuardConfigPeerBean iPVanishWireGuardConfigPeerBean) {
        f0.p(iPVanishWireGuardConfigInterfaceBean, "interfaceInfo");
        f0.p(iPVanishWireGuardConfigPeerBean, "peerInfo");
        return new IPVanishWireGuardConfigBean(iPVanishWireGuardConfigInterfaceBean, iPVanishWireGuardConfigPeerBean);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IPVanishWireGuardConfigBean)) {
            return false;
        }
        IPVanishWireGuardConfigBean iPVanishWireGuardConfigBean = (IPVanishWireGuardConfigBean) obj;
        return f0.g(this.interfaceInfo, iPVanishWireGuardConfigBean.interfaceInfo) && f0.g(this.peerInfo, iPVanishWireGuardConfigBean.peerInfo);
    }

    @NotNull
    public final IPVanishWireGuardConfigInterfaceBean getInterfaceInfo() {
        return this.interfaceInfo;
    }

    @NotNull
    public final IPVanishWireGuardConfigPeerBean getPeerInfo() {
        return this.peerInfo;
    }

    public int hashCode() {
        return (this.interfaceInfo.hashCode() * 31) + this.peerInfo.hashCode();
    }

    @NotNull
    public String toString() {
        return "IPVanishWireGuardConfigBean(interfaceInfo=" + this.interfaceInfo + ", peerInfo=" + this.peerInfo + ')';
    }
}
