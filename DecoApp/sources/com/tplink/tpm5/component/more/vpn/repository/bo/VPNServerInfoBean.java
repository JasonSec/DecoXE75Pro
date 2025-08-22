package com.tplink.tpm5.component.more.vpn.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B/\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J3\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/repository/bo/VPNServerInfoBean;", "Ljava/io/Serializable;", "vpnServer", "", "serverConfig", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerConfigBean;", "serverList", "", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/VPNServerBean;", "(Ljava/lang/String;Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerConfigBean;Ljava/util/List;)V", "getServerConfig", "()Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerConfigBean;", "getServerList", "()Ljava/util/List;", "getVpnServer", "()Ljava/lang/String;", "setVpnServer", "(Ljava/lang/String;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class VPNServerInfoBean implements Serializable {
    @SerializedName("server_config")
    @Nullable
    private final ServerConfigBean serverConfig;
    @SerializedName("server_list")
    @Nullable
    private final List<VPNServerBean> serverList;
    @SerializedName("vpn_server")
    @Nullable
    private String vpnServer;

    public VPNServerInfoBean() {
        this((String) null, (ServerConfigBean) null, (List) null, 7, (u) null);
    }

    public VPNServerInfoBean(@Nullable String str, @Nullable ServerConfigBean serverConfigBean, @Nullable List<VPNServerBean> list) {
        this.vpnServer = str;
        this.serverConfig = serverConfigBean;
        this.serverList = list;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ VPNServerInfoBean(String str, ServerConfigBean serverConfigBean, List list, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : serverConfigBean, (i10 & 4) != 0 ? null : list);
    }

    public static /* synthetic */ VPNServerInfoBean copy$default(VPNServerInfoBean vPNServerInfoBean, String str, ServerConfigBean serverConfigBean, List<VPNServerBean> list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = vPNServerInfoBean.vpnServer;
        }
        if ((i10 & 2) != 0) {
            serverConfigBean = vPNServerInfoBean.serverConfig;
        }
        if ((i10 & 4) != 0) {
            list = vPNServerInfoBean.serverList;
        }
        return vPNServerInfoBean.copy(str, serverConfigBean, list);
    }

    @Nullable
    public final String component1() {
        return this.vpnServer;
    }

    @Nullable
    public final ServerConfigBean component2() {
        return this.serverConfig;
    }

    @Nullable
    public final List<VPNServerBean> component3() {
        return this.serverList;
    }

    @NotNull
    public final VPNServerInfoBean copy(@Nullable String str, @Nullable ServerConfigBean serverConfigBean, @Nullable List<VPNServerBean> list) {
        return new VPNServerInfoBean(str, serverConfigBean, list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VPNServerInfoBean)) {
            return false;
        }
        VPNServerInfoBean vPNServerInfoBean = (VPNServerInfoBean) obj;
        return f0.g(this.vpnServer, vPNServerInfoBean.vpnServer) && f0.g(this.serverConfig, vPNServerInfoBean.serverConfig) && f0.g(this.serverList, vPNServerInfoBean.serverList);
    }

    @Nullable
    public final ServerConfigBean getServerConfig() {
        return this.serverConfig;
    }

    @Nullable
    public final List<VPNServerBean> getServerList() {
        return this.serverList;
    }

    @Nullable
    public final String getVpnServer() {
        return this.vpnServer;
    }

    public int hashCode() {
        String str = this.vpnServer;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        ServerConfigBean serverConfigBean = this.serverConfig;
        int hashCode2 = (hashCode + (serverConfigBean == null ? 0 : serverConfigBean.hashCode())) * 31;
        List<VPNServerBean> list = this.serverList;
        if (list != null) {
            i10 = list.hashCode();
        }
        return hashCode2 + i10;
    }

    public final void setVpnServer(@Nullable String str) {
        this.vpnServer = str;
    }

    @NotNull
    public String toString() {
        return "VPNServerInfoBean(vpnServer=" + this.vpnServer + ", serverConfig=" + this.serverConfig + ", serverList=" + this.serverList + ')';
    }
}
